package defpackage;
public final class mv2 implements Runnable {
    public final byte a;
    public final yv2 b;

    public mv2(yv2 yv2Var, byte b) {
        this.a = b;
        this.b = yv2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv2 yv2Var = this.b;
        switch (b) {
            case 0:
                yv2Var.e0();
                return;
            case 1:
                if (yv2Var.K) {
                    yv2Var.d.d.requestFocus();
                    ol.F3(yv2Var.d.d);
                    return;
                }
                return;
            default:
                yv2Var.presentFragment(bw1.ga(yv2Var.I), true);
                return;
        }
    }
}
