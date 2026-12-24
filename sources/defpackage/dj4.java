package defpackage;
public final class dj4 implements Runnable {
    public final byte a;
    public final ej4 b;

    public dj4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                ej4Var.d();
                return;
            case 1:
                ej4Var.a();
                return;
            default:
                ej4Var.b(ej4Var.E);
                return;
        }
    }
}
