package defpackage;

import j$.util.Objects;
import java.util.List;
public final class i96 implements mf4 {
    public of4 b;
    public byte c;
    public int d;
    public int e;
    public cv7 g;
    public pg3 h;
    public gl2 i;
    public nv7 j;
    public final te8 a = new te8(2);
    public long f = -1;

    @Override
    public final int b(defpackage.nf4 r26, defpackage.q41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i96.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        String v;
        te8 te8Var = this.a;
        te8Var.K(2);
        ((pg3) nf4Var).e(te8Var.a, 0, 2, false);
        if (te8Var.H() == 65496) {
            while (true) {
                pg3 pg3Var = (pg3) nf4Var;
                te8Var.K(2);
                pg3Var.e(te8Var.a, 0, 2, false);
                int H = te8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                te8Var.K(2);
                pg3Var.e(te8Var.a, 0, 2, false);
                int H2 = te8Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    pg3Var.a(H2, false);
                } else {
                    te8Var.K(H2);
                    pg3Var.e(te8Var.a, 0, H2, false);
                    if (Objects.equals(te8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = te8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ypf.a[i] + "=\"1\"")) {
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
            nv7 nv7Var = this.j;
            nv7Var.getClass();
            nv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.b = of4Var;
    }

    public final void g() {
        of4 of4Var = this.b;
        of4Var.getClass();
        of4Var.S();
        this.b.F0(new if0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        nv7 nv7Var = this.j;
        if (nv7Var != null) {
            nv7Var.getClass();
        }
    }

    @Override
    public final mf4 a() {
        return this;
    }
}
