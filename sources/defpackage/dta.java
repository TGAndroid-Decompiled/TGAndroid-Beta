package defpackage;
public final class dta extends w03 {
    public Object a;
    public final eta b;
    public int c;

    public dta(eta etaVar, w03 w03Var) {
        super(w03Var);
        this.b = etaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
