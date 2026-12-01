package defpackage;
public final class uo4 extends ey2 {
    public vo4 a;
    public Object b;
    public final vo4 c;
    public int d;

    public uo4(vo4 vo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = vo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
