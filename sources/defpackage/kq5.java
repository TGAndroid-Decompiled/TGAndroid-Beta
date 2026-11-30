package defpackage;
public final class kq5 implements k1a {
    public final dd a;
    public final dd b;
    public long c;

    public kq5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        dd ddVar;
        dd ddVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            ddVar = new dd(i, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(i, (byte) 9);
            this.b = ddVar2;
            ddVar.W(0L);
            ddVar2.W(0L);
        } else {
            ddVar = new dd(length, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(length, (byte) 9);
            this.b = ddVar2;
        }
        ddVar.Y(jArr);
        ddVar2.Y(jArr2);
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
    public final j1a e(long j) {
        dd ddVar = this.b;
        if (ddVar.b == 0) {
            m1a m1aVar = m1a.c;
            return new j1a(m1aVar, m1aVar);
        }
        int c = xec.c(ddVar, j);
        long h0 = ddVar.h0(c);
        dd ddVar2 = this.a;
        m1a m1aVar2 = new m1a(h0, ddVar2.h0(c));
        if (h0 != j && c != ddVar.b - 1) {
            int i = c + 1;
            return new j1a(m1aVar2, new m1a(ddVar.h0(i), ddVar2.h0(i)));
        }
        return new j1a(m1aVar2, m1aVar2);
    }

    @Override
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        dd ddVar = this.b;
        int i = ddVar.b;
        dd ddVar2 = this.a;
        if (i == 0 && j > 0) {
            ddVar2.W(0L);
            ddVar.W(0L);
        }
        ddVar2.W(j2);
        ddVar.W(j);
    }
}
