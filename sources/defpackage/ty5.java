package defpackage;

import j$.util.Objects;
import java.util.List;
public final class ty5 implements p84 {
    public r84 b;
    public byte c;
    public int d;
    public int e;
    public zj7 g;
    public ob3 h;
    public ih2 i;
    public kk7 j;
    public final i18 a = new i18(2);
    public long f = -1;

    @Override
    public final int b(defpackage.q84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty5.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        String v;
        i18 i18Var = this.a;
        i18Var.K(2);
        ((ob3) q84Var).d(i18Var.a, 0, 2, false);
        if (i18Var.H() == 65496) {
            while (true) {
                ob3 ob3Var = (ob3) q84Var;
                i18Var.K(2);
                ob3Var.d(i18Var.a, 0, 2, false);
                int H = i18Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                i18Var.K(2);
                ob3Var.d(i18Var.a, 0, 2, false);
                int H2 = i18Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    ob3Var.a(H2, false);
                } else {
                    i18Var.K(H2);
                    ob3Var.d(i18Var.a, 0, H2, false);
                    if (Objects.equals(i18Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = i18Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(bnd.a[i] + "=\"1\"")) {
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
            kk7 kk7Var = this.j;
            kk7Var.getClass();
            kk7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.b = r84Var;
    }

    public final void g() {
        r84 r84Var = this.b;
        r84Var.getClass();
        r84Var.C();
        this.b.m0(new qc0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        kk7 kk7Var = this.j;
        if (kk7Var != null) {
            kk7Var.getClass();
        }
    }

    @Override
    public final p84 a() {
        return this;
    }
}
