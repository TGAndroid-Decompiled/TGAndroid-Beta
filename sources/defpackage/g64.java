package defpackage;
public final class g64 extends i64 {
    public final xb1 c;
    public final k64 d;

    public g64(k64 k64Var, long j, xb1 xb1Var) {
        super(j);
        this.d = k64Var;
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
