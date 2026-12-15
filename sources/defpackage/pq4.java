package defpackage;
public final class pq4 extends rz2 {
    public Object a;
    public int b;
    public final r37 c;
    public r37 d;
    public iq4 e;

    public pq4(r37 r37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = r37Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
