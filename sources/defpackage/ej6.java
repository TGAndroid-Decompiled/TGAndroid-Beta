package defpackage;
public final class ej6 implements Runnable {
    public final byte a;
    public final ij6 b;

    public ej6(ij6 ij6Var, byte b) {
        this.a = b;
        this.b = ij6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                ij6Var.b();
                return;
            case 1:
                ij6Var.v(new ycd(), false);
                return;
            default:
                ij6Var.c();
                return;
        }
    }
}
