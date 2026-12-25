package defpackage;

import java.util.List;
public final class cw4 implements rf4 {
    public final yd8 a = new yd8(4);
    public final yd8 b = new yd8(9);
    public final yd8 c = new yd8(11);
    public final yd8 d = new yd8();
    public final rba e;
    public tf4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t60 o;
    public b2d p;

    public cw4() {
        ?? d73Var = new d73(new jv3());
        d73Var.b = -9223372036854775807L;
        d73Var.c = new long[0];
        d73Var.d = new long[0];
        this.e = d73Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.sf4 r34, defpackage.u41 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw4.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        yd8 yd8Var = this.a;
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(yd8Var.a, 0, 3, false);
        yd8Var.N(0);
        if (yd8Var.D() == 4607062) {
            vg3Var.h(yd8Var.a, 0, 2, false);
            yd8Var.N(0);
            if ((yd8Var.H() & 250) == 0) {
                vg3Var.h(yd8Var.a, 0, 4, false);
                yd8Var.N(0);
                int m = yd8Var.m();
                vg3Var.f = 0;
                vg3Var.a(m, false);
                vg3Var.h(yd8Var.a, 0, 4, false);
                yd8Var.N(0);
                if (yd8Var.m() == 0) {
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.f = tf4Var;
    }

    public final yd8 g(vg3 vg3Var) {
        int i = this.l;
        yd8 yd8Var = this.d;
        byte[] bArr = yd8Var.a;
        if (i > bArr.length) {
            yd8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            yd8Var.N(0);
        }
        yd8Var.M(this.l);
        vg3Var.f(yd8Var.a, 0, this.l, false);
        return yd8Var;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
