package defpackage;

import java.util.List;
public final class np4 implements w94 {
    public final h48 a = new h48(4);
    public final h48 b = new h48(9);
    public final h48 c = new h48(11);
    public final h48 d = new h48();
    public final oy9 e;
    public y94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public x50 o;
    public epf p;

    public np4() {
        ?? m23Var = new m23(new pq3());
        m23Var.b = -9223372036854775807L;
        m23Var.c = new long[0];
        m23Var.d = new long[0];
        this.e = m23Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.x94 r34, defpackage.d31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np4.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        h48 h48Var = this.a;
        ec3 ec3Var = (ec3) x94Var;
        ec3Var.f(h48Var.a, 0, 3, false);
        h48Var.N(0);
        if (h48Var.D() == 4607062) {
            ec3Var.f(h48Var.a, 0, 2, false);
            h48Var.N(0);
            if ((h48Var.H() & 250) == 0) {
                ec3Var.f(h48Var.a, 0, 4, false);
                h48Var.N(0);
                int m = h48Var.m();
                ec3Var.f = 0;
                ec3Var.a(m, false);
                ec3Var.f(h48Var.a, 0, 4, false);
                h48Var.N(0);
                if (h48Var.m() == 0) {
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
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.f = y94Var;
    }

    public final h48 g(ec3 ec3Var) {
        int i = this.l;
        h48 h48Var = this.d;
        byte[] bArr = h48Var.a;
        if (i > bArr.length) {
            h48Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            h48Var.N(0);
        }
        h48Var.M(this.l);
        ec3Var.e(h48Var.a, 0, this.l, false);
        return h48Var;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
