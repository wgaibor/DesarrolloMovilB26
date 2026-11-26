package ec.com.simpsonsapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import ec.com.simpsonsapp.adapter.CharacterAdapter;
import ec.com.simpsonsapp.entity.CharacterEntity;
import ec.com.simpsonsapp.entity.ResponseEntity;
import ec.com.simpsonsapp.services.SimpsonsApiServices;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    CharacterAdapter adapter;

    RecyclerView rvCharacters;

    SimpsonsApiServices apiServices;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rvCharacters = findViewById(R.id.rv_characters);
        callApi();
    }

    private void callApi() {
        apiServices = SimpsonsApiServices.getInstance();
        apiServices.getApi().getCharacters().enqueue(new Callback<ResponseEntity>() {
            @Override
            public void onResponse(Call<ResponseEntity> call, Response<ResponseEntity> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<CharacterEntity> lstCharacters = response.body().getResults();
                    fillCharacters(lstCharacters);
                }
            }

            @Override
            public void onFailure(Call<ResponseEntity> call, Throwable t) {

            }
        });
    }

    private void fillCharacters(List<CharacterEntity> lstCharacters) {
        adapter = new CharacterAdapter(this, lstCharacters);
        rvCharacters.setAdapter(adapter);
        rvCharacters.setLayoutManager(new GridLayoutManager(this,2));
    }
}