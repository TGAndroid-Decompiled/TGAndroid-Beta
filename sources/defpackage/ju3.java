package defpackage;
public final class ju3 implements hz2 {
    public final hz2 a;
    public final Throwable b;

    public ju3(hz2 hz2Var, Throwable th) {
        this.a = hz2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, kx4 kx4Var) {
        return this.a.fold(obj, kx4Var);
    }

    @Override
    public final fz2 get(gz2 gz2Var) {
        return this.a.get(gz2Var);
    }

    @Override
    public final hz2 minusKey(gz2 gz2Var) {
        return this.a.minusKey(gz2Var);
    }

    @Override
    public final hz2 plus(hz2 hz2Var) {
        return this.a.plus(hz2Var);
    }
}
