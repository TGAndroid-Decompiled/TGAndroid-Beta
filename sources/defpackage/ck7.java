package defpackage;

import java.io.EOFException;
import java.util.List;
public final class ck7 implements p84 {
    public static final j17 w = new j17((byte) 27);
    public final int a;
    public final long b;
    public final i18 c;
    public final ok7 d;
    public final vv4 e;
    public final h44 f;
    public final cp3 g;
    public r84 h;
    public v5c i;
    public v5c j;
    public int k;
    public fi7 l;
    public fi7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public w2a s;
    public boolean t;
    public boolean u;
    public long v;

    public ck7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new i18(10);
        this.d = new Object();
        this.e = new vv4();
        this.n = -9223372036854775807L;
        this.f = new h44((byte) 10);
        cp3 cp3Var = new cp3();
        this.g = cp3Var;
        this.j = cp3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.q84 r50, defpackage.w11 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck7.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        return j((ob3) q84Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        w2a w2aVar = this.s;
        if (w2aVar instanceof pr5) {
            ed edVar = ((pr5) w2aVar).d.b;
            int i = edVar.b;
            if (i == 0 || j2 - edVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.h = r84Var;
        v5c e0 = r84Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.C();
    }

    public final tt2 g(ob3 ob3Var) {
        i18 i18Var = this.c;
        boolean z = false;
        ob3Var.d(i18Var.a, 0, 4, false);
        i18Var.N(0);
        int m = i18Var.m();
        ok7 ok7Var = this.d;
        ok7Var.a(m);
        long j = ob3Var.c;
        long j2 = ob3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new tt2(j, j2, ok7Var.f, ok7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        w2a w2aVar = this.s;
        if ((w2aVar instanceof tt2) && ((st2) w2aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                tt2 tt2Var = (tt2) this.s;
                this.s = new tt2(this.q, tt2Var.b, tt2Var.e, tt2Var.c, tt2Var.g, false, tt2Var.i);
                r84 r84Var = this.h;
                r84Var.getClass();
                r84Var.m0(this.s);
                v5c v5cVar = this.i;
                v5cVar.getClass();
                v5cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.ob3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck7.i(ob3):boolean");
    }

    public final boolean j(ob3 ob3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        wn5 wn5Var;
        ob3Var.f = 0;
        if (ob3Var.d == 0) {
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
                wn5Var = w;
            } else if (z3) {
                wn5Var = yn5.c;
            } else {
                wn5Var = null;
            }
            fi7 U = this.f.U(ob3Var, wn5Var, 131072);
            this.l = U;
            if (U != null) {
                this.e.b(U);
            }
            i = (int) ob3Var.e();
            if (!z) {
                ob3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(ob3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                i18 i18Var = this.c;
                i18Var.N(0);
                int m = i18Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = ekd.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        ob3Var.f = 0;
                        ob3Var.a(i + i6, false);
                    } else {
                        ob3Var.m(1, false);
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
                    ob3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            ob3Var.m(i + i5, false);
        } else {
            ob3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public ck7(int i) {
        this(i, -9223372036854775807L);
    }
}
