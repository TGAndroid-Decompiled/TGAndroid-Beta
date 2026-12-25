package defpackage;
public final class ev1 implements Runnable {
    public final byte a;
    public final fv1 b;

    public ev1(fv1 fv1Var, byte b) {
        this.a = b;
        this.b = fv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fv1 fv1Var = this.b;
        switch (b) {
            case 0:
                ju1 ju1Var = fv1Var.L.e0;
                if (ju1Var != null) {
                    ju1Var.X0 = false;
                    o12 o12Var = ju1Var.Y0;
                    if (o12Var != null) {
                        o12Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                ju1 ju1Var2 = fv1Var.L.e0;
                if (ju1Var2 != null) {
                    ju1Var2.u1();
                    return;
                }
                return;
        }
    }
}
