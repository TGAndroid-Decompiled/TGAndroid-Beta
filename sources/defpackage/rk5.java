package defpackage;

import java.util.Collections;
public final class rk5 implements cy3 {
    public final n8a a;
    public String b;
    public fcc c;
    public qk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final lq7 g = new lq7(32);
    public final lq7 h = new lq7(33);
    public final lq7 i = new lq7(34);
    public final lq7 j = new lq7(39);
    public final lq7 k = new lq7(40);
    public long m = -9223372036854775807L;
    public final t68 n = new t68();

    public rk5(n8a n8aVar) {
        this.a = n8aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ry4 ry4Var = this.a.d;
        qk5 qk5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (qk5Var.j && qk5Var.g) {
            qk5Var.m = qk5Var.c;
            qk5Var.j = false;
        } else if (qk5Var.h || qk5Var.g) {
            if (z && qk5Var.i) {
                qk5Var.a(i + ((int) (j - qk5Var.b)));
            }
            qk5Var.k = qk5Var.b;
            qk5Var.l = qk5Var.e;
            qk5Var.m = qk5Var.c;
            qk5Var.i = true;
        }
        if (!this.e) {
            lq7 lq7Var = this.g;
            lq7Var.b(i2);
            lq7 lq7Var2 = this.h;
            lq7Var2.b(i2);
            lq7 lq7Var3 = this.i;
            lq7Var3.b(i2);
            if (lq7Var.c && lq7Var2.c && lq7Var3.c) {
                String str = this.b;
                int i3 = lq7Var.e;
                byte[] bArr = new byte[lq7Var2.e + i3 + lq7Var3.e];
                System.arraycopy(lq7Var.d, 0, bArr, 0, i3);
                System.arraycopy(lq7Var2.d, 0, bArr, lq7Var.e, lq7Var2.e);
                System.arraycopy(lq7Var3.d, 0, bArr, lq7Var.e + lq7Var2.e, lq7Var3.e);
                String str2 = null;
                qq7 i4 = vqd.i(lq7Var2.d, 3, lq7Var2.e, null);
                nq7 nq7Var = i4.b;
                if (nq7Var != null) {
                    str2 = dn2.a(nq7Var.a, nq7Var.c, nq7Var.d, nq7Var.f, nq7Var.b, nq7Var.e);
                }
                hs4 hs4Var = new hs4();
                hs4Var.a = str;
                hs4Var.r = um7.n("video/mp2t");
                hs4Var.s = um7.n("video/hevc");
                hs4Var.k = str2;
                hs4Var.z = i4.e;
                hs4Var.A = i4.f;
                hs4Var.C = i4.g;
                hs4Var.D = i4.h;
                hs4Var.K = new no2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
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
                m7f.p(z2);
                ry4Var.o(i5);
                this.e = true;
            }
        }
        lq7 lq7Var4 = this.j;
        boolean b = lq7Var4.b(i2);
        t68 t68Var = this.n;
        if (b) {
            t68Var.L(vqd.m(lq7Var4.e, lq7Var4.d), lq7Var4.d);
            t68Var.O(5);
            ry4Var.a(j2, t68Var);
        }
        lq7 lq7Var5 = this.k;
        if (lq7Var5.b(i2)) {
            t68Var.L(vqd.m(lq7Var5.e, lq7Var5.d), lq7Var5.d);
            t68Var.O(5);
            ry4Var.a(j2, t68Var);
        }
    }

    @Override
    public final void b(t68 t68Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = pmc.a;
        while (t68Var.a() > 0) {
            int i3 = t68Var.b;
            int i4 = t68Var.c;
            byte[] bArr = t68Var.a;
            this.l += t68Var.a();
            this.c.e(t68Var.a(), t68Var);
            while (i3 < i4) {
                int b = vqd.b(bArr, i3, i4, this.f);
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
        qk5 qk5Var = this.d;
        if (qk5Var.f) {
            int i3 = qk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                qk5Var.g = z;
                qk5Var.f = false;
            } else {
                qk5Var.d = (i2 - i) + i3;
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
        vqd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        qk5 qk5Var = this.d;
        if (qk5Var != null) {
            qk5Var.f = false;
            qk5Var.g = false;
            qk5Var.h = false;
            qk5Var.i = false;
            qk5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = pmc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.b = vgcVar.e;
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 2);
        this.c = m0;
        this.d = new qk5(m0);
        this.a.b(eb4Var, vgcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        qk5 qk5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        qk5Var.g = false;
        qk5Var.h = false;
        qk5Var.e = j2;
        qk5Var.d = 0;
        qk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (qk5Var.i && !qk5Var.j) {
                if (z2) {
                    qk5Var.a(i);
                }
                qk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                qk5Var.h = !qk5Var.j;
                qk5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        qk5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        qk5Var.f = z3;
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
