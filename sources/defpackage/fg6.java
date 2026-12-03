package defpackage;
public final class fg6 implements Runnable {
    public final byte a;
    public final wg6 b;

    public fg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.u0();
                return;
            case 1:
                on5 on5Var = wg6Var.G;
                if (on5Var != null) {
                    wg6Var.F.h(on5Var);
                    wg6Var.G = null;
                    return;
                }
                return;
            case 2:
                wg6Var.x0();
                return;
            case 3:
                wg6Var.getLocationController().o(0, wg6Var.m0, true);
                wg6Var.y = false;
                return;
            case 4:
                i45 i45Var = wg6Var.F;
                if (i45Var != null) {
                    i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), wg6Var.o0());
                }
                if (!wg6Var.O.getRadiusSet()) {
                    double d = wg6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    em4 em4Var = wg6Var.L;
                    if (i > 0) {
                        em4Var.C(d);
                    } else if (em4Var != null) {
                        em4Var.A();
                        wg6Var.L = null;
                    }
                }
                wg6Var.O = null;
                return;
            case 5:
                wg6Var.D0();
                return;
            case 6:
                wg6Var.D0();
                return;
            default:
                pl.e3(new fg6(wg6Var, (byte) 1));
                return;
        }
    }
}
