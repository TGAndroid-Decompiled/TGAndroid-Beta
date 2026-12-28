package defpackage;

import java.util.List;
public final class as4 implements wb4 {
    public final z68 a = new z68(4);
    public final z68 b = new z68(9);
    public final z68 c = new z68(11);
    public final z68 d = new z68();
    public final r2a e;
    public yb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c60 o;
    public fdf p;

    public as4() {
        ?? z33Var = new z33(new es3());
        z33Var.b = -9223372036854775807L;
        z33Var.c = new long[0];
        z33Var.d = new long[0];
        this.e = z33Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.xb4 r34, defpackage.o31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.as4.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        z68 z68Var = this.a;
        sd3 sd3Var = (sd3) xb4Var;
        sd3Var.i(z68Var.a, 0, 3, false);
        z68Var.N(0);
        if (z68Var.D() == 4607062) {
            sd3Var.i(z68Var.a, 0, 2, false);
            z68Var.N(0);
            if ((z68Var.H() & 250) == 0) {
                sd3Var.i(z68Var.a, 0, 4, false);
                z68Var.N(0);
                int m = z68Var.m();
                sd3Var.f = 0;
                sd3Var.a(m, false);
                sd3Var.i(z68Var.a, 0, 4, false);
                z68Var.N(0);
                if (z68Var.m() == 0) {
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
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.f = yb4Var;
    }

    public final z68 g(sd3 sd3Var) {
        int i = this.l;
        z68 z68Var = this.d;
        byte[] bArr = z68Var.a;
        if (i > bArr.length) {
            z68Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            z68Var.N(0);
        }
        z68Var.M(this.l);
        sd3Var.g(z68Var.a, 0, this.l, false);
        return z68Var;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
