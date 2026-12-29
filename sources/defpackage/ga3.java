package defpackage;
public final class ga3 extends xy2 {
    public pa3 a;
    public int b;
    public Object c;
    public final pa3 d;
    public int e;

    public ga3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = pa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
