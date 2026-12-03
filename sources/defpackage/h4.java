package defpackage;

import java.util.List;
public final class h4 implements fa4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final d38 b = new d38(16384);
    public boolean c;

    @Override
    public final int b(ga4 ga4Var, u21 u21Var) {
        d38 d38Var = this.b;
        int read = ((cd3) ga4Var).read(d38Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        d38Var.N(0);
        d38Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(d38Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.ga4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(ga4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.a.h(ha4Var, new jcc(0, 1));
        ha4Var.B();
        ha4Var.m0(new od0(-9223372036854775807L));
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
