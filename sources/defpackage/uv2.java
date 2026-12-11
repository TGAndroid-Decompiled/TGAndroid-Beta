package defpackage;
public final class uv2 implements Runnable {
    public final byte a;
    public final gw2 b;

    public uv2(gw2 gw2Var, byte b) {
        this.a = b;
        this.b = gw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw2 gw2Var = this.b;
        switch (b) {
            case 0:
                gw2Var.f0();
                return;
            case 1:
                if (gw2Var.K) {
                    gw2Var.d.d.requestFocus();
                    am.H3(gw2Var.d.d);
                    return;
                }
                return;
            default:
                gw2Var.presentFragment(hw1.ha(gw2Var.I), true);
                return;
        }
    }
}
