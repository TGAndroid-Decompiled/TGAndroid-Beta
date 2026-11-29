package defpackage;
public final class ru9 extends gy2 {
    public nba a;
    public cm7 b;
    public Object c;
    public final nba d;
    public int e;

    public ru9(nba nbaVar, gy2 gy2Var) {
        super(gy2Var);
        this.d = nbaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.D(this);
    }
}
