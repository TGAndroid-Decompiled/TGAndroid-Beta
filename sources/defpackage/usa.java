package defpackage;
public final class usa extends rz2 {
    public vsa a;
    public Object b;
    public final vsa c;
    public int d;

    public usa(vsa vsaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = vsaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
