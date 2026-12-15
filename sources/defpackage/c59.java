package defpackage;
public final class c59 implements Runnable {
    public final byte a;
    public final i59 b;

    public c59(i59 i59Var, byte b) {
        this.a = b;
        this.b = i59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i59 i59Var = this.b;
        switch (b) {
            case 0:
                i59Var.e0 = true;
                return;
            case 1:
                i59Var.x();
                return;
            default:
                if (!i59Var.k0) {
                    c07 c07Var = i59Var.J;
                    c07Var.getClass();
                    c07Var.c(i59Var);
                    return;
                }
                return;
        }
    }
}
