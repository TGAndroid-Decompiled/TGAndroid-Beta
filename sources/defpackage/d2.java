package defpackage;
public abstract class d2 implements iz2 {
    public final jz2 a;

    public d2(jz2 jz2Var) {
        this.a = jz2Var;
    }

    @Override
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override
    public iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override
    public final jz2 getKey() {
        return this.a;
    }

    @Override
    public kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }
}
