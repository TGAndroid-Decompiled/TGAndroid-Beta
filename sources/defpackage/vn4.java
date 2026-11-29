package defpackage;
public final class vn4 extends gy2 {
    public Object a;
    public int b;
    public final pk4 c;
    public pk4 d;
    public qn4 e;
    public zu9 f;

    public vn4(pk4 pk4Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = pk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
