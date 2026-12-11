package defpackage;
public final class ja3 extends ez2 {
    public Object a;
    public va3 b;
    public ur2 c;
    public Object d;
    public final va3 e;
    public int f;

    public ja3(va3 va3Var, ez2 ez2Var) {
        super(ez2Var);
        this.e = va3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
