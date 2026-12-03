package defpackage;
public final class g2 extends xy2 {
    public px9 a;
    public Object b;
    public final u59 c;
    public int d;

    public g2(u59 u59Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = u59Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
