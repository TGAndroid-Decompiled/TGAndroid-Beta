package defpackage;

import java.util.Collections;
public final class oq5 implements d24 {
    public final yga a;
    public String b;
    public llc c;
    public nq5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final ox7 g = new ox7(32);
    public final ox7 h = new ox7(33);
    public final ox7 i = new ox7(34);
    public final ox7 j = new ox7(39);
    public final ox7 k = new ox7(40);
    public long m = -9223372036854775807L;
    public final yd8 n = new yd8();

    public oq5(yga ygaVar) {
        this.a = ygaVar;
    }

    @Override
    public final void a(yd8 yd8Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = swc.a;
        while (yd8Var.a() > 0) {
            int i3 = yd8Var.b;
            int i4 = yd8Var.c;
            byte[] bArr = yd8Var.a;
            this.l += yd8Var.a();
            this.c.e(yd8Var.a(), yd8Var);
            while (i3 < i4) {
                int b = b3e.b(bArr, i3, i4, this.f);
                if (b == i4) {
                    h(i3, i4, bArr);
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
                    h(i3, i6, bArr);
                }
                int i9 = i4 - i6;
                long j = this.l - i9;
                if (i8 < 0) {
                    i2 = -i8;
                } else {
                    i2 = 0;
                }
                b(i9, i2, j, this.m);
                i(i9, i5, j, this.m);
                i3 = i6 + i7;
            }
        }
    }

    public final void b(int i, int i2, long j, long j2) {
        w35 w35Var = this.a.d;
        nq5 nq5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (nq5Var.j && nq5Var.g) {
            nq5Var.m = nq5Var.c;
            nq5Var.j = false;
        } else if (nq5Var.h || nq5Var.g) {
            if (z && nq5Var.i) {
                nq5Var.a(i + ((int) (j - nq5Var.b)));
            }
            nq5Var.k = nq5Var.b;
            nq5Var.l = nq5Var.e;
            nq5Var.m = nq5Var.c;
            nq5Var.i = true;
        }
        if (!this.e) {
            ox7 ox7Var = this.g;
            ox7Var.b(i2);
            ox7 ox7Var2 = this.h;
            ox7Var2.b(i2);
            ox7 ox7Var3 = this.i;
            ox7Var3.b(i2);
            if (ox7Var.c && ox7Var2.c && ox7Var3.c) {
                String str = this.b;
                int i3 = ox7Var.e;
                byte[] bArr = new byte[ox7Var2.e + i3 + ox7Var3.e];
                System.arraycopy(ox7Var.d, 0, bArr, 0, i3);
                System.arraycopy(ox7Var2.d, 0, bArr, ox7Var.e, ox7Var2.e);
                System.arraycopy(ox7Var3.d, 0, bArr, ox7Var.e + ox7Var2.e, ox7Var3.e);
                String str2 = null;
                tx7 i4 = b3e.i(ox7Var2.d, 3, ox7Var2.e, null);
                qx7 qx7Var = i4.b;
                if (qx7Var != null) {
                    str2 = gp2.a(qx7Var.a, qx7Var.c, qx7Var.d, qx7Var.f, qx7Var.b, qx7Var.e);
                }
                fx4 fx4Var = new fx4();
                fx4Var.a = str;
                fx4Var.r = lt7.n("video/mp2t");
                fx4Var.s = lt7.n("video/hevc");
                fx4Var.k = str2;
                fx4Var.z = i4.f;
                fx4Var.A = i4.g;
                fx4Var.C = i4.h;
                fx4Var.D = i4.i;
                fx4Var.K = new rq2(i4.l, i4.m, i4.n, null, i4.d + 8, i4.e + 8);
                fx4Var.H = i4.j;
                fx4Var.u = i4.k;
                fx4Var.L = i4.a + 1;
                fx4Var.v = Collections.singletonList(bArr);
                gx4 gx4Var = new gx4(fx4Var);
                this.c.g(gx4Var);
                int i5 = gx4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                tjf.q(z2);
                w35Var.o(i5);
                this.e = true;
            }
        }
        ox7 ox7Var4 = this.j;
        boolean b = ox7Var4.b(i2);
        yd8 yd8Var = this.n;
        if (b) {
            yd8Var.L(b3e.m(ox7Var4.e, ox7Var4.d), ox7Var4.d);
            yd8Var.O(5);
            w35Var.a(j2, yd8Var);
        }
        ox7 ox7Var5 = this.k;
        if (ox7Var5.b(i2)) {
            yd8Var.L(b3e.m(ox7Var5.e, ox7Var5.d), ox7Var5.d);
            yd8Var.O(5);
            w35Var.a(j2, yd8Var);
        }
    }

    @Override
    public final void c() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        b3e.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        nq5 nq5Var = this.d;
        if (nq5Var != null) {
            nq5Var.f = false;
            nq5Var.g = false;
            nq5Var.h = false;
            nq5Var.i = false;
            nq5Var.j = false;
        }
    }

    @Override
    public final void e() {
        this.c.getClass();
        String str = swc.a;
        this.a.d.d(0);
        b(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.b = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 2);
        this.c = m1;
        this.d = new nq5(m1);
        this.a.b(tf4Var, iqcVar);
    }

    public final void h(int i, int i2, byte[] bArr) {
        boolean z;
        nq5 nq5Var = this.d;
        if (nq5Var.f) {
            int i3 = nq5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                nq5Var.g = z;
                nq5Var.f = false;
            } else {
                nq5Var.d = (i2 - i) + i3;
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

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        nq5 nq5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        nq5Var.g = false;
        nq5Var.h = false;
        nq5Var.e = j2;
        nq5Var.d = 0;
        nq5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (nq5Var.i && !nq5Var.j) {
                if (z2) {
                    nq5Var.a(i);
                }
                nq5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                nq5Var.h = !nq5Var.j;
                nq5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        nq5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        nq5Var.f = z3;
        if (!this.e) {
            this.g.d(i2);
            this.h.d(i2);
            this.i.d(i2);
        }
        this.j.d(i2);
        this.k.d(i2);
    }

    @Override
    public final void d() {
    }
}
