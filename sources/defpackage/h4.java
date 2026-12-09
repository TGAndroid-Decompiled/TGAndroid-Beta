package defpackage;

import java.util.List;
public final class h4 implements ma4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final z58 b = new z58(16384);
    public boolean c;

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        z58 z58Var = this.b;
        int read = ((md3) na4Var).read(z58Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        z58Var.N(0);
        z58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(z58Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.na4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(na4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.a.h(oa4Var, new yec(0, 1));
        oa4Var.A();
        oa4Var.x0(new yd0(-9223372036854775807L));
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
