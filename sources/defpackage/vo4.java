package defpackage;
public final class vo4 extends ey2 {
    public wo4 a;
    public Object b;
    public final wo4 c;
    public int d;

    public vo4(wo4 wo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = wo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
