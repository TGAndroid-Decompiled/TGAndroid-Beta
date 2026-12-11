package defpackage;
public final class pja extends ez2 {
    public Object a;
    public final qja b;
    public int c;

    public pja(qja qjaVar, ez2 ez2Var) {
        super(ez2Var);
        this.b = qjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
