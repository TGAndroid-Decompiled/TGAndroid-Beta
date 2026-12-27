package defpackage;
public final class gv4 extends q13 {
    public Object a;
    public int b;
    public final hv4 c;
    public Object d;
    public dv4 e;

    public gv4(hv4 hv4Var, p13 p13Var) {
        super(p13Var);
        this.c = hv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.f(null, this);
    }
}
