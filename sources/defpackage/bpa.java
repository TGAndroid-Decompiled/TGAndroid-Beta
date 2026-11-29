package defpackage;
public final class bpa extends gy2 {
    public Object a;
    public cm7 b;
    public Object c;
    public final epa d;
    public int e;

    public bpa(epa epaVar, fy2 fy2Var) {
        super(fy2Var);
        this.d = epaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
