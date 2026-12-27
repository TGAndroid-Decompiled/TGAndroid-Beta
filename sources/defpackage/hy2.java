package defpackage;
public final class hy2 implements Runnable {
    public final byte a;
    public final ty2 b;

    public hy2(ty2 ty2Var, byte b) {
        this.a = b;
        this.b = ty2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                ty2Var.m0();
                return;
            case 1:
                if (ty2Var.N) {
                    ty2Var.d.d.requestFocus();
                    an.J3(ty2Var.d.d);
                    return;
                }
                return;
            default:
                ty2Var.presentFragment(rx1.ra(ty2Var.L), true);
                return;
        }
    }
}
