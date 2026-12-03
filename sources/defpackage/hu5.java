package defpackage;
public final class hu5 extends yy2 {
    public Object a;
    public Object b;
    public final jqf c;
    public int d;

    public hu5(jqf jqfVar, yy2 yy2Var) {
        super(yy2Var);
        this.c = jqfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
