package defpackage;
public final class p93 extends yy2 {
    public hea a;
    public Object b;
    public final hea c;
    public int d;

    public p93(hea heaVar, yy2 yy2Var) {
        super(yy2Var);
        this.c = heaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
