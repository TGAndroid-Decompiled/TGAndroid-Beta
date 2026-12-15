package defpackage;
public final class qq4 extends rz2 {
    public Object a;
    public int b;
    public final rq4 c;
    public rq4 d;
    public lq4 e;
    public g1a f;

    public qq4(rq4 rq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = rq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
