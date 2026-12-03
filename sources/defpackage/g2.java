package defpackage;
public final class g2 extends yy2 {
    public qx9 a;
    public Object b;
    public final v59 c;
    public int d;

    public g2(v59 v59Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = v59Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
