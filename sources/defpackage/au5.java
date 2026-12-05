package defpackage;
public final class au5 implements Runnable {
    public final byte a;
    public final du5 b;

    public au5(du5 du5Var, byte b) {
        this.a = b;
        this.b = du5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        du5 du5Var = this.b;
        switch (b) {
            case 0:
                u11 u11Var = du5Var.A;
                if (u11Var != null) {
                    du5Var.a.g(u11Var);
                    du5Var.A = null;
                    return;
                }
                return;
            default:
                du5Var.a(null, true, null);
                return;
        }
    }
}
