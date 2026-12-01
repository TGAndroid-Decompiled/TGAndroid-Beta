package defpackage;

import java.util.Collections;
public final class gh5 implements jw3 {
    public final j4a a;
    public String b;
    public c7c c;
    public fh5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final kn7 g = new kn7(32);
    public final kn7 h = new kn7(33);
    public final kn7 i = new kn7(34);
    public final kn7 j = new kn7(39);
    public final kn7 k = new kn7(40);
    public long m = -9223372036854775807L;
    public final n28 n = new n28();

    public gh5(j4a j4aVar) {
        this.a = j4aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ow4 ow4Var = this.a.d;
        fh5 fh5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (fh5Var.j && fh5Var.g) {
            fh5Var.m = fh5Var.c;
            fh5Var.j = false;
        } else if (fh5Var.h || fh5Var.g) {
            if (z && fh5Var.i) {
                fh5Var.a(i + ((int) (j - fh5Var.b)));
            }
            fh5Var.k = fh5Var.b;
            fh5Var.l = fh5Var.e;
            fh5Var.m = fh5Var.c;
            fh5Var.i = true;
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
                pn7 i4 = lld.i(kn7Var2.d, 3, kn7Var2.e, null);
                mn7 mn7Var = i4.b;
                if (mn7Var != null) {
                    str2 = ul2.a(mn7Var.a, mn7Var.c, mn7Var.d, mn7Var.f, mn7Var.b, mn7Var.e);
                }
                iq4 iq4Var = new iq4();
                iq4Var.a = str;
                iq4Var.r = pj7.n("video/mp2t");
                iq4Var.s = pj7.n("video/hevc");
                iq4Var.k = str2;
                iq4Var.z = i4.e;
                iq4Var.A = i4.f;
                iq4Var.C = i4.g;
                iq4Var.D = i4.h;
                iq4Var.K = new en2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                iq4Var.H = i4.i;
                iq4Var.u = i4.j;
                iq4Var.L = i4.a + 1;
                iq4Var.v = Collections.singletonList(bArr);
                jq4 jq4Var = new jq4(iq4Var);
                this.c.g(jq4Var);
                int i5 = jq4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                y1f.p(z2);
                ow4Var.o(i5);
                this.e = true;
            }
        }
        kn7 kn7Var4 = this.j;
        boolean b = kn7Var4.b(i2);
        n28 n28Var = this.n;
        if (b) {
            n28Var.L(lld.m(kn7Var4.e, kn7Var4.d), kn7Var4.d);
            n28Var.O(5);
            ow4Var.a(j2, n28Var);
        }
        kn7 kn7Var5 = this.k;
        if (kn7Var5.b(i2)) {
            n28Var.L(lld.m(kn7Var5.e, kn7Var5.d), kn7Var5.d);
            n28Var.O(5);
            ow4Var.a(j2, n28Var);
        }
    }

    @Override
    public final void b(n28 n28Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = mhc.a;
        while (n28Var.a() > 0) {
            int i3 = n28Var.b;
            int i4 = n28Var.c;
            byte[] bArr = n28Var.a;
            this.l += n28Var.a();
            this.c.e(n28Var.a(), n28Var);
            while (i3 < i4) {
                int b = lld.b(bArr, i3, i4, this.f);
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
        fh5 fh5Var = this.d;
        if (fh5Var.f) {
            int i3 = fh5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                fh5Var.g = z;
                fh5Var.f = false;
            } else {
                fh5Var.d = (i2 - i) + i3;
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
        lld.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        fh5 fh5Var = this.d;
        if (fh5Var != null) {
            fh5Var.f = false;
            fh5Var.g = false;
            fh5Var.h = false;
            fh5Var.i = false;
            fh5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = mhc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.b = qbcVar.e;
        qbcVar.b();
        c7c c0 = m94Var.c0(qbcVar.d, 2);
        this.c = c0;
        this.d = new fh5(c0);
        this.a.b(m94Var, qbcVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        fh5 fh5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        fh5Var.g = false;
        fh5Var.h = false;
        fh5Var.e = j2;
        fh5Var.d = 0;
        fh5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (fh5Var.i && !fh5Var.j) {
                if (z2) {
                    fh5Var.a(i);
                }
                fh5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                fh5Var.h = !fh5Var.j;
                fh5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        fh5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        fh5Var.f = z3;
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
