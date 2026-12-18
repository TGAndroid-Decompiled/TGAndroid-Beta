package defpackage;
public final class q8c implements x8c {
    public boolean a;
    public final zw1 b;

    public q8c(zw1 zw1Var, boolean z) {
        this.b = zw1Var;
        this.a = z;
    }

    @Override
    public final boolean a() {
        return this.a;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void m(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        xw1 xw1Var = this.b.Ka;
        xw1Var.r(xw1Var.f, xw1Var.g, z, Boolean.valueOf(z2), false);
    }
}
