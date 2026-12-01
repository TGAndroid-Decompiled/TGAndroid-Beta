package defpackage;
public final class jf6 implements Runnable {
    public final byte a;
    public final ag6 b;

    public jf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.t0();
                return;
            case 1:
                sm5 sm5Var = ag6Var.G;
                if (sm5Var != null) {
                    ag6Var.F.h(sm5Var);
                    ag6Var.G = null;
                    return;
                }
                return;
            case 2:
                ag6Var.w0();
                return;
            case 3:
                ag6Var.getLocationController().o(0, ag6Var.m0, true);
                ag6Var.y = false;
                return;
            case 4:
                m35 m35Var = ag6Var.F;
                if (m35Var != null) {
                    m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), ag6Var.n0());
                }
                if (!ag6Var.O.getRadiusSet()) {
                    double d = ag6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    jl4 jl4Var = ag6Var.L;
                    if (i > 0) {
                        jl4Var.C(d);
                    } else if (jl4Var != null) {
                        jl4Var.z();
                        ag6Var.L = null;
                    }
                }
                ag6Var.O = null;
                return;
            case 5:
                ag6Var.C0();
                return;
            case 6:
                ag6Var.C0();
                return;
            default:
                gl.d3(new jf6(ag6Var, (byte) 1));
                return;
        }
    }
}
