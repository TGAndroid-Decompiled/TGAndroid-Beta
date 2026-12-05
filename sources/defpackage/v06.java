package defpackage;

import j$.util.Objects;
import java.util.List;
public final class v06 implements ea4 {
    public ga4 b;
    public byte c;
    public int d;
    public int e;
    public bm7 g;
    public bd3 h;
    public oi2 i;
    public mm7 j;
    public final l48 a = new l48(2);
    public long f = -1;

    @Override
    public final int b(defpackage.fa4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v06.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        String v;
        l48 l48Var = this.a;
        l48Var.K(2);
        ((bd3) fa4Var).d(l48Var.a, 0, 2, false);
        if (l48Var.H() == 65496) {
            while (true) {
                bd3 bd3Var = (bd3) fa4Var;
                l48Var.K(2);
                bd3Var.d(l48Var.a, 0, 2, false);
                int H = l48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                l48Var.K(2);
                bd3Var.d(l48Var.a, 0, 2, false);
                int H2 = l48Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    bd3Var.a(H2, false);
                } else {
                    l48Var.K(H2);
                    bd3Var.d(l48Var.a, 0, H2, false);
                    if (Objects.equals(l48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = l48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(vqd.a[i] + "=\"1\"")) {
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
            mm7 mm7Var = this.j;
            mm7Var.getClass();
            mm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.b = ga4Var;
    }

    public final void g() {
        ga4 ga4Var = this.b;
        ga4Var.getClass();
        ga4Var.B();
        this.b.m0(new od0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        mm7 mm7Var = this.j;
        if (mm7Var != null) {
            mm7Var.getClass();
        }
    }

    @Override
    public final ea4 a() {
        return this;
    }
}
