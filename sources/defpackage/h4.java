package defpackage;

import java.util.List;
public final class h4 implements ea4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final c38 b = new c38(16384);
    public boolean c;

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        c38 c38Var = this.b;
        int read = ((bd3) fa4Var).read(c38Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        c38Var.N(0);
        c38Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(c38Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.fa4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(fa4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a.h(ga4Var, new icc(0, 1));
        ga4Var.B();
        ga4Var.m0(new nd0(-9223372036854775807L));
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
