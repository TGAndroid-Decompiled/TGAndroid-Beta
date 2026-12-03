package defpackage;
public final class kfa extends yy2 {
    public Object a;
    public final lfa b;
    public int c;

    public kfa(lfa lfaVar, yy2 yy2Var) {
        super(yy2Var);
        this.b = lfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
