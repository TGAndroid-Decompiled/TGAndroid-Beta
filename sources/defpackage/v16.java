package defpackage;
public final class v16 implements iga {
    public final re a;
    public final re b;
    public long c;

    public v16(long j, long[] jArr, long[] jArr2) {
        boolean z;
        re reVar;
        re reVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            reVar = new re(i, (byte) 7);
            this.a = reVar;
            reVar2 = new re(i, (byte) 7);
            this.b = reVar2;
            reVar.c0(0L);
            reVar2.c0(0L);
        } else {
            reVar = new re(length, (byte) 7);
            this.a = reVar;
            reVar2 = new re(length, (byte) 7);
            this.b = reVar2;
        }
        reVar.d0(jArr);
        reVar2.d0(jArr2);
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
    public final boolean e() {
        return false;
    }

    @Override
    public final hga f(long j) {
        re reVar = this.b;
        if (reVar.b == 0) {
            kga kgaVar = kga.c;
            return new hga(kgaVar, kgaVar);
        }
        int c = swc.c(reVar, j);
        long n0 = reVar.n0(c);
        re reVar2 = this.a;
        kga kgaVar2 = new kga(n0, reVar2.n0(c));
        if (n0 != j && c != reVar.b - 1) {
            int i = c + 1;
            return new hga(kgaVar2, new kga(reVar.n0(i), reVar2.n0(i)));
        }
        return new hga(kgaVar2, kgaVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        re reVar = this.b;
        int i = reVar.b;
        re reVar2 = this.a;
        if (i == 0 && j > 0) {
            reVar2.c0(0L);
            reVar.c0(0L);
        }
        reVar2.c0(j2);
        reVar.c0(j);
    }
}
