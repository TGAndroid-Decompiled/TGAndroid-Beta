package defpackage;
public final class pg6 implements Runnable {
    public final byte a;
    public final gh6 b;

    public pg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                gh6Var.u0();
                return;
            case 1:
                vn5 vn5Var = gh6Var.G;
                if (vn5Var != null) {
                    gh6Var.F.h(vn5Var);
                    gh6Var.G = null;
                    return;
                }
                return;
            case 2:
                gh6Var.x0();
                return;
            case 3:
                gh6Var.getLocationController().o(0, gh6Var.m0, true);
                gh6Var.y = false;
                return;
            case 4:
                q45 q45Var = gh6Var.F;
                if (q45Var != null) {
                    q45Var.n(pl.M(70.0f), 0, pl.M(70.0f), gh6Var.o0());
                }
                if (!gh6Var.O.getRadiusSet()) {
                    double d = gh6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    nm4 nm4Var = gh6Var.L;
                    if (i > 0) {
                        nm4Var.C(d);
                    } else if (nm4Var != null) {
                        nm4Var.A();
                        gh6Var.L = null;
                    }
                }
                gh6Var.O = null;
                return;
            case 5:
                gh6Var.D0();
                return;
            case 6:
                gh6Var.D0();
                return;
            default:
                pl.e3(new pg6(gh6Var, (byte) 1));
                return;
        }
    }
}
