package defpackage;
public final class oyb implements vyb {
    public boolean a;
    public final kw1 b;

    public oyb(kw1 kw1Var, boolean z) {
        this.b = kw1Var;
        this.a = z;
    }

    @Override
    public final void C(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        iw1 iw1Var = this.b.Da;
        iw1Var.r(iw1Var.f, iw1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override
    public final boolean b() {
        return this.a;
    }

    @Override
    public final boolean s() {
        return true;
    }
}
