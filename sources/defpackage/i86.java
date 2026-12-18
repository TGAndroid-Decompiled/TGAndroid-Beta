package defpackage;

import j$.util.Objects;
import java.util.List;
public final class i86 implements pe4 {
    public re4 b;
    public byte c;
    public int d;
    public int e;
    public ut7 g;
    public tf3 h;
    public mk2 i;
    public fu7 j;
    public final jd8 a = new jd8(2);
    public long f = -1;

    @Override
    public final int b(defpackage.qe4 r26, defpackage.w31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i86.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        String v;
        jd8 jd8Var = this.a;
        jd8Var.K(2);
        ((tf3) qe4Var).l(jd8Var.a, 0, 2, false);
        if (jd8Var.H() == 65496) {
            while (true) {
                tf3 tf3Var = (tf3) qe4Var;
                jd8Var.K(2);
                tf3Var.l(jd8Var.a, 0, 2, false);
                int H = jd8Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                jd8Var.K(2);
                tf3Var.l(jd8Var.a, 0, 2, false);
                int H2 = jd8Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    tf3Var.a(H2, false);
                } else {
                    jd8Var.K(H2);
                    tf3Var.l(jd8Var.a, 0, H2, false);
                    if (Objects.equals(jd8Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = jd8Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(y3e.a[i] + "=\"1\"")) {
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
            fu7 fu7Var = this.j;
            fu7Var.getClass();
            fu7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.b = re4Var;
    }

    public final void g() {
        re4 re4Var = this.b;
        re4Var.getClass();
        re4Var.E0();
        this.b.S1(new ke0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        fu7 fu7Var = this.j;
        if (fu7Var != null) {
            fu7Var.getClass();
        }
    }

    @Override
    public final pe4 a() {
        return this;
    }
}
