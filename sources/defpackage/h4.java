package defpackage;

import java.util.List;
public final class h4 implements mf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final te8 b = new te8(16384);
    public boolean c;

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        te8 te8Var = this.b;
        int read = ((pg3) nf4Var).read(te8Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        te8Var.N(0);
        te8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(te8Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.nf4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(nf4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.a.g(of4Var, new vae(0, 1));
        of4Var.S();
        of4Var.F0(new if0(-9223372036854775807L));
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
