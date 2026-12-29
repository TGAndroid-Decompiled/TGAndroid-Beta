package defpackage;
public final class fx5 extends xy2 {
    public Object a;
    public Object b;
    public final fm5 c;
    public int d;

    public fx5(fm5 fm5Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = fm5Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(null, this);
    }
}
