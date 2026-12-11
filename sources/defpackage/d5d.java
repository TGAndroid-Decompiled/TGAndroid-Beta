package defpackage;

import java.util.List;
public final class d5d implements la4 {
    public na4 a;
    public dac b;
    public byte c;
    public long d;
    public b5d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.ma4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5d.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        return grd.a((kd3) ma4Var);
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
        b5d b5dVar = this.e;
        if (b5dVar != null) {
            b5dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.a = na4Var;
        this.b = na4Var.o0(0, 1);
        na4Var.B();
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
