package defpackage;
public final class nq4 extends oz2 {
    public Object a;
    public int b;
    public final oq4 c;
    public Object d;
    public kq4 e;

    public nq4(oq4 oq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = oq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
