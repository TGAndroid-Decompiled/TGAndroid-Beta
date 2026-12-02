package defpackage;
public final class o93 extends xy2 {
    public hea a;
    public Object b;
    public final hea c;
    public int d;

    public o93(hea heaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = heaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(this);
    }
}
