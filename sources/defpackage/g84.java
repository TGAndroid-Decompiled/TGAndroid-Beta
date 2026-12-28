package defpackage;
public final class g84 extends i84 {
    public final lc1 c;
    public final k84 d;

    public g84(k84 k84Var, long j, lc1 lc1Var) {
        super(j);
        this.d = k84Var;
        this.c = lc1Var;
    }

    @Override
    public final void run() {
        this.c.C(this.d);
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
