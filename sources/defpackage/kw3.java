package defpackage;
public final class kw3 implements i13 {
    public final i13 a;
    public final Throwable b;

    public kw3(i13 i13Var, Throwable th) {
        this.a = i13Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, l05 l05Var) {
        return this.a.fold(obj, l05Var);
    }

    @Override
    public final g13 get(h13 h13Var) {
        return this.a.get(h13Var);
    }

    @Override
    public final i13 minusKey(h13 h13Var) {
        return this.a.minusKey(h13Var);
    }

    @Override
    public final i13 plus(i13 i13Var) {
        return this.a.plus(i13Var);
    }
}
