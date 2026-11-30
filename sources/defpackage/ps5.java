package defpackage;
public final class ps5 extends lx2 {
    public Object a;
    public Object b;
    public final hof c;
    public int d;

    public ps5(hof hofVar, lx2 lx2Var) {
        super(lx2Var);
        this.c = hofVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.y(null, this);
    }
}
