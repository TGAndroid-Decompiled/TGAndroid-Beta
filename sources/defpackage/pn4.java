package defpackage;
public final class pn4 extends jx2 {
    public Object a;
    public int b;
    public final uy6 c;
    public uy6 d;
    public kn4 e;
    public pu9 f;

    public pn4(uy6 uy6Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = uy6Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
