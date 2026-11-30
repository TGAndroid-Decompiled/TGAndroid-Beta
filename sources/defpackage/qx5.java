package defpackage;

import j$.util.Objects;
import java.util.List;
public final class qx5 implements n84 {
    public p84 b;
    public byte c;
    public int d;
    public int e;
    public xi7 g;
    public lb3 h;
    public hh2 i;
    public ij7 j;
    public final b08 a = new b08(2);
    public long f = -1;

    @Override
    public final int b(defpackage.o84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx5.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        String v;
        b08 b08Var = this.a;
        b08Var.K(2);
        ((lb3) o84Var).d(b08Var.a, 0, 2, false);
        if (b08Var.H() == 65496) {
            while (true) {
                lb3 lb3Var = (lb3) o84Var;
                b08Var.K(2);
                lb3Var.d(b08Var.a, 0, 2, false);
                int H = b08Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                b08Var.K(2);
                lb3Var.d(b08Var.a, 0, 2, false);
                int H2 = b08Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    lb3Var.a(H2, false);
                } else {
                    b08Var.K(H2);
                    lb3Var.d(b08Var.a, 0, H2, false);
                    if (Objects.equals(b08Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = b08Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(gld.a[i] + "=\"1\"")) {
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
            ij7 ij7Var = this.j;
            ij7Var.getClass();
            ij7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.b = p84Var;
    }

    public final void g() {
        p84 p84Var = this.b;
        p84Var.getClass();
        p84Var.D();
        this.b.m0(new qc0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        ij7 ij7Var = this.j;
        if (ij7Var != null) {
            ij7Var.getClass();
        }
    }

    @Override
    public final n84 a() {
        return this;
    }
}
