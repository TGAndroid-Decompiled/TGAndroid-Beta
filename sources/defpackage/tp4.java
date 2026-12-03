package defpackage;
public final class tp4 extends yy2 {
    public Object a;
    public int b;
    public final up4 c;
    public qp4 d;

    public tp4(up4 up4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = up4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
