package defpackage;
public final class jd3 extends w13 {
    public rd3 a;
    public zib b;
    public boolean c;
    public Object d;
    public final rd3 e;
    public int f;

    public jd3(rd3 rd3Var, v13 v13Var) {
        super(v13Var);
        this.e = rd3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
