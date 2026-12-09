package defpackage;
public final class nyb extends dzb {
    public final kw1 m2;
    public final boolean n2;

    public nyb(Object obj, kw1 kw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = kw1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        iw1 iw1Var = this.m2.Da;
        iw1Var.r(iw1Var.f, iw1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
