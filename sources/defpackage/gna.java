package defpackage;
public final class gna extends lx2 {
    public hna a;
    public Object b;
    public final hna c;
    public int d;

    public gna(hna hnaVar, lx2 lx2Var) {
        super(lx2Var);
        this.c = hnaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
