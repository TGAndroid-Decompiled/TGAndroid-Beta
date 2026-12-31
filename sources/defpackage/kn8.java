package defpackage;
public final class kn8 implements Runnable {
    public final byte a;
    public final sn8 b;

    public kn8(sn8 sn8Var, boolean z) {
        this.a = (byte) 0;
        this.b = sn8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sn8 sn8Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new kn8(sn8Var, (byte) 3));
                hc2 hc2Var = sn8Var.P;
                if (hc2Var != null) {
                    hc2Var.setVisibility(0);
                    hc2 hc2Var2 = sn8Var.P;
                    hc2Var2.j6 = null;
                    hc2Var2.invalidate();
                }
                xt1 xt1Var = sn8Var.i0;
                if (xt1Var != null) {
                    pm.h3(xt1Var);
                    sn8Var.i0 = null;
                    return;
                }
                return;
            case 1:
                sn8Var.b(false);
                return;
            case 2:
                sn8Var.b(false);
                return;
            default:
                sn8Var.c();
                return;
        }
    }

    public kn8(sn8 sn8Var, byte b) {
        this.a = b;
        this.b = sn8Var;
    }
}
