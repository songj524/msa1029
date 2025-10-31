package com.example.cust.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
@Entity
public class ProductMessage {

    // Getters & Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int quantity;
    private String productCode;
    private String content;

    @Column(unique = true, nullable = false)
    private String messageId = UUID.randomUUID().toString();


    public ProductMessage() {}

    public ProductMessage(String title, int quantity, String productCode, String content) {
        this.title = title;
        this.quantity = quantity;
        this.productCode = productCode;
        this.content = content;
    }

}

