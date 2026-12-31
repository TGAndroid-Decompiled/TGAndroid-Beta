package defpackage;

import java.util.List;
public final class m5g implements w94 {
    public y94 a;
    public m8f b;
    public byte c;
    public long d;
    public k5g e;
    public int f;
    public long g;

    @Override
    public final int b(defpackage.x94 r23, defpackage.d31 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m5g.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        return krg.a((ec3) x94Var);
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
        k5g k5gVar = this.e;
        if (k5gVar != null) {
            k5gVar.b(j2);
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.a = y94Var;
        this.b = y94Var.D1(0, 1);
        y94Var.O0();
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
