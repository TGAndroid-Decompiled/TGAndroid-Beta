package defpackage;

import java.util.Collections;
public final class ff5 implements jv3 {
    public final z1a a;
    public String b;
    public o4c c;
    public ef5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final il7 g = new il7(32);
    public final il7 h = new il7(33);
    public final il7 i = new il7(34);
    public final il7 j = new il7(39);
    public final il7 k = new il7(40);
    public long m = -9223372036854775807L;
    public final b08 n = new b08();

    public ff5(z1a z1aVar) {
        this.a = z1aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        ko koVar = this.a.d;
        ef5 ef5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (ef5Var.j && ef5Var.g) {
            ef5Var.m = ef5Var.c;
            ef5Var.j = false;
        } else if (ef5Var.h || ef5Var.g) {
            if (z && ef5Var.i) {
                ef5Var.a(i + ((int) (j - ef5Var.b)));
            }
            ef5Var.k = ef5Var.b;
            ef5Var.l = ef5Var.e;
            ef5Var.m = ef5Var.c;
            ef5Var.i = true;
        }
        if (!this.e) {
            il7 il7Var = this.g;
            il7Var.b(i2);
            il7 il7Var2 = this.h;
            il7Var2.b(i2);
            il7 il7Var3 = this.i;
            il7Var3.b(i2);
            if (il7Var.c && il7Var2.c && il7Var3.c) {
                String str = this.b;
                int i3 = il7Var.e;
                byte[] bArr = new byte[il7Var2.e + i3 + il7Var3.e];
                System.arraycopy(il7Var.d, 0, bArr, 0, i3);
                System.arraycopy(il7Var2.d, 0, bArr, il7Var.e, il7Var2.e);
                System.arraycopy(il7Var3.d, 0, bArr, il7Var.e + il7Var2.e, il7Var3.e);
                String str2 = null;
                nl7 i4 = oid.i(il7Var2.d, 3, il7Var2.e, null);
                kl7 kl7Var = i4.b;
                if (kl7Var != null) {
                    str2 = al2.a(kl7Var.a, kl7Var.c, kl7Var.d, kl7Var.f, kl7Var.b, kl7Var.e);
                }
                hp4 hp4Var = new hp4();
                hp4Var.a = str;
                hp4Var.r = lh7.n("video/mp2t");
                hp4Var.s = lh7.n("video/hevc");
                hp4Var.k = str2;
                hp4Var.z = i4.e;
                hp4Var.A = i4.f;
                hp4Var.C = i4.g;
                hp4Var.D = i4.h;
                hp4Var.K = new km2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                hp4Var.H = i4.i;
                hp4Var.u = i4.j;
                hp4Var.L = i4.a + 1;
                hp4Var.v = Collections.singletonList(bArr);
                ip4 ip4Var = new ip4(hp4Var);
                this.c.g(ip4Var);
                int i5 = ip4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                yye.p(z2);
                koVar.l(i5);
                this.e = true;
            }
        }
        il7 il7Var4 = this.j;
        boolean b = il7Var4.b(i2);
        b08 b08Var = this.n;
        if (b) {
            b08Var.L(oid.m(il7Var4.e, il7Var4.d), il7Var4.d);
            b08Var.O(5);
            koVar.a(j2, b08Var);
        }
        il7 il7Var5 = this.k;
        if (il7Var5.b(i2)) {
            b08Var.L(oid.m(il7Var5.e, il7Var5.d), il7Var5.d);
            b08Var.O(5);
            koVar.a(j2, b08Var);
        }
    }

    @Override
    public final void b(b08 b08Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = xec.a;
        while (b08Var.a() > 0) {
            int i3 = b08Var.b;
            int i4 = b08Var.c;
            byte[] bArr = b08Var.a;
            this.l += b08Var.a();
            this.c.e(b08Var.a(), b08Var);
            while (i3 < i4) {
                int b = oid.b(bArr, i3, i4, this.f);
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
        ef5 ef5Var = this.d;
        if (ef5Var.f) {
            int i3 = ef5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ef5Var.g = z;
                ef5Var.f = false;
            } else {
                ef5Var.d = (i2 - i) + i3;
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
        oid.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        ef5 ef5Var = this.d;
        if (ef5Var != null) {
            ef5Var.f = false;
            ef5Var.g = false;
            ef5Var.h = false;
            ef5Var.i = false;
            ef5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = xec.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.b = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 2);
        this.c = e0;
        this.d = new ef5(e0);
        this.a.b(p84Var, b9cVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        ef5 ef5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        ef5Var.g = false;
        ef5Var.h = false;
        ef5Var.e = j2;
        ef5Var.d = 0;
        ef5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (ef5Var.i && !ef5Var.j) {
                if (z2) {
                    ef5Var.a(i);
                }
                ef5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                ef5Var.h = !ef5Var.j;
                ef5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        ef5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        ef5Var.f = z3;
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
