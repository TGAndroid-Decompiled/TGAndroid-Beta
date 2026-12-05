package defpackage;
public abstract class d2 implements hz2 {
    public final iz2 a;

    public d2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(obj, this);
    }

    @Override
    public hz2 get(iz2 iz2Var) {
        return yle.a(this, iz2Var);
    }

    @Override
    public final iz2 getKey() {
        return this.a;
    }

    @Override
    public jz2 minusKey(iz2 iz2Var) {
        return yle.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return yle.c(this, jz2Var);
    }
}
