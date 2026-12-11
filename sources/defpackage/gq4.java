package defpackage;
public final class gq4 extends ez2 {
    public hq4 a;
    public Object b;
    public Object c;
    public final hq4 d;
    public int e;

    public gq4(hq4 hq4Var, dz2 dz2Var) {
        super(dz2Var);
        this.d = hq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
