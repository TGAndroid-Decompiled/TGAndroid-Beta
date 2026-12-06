package defpackage;

import java.util.List;
public final class kq4 implements ia4 {
    public final r48 a = new r48(4);
    public final r48 b = new r48(9);
    public final r48 c = new r48(11);
    public final r48 d = new r48();
    public final p1a e;
    public ka4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c50 o;
    public goc p;

    public kq4() {
        ?? g43Var = new g43(new wq3());
        g43Var.b = -9223372036854775807L;
        g43Var.c = new long[0];
        g43Var.d = new long[0];
        this.e = g43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.ja4 r34, defpackage.z21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq4.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        r48 r48Var = this.a;
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(r48Var.a, 0, 3, false);
        r48Var.N(0);
        if (r48Var.D() == 4607062) {
            hd3Var.d(r48Var.a, 0, 2, false);
            r48Var.N(0);
            if ((r48Var.H() & 250) == 0) {
                hd3Var.d(r48Var.a, 0, 4, false);
                r48Var.N(0);
                int m = r48Var.m();
                hd3Var.f = 0;
                hd3Var.a(m, false);
                hd3Var.d(r48Var.a, 0, 4, false);
                r48Var.N(0);
                if (r48Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.f = ka4Var;
    }

    public final r48 g(hd3 hd3Var) {
        int i = this.l;
        r48 r48Var = this.d;
        byte[] bArr = r48Var.a;
        if (i > bArr.length) {
            r48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            r48Var.N(0);
        }
        r48Var.M(this.l);
        hd3Var.c(r48Var.a, 0, this.l, false);
        return r48Var;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
