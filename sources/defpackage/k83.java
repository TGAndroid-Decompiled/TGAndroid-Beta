package defpackage;
public final class k83 extends lx2 {
    public Object a;
    public int b;
    public final l83 c;

    public k83(l83 l83Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = l83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
