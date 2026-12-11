package defpackage;
public final class mg4 extends ez2 {
    public og4 a;
    public vf4 b;
    public boolean c;
    public Object d;
    public final og4 e;
    public int f;

    public mg4(og4 og4Var, ez2 ez2Var) {
        super(ez2Var);
        this.e = og4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
