package com.learning.Ecom_proj.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data // Lombok which means it creates the getter and setters for the methods.
@Entity //this is used for to create the table in the database
@AllArgsConstructor //It will construct the constructers for the methods
@NoArgsConstructor
public class Product {

    @Id // Used for Primary key that is id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //here we used this annotation because the id's has to be generated automatically.
    private int id;
    private String name;
    private String description;
    private String brand;

    //Here we @JsonFormat to change the format of date. It has jackson package that change object to Json and Json to object. This is the process to set data format in backend.
   // @JsonFormat(shape = JsonFormat.Shape.STRING, pattern= "dd-MM-yyyy")
    private Date releaseDate;
    private BigDecimal price;
    private String category;
    private Boolean productAvailable;
    //private float mileage;
    private int stockQuantity;

    //To work with images we need to create variables as below name, type and data
    private String imageName;
    private String imageType;
    @Lob //@Lob is known as Large object
    private byte[] imageDate; //byte[] is used for to store the image in byte format in our local database(system)

}
