package defpackage;

import j$.util.Objects;
import java.util.List;
public final class m36 implements xb4 {
    public zb4 b;
    public byte c;
    public int d;
    public int e;
    public ep7 g;
    public td3 h;
    public ui2 i;
    public pp7 j;
    public final r88 a = new r88(2);
    public long f = -1;

    @Override
    public final int b(defpackage.yb4 r26, defpackage.p31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m36.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        String v;
        r88 r88Var = this.a;
        r88Var.K(2);
        ((td3) yb4Var).i(r88Var.a, 0, 2, false);
        if (r88Var.H() == 65496) {
            while (true) {
                td3 td3Var = (td3) yb4Var;
                r88Var.K(2);
                td3Var.i(r88Var.a, 0, 2, false);
                int H = r88Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                r88Var.K(2);
                td3Var.i(r88Var.a, 0, 2, false);
                int H2 = r88Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    td3Var.a(H2, false);
                } else {
                    r88Var.K(H2);
                    td3Var.i(r88Var.a, 0, H2, false);
                    if (Objects.equals(r88Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = r88Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(zjg.a[i] + "=\"1\"")) {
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
            pp7 pp7Var = this.j;
            pp7Var.getClass();
            pp7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.b = zb4Var;
    }

    public final void g() {
        zb4 zb4Var = this.b;
        zb4Var.getClass();
        zb4Var.z0();
        this.b.h1(new pe0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        pp7 pp7Var = this.j;
        if (pp7Var != null) {
            pp7Var.getClass();
        }
    }

    @Override
    public final xb4 a() {
        return this;
    }
}
