package defpackage;
public final class ea3 extends xy2 {
    public pa3 a;
    public tr7 b;
    public Object c;
    public final pa3 d;
    public int e;

    public ea3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(this);
    }
}
