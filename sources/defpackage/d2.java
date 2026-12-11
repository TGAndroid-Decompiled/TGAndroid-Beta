package defpackage;
public abstract class d2 implements oz2 {
    public final pz2 a;

    public d2(pz2 pz2Var) {
        this.a = pz2Var;
    }

    @Override
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(obj, this);
    }

    @Override
    public oz2 get(pz2 pz2Var) {
        return pme.a(this, pz2Var);
    }

    @Override
    public final pz2 getKey() {
        return this.a;
    }

    @Override
    public qz2 minusKey(pz2 pz2Var) {
        return pme.b(this, pz2Var);
    }

    @Override
    public final qz2 plus(qz2 qz2Var) {
        return pme.c(this, qz2Var);
    }
}
