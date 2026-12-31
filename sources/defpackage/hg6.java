package defpackage;
public final class hg6 implements Runnable {
    public final byte a;
    public final vg6 b;

    public hg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.B0();
                return;
            case 1:
                bn5 bn5Var = vg6Var.J;
                if (bn5Var != null) {
                    vg6Var.I.h(bn5Var);
                    vg6Var.J = null;
                    return;
                }
                return;
            case 2:
                vg6Var.E0();
                return;
            case 3:
                vg6Var.getLocationController().o(0, vg6Var.p0, true);
                vg6Var.y = false;
                return;
            case 4:
                p55 p55Var = vg6Var.I;
                if (p55Var != null) {
                    p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), vg6Var.v0());
                }
                if (!vg6Var.R.getRadiusSet()) {
                    double d = vg6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    oj3 oj3Var = vg6Var.O;
                    if (i > 0) {
                        oj3Var.y(d);
                    } else if (oj3Var != null) {
                        oj3Var.t();
                        vg6Var.O = null;
                    }
                }
                vg6Var.R = null;
                return;
            case 5:
                vg6Var.L0();
                return;
            case 6:
                vg6Var.L0();
                return;
            default:
                pm.h3(new hg6(vg6Var, (byte) 1));
                return;
        }
    }
}
