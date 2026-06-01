package com.rpg.ejecutor;

import com.rpg.modelo.Personaje;
import com.rpg.modelo.Mago;
import com.rpg.modelo.Guerrero;
import com.rpg.modelo.Paladin;
import com.rpg.modelo.Elemento;
import com.rpg.modelo.Arma;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Personaje heroe = new Personaje("Heroe", 1, 100, 1 , new Elemento("Poción de Vida", 50), new Arma("Espada Corta de cobre", 10, 15));
        System.out.println("Nombre: " + heroe.getNombre());
        System.out.println("Nivel: " + heroe.getNivel());
        System.out.println("HP: " + heroe.getHp());
        System.out.println("Estado: " + (heroe.getEstado() == 1 ? "Vivo" : "Muerto"));
  if (heroe.getObjeto() != null) {
            System.out.println("Objeto: " + heroe.getObjeto().getNombre() + " con valor " + heroe.getObjeto().getValor());
        } else {
            System.out.println("Objeto: Ninguno");
        }  
        if (heroe.getArma() != null) {
            System.out.println("Arma: " + heroe.getArma().getNombre() + " con daño " + heroe.getArma().getDaño());
        } else {
            System.out.println("Arma: Ninguna");
        }

        heroe.realizarAccion();

        System.out.println();

        Mago mago = new Mago("Mago Supremo", 5, 80, 150, 1, new Arma("Bastón Mágico", 15, 30), new Elemento("Amuleto de Poder", 25));
        System.out.println("Nombre: " + mago.getNombre());
        System.out.println("Nivel: " + mago.getNivel());
        System.out.println("HP: " + mago.getHp());
        System.out.println("Magia: " + mago.getMagia());
        System.out.println("Estado: " + (mago.getEstado() == 1 ? "Vivo" : "Muerto"));
        if (mago.getObjeto() != null) {
            System.out.println("Objeto: " + mago.getObjeto().getNombre() + " con valor " + mago.getObjeto().getValor());
        } else {
            System.out.println("Objeto: Ninguno");
        }
        if (mago.getArma() != null) {
            System.out.println("Arma: " + mago.getArma().getNombre() + " con daño " + mago.getArma().getDaño());
        } else {
            System.out.println("Arma: Ninguna");
        }
        mago.realizarAccion();

        System.out.println();

        Guerrero guerrero = new Guerrero("Guerrero Valiente", 4, 120, 90, new Arma("Espada Legendaria", 25, 45), new Elemento("Escudo de Hierro", 20), 1);
        System.out.println("Nombre: " + guerrero.getNombre());
        System.out.println("Nivel: " + guerrero.getNivel());
        System.out.println("HP: " + guerrero.getHp());
        System.out.println("Fuerza: " + guerrero.getFuerza());
        System.out.println("Estado: " + (guerrero.getEstado() == 1 ? "Vivo" : "Muerto"));
        if (guerrero.getObjeto() != null) {
            System.out.println("Objeto: " + guerrero.getObjeto().getNombre() + " con valor " + guerrero.getObjeto().getValor());
        } else {
            System.out.println("Objeto: Ninguno");
        }
        if (guerrero.getArma() != null) {
            System.out.println("Arma: " + guerrero.getArma().getNombre() + " con daño " + guerrero.getArma().getDaño());
        } else {
            System.out.println("Arma: Ninguna");
        }
        guerrero.realizarAccion();

        System.out.println();

        Paladin paladin = new Paladin("Paladín Santo", 6, 110, 80, 70, 1, new Arma("Espada del Paladín", 30, 50), new Elemento("Escudo Sagrado", 30));
        System.out.println("Nombre: " + paladin.getNombre());
        System.out.println("Nivel: " + paladin.getNivel());
        System.out.println("HP: " + paladin.getHp());
        System.out.println("Fuerza: " + paladin.getFuerza());
        System.out.println("Fe: " + paladin.getFe());
        System.out.println("Estado: " + (paladin.getEstado() == 1 ? "Vivo" : "Muerto"));
        if (paladin.getObjeto() != null) {
            System.out.println("Objeto: " + paladin.getObjeto().getNombre() + " con valor " + paladin.getObjeto().getValor());
        } else {
            System.out.println("Objeto: Ninguno");
        }  
        if (paladin.getArma() != null) {
            System.out.println("Arma: " + paladin.getArma().getNombre() + " con daño " + paladin.getArma().getDaño());
        } else {
            System.out.println("Arma: Ninguna");
        }
        paladin.realizarAccion();



        // Menú de combate
        Scanner scanner = new Scanner(System.in);
        boolean combatando = true;

        while (combatando) {
            System.out.println("\n========== MENÚ DE COMBATE ==========");
            System.out.println("1. Heroe ataca");
            System.out.println("2. Mago ataca");
            System.out.println("3. Guerrero ataca");
            System.out.println("4. Paladín ataca");
            System.out.println("5. Ver estado de todos");
            System.out.println("6. Salir");
            System.out.print("Elige atacante (1-6): ");
            
            int opcion = scanner.nextInt();
            
            if (opcion == 6) {
                combatando = false;
                System.out.println("¡Gracias por jugar!");
                continue;
            }
            
            if (opcion == 5) {
                mostrarEstadoPersonajes(heroe, mago, guerrero, paladin);
                continue;
            }
            
            if (opcion < 1 || opcion > 4) {
                System.out.println("Opción no válida.");
                continue;
            }
            
            System.out.println("\nElige el atacado:");
            System.out.println("1. Heroe");
            System.out.println("2. Mago");
            System.out.println("3. Guerrero");
            System.out.println("4. Paladín");
            System.out.print("Elige atacado (1-4): ");
            
            int atacado = scanner.nextInt();
            
            if (atacado < 1 || atacado > 4) {
                System.out.println("Opción no válida.");
                continue;
            }
            
            Personaje atacante = null;
            Personaje defensor = null;
            
            // Seleccionar atacante
            switch (opcion) {
                case 1: atacante = heroe; break;
                case 2: atacante = mago; break;
                case 3: atacante = guerrero; break;
                case 4: atacante = paladin; break;
            }
            
            // Seleccionar defensor
            switch (atacado) {
                case 1: defensor = heroe; break;
                case 2: defensor = mago; break;
                case 3: defensor = guerrero; break;
                case 4: defensor = paladin; break;
            }
            
            // No permitir atacarse a sí mismo
            if (atacante == defensor) {
                System.out.println("¡No puedes atacarte a ti mismo!");
                continue;
            }
            
            atacante.atacar(defensor);
        }
        
        scanner.close();
    }
    
    // Método para mostrar estado de todos los personajes
    private static void mostrarEstadoPersonajes(Personaje heroe, Mago mago, Guerrero guerrero, Paladin paladin) {
        System.out.println("\n========== ESTADO DE PERSONAJES ==========");
        System.out.println("Heroe - HP: " + heroe.getHp() + " - Estado: " + (heroe.getEstado() == 1 ? "Vivo" : "Muerto"));
        System.out.println("Mago - HP: " + mago.getHp() + " - Estado: " + (mago.getEstado() == 1 ? "Vivo" : "Muerto"));
        System.out.println("Guerrero - HP: " + guerrero.getHp() + " - Estado: " + (guerrero.getEstado() == 1 ? "Vivo" : "Muerto"));
        System.out.println("Paladín - HP: " + paladin.getHp() + " - Estado: " + (paladin.getEstado() == 1 ? "Vivo" : "Muerto"));
    }
}
