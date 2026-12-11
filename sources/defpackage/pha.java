package defpackage;
public final class pha extends ez2 {
    public Object a;
    public final qha b;
    public int c;

    public pha(qha qhaVar, ez2 ez2Var) {
        super(ez2Var);
        this.b = qhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
