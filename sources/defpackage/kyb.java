package defpackage;
public final class kyb implements ryb {
    public boolean a;
    public final hw1 b;

    public kyb(hw1 hw1Var, boolean z) {
        this.b = hw1Var;
        this.a = z;
    }

    @Override
    public final boolean b() {
        return this.a;
    }

    @Override
    public final boolean t() {
        return true;
    }

    @Override
    public final void y(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        fw1 fw1Var = this.b.Ha;
        fw1Var.r(fw1Var.f, fw1Var.g, z, Boolean.valueOf(z2), false);
    }
}
