package defpackage;
public abstract class d2 implements vx2 {
    public final wx2 a;

    public d2(wx2 wx2Var) {
        this.a = wx2Var;
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    @Override
    public vx2 get(wx2 wx2Var) {
        return cie.a(this, wx2Var);
    }

    @Override
    public final wx2 getKey() {
        return this.a;
    }

    @Override
    public xx2 minusKey(wx2 wx2Var) {
        return cie.b(this, wx2Var);
    }

    @Override
    public final xx2 plus(xx2 xx2Var) {
        return cie.c(this, xx2Var);
    }
}
