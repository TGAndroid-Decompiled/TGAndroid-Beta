package defpackage;
public final class kf6 implements Runnable {
    public final byte a;
    public final bg6 b;

    public kf6(bg6 bg6Var, byte b) {
        this.a = b;
        this.b = bg6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bg6 bg6Var = this.b;
        switch (b) {
            case 0:
                bg6Var.t0();
                return;
            case 1:
                tm5 tm5Var = bg6Var.G;
                if (tm5Var != null) {
                    bg6Var.F.h(tm5Var);
                    bg6Var.G = null;
                    return;
                }
                return;
            case 2:
                bg6Var.w0();
                return;
            case 3:
                bg6Var.getLocationController().o(0, bg6Var.m0, true);
                bg6Var.y = false;
                return;
            case 4:
                n35 n35Var = bg6Var.F;
                if (n35Var != null) {
                    n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), bg6Var.n0());
                }
                if (!bg6Var.O.getRadiusSet()) {
                    double d = bg6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    jl4 jl4Var = bg6Var.L;
                    if (i > 0) {
                        jl4Var.C(d);
                    } else if (jl4Var != null) {
                        jl4Var.z();
                        bg6Var.L = null;
                    }
                }
                bg6Var.O = null;
                return;
            case 5:
                bg6Var.C0();
                return;
            case 6:
                bg6Var.C0();
                return;
            default:
                gl.d3(new kf6(bg6Var, (byte) 1));
                return;
        }
    }
}
