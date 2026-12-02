package defpackage;
public final class fjc implements p4a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public fjc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z0f.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.e;
    }

    @Override
    public final long b() {
        return this.d;
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final j4a e(long j) {
        long[] jArr = this.a;
        int f = hic.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        m4a m4aVar = new m4a(j2, jArr2[f]);
        if (j2 < j && f != jArr.length - 1) {
            int i = f + 1;
            return new j4a(m4aVar, new m4a(jArr[i], jArr2[i]));
        }
        return new j4a(m4aVar, m4aVar);
    }

    @Override
    public final long f(long j) {
        return this.a[hic.f(this.b, j, true)];
    }

    @Override
    public final int g() {
        return this.f;
    }

    @Override
    public final long h() {
        return this.c;
    }
}
