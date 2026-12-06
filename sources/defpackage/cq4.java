package defpackage;
public final class cq4 extends cz2 {
    public dq4 a;
    public Object b;
    public Object c;
    public final dq4 d;
    public int e;

    public cq4(dq4 dq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.d = dq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
