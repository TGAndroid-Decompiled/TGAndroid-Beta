package defpackage;

import java.util.List;
public final class h4 implements cb4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final t68 b = new t68(16384);
    public boolean c;

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        t68 t68Var = this.b;
        int read = ((yd3) db4Var).read(t68Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        t68Var.N(0);
        t68Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(t68Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.db4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(db4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.a.h(eb4Var, new vgc(0, 1));
        eb4Var.C();
        eb4Var.w0(new zd0(-9223372036854775807L));
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
