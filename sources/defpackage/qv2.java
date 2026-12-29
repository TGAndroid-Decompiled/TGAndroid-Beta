package defpackage;
public final class qv2 implements Runnable {
    public final byte a;
    public final cw2 b;

    public qv2(cw2 cw2Var, byte b) {
        this.a = b;
        this.b = cw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cw2 cw2Var = this.b;
        switch (b) {
            case 0:
                cw2Var.m0();
                return;
            case 1:
                if (cw2Var.N) {
                    cw2Var.d.d.requestFocus();
                    nm.J3(cw2Var.d.d);
                    return;
                }
                return;
            default:
                cw2Var.presentFragment(yv1.ra(cw2Var.L), true);
                return;
        }
    }
}
