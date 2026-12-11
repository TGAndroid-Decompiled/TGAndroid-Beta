package defpackage;
public final class nv1 extends u11 {
    public final td2 d;
    public final rv1 e;

    public nv1(rv1 rv1Var, td2 td2Var) {
        this.e = rv1Var;
        this.d = td2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            am.g3(new jq1(this.e.a, (byte) 8), 250L);
        }
    }

    @Override
    public final void d() {
        hw1 hw1Var = this.e.a;
        td2 td2Var = this.d;
        hw1Var.yc = td2Var.getMessageObject().f1();
        hw1Var.zc = 2;
        hw1Var.Ac = null;
        td2Var.invalidate();
    }
}
