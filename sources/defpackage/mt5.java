package defpackage;
public final class mt5 extends ey2 {
    public Object a;
    public Object b;
    public final jpf c;
    public int d;

    public mt5(jpf jpfVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = jpfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
