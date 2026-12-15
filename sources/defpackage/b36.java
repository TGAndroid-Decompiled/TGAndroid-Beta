package defpackage;

import j$.util.Objects;
import java.util.List;
public final class b36 implements bb4 {
    public db4 b;
    public byte c;
    public int d;
    public int e;
    public ao7 g;
    public yd3 h;
    public jj2 i;
    public lo7 j;
    public final s68 a = new s68(2);
    public long f = -1;

    @Override
    public final int b(defpackage.cb4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b36.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        String v;
        s68 s68Var = this.a;
        s68Var.K(2);
        ((yd3) cb4Var).f(s68Var.a, 0, 2, false);
        if (s68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) cb4Var;
                s68Var.K(2);
                yd3Var.f(s68Var.a, 0, 2, false);
                int H = s68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                s68Var.K(2);
                yd3Var.f(s68Var.a, 0, 2, false);
                int H2 = s68Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    s68Var.K(H2);
                    yd3Var.f(s68Var.a, 0, H2, false);
                    if (Objects.equals(s68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = s68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(ntd.a[i] + "=\"1\"")) {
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
            lo7 lo7Var = this.j;
            lo7Var.getClass();
            lo7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.b = db4Var;
    }

    public final void g() {
        db4 db4Var = this.b;
        db4Var.getClass();
        db4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        lo7 lo7Var = this.j;
        if (lo7Var != null) {
            lo7Var.getClass();
        }
    }

    @Override
    public final bb4 a() {
        return this;
    }
}
