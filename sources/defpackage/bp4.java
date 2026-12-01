package defpackage;
public final class bp4 extends ey2 {
    public wo4 a;
    public Object b;
    public int c;
    public final wo4 d;
    public Object e;

    public bp4(wo4 wo4Var, dy2 dy2Var) {
        super(dy2Var);
        this.d = wo4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
