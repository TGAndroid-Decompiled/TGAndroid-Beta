package defpackage;
public final class df3 implements j18 {
    public final i18 a;
    public final long b;
    public final long c;
    public final apb d;
    public byte e;
    public long f;
    public long h;
    public long n;
    public long r;
    public long s;
    public long w;
    public long x;

    public df3(apb apbVar, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        vaf.f(z2);
        this.d = apbVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = (byte) 0;
        } else {
            this.f = j4;
            this.e = (byte) 4;
        }
        this.a = new i18();
    }

    @Override
    public final void S(long j) {
        this.n = spc.j(j, 0L, this.f - 1);
        this.e = (byte) 2;
        this.r = this.b;
        this.s = this.c;
        this.w = 0L;
        this.x = this.f;
    }

    @Override
    public final long g(defpackage.sd3 r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df3.g(sd3):long");
    }

    @Override
    public final v9a x() {
        if (this.f != 0) {
            return new cf3(this);
        }
        return null;
    }
}
