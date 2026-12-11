package defpackage;

import java.util.Collections;
public final class tj5 implements lx3 {
    public final f7a a;
    public String b;
    public dac c;
    public sj5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final lp7 g = new lp7(32);
    public final lp7 h = new lp7(33);
    public final lp7 i = new lp7(34);
    public final lp7 j = new lp7(39);
    public final lp7 k = new lp7(40);
    public long m = -9223372036854775807L;
    public final o58 n = new o58();

    public tj5(f7a f7aVar) {
        this.a = f7aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ay4 ay4Var = this.a.d;
        sj5 sj5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (sj5Var.j && sj5Var.g) {
            sj5Var.m = sj5Var.c;
            sj5Var.j = false;
        } else if (sj5Var.h || sj5Var.g) {
            if (z && sj5Var.i) {
                sj5Var.a(i + ((int) (j - sj5Var.b)));
            }
            sj5Var.k = sj5Var.b;
            sj5Var.l = sj5Var.e;
            sj5Var.m = sj5Var.c;
            sj5Var.i = true;
        }
        if (!this.e) {
            lp7 lp7Var = this.g;
            lp7Var.b(i2);
            lp7 lp7Var2 = this.h;
            lp7Var2.b(i2);
            lp7 lp7Var3 = this.i;
            lp7Var3.b(i2);
            if (lp7Var.c && lp7Var2.c && lp7Var3.c) {
                String str = this.b;
                int i3 = lp7Var.e;
                byte[] bArr = new byte[lp7Var2.e + i3 + lp7Var3.e];
                System.arraycopy(lp7Var.d, 0, bArr, 0, i3);
                System.arraycopy(lp7Var2.d, 0, bArr, lp7Var.e, lp7Var2.e);
                System.arraycopy(lp7Var3.d, 0, bArr, lp7Var.e + lp7Var2.e, lp7Var3.e);
                String str2 = null;
                qp7 i4 = rod.i(lp7Var2.d, 3, lp7Var2.e, null);
                np7 np7Var = i4.b;
                if (np7Var != null) {
                    str2 = rm2.a(np7Var.a, np7Var.c, np7Var.d, np7Var.f, np7Var.b, np7Var.e);
                }
                rr4 rr4Var = new rr4();
                rr4Var.a = str;
                rr4Var.r = tl7.n("video/mp2t");
                rr4Var.s = tl7.n("video/hevc");
                rr4Var.k = str2;
                rr4Var.z = i4.e;
                rr4Var.A = i4.f;
                rr4Var.C = i4.g;
                rr4Var.D = i4.h;
                rr4Var.K = new bo2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                rr4Var.H = i4.i;
                rr4Var.u = i4.j;
                rr4Var.L = i4.a + 1;
                rr4Var.v = Collections.singletonList(bArr);
                sr4 sr4Var = new sr4(rr4Var);
                this.c.g(sr4Var);
                int i5 = sr4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                g5f.p(z2);
                ay4Var.o(i5);
                this.e = true;
            }
        }
        lp7 lp7Var4 = this.j;
        boolean b = lp7Var4.b(i2);
        o58 o58Var = this.n;
        if (b) {
            o58Var.L(rod.m(lp7Var4.e, lp7Var4.d), lp7Var4.d);
            o58Var.O(5);
            ay4Var.a(j2, o58Var);
        }
        lp7 lp7Var5 = this.k;
        if (lp7Var5.b(i2)) {
            o58Var.L(rod.m(lp7Var5.e, lp7Var5.d), lp7Var5.d);
            o58Var.O(5);
            ay4Var.a(j2, o58Var);
        }
    }

    @Override
    public final void b(o58 o58Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = nkc.a;
        while (o58Var.a() > 0) {
            int i3 = o58Var.b;
            int i4 = o58Var.c;
            byte[] bArr = o58Var.a;
            this.l += o58Var.a();
            this.c.e(o58Var.a(), o58Var);
            while (i3 < i4) {
                int b = rod.b(bArr, i3, i4, this.f);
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
        sj5 sj5Var = this.d;
        if (sj5Var.f) {
            int i3 = sj5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                sj5Var.g = z;
                sj5Var.f = false;
            } else {
                sj5Var.d = (i2 - i) + i3;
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
        rod.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        sj5 sj5Var = this.d;
        if (sj5Var != null) {
            sj5Var.f = false;
            sj5Var.g = false;
            sj5Var.h = false;
            sj5Var.i = false;
            sj5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = nkc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.b = tecVar.e;
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 2);
        this.c = o0;
        this.d = new sj5(o0);
        this.a.b(na4Var, tecVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        sj5 sj5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        sj5Var.g = false;
        sj5Var.h = false;
        sj5Var.e = j2;
        sj5Var.d = 0;
        sj5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (sj5Var.i && !sj5Var.j) {
                if (z2) {
                    sj5Var.a(i);
                }
                sj5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                sj5Var.h = !sj5Var.j;
                sj5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        sj5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        sj5Var.f = z3;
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
