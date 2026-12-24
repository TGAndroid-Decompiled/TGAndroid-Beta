package defpackage;

import j$.util.Objects;
import java.util.List;
public final class q96 implements tf4 {
    public vf4 b;
    public byte c;
    public int d;
    public int e;
    public gv7 g;
    public xg3 h;
    public pl2 i;
    public rv7 j;
    public final ye8 a = new ye8(2);
    public long f = -1;

    @Override
    public final int b(defpackage.uf4 r26, defpackage.w41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q96.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        String v;
        ye8 ye8Var = this.a;
        ye8Var.K(2);
        ((xg3) uf4Var).h(ye8Var.a, 0, 2, false);
        if (ye8Var.H() == 65496) {
            while (true) {
                xg3 xg3Var = (xg3) uf4Var;
                ye8Var.K(2);
                xg3Var.h(ye8Var.a, 0, 2, false);
                int H = ye8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                ye8Var.K(2);
                xg3Var.h(ye8Var.a, 0, 2, false);
                int H2 = ye8Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    xg3Var.a(H2, false);
                } else {
                    ye8Var.K(H2);
                    xg3Var.h(ye8Var.a, 0, H2, false);
                    if (Objects.equals(ye8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = ye8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(n6e.a[i] + "=\"1\"")) {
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
            rv7 rv7Var = this.j;
            rv7Var.getClass();
            rv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.b = vf4Var;
    }

    public final void g() {
        vf4 vf4Var = this.b;
        vf4Var.getClass();
        vf4Var.a0();
        this.b.A1(new kf0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        rv7 rv7Var = this.j;
        if (rv7Var != null) {
            rv7Var.getClass();
        }
    }

    @Override
    public final tf4 a() {
        return this;
    }
}
