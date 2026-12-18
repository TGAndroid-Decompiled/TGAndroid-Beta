package defpackage;

import java.util.Collections;
public final class lp5 implements x04 {
    public final jga a;
    public String b;
    public rkc c;
    public kp5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final rw7 g = new rw7(32);
    public final rw7 h = new rw7(33);
    public final rw7 i = new rw7(34);
    public final rw7 j = new rw7(39);
    public final rw7 k = new rw7(40);
    public long m = -9223372036854775807L;
    public final jd8 n = new jd8();

    public lp5(jga jgaVar) {
        this.a = jgaVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        u25 u25Var = this.a.d;
        kp5 kp5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (kp5Var.j && kp5Var.g) {
            kp5Var.m = kp5Var.c;
            kp5Var.j = false;
        } else if (kp5Var.h || kp5Var.g) {
            if (z && kp5Var.i) {
                kp5Var.a(i + ((int) (j - kp5Var.b)));
            }
            kp5Var.k = kp5Var.b;
            kp5Var.l = kp5Var.e;
            kp5Var.m = kp5Var.c;
            kp5Var.i = true;
        }
        if (!this.e) {
            rw7 rw7Var = this.g;
            rw7Var.b(i2);
            rw7 rw7Var2 = this.h;
            rw7Var2.b(i2);
            rw7 rw7Var3 = this.i;
            rw7Var3.b(i2);
            if (rw7Var.c && rw7Var2.c && rw7Var3.c) {
                String str = this.b;
                int i3 = rw7Var.e;
                byte[] bArr = new byte[rw7Var2.e + i3 + rw7Var3.e];
                System.arraycopy(rw7Var.d, 0, bArr, 0, i3);
                System.arraycopy(rw7Var2.d, 0, bArr, rw7Var.e, rw7Var2.e);
                System.arraycopy(rw7Var3.d, 0, bArr, rw7Var.e + rw7Var2.e, rw7Var3.e);
                String str2 = null;
                ww7 i4 = h1e.i(rw7Var2.d, 3, rw7Var2.e, null);
                tw7 tw7Var = i4.b;
                if (tw7Var != null) {
                    str2 = go2.a(tw7Var.a, tw7Var.c, tw7Var.d, tw7Var.f, tw7Var.b, tw7Var.e);
                }
                dw4 dw4Var = new dw4();
                dw4Var.a = str;
                dw4Var.r = ns7.n("video/mp2t");
                dw4Var.s = ns7.n("video/hevc");
                dw4Var.k = str2;
                dw4Var.z = i4.f;
                dw4Var.A = i4.g;
                dw4Var.C = i4.h;
                dw4Var.D = i4.i;
                dw4Var.K = new rp2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                dw4Var.H = i4.j;
                dw4Var.u = i4.k;
                dw4Var.L = i4.a + 1;
                dw4Var.v = Collections.singletonList(bArr);
                ew4 ew4Var = new ew4(dw4Var);
                this.c.g(ew4Var);
                int i5 = ew4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                nif.q(z2);
                u25Var.o(i5);
                this.e = true;
            }
        }
        rw7 rw7Var4 = this.j;
        boolean b = rw7Var4.b(i2);
        jd8 jd8Var = this.n;
        if (b) {
            jd8Var.L(h1e.m(rw7Var4.e, rw7Var4.d), rw7Var4.d);
            jd8Var.O(5);
            u25Var.a(j2, jd8Var);
        }
        rw7 rw7Var5 = this.k;
        if (rw7Var5.b(i2)) {
            jd8Var.L(h1e.m(rw7Var5.e, rw7Var5.d), rw7Var5.d);
            jd8Var.O(5);
            u25Var.a(j2, jd8Var);
        }
    }

    @Override
    public final void b(jd8 jd8Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = ovc.a;
        while (jd8Var.a() > 0) {
            int i3 = jd8Var.b;
            int i4 = jd8Var.c;
            byte[] bArr = jd8Var.a;
            this.l += jd8Var.a();
            this.c.e(jd8Var.a(), jd8Var);
            while (i3 < i4) {
                int b = h1e.b(bArr, i3, i4, this.f);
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
        kp5 kp5Var = this.d;
        if (kp5Var.f) {
            int i3 = kp5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                kp5Var.g = z;
                kp5Var.f = false;
            } else {
                kp5Var.d = (i2 - i) + i3;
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
        h1e.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        kp5 kp5Var = this.d;
        if (kp5Var != null) {
            kp5Var.f = false;
            kp5Var.g = false;
            kp5Var.h = false;
            kp5Var.i = false;
            kp5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = ovc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.b = mpcVar.e;
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 2);
        this.c = I1;
        this.d = new kp5(I1);
        this.a.b(re4Var, mpcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        kp5 kp5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        kp5Var.g = false;
        kp5Var.h = false;
        kp5Var.e = j2;
        kp5Var.d = 0;
        kp5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (kp5Var.i && !kp5Var.j) {
                if (z2) {
                    kp5Var.a(i);
                }
                kp5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                kp5Var.h = !kp5Var.j;
                kp5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        kp5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        kp5Var.f = z3;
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
