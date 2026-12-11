package defpackage;
public final class na3 extends ez2 {
    public va3 a;
    public o8b b;
    public boolean c;
    public Object d;
    public final va3 e;
    public int f;

    public na3(va3 va3Var, dz2 dz2Var) {
        super(dz2Var);
        this.e = va3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
