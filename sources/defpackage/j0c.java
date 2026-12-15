package defpackage;
public final class j0c implements q0c {
    public boolean a;
    public final gw1 b;

    public j0c(gw1 gw1Var, boolean z) {
        this.b = gw1Var;
        this.a = z;
    }

    @Override
    public final void N(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        ew1 ew1Var = this.b.Ga;
        ew1Var.r(ew1Var.f, ew1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override
    public final boolean a() {
        return this.a;
    }

    @Override
    public final boolean p() {
        return true;
    }
}
