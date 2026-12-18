package defpackage;
public final class gga extends hga {
    public final long d;
    public final long e;

    public gga(oi9 oi9Var, long j, long j2, long j3, long j4) {
        super(oi9Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final hga a() {
        return new gga(this.a, this.b, 0L, this.d, this.e);
    }
}
