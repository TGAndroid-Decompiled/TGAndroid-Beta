package defpackage;
public final class co4 extends gy2 {
    public Object a;
    public int b;
    public final do4 c;
    public zn4 d;

    public co4(do4 do4Var, fy2 fy2Var) {
        super(fy2Var);
        this.c = do4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.j(null, this);
    }
}
