package defpackage;

import java.util.Collections;
public final class ci5 implements ex3 {
    public final z4a a;
    public String b;
    public v7c c;
    public bi5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final ao7 g = new ao7(32);
    public final ao7 h = new ao7(33);
    public final ao7 i = new ao7(34);
    public final ao7 j = new ao7(39);
    public final ao7 k = new ao7(40);
    public long m = -9223372036854775807L;
    public final d38 n = new d38();

    public ci5(z4a z4aVar) {
        this.a = z4aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        kx4 kx4Var = this.a.d;
        bi5 bi5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (bi5Var.j && bi5Var.g) {
            bi5Var.m = bi5Var.c;
            bi5Var.j = false;
        } else if (bi5Var.h || bi5Var.g) {
            if (z && bi5Var.i) {
                bi5Var.a(i + ((int) (j - bi5Var.b)));
            }
            bi5Var.k = bi5Var.b;
            bi5Var.l = bi5Var.e;
            bi5Var.m = bi5Var.c;
            bi5Var.i = true;
        }
        if (!this.e) {
            ao7 ao7Var = this.g;
            ao7Var.b(i2);
            ao7 ao7Var2 = this.h;
            ao7Var2.b(i2);
            ao7 ao7Var3 = this.i;
            ao7Var3.b(i2);
            if (ao7Var.c && ao7Var2.c && ao7Var3.c) {
                String str = this.b;
                int i3 = ao7Var.e;
                byte[] bArr = new byte[ao7Var2.e + i3 + ao7Var3.e];
                System.arraycopy(ao7Var.d, 0, bArr, 0, i3);
                System.arraycopy(ao7Var2.d, 0, bArr, ao7Var.e, ao7Var2.e);
                System.arraycopy(ao7Var3.d, 0, bArr, ao7Var.e + ao7Var2.e, ao7Var3.e);
                String str2 = null;
                fo7 i4 = kmd.i(ao7Var2.d, 3, ao7Var2.e, null);
                co7 co7Var = i4.b;
                if (co7Var != null) {
                    str2 = jm2.a(co7Var.a, co7Var.c, co7Var.d, co7Var.f, co7Var.b, co7Var.e);
                }
                dr4 dr4Var = new dr4();
                dr4Var.a = str;
                dr4Var.r = jk7.n("video/mp2t");
                dr4Var.s = jk7.n("video/hevc");
                dr4Var.k = str2;
                dr4Var.z = i4.e;
                dr4Var.A = i4.f;
                dr4Var.C = i4.g;
                dr4Var.D = i4.h;
                dr4Var.K = new tn2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                dr4Var.H = i4.i;
                dr4Var.u = i4.j;
                dr4Var.L = i4.a + 1;
                dr4Var.v = Collections.singletonList(bArr);
                er4 er4Var = new er4(dr4Var);
                this.c.g(er4Var);
                int i5 = er4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                v2f.p(z2);
                kx4Var.o(i5);
                this.e = true;
            }
        }
        ao7 ao7Var4 = this.j;
        boolean b = ao7Var4.b(i2);
        d38 d38Var = this.n;
        if (b) {
            d38Var.L(kmd.m(ao7Var4.e, ao7Var4.d), ao7Var4.d);
            d38Var.O(5);
            kx4Var.a(j2, d38Var);
        }
        ao7 ao7Var5 = this.k;
        if (ao7Var5.b(i2)) {
            d38Var.L(kmd.m(ao7Var5.e, ao7Var5.d), ao7Var5.d);
            d38Var.O(5);
            kx4Var.a(j2, d38Var);
        }
    }

    @Override
    public final void b(d38 d38Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = hic.a;
        while (d38Var.a() > 0) {
            int i3 = d38Var.b;
            int i4 = d38Var.c;
            byte[] bArr = d38Var.a;
            this.l += d38Var.a();
            this.c.e(d38Var.a(), d38Var);
            while (i3 < i4) {
                int b = kmd.b(bArr, i3, i4, this.f);
                if (b == i4) {
                    c(i3, i4, bArr);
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
                    c(i3, i6, bArr);
                }
                int i9 = i4 - i6;
                long j = this.l - i9;
                if (i8 < 0) {
                    i2 = -i8;
                } else {
                    i2 = 0;
                }
                a(i9, i2, j, this.m);
                i(i9, i5, j, this.m);
                i3 = i6 + i7;
            }
        }
    }

    public final void c(int i, int i2, byte[] bArr) {
        boolean z;
        bi5 bi5Var = this.d;
        if (bi5Var.f) {
            int i3 = bi5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bi5Var.g = z;
                bi5Var.f = false;
            } else {
                bi5Var.d = (i2 - i) + i3;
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

    @Override
    public final void d() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        kmd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        bi5 bi5Var = this.d;
        if (bi5Var != null) {
            bi5Var.f = false;
            bi5Var.g = false;
            bi5Var.h = false;
            bi5Var.i = false;
            bi5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = hic.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.b = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.c = e0;
        this.d = new bi5(e0);
        this.a.b(ha4Var, jccVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        bi5 bi5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        bi5Var.g = false;
        bi5Var.h = false;
        bi5Var.e = j2;
        bi5Var.d = 0;
        bi5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (bi5Var.i && !bi5Var.j) {
                if (z2) {
                    bi5Var.a(i);
                }
                bi5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                bi5Var.h = !bi5Var.j;
                bi5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        bi5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        bi5Var.f = z3;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override
    public final void e() {
    }
}
