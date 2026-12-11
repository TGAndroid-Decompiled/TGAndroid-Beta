package defpackage;
public final class p19 implements Runnable {
    public final byte a;
    public final z19 b;

    public p19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.c();
                return;
            case 1:
                z19Var.d();
                return;
            case 2:
                z19Var.g(false);
                return;
            default:
                z19Var.e();
                return;
        }
    }
}
