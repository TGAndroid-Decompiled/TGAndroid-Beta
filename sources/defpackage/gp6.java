package defpackage;
public final class gp6 implements Runnable {
    public final byte a;
    public final xp6 b;

    public gp6(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                xp6Var.C0();
                return;
            case 1:
                uv5 uv5Var = xp6Var.J;
                if (uv5Var != null) {
                    xp6Var.I.h(uv5Var);
                    xp6Var.J = null;
                    return;
                }
                return;
            case 2:
                xp6Var.F0();
                return;
            case 3:
                xp6Var.getLocationController().o(0, xp6Var.p0, true);
                xp6Var.y = false;
                return;
            case 4:
                mc5 mc5Var = xp6Var.I;
                if (mc5Var != null) {
                    mc5Var.n(an.M(70.0f), 0, an.M(70.0f), xp6Var.w0());
                }
                if (!xp6Var.R.getRadiusSet()) {
                    double d = xp6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    ti4 ti4Var = xp6Var.O;
                    if (i > 0) {
                        ti4Var.B(d);
                    } else if (ti4Var != null) {
                        ti4Var.z();
                        xp6Var.O = null;
                    }
                }
                xp6Var.R = null;
                return;
            case 5:
                xp6Var.L0();
                return;
            case 6:
                xp6Var.L0();
                return;
            default:
                an.h3(new gp6(xp6Var, (byte) 1));
                return;
        }
    }
}
