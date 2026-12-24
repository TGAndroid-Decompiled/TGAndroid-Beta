package defpackage;

import j$.util.Objects;
import java.util.List;
public final class p36 implements za4 {
    public bb4 b;
    public byte c;
    public int d;
    public int e;
    public fp7 g;
    public sd3 h;
    public jj2 i;
    public qp7 j;
    public final m88 a = new m88(2);
    public long f = -1;

    @Override
    public final int b(defpackage.ab4 r26, defpackage.b31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p36.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        String v;
        m88 m88Var = this.a;
        m88Var.K(2);
        ((sd3) ab4Var).d(m88Var.a, 0, 2, false);
        if (m88Var.H() == 65496) {
            while (true) {
                sd3 sd3Var = (sd3) ab4Var;
                m88Var.K(2);
                sd3Var.d(m88Var.a, 0, 2, false);
                int H = m88Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                m88Var.K(2);
                sd3Var.d(m88Var.a, 0, 2, false);
                int H2 = m88Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    sd3Var.a(H2, false);
                } else {
                    m88Var.K(H2);
                    sd3Var.d(m88Var.a, 0, H2, false);
                    if (Objects.equals(m88Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = m88Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ywd.a[i] + "=\"1\"")) {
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
            qp7 qp7Var = this.j;
            qp7Var.getClass();
            qp7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    public final void g() {
        bb4 bb4Var = this.b;
        bb4Var.getClass();
        bb4Var.j0();
        this.b.u0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        qp7 qp7Var = this.j;
        if (qp7Var != null) {
            qp7Var.getClass();
        }
    }

    @Override
    public final za4 a() {
        return this;
    }
}
