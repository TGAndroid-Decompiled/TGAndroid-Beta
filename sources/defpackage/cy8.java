package defpackage;
public final class cy8 implements Runnable {
    public final byte a;
    public final iy8 b;

    public cy8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                iy8Var.e0 = true;
                return;
            case 1:
                iy8Var.v();
                return;
            default:
                if (!iy8Var.k0) {
                    av6 av6Var = iy8Var.J;
                    av6Var.getClass();
                    av6Var.f(iy8Var);
                    return;
                }
                return;
        }
    }
}
