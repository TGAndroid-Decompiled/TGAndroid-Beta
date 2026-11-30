package defpackage;

import java.util.List;
public final class h4 implements p84 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final i18 b = new i18(16384);
    public boolean c;

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        i18 i18Var = this.b;
        int read = ((ob3) q84Var).read(i18Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        i18Var.N(0);
        i18Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(i18Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.q84 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(q84):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.a.h(r84Var, new iac(0, 1));
        r84Var.C();
        r84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
