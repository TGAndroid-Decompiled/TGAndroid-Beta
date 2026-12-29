package defpackage;
public final class lm1 implements Runnable {
    public final byte a;
    public final pm1 b;

    public lm1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                mm1 mm1Var = pm1Var.o0;
                if (mm1Var != null) {
                    mm1Var.A0(pm1Var);
                    return;
                }
                return;
            default:
                pm1Var.requestLayout();
                return;
        }
    }
}
