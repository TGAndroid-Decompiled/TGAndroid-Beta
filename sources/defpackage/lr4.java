package defpackage;
public final class lr4 extends vy2 {
    public Object a;
    public int b;
    public final jf4 c;
    public jf4 d;
    public fr4 e;

    public lr4(jf4 jf4Var, uy2 uy2Var) {
        super(uy2Var);
        this.c = jf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
