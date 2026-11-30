package defpackage;

import java.util.List;
public final class czc implements n84 {
    public p84 a;
    public o4c b;
    public byte c;
    public long d;
    public azc e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.o84 r26, defpackage.w11 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.czc.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        return ald.a((lb3) o84Var);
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
        azc azcVar = this.e;
        if (azcVar != null) {
            azcVar.b(j2);
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.a = p84Var;
        this.b = p84Var.e0(0, 1);
        p84Var.D();
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
