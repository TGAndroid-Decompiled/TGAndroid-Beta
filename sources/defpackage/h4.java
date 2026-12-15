package defpackage;

import java.util.List;
public final class h4 implements za4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final p68 b = new p68(16384);
    public boolean c;

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        p68 p68Var = this.b;
        int read = ((yd3) ab4Var).read(p68Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        p68Var.N(0);
        p68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(p68Var);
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
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a.h(bb4Var, new mgc(0, 1));
        bb4Var.C();
        bb4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
