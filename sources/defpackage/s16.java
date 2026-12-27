package defpackage;
public final class s16 implements fha {
    public final long a;
    public final long b;
    public final int c;
    public final r16 d;

    public s16(long j, long j2, long j3) {
        this.d = new r16(j, new long[]{j2}, new long[]{0});
        this.a = j2;
        this.b = j3;
        this.c = y1h.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.b;
    }

    @Override
    public final long b() {
        return this.a;
    }

    @Override
    public final boolean c() {
        return this.d.c();
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final zga e(long j) {
        return this.d.e(j);
    }

    @Override
    public final long f(long j) {
        r16 r16Var = this.d;
        re reVar = r16Var.b;
        if (reVar.b == 0) {
            return -9223372036854775807L;
        }
        return reVar.n0(ghe.c(r16Var.a, j));
    }

    @Override
    public final int g() {
        return this.c;
    }

    @Override
    public final long h() {
        return this.d.c;
    }
}
