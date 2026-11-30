package defpackage;
public final class uc3 implements gt7 {
    public final ft7 a;
    public final long b;
    public final long c;
    public final lfb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public uc3(lfb lfbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        yye.f(z2);
        this.d = lfbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new ft7();
    }

    @Override
    public final k1a C() {
        if (this.f != 0) {
            return new tc3(this);
        }
        return null;
    }

    @Override
    public final long p(defpackage.lb3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc3.p(lb3):long");
    }

    @Override
    public final void p0(long j) {
        this.n = xec.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
