package defpackage;
public final class g2 extends gy2 {
    public zu9 a;
    public Object b;
    public final e29 c;
    public int d;

    public g2(e29 e29Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = e29Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
