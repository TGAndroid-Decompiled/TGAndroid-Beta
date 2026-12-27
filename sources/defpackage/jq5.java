package defpackage;

import java.util.Collections;
public final class jq5 implements z14 {
    public final rha a;
    public String b;
    public z5e c;
    public iq5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final yx7 g = new yx7(32);
    public final yx7 h = new yx7(33);
    public final yx7 i = new yx7(34);
    public final yx7 j = new yx7(39);
    public final yx7 k = new yx7(40);
    public long m = -9223372036854775807L;
    public final te8 n = new te8();

    public jq5(rha rhaVar) {
        this.a = rhaVar;
    }

    @Override
    public final void a(te8 te8Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = ghe.a;
        while (te8Var.a() > 0) {
            int i3 = te8Var.b;
            int i4 = te8Var.c;
            byte[] bArr = te8Var.a;
            this.l += te8Var.a();
            this.c.e(te8Var.a(), te8Var);
            while (i3 < i4) {
                int b = rnf.b(bArr, i3, i4, this.f);
                if (b == i4) {
                    h(i3, i4, bArr);
                    return;
                }
                int i5 = (bArr[b + 3] & 126) >> 1;
                if (b > 0 && bArr[b - 1] == 0) {
                    b--;
                    i = 4;
                } else {
                    i = 3;
                }
                int i6 = b;
                int i7 = i;
                int i8 = i6 - i3;
                if (i8 > 0) {
                    h(i3, i6, bArr);
                }
                int i9 = i4 - i6;
                long j = this.l - i9;
                if (i8 < 0) {
                    i2 = -i8;
                } else {
                    i2 = 0;
                }
                b(i9, i2, j, this.m);
                i(i9, i5, j, this.m);
                i3 = i6 + i7;
            }
        }
    }

    public final void b(int i, int i2, long j, long j2) {
        t35 t35Var = this.a.d;
        iq5 iq5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (iq5Var.j && iq5Var.g) {
            iq5Var.m = iq5Var.c;
            iq5Var.j = false;
        } else if (iq5Var.h || iq5Var.g) {
            if (z && iq5Var.i) {
                iq5Var.a(i + ((int) (j - iq5Var.b)));
            }
            iq5Var.k = iq5Var.b;
            iq5Var.l = iq5Var.e;
            iq5Var.m = iq5Var.c;
            iq5Var.i = true;
        }
        if (!this.e) {
            yx7 yx7Var = this.g;
            yx7Var.b(i2);
            yx7 yx7Var2 = this.h;
            yx7Var2.b(i2);
            yx7 yx7Var3 = this.i;
            yx7Var3.b(i2);
            if (yx7Var.c && yx7Var2.c && yx7Var3.c) {
                String str = this.b;
                int i3 = yx7Var.e;
                byte[] bArr = new byte[yx7Var2.e + i3 + yx7Var3.e];
                System.arraycopy(yx7Var.d, 0, bArr, 0, i3);
                System.arraycopy(yx7Var2.d, 0, bArr, yx7Var.e, yx7Var2.e);
                System.arraycopy(yx7Var3.d, 0, bArr, yx7Var.e + yx7Var2.e, yx7Var3.e);
                String str2 = null;
                dy7 i4 = rnf.i(yx7Var2.d, 3, yx7Var2.e, null);
                ay7 ay7Var = i4.b;
                if (ay7Var != null) {
                    str2 = ap2.a(ay7Var.a, ay7Var.c, ay7Var.d, ay7Var.f, ay7Var.b, ay7Var.e);
                }
                bx4 bx4Var = new bx4();
                bx4Var.a = str;
                bx4Var.r = vt7.n("video/mp2t");
                bx4Var.s = vt7.n("video/hevc");
                bx4Var.k = str2;
                bx4Var.z = i4.f;
                bx4Var.A = i4.g;
                bx4Var.C = i4.h;
                bx4Var.D = i4.i;
                bx4Var.K = new lq2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                bx4Var.H = i4.j;
                bx4Var.u = i4.k;
                bx4Var.L = i4.a + 1;
                bx4Var.v = Collections.singletonList(bArr);
                cx4 cx4Var = new cx4(bx4Var);
                this.c.g(cx4Var);
                int i5 = cx4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                i4h.q(z2);
                t35Var.o(i5);
                this.e = true;
            }
        }
        yx7 yx7Var4 = this.j;
        boolean b = yx7Var4.b(i2);
        te8 te8Var = this.n;
        if (b) {
            te8Var.L(rnf.m(yx7Var4.e, yx7Var4.d), yx7Var4.d);
            te8Var.O(5);
            t35Var.a(j2, te8Var);
        }
        yx7 yx7Var5 = this.k;
        if (yx7Var5.b(i2)) {
            te8Var.L(rnf.m(yx7Var5.e, yx7Var5.d), yx7Var5.d);
            te8Var.O(5);
            t35Var.a(j2, te8Var);
        }
    }

    @Override
    public final void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        rnf.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        iq5 iq5Var = this.d;
        if (iq5Var != null) {
            iq5Var.f = false;
            iq5Var.g = false;
            iq5Var.h = false;
            iq5Var.i = false;
            iq5Var.j = false;
        }
    }

    @Override
    public final void e() {
        this.c.getClass();
        String str = ghe.a;
        this.a.d.d(0);
        b(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.b = vaeVar.e;
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 2);
        this.c = E0;
        this.d = new iq5(E0);
        this.a.b(of4Var, vaeVar);
    }

    public final void h(int i, int i2, byte[] bArr) {
        boolean z;
        iq5 iq5Var = this.d;
        if (iq5Var.f) {
            int i3 = iq5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                iq5Var.g = z;
                iq5Var.f = false;
            } else {
                iq5Var.d = (i2 - i) + i3;
            }
        }
        if (!this.e) {
            this.g.a(i, i2, bArr);
            this.h.a(i, i2, bArr);
            this.i.a(i, i2, bArr);
        }
        this.j.a(i, i2, bArr);
        this.k.a(i, i2, bArr);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        iq5 iq5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        iq5Var.g = false;
        iq5Var.h = false;
        iq5Var.e = j2;
        iq5Var.d = 0;
        iq5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (iq5Var.i && !iq5Var.j) {
                if (z2) {
                    iq5Var.a(i);
                }
                iq5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                iq5Var.h = !iq5Var.j;
                iq5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        iq5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        iq5Var.f = z3;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override
    public final void d() {
    }
}
