package defpackage;

import java.util.List;
public final class k7d implements cb4 {
    public eb4 a;
    public hcc b;
    public byte c;
    public long d;
    public i7d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.db4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7d.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        return mtd.a((yd3) db4Var);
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
        i7d i7dVar = this.e;
        if (i7dVar != null) {
            i7dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.a = eb4Var;
        this.b = eb4Var.m0(0, 1);
        eb4Var.C();
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
