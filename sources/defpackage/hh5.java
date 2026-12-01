package defpackage;

import java.util.Collections;
public final class hh5 implements kw3 {
    public final i4a a;
    public String b;
    public a7c c;
    public gh5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final kn7 g = new kn7(32);
    public final kn7 h = new kn7(33);
    public final kn7 i = new kn7(34);
    public final kn7 j = new kn7(39);
    public final kn7 k = new kn7(40);
    public long m = -9223372036854775807L;
    public final m28 n = new m28();

    public hh5(i4a i4aVar) {
        this.a = i4aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        pw4 pw4Var = this.a.d;
        gh5 gh5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (gh5Var.j && gh5Var.g) {
            gh5Var.m = gh5Var.c;
            gh5Var.j = false;
        } else if (gh5Var.h || gh5Var.g) {
            if (z && gh5Var.i) {
                gh5Var.a(i + ((int) (j - gh5Var.b)));
            }
            gh5Var.k = gh5Var.b;
            gh5Var.l = gh5Var.e;
            gh5Var.m = gh5Var.c;
            gh5Var.i = true;
        }
        if (!this.e) {
            kn7 kn7Var = this.g;
            kn7Var.b(i2);
            kn7 kn7Var2 = this.h;
            kn7Var2.b(i2);
            kn7 kn7Var3 = this.i;
            kn7Var3.b(i2);
            if (kn7Var.c && kn7Var2.c && kn7Var3.c) {
                String str = this.b;
                int i3 = kn7Var.e;
                byte[] bArr = new byte[kn7Var2.e + i3 + kn7Var3.e];
                System.arraycopy(kn7Var.d, 0, bArr, 0, i3);
                System.arraycopy(kn7Var2.d, 0, bArr, kn7Var.e, kn7Var2.e);
                System.arraycopy(kn7Var3.d, 0, bArr, kn7Var.e + kn7Var2.e, kn7Var3.e);
                String str2 = null;
                pn7 i4 = kld.i(kn7Var2.d, 3, kn7Var2.e, null);
                mn7 mn7Var = i4.b;
                if (mn7Var != null) {
                    str2 = ul2.a(mn7Var.a, mn7Var.c, mn7Var.d, mn7Var.f, mn7Var.b, mn7Var.e);
                }
                jq4 jq4Var = new jq4();
                jq4Var.a = str;
                jq4Var.r = pj7.n("video/mp2t");
                jq4Var.s = pj7.n("video/hevc");
                jq4Var.k = str2;
                jq4Var.z = i4.e;
                jq4Var.A = i4.f;
                jq4Var.C = i4.g;
                jq4Var.D = i4.h;
                jq4Var.K = new en2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                jq4Var.H = i4.i;
                jq4Var.u = i4.j;
                jq4Var.L = i4.a + 1;
                jq4Var.v = Collections.singletonList(bArr);
                kq4 kq4Var = new kq4(jq4Var);
                this.c.g(kq4Var);
                int i5 = kq4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                x1f.p(z2);
                pw4Var.o(i5);
                this.e = true;
            }
        }
        kn7 kn7Var4 = this.j;
        boolean b = kn7Var4.b(i2);
        m28 m28Var = this.n;
        if (b) {
            m28Var.L(kld.m(kn7Var4.e, kn7Var4.d), kn7Var4.d);
            m28Var.O(5);
            pw4Var.a(j2, m28Var);
        }
        kn7 kn7Var5 = this.k;
        if (kn7Var5.b(i2)) {
            m28Var.L(kld.m(kn7Var5.e, kn7Var5.d), kn7Var5.d);
            m28Var.O(5);
            pw4Var.a(j2, m28Var);
        }
    }

    @Override
    public final void b(m28 m28Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = jhc.a;
        while (m28Var.a() > 0) {
            int i3 = m28Var.b;
            int i4 = m28Var.c;
            byte[] bArr = m28Var.a;
            this.l += m28Var.a();
            this.c.e(m28Var.a(), m28Var);
            while (i3 < i4) {
                int b = kld.b(bArr, i3, i4, this.f);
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
        gh5 gh5Var = this.d;
        if (gh5Var.f) {
            int i3 = gh5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                gh5Var.g = z;
                gh5Var.f = false;
            } else {
                gh5Var.d = (i2 - i) + i3;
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
        kld.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        gh5 gh5Var = this.d;
        if (gh5Var != null) {
            gh5Var.f = false;
            gh5Var.g = false;
            gh5Var.h = false;
            gh5Var.i = false;
            gh5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = jhc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.b = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 2);
        this.c = c0;
        this.d = new gh5(c0);
        this.a.b(n94Var, nbcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        gh5 gh5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        gh5Var.g = false;
        gh5Var.h = false;
        gh5Var.e = j2;
        gh5Var.d = 0;
        gh5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (gh5Var.i && !gh5Var.j) {
                if (z2) {
                    gh5Var.a(i);
                }
                gh5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                gh5Var.h = !gh5Var.j;
                gh5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        gh5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        gh5Var.f = z3;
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
