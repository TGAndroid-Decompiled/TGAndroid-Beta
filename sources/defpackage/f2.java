package defpackage;
public final class f2 extends q13 {
    public y9a a;
    public Object b;
    public final zl8 c;
    public int d;

    public f2(zl8 zl8Var, p13 p13Var) {
        super(p13Var);
        this.c = zl8Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
