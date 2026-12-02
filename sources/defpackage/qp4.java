package defpackage;
public final class qp4 extends xy2 {
    public rp4 a;
    public Object b;
    public Object c;
    public final rp4 d;
    public int e;

    public qp4(rp4 rp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = rp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
