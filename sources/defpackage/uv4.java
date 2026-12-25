package defpackage;
public final class uv4 extends w13 {
    public qv4 a;
    public Object b;
    public int c;
    public final qv4 d;
    public Object e;

    public uv4(qv4 qv4Var, v13 v13Var) {
        super(v13Var);
        this.d = qv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
