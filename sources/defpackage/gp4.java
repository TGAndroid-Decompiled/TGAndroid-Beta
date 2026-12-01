package defpackage;

import java.util.List;
public final class gp4 implements l94 {
    public final m28 a = new m28(4);
    public final m28 b = new m28(9);
    public final m28 c = new m28(11);
    public final m28 d = new m28();
    public final gz9 e;
    public n94 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public j40 o;
    public llc p;

    public gp4() {
        ?? i33Var = new i33(new wp3());
        i33Var.b = -9223372036854775807L;
        i33Var.c = new long[0];
        i33Var.d = new long[0];
        this.e = i33Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.m94 r34, defpackage.h21 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp4.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        m28 m28Var = this.a;
        ic3 ic3Var = (ic3) m94Var;
        ic3Var.d(m28Var.a, 0, 3, false);
        m28Var.N(0);
        if (m28Var.D() == 4607062) {
            ic3Var.d(m28Var.a, 0, 2, false);
            m28Var.N(0);
            if ((m28Var.H() & 250) == 0) {
                ic3Var.d(m28Var.a, 0, 4, false);
                m28Var.N(0);
                int m = m28Var.m();
                ic3Var.f = 0;
                ic3Var.a(m, false);
                ic3Var.d(m28Var.a, 0, 4, false);
                m28Var.N(0);
                if (m28Var.m() == 0) {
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
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.f = n94Var;
    }

    public final m28 g(ic3 ic3Var) {
        int i = this.l;
        m28 m28Var = this.d;
        byte[] bArr = m28Var.a;
        if (i > bArr.length) {
            m28Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            m28Var.N(0);
        }
        m28Var.M(this.l);
        ic3Var.c(m28Var.a, 0, this.l, false);
        return m28Var;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
