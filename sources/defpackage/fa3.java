package defpackage;
public final class fa3 extends ez2 {
    public Object a;
    public int b;
    public final ga3 c;

    public fa3(ga3 ga3Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = ga3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
