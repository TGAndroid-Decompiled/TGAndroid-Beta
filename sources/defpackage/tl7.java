package defpackage;

import java.io.EOFException;
import java.util.List;
public final class tl7 implements fa4 {
    public static final c37 w = new c37((byte) 26);
    public final int a;
    public final long b;
    public final d38 c;
    public final fm7 d;
    public final nx4 e;
    public final ap3 f;
    public final rq3 g;
    public ha4 h;
    public v7c i;
    public v7c j;
    public int k;
    public ak7 l;
    public ak7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public p4a s;
    public boolean t;
    public boolean u;
    public long v;

    public tl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new d38(10);
        this.d = new Object();
        this.e = new nx4();
        this.n = -9223372036854775807L;
        this.f = new ap3((byte) 10);
        rq3 rq3Var = new rq3();
        this.g = rq3Var;
        this.j = rq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.ga4 r50, defpackage.u21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl7.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return j((cd3) ga4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        p4a p4aVar = this.s;
        if (p4aVar instanceof ht5) {
            md mdVar = ((ht5) p4aVar).d.b;
            int i = mdVar.b;
            if (i == 0 || j2 - mdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.h = ha4Var;
        v7c e0 = ha4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final hv2 g(cd3 cd3Var) {
        d38 d38Var = this.c;
        boolean z = false;
        cd3Var.d(d38Var.a, 0, 4, false);
        d38Var.N(0);
        int m = d38Var.m();
        fm7 fm7Var = this.d;
        fm7Var.a(m);
        long j = cd3Var.c;
        long j2 = cd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new hv2(j, j2, fm7Var.f, fm7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        p4a p4aVar = this.s;
        if ((p4aVar instanceof hv2) && ((gv2) p4aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                hv2 hv2Var = (hv2) this.s;
                this.s = new hv2(this.q, hv2Var.b, hv2Var.e, hv2Var.c, hv2Var.g, false, hv2Var.i);
                ha4 ha4Var = this.h;
                ha4Var.getClass();
                ha4Var.m0(this.s);
                v7c v7cVar = this.i;
                v7cVar.getClass();
                v7cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.cd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl7.i(cd3):boolean");
    }

    public final boolean j(cd3 cd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        pp5 pp5Var;
        cd3Var.f = 0;
        if (cd3Var.d == 0) {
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
                pp5Var = w;
            } else if (z3) {
                pp5Var = rp5.c;
            } else {
                pp5Var = null;
            }
            ak7 e0 = this.f.e0(cd3Var, pp5Var, 131072);
            this.l = e0;
            if (e0 != null) {
                this.e.b(e0);
            }
            i = (int) cd3Var.e();
            if (!z) {
                cd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(cd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                d38 d38Var = this.c;
                d38Var.N(0);
                int m = d38Var.m();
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
                        cd3Var.f = 0;
                        cd3Var.a(i + i6, false);
                    } else {
                        cd3Var.l(1, false);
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
                    cd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            cd3Var.l(i + i5, false);
        } else {
            cd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public tl7(int i) {
        this(i, -9223372036854775807L);
    }
}
