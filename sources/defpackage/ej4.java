package defpackage;
public final class ej4 implements Runnable {
    public final byte a;
    public final gj4 b;

    public ej4(gj4 gj4Var, byte b) {
        this.a = b;
        this.b = gj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj4 gj4Var = this.b;
        switch (b) {
            case 0:
                gj4Var.d();
                return;
            case 1:
                gj4Var.a();
                return;
            default:
                gj4Var.b(gj4Var.E);
                return;
        }
    }
}
