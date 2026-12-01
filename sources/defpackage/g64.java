package defpackage;
public final class g64 extends i64 {
    public final jb1 c;
    public final k64 d;

    public g64(k64 k64Var, long j, jb1 jb1Var) {
        super(j);
        this.d = k64Var;
        this.c = jb1Var;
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
