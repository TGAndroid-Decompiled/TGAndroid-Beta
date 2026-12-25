package defpackage;
public final class tc3 extends w13 {
    public Object a;
    public Object b;
    public Object c;
    public fp9 d;
    public rd3 e;
    public Object f;
    public final uc3 h;
    public int n;

    public tc3(uc3 uc3Var, w13 w13Var) {
        super(w13Var);
        this.h = uc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
