package defpackage;
public final class sma extends gy2 {
    public String a;
    public qma b;
    public Object c;
    public final tma d;
    public int e;

    public sma(tma tmaVar, fy2 fy2Var) {
        super(fy2Var);
        this.d = tmaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
