package defpackage;

import java.util.List;
public final class h4 implements ea4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final l48 b = new l48(16384);
    public boolean c;

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        l48 l48Var = this.b;
        int read = ((bd3) fa4Var).read(l48Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        l48Var.N(0);
        l48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(l48Var);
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
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a.h(ga4Var, new ydc(0, 1));
        ga4Var.B();
        ga4Var.m0(new od0(-9223372036854775807L));
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
