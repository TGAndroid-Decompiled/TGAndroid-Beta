package defpackage;
public final class s06 implements sfa {
    public final rd a;
    public final rd b;
    public long c;

    public s06(long j, long[] jArr, long[] jArr2) {
        boolean z;
        rd rdVar;
        rd rdVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            rdVar = new rd(i, (byte) 7);
            this.a = rdVar;
            rdVar2 = new rd(i, (byte) 7);
            this.b = rdVar2;
            rdVar.c0(0L);
            rdVar2.c0(0L);
        } else {
            rdVar = new rd(length, (byte) 7);
            this.a = rdVar;
            rdVar2 = new rd(length, (byte) 7);
            this.b = rdVar2;
        }
        rdVar.d0(jArr);
        rdVar2.d0(jArr2);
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
    public final rfa f(long j) {
        rd rdVar = this.b;
        if (rdVar.b == 0) {
            ufa ufaVar = ufa.c;
            return new rfa(ufaVar, ufaVar);
        }
        int c = ovc.c(rdVar, j);
        long n0 = rdVar.n0(c);
        rd rdVar2 = this.a;
        ufa ufaVar2 = new ufa(n0, rdVar2.n0(c));
        if (n0 != j && c != rdVar.b - 1) {
            int i = c + 1;
            return new rfa(ufaVar2, new ufa(rdVar.n0(i), rdVar2.n0(i)));
        }
        return new rfa(ufaVar2, ufaVar2);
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
            rdVar2.c0(0L);
            rdVar.c0(0L);
        }
        rdVar2.c0(j2);
        rdVar.c0(j);
    }
}
