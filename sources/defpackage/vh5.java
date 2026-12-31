package defpackage;

import java.util.Collections;
public final class vh5 implements hx3 {
    public final q3a a;
    public String b;
    public m8f c;
    public uh5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final un7 g = new un7(32);
    public final un7 h = new un7(33);
    public final un7 i = new un7(34);
    public final un7 j = new un7(39);
    public final un7 k = new un7(40);
    public long m = -9223372036854775807L;
    public final h48 n = new h48();

    public vh5(q3a q3aVar) {
        this.a = q3aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        dx4 dx4Var = this.a.d;
        uh5 uh5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (uh5Var.j && uh5Var.g) {
            uh5Var.m = uh5Var.c;
            uh5Var.j = false;
        } else if (uh5Var.h || uh5Var.g) {
            if (z && uh5Var.i) {
                uh5Var.a(i + ((int) (j - uh5Var.b)));
            }
            uh5Var.k = uh5Var.b;
            uh5Var.l = uh5Var.e;
            uh5Var.m = uh5Var.c;
            uh5Var.i = true;
        }
        if (!this.e) {
            un7 un7Var = this.g;
            un7Var.b(i2);
            un7 un7Var2 = this.h;
            un7Var2.b(i2);
            un7 un7Var3 = this.i;
            un7Var3.b(i2);
            if (un7Var.c && un7Var2.c && un7Var3.c) {
                String str = this.b;
                int i3 = un7Var.e;
                byte[] bArr = new byte[un7Var2.e + i3 + un7Var3.e];
                System.arraycopy(un7Var.d, 0, bArr, 0, i3);
                System.arraycopy(un7Var2.d, 0, bArr, un7Var.e, un7Var2.e);
                System.arraycopy(un7Var3.d, 0, bArr, un7Var.e + un7Var2.e, un7Var3.e);
                String str2 = null;
                zn7 i4 = jpg.i(un7Var2.d, 3, un7Var2.e, null);
                wn7 wn7Var = i4.b;
                if (wn7Var != null) {
                    str2 = zk2.a(wn7Var.a, wn7Var.c, wn7Var.d, wn7Var.f, wn7Var.b, wn7Var.e);
                }
                pq4 pq4Var = new pq4();
                pq4Var.a = str;
                pq4Var.r = rj7.n("video/mp2t");
                pq4Var.s = rj7.n("video/hevc");
                pq4Var.k = str2;
                pq4Var.z = i4.f;
                pq4Var.A = i4.g;
                pq4Var.C = i4.h;
                pq4Var.D = i4.i;
                pq4Var.K = new jm2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                pq4Var.H = i4.j;
                pq4Var.u = i4.k;
                pq4Var.L = i4.a + 1;
                pq4Var.v = Collections.singletonList(bArr);
                qq4 qq4Var = new qq4(pq4Var);
                this.c.g(qq4Var);
                int i5 = qq4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                a7i.q(z2);
                dx4Var.o(i5);
                this.e = true;
            }
        }
        un7 un7Var4 = this.j;
        boolean b = un7Var4.b(i2);
        h48 h48Var = this.n;
        if (b) {
            h48Var.L(jpg.m(un7Var4.e, un7Var4.d), un7Var4.d);
            h48Var.O(5);
            dx4Var.a(j2, h48Var);
        }
        un7 un7Var5 = this.k;
        if (un7Var5.b(i2)) {
            h48Var.L(jpg.m(un7Var5.e, un7Var5.d), un7Var5.d);
            h48Var.O(5);
            dx4Var.a(j2, h48Var);
        }
    }

    public final void b(int i, int i2, byte[] bArr) {
        boolean z;
        uh5 uh5Var = this.d;
        if (uh5Var.f) {
            int i3 = uh5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                uh5Var.g = z;
                uh5Var.f = false;
            } else {
                uh5Var.d = (i2 - i) + i3;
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
    public final void c(h48 h48Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = pjf.a;
        while (h48Var.a() > 0) {
            int i3 = h48Var.b;
            int i4 = h48Var.c;
            byte[] bArr = h48Var.a;
            this.l += h48Var.a();
            this.c.e(h48Var.a(), h48Var);
            while (i3 < i4) {
                int b = jpg.b(bArr, i3, i4, this.f);
                if (b == i4) {
                    b(i3, i4, bArr);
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
                    b(i3, i6, bArr);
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

    @Override
    public final void d() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        jpg.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        uh5 uh5Var = this.d;
        if (uh5Var != null) {
            uh5Var.f = false;
            uh5Var.g = false;
            uh5Var.h = false;
            uh5Var.i = false;
            uh5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = pjf.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.b = mdfVar.e;
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 2);
        this.c = D1;
        this.d = new uh5(D1);
        this.a.b(y94Var, mdfVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        uh5 uh5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        uh5Var.g = false;
        uh5Var.h = false;
        uh5Var.e = j2;
        uh5Var.d = 0;
        uh5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (uh5Var.i && !uh5Var.j) {
                if (z2) {
                    uh5Var.a(i);
                }
                uh5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                uh5Var.h = !uh5Var.j;
                uh5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        uh5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        uh5Var.f = z3;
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
