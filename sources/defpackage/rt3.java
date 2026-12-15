package defpackage;
public final class rt3 implements d03 {
    public final d03 a;
    public final Throwable b;

    public rt3(d03 d03Var, Throwable th) {
        this.a = d03Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, ew4 ew4Var) {
        return this.a.fold(obj, ew4Var);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return this.a.get(c03Var);
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return this.a.minusKey(c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return this.a.plus(d03Var);
    }
}
