    public class mascota{

    //ATRIBUTOS
    private String nombre;
    private String especie;
    private String edad;
    private String peso;
    private String vacunado;

    //constructor vacio
    public mascota(){

    }

    //CONSTRUCTOR CON PARAMETROS


        public mascota(String nombre, String especie, String edad, String peso, String vacunado) {
            this.nombre = nombre;
            this.especie = especie;
            this.edad = edad;
            this.peso = peso;
            this.vacunado = vacunado;
        }
        //GET-SET

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getEspecie() {
            return especie;
        }

        public void setEspecie(String especie) {
            this.especie = especie;
        }

        public String getEdad() {
            return edad;
        }

        public void setEdad(String edad) {
            this.edad = edad;
        }

        public String getPeso() {
            return peso;
        }

        public void setPeso(String peso) {
            this.peso = peso;
        }

        public String getVacunado() {
            return vacunado;
        }

        public void setVacunado(String vacunado) {
            this.vacunado = vacunado;
        }

        //METODO TO STRING

        @Override
        public String toString() {
            return "mascota{" +
                    "nombre='" + nombre + '\'' +
                    ", especie='" + especie + '\'' +
                    ", edad='" + edad + '\'' +
                    ", peso='" + peso + '\'' +
                    ", vacunado='" + vacunado + '\'' +
                    '}';
        }
        //METODOS PROPIOS
        public boolean vacunar(){
            if (vacunado==false)


        }
    }