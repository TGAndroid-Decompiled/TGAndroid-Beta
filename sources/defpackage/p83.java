package defpackage;
public final class p83 extends jx2 {
    public x83 a;
    public w2b b;
    public boolean c;
    public Object d;
    public final x83 e;
    public int f;

    public p83(x83 x83Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
