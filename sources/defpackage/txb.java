package defpackage;
public final class txb extends jyb {
    public final gw1 m2;
    public final boolean n2;

    public txb(Object obj, gw1 gw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = gw1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ew1 ew1Var = this.m2.Da;
        ew1Var.r(ew1Var.f, ew1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
