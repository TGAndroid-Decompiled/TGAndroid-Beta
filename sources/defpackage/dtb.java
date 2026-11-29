package defpackage;
public final class dtb implements ktb {
    public boolean a;
    public final zv1 b;

    public dtb(zv1 zv1Var, boolean z) {
        this.b = zv1Var;
        this.a = z;
    }

    @Override
    public final boolean a() {
        return this.a;
    }

    @Override
    public final boolean s() {
        return true;
    }

    @Override
    public final void w(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        xv1 xv1Var = this.b.Ca;
        xv1Var.q(xv1Var.f, xv1Var.g, z, Boolean.valueOf(z2), false);
    }
}
