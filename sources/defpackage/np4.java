package defpackage;
public final class np4 extends xy2 {
    public op4 a;
    public Object b;
    public final op4 c;
    public int d;

    public np4(op4 op4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = op4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
