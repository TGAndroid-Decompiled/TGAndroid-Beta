package defpackage;

import java.util.List;
public final class av4 implements pe4 {
    public final jd8 a = new jd8(4);
    public final jd8 b = new jd8(9);
    public final jd8 c = new jd8(11);
    public final jd8 d = new jd8();
    public final dba e;
    public re4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t50 o;
    public c1d p;

    public av4() {
        ?? b63Var = new b63(new eu3());
        b63Var.b = -9223372036854775807L;
        b63Var.c = new long[0];
        b63Var.d = new long[0];
        this.e = b63Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.qe4 r34, defpackage.w31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av4.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        jd8 jd8Var = this.a;
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(jd8Var.a, 0, 3, false);
        jd8Var.N(0);
        if (jd8Var.D() == 4607062) {
            tf3Var.l(jd8Var.a, 0, 2, false);
            jd8Var.N(0);
            if ((jd8Var.H() & 250) == 0) {
                tf3Var.l(jd8Var.a, 0, 4, false);
                jd8Var.N(0);
                int m = jd8Var.m();
                tf3Var.f = 0;
                tf3Var.a(m, false);
                tf3Var.l(jd8Var.a, 0, 4, false);
                jd8Var.N(0);
                if (jd8Var.m() == 0) {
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
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.f = re4Var;
    }

    public final jd8 g(tf3 tf3Var) {
        int i = this.l;
        jd8 jd8Var = this.d;
        byte[] bArr = jd8Var.a;
        if (i > bArr.length) {
            jd8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            jd8Var.N(0);
        }
        jd8Var.M(this.l);
        tf3Var.f(jd8Var.a, 0, this.l, false);
        return jd8Var;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
