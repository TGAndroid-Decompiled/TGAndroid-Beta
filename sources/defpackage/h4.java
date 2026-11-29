package defpackage;

import java.util.List;
public final class h4 implements h94 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final n08 b = new n08(16384);
    public boolean c;

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        n08 n08Var = this.b;
        int read = ((kc3) i94Var).read(n08Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        n08Var.N(0);
        n08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(n08Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.i94 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(i94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.a.h(j94Var, new m9c(0, 1));
        j94Var.B();
        j94Var.m0(new qd0(-9223372036854775807L));
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
