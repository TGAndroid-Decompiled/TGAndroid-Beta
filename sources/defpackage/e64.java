package defpackage;
public final class e64 extends g64 {
    public final xb1 c;
    public final i64 d;

    public e64(i64 i64Var, long j, xb1 xb1Var) {
        super(j);
        this.d = i64Var;
        this.c = xb1Var;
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
