package defpackage;
public final class ui6 implements Runnable {
    public final byte a;
    public final lj6 b;

    public ui6(lj6 lj6Var, byte b) {
        this.a = b;
        this.b = lj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                lj6Var.v0();
                return;
            case 1:
                zp5 zp5Var = lj6Var.G;
                if (zp5Var != null) {
                    lj6Var.F.h(zp5Var);
                    lj6Var.G = null;
                    return;
                }
                return;
            case 2:
                lj6Var.y0();
                return;
            case 3:
                lj6Var.getLocationController().o(0, lj6Var.m0, true);
                lj6Var.y = false;
                return;
            case 4:
                q65 q65Var = lj6Var.F;
                if (q65Var != null) {
                    q65Var.n(bm.M(70.0f), 0, bm.M(70.0f), lj6Var.p0());
                }
                if (!lj6Var.O.getRadiusSet()) {
                    double d = lj6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    oq4 oq4Var = lj6Var.L;
                    if (i > 0) {
                        oq4Var.E(d);
                    } else if (oq4Var != null) {
                        oq4Var.B();
                        lj6Var.L = null;
                    }
                }
                lj6Var.O = null;
                return;
            case 5:
                lj6Var.E0();
                return;
            case 6:
                lj6Var.E0();
                return;
            default:
                bm.f3(new ui6(lj6Var, (byte) 1));
                return;
        }
    }
}
