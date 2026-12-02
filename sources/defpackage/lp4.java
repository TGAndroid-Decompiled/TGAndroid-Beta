package defpackage;
public final class lp4 extends xy2 {
    public Object a;
    public int b;
    public final em4 c;
    public em4 d;
    public gp4 e;
    public qx9 f;

    public lp4(em4 em4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = em4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
