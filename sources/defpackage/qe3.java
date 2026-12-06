package defpackage;
public final class qe3 implements zx7 {
    public final yx7 a;
    public final long b;
    public final long c;
    public final mkb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public qe3(mkb mkbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        u4f.f(z2);
        this.d = mkbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new yx7();
    }

    @Override
    public final c6a C() {
        if (this.f != 0) {
            return new pe3(this);
        }
        return null;
    }

    @Override
    public final long o(defpackage.hd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe3.o(hd3):long");
    }

    @Override
    public final void o0(long j) {
        this.n = dkc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
