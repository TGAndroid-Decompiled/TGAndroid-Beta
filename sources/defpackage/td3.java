package defpackage;
public final class td3 implements qt7 {
    public final pt7 a;
    public final long b;
    public final long c;
    public final vfb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public td3(vfb vfbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        kze.f(z2);
        this.d = vfbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new pt7();
    }

    @Override
    public final s1a D() {
        if (this.f != 0) {
            return new sd3(this);
        }
        return null;
    }

    @Override
    public final long p(defpackage.kc3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td3.p(kc3):long");
    }

    @Override
    public final void p0(long j) {
        this.n = ifc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
