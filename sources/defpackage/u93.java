package defpackage;
public final class u93 extends cz2 {
    public Object a;
    public Object b;
    public Object c;
    public of9 d;
    public sa3 e;
    public Object f;
    public final v93 h;
    public int n;

    public u93(v93 v93Var, cz2 cz2Var) {
        super(cz2Var);
        this.h = v93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
