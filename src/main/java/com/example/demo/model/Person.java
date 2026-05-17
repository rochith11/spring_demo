package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class Person {
    private final UUID ID;

    @NotBlank
    private final String Name;

    public Person(@JsonProperty("id") UUID ID,
                  @JsonProperty("name") String name) {
        this.ID = ID;
        Name = name;
    }

    public UUID getID() {
        return ID;
    }

    public String getName() {
        return Name;
    }

}
