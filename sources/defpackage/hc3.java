package defpackage;
public final class hc3 extends w03 {
    public pc3 a;
    public aib b;
    public boolean c;
    public Object d;
    public final pc3 e;
    public int f;

    public hc3(pc3 pc3Var, v03 v03Var) {
        super(v03Var);
        this.e = pc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
