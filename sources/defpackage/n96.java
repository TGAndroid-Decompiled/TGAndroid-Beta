package defpackage;

import j$.util.Objects;
import java.util.List;
public final class n96 implements rf4 {
    public tf4 b;
    public byte c;
    public int d;
    public int e;
    public su7 g;
    public vg3 h;
    public nl2 i;
    public dv7 j;
    public final yd8 a = new yd8(2);
    public long f = -1;

    @Override
    public final int b(defpackage.sf4 r26, defpackage.u41 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n96.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        String v;
        yd8 yd8Var = this.a;
        yd8Var.K(2);
        ((vg3) sf4Var).h(yd8Var.a, 0, 2, false);
        if (yd8Var.H() == 65496) {
            while (true) {
                vg3 vg3Var = (vg3) sf4Var;
                yd8Var.K(2);
                vg3Var.h(yd8Var.a, 0, 2, false);
                int H = yd8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                yd8Var.K(2);
                vg3Var.h(yd8Var.a, 0, 2, false);
                int H2 = yd8Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    vg3Var.a(H2, false);
                } else {
                    yd8Var.K(H2);
                    vg3Var.h(yd8Var.a, 0, H2, false);
                    if (Objects.equals(yd8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = yd8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(i5e.a[i] + "=\"1\"")) {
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
            dv7 dv7Var = this.j;
            dv7Var.getClass();
            dv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.b = tf4Var;
    }

    public final void g() {
        tf4 tf4Var = this.b;
        tf4Var.getClass();
        tf4Var.Z();
        this.b.z1(new kf0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        dv7 dv7Var = this.j;
        if (dv7Var != null) {
            dv7Var.getClass();
        }
    }

    @Override
    public final rf4 a() {
        return this;
    }
}
