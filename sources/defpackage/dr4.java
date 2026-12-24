package defpackage;

import java.util.List;
public final class dr4 implements za4 {
    public final m88 a = new m88(4);
    public final m88 b = new m88(9);
    public final m88 c = new m88(11);
    public final m88 d = new m88();
    public final h5a e;
    public bb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public i50 o;
    public cuc p;

    public dr4() {
        ?? t43Var = new t43(new sr3());
        t43Var.b = -9223372036854775807L;
        t43Var.c = new long[0];
        t43Var.d = new long[0];
        this.e = t43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.ab4 r34, defpackage.b31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr4.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        m88 m88Var = this.a;
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(m88Var.a, 0, 3, false);
        m88Var.N(0);
        if (m88Var.D() == 4607062) {
            sd3Var.d(m88Var.a, 0, 2, false);
            m88Var.N(0);
            if ((m88Var.H() & 250) == 0) {
                sd3Var.d(m88Var.a, 0, 4, false);
                m88Var.N(0);
                int m = m88Var.m();
                sd3Var.f = 0;
                sd3Var.a(m, false);
                sd3Var.d(m88Var.a, 0, 4, false);
                m88Var.N(0);
                if (m88Var.m() == 0) {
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.f = bb4Var;
    }

    public final m88 g(sd3 sd3Var) {
        int i = this.l;
        m88 m88Var = this.d;
        byte[] bArr = m88Var.a;
        if (i > bArr.length) {
            m88Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            m88Var.N(0);
        }
        m88Var.M(this.l);
        sd3Var.c(m88Var.a, 0, this.l, false);
        return m88Var;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
