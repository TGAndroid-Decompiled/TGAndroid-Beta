package defpackage;
public final class b59 implements Runnable {
    public final byte a;
    public final h59 b;

    public b59(h59 h59Var, byte b) {
        this.a = b;
        this.b = h59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h59 h59Var = this.b;
        switch (b) {
            case 0:
                h59Var.e0 = true;
                return;
            case 1:
                h59Var.x();
                return;
            default:
                if (!h59Var.k0) {
                    b07 b07Var = h59Var.J;
                    b07Var.getClass();
                    b07Var.c(h59Var);
                    return;
                }
                return;
        }
    }
}
