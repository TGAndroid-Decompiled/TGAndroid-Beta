package defpackage;
public final class ka3 extends rz2 {
    public cia a;
    public Object b;
    public final cia c;
    public int d;

    public ka3(cia ciaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = ciaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.l(this);
    }
}
