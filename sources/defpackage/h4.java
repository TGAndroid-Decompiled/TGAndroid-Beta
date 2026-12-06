package defpackage;

import java.util.List;
public final class h4 implements ia4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final r48 b = new r48(16384);
    public boolean c;

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        r48 r48Var = this.b;
        int read = ((hd3) ja4Var).read(r48Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        r48Var.N(0);
        r48Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(r48Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.ja4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(ja4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.a.h(ka4Var, new eec(0, 1));
        ka4Var.B();
        ka4Var.l0(new td0(-9223372036854775807L));
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
