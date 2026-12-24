package defpackage;
public final class szb implements Runnable {
    public final byte a;
    public final uzb b;
    public final tzb c;

    public szb(uzb uzbVar, tzb tzbVar, byte b) {
        this.a = b;
        this.b = uzbVar;
        this.c = tzbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tzb tzbVar = this.c;
        uzb uzbVar = this.b;
        switch (b) {
            case 0:
                uzbVar.a(tzbVar);
                return;
            case 1:
                uzbVar.a(tzbVar);
                return;
            default:
                uzbVar.a(tzbVar);
                return;
        }
    }
}
