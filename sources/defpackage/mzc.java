package defpackage;

import java.util.List;
public final class mzc implements h94 {
    public j94 a;
    public y4c b;
    public byte c;
    public long d;
    public kzc e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.i94 r26, defpackage.v21 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzc.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        return pld.a((kc3) i94Var);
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
        kzc kzcVar = this.e;
        if (kzcVar != null) {
            kzcVar.b(j2);
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.a = j94Var;
        this.b = j94Var.e0(0, 1);
        j94Var.B();
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
