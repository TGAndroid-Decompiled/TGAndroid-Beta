package defpackage;

import java.util.List;
public final class h4 implements za4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final m88 b = new m88(16384);
    public boolean c;

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
        m88 m88Var = this.b;
        int read = ((sd3) ab4Var).read(m88Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        m88Var.N(0);
        m88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(m88Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.ab4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(ab4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new ljc(0, 1));
        bb4Var.j0();
        bb4Var.u0(new zd0(-9223372036854775807L));
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
