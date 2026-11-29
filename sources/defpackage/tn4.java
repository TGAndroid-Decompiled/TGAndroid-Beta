package defpackage;
public final class tn4 extends gy2 {
    public Object a;
    public int b;
    public final un4 c;
    public Object d;
    public qn4 e;

    public tn4(un4 un4Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = un4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
