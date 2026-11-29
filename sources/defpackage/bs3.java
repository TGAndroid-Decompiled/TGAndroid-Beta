package defpackage;
public final class bs3 implements sy2 {
    public final sy2 a;
    public final Throwable b;

    public bs3(sy2 sy2Var, Throwable th) {
        this.a = sy2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return this.a.fold(obj, kt4Var);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        return this.a.get(ry2Var);
    }

    @Override
    public final sy2 minusKey(ry2 ry2Var) {
        return this.a.minusKey(ry2Var);
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        return this.a.plus(sy2Var);
    }
}
