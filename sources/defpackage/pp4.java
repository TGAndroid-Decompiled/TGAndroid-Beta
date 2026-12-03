package defpackage;
public final class pp4 extends yy2 {
    public qp4 a;
    public Object b;
    public final qp4 c;
    public int d;

    public pp4(qp4 qp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.c = qp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
