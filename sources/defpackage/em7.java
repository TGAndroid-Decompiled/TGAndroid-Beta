package defpackage;

import java.io.EOFException;
import java.util.List;
public final class em7 implements ea4 {
    public static final m37 w = new m37((byte) 26);
    public final int a;
    public final long b;
    public final l48 c;
    public final qm7 d;
    public final vx4 e;
    public final ap3 f;
    public final rq3 g;
    public ga4 h;
    public j9c i;
    public j9c j;
    public int k;
    public lk7 l;
    public lk7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public x5a s;
    public boolean t;
    public boolean u;
    public long v;

    public em7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new l48(10);
        this.d = new Object();
        this.e = new vx4();
        this.n = -9223372036854775807L;
        this.f = new ap3((byte) 12);
        rq3 rq3Var = new rq3();
        this.g = rq3Var;
        this.j = rq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.fa4 r50, defpackage.u21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em7.b(fa4, u21):int");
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
        x5a x5aVar = this.s;
        if (x5aVar instanceof ot5) {
            md mdVar = ((ot5) x5aVar).d.b;
            int i = mdVar.b;
            if (i == 0 || j2 - mdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.h = ga4Var;
        j9c e0 = ga4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final gv2 g(bd3 bd3Var) {
        l48 l48Var = this.c;
        boolean z = false;
        bd3Var.d(l48Var.a, 0, 4, false);
        l48Var.N(0);
        int m = l48Var.m();
        qm7 qm7Var = this.d;
        qm7Var.a(m);
        long j = bd3Var.c;
        long j2 = bd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new gv2(j, j2, qm7Var.f, qm7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        x5a x5aVar = this.s;
        if ((x5aVar instanceof gv2) && ((fv2) x5aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                gv2 gv2Var = (gv2) this.s;
                this.s = new gv2(this.q, gv2Var.b, gv2Var.e, gv2Var.c, gv2Var.g, false, gv2Var.i);
                ga4 ga4Var = this.h;
                ga4Var.getClass();
                ga4Var.m0(this.s);
                j9c j9cVar = this.i;
                j9cVar.getClass();
                j9cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.bd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em7.i(bd3):boolean");
    }

    public final boolean j(bd3 bd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        wp5 wp5Var;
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
                wp5Var = w;
            } else if (z3) {
                wp5Var = yp5.c;
            } else {
                wp5Var = null;
            }
            lk7 S = this.f.S(bd3Var, wp5Var, 131072);
            this.l = S;
            if (S != null) {
                this.e.b(S);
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
                l48 l48Var = this.c;
                l48Var.N(0);
                int m = l48Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = xnd.a(m)) == -1) {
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

    public em7(int i) {
        this(i, -9223372036854775807L);
    }
}
