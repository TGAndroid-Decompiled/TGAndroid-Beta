package defpackage;

import java.util.List;
public final class fl4 implements p84 {
    public r84 f;
    public v5c g;
    public fi7 i;
    public hl4 j;
    public int k;
    public int l;
    public el4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final i18 b = new i18(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w11 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.q84 r32, defpackage.w11 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl4.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        ob3 ob3Var = (ob3) q84Var;
        iqe.a(ob3Var, false, false);
        i18 i18Var = new i18(4);
        ob3Var.d(i18Var.a, 0, 4, false);
        if (i18Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            el4 el4Var = this.m;
            if (el4Var != null) {
                el4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.f = r84Var;
        this.g = r84Var.e0(0, 1);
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
