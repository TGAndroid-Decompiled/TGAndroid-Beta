package defpackage;

import java.util.List;
public final class at4 implements tf4 {
    public vf4 f;
    public vmc g;
    public qt7 i;
    public dt4 j;
    public int k;
    public int l;
    public zs4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final ye8 b = new ye8(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final w41 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.uf4 r32, defpackage.w41 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at4.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        xg3 xg3Var = (xg3) uf4Var;
        cbf.a(xg3Var, false, false);
        ye8 ye8Var = new ye8(4);
        xg3Var.h(ye8Var.a, 0, 4, false);
        if (ye8Var.C() != 1716281667) {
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
            zs4 zs4Var = this.m;
            if (zs4Var != null) {
                zs4Var.d(j2);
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
        this.g = vf4Var.n1(0, 1);
        vf4Var.a0();
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
