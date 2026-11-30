package defpackage;
public final class qsb implements xsb {
    public boolean a;
    public final cv1 b;

    public qsb(cv1 cv1Var, boolean z) {
        this.b = cv1Var;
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
        av1 av1Var = this.b.Ca;
        av1Var.q(av1Var.f, av1Var.g, z, Boolean.valueOf(z2), false);
    }
}
