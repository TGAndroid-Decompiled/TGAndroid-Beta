package defpackage;
public final class vj6 implements Runnable {
    public final byte a;
    public final lk6 b;

    public vj6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                lk6Var.C0();
                return;
            case 1:
                hq5 hq5Var = lk6Var.J;
                if (hq5Var != null) {
                    lk6Var.I.h(hq5Var);
                    lk6Var.J = null;
                    return;
                }
                return;
            case 2:
                lk6Var.F0();
                return;
            case 3:
                lk6Var.getLocationController().o(0, lk6Var.p0, true);
                lk6Var.y = false;
                return;
            case 4:
                k85 k85Var = lk6Var.I;
                if (k85Var != null) {
                    k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), lk6Var.w0());
                }
                if (!lk6Var.R.getRadiusSet()) {
                    double d = lk6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    ey3 ey3Var = lk6Var.O;
                    if (i > 0) {
                        ey3Var.I(d);
                    } else if (ey3Var != null) {
                        ey3Var.B();
                        lk6Var.O = null;
                    }
                }
                lk6Var.R = null;
                return;
            case 5:
                lk6Var.L0();
                return;
            case 6:
                lk6Var.L0();
                return;
            default:
                nm.h3(new vj6(lk6Var, (byte) 1));
                return;
        }
    }
}
