package defpackage;

import j$.util.Objects;
import java.util.List;
public final class d26 implements la4 {
    public na4 b;
    public byte c;
    public int d;
    public int e;
    public an7 g;
    public kd3 h;
    public xi2 i;
    public ln7 j;
    public final o58 a = new o58(2);
    public long f = -1;

    @Override
    public final int b(defpackage.ma4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d26.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        String v;
        o58 o58Var = this.a;
        o58Var.K(2);
        ((kd3) ma4Var).d(o58Var.a, 0, 2, false);
        if (o58Var.H() == 65496) {
            while (true) {
                kd3 kd3Var = (kd3) ma4Var;
                o58Var.K(2);
                kd3Var.d(o58Var.a, 0, 2, false);
                int H = o58Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                o58Var.K(2);
                kd3Var.d(o58Var.a, 0, 2, false);
                int H2 = o58Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    kd3Var.a(H2, false);
                } else {
                    o58Var.K(H2);
                    kd3Var.d(o58Var.a, 0, H2, false);
                    if (Objects.equals(o58Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = o58Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(mrd.a[i] + "=\"1\"")) {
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
            ln7 ln7Var = this.j;
            ln7Var.getClass();
            ln7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.b = na4Var;
    }

    public final void g() {
        na4 na4Var = this.b;
        na4Var.getClass();
        na4Var.B();
        this.b.Q0(new yd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        ln7 ln7Var = this.j;
        if (ln7Var != null) {
            ln7Var.getClass();
        }
    }

    @Override
    public final la4 a() {
        return this;
    }
}
