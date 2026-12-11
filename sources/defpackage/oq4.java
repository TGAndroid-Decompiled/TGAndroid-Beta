package defpackage;

import java.util.List;
public final class oq4 implements la4 {
    public final o58 a = new o58(4);
    public final o58 b = new o58(9);
    public final o58 c = new o58(11);
    public final o58 d = new o58();
    public final b2a e;
    public na4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public h50 o;
    public qoc p;

    public oq4() {
        ?? k43Var = new k43(new yq3());
        k43Var.b = -9223372036854775807L;
        k43Var.c = new long[0];
        k43Var.d = new long[0];
        this.e = k43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.ma4 r34, defpackage.e31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq4.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        o58 o58Var = this.a;
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(o58Var.a, 0, 3, false);
        o58Var.N(0);
        if (o58Var.D() == 4607062) {
            kd3Var.d(o58Var.a, 0, 2, false);
            o58Var.N(0);
            if ((o58Var.H() & 250) == 0) {
                kd3Var.d(o58Var.a, 0, 4, false);
                o58Var.N(0);
                int m = o58Var.m();
                kd3Var.f = 0;
                kd3Var.a(m, false);
                kd3Var.d(o58Var.a, 0, 4, false);
                o58Var.N(0);
                if (o58Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.f = na4Var;
    }

    public final o58 g(kd3 kd3Var) {
        int i = this.l;
        o58 o58Var = this.d;
        byte[] bArr = o58Var.a;
        if (i > bArr.length) {
            o58Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            o58Var.N(0);
        }
        o58Var.M(this.l);
        kd3Var.c(o58Var.a, 0, this.l, false);
        return o58Var;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
