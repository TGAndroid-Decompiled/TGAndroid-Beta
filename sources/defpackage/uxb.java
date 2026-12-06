package defpackage;
public final class uxb implements byb {
    public boolean a;
    public final gw1 b;

    public uxb(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override
    public final boolean b() {
        return this.a;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void j(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Da;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }
}
