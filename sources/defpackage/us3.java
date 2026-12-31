package defpackage;
public final class us3 implements ux2 {
    public final ux2 a;
    public final Throwable b;

    public us3(ux2 ux2Var, Throwable th) {
        this.a = ux2Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, vu4 vu4Var) {
        return this.a.fold(obj, vu4Var);
    }

    @Override
    public final sx2 get(tx2 tx2Var) {
        return this.a.get(tx2Var);
    }

    @Override
    public final ux2 minusKey(tx2 tx2Var) {
        return this.a.minusKey(tx2Var);
    }

    @Override
    public final ux2 plus(ux2 ux2Var) {
        return this.a.plus(ux2Var);
    }
}
