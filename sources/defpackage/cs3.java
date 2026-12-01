package defpackage;
public final class cs3 implements qy2 {
    public final qy2 a;
    public final Throwable b;

    public cs3(qy2 qy2Var, Throwable th) {
        this.a = qy2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, hu4 hu4Var) {
        return this.a.fold(obj, hu4Var);
    }

    @Override
    public final oy2 get(py2 py2Var) {
        return this.a.get(py2Var);
    }

    @Override
    public final qy2 minusKey(py2 py2Var) {
        return this.a.minusKey(py2Var);
    }

    @Override
    public final qy2 plus(qy2 qy2Var) {
        return this.a.plus(qy2Var);
    }
}
