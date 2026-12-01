package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qz5 implements k94 {
    public m94 b;
    public byte c;
    public int d;
    public int e;
    public zk7 g;
    public ic3 h;
    public bi2 i;
    public kl7 j;
    public final j28 a = new j28(2);
    public long f = -1;

    @Override
    public final int b(defpackage.l94 r26, defpackage.h21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        String v;
        j28 j28Var = this.a;
        j28Var.K(2);
        ((ic3) l94Var).d(j28Var.a, 0, 2, false);
        if (j28Var.H() == 65496) {
            while (true) {
                ic3 ic3Var = (ic3) l94Var;
                j28Var.K(2);
                ic3Var.d(j28Var.a, 0, 2, false);
                int H = j28Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                j28Var.K(2);
                ic3Var.d(j28Var.a, 0, 2, false);
                int H2 = j28Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    ic3Var.a(H2, false);
                } else {
                    j28Var.K(H2);
                    ic3Var.d(j28Var.a, 0, H2, false);
                    if (Objects.equals(j28Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = j28Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(cod.a[i] + "=\"1\"")) {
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
            kl7 kl7Var = this.j;
            kl7Var.getClass();
            kl7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return zd9.e;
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
        kl7 kl7Var = this.j;
        if (kl7Var != null) {
            kl7Var.getClass();
        }
    }

    @Override
    public final k94 a() {
        return this;
    }
}
