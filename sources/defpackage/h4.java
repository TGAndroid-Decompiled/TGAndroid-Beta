package defpackage;

import java.util.List;
public final class h4 implements rf4 {
    public final g4 a = new g4(null, 0, "audio/ac4", (byte) 1);
    public final yd8 b = new yd8(16384);
    public boolean c;

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        yd8 yd8Var = this.b;
        int read = ((vg3) sf4Var).read(yd8Var.a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        yd8Var.N(0);
        yd8Var.M(read);
        boolean z = this.c;
        g4 g4Var = this.a;
        if (!z) {
            g4Var.o = 0L;
            this.c = true;
        }
        g4Var.a(yd8Var);
        return 0;
    }

    @Override
    public final boolean c(defpackage.sf4 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4.c(sf4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        this.c = false;
        this.a.c();
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.a.g(tf4Var, new iqc(0, 1));
        tf4Var.Z();
        tf4Var.z1(new kf0(-9223372036854775807L));
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
