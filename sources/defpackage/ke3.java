package defpackage;
public final class ke3 implements sx7 {
    public final rx7 a;
    public final long b;
    public final long c;
    public final ekb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ke3(ekb ekbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        q4f.f(z2);
        this.d = ekbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new rx7();
    }

    @Override
    public final s5a D() {
        if (this.f != 0) {
            return new je3(this);
        }
        return null;
    }

    @Override
    public final long o(defpackage.bd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke3.o(bd3):long");
    }

    @Override
    public final void p0(long j) {
        this.n = wjc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }
}
