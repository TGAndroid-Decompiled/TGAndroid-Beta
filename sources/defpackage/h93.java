package defpackage;
public final class h93 extends ey2 {
    public u93 a;
    public in7 b;
    public Object c;
    public final u93 d;
    public int e;

    public h93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = u93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
