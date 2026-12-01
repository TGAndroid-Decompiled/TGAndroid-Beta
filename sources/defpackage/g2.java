package defpackage;
public final class g2 extends ey2 {
    public zw9 a;
    public Object b;
    public final qu8 c;
    public int d;

    public g2(qu8 qu8Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = qu8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
