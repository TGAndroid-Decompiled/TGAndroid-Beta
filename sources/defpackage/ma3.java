package defpackage;
public final class ma3 extends yy2 {
    public xd9 a;
    public Object b;
    public final oa3 c;
    public int d;

    public ma3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.c = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
