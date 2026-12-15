package defpackage;
public final class hf3 implements wz7 {
    public final vz7 a;
    public final long b;
    public final long c;
    public final bnb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public hf3(bnb bnbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        o7f.f(z2);
        this.d = bnbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new vz7();
    }

    @Override
    public final void T(long j) {
        this.n = smc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long g(defpackage.yd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.g(yd3):long");
    }

    @Override
    public final a8a j() {
        if (this.f != 0) {
            return new gf3(this);
        }
        return null;
    }
}
