package defpackage;
public final class lj6 implements Runnable {
    public final byte a;
    public final ck6 b;

    public lj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ck6Var.v0();
                return;
            case 1:
                pq5 pq5Var = ck6Var.G;
                if (pq5Var != null) {
                    ck6Var.F.h(pq5Var);
                    ck6Var.G = null;
                    return;
                }
                return;
            case 2:
                ck6Var.y0();
                return;
            case 3:
                ck6Var.getLocationController().o(0, ck6Var.m0, true);
                ck6Var.y = false;
                return;
            case 4:
                d75 d75Var = ck6Var.F;
                if (d75Var != null) {
                    d75Var.n(bm.M(70.0f), 0, bm.M(70.0f), ck6Var.p0());
                }
                if (!ck6Var.O.getRadiusSet()) {
                    double d = ck6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    fn4 fn4Var = ck6Var.L;
                    if (i > 0) {
                        fn4Var.E(d);
                    } else if (fn4Var != null) {
                        fn4Var.C();
                        ck6Var.L = null;
                    }
                }
                ck6Var.O = null;
                return;
            case 5:
                ck6Var.E0();
                return;
            case 6:
                ck6Var.E0();
                return;
            default:
                bm.g3(new lj6(ck6Var, (byte) 1));
                return;
        }
    }
}
