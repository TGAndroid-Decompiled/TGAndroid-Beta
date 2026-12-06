package defpackage;
public final class ca3 extends cz2 {
    public Object a;
    public int b;
    public final da3 c;

    public ca3(da3 da3Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = da3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
