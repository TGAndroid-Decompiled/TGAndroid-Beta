package defpackage;
public final class et5 implements j4a {
    public final ld a;
    public final ld b;
    public long c;

    public et5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        ld ldVar;
        ld ldVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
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
    public final i4a e(long j) {
        ld ldVar = this.b;
        if (ldVar.b == 0) {
            l4a l4aVar = l4a.c;
            return new i4a(l4aVar, l4aVar);
        }
        int c = gic.c(ldVar, j);
        long i0 = ldVar.i0(c);
        ld ldVar2 = this.a;
        l4a l4aVar2 = new l4a(i0, ldVar2.i0(c));
        if (i0 != j && c != ldVar.b - 1) {
            int i = c + 1;
            return new i4a(l4aVar2, new l4a(ldVar.i0(i), ldVar2.i0(i)));
        }
        return new i4a(l4aVar2, l4aVar2);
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
