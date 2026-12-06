package defpackage;
public final class g2 extends cz2 {
    public iz9 a;
    public Object b;
    public final he9 c;
    public int d;

    public g2(he9 he9Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = he9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
