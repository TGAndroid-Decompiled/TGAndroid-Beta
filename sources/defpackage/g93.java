package defpackage;
public final class g93 extends gy2 {
    public Object a;
    public int b;
    public final h93 c;

    public g93(h93 h93Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = h93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
