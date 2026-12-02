package defpackage;
public final class ft5 implements k4a {
    public final ld a;
    public final ld b;
    public long c;

    public ft5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        ld ldVar;
        ld ldVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            ldVar = new ld(i, (byte) 9);
            this.a = ldVar;
            ldVar2 = new ld(i, (byte) 9);
            this.b = ldVar2;
            ldVar.Y(0L);
            ldVar2.Y(0L);
        } else {
            ldVar = new ld(length, (byte) 9);
            this.a = ldVar;
            ldVar2 = new ld(length, (byte) 9);
            this.b = ldVar2;
        }
        ldVar.Z(jArr);
        ldVar2.Z(jArr2);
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
    public final j4a e(long j) {
        ld ldVar = this.b;
        if (ldVar.b == 0) {
            m4a m4aVar = m4a.c;
            return new j4a(m4aVar, m4aVar);
        }
        int c = hic.c(ldVar, j);
        long i0 = ldVar.i0(c);
        ld ldVar2 = this.a;
        m4a m4aVar2 = new m4a(i0, ldVar2.i0(c));
        if (i0 != j && c != ldVar.b - 1) {
            int i = c + 1;
            return new j4a(m4aVar2, new m4a(ldVar.i0(i), ldVar2.i0(i)));
        }
        return new j4a(m4aVar2, m4aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ld ldVar = this.b;
        int i = ldVar.b;
        ld ldVar2 = this.a;
        if (i == 0 && j > 0) {
            ldVar2.Y(0L);
            ldVar.Y(0L);
        }
        ldVar2.Y(j2);
        ldVar.Y(j);
    }
}
