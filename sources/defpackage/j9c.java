package defpackage;
public final class j9c implements q9c {
    public boolean a;
    public final wx1 b;

    public j9c(wx1 wx1Var, boolean z) {
        this.b = wx1Var;
        this.a = z;
    }

    @Override
    public final boolean a() {
        return this.a;
    }

    @Override
    public final boolean o() {
        return true;
    }

    @Override
    public final void u(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ux1 ux1Var = this.b.Ma;
        ux1Var.s(ux1Var.f, ux1Var.g, z, Boolean.valueOf(z2), false);
    }
}
