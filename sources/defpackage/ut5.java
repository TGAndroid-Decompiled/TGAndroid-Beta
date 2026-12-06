package defpackage;
public final class ut5 implements c6a {
    public final rd a;
    public final rd b;
    public long c;

    public ut5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        rd rdVar;
        rd rdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            rdVar = new rd(i, (byte) 9);
            this.a = rdVar;
            rdVar2 = new rd(i, (byte) 9);
            this.b = rdVar2;
            rdVar.X(0L);
            rdVar2.X(0L);
        } else {
            rdVar = new rd(length, (byte) 9);
            this.a = rdVar;
            rdVar2 = new rd(length, (byte) 9);
            this.b = rdVar2;
        }
        rdVar.Y(jArr);
        rdVar2.Y(jArr2);
        this.c = j;
    }

    @Override
    public final boolean c() {
        if (this.b.b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final b6a f(long j) {
        rd rdVar = this.b;
        if (rdVar.b == 0) {
            e6a e6aVar = e6a.c;
            return new b6a(e6aVar, e6aVar);
        }
        int c = dkc.c(rdVar, j);
        long i0 = rdVar.i0(c);
        rd rdVar2 = this.a;
        e6a e6aVar2 = new e6a(i0, rdVar2.i0(c));
        if (i0 != j && c != rdVar.b - 1) {
            int i = c + 1;
            return new b6a(e6aVar2, new e6a(rdVar.i0(i), rdVar2.i0(i)));
        }
        return new b6a(e6aVar2, e6aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        rd rdVar = this.b;
        int i = rdVar.b;
        rd rdVar2 = this.a;
        if (i == 0 && j > 0) {
            rdVar2.X(0L);
            rdVar.X(0L);
        }
        rdVar2.X(j2);
        rdVar.X(j);
    }
}
