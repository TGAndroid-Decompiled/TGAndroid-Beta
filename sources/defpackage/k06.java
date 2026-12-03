package defpackage;

import j$.util.Objects;
import java.util.List;
public final class k06 implements ea4 {
    public ga4 b;
    public byte c;
    public int d;
    public int e;
    public pl7 g;
    public bd3 h;
    public oi2 i;
    public am7 j;
    public final c38 a = new c38(2);
    public long f = -1;

    @Override
    public final int b(defpackage.fa4 r26, defpackage.t21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k06.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        String v;
        c38 c38Var = this.a;
        c38Var.K(2);
        ((bd3) fa4Var).d(c38Var.a, 0, 2, false);
        if (c38Var.H() == 65496) {
            while (true) {
                bd3 bd3Var = (bd3) fa4Var;
                c38Var.K(2);
                bd3Var.d(c38Var.a, 0, 2, false);
                int H = c38Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                c38Var.K(2);
                bd3Var.d(c38Var.a, 0, 2, false);
                int H2 = c38Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    bd3Var.a(H2, false);
                } else {
                    c38Var.K(H2);
                    bd3Var.d(c38Var.a, 0, H2, false);
                    if (Objects.equals(c38Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = c38Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(fpd.a[i] + "=\"1\"")) {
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
            am7 am7Var = this.j;
            am7Var.getClass();
            am7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.b = ga4Var;
    }

    public final void g() {
        ga4 ga4Var = this.b;
        ga4Var.getClass();
        ga4Var.B();
        this.b.m0(new nd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        am7 am7Var = this.j;
        if (am7Var != null) {
            am7Var.getClass();
        }
    }

    @Override
    public final ea4 a() {
        return this;
    }
}
