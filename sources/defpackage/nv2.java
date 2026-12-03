package defpackage;
public final class nv2 implements Runnable {
    public final byte a;
    public final zv2 b;

    public nv2(zv2 zv2Var, byte b) {
        this.a = b;
        this.b = zv2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv2 zv2Var = this.b;
        switch (b) {
            case 0:
                zv2Var.e0();
                return;
            case 1:
                if (zv2Var.K) {
                    zv2Var.d.d.requestFocus();
                    pl.G3(zv2Var.d.d);
                    return;
                }
                return;
            default:
                zv2Var.presentFragment(cw1.ga(zv2Var.I), true);
                return;
        }
    }
}
