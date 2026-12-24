package defpackage;
public final class aya extends oz2 {
    public Object a;
    public or7 b;
    public Object c;
    public final dya d;
    public int e;

    public aya(dya dyaVar, nz2 nz2Var) {
        super(nz2Var);
        this.d = dyaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
