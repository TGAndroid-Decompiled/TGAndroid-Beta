package defpackage;
public final class cla extends rz2 {
    public Object a;
    public final dla b;
    public int c;

    public cla(dla dlaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = dlaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.c(null, this);
    }
}
