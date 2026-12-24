package defpackage;
public final class np6 implements Runnable {
    public final byte a;
    public final eq6 b;

    public np6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                eq6Var.C0();
                return;
            case 1:
                dw5 dw5Var = eq6Var.J;
                if (dw5Var != null) {
                    eq6Var.I.h(dw5Var);
                    eq6Var.J = null;
                    return;
                }
                return;
            case 2:
                eq6Var.F0();
                return;
            case 3:
                eq6Var.getLocationController().o(0, eq6Var.p0, true);
                eq6Var.y = false;
                return;
            case 4:
                sc5 sc5Var = eq6Var.I;
                if (sc5Var != null) {
                    sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), eq6Var.w0());
                }
                if (!eq6Var.R.getRadiusSet()) {
                    double d = eq6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    aj4 aj4Var = eq6Var.O;
                    if (i > 0) {
                        aj4Var.C(d);
                    } else if (aj4Var != null) {
                        aj4Var.z();
                        eq6Var.O = null;
                    }
                }
                eq6Var.R = null;
                return;
            case 5:
                eq6Var.L0();
                return;
            case 6:
                eq6Var.L0();
                return;
            default:
                cn.g3(new np6(eq6Var, (byte) 1));
                return;
        }
    }
}
