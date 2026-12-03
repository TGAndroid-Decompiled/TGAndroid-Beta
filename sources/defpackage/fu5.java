package defpackage;
public final class fu5 extends xy2 {
    public Object a;
    public Object b;
    public final jqf c;
    public int d;

    public fu5(jqf jqfVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = jqfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
