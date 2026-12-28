package defpackage;
public final class aj6 implements Runnable {
    public final byte a;
    public final qj6 b;

    public aj6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.C0();
                return;
            case 1:
                fq5 fq5Var = qj6Var.J;
                if (fq5Var != null) {
                    qj6Var.I.h(fq5Var);
                    qj6Var.J = null;
                    return;
                }
                return;
            case 2:
                qj6Var.F0();
                return;
            case 3:
                qj6Var.getLocationController().o(0, qj6Var.p0, true);
                qj6Var.y = false;
                return;
            case 4:
                j85 j85Var = qj6Var.I;
                if (j85Var != null) {
                    j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), qj6Var.w0());
                }
                if (!qj6Var.R.getRadiusSet()) {
                    double d = qj6Var.P;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    dy3 dy3Var = qj6Var.O;
                    if (i > 0) {
                        dy3Var.I(d);
                    } else if (dy3Var != null) {
                        dy3Var.B();
                        qj6Var.O = null;
                    }
                }
                qj6Var.R = null;
                return;
            case 5:
                qj6Var.L0();
                return;
            case 6:
                qj6Var.L0();
                return;
            default:
                nm.h3(new aj6(qj6Var, (byte) 1));
                return;
        }
    }
}
