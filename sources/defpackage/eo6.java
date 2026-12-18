package defpackage;
public final class eo6 implements Runnable {
    public final byte a;
    public final vo6 b;

    public eo6(vo6 vo6Var, byte b) {
        this.a = b;
        this.b = vo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo6 vo6Var = this.b;
        switch (b) {
            case 0:
                vo6Var.C0();
                return;
            case 1:
                wu5 wu5Var = vo6Var.J;
                if (wu5Var != null) {
                    vo6Var.I.h(wu5Var);
                    vo6Var.J = null;
                    return;
                }
                return;
            case 2:
                vo6Var.F0();
                return;
            case 3:
                vo6Var.getLocationController().o(0, vo6Var.p0, true);
                vo6Var.y = false;
                return;
            case 4:
                jb5 jb5Var = vo6Var.I;
                if (jb5Var != null) {
                    jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), vo6Var.v0());
                }
                if (!vo6Var.R.getRadiusSet()) {
                    double d = vo6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    bb4 bb4Var = vo6Var.O;
                    if (i > 0) {
                        bb4Var.C(d);
                    } else if (bb4Var != null) {
                        bb4Var.A();
                        vo6Var.O = null;
                    }
                }
                vo6Var.R = null;
                return;
            case 5:
                vo6Var.L0();
                return;
            case 6:
                vo6Var.L0();
                return;
            default:
                cm.f3(new eo6(vo6Var, (byte) 1));
                return;
        }
    }
}
