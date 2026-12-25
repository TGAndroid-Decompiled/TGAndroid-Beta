package defpackage;
public final class mv4 extends w13 {
    public Object a;
    public int b;
    public final yi4 c;
    public yi4 d;
    public hv4 e;
    public g9a f;

    public mv4(yi4 yi4Var, v13 v13Var) {
        super(v13Var);
        this.c = yi4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.e(null, this);
    }
}
