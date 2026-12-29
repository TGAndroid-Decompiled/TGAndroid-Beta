package defpackage;

import java.util.List;
public final class h4 implements xb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final r88 b = new r88(16384);
    public boolean c;

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        r88 r88Var = this.b;
        int read = ((td3) yb4Var).read(r88Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        r88Var.N(0);
        r88Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(r88Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.yb4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(yb4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.g();
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.a.k(zb4Var, new g5f(0, 1));
        zb4Var.z0();
        zb4Var.h1(new pe0(-9223372036854775807L));
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
