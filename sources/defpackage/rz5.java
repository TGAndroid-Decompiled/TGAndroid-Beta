package defpackage;

import j$.util.Objects;
import java.util.List;
public final class rz5 implements l94 {
    public n94 b;
    public byte c;
    public int d;
    public int e;
    public al7 g;
    public ic3 h;
    public bi2 i;
    public ll7 j;
    public final m28 a = new m28(2);
    public long f = -1;

    @Override
    public final int b(defpackage.m94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz5.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        String v;
        m28 m28Var = this.a;
        m28Var.K(2);
        ((ic3) m94Var).d(m28Var.a, 0, 2, false);
        if (m28Var.H() == 65496) {
            while (true) {
                ic3 ic3Var = (ic3) m94Var;
                m28Var.K(2);
                ic3Var.d(m28Var.a, 0, 2, false);
                int H = m28Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                m28Var.K(2);
                ic3Var.d(m28Var.a, 0, 2, false);
                int H2 = m28Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    ic3Var.a(H2, false);
                } else {
                    m28Var.K(H2);
                    ic3Var.d(m28Var.a, 0, H2, false);
                    if (Objects.equals(m28Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = m28Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(fod.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ll7 ll7Var = this.j;
            ll7Var.getClass();
            ll7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.b = n94Var;
    }

    public final void g() {
        n94 n94Var = this.b;
        n94Var.getClass();
        n94Var.B();
        this.b.f0(new ad0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        ll7 ll7Var = this.j;
        if (ll7Var != null) {
            ll7Var.getClass();
        }
    }

    @Override
    public final l94 a() {
        return this;
    }
}
