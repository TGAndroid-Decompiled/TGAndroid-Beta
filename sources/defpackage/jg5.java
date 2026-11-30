package defpackage;

import java.util.Collections;
public final class jg5 implements mv3 {
    public final g3a a;
    public String b;
    public v5c c;
    public ig5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final km7 g = new km7(32);
    public final km7 h = new km7(33);
    public final km7 i = new km7(34);
    public final km7 j = new km7(39);
    public final km7 k = new km7(40);
    public long m = -9223372036854775807L;
    public final i18 n = new i18();

    public jg5(g3a g3aVar) {
        this.a = g3aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        sv4 sv4Var = this.a.d;
        ig5 ig5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (ig5Var.j && ig5Var.g) {
            ig5Var.m = ig5Var.c;
            ig5Var.j = false;
        } else if (ig5Var.h || ig5Var.g) {
            if (z && ig5Var.i) {
                ig5Var.a(i + ((int) (j - ig5Var.b)));
            }
            ig5Var.k = ig5Var.b;
            ig5Var.l = ig5Var.e;
            ig5Var.m = ig5Var.c;
            ig5Var.i = true;
        }
        if (!this.e) {
            km7 km7Var = this.g;
            km7Var.b(i2);
            km7 km7Var2 = this.h;
            km7Var2.b(i2);
            km7 km7Var3 = this.i;
            km7Var3.b(i2);
            if (km7Var.c && km7Var2.c && km7Var3.c) {
                String str = this.b;
                int i3 = km7Var.e;
                byte[] bArr = new byte[km7Var2.e + i3 + km7Var3.e];
                System.arraycopy(km7Var.d, 0, bArr, 0, i3);
                System.arraycopy(km7Var2.d, 0, bArr, km7Var.e, km7Var2.e);
                System.arraycopy(km7Var3.d, 0, bArr, km7Var.e + km7Var2.e, km7Var3.e);
                String str2 = null;
                pm7 i4 = hkd.i(km7Var2.d, 3, km7Var2.e, null);
                mm7 mm7Var = i4.b;
                if (mm7Var != null) {
                    str2 = bl2.a(mm7Var.a, mm7Var.c, mm7Var.d, mm7Var.f, mm7Var.b, mm7Var.e);
                }
                mp4 mp4Var = new mp4();
                mp4Var.a = str;
                mp4Var.r = oi7.n("video/mp2t");
                mp4Var.s = oi7.n("video/hevc");
                mp4Var.k = str2;
                mp4Var.z = i4.e;
                mp4Var.A = i4.f;
                mp4Var.C = i4.g;
                mp4Var.D = i4.h;
                mp4Var.K = new lm2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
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
                u0f.p(z2);
                sv4Var.o(i5);
                this.e = true;
            }
        }
        km7 km7Var4 = this.j;
        boolean b = km7Var4.b(i2);
        i18 i18Var = this.n;
        if (b) {
            i18Var.L(hkd.m(km7Var4.e, km7Var4.d), km7Var4.d);
            i18Var.O(5);
            sv4Var.a(j2, i18Var);
        }
        km7 km7Var5 = this.k;
        if (km7Var5.b(i2)) {
            i18Var.L(hkd.m(km7Var5.e, km7Var5.d), km7Var5.d);
            i18Var.O(5);
            sv4Var.a(j2, i18Var);
        }
    }

    @Override
    public final void b(i18 i18Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = egc.a;
        while (i18Var.a() > 0) {
            int i3 = i18Var.b;
            int i4 = i18Var.c;
            byte[] bArr = i18Var.a;
            this.l += i18Var.a();
            this.c.e(i18Var.a(), i18Var);
            while (i3 < i4) {
                int b = hkd.b(bArr, i3, i4, this.f);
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
        ig5 ig5Var = this.d;
        if (ig5Var.f) {
            int i3 = ig5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ig5Var.g = z;
                ig5Var.f = false;
            } else {
                ig5Var.d = (i2 - i) + i3;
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
        hkd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        ig5 ig5Var = this.d;
        if (ig5Var != null) {
            ig5Var.f = false;
            ig5Var.g = false;
            ig5Var.h = false;
            ig5Var.i = false;
            ig5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = egc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.b = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 2);
        this.c = e0;
        this.d = new ig5(e0);
        this.a.b(r84Var, iacVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        ig5 ig5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        ig5Var.g = false;
        ig5Var.h = false;
        ig5Var.e = j2;
        ig5Var.d = 0;
        ig5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (ig5Var.i && !ig5Var.j) {
                if (z2) {
                    ig5Var.a(i);
                }
                ig5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                ig5Var.h = !ig5Var.j;
                ig5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        ig5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        ig5Var.f = z3;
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
