package defpackage;
public final class cpa extends gy2 {
    public cm7 a;
    public boolean b;
    public Object c;
    public final epa d;
    public int e;

    public cpa(epa epaVar, fy2 fy2Var) {
        super(fy2Var);
        this.d = epaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
