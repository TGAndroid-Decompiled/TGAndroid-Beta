package defpackage;
public final class nd3 implements jx7 {
    public final ix7 a;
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

    public nd3(lfb lfbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.f(z2);
        this.d = lfbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new ix7();
    }

    @Override
    public final long f(defpackage.ec3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd3.f(ec3):long");
    }

    @Override
    public final a3a h() {
        if (this.f != 0) {
            return new md3(this);
        }
        return null;
    }

    @Override
    public final void v(long j) {
        this.n = pjf.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
