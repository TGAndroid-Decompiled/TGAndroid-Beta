package defpackage;
public final class r1f extends re3 {
    public final h2f F;

    public r1f(h2f h2fVar) {
        this.F = h2fVar;
    }

    @Override
    public final void O() {
        this.F.b.invalidate();
    }

    @Override
    public final void P(ci9 ci9Var) {
        this.F.b.invalidate();
    }

    @Override
    public final boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4) {
        h2f h2fVar = this.F;
        sn8 sn8Var = h2fVar.x1;
        zmb zmbVar = h2fVar.Q1;
        if (zmbVar != null && ci9Var != ci9Var2 && ci9Var2.a == sn8Var && zmbVar.getParent() == sn8Var && h2fVar.Q1.getVisibility() == 0) {
            d(ci9Var);
            d(ci9Var2);
            return false;
        }
        return super.q(ci9Var, ci9Var2, ua9Var, i, i2, i3, i4);
    }
}
