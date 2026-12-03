package defpackage;
public final class pp4 extends xy2 {
    public qp4 a;
    public Object b;
    public Object c;
    public final qp4 d;
    public int e;

    public pp4(qp4 qp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = qp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
