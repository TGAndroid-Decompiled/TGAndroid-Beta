package defpackage;
public final class pq4 extends oz2 {
    public Object a;
    public int b;
    public final fn4 c;
    public fn4 d;
    public kq4 e;
    public z2a f;

    public pq4(fn4 fn4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = fn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
