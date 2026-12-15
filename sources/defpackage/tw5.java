package defpackage;
public final class tw5 extends rz2 {
    public Object a;
    public Object b;
    public final iuf c;
    public int d;

    public tw5(iuf iufVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = iufVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.B(null, this);
    }
}
