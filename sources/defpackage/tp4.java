package defpackage;
public final class tp4 extends xy2 {
    public op4 a;
    public Object b;
    public int c;
    public final op4 d;
    public Object e;

    public tp4(op4 op4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = op4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
