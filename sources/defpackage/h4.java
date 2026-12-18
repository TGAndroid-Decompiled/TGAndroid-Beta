package defpackage;

import java.util.List;
public final class h4 implements pe4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final jd8 b = new jd8(16384);
    public boolean c;

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        jd8 jd8Var = this.b;
        int read = ((tf3) qe4Var).read(jd8Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        jd8Var.N(0);
        jd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(jd8Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.qe4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(qe4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.a.h(re4Var, new mpc(0, 1));
        re4Var.E0();
        re4Var.S1(new ke0(-9223372036854775807L));
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
