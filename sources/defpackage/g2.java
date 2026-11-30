package defpackage;
public final class g2 extends lx2 {
    public xv9 a;
    public Object b;
    public final d39 c;
    public int d;

    public g2(d39 d39Var, kx2 kx2Var) {
        super(kx2Var);
        this.c = d39Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
