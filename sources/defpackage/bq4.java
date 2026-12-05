package defpackage;
public final class bq4 extends xy2 {
    public Object a;
    public int b;
    public final cq4 c;
    public yp4 d;

    public bq4(cq4 cq4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = cq4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
