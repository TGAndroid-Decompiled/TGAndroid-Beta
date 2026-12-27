package defpackage;
public final class vc3 extends q13 {
    public Object a;
    public int b;
    public final wc3 c;

    public vc3(wc3 wc3Var, p13 p13Var) {
        super(p13Var);
        this.c = wc3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
