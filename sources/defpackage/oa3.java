package defpackage;
public final class oa3 extends oz2 {
    public Object a;
    public int b;
    public final pa3 c;

    public oa3(pa3 pa3Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
