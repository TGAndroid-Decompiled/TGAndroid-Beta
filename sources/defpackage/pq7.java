package defpackage;
public final class pq7 extends oz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final rq7 e;
    public int f;

    public pq7(rq7 rq7Var, nz2 nz2Var) {
        super(nz2Var);
        this.e = rq7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
