package defpackage;
public final class iv4 extends q13 {
    public Object a;
    public int b;
    public final ti4 c;
    public ti4 d;
    public dv4 e;
    public y9a f;

    public iv4(ti4 ti4Var, p13 p13Var) {
        super(p13Var);
        this.c = ti4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
