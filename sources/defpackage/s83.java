package defpackage;
public final class s83 extends ix2 {
    public a93 a;
    public i3b b;
    public boolean c;
    public Object d;
    public final a93 e;
    public int f;

    public s83(a93 a93Var, hx2 hx2Var) {
        super(hx2Var);
        this.e = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
