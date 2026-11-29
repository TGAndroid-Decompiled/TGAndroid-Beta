package defpackage;
public final class f2a extends g2a {
    public final long d;
    public final long e;

    public f2a(c59 c59Var, long j, long j2, long j3, long j4) {
        super(c59Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final g2a a() {
        return new f2a(this.a, this.b, 0L, this.d, this.e);
    }
}
