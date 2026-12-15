package defpackage;
public final class l8a extends m8a {
    public final long d;
    public final long e;

    public l8a(qb9 qb9Var, long j, long j2, long j3, long j4) {
        super(qb9Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final m8a a() {
        return new l8a(this.a, this.b, 0L, this.d, this.e);
    }
}
