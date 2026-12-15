package defpackage;
public final class gka extends rz2 {
    public Object a;
    public final hka b;
    public int c;

    public gka(hka hkaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = hkaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
