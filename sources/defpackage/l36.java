package defpackage;

import j$.util.Objects;
import java.util.List;
public final class l36 implements wb4 {
    public yb4 b;
    public byte c;
    public int d;
    public int e;
    public zn7 g;
    public sd3 h;
    public ti2 i;
    public ko7 j;
    public final z68 a = new z68(2);
    public long f = -1;

    @Override
    public final int b(defpackage.xb4 r26, defpackage.o31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l36.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        String v;
        z68 z68Var = this.a;
        z68Var.K(2);
        ((sd3) xb4Var).i(z68Var.a, 0, 2, false);
        if (z68Var.H() == 65496) {
            while (true) {
                sd3 sd3Var = (sd3) xb4Var;
                z68Var.K(2);
                sd3Var.i(z68Var.a, 0, 2, false);
                int H = z68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                z68Var.K(2);
                sd3Var.i(z68Var.a, 0, 2, false);
                int H2 = z68Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    sd3Var.a(H2, false);
                } else {
                    z68Var.K(H2);
                    sd3Var.i(z68Var.a, 0, H2, false);
                    if (Objects.equals(z68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = z68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ggg.a[i] + "=\"1\"")) {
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
            ko7 ko7Var = this.j;
            ko7Var.getClass();
            ko7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.b = yb4Var;
    }

    public final void g() {
        yb4 yb4Var = this.b;
        yb4Var.getClass();
        yb4Var.n0();
        this.b.Z0(new pe0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        ko7 ko7Var = this.j;
        if (ko7Var != null) {
            ko7Var.getClass();
        }
    }

    @Override
    public final wb4 a() {
        return this;
    }
}
