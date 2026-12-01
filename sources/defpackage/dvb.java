package defpackage;
public final class dvb implements kvb {
    public boolean a;
    public final ov1 b;

    public dvb(ov1 ov1Var, boolean z) {
        this.b = ov1Var;
        this.a = z;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void K(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        mv1 mv1Var = this.b.Da;
        mv1Var.q(mv1Var.f, mv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override
    public final boolean b() {
        return this.a;
    }
}
