package defpackage;
public final class rq4 extends rz2 {
    public sq4 a;
    public Object b;
    public final sq4 c;
    public int d;

    public rq4(sq4 sq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = sq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
