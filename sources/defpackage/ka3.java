package defpackage;
public final class ka3 extends rz2 {
    public zha a;
    public Object b;
    public final zha c;
    public int d;

    public ka3(zha zhaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = zhaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.l(this);
    }
}
