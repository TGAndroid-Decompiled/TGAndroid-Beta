package defpackage;
public final class ve3 implements ez7 {
    public final dz7 a;
    public final long b;
    public final long c;
    public final ilb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public ve3(ilb ilbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        p5f.f(z2);
        this.d = ilbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new dz7();
    }

    @Override
    public final w6a C() {
        if (this.f != 0) {
            return new ue3(this);
        }
        return null;
    }

    @Override
    public final void f0(long j) {
        this.n = wkc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long o(defpackage.md3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.o(md3):long");
    }
}
