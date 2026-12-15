package defpackage;
public final class g2 extends rz2 {
    public g1a a;
    public Object b;
    public final c09 c;
    public int d;

    public g2(c09 c09Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = c09Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
