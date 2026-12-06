package defpackage;
public final class p6a extends q6a {
    public final long d;
    public final long e;

    public p6a(p99 p99Var, long j, long j2, long j3, long j4) {
        super(p99Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final q6a a() {
        return new p6a(this.a, this.b, 0L, this.d, this.e);
    }
}
