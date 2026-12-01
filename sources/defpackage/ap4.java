package defpackage;
public final class ap4 extends ey2 {
    public vo4 a;
    public Object b;
    public int c;
    public final vo4 d;
    public Object e;

    public ap4(vo4 vo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = vo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
