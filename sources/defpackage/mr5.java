package defpackage;
public final class mr5 extends jx2 {
    public Object a;
    public Object b;
    public final pmf c;
    public int d;

    public mr5(pmf pmfVar, jx2 jx2Var) {
        super(jx2Var);
        this.c = pmfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
