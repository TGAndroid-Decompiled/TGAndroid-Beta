package defpackage;
public final class jv4 extends q13 {
    public Object a;
    public int b;
    public final us4 c;
    public us4 d;
    public dv4 e;

    public jv4(us4 us4Var, p13 p13Var) {
        super(p13Var);
        this.c = us4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
