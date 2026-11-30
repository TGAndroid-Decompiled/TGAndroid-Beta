package defpackage;
public final class vp1 extends m8 {
    public final w79 o;
    public final cv1 p;

    public vp1(cv1 cv1Var, jf1 jf1Var, w79 w79Var) {
        super(jf1Var, -2, -2);
        this.p = cv1Var;
        this.o = w79Var;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        w79 w79Var = this.o;
        if (w79Var != null) {
            w79Var.a(z);
        }
    }

    @Override
    public final void dismiss() {
        d(true);
        cv1 cv1Var = this.p;
        if (cv1Var.i9 == this) {
            w21 w21Var = w21.x;
            w21 w21Var2 = cv1Var.C1;
            if (w21Var == w21Var2 && w21Var2 != null) {
                w21Var2.b();
                cv1Var.C1 = null;
            }
            cv1Var.i9 = null;
            cv1Var.n9 = null;
            cv1Var.m9 = null;
            cv1Var.C0.R = true;
            if (cv1Var.j9) {
                cv1Var.x6(false, true, 0.0f);
            } else {
                cv1Var.j9 = true;
            }
            pr1 pr1Var = cv1Var.a0;
            if (pr1Var != null && pr1Var.getEditField() != null) {
                cv1Var.a0.getEditField().setAllowDrawCursor(true);
            }
        }
    }
}
