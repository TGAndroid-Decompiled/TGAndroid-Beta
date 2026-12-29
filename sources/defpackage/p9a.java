package defpackage;
public final class p9a extends q9a {
    public final long d;
    public final long e;

    public p9a(vc9 vc9Var, long j, long j2, long j3, long j4) {
        super(vc9Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final q9a a() {
        return new p9a(this.a, this.b, 0L, this.d, this.e);
    }
}
