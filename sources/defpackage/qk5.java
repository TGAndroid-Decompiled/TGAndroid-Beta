package defpackage;

import java.util.Collections;
public final class qk5 implements by3 {
    public final m8a a;
    public String b;
    public dcc c;
    public pk5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final kq7 g = new kq7(32);
    public final kq7 h = new kq7(33);
    public final kq7 i = new kq7(34);
    public final kq7 j = new kq7(39);
    public final kq7 k = new kq7(40);
    public long m = -9223372036854775807L;
    public final s68 n = new s68();

    public qk5(m8a m8aVar) {
        this.a = m8aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        qy4 qy4Var = this.a.d;
        pk5 pk5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (pk5Var.j && pk5Var.g) {
            pk5Var.m = pk5Var.c;
            pk5Var.j = false;
        } else if (pk5Var.h || pk5Var.g) {
            if (z && pk5Var.i) {
                pk5Var.a(i + ((int) (j - pk5Var.b)));
            }
            pk5Var.k = pk5Var.b;
            pk5Var.l = pk5Var.e;
            pk5Var.m = pk5Var.c;
            pk5Var.i = true;
        }
        if (!this.e) {
            kq7 kq7Var = this.g;
            kq7Var.b(i2);
            kq7 kq7Var2 = this.h;
            kq7Var2.b(i2);
            kq7 kq7Var3 = this.i;
            kq7Var3.b(i2);
            if (kq7Var.c && kq7Var2.c && kq7Var3.c) {
                String str = this.b;
                int i3 = kq7Var.e;
                byte[] bArr = new byte[kq7Var2.e + i3 + kq7Var3.e];
                System.arraycopy(kq7Var.d, 0, bArr, 0, i3);
                System.arraycopy(kq7Var2.d, 0, bArr, kq7Var.e, kq7Var2.e);
                System.arraycopy(kq7Var3.d, 0, bArr, kq7Var.e + kq7Var2.e, kq7Var3.e);
                String str2 = null;
                pq7 i4 = tqd.i(kq7Var2.d, 3, kq7Var2.e, null);
                mq7 mq7Var = i4.b;
                if (mq7Var != null) {
                    str2 = dn2.a(mq7Var.a, mq7Var.c, mq7Var.d, mq7Var.f, mq7Var.b, mq7Var.e);
                }
                gs4 gs4Var = new gs4();
                gs4Var.a = str;
                gs4Var.r = tm7.n("video/mp2t");
                gs4Var.s = tm7.n("video/hevc");
                gs4Var.k = str2;
                gs4Var.z = i4.e;
                gs4Var.A = i4.f;
                gs4Var.C = i4.g;
                gs4Var.D = i4.h;
                gs4Var.K = new no2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                gs4Var.H = i4.i;
                gs4Var.u = i4.j;
                gs4Var.L = i4.a + 1;
                gs4Var.v = Collections.singletonList(bArr);
                hs4 hs4Var = new hs4(gs4Var);
                this.c.g(hs4Var);
                int i5 = hs4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                k7f.p(z2);
                qy4Var.o(i5);
                this.e = true;
            }
        }
        kq7 kq7Var4 = this.j;
        boolean b = kq7Var4.b(i2);
        s68 s68Var = this.n;
        if (b) {
            s68Var.L(tqd.m(kq7Var4.e, kq7Var4.d), kq7Var4.d);
            s68Var.O(5);
            qy4Var.a(j2, s68Var);
        }
        kq7 kq7Var5 = this.k;
        if (kq7Var5.b(i2)) {
            s68Var.L(tqd.m(kq7Var5.e, kq7Var5.d), kq7Var5.d);
            s68Var.O(5);
            qy4Var.a(j2, s68Var);
        }
    }

    @Override
    public final void b(s68 s68Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = nmc.a;
        while (s68Var.a() > 0) {
            int i3 = s68Var.b;
            int i4 = s68Var.c;
            byte[] bArr = s68Var.a;
            this.l += s68Var.a();
            this.c.e(s68Var.a(), s68Var);
            while (i3 < i4) {
                int b = tqd.b(bArr, i3, i4, this.f);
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
        pk5 pk5Var = this.d;
        if (pk5Var.f) {
            int i3 = pk5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                pk5Var.g = z;
                pk5Var.f = false;
            } else {
                pk5Var.d = (i2 - i) + i3;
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
        tqd.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        pk5 pk5Var = this.d;
        if (pk5Var != null) {
            pk5Var.f = false;
            pk5Var.g = false;
            pk5Var.h = false;
            pk5Var.i = false;
            pk5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = nmc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.b = tgcVar.e;
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 2);
        this.c = m0;
        this.d = new pk5(m0);
        this.a.b(db4Var, tgcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        pk5 pk5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        pk5Var.g = false;
        pk5Var.h = false;
        pk5Var.e = j2;
        pk5Var.d = 0;
        pk5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (pk5Var.i && !pk5Var.j) {
                if (z2) {
                    pk5Var.a(i);
                }
                pk5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                pk5Var.h = !pk5Var.j;
                pk5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        pk5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        pk5Var.f = z3;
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
