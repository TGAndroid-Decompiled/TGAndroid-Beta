package defpackage;
public final class dka extends rz2 {
    public Object a;
    public final eka b;
    public int c;

    public dka(eka ekaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = ekaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
