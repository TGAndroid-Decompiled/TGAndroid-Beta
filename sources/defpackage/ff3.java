package defpackage;
public final class ff3 implements r18 {
    public final q18 a;
    public final long b;
    public final long c;
    public final umb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ff3(umb umbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.f(z2);
        this.d = umbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new q18();
    }

    @Override
    public final void M0(long j) {
        this.n = lbf.k(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final b9a U() {
        if (this.f != 0) {
            return new ef3(this);
        }
        return null;
    }

    @Override
    public final long i(defpackage.td3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.i(td3):long");
    }
}
