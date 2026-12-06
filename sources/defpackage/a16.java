package defpackage;

import j$.util.Objects;
import java.util.List;
public final class a16 implements ia4 {
    public ka4 b;
    public byte c;
    public int d;
    public int e;
    public hm7 g;
    public hd3 h;
    public ti2 i;
    public sm7 j;
    public final r48 a = new r48(2);
    public long f = -1;

    @Override
    public final int b(defpackage.ja4 r26, defpackage.z21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a16.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        String v;
        r48 r48Var = this.a;
        r48Var.K(2);
        ((hd3) ja4Var).d(r48Var.a, 0, 2, false);
        if (r48Var.H() == 65496) {
            while (true) {
                hd3 hd3Var = (hd3) ja4Var;
                r48Var.K(2);
                hd3Var.d(r48Var.a, 0, 2, false);
                int H = r48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                r48Var.K(2);
                hd3Var.d(r48Var.a, 0, 2, false);
                int H2 = r48Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    hd3Var.a(H2, false);
                } else {
                    r48Var.K(H2);
                    hd3Var.d(r48Var.a, 0, H2, false);
                    if (Objects.equals(r48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = r48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(zqd.a[i] + "=\"1\"")) {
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
            sm7 sm7Var = this.j;
            sm7Var.getClass();
            sm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.b = ka4Var;
    }

    public final void g() {
        ka4 ka4Var = this.b;
        ka4Var.getClass();
        ka4Var.B();
        this.b.l0(new td0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        sm7 sm7Var = this.j;
        if (sm7Var != null) {
            sm7Var.getClass();
        }
    }

    @Override
    public final ia4 a() {
        return this;
    }
}
