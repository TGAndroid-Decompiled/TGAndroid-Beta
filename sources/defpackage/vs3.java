package defpackage;
public final class vs3 implements jz2 {
    public final jz2 a;
    public final Throwable b;

    public vs3(jz2 jz2Var, Throwable th) {
        this.a = jz2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, av4 av4Var) {
        return this.a.fold(obj, av4Var);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return this.a.get(iz2Var);
    }

    @Override
    public final jz2 minusKey(iz2 iz2Var) {
        return this.a.minusKey(iz2Var);
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return this.a.plus(jz2Var);
    }
}
