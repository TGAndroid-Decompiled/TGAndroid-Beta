package defpackage;
public final class g2 extends xy2 {
    public xy9 a;
    public Object b;
    public final ct8 c;
    public int d;

    public g2(ct8 ct8Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = ct8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
