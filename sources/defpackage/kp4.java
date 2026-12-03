package defpackage;
public final class kp4 extends yy2 {
    public Object a;
    public int b;
    public final lp4 c;
    public Object d;
    public hp4 e;

    public kp4(lp4 lp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = lp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
