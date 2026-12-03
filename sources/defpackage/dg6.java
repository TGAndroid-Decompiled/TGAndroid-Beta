package defpackage;
public final class dg6 implements Runnable {
    public final byte a;
    public final ug6 b;

    public dg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.u0();
                return;
            case 1:
                mn5 mn5Var = ug6Var.G;
                if (mn5Var != null) {
                    ug6Var.F.h(mn5Var);
                    ug6Var.G = null;
                    return;
                }
                return;
            case 2:
                ug6Var.x0();
                return;
            case 3:
                ug6Var.getLocationController().o(0, ug6Var.m0, true);
                ug6Var.y = false;
                return;
            case 4:
                g45 g45Var = ug6Var.F;
                if (g45Var != null) {
                    g45Var.n(ol.M(70.0f), 0, ol.M(70.0f), ug6Var.o0());
                }
                if (!ug6Var.O.getRadiusSet()) {
                    double d = ug6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    dm4 dm4Var = ug6Var.L;
                    if (i > 0) {
                        dm4Var.C(d);
                    } else if (dm4Var != null) {
                        dm4Var.A();
                        ug6Var.L = null;
                    }
                }
                ug6Var.O = null;
                return;
            case 5:
                ug6Var.D0();
                return;
            case 6:
                ug6Var.D0();
                return;
            default:
                ol.d3(new dg6(ug6Var, (byte) 1));
                return;
        }
    }
}
