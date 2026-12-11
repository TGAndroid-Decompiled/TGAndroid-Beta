package defpackage;
public final class lra extends ez2 {
    public mra a;
    public Object b;
    public final mra c;
    public int d;

    public lra(mra mraVar, ez2 ez2Var) {
        super(ez2Var);
        this.c = mraVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
