package defpackage;
public final class rv4 extends w13 {
    public sv4 a;
    public Object b;
    public Object c;
    public final sv4 d;
    public int e;

    public rv4(sv4 sv4Var, v13 v13Var) {
        super(v13Var);
        this.d = sv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
