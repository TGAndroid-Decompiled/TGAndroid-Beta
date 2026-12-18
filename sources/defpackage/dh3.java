package defpackage;
public final class dh3 implements g68 {
    public final f68 a;
    public final long b;
    public final long c;
    public final tub d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public dh3(tub tubVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.f(z2);
        this.d = tubVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new f68();
    }

    @Override
    public final sfa N() {
        if (this.f != 0) {
            return new ch3(this);
        }
        return null;
    }

    @Override
    public final void m1(long j) {
        this.n = ovc.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long u(defpackage.tf3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh3.u(tf3):long");
    }
}
