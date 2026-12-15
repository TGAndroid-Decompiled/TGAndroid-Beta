package defpackage;
public final class gw2 implements Runnable {
    public final byte a;
    public final tw2 b;

    public gw2(tw2 tw2Var, byte b) {
        this.a = b;
        this.b = tw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tw2 tw2Var = this.b;
        switch (b) {
            case 0:
                tw2Var.f0();
                return;
            case 1:
                if (tw2Var.K) {
                    tw2Var.d.d.requestFocus();
                    bm.H3(tw2Var.d.d);
                    return;
                }
                return;
            default:
                tw2Var.presentFragment(gw1.da(tw2Var.I), true);
                return;
        }
    }
}
