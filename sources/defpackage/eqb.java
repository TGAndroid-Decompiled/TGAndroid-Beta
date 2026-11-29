package defpackage;
public final class eqb implements Runnable {
    public final byte a;
    public final gqb b;
    public final fqb c;

    public eqb(gqb gqbVar, fqb fqbVar, byte b) {
        this.a = b;
        this.b = gqbVar;
        this.c = fqbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fqb fqbVar = this.c;
        gqb gqbVar = this.b;
        switch (b) {
            case 0:
                gqbVar.a(fqbVar);
                return;
            case 1:
                gqbVar.a(fqbVar);
                return;
            default:
                gqbVar.a(fqbVar);
                return;
        }
    }
}
