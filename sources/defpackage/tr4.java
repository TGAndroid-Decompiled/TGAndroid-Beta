package defpackage;
public final class tr4 extends xy2 {
    public pr4 a;
    public Object b;
    public int c;
    public final pr4 d;
    public Object e;

    public tr4(pr4 pr4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = pr4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
