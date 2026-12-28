package defpackage;
public final class ga3 extends vy2 {
    public oa3 a;
    public n8b b;
    public boolean c;
    public Object d;
    public final oa3 e;
    public int f;

    public ga3(oa3 oa3Var, uy2 uy2Var) {
        super(uy2Var);
        this.e = oa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
