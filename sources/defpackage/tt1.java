package defpackage;
public final class tt1 implements Runnable {
    public final byte a;
    public final ut1 b;

    public tt1(ut1 ut1Var, byte b) {
        this.a = b;
        this.b = ut1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut1 ut1Var = this.b;
        switch (b) {
            case 0:
                ys1 ys1Var = ut1Var.I.a0;
                if (ys1Var != null) {
                    ys1Var.n1();
                    return;
                }
                return;
            default:
                ys1 ys1Var2 = ut1Var.I.a0;
                if (ys1Var2 != null) {
                    ys1Var2.U0 = false;
                    xz1 xz1Var = ys1Var2.V0;
                    if (xz1Var != null) {
                        xz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
