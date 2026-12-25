package defpackage;
public final class pv4 extends w13 {
    public qv4 a;
    public Object b;
    public final qv4 c;
    public int d;

    public pv4(qv4 qv4Var, v13 v13Var) {
        super(v13Var);
        this.c = qv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
