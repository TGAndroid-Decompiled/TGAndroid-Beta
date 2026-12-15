package defpackage;

import java.io.EOFException;
import java.util.List;
public final class eo7 implements cb4 {
    public static final j57 w = new j57((byte) 27);
    public final int a;
    public final long b;
    public final t68 c;
    public final qo7 d;
    public final uy4 e;
    public final w64 f;
    public final pr3 g;
    public eb4 h;
    public fcc i;
    public fcc j;
    public int k;
    public lm7 l;
    public lm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public d8a s;
    public boolean t;
    public boolean u;
    public long v;

    public eo7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new t68(10);
        this.d = new Object();
        this.e = new uy4();
        this.n = -9223372036854775807L;
        this.f = new w64((byte) 10);
        pr3 pr3Var = new pr3();
        this.g = pr3Var;
        this.j = pr3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.db4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo7.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        return j((yd3) db4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        d8a d8aVar = this.s;
        if (d8aVar instanceof wv5) {
            qd qdVar = ((wv5) d8aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.g0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.h = eb4Var;
        fcc m0 = eb4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.C();
    }

    public final aw2 g(yd3 yd3Var) {
        t68 t68Var = this.c;
        boolean z = false;
        yd3Var.f(t68Var.a, 0, 4, false);
        t68Var.N(0);
        int m = t68Var.m();
        qo7 qo7Var = this.d;
        qo7Var.a(m);
        long j = yd3Var.c;
        long j2 = yd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new aw2(j, j2, qo7Var.f, qo7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        d8a d8aVar = this.s;
        if ((d8aVar instanceof aw2) && ((zv2) d8aVar).d()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                aw2 aw2Var = (aw2) this.s;
                this.s = new aw2(this.q, aw2Var.b, aw2Var.e, aw2Var.c, aw2Var.g, false, aw2Var.i);
                eb4 eb4Var = this.h;
                eb4Var.getClass();
                eb4Var.w0(this.s);
                fcc fccVar = this.i;
                fccVar.getClass();
                fccVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.yd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo7.i(yd3):boolean");
    }

    public final boolean j(yd3 yd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        es5 es5Var;
        yd3Var.f = 0;
        if (yd3Var.d == 0) {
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
                es5Var = w;
            } else if (z3) {
                es5Var = gs5.c;
            } else {
                es5Var = null;
            }
            lm7 p0 = this.f.p0(yd3Var, es5Var, 131072);
            this.l = p0;
            if (p0 != null) {
                this.e.b(p0);
            }
            i = (int) yd3Var.g();
            if (!z) {
                yd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(yd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                t68 t68Var = this.c;
                t68Var.N(0);
                int m = t68Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = sqd.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        yd3Var.f = 0;
                        yd3Var.a(i + i6, false);
                    } else {
                        yd3Var.l(1, false);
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
                    yd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            yd3Var.l(i + i5, false);
        } else {
            yd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public eo7(int i) {
        this(i, -9223372036854775807L);
    }
}
