package defpackage;
public final class i93 extends ey2 {
    public Object a;
    public u93 b;
    public yq2 c;
    public Object d;
    public final u93 e;
    public int f;

    public i93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = u93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.d(null, this);
    }
}
