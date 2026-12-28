package defpackage;
public final class kr4 extends vy2 {
    public Object a;
    public int b;
    public final dy3 c;
    public dy3 d;
    public fr4 e;
    public j0a f;

    public kr4(dy3 dy3Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = dy3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
