package defpackage;
public final class eg6 implements Runnable {
    public final byte a;
    public final vg6 b;

    public eg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.u0();
                return;
            case 1:
                nn5 nn5Var = vg6Var.G;
                if (nn5Var != null) {
                    vg6Var.F.h(nn5Var);
                    vg6Var.G = null;
                    return;
                }
                return;
            case 2:
                vg6Var.x0();
                return;
            case 3:
                vg6Var.getLocationController().o(0, vg6Var.m0, true);
                vg6Var.y = false;
                return;
            case 4:
                h45 h45Var = vg6Var.F;
                if (h45Var != null) {
                    h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), vg6Var.o0());
                }
                if (!vg6Var.O.getRadiusSet()) {
                    double d = vg6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    em4 em4Var = vg6Var.L;
                    if (i > 0) {
                        em4Var.C(d);
                    } else if (em4Var != null) {
                        em4Var.A();
                        vg6Var.L = null;
                    }
                }
                vg6Var.O = null;
                return;
            case 5:
                vg6Var.D0();
                return;
            case 6:
                vg6Var.D0();
                return;
            default:
                ol.d3(new eg6(vg6Var, (byte) 1));
                return;
        }
    }
}
