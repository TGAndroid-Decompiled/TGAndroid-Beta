package defpackage;
public final class cvb extends svb {
    public final ov1 m2;
    public final boolean n2;

    public cvb(Object obj, ov1 ov1Var, boolean z) {
        super(obj, null, true);
        this.m2 = ov1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        mv1 mv1Var = this.m2.Da;
        mv1Var.q(mv1Var.f, mv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
