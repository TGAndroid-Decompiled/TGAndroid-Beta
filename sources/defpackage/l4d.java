package defpackage;

import java.util.List;
public final class l4d implements ea4 {
    public ga4 a;
    public j9c b;
    public byte c;
    public long d;
    public j4d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.fa4 r26, defpackage.u21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4d.b(fa4, u21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        return qqd.a((bd3) fa4Var);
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
        j4d j4dVar = this.e;
        if (j4dVar != null) {
            j4dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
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
