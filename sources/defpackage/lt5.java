package defpackage;
public final class lt5 extends ey2 {
    public Object a;
    public Object b;
    public final kpf c;
    public int d;

    public lt5(kpf kpfVar, ey2 ey2Var) {
        super(ey2Var);
        this.c = kpfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.C(null, this);
    }
}
