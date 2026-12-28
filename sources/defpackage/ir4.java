package defpackage;
public final class ir4 extends vy2 {
    public Object a;
    public int b;
    public final jr4 c;
    public Object d;
    public fr4 e;

    public ir4(jr4 jr4Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = jr4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
