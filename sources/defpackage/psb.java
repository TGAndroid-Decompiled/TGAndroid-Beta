package defpackage;
public final class psb extends ftb {
    public final cv1 m2;
    public final boolean n2;

    public psb(Object obj, cv1 cv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = cv1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        av1 av1Var = this.m2.Ca;
        av1Var.q(av1Var.f, av1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
