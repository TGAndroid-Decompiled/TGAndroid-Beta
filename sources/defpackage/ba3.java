package defpackage;
public final class ba3 extends yy2 {
    public oa3 a;
    public zn7 b;
    public Object c;
    public final oa3 d;
    public int e;

    public ba3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.d = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
