package defpackage;
public final class s8f implements l7a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public s8f(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = rsh.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.e;
    }

    @Override
    public final long b(long j) {
        return this.a[t7f.f(this.b, j, true)];
    }

    @Override
    public final long c() {
        return this.d;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final e7a f(long j) {
        long[] jArr = this.a;
        int f = t7f.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        h7a h7aVar = new h7a(j2, jArr2[f]);
        if (j2 < j && f != jArr.length - 1) {
            int i = f + 1;
            return new e7a(h7aVar, new h7a(jArr[i], jArr2[i]));
        }
        return new e7a(h7aVar, h7aVar);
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
