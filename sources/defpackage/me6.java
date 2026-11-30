package defpackage;
public final class me6 implements Runnable {
    public final byte a;
    public final df6 b;

    public me6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                df6Var.t0();
                return;
            case 1:
                vl5 vl5Var = df6Var.G;
                if (vl5Var != null) {
                    df6Var.F.h(vl5Var);
                    df6Var.G = null;
                    return;
                }
                return;
            case 2:
                df6Var.w0();
                return;
            case 3:
                df6Var.getLocationController().o(0, df6Var.m0, true);
                df6Var.y = false;
                return;
            case 4:
                p25 p25Var = df6Var.F;
                if (p25Var != null) {
                    p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), df6Var.n0());
                }
                if (!df6Var.O.getRadiusSet()) {
                    double d = df6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    ao4 ao4Var = df6Var.L;
                    if (i > 0) {
                        ao4Var.L0(d);
                    } else if (ao4Var != null) {
                        ao4Var.D0();
                        df6Var.L = null;
                    }
                }
                df6Var.O = null;
                return;
            case 5:
                df6Var.C0();
                return;
            case 6:
                df6Var.C0();
                return;
            default:
                hl.d3(new me6(df6Var, (byte) 1));
                return;
        }
    }
}
