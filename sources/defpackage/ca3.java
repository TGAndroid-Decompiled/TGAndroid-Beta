package defpackage;
public final class ca3 extends yy2 {
    public Object a;
    public oa3 b;
    public mr2 c;
    public Object d;
    public final oa3 e;
    public int f;

    public ca3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.e = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
