package defpackage;
public final class lh9 implements Runnable {
    public final byte a;
    public final xi9 b;

    public lh9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = xi9Var.e;
                if (oi9Var != null) {
                    oi9Var.s(xi9Var.K);
                    return;
                }
                return;
            case 1:
                xi9Var.e.t(ni9.a);
                return;
            case 2:
                xi9Var.e.t(ni9.b);
                return;
            default:
                xi9Var.e.t(ni9.c);
                return;
        }
    }
}
