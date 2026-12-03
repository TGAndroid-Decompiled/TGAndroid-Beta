package defpackage;

import j$.util.Objects;
import java.util.List;
public final class m06 implements fa4 {
    public ha4 b;
    public byte c;
    public int d;
    public int e;
    public ql7 g;
    public cd3 h;
    public pi2 i;
    public bm7 j;
    public final d38 a = new d38(2);
    public long f = -1;

    @Override
    public final int b(defpackage.ga4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m06.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        String v;
        d38 d38Var = this.a;
        d38Var.K(2);
        ((cd3) ga4Var).d(d38Var.a, 0, 2, false);
        if (d38Var.H() == 65496) {
            while (true) {
                cd3 cd3Var = (cd3) ga4Var;
                d38Var.K(2);
                cd3Var.d(d38Var.a, 0, 2, false);
                int H = d38Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                d38Var.K(2);
                cd3Var.d(d38Var.a, 0, 2, false);
                int H2 = d38Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    cd3Var.a(H2, false);
                } else {
                    d38Var.K(H2);
                    cd3Var.d(d38Var.a, 0, H2, false);
                    if (Objects.equals(d38Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = d38Var.v()) != null) {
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
            bm7 bm7Var = this.j;
            bm7Var.getClass();
            bm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.b = ha4Var;
    }

    public final void g() {
        ha4 ha4Var = this.b;
        ha4Var.getClass();
        ha4Var.B();
        this.b.m0(new od0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        bm7 bm7Var = this.j;
        if (bm7Var != null) {
            bm7Var.getClass();
        }
    }

    @Override
    public final fa4 a() {
        return this;
    }
}
