package defpackage;
public final class f6a extends g6a {
    public final long d;
    public final long e;

    public f6a(g99 g99Var, long j, long j2, long j3, long j4) {
        super(g99Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final g6a a() {
        return new f6a(this.a, this.b, 0L, this.d, this.e);
    }
}
