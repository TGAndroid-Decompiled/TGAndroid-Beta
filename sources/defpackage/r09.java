package defpackage;
public final class r09 implements Runnable {
    public final byte a;
    public final b19 b;

    public r09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                b19Var.c();
                return;
            case 1:
                b19Var.d();
                return;
            case 2:
                b19Var.g(false);
                return;
            default:
                b19Var.e();
                return;
        }
    }
}
