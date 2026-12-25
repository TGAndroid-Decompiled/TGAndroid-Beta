package defpackage;
public final class ul4 extends w13 {
    public wl4 a;
    public cl4 b;
    public boolean c;
    public Object d;
    public final wl4 e;
    public int f;

    public ul4(wl4 wl4Var, w13 w13Var) {
        super(w13Var);
        this.e = wl4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
