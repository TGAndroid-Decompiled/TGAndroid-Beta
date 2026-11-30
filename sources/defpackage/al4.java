package defpackage;

import java.util.List;
public final class al4 implements n84 {
    public p84 f;
    public o4c g;
    public ch7 i;
    public cl4 j;
    public int k;
    public int l;
    public zk4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final b08 b = new b08(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w11 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.o84 r32, defpackage.w11 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al4.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        lb3 lb3Var = (lb3) o84Var;
        ioe.a(lb3Var, false, false);
        b08 b08Var = new b08(4);
        lb3Var.d(b08Var.a, 0, 4, false);
        if (b08Var.C() != 1716281667) {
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
            zk4 zk4Var = this.m;
            if (zk4Var != null) {
                zk4Var.d(j2);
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.f = p84Var;
        this.g = p84Var.e0(0, 1);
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
