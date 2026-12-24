package defpackage;
public final class g2 extends oz2 {
    public z2a a;
    public Object b;
    public final oq9 c;
    public int d;

    public g2(oq9 oq9Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = oq9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
