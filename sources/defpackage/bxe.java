package defpackage;
public final class bxe extends kxe {
    public final wu1 p2;
    public final boolean q2;

    public bxe(Object obj, wu1 wu1Var, boolean z) {
        super(obj, null, true);
        this.p2 = wu1Var;
        this.q2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        uu1 uu1Var = this.p2.Na;
        uu1Var.s(uu1Var.f, uu1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
