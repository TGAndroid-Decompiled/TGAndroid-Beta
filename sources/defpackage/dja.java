package defpackage;
public final class dja extends rz2 {
    public Object a;
    public final eja b;
    public int c;

    public dja(eja ejaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = ejaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
