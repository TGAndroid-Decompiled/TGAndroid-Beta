package defpackage;

import java.io.EOFException;
import java.util.List;
public final class sl7 implements ea4 {
    public static final a37 w = new a37((byte) 26);
    public final int a;
    public final long b;
    public final c38 c;
    public final em7 d;
    public final lx4 e;
    public final zo3 f;
    public final qq3 g;
    public ga4 h;
    public u7c i;
    public u7c j;
    public int k;
    public zj7 l;
    public zj7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public o4a s;
    public boolean t;
    public boolean u;
    public long v;

    public sl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new c38(10);
        this.d = new Object();
        this.e = new lx4();
        this.n = -9223372036854775807L;
        this.f = new zo3((byte) 10);
        qq3 qq3Var = new qq3();
        this.g = qq3Var;
        this.j = qq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.fa4 r50, defpackage.t21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl7.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        return j((bd3) fa4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        o4a o4aVar = this.s;
        if (o4aVar instanceof ft5) {
            ld ldVar = ((ft5) o4aVar).d.b;
            int i = ldVar.b;
            if (i == 0 || j2 - ldVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.h = ga4Var;
        u7c e0 = ga4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final gv2 g(bd3 bd3Var) {
        c38 c38Var = this.c;
        boolean z = false;
        bd3Var.d(c38Var.a, 0, 4, false);
        c38Var.N(0);
        int m = c38Var.m();
        em7 em7Var = this.d;
        em7Var.a(m);
        long j = bd3Var.c;
        long j2 = bd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new gv2(j, j2, em7Var.f, em7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        o4a o4aVar = this.s;
        if ((o4aVar instanceof gv2) && ((fv2) o4aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                gv2 gv2Var = (gv2) this.s;
                this.s = new gv2(this.q, gv2Var.b, gv2Var.e, gv2Var.c, gv2Var.g, false, gv2Var.i);
                ga4 ga4Var = this.h;
                ga4Var.getClass();
                ga4Var.m0(this.s);
                u7c u7cVar = this.i;
                u7cVar.getClass();
                u7cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.bd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl7.i(bd3):boolean");
    }

    public final boolean j(bd3 bd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        np5 np5Var;
        bd3Var.f = 0;
        if (bd3Var.d == 0) {
            int i3 = this.a;
            if ((i3 & 8) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 16) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2) {
                np5Var = w;
            } else if (z3) {
                np5Var = pp5.c;
            } else {
                np5Var = null;
            }
            zj7 e0 = this.f.e0(bd3Var, np5Var, 131072);
            this.l = e0;
            if (e0 != null) {
                this.e.b(e0);
            }
            i = (int) bd3Var.e();
            if (!z) {
                bd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(bd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                c38 c38Var = this.c;
                c38Var.N(0);
                int m = c38Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = hmd.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        bd3Var.f = 0;
                        bd3Var.a(i + i6, false);
                    } else {
                        bd3Var.l(1, false);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                } else {
                    i4++;
                    if (i4 == 1) {
                        this.d.a(m);
                        i2 = m;
                    } else if (i4 == 4) {
                        break;
                    }
                    bd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            bd3Var.l(i + i5, false);
        } else {
            bd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public sl7(int i) {
        this(i, -9223372036854775807L);
    }
}
