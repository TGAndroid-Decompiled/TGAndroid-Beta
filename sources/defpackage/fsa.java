package defpackage;
public final class fsa extends w03 {
    public Object a;
    public final gsa b;
    public int c;

    public fsa(gsa gsaVar, w03 w03Var) {
        super(w03Var);
        this.b = gsaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
