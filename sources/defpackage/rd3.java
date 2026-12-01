package defpackage;
public final class rd3 implements tv7 {
    public final sv7 a;
    public final long b;
    public final long c;
    public final yhb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public rd3(yhb yhbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        y1f.f(z2);
        this.d = yhbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new sv7();
    }

    @Override
    public final u3a D() {
        if (this.f != 0) {
            return new qd3(this);
        }
        return null;
    }

    @Override
    public final void n0(long j) {
        this.n = mhc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long p(defpackage.ic3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd3.p(ic3):long");
    }
}
