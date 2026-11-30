package defpackage;
public final class s83 extends lx2 {
    public a93 a;
    public c4b b;
    public boolean c;
    public Object d;
    public final a93 e;
    public int f;

    public s83(a93 a93Var, kx2 kx2Var) {
        super(kx2Var);
        this.e = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
