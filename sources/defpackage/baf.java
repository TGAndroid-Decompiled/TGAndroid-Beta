package defpackage;
public final class baf extends ad3 {
    public final paf F;

    public baf(paf pafVar) {
        this.F = pafVar;
    }

    @Override
    public final void O() {
        this.F.b.invalidate();
    }

    @Override
    public final void P(rc9 rc9Var) {
        this.F.b.invalidate();
    }

    @Override
    public final boolean q(rc9 rc9Var, rc9 rc9Var2, n59 n59Var, int i, int i2, int i3, int i4) {
        paf pafVar = this.F;
        yi8 yi8Var = pafVar.x1;
        qfb qfbVar = pafVar.Q1;
        if (qfbVar != null && rc9Var != rc9Var2 && rc9Var2.a == yi8Var && qfbVar.getParent() == yi8Var && pafVar.Q1.getVisibility() == 0) {
            d(rc9Var);
            d(rc9Var2);
            return false;
        }
        return super.q(rc9Var, rc9Var2, n59Var, i, i2, i3, i4);
    }
}
