package defpackage;

import java.io.EOFException;
import java.util.List;
public final class fv7 implements mf4 {
    public static final bt7 w = new bt7((byte) 1);
    public final int a;
    public final long b;
    public final te8 c;
    public final vv7 d;
    public final w35 e;
    public final bl3 f;
    public final fv3 g;
    public of4 h;
    public z5e i;
    public z5e j;
    public int k;
    public mt7 l;
    public mt7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public fha s;
    public boolean t;
    public boolean u;
    public long v;

    public fv7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new te8(10);
        this.d = new Object();
        this.e = new w35();
        this.n = -9223372036854775807L;
        this.f = new bl3((byte) 12);
        fv3 fv3Var = new fv3();
        this.g = fv3Var;
        this.j = fv3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.nf4 r50, defpackage.q41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv7.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        return j((pg3) nf4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        fha fhaVar = this.s;
        if (fhaVar instanceof s16) {
            re reVar = ((s16) fhaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.h = of4Var;
        z5e E0 = of4Var.E0(0, 1);
        this.i = E0;
        this.j = E0;
        this.h.S();
    }

    public final ay2 g(pg3 pg3Var) {
        te8 te8Var = this.c;
        boolean z = false;
        pg3Var.e(te8Var.a, 0, 4, false);
        te8Var.N(0);
        int m = te8Var.m();
        vv7 vv7Var = this.d;
        vv7Var.a(m);
        long j = pg3Var.c;
        long j2 = pg3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new ay2(j, j2, vv7Var.f, vv7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        fha fhaVar = this.s;
        if ((fhaVar instanceof ay2) && ((zx2) fhaVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                ay2 ay2Var = (ay2) this.s;
                this.s = new ay2(this.q, ay2Var.b, ay2Var.e, ay2Var.c, ay2Var.g, false, ay2Var.i);
                of4 of4Var = this.h;
                of4Var.getClass();
                of4Var.F0(this.s);
                z5e z5eVar = this.i;
                z5eVar.getClass();
                z5eVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.pg3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv7.i(pg3):boolean");
    }

    public final boolean j(pg3 pg3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        wx5 wx5Var;
        pg3Var.f = 0;
        if (pg3Var.d == 0) {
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
                wx5Var = w;
            } else if (z3) {
                wx5Var = yx5.c;
            } else {
                wx5Var = null;
            }
            mt7 T = this.f.T(pg3Var, wx5Var, 131072);
            this.l = T;
            if (T != null) {
                this.e.b(T);
            }
            i = (int) pg3Var.h();
            if (!z) {
                pg3Var.j(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(pg3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                te8 te8Var = this.c;
                te8Var.N(0);
                int m = te8Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = anf.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        pg3Var.f = 0;
                        pg3Var.a(i + i6, false);
                    } else {
                        pg3Var.j(1, false);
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
                    pg3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            pg3Var.j(i + i5, false);
        } else {
            pg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public fv7(int i) {
        this(i, -9223372036854775807L);
    }
}
