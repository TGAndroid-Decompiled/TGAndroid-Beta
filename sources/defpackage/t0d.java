package defpackage;

import java.util.List;
public final class t0d implements p84 {
    public r84 a;
    public v5c b;
    public byte c;
    public long d;
    public r0d e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.q84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0d.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        return wmd.a((ob3) q84Var);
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
        r0d r0dVar = this.e;
        if (r0dVar != null) {
            r0dVar.b(j2);
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.a = r84Var;
        this.b = r84Var.e0(0, 1);
        r84Var.C();
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
