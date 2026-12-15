package defpackage;

import java.util.Collections;
public final class ok5 implements zx3 {
    public final j8a a;
    public String b;
    public wbc c;
    public nk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final hq7 g = new hq7(32);
    public final hq7 h = new hq7(33);
    public final hq7 i = new hq7(34);
    public final hq7 j = new hq7(39);
    public final hq7 k = new hq7(40);
    public long m = -9223372036854775807L;
    public final p68 n = new p68();

    public ok5(j8a j8aVar) {
        this.a = j8aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        oy4 oy4Var = this.a.d;
        nk5 nk5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (nk5Var.j && nk5Var.g) {
            nk5Var.m = nk5Var.c;
            nk5Var.j = false;
        } else if (nk5Var.h || nk5Var.g) {
            if (z && nk5Var.i) {
                nk5Var.a(i + ((int) (j - nk5Var.b)));
            }
            nk5Var.k = nk5Var.b;
            nk5Var.l = nk5Var.e;
            nk5Var.m = nk5Var.c;
            nk5Var.i = true;
        }
        if (!this.e) {
            hq7 hq7Var = this.g;
            hq7Var.b(i2);
            hq7 hq7Var2 = this.h;
            hq7Var2.b(i2);
            hq7 hq7Var3 = this.i;
            hq7Var3.b(i2);
            if (hq7Var.c && hq7Var2.c && hq7Var3.c) {
                String str = this.b;
                int i3 = hq7Var.e;
                byte[] bArr = new byte[hq7Var2.e + i3 + hq7Var3.e];
                System.arraycopy(hq7Var.d, 0, bArr, 0, i3);
                System.arraycopy(hq7Var2.d, 0, bArr, hq7Var.e, hq7Var2.e);
                System.arraycopy(hq7Var3.d, 0, bArr, hq7Var.e + hq7Var2.e, hq7Var3.e);
                String str2 = null;
                mq7 i4 = jqd.i(hq7Var2.d, 3, hq7Var2.e, null);
                jq7 jq7Var = i4.b;
                if (jq7Var != null) {
                    str2 = dn2.a(jq7Var.a, jq7Var.c, jq7Var.d, jq7Var.f, jq7Var.b, jq7Var.e);
                }
                es4 es4Var = new es4();
                es4Var.a = str;
                es4Var.r = qm7.n("video/mp2t");
                es4Var.s = qm7.n("video/hevc");
                es4Var.k = str2;
                es4Var.z = i4.e;
                es4Var.A = i4.f;
                es4Var.C = i4.g;
                es4Var.D = i4.h;
                es4Var.K = new no2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                es4Var.H = i4.i;
                es4Var.u = i4.j;
                es4Var.L = i4.a + 1;
                es4Var.v = Collections.singletonList(bArr);
                fs4 fs4Var = new fs4(es4Var);
                this.c.g(fs4Var);
                int i5 = fs4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                a7f.p(z2);
                oy4Var.o(i5);
                this.e = true;
            }
        }
        hq7 hq7Var4 = this.j;
        boolean b = hq7Var4.b(i2);
        p68 p68Var = this.n;
        if (b) {
            p68Var.L(jqd.m(hq7Var4.e, hq7Var4.d), hq7Var4.d);
            p68Var.O(5);
            oy4Var.a(j2, p68Var);
        }
        hq7 hq7Var5 = this.k;
        if (hq7Var5.b(i2)) {
            p68Var.L(jqd.m(hq7Var5.e, hq7Var5.d), hq7Var5.d);
            p68Var.O(5);
            oy4Var.a(j2, p68Var);
        }
    }

    @Override
    public final void b(p68 p68Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = gmc.a;
        while (p68Var.a() > 0) {
            int i3 = p68Var.b;
            int i4 = p68Var.c;
            byte[] bArr = p68Var.a;
            this.l += p68Var.a();
            this.c.e(p68Var.a(), p68Var);
            while (i3 < i4) {
                int b = jqd.b(bArr, i3, i4, this.f);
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
        nk5 nk5Var = this.d;
        if (nk5Var.f) {
            int i3 = nk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                nk5Var.g = z;
                nk5Var.f = false;
            } else {
                nk5Var.d = (i2 - i) + i3;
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
        jqd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        nk5 nk5Var = this.d;
        if (nk5Var != null) {
            nk5Var.f = false;
            nk5Var.g = false;
            nk5Var.h = false;
            nk5Var.i = false;
            nk5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = gmc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.b = mgcVar.e;
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 2);
        this.c = m0;
        this.d = new nk5(m0);
        this.a.b(bb4Var, mgcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        nk5 nk5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        nk5Var.g = false;
        nk5Var.h = false;
        nk5Var.e = j2;
        nk5Var.d = 0;
        nk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (nk5Var.i && !nk5Var.j) {
                if (z2) {
                    nk5Var.a(i);
                }
                nk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                nk5Var.h = !nk5Var.j;
                nk5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        nk5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        nk5Var.f = z3;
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
