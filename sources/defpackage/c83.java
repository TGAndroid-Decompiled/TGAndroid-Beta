package defpackage;
public final class c83 extends lx2 {
    public Object a;
    public Object b;
    public Object c;
    public ec9 d;
    public a93 e;
    public Object f;
    public final d83 h;
    public int n;

    public c83(d83 d83Var, lx2 lx2Var) {
        super(lx2Var);
        this.h = d83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
