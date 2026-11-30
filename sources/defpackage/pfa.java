package defpackage;
public final class pfa extends lx2 {
    public Object a;
    public final qfa b;
    public int c;

    public pfa(qfa qfaVar, lx2 lx2Var) {
        super(lx2Var);
        this.b = qfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
