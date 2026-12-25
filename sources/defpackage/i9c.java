package defpackage;
public final class i9c extends y9c {
    public final wx1 p2;
    public final boolean q2;

    public i9c(Object obj, wx1 wx1Var, boolean z) {
        super(obj, null, true);
        this.p2 = wx1Var;
        this.q2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        ux1 ux1Var = this.p2.Ma;
        ux1Var.s(ux1Var.f, ux1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
