package defpackage;
public final class te3 implements ry7 {
    public final qy7 a;
    public final long b;
    public final long c;
    public final dlb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public te3(dlb dlbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        g5f.f(z2);
        this.d = dlbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new qy7();
    }

    @Override
    public final q6a C() {
        if (this.f != 0) {
            return new se3(this);
        }
        return null;
    }

    @Override
    public final void h0(long j) {
        this.n = nkc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long o(defpackage.kd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.o(kd3):long");
    }
}
