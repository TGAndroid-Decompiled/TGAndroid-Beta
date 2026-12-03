package defpackage;
public final class fa3 extends xy2 {
    public na3 a;
    public z5b b;
    public boolean c;
    public Object d;
    public final na3 e;
    public int f;

    public fa3(na3 na3Var, wy2 wy2Var) {
        super(wy2Var);
        this.e = na3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
