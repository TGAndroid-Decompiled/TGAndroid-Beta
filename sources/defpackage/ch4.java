package defpackage;
public final class ch4 extends rz2 {
    public eh4 a;
    public lg4 b;
    public boolean c;
    public Object d;
    public final eh4 e;
    public int f;

    public ch4(eh4 eh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.e = eh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
