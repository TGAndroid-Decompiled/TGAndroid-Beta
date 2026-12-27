package defpackage;
public final class pv4 extends q13 {
    public Object a;
    public int b;
    public final us4 c;
    public mv4 d;

    public pv4(us4 us4Var, p13 p13Var) {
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
