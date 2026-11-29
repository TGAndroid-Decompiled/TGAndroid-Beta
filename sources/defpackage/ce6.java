package defpackage;
public final class ce6 implements Runnable {
    public final byte a;
    public final te6 b;

    public ce6(te6 te6Var, byte b) {
        this.a = b;
        this.b = te6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        te6 te6Var = this.b;
        switch (b) {
            case 0:
                te6Var.u0();
                return;
            case 1:
                ml5 ml5Var = te6Var.G;
                if (ml5Var != null) {
                    te6Var.F.h(ml5Var);
                    te6Var.G = null;
                    return;
                }
                return;
            case 2:
                te6Var.x0();
                return;
            case 3:
                te6Var.getLocationController().o(0, te6Var.m0, true);
                te6Var.y = false;
                return;
            case 4:
                p25 p25Var = te6Var.F;
                if (p25Var != null) {
                    p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), te6Var.o0());
                }
                if (!te6Var.O.getRadiusSet()) {
                    double d = te6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    pk4 pk4Var = te6Var.L;
                    if (i > 0) {
                        pk4Var.A(d);
                    } else if (pk4Var != null) {
                        pk4Var.y();
                        te6Var.L = null;
                    }
                }
                te6Var.O = null;
                return;
            case 5:
                te6Var.D0();
                return;
            case 6:
                te6Var.D0();
                return;
            default:
                hm.c3(new ce6(te6Var, (byte) 1));
                return;
        }
    }
}
