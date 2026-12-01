package defpackage;
public final class so4 extends ey2 {
    public Object a;
    public int b;
    public final t07 c;
    public t07 d;
    public mo4 e;

    public so4(t07 t07Var, dy2 dy2Var) {
        super(dy2Var);
        this.c = t07Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.k(null, this);
    }
}
