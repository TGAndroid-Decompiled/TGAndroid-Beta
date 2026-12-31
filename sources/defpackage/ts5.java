package defpackage;
public final class ts5 implements a3a {
    public final pe a;
    public final pe b;
    public long c;

    public ts5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        pe peVar;
        pe peVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            peVar = new pe(i, (byte) 9);
            this.a = peVar;
            peVar2 = new pe(i, (byte) 9);
            this.b = peVar2;
            peVar.m(0L);
            peVar2.m(0L);
        } else {
            peVar = new pe(length, (byte) 9);
            this.a = peVar;
            peVar2 = new pe(length, (byte) 9);
            this.b = peVar2;
        }
        peVar.o(jArr);
        peVar2.o(jArr2);
        this.c = j;
    }

    @Override
    public final boolean d() {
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
    public final z2a f(long j) {
        pe peVar = this.b;
        if (peVar.b == 0) {
            c3a c3aVar = c3a.c;
            return new z2a(c3aVar, c3aVar);
        }
        int c = pjf.c(peVar, j);
        long G = peVar.G(c);
        pe peVar2 = this.a;
        c3a c3aVar2 = new c3a(G, peVar2.G(c));
        if (G != j && c != peVar.b - 1) {
            int i = c + 1;
            return new z2a(c3aVar2, new c3a(peVar.G(i), peVar2.G(i)));
        }
        return new z2a(c3aVar2, c3aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        pe peVar = this.b;
        int i = peVar.b;
        pe peVar2 = this.a;
        if (i == 0 && j > 0) {
            peVar2.m(0L);
            peVar.m(0L);
        }
        peVar2.m(j2);
        peVar.m(j);
    }
}
