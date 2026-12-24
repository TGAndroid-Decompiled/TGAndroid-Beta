package defpackage;
public final class rv4 extends y13 {
    public sv4 a;
    public Object b;
    public final sv4 c;
    public int d;

    public rv4(sv4 sv4Var, x13 x13Var) {
        super(x13Var);
        this.c = sv4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(null, this);
    }
}
