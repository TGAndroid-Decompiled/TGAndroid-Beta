package defpackage;
public final class g2 extends rz2 {
    public a1a a;
    public Object b;
    public final uz8 c;
    public int d;

    public g2(uz8 uz8Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = uz8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
