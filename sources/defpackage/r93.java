package defpackage;
public final class r93 extends xy2 {
    public Object a;
    public Object b;
    public Object c;
    public mi9 d;
    public pa3 e;
    public Object f;
    public final s93 h;
    public int n;

    public r93(s93 s93Var, xy2 xy2Var) {
        super(xy2Var);
        this.h = s93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
