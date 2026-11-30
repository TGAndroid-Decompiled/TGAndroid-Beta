package defpackage;
public final class g2 extends jx2 {
    public pu9 a;
    public Object b;
    public final t29 c;
    public int d;

    public g2(t29 t29Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = t29Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
