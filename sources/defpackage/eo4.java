package defpackage;
public final class eo4 extends gy2 {
    public zn4 a;
    public Object b;
    public int c;
    public final zn4 d;
    public Object e;

    public eo4(zn4 zn4Var, fy2 fy2Var) {
        super(fy2Var);
        this.d = zn4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
