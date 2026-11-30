package defpackage;

import java.util.List;
public final class h4 implements n84 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final b08 b = new b08(16384);
    public boolean c;

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        b08 b08Var = this.b;
        int read = ((lb3) o84Var).read(b08Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        b08Var.N(0);
        b08Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(b08Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.o84 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(o84):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.a.h(p84Var, new b9c(0, 1));
        p84Var.D();
        p84Var.m0(new qc0(-9223372036854775807L));
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
