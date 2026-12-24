package defpackage;

import java.util.List;
public final class ew4 implements tf4 {
    public final ye8 a = new ye8(4);
    public final ye8 b = new ye8(9);
    public final ye8 c = new ye8(11);
    public final ye8 d = new ye8();
    public final rca e;
    public vf4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public t60 o;
    public m3d p;

    public ew4() {
        ?? f73Var = new f73(new lv3());
        f73Var.b = -9223372036854775807L;
        f73Var.c = new long[0];
        f73Var.d = new long[0];
        this.e = f73Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.uf4 r34, defpackage.w41 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew4.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        ye8 ye8Var = this.a;
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(ye8Var.a, 0, 3, false);
        ye8Var.N(0);
        if (ye8Var.D() == 4607062) {
            xg3Var.h(ye8Var.a, 0, 2, false);
            ye8Var.N(0);
            if ((ye8Var.H() & 250) == 0) {
                xg3Var.h(ye8Var.a, 0, 4, false);
                ye8Var.N(0);
                int m = ye8Var.m();
                xg3Var.f = 0;
                xg3Var.a(m, false);
                xg3Var.h(ye8Var.a, 0, 4, false);
                ye8Var.N(0);
                if (ye8Var.m() == 0) {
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.f = vf4Var;
    }

    public final ye8 g(xg3 xg3Var) {
        int i = this.l;
        ye8 ye8Var = this.d;
        byte[] bArr = ye8Var.a;
        if (i > bArr.length) {
            ye8Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            ye8Var.N(0);
        }
        ye8Var.M(this.l);
        xg3Var.f(ye8Var.a, 0, this.l, false);
        return ye8Var;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
