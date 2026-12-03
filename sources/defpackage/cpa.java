package defpackage;
public final class cpa extends yy2 {
    public dpa a;
    public Object b;
    public final dpa c;
    public int d;

    public cpa(dpa dpaVar, yy2 yy2Var) {
        super(yy2Var);
        this.c = dpaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
