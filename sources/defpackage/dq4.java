package defpackage;
public final class dq4 extends xy2 {
    public yp4 a;
    public Object b;
    public int c;
    public final yp4 d;
    public Object e;

    public dq4(yp4 yp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = yp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
