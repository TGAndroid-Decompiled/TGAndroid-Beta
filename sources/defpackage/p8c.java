package defpackage;
public final class p8c extends f9c {
    public final zw1 p2;
    public final boolean q2;

    public p8c(Object obj, zw1 zw1Var, boolean z) {
        super(obj, null, true);
        this.p2 = zw1Var;
        this.q2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        xw1 xw1Var = this.p2.Ka;
        xw1Var.r(xw1Var.f, xw1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
