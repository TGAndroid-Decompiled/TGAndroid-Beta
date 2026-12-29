package defpackage;
public final class da3 extends xy2 {
    public Object a;
    public pa3 b;
    public sr2 c;
    public Object d;
    public final pa3 e;
    public int f;

    public da3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
