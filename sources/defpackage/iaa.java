package defpackage;
public final class iaa extends jaa {
    public final long d;
    public final long e;

    public iaa(od9 od9Var, long j, long j2, long j3, long j4) {
        super(od9Var, j, j2);
        this.d = j3;
        this.e = j4;
    }

    @Override
    public final jaa a() {
        return new iaa(this.a, this.b, 0L, this.d, this.e);
    }
}
