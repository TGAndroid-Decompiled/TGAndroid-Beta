package defpackage;
public final class ft3 implements tz2 {
    public final tz2 a;
    public final Throwable b;

    public ft3(tz2 tz2Var, Throwable th) {
        this.a = tz2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return this.a.fold(obj, tv4Var);
    }

    @Override
    public final rz2 get(sz2 sz2Var) {
        return this.a.get(sz2Var);
    }

    @Override
    public final tz2 minusKey(sz2 sz2Var) {
        return this.a.minusKey(sz2Var);
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        return this.a.plus(tz2Var);
    }
}
