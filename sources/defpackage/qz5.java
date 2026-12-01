package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qz5 implements k94 {
    public m94 b;
    public byte c;
    public int d;
    public int e;
    public al7 g;
    public ic3 h;
    public bi2 i;
    public ll7 j;
    public final n28 a = new n28(2);
    public long f = -1;

    @Override
    public final int b(defpackage.l94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        String v;
        n28 n28Var = this.a;
        n28Var.K(2);
        ((ic3) l94Var).d(n28Var.a, 0, 2, false);
        if (n28Var.H() == 65496) {
            while (true) {
                ic3 ic3Var = (ic3) l94Var;
                n28Var.K(2);
                ic3Var.d(n28Var.a, 0, 2, false);
                int H = n28Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                n28Var.K(2);
                ic3Var.d(n28Var.a, 0, 2, false);
                int H2 = n28Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    ic3Var.a(H2, false);
                } else {
                    n28Var.K(H2);
                    ic3Var.d(n28Var.a, 0, H2, false);
                    if (Objects.equals(n28Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = n28Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(god.a[i] + "=\"1\"")) {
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
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.b = m94Var;
    }

    public final void g() {
        m94 m94Var = this.b;
        m94Var.getClass();
        m94Var.B();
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
    public final k94 a() {
        return this;
    }
}
