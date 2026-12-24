package defpackage;

import java.util.Collections;
public final class el5 implements dy3 {
    public final kaa a;
    public String b;
    public wec c;
    public dl5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final pr7 g = new pr7(32);
    public final pr7 h = new pr7(33);
    public final pr7 i = new pr7(34);
    public final pr7 j = new pr7(39);
    public final pr7 k = new pr7(40);
    public long m = -9223372036854775807L;
    public final m88 n = new m88();

    public el5(kaa kaaVar) {
        this.a = kaaVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        xy4 xy4Var = this.a.d;
        dl5 dl5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (dl5Var.j && dl5Var.g) {
            dl5Var.m = dl5Var.c;
            dl5Var.j = false;
        } else if (dl5Var.h || dl5Var.g) {
            if (z && dl5Var.i) {
                dl5Var.a(i + ((int) (j - dl5Var.b)));
            }
            dl5Var.k = dl5Var.b;
            dl5Var.l = dl5Var.e;
            dl5Var.m = dl5Var.c;
            dl5Var.i = true;
        }
        if (!this.e) {
            pr7 pr7Var = this.g;
            pr7Var.b(i2);
            pr7 pr7Var2 = this.h;
            pr7Var2.b(i2);
            pr7 pr7Var3 = this.i;
            pr7Var3.b(i2);
            if (pr7Var.c && pr7Var2.c && pr7Var3.c) {
                String str = this.b;
                int i3 = pr7Var.e;
                byte[] bArr = new byte[pr7Var2.e + i3 + pr7Var3.e];
                System.arraycopy(pr7Var.d, 0, bArr, 0, i3);
                System.arraycopy(pr7Var2.d, 0, bArr, pr7Var.e, pr7Var2.e);
                System.arraycopy(pr7Var3.d, 0, bArr, pr7Var.e + pr7Var2.e, pr7Var3.e);
                String str2 = null;
                ur7 i4 = eud.i(pr7Var2.d, 3, pr7Var2.e, null);
                rr7 rr7Var = i4.b;
                if (rr7Var != null) {
                    str2 = bn2.a(rr7Var.a, rr7Var.c, rr7Var.d, rr7Var.f, rr7Var.b, rr7Var.e);
                }
                hs4 hs4Var = new hs4();
                hs4Var.a = str;
                hs4Var.r = yn7.n("video/mp2t");
                hs4Var.s = yn7.n("video/hevc");
                hs4Var.k = str2;
                hs4Var.z = i4.e;
                hs4Var.A = i4.f;
                hs4Var.C = i4.g;
                hs4Var.D = i4.h;
                hs4Var.K = new lo2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                hs4Var.H = i4.i;
                hs4Var.u = i4.j;
                hs4Var.L = i4.a + 1;
                hs4Var.v = Collections.singletonList(bArr);
                is4 is4Var = new is4(hs4Var);
                this.c.g(is4Var);
                int i5 = is4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                uaf.p(z2);
                xy4Var.o(i5);
                this.e = true;
            }
        }
        pr7 pr7Var4 = this.j;
        boolean b = pr7Var4.b(i2);
        m88 m88Var = this.n;
        if (b) {
            m88Var.L(eud.m(pr7Var4.e, pr7Var4.d), pr7Var4.d);
            m88Var.O(5);
            xy4Var.a(j2, m88Var);
        }
        pr7 pr7Var5 = this.k;
        if (pr7Var5.b(i2)) {
            m88Var.L(eud.m(pr7Var5.e, pr7Var5.d), pr7Var5.d);
            m88Var.O(5);
            xy4Var.a(j2, m88Var);
        }
    }

    @Override
    public final void b(m88 m88Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = spc.a;
        while (m88Var.a() > 0) {
            int i3 = m88Var.b;
            int i4 = m88Var.c;
            byte[] bArr = m88Var.a;
            this.l += m88Var.a();
            this.c.e(m88Var.a(), m88Var);
            while (i3 < i4) {
                int b = eud.b(bArr, i3, i4, this.f);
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
        dl5 dl5Var = this.d;
        if (dl5Var.f) {
            int i3 = dl5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                dl5Var.g = z;
                dl5Var.f = false;
            } else {
                dl5Var.d = (i2 - i) + i3;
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
        eud.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        dl5 dl5Var = this.d;
        if (dl5Var != null) {
            dl5Var.f = false;
            dl5Var.g = false;
            dl5Var.h = false;
            dl5Var.i = false;
            dl5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = spc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.b = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 2);
        this.c = r0;
        this.d = new dl5(r0);
        this.a.b(bb4Var, ljcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        dl5 dl5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        dl5Var.g = false;
        dl5Var.h = false;
        dl5Var.e = j2;
        dl5Var.d = 0;
        dl5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (dl5Var.i && !dl5Var.j) {
                if (z2) {
                    dl5Var.a(i);
                }
                dl5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                dl5Var.h = !dl5Var.j;
                dl5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        dl5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        dl5Var.f = z3;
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
