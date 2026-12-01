package defpackage;
public final class s93 extends ey2 {
    public dd9 a;
    public Object b;
    public final u93 c;
    public int d;

    public s93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.c = u93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.i(null, false, this);
    }
}
