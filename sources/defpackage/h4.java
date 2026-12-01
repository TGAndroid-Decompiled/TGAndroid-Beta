package defpackage;

import java.util.List;
public final class h4 implements l94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final m28 b = new m28(16384);
    public boolean c;

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        m28 m28Var = this.b;
        int read = ((ic3) m94Var).read(m28Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        m28Var.N(0);
        m28Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m28Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.m94 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(m94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.a.h(n94Var, new nbc(0, 1));
        n94Var.B();
        n94Var.f0(new ad0(-9223372036854775807L));
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
