package defpackage;
public final class na3 extends xy2 {
    public ki9 a;
    public Object b;
    public final pa3 c;
    public int d;

    public na3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
