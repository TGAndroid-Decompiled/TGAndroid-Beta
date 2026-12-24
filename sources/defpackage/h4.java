package defpackage;

import java.util.List;
public final class h4 implements tf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final ye8 b = new ye8(16384);
    public boolean c;

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        ye8 ye8Var = this.b;
        int read = ((xg3) uf4Var).read(ye8Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        ye8Var.N(0);
        ye8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(ye8Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.uf4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(uf4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.a.g(vf4Var, new rrc(0, 1));
        vf4Var.a0();
        vf4Var.A1(new kf0(-9223372036854775807L));
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
