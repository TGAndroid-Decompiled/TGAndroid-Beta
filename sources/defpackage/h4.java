package defpackage;

import java.util.List;
public final class h4 implements bb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final s68 b = new s68(16384);
    public boolean c;

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        s68 s68Var = this.b;
        int read = ((yd3) cb4Var).read(s68Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        s68Var.N(0);
        s68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(s68Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.cb4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(cb4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.a.h(db4Var, new tgc(0, 1));
        db4Var.C();
        db4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
