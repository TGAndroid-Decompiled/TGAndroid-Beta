package defpackage;
public final class kp6 implements Runnable {
    public final byte a;
    public final bq6 b;

    public kp6(bq6 bq6Var, byte b) {
        this.a = b;
        this.b = bq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bq6 bq6Var = this.b;
        switch (b) {
            case 0:
                bq6Var.C0();
                return;
            case 1:
                zv5 zv5Var = bq6Var.J;
                if (zv5Var != null) {
                    bq6Var.I.h(zv5Var);
                    bq6Var.J = null;
                    return;
                }
                return;
            case 2:
                bq6Var.F0();
                return;
            case 3:
                bq6Var.getLocationController().o(0, bq6Var.p0, true);
                bq6Var.y = false;
                return;
            case 4:
                pc5 pc5Var = bq6Var.I;
                if (pc5Var != null) {
                    pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), bq6Var.w0());
                }
                if (!bq6Var.R.getRadiusSet()) {
                    double d = bq6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    yi4 yi4Var = bq6Var.O;
                    if (i > 0) {
                        yi4Var.C(d);
                    } else if (yi4Var != null) {
                        yi4Var.z();
                        bq6Var.O = null;
                    }
                }
                bq6Var.R = null;
                return;
            case 5:
                bq6Var.L0();
                return;
            case 6:
                bq6Var.L0();
                return;
            default:
                cn.g3(new kp6(bq6Var, (byte) 1));
                return;
        }
    }
}
