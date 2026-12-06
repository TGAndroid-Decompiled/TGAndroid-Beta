package defpackage;
public final class qv2 implements Runnable {
    public final byte a;
    public final dw2 b;

    public qv2(dw2 dw2Var, byte b) {
        this.a = b;
        this.b = dw2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                dw2Var.e0();
                return;
            case 1:
                if (dw2Var.K) {
                    dw2Var.d.d.requestFocus();
                    ul.G3(dw2Var.d.d);
                    return;
                }
                return;
            default:
                dw2Var.presentFragment(gw1.ga(dw2Var.I), true);
                return;
        }
    }
}
