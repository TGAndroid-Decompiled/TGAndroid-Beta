package defpackage;
public final class rnc implements f8a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public rnc(long[] jArr, long[] jArr2, long j, long j2, long j3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = q5f.a(j3 - j2, j);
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
    public final long c(long j) {
        return this.a[smc.f(this.b, j, true)];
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
    public final z7a f(long j) {
        long[] jArr = this.a;
        int f = smc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.b;
        c8a c8aVar = new c8a(j2, jArr2[f]);
        if (j2 < j && f != jArr.length - 1) {
            int i = f + 1;
            return new z7a(c8aVar, new c8a(jArr[i], jArr2[i]));
        }
        return new z7a(c8aVar, c8aVar);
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
