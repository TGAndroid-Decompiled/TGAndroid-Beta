package defpackage;

import java.util.Collections;
public final class bi5 implements dx3 {
    public final z4a a;
    public String b;
    public v7c c;
    public ai5 d;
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

    public bi5(z4a z4aVar) {
        this.a = z4aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        jx4 jx4Var = this.a.d;
        ai5 ai5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (ai5Var.j && ai5Var.g) {
            ai5Var.m = ai5Var.c;
            ai5Var.j = false;
        } else if (ai5Var.h || ai5Var.g) {
            if (z && ai5Var.i) {
                ai5Var.a(i + ((int) (j - ai5Var.b)));
            }
            ai5Var.k = ai5Var.b;
            ai5Var.l = ai5Var.e;
            ai5Var.m = ai5Var.c;
            ai5Var.i = true;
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
                fo7 i4 = lmd.i(ao7Var2.d, 3, ao7Var2.e, null);
                co7 co7Var = i4.b;
                if (co7Var != null) {
                    str2 = im2.a(co7Var.a, co7Var.c, co7Var.d, co7Var.f, co7Var.b, co7Var.e);
                }
                cr4 cr4Var = new cr4();
                cr4Var.a = str;
                cr4Var.r = jk7.n("video/mp2t");
                cr4Var.s = jk7.n("video/hevc");
                cr4Var.k = str2;
                cr4Var.z = i4.e;
                cr4Var.A = i4.f;
                cr4Var.C = i4.g;
                cr4Var.D = i4.h;
                cr4Var.K = new sn2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                cr4Var.H = i4.i;
                cr4Var.u = i4.j;
                cr4Var.L = i4.a + 1;
                cr4Var.v = Collections.singletonList(bArr);
                dr4 dr4Var = new dr4(cr4Var);
                this.c.g(dr4Var);
                int i5 = dr4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                w2f.p(z2);
                jx4Var.o(i5);
                this.e = true;
            }
        }
        ao7 ao7Var4 = this.j;
        boolean b = ao7Var4.b(i2);
        d38 d38Var = this.n;
        if (b) {
            d38Var.L(lmd.m(ao7Var4.e, ao7Var4.d), ao7Var4.d);
            d38Var.O(5);
            jx4Var.a(j2, d38Var);
        }
        ao7 ao7Var5 = this.k;
        if (ao7Var5.b(i2)) {
            d38Var.L(lmd.m(ao7Var5.e, ao7Var5.d), ao7Var5.d);
            d38Var.O(5);
            jx4Var.a(j2, d38Var);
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
                int b = lmd.b(bArr, i3, i4, this.f);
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
        ai5 ai5Var = this.d;
        if (ai5Var.f) {
            int i3 = ai5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ai5Var.g = z;
                ai5Var.f = false;
            } else {
                ai5Var.d = (i2 - i) + i3;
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
        lmd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        ai5 ai5Var = this.d;
        if (ai5Var != null) {
            ai5Var.f = false;
            ai5Var.g = false;
            ai5Var.h = false;
            ai5Var.i = false;
            ai5Var.j = false;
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
        this.d = new ai5(e0);
        this.a.b(ha4Var, jccVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        ai5 ai5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        ai5Var.g = false;
        ai5Var.h = false;
        ai5Var.e = j2;
        ai5Var.d = 0;
        ai5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (ai5Var.i && !ai5Var.j) {
                if (z2) {
                    ai5Var.a(i);
                }
                ai5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                ai5Var.h = !ai5Var.j;
                ai5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        ai5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        ai5Var.f = z3;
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
