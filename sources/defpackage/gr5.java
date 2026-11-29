package defpackage;
public final class gr5 implements s1a {
    public final ee a;
    public final ee b;
    public long c;

    public gr5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        ee eeVar;
        ee eeVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            eeVar = new ee(i, (byte) 9);
            this.a = eeVar;
            eeVar2 = new ee(i, (byte) 9);
            this.b = eeVar2;
            eeVar.X(0L);
            eeVar2.X(0L);
        } else {
            eeVar = new ee(length, (byte) 9);
            this.a = eeVar;
            eeVar2 = new ee(length, (byte) 9);
            this.b = eeVar2;
        }
        eeVar.Y(jArr);
        eeVar2.Y(jArr2);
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
    public final r1a e(long j) {
        ee eeVar = this.b;
        if (eeVar.b == 0) {
            u1a u1aVar = u1a.c;
            return new r1a(u1aVar, u1aVar);
        }
        int c = ifc.c(eeVar, j);
        long h0 = eeVar.h0(c);
        ee eeVar2 = this.a;
        u1a u1aVar2 = new u1a(h0, eeVar2.h0(c));
        if (h0 != j && c != eeVar.b - 1) {
            int i = c + 1;
            return new r1a(u1aVar2, new u1a(eeVar.h0(i), eeVar2.h0(i)));
        }
        return new r1a(u1aVar2, u1aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        ee eeVar = this.b;
        int i = eeVar.b;
        ee eeVar2 = this.a;
        if (i == 0 && j > 0) {
            eeVar2.X(0L);
            eeVar.X(0L);
        }
        eeVar2.X(j2);
        eeVar.X(j);
    }
}
