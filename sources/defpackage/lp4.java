package defpackage;
public final class lp4 extends xy2 {
    public Object a;
    public int b;
    public final m17 c;
    public m17 d;
    public fp4 e;

    public lp4(m17 m17Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = m17Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
