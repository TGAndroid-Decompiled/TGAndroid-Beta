package defpackage;
public final class jcf implements g9a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public jcf(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = hwh.a(j3 - j2, j);
    }

    @Override
    public final long a() {
        return this.e;
    }

    @Override
    public final long b(long j) {
        return this.a[lbf.f(this.b, j, true)];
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
    public final a9a f(long j) {
        long[] jArr = this.a;
        int f = lbf.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        d9a d9aVar = new d9a(j2, jArr2[f]);
        if (j2 < j && f != jArr.length - 1) {
            int i = f + 1;
            return new a9a(d9aVar, new d9a(jArr[i], jArr2[i]));
        }
        return new a9a(d9aVar, d9aVar);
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
