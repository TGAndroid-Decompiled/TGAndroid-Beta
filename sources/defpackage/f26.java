package defpackage;

import j$.util.Objects;
import java.util.List;
public final class f26 implements ma4 {
    public oa4 b;
    public byte c;
    public int d;
    public int e;
    public nn7 g;
    public md3 h;
    public xi2 i;
    public yn7 j;
    public final z58 a = new z58(2);
    public long f = -1;

    @Override
    public final int b(defpackage.na4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f26.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        String v;
        z58 z58Var = this.a;
        z58Var.K(2);
        ((md3) na4Var).d(z58Var.a, 0, 2, false);
        if (z58Var.H() == 65496) {
            while (true) {
                md3 md3Var = (md3) na4Var;
                z58Var.K(2);
                md3Var.d(z58Var.a, 0, 2, false);
                int H = z58Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                z58Var.K(2);
                md3Var.d(z58Var.a, 0, 2, false);
                int H2 = z58Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    md3Var.a(H2, false);
                } else {
                    z58Var.K(H2);
                    md3Var.d(z58Var.a, 0, H2, false);
                    if (Objects.equals(z58Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = z58Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(srd.a[i] + "=\"1\"")) {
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
            yn7 yn7Var = this.j;
            yn7Var.getClass();
            yn7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.b = oa4Var;
    }

    public final void g() {
        oa4 oa4Var = this.b;
        oa4Var.getClass();
        oa4Var.A();
        this.b.x0(new yd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        yn7 yn7Var = this.j;
        if (yn7Var != null) {
            yn7Var.getClass();
        }
    }

    @Override
    public final ma4 a() {
        return this;
    }
}
