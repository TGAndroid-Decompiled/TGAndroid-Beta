package defpackage;
public final class op4 extends xy2 {
    public pp4 a;
    public Object b;
    public final pp4 c;
    public int d;

    public op4(pp4 pp4Var, wy2 wy2Var) {
        super(wy2Var);
        this.c = pp4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
