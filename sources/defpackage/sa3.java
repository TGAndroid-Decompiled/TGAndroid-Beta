package defpackage;
public final class sa3 extends oz2 {
    public Object a;
    public eb3 b;
    public es2 c;
    public Object d;
    public final eb3 e;
    public int f;

    public sa3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.e = eb3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
