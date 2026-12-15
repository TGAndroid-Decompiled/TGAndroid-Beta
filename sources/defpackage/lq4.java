package defpackage;
public final class lq4 extends rz2 {
    public Object a;
    public int b;
    public final mq4 c;
    public Object d;
    public iq4 e;

    public lq4(mq4 mq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = mq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.g(null, this);
    }
}
