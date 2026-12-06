package defpackage;
public final class bt3 implements oz2 {
    public final oz2 a;
    public final Throwable b;

    public bt3(oz2 oz2Var, Throwable th) {
        this.a = oz2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, ov4 ov4Var) {
        return this.a.fold(obj, ov4Var);
    }

    @Override
    public final mz2 get(nz2 nz2Var) {
        return this.a.get(nz2Var);
    }

    @Override
    public final oz2 minusKey(nz2 nz2Var) {
        return this.a.minusKey(nz2Var);
    }

    @Override
    public final oz2 plus(oz2 oz2Var) {
        return this.a.plus(oz2Var);
    }
}
