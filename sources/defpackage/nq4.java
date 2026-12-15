package defpackage;
public final class nq4 extends rz2 {
    public Object a;
    public int b;
    public final oq4 c;
    public Object d;
    public kq4 e;

    public nq4(oq4 oq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = oq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
