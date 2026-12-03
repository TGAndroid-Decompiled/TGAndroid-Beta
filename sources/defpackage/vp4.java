package defpackage;
public final class vp4 extends yy2 {
    public qp4 a;
    public Object b;
    public int c;
    public final qp4 d;
    public Object e;

    public vp4(qp4 qp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = qp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
