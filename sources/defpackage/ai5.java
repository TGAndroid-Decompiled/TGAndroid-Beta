package defpackage;

import java.util.Collections;
public final class ai5 implements dx3 {
    public final y4a a;
    public String b;
    public u7c c;
    public zh5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final zn7 g = new zn7(32);
    public final zn7 h = new zn7(33);
    public final zn7 i = new zn7(34);
    public final zn7 j = new zn7(39);
    public final zn7 k = new zn7(40);
    public long m = -9223372036854775807L;
    public final c38 n = new c38();

    public ai5(y4a y4aVar) {
        this.a = y4aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ix4 ix4Var = this.a.d;
        zh5 zh5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (zh5Var.j && zh5Var.g) {
            zh5Var.m = zh5Var.c;
            zh5Var.j = false;
        } else if (zh5Var.h || zh5Var.g) {
            if (z && zh5Var.i) {
                zh5Var.a(i + ((int) (j - zh5Var.b)));
            }
            zh5Var.k = zh5Var.b;
            zh5Var.l = zh5Var.e;
            zh5Var.m = zh5Var.c;
            zh5Var.i = true;
        }
        if (!this.e) {
            zn7 zn7Var = this.g;
            zn7Var.b(i2);
            zn7 zn7Var2 = this.h;
            zn7Var2.b(i2);
            zn7 zn7Var3 = this.i;
            zn7Var3.b(i2);
            if (zn7Var.c && zn7Var2.c && zn7Var3.c) {
                String str = this.b;
                int i3 = zn7Var.e;
                byte[] bArr = new byte[zn7Var2.e + i3 + zn7Var3.e];
                System.arraycopy(zn7Var.d, 0, bArr, 0, i3);
                System.arraycopy(zn7Var2.d, 0, bArr, zn7Var.e, zn7Var2.e);
                System.arraycopy(zn7Var3.d, 0, bArr, zn7Var.e + zn7Var2.e, zn7Var3.e);
                String str2 = null;
                eo7 i4 = kmd.i(zn7Var2.d, 3, zn7Var2.e, null);
                bo7 bo7Var = i4.b;
                if (bo7Var != null) {
                    str2 = im2.a(bo7Var.a, bo7Var.c, bo7Var.d, bo7Var.f, bo7Var.b, bo7Var.e);
                }
                br4 br4Var = new br4();
                br4Var.a = str;
                br4Var.r = ik7.n("video/mp2t");
                br4Var.s = ik7.n("video/hevc");
                br4Var.k = str2;
                br4Var.z = i4.e;
                br4Var.A = i4.f;
                br4Var.C = i4.g;
                br4Var.D = i4.h;
                br4Var.K = new sn2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                br4Var.H = i4.i;
                br4Var.u = i4.j;
                br4Var.L = i4.a + 1;
                br4Var.v = Collections.singletonList(bArr);
                cr4 cr4Var = new cr4(br4Var);
                this.c.g(cr4Var);
                int i5 = cr4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                v2f.p(z2);
                ix4Var.o(i5);
                this.e = true;
            }
        }
        zn7 zn7Var4 = this.j;
        boolean b = zn7Var4.b(i2);
        c38 c38Var = this.n;
        if (b) {
            c38Var.L(kmd.m(zn7Var4.e, zn7Var4.d), zn7Var4.d);
            c38Var.O(5);
            ix4Var.a(j2, c38Var);
        }
        zn7 zn7Var5 = this.k;
        if (zn7Var5.b(i2)) {
            c38Var.L(kmd.m(zn7Var5.e, zn7Var5.d), zn7Var5.d);
            c38Var.O(5);
            ix4Var.a(j2, c38Var);
        }
    }

    @Override
    public final void b(c38 c38Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = gic.a;
        while (c38Var.a() > 0) {
            int i3 = c38Var.b;
            int i4 = c38Var.c;
            byte[] bArr = c38Var.a;
            this.l += c38Var.a();
            this.c.e(c38Var.a(), c38Var);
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
        zh5 zh5Var = this.d;
        if (zh5Var.f) {
            int i3 = zh5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zh5Var.g = z;
                zh5Var.f = false;
            } else {
                zh5Var.d = (i2 - i) + i3;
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
        zh5 zh5Var = this.d;
        if (zh5Var != null) {
            zh5Var.f = false;
            zh5Var.g = false;
            zh5Var.h = false;
            zh5Var.i = false;
            zh5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = gic.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(ga4 ga4Var, icc iccVar) {
        iccVar.a();
        iccVar.b();
        this.b = iccVar.e;
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 2);
        this.c = e0;
        this.d = new zh5(e0);
        this.a.b(ga4Var, iccVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        zh5 zh5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        zh5Var.g = false;
        zh5Var.h = false;
        zh5Var.e = j2;
        zh5Var.d = 0;
        zh5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (zh5Var.i && !zh5Var.j) {
                if (z2) {
                    zh5Var.a(i);
                }
                zh5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                zh5Var.h = !zh5Var.j;
                zh5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        zh5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        zh5Var.f = z3;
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
