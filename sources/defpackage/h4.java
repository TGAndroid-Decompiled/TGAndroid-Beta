package defpackage;

import java.util.List;
public final class h4 implements k94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final j28 b = new j28(16384);
    public boolean c;

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        j28 j28Var = this.b;
        int read = ((ic3) l94Var).read(j28Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        j28Var.N(0);
        j28Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(j28Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.l94 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(l94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return zd9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.a.h(m94Var, new kbc(0, 1));
        m94Var.B();
        m94Var.f0(new ad0(-9223372036854775807L));
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
