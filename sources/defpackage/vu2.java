package defpackage;
public final class vu2 implements Runnable {
    public final byte a;
    public final hv2 b;

    public vu2(hv2 hv2Var, byte b) {
        this.a = b;
        this.b = hv2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hv2 hv2Var = this.b;
        switch (b) {
            case 0:
                hv2Var.e0();
                return;
            case 1:
                if (hv2Var.K) {
                    hv2Var.d.d.requestFocus();
                    hm.E3(hv2Var.d.d);
                    return;
                }
                return;
            default:
                hv2Var.presentFragment(zv1.ha(hv2Var.I), true);
                return;
        }
    }
}
