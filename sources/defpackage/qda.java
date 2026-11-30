package defpackage;
public final class qda extends lx2 {
    public Object a;
    public final rda b;
    public int c;

    public qda(rda rdaVar, lx2 lx2Var) {
        super(lx2Var);
        this.b = rdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
