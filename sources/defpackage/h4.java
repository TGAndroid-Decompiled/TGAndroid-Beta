package defpackage;

import java.util.List;
public final class h4 implements wb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final z68 b = new z68(16384);
    public boolean c;

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        z68 z68Var = this.b;
        int read = ((sd3) xb4Var).read(z68Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        z68Var.N(0);
        z68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.e(z68Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.xb4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(xb4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.g();
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.a.k(yb4Var, new o1f(0, 1));
        yb4Var.n0();
        yb4Var.Z0(new pe0(-9223372036854775807L));
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
