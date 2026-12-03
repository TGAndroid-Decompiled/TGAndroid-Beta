package defpackage;
public final class la3 extends xy2 {
    public wd9 a;
    public Object b;
    public final na3 c;
    public int d;

    public la3(na3 na3Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = na3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
