package defpackage;

import java.util.Collections;
public final class tk5 implements cy3 {
    public final p8a a;
    public String b;
    public hcc c;
    public sk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final nq7 g = new nq7(32);
    public final nq7 h = new nq7(33);
    public final nq7 i = new nq7(34);
    public final nq7 j = new nq7(39);
    public final nq7 k = new nq7(40);
    public long m = -9223372036854775807L;
    public final v68 n = new v68();

    public tk5(p8a p8aVar) {
        this.a = p8aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ty4 ty4Var = this.a.d;
        sk5 sk5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (sk5Var.j && sk5Var.g) {
            sk5Var.m = sk5Var.c;
            sk5Var.j = false;
        } else if (sk5Var.h || sk5Var.g) {
            if (z && sk5Var.i) {
                sk5Var.a(i + ((int) (j - sk5Var.b)));
            }
            sk5Var.k = sk5Var.b;
            sk5Var.l = sk5Var.e;
            sk5Var.m = sk5Var.c;
            sk5Var.i = true;
        }
        if (!this.e) {
            nq7 nq7Var = this.g;
            nq7Var.b(i2);
            nq7 nq7Var2 = this.h;
            nq7Var2.b(i2);
            nq7 nq7Var3 = this.i;
            nq7Var3.b(i2);
            if (nq7Var.c && nq7Var2.c && nq7Var3.c) {
                String str = this.b;
                int i3 = nq7Var.e;
                byte[] bArr = new byte[nq7Var2.e + i3 + nq7Var3.e];
                System.arraycopy(nq7Var.d, 0, bArr, 0, i3);
                System.arraycopy(nq7Var2.d, 0, bArr, nq7Var.e, nq7Var2.e);
                System.arraycopy(nq7Var3.d, 0, bArr, nq7Var.e + nq7Var2.e, nq7Var3.e);
                String str2 = null;
                sq7 i4 = xqd.i(nq7Var2.d, 3, nq7Var2.e, null);
                pq7 pq7Var = i4.b;
                if (pq7Var != null) {
                    str2 = dn2.a(pq7Var.a, pq7Var.c, pq7Var.d, pq7Var.f, pq7Var.b, pq7Var.e);
                }
                hs4 hs4Var = new hs4();
                hs4Var.a = str;
                hs4Var.r = wm7.n("video/mp2t");
                hs4Var.s = wm7.n("video/hevc");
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
                o7f.p(z2);
                ty4Var.o(i5);
                this.e = true;
            }
        }
        nq7 nq7Var4 = this.j;
        boolean b = nq7Var4.b(i2);
        v68 v68Var = this.n;
        if (b) {
            v68Var.L(xqd.m(nq7Var4.e, nq7Var4.d), nq7Var4.d);
            v68Var.O(5);
            ty4Var.a(j2, v68Var);
        }
        nq7 nq7Var5 = this.k;
        if (nq7Var5.b(i2)) {
            v68Var.L(xqd.m(nq7Var5.e, nq7Var5.d), nq7Var5.d);
            v68Var.O(5);
            ty4Var.a(j2, v68Var);
        }
    }

    @Override
    public final void b(v68 v68Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = smc.a;
        while (v68Var.a() > 0) {
            int i3 = v68Var.b;
            int i4 = v68Var.c;
            byte[] bArr = v68Var.a;
            this.l += v68Var.a();
            this.c.e(v68Var.a(), v68Var);
            while (i3 < i4) {
                int b = xqd.b(bArr, i3, i4, this.f);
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
        sk5 sk5Var = this.d;
        if (sk5Var.f) {
            int i3 = sk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                sk5Var.g = z;
                sk5Var.f = false;
            } else {
                sk5Var.d = (i2 - i) + i3;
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
        xqd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        sk5 sk5Var = this.d;
        if (sk5Var != null) {
            sk5Var.f = false;
            sk5Var.g = false;
            sk5Var.h = false;
            sk5Var.i = false;
            sk5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = smc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.b = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 2);
        this.c = m0;
        this.d = new sk5(m0);
        this.a.b(eb4Var, xgcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        sk5 sk5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        sk5Var.g = false;
        sk5Var.h = false;
        sk5Var.e = j2;
        sk5Var.d = 0;
        sk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (sk5Var.i && !sk5Var.j) {
                if (z2) {
                    sk5Var.a(i);
                }
                sk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                sk5Var.h = !sk5Var.j;
                sk5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        sk5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        sk5Var.f = z3;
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
