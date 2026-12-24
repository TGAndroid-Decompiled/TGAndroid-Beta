package defpackage;
public final class hi3 implements v78 {
    public final u78 a;
    public final long b;
    public final long c;
    public final uwb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public hi3(uwb uwbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.f(z2);
        this.d = uwbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new u78();
    }

    @Override
    public final void a1(long j) {
        this.n = ayc.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final iha f0() {
        if (this.f != 0) {
            return new gi3(this);
        }
        return null;
    }

    @Override
    public final long u(defpackage.xg3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.u(xg3):long");
    }
}
