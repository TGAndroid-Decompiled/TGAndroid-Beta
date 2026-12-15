package defpackage;
public final class ka3 extends rz2 {
    public wha a;
    public Object b;
    public final wha c;
    public int d;

    public ka3(wha whaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = whaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.l(this);
    }
}
