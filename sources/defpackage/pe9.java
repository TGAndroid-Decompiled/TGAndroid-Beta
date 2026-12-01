package defpackage;
public final class pe9 extends ey2 {
    public in7 a;
    public Object b;
    public final qe9 c;
    public int d;

    public pe9(qe9 qe9Var, ey2 ey2Var) {
        super(ey2Var);
        this.c = qe9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
