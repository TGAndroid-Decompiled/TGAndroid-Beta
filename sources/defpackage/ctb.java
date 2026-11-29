package defpackage;
public final class ctb extends stb {
    public final zv1 m2;
    public final boolean n2;

    public ctb(Object obj, zv1 zv1Var, boolean z) {
        super(obj, null, true);
        this.m2 = zv1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        xv1 xv1Var = this.m2.Ca;
        xv1Var.q(xv1Var.f, xv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
