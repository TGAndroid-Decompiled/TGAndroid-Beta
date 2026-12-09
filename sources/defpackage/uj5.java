package defpackage;

import java.util.Collections;
public final class uj5 implements nx3 {
    public final l7a a;
    public String b;
    public jac c;
    public tj5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final yp7 g = new yp7(32);
    public final yp7 h = new yp7(33);
    public final yp7 i = new yp7(34);
    public final yp7 j = new yp7(39);
    public final yp7 k = new yp7(40);
    public long m = -9223372036854775807L;
    public final z58 n = new z58();

    public uj5(l7a l7aVar) {
        this.a = l7aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        cy4 cy4Var = this.a.d;
        tj5 tj5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (tj5Var.j && tj5Var.g) {
            tj5Var.m = tj5Var.c;
            tj5Var.j = false;
        } else if (tj5Var.h || tj5Var.g) {
            if (z && tj5Var.i) {
                tj5Var.a(i + ((int) (j - tj5Var.b)));
            }
            tj5Var.k = tj5Var.b;
            tj5Var.l = tj5Var.e;
            tj5Var.m = tj5Var.c;
            tj5Var.i = true;
        }
        if (!this.e) {
            yp7 yp7Var = this.g;
            yp7Var.b(i2);
            yp7 yp7Var2 = this.h;
            yp7Var2.b(i2);
            yp7 yp7Var3 = this.i;
            yp7Var3.b(i2);
            if (yp7Var.c && yp7Var2.c && yp7Var3.c) {
                String str = this.b;
                int i3 = yp7Var.e;
                byte[] bArr = new byte[yp7Var2.e + i3 + yp7Var3.e];
                System.arraycopy(yp7Var.d, 0, bArr, 0, i3);
                System.arraycopy(yp7Var2.d, 0, bArr, yp7Var.e, yp7Var2.e);
                System.arraycopy(yp7Var3.d, 0, bArr, yp7Var.e + yp7Var2.e, yp7Var3.e);
                String str2 = null;
                dq7 i4 = yod.i(yp7Var2.d, 3, yp7Var2.e, null);
                aq7 aq7Var = i4.b;
                if (aq7Var != null) {
                    str2 = rm2.a(aq7Var.a, aq7Var.c, aq7Var.d, aq7Var.f, aq7Var.b, aq7Var.e);
                }
                tr4 tr4Var = new tr4();
                tr4Var.a = str;
                tr4Var.r = gm7.n("video/mp2t");
                tr4Var.s = gm7.n("video/hevc");
                tr4Var.k = str2;
                tr4Var.z = i4.e;
                tr4Var.A = i4.f;
                tr4Var.C = i4.g;
                tr4Var.D = i4.h;
                tr4Var.K = new bo2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                tr4Var.H = i4.i;
                tr4Var.u = i4.j;
                tr4Var.L = i4.a + 1;
                tr4Var.v = Collections.singletonList(bArr);
                ur4 ur4Var = new ur4(tr4Var);
                this.c.g(ur4Var);
                int i5 = ur4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                p5f.p(z2);
                cy4Var.o(i5);
                this.e = true;
            }
        }
        yp7 yp7Var4 = this.j;
        boolean b = yp7Var4.b(i2);
        z58 z58Var = this.n;
        if (b) {
            z58Var.L(yod.m(yp7Var4.e, yp7Var4.d), yp7Var4.d);
            z58Var.O(5);
            cy4Var.a(j2, z58Var);
        }
        yp7 yp7Var5 = this.k;
        if (yp7Var5.b(i2)) {
            z58Var.L(yod.m(yp7Var5.e, yp7Var5.d), yp7Var5.d);
            z58Var.O(5);
            cy4Var.a(j2, z58Var);
        }
    }

    @Override
    public final void b(z58 z58Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = wkc.a;
        while (z58Var.a() > 0) {
            int i3 = z58Var.b;
            int i4 = z58Var.c;
            byte[] bArr = z58Var.a;
            this.l += z58Var.a();
            this.c.e(z58Var.a(), z58Var);
            while (i3 < i4) {
                int b = yod.b(bArr, i3, i4, this.f);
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
        tj5 tj5Var = this.d;
        if (tj5Var.f) {
            int i3 = tj5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                tj5Var.g = z;
                tj5Var.f = false;
            } else {
                tj5Var.d = (i2 - i) + i3;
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
        yod.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        tj5 tj5Var = this.d;
        if (tj5Var != null) {
            tj5Var.f = false;
            tj5Var.g = false;
            tj5Var.h = false;
            tj5Var.i = false;
            tj5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = wkc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.b = yecVar.e;
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 2);
        this.c = m0;
        this.d = new tj5(m0);
        this.a.b(oa4Var, yecVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        tj5 tj5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        tj5Var.g = false;
        tj5Var.h = false;
        tj5Var.e = j2;
        tj5Var.d = 0;
        tj5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (tj5Var.i && !tj5Var.j) {
                if (z2) {
                    tj5Var.a(i);
                }
                tj5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                tj5Var.h = !tj5Var.j;
                tj5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        tj5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        tj5Var.f = z3;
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
