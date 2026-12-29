package defpackage;
public final class s7f implements hz2, iz2 {
    public static final s7f a = new Object();

    @Override
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(obj, this);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return ghh.a(this, iz2Var);
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return ghh.b(this, iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return ghh.c(this, jz2Var);
    }

    @Override
    public final iz2 getKey() {
        return this;
    }
}
