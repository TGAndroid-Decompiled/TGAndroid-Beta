package defpackage;
public final class g2 extends ez2 {
    public uz9 a;
    public Object b;
    public final fu8 c;
    public int d;

    public g2(fu8 fu8Var, dz2 dz2Var) {
        super(dz2Var);
        this.c = fu8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, this);
    }
}
