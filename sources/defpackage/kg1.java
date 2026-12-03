package defpackage;
public final class kg1 extends m8 {
    public final yg1 o;

    public kg1(yg1 yg1Var, jg1 jg1Var) {
        super(jg1Var, -2, -2);
        this.o = yg1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yg1 yg1Var = this.o;
        if (yg1Var.H0 != this) {
            return;
        }
        u31.e();
        yg1Var.H0 = null;
    }
}
