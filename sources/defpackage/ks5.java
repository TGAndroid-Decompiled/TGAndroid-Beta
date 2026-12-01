package defpackage;
public final class ks5 implements q3a {
    public final dd a;
    public final dd b;
    public long c;

    public ks5(long j, long[] jArr, long[] jArr2) {
        boolean z;
        dd ddVar;
        dd ddVar2;
        if (jArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        int length = jArr2.length;
        if (length > 0 && jArr2[0] > 0) {
            int i = length + 1;
            ddVar = new dd(i, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(i, (byte) 9);
            this.b = ddVar2;
            ddVar.Y(0L);
            ddVar2.Y(0L);
        } else {
            ddVar = new dd(length, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(length, (byte) 9);
            this.b = ddVar2;
        }
        ddVar.Z(jArr);
        ddVar2.Z(jArr2);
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
    public final p3a e(long j) {
        dd ddVar = this.b;
        if (ddVar.b == 0) {
            s3a s3aVar = s3a.c;
            return new p3a(s3aVar, s3aVar);
        }
        int c = ghc.c(ddVar, j);
        long h0 = ddVar.h0(c);
        dd ddVar2 = this.a;
        s3a s3aVar2 = new s3a(h0, ddVar2.h0(c));
        if (h0 != j && c != ddVar.b - 1) {
            int i = c + 1;
            return new p3a(s3aVar2, new s3a(ddVar.h0(i), ddVar2.h0(i)));
        }
        return new p3a(s3aVar2, s3aVar2);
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
            ddVar2.Y(0L);
            ddVar.Y(0L);
        }
        ddVar2.Y(j2);
        ddVar.Y(j);
    }
}
