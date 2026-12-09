package defpackage;

import java.util.List;
public final class n5d implements ma4 {
    public oa4 a;
    public jac b;
    public byte c;
    public long d;
    public l5d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.na4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n5d.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        return nrd.a((md3) na4Var);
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
        l5d l5dVar = this.e;
        if (l5dVar != null) {
            l5dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.a = oa4Var;
        this.b = oa4Var.m0(0, 1);
        oa4Var.A();
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
