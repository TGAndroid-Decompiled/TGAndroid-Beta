package defpackage;

import java.util.Collections;
public final class qi5 implements jx3 {
    public final r6a a;
    public String b;
    public p9c c;
    public pi5 d;
    public boolean e;
    public long l;
    public final boolean[] f = new boolean[3];
    public final ro7 g = new ro7(32);
    public final ro7 h = new ro7(33);
    public final ro7 i = new ro7(34);
    public final ro7 j = new ro7(39);
    public final ro7 k = new ro7(40);
    public long m = -9223372036854775807L;
    public final r48 n = new r48();

    public qi5(r6a r6aVar) {
        this.a = r6aVar;
    }

    public final void a(int i, int i2, long j, long j2) {
        yx4 yx4Var = this.a.d;
        pi5 pi5Var = this.d;
        boolean z = this.e;
        boolean z2 = false;
        if (pi5Var.j && pi5Var.g) {
            pi5Var.m = pi5Var.c;
            pi5Var.j = false;
        } else if (pi5Var.h || pi5Var.g) {
            if (z && pi5Var.i) {
                pi5Var.a(i + ((int) (j - pi5Var.b)));
            }
            pi5Var.k = pi5Var.b;
            pi5Var.l = pi5Var.e;
            pi5Var.m = pi5Var.c;
            pi5Var.i = true;
        }
        if (!this.e) {
            ro7 ro7Var = this.g;
            ro7Var.b(i2);
            ro7 ro7Var2 = this.h;
            ro7Var2.b(i2);
            ro7 ro7Var3 = this.i;
            ro7Var3.b(i2);
            if (ro7Var.c && ro7Var2.c && ro7Var3.c) {
                String str = this.b;
                int i3 = ro7Var.e;
                byte[] bArr = new byte[ro7Var2.e + i3 + ro7Var3.e];
                System.arraycopy(ro7Var.d, 0, bArr, 0, i3);
                System.arraycopy(ro7Var2.d, 0, bArr, ro7Var.e, ro7Var2.e);
                System.arraycopy(ro7Var3.d, 0, bArr, ro7Var.e + ro7Var2.e, ro7Var3.e);
                String str2 = null;
                wo7 i4 = fod.i(ro7Var2.d, 3, ro7Var2.e, null);
                to7 to7Var = i4.b;
                if (to7Var != null) {
                    str2 = mm2.a(to7Var.a, to7Var.c, to7Var.d, to7Var.f, to7Var.b, to7Var.e);
                }
                nr4 nr4Var = new nr4();
                nr4Var.a = str;
                nr4Var.r = al7.n("video/mp2t");
                nr4Var.s = al7.n("video/hevc");
                nr4Var.k = str2;
                nr4Var.z = i4.e;
                nr4Var.A = i4.f;
                nr4Var.C = i4.g;
                nr4Var.D = i4.h;
                nr4Var.K = new wn2(i4.k, i4.l, i4.m, null, i4.c + 8, i4.d + 8);
                nr4Var.H = i4.i;
                nr4Var.u = i4.j;
                nr4Var.L = i4.a + 1;
                nr4Var.v = Collections.singletonList(bArr);
                or4 or4Var = new or4(nr4Var);
                this.c.g(or4Var);
                int i5 = or4Var.v;
                if (i5 != -1) {
                    z2 = true;
                }
                u4f.p(z2);
                yx4Var.o(i5);
                this.e = true;
            }
        }
        ro7 ro7Var4 = this.j;
        boolean b = ro7Var4.b(i2);
        r48 r48Var = this.n;
        if (b) {
            r48Var.L(fod.m(ro7Var4.e, ro7Var4.d), ro7Var4.d);
            r48Var.O(5);
            yx4Var.a(j2, r48Var);
        }
        ro7 ro7Var5 = this.k;
        if (ro7Var5.b(i2)) {
            r48Var.L(fod.m(ro7Var5.e, ro7Var5.d), ro7Var5.d);
            r48Var.O(5);
            yx4Var.a(j2, r48Var);
        }
    }

    @Override
    public final void b(r48 r48Var) {
        int i;
        int i2;
        this.c.getClass();
        String str = dkc.a;
        while (r48Var.a() > 0) {
            int i3 = r48Var.b;
            int i4 = r48Var.c;
            byte[] bArr = r48Var.a;
            this.l += r48Var.a();
            this.c.e(r48Var.a(), r48Var);
            while (i3 < i4) {
                int b = fod.b(bArr, i3, i4, this.f);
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
        pi5 pi5Var = this.d;
        if (pi5Var.f) {
            int i3 = pi5Var.d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                if ((bArr[i4] & 128) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                pi5Var.g = z;
                pi5Var.f = false;
            } else {
                pi5Var.d = (i2 - i) + i3;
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
        fod.a(this.f);
        this.g.c();
        this.h.c();
        this.i.c();
        this.j.c();
        this.k.c();
        this.a.d.d(0);
        pi5 pi5Var = this.d;
        if (pi5Var != null) {
            pi5Var.f = false;
            pi5Var.g = false;
            pi5Var.h = false;
            pi5Var.i = false;
            pi5Var.j = false;
        }
    }

    @Override
    public final void f() {
        this.c.getClass();
        String str = dkc.a;
        this.a.d.d(0);
        a(0, 0, this.l, this.m);
        i(0, 48, this.l, this.m);
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.b = eecVar.e;
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 2);
        this.c = a0;
        this.d = new pi5(a0);
        this.a.b(ka4Var, eecVar);
    }

    public final void i(int i, int i2, long j, long j2) {
        boolean z;
        pi5 pi5Var = this.d;
        boolean z2 = this.e;
        boolean z3 = false;
        pi5Var.g = false;
        pi5Var.h = false;
        pi5Var.e = j2;
        pi5Var.d = 0;
        pi5Var.b = j;
        if (i2 >= 32 && i2 != 40) {
            if (pi5Var.i && !pi5Var.j) {
                if (z2) {
                    pi5Var.a(i);
                }
                pi5Var.i = false;
            }
            if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                pi5Var.h = !pi5Var.j;
                pi5Var.j = true;
            }
        }
        if (i2 >= 16 && i2 <= 21) {
            z = true;
        } else {
            z = false;
        }
        pi5Var.c = z;
        if (z || i2 <= 9) {
            z3 = true;
        }
        pi5Var.f = z3;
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
