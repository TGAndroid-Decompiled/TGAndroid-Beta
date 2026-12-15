package defpackage;
public final class hka extends rz2 {
    public Object a;
    public final ika b;
    public int c;

    public hka(ika ikaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = ikaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
