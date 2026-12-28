package defpackage;
public final class ef3 implements a08 {
    public final zz7 a;
    public final long b;
    public final long c;
    public final zkb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ef3(zkb zkbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.f(z2);
        this.d = zkbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new zz7();
    }

    @Override
    public final void L0(long j) {
        this.n = t7f.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final f7a U() {
        if (this.f != 0) {
            return new df3(this);
        }
        return null;
    }

    @Override
    public final long i(defpackage.sd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef3.i(sd3):long");
    }
}
