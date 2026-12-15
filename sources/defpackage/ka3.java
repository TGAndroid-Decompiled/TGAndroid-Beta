package defpackage;
public final class ka3 extends rz2 {
    public aia a;
    public Object b;
    public final aia c;
    public int d;

    public ka3(aia aiaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = aiaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.l(this);
    }
}
