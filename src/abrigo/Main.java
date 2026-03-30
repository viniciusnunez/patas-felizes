package abrigo;

public class Main {

    public static void main(String[] args) {

        Cachorro dog = new Cachorro();

        dog.setNome("Thor");
        dog.setIdade(3);
        dog.setEspecie("Cachorro");
        dog.setAdotado(false);
        dog.setHistoricoSaude("Saudável");
        
        Gato gato = new Gato();
        gato.setNome("Milly");
        gato.setIdade(2);
        gato.setEspecie("Gato");
        gato.setAdotado(true);
        gato.setHistoricoSaude("Em tratamento");

        dog.mostrarDados();
        dog.fazerSom();

        System.out.println("----------------------------");

        gato.mostrarDados();
        gato.fazerSom();
    }
}