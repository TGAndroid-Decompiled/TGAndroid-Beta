package defpackage;
public final class fi3 implements y68 {
    public final x68 a;
    public final long b;
    public final long c;
    public final wvb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public fi3(wvb wvbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        tjf.f(z2);
        this.d = wvbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new x68();
    }

    @Override
    public final void Z0(long j) {
        this.n = swc.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final iga e0() {
        if (this.f != 0) {
            return new ei3(this);
        }
        return null;
    }

    @Override
    public final long u(defpackage.vg3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi3.u(vg3):long");
    }
}
