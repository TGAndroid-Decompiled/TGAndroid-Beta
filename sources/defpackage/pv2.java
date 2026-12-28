package defpackage;
public final class pv2 implements Runnable {
    public final byte a;
    public final bw2 b;

    public pv2(bw2 bw2Var, byte b) {
        this.a = b;
        this.b = bw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw2 bw2Var = this.b;
        switch (b) {
            case 0:
                bw2Var.m0();
                return;
            case 1:
                if (bw2Var.N) {
                    bw2Var.d.d.requestFocus();
                    nm.J3(bw2Var.d.d);
                    return;
                }
                return;
            default:
                bw2Var.presentFragment(yv1.ra(bw2Var.L), true);
                return;
        }
    }
}
