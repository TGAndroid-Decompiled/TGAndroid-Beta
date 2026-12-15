package defpackage;

import j$.util.Objects;
import java.util.List;
public final class c36 implements cb4 {
    public eb4 b;
    public byte c;
    public int d;
    public int e;
    public bo7 g;
    public yd3 h;
    public jj2 i;
    public mo7 j;
    public final t68 a = new t68(2);
    public long f = -1;

    @Override
    public final int b(defpackage.db4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c36.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        String v;
        t68 t68Var = this.a;
        t68Var.K(2);
        ((yd3) db4Var).f(t68Var.a, 0, 2, false);
        if (t68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) db4Var;
                t68Var.K(2);
                yd3Var.f(t68Var.a, 0, 2, false);
                int H = t68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                t68Var.K(2);
                yd3Var.f(t68Var.a, 0, 2, false);
                int H2 = t68Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    t68Var.K(H2);
                    yd3Var.f(t68Var.a, 0, H2, false);
                    if (Objects.equals(t68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = t68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ptd.a[i] + "=\"1\"")) {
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
            mo7 mo7Var = this.j;
            mo7Var.getClass();
            mo7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.b = eb4Var;
    }

    public final void g() {
        eb4 eb4Var = this.b;
        eb4Var.getClass();
        eb4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        mo7 mo7Var = this.j;
        if (mo7Var != null) {
            mo7Var.getClass();
        }
    }

    @Override
    public final cb4 a() {
        return this;
    }
}
