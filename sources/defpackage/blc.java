package defpackage;
public final class blc implements h6a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public blc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = t2f.a(j3 - j2, j);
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
    public final long e(long j) {
        return this.a[dkc.f(this.b, j, true)];
    }

    @Override
    public final b6a f(long j) {
        long[] jArr = this.a;
        int f = dkc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        e6a e6aVar = new e6a(j2, jArr2[f]);
        if (j2 < j && f != jArr.length - 1) {
            int i = f + 1;
            return new b6a(e6aVar, new e6a(jArr[i], jArr2[i]));
        }
        return new b6a(e6aVar, e6aVar);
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
