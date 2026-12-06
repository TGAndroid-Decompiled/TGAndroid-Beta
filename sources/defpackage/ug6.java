package defpackage;
public final class ug6 implements Runnable {
    public final byte a;
    public final lh6 b;

    public ug6(lh6 lh6Var, byte b) {
        this.a = b;
        this.b = lh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh6 lh6Var = this.b;
        switch (b) {
            case 0:
                lh6Var.u0();
                return;
            case 1:
                bo5 bo5Var = lh6Var.G;
                if (bo5Var != null) {
                    lh6Var.F.h(bo5Var);
                    lh6Var.G = null;
                    return;
                }
                return;
            case 2:
                lh6Var.x0();
                return;
            case 3:
                lh6Var.getLocationController().o(0, lh6Var.m0, true);
                lh6Var.y = false;
                return;
            case 4:
                w45 w45Var = lh6Var.F;
                if (w45Var != null) {
                    w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), lh6Var.o0());
                }
                if (!lh6Var.O.getRadiusSet()) {
                    double d = lh6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    xp4 xp4Var = lh6Var.L;
                    if (i > 0) {
                        xp4Var.I(d);
                    } else if (xp4Var != null) {
                        xp4Var.C();
                        lh6Var.L = null;
                    }
                }
                lh6Var.O = null;
                return;
            case 5:
                lh6Var.D0();
                return;
            case 6:
                lh6Var.D0();
                return;
            default:
                ul.e3(new ug6(lh6Var, (byte) 1));
                return;
        }
    }
}
