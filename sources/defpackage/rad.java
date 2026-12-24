package defpackage;

import java.util.List;
public final class rad implements za4 {
    public bb4 a;
    public wec b;
    public byte c;
    public long d;
    public pad e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.ab4 r26, defpackage.b31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rad.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return uwd.a((sd3) ab4Var);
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
        pad padVar = this.e;
        if (padVar != null) {
            padVar.b(j2);
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.a = bb4Var;
        this.b = bb4Var.r0(0, 1);
        bb4Var.j0();
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
