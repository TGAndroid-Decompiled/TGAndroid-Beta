package defpackage;

import java.util.List;
public final class g7d implements bb4 {
    public db4 a;
    public dcc b;
    public byte c;
    public long d;
    public e7d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.cb4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7d.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        return itd.a((yd3) cb4Var);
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
        e7d e7dVar = this.e;
        if (e7dVar != null) {
            e7dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.a = db4Var;
        this.b = db4Var.m0(0, 1);
        db4Var.C();
    }

    @Override
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
