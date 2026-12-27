package defpackage;
public final class aj6 implements Runnable {
    public final byte a;
    public final ej6 b;

    public aj6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.b();
                return;
            case 1:
                ej6Var.v(new pxe(), false);
                return;
            default:
                ej6Var.c();
                return;
        }
    }
}
