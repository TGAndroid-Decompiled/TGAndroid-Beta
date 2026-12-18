package defpackage;
public final class f2 extends w03 {
    public s8a a;
    public Object b;
    public final d99 c;
    public int d;

    public f2(d99 d99Var, v03 v03Var) {
        super(v03Var);
        this.c = d99Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
