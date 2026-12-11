package defpackage;

import java.util.List;
public final class h4 implements la4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final o58 b = new o58(16384);
    public boolean c;

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        o58 o58Var = this.b;
        int read = ((kd3) ma4Var).read(o58Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        o58Var.N(0);
        o58Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.b(o58Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.ma4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(ma4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.a.h(na4Var, new tec(0, 1));
        na4Var.B();
        na4Var.Q0(new yd0(-9223372036854775807L));
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
