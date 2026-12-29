package defpackage;
public final class f2 extends xy2 {
    public c2a a;
    public Object b;
    public final xa8 c;
    public int d;

    public f2(xa8 xa8Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = xa8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
