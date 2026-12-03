package defpackage;

import java.util.List;
public final class v2d implements ea4 {
    public ga4 a;
    public u7c b;
    public byte c;
    public long d;
    public t2d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.fa4 r26, defpackage.t21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2d.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        return apd.a((bd3) fa4Var);
    }

    @Override
    public final void d(long j, long j2) {
        byte b;
        if (j == 0) {
            b = 0;
        } else {
            b = 4;
        }
        this.c = b;
        t2d t2dVar = this.e;
        if (t2dVar != null) {
            t2dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.a = ga4Var;
        this.b = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
