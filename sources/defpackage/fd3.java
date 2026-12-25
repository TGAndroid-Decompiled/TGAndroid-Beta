package defpackage;
public final class fd3 extends w13 {
    public Object a;
    public rd3 b;
    public mu2 c;
    public Object d;
    public final rd3 e;
    public int f;

    public fd3(rd3 rd3Var, w13 w13Var) {
        super(w13Var);
        this.e = rd3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
