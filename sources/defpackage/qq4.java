package defpackage;

import java.util.List;
public final class qq4 implements ma4 {
    public final z58 a = new z58(4);
    public final z58 b = new z58(9);
    public final z58 c = new z58(11);
    public final z58 d = new z58();
    public final k2a e;
    public oa4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public h50 o;
    public apc p;

    public qq4() {
        ?? m43Var = new m43(new zq3());
        m43Var.b = -9223372036854775807L;
        m43Var.c = new long[0];
        m43Var.d = new long[0];
        this.e = m43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.na4 r34, defpackage.e31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq4.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        z58 z58Var = this.a;
        md3 md3Var = (md3) na4Var;
        md3Var.d(z58Var.a, 0, 3, false);
        z58Var.N(0);
        if (z58Var.D() == 4607062) {
            md3Var.d(z58Var.a, 0, 2, false);
            z58Var.N(0);
            if ((z58Var.H() & 250) == 0) {
                md3Var.d(z58Var.a, 0, 4, false);
                z58Var.N(0);
                int m = z58Var.m();
                md3Var.f = 0;
                md3Var.a(m, false);
                md3Var.d(z58Var.a, 0, 4, false);
                z58Var.N(0);
                if (z58Var.m() == 0) {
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
    }

    public final z58 g(md3 md3Var) {
        int i = this.l;
        z58 z58Var = this.d;
        byte[] bArr = z58Var.a;
        if (i > bArr.length) {
            z58Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            z58Var.N(0);
        }
        z58Var.M(this.l);
        md3Var.c(z58Var.a, 0, this.l, false);
        return z58Var;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
