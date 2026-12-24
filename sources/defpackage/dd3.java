package defpackage;
public final class dd3 extends y13 {
    public Object a;
    public int b;
    public final ed3 c;

    public dd3(ed3 ed3Var, x13 x13Var) {
        super(x13Var);
        this.c = ed3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
