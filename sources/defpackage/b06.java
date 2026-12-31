package defpackage;

import j$.util.Objects;
import java.util.List;
public final class b06 implements w94 {
    public y94 b;
    public byte c;
    public int d;
    public int e;
    public yk7 g;
    public ec3 h;
    public hh2 i;
    public jl7 j;
    public final h48 a = new h48(2);
    public long f = -1;

    @Override
    public final int b(defpackage.x94 r26, defpackage.d31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b06.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        String v;
        h48 h48Var = this.a;
        h48Var.K(2);
        ((ec3) x94Var).f(h48Var.a, 0, 2, false);
        if (h48Var.H() == 65496) {
            while (true) {
                ec3 ec3Var = (ec3) x94Var;
                h48Var.K(2);
                ec3Var.f(h48Var.a, 0, 2, false);
                int H = h48Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                h48Var.K(2);
                ec3Var.f(h48Var.a, 0, 2, false);
                int H2 = h48Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    ec3Var.a(H2, false);
                } else {
                    h48Var.K(H2);
                    ec3Var.f(h48Var.a, 0, H2, false);
                    if (Objects.equals(h48Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = h48Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(qrg.a[i] + "=\"1\"")) {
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
            jl7 jl7Var = this.j;
            jl7Var.getClass();
            jl7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.b = y94Var;
    }

    public final void g() {
        y94 y94Var = this.b;
        y94Var.getClass();
        y94Var.O0();
        this.b.S1(new ke0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        jl7 jl7Var = this.j;
        if (jl7Var != null) {
            jl7Var.getClass();
        }
    }

    @Override
    public final w94 a() {
        return this;
    }
}
