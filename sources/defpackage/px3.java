package defpackage;
public final class px3 implements i23 {
    public final i23 a;
    public final Throwable b;

    public px3(i23 i23Var, Throwable th) {
        this.a = i23Var;
        this.b = th;
    }

    @Override
    public final Object fold(Object obj, o15 o15Var) {
        return this.a.fold(obj, o15Var);
    }

    @Override
    public final g23 get(h23 h23Var) {
        return this.a.get(h23Var);
    }

    @Override
    public final i23 minusKey(h23 h23Var) {
        return this.a.minusKey(h23Var);
    }

    @Override
    public final i23 plus(i23 i23Var) {
        return this.a.plus(i23Var);
    }
}
