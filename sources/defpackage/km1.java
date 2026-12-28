package defpackage;
public final class km1 implements Runnable {
    public final byte a;
    public final om1 b;

    public km1(om1 om1Var, byte b) {
        this.a = b;
        this.b = om1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        om1 om1Var = this.b;
        switch (b) {
            case 0:
                lm1 lm1Var = om1Var.o0;
                if (lm1Var != null) {
                    lm1Var.z0(om1Var);
                    return;
                }
                return;
            default:
                om1Var.requestLayout();
                return;
        }
    }
}
