package defpackage;
public final class hd6 implements Runnable {
    public final byte a;
    public final yd6 b;

    public hd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                yd6Var.s0();
                return;
            case 1:
                rk5 rk5Var = yd6Var.G;
                if (rk5Var != null) {
                    yd6Var.F.h(rk5Var);
                    yd6Var.G = null;
                    return;
                }
                return;
            case 2:
                yd6Var.w0();
                return;
            case 3:
                yd6Var.getLocationController().o(0, yd6Var.m0, true);
                yd6Var.y = false;
                return;
            case 4:
                u15 u15Var = yd6Var.F;
                if (u15Var != null) {
                    u15Var.n(gl.M(70.0f), 0, gl.M(70.0f), yd6Var.m0());
                }
                if (!yd6Var.O.getRadiusSet()) {
                    double d = yd6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    vn4 vn4Var = yd6Var.L;
                    if (i > 0) {
                        vn4Var.R0(d);
                    } else if (vn4Var != null) {
                        vn4Var.H0();
                        yd6Var.L = null;
                    }
                }
                yd6Var.O = null;
                return;
            case 5:
                yd6Var.C0();
                return;
            case 6:
                yd6Var.C0();
                return;
            default:
                gl.d3(new hd6(yd6Var, (byte) 1));
                return;
        }
    }
}
