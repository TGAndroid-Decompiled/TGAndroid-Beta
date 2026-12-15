package defpackage;

import java.util.List;
public final class bo4 implements bb4 {
    public db4 f;
    public dcc g;
    public km7 i;
    public do4 j;
    public int k;
    public int l;
    public ao4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final s68 b = new s68(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.cb4 r32, defpackage.e31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo4.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        yd3 yd3Var = (yd3) cb4Var;
        axe.a(yd3Var, false, false);
        s68 s68Var = new s68(4);
        yd3Var.f(s68Var.a, 0, 4, false);
        if (s68Var.C() != 1716281667) {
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
            ao4 ao4Var = this.m;
            if (ao4Var != null) {
                ao4Var.d(j2);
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
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.f = db4Var;
        this.g = db4Var.m0(0, 1);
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
