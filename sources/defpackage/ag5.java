package defpackage;

import java.util.Collections;
public final class ag5 implements fw3 {
    public final h2a a;
    public String b;
    public y4c c;
    public zf5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final dm7 g = new dm7(32);
    public final dm7 h = new dm7(33);
    public final dm7 i = new dm7(34);
    public final dm7 j = new dm7(39);
    public final dm7 k = new dm7(40);
    public long m = -9223372036854775807L;
    public final n08 n = new n08();

    public ag5(h2a h2aVar) {
        this.a = h2aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        sv4 sv4Var = this.a.d;
        zf5 zf5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (zf5Var.j && zf5Var.g) {
            zf5Var.m = zf5Var.c;
            zf5Var.j = false;
        } else if (zf5Var.h || zf5Var.g) {
            if (z && zf5Var.i) {
                zf5Var.a(i + ((int) (j - zf5Var.b)));
            }
            zf5Var.k = zf5Var.b;
            zf5Var.l = zf5Var.e;
            zf5Var.m = zf5Var.c;
            zf5Var.i = true;
        }
        if (!this.e) {
            dm7 dm7Var = this.g;
            dm7Var.b(i2);
            dm7 dm7Var2 = this.h;
            dm7Var2.b(i2);
            dm7 dm7Var3 = this.i;
            dm7Var3.b(i2);
            if (dm7Var.c && dm7Var2.c && dm7Var3.c) {
                String str = this.b;
                int i3 = dm7Var.e;
                byte[] bArr = new byte[dm7Var2.e + i3 + dm7Var3.e];
                System.arraycopy(dm7Var.d, 0, bArr, 0, i3);
                System.arraycopy(dm7Var2.d, 0, bArr, dm7Var.e, dm7Var2.e);
                System.arraycopy(dm7Var3.d, 0, bArr, dm7Var.e + dm7Var2.e, dm7Var3.e);
                String str2 = null;
                im7 i4 = bjd.i(dm7Var2.d, 3, dm7Var2.e, null);
                fm7 fm7Var = i4.b;
                if (fm7Var != null) {
                    str2 = yl2.a(fm7Var.a, fm7Var.c, fm7Var.d, fm7Var.f, fm7Var.b, fm7Var.e);
                }
                mp4 mp4Var = new mp4();
                mp4Var.a = str;
                mp4Var.r = hi7.n("video/mp2t");
                mp4Var.s = hi7.n("video/hevc");
                mp4Var.k = str2;
                mp4Var.z = i4.e;
                mp4Var.A = i4.f;
                mp4Var.C = i4.g;
                mp4Var.D = i4.h;
                mp4Var.K = new in2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                mp4Var.H = i4.i;
                mp4Var.u = i4.j;
                mp4Var.L = i4.a + 1;
                mp4Var.v = Collections.singletonList(bArr);
                np4 np4Var = new np4(mp4Var);
                this.c.g(np4Var);
                int i5 = np4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                kze.p(z2);
                sv4Var.o(i5);
                this.e = true;
            }
        }
        dm7 dm7Var4 = this.j;
        boolean b = dm7Var4.b(i2);
        n08 n08Var = this.n;
        if (b) {
            n08Var.L(bjd.m(dm7Var4.e, dm7Var4.d), dm7Var4.d);
            n08Var.O(5);
            sv4Var.a(j2, n08Var);
        }
        dm7 dm7Var5 = this.k;
        if (dm7Var5.b(i2)) {
            n08Var.L(bjd.m(dm7Var5.e, dm7Var5.d), dm7Var5.d);
            n08Var.O(5);
            sv4Var.a(j2, n08Var);
        }
    }

    @Override
    public final void b(n08 n08Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = ifc.a;
        while (n08Var.a() > 0) {
            int i3 = n08Var.b;
            int i4 = n08Var.c;
            byte[] bArr = n08Var.a;
            this.l += n08Var.a();
            this.c.e(n08Var.a(), n08Var);
            while (i3 < i4) {
                int b = bjd.b(bArr, i3, i4, this.f);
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
        zf5 zf5Var = this.d;
        if (zf5Var.f) {
            int i3 = zf5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zf5Var.g = z;
                zf5Var.f = false;
            } else {
                zf5Var.d = (i2 - i) + i3;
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
        bjd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        zf5 zf5Var = this.d;
        if (zf5Var != null) {
            zf5Var.f = false;
            zf5Var.g = false;
            zf5Var.h = false;
            zf5Var.i = false;
            zf5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = ifc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.b = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 2);
        this.c = e0;
        this.d = new zf5(e0);
        this.a.b(j94Var, m9cVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        zf5 zf5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        zf5Var.g = false;
        zf5Var.h = false;
        zf5Var.e = j2;
        zf5Var.d = 0;
        zf5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (zf5Var.i && !zf5Var.j) {
                if (z2) {
                    zf5Var.a(i);
                }
                zf5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                zf5Var.h = !zf5Var.j;
                zf5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        zf5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        zf5Var.f = z3;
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
