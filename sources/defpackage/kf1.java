package defpackage;
public final class kf1 extends m8 {
    public final yf1 o;

    public kf1(yf1 yf1Var, jf1 jf1Var) {
        super(jf1Var, -2, -2);
        this.o = yf1Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yf1 yf1Var = this.o;
        if (yf1Var.H0 != this) {
            return;
        }
        w21.e();
        yf1Var.H0 = null;
    }
}
