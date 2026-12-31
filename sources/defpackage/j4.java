package defpackage;

import java.util.List;
public final class j4 implements w94 {
    public final i4 a = new i4(null, 0, "audio/ac4", (byte) 1);
    public final h48 b = new h48(16384);
    public boolean c;

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        h48 h48Var = this.b;
        int read = ((ec3) x94Var).read(h48Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        h48Var.N(0);
        h48Var.M(read);
        boolean z = this.c;
        i4 i4Var = this.a;
        if (!z) {
            i4Var.o = 0L;
            this.c = true;
        }
        i4Var.c(h48Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.x94 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4.c(x94):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.a.h(y94Var, new mdf(0, 1));
        y94Var.O0();
        y94Var.S1(new ke0(-9223372036854775807L));
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
