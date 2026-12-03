package defpackage;
public final class ip4 extends xy2 {
    public Object a;
    public int b;
    public final jp4 c;
    public Object d;
    public fp4 e;

    public ip4(jp4 jp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = jp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
