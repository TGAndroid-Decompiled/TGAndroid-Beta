package defpackage;
public final class m93 extends ey2 {
    public u93 a;
    public h5b b;
    public boolean c;
    public Object d;
    public final u93 e;
    public int f;

    public m93(u93 u93Var, dy2 dy2Var) {
        super(dy2Var);
        this.e = u93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.g(false, this);
    }
}
