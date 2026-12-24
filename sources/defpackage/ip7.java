package defpackage;

import java.io.EOFException;
import java.util.List;
public final class ip7 implements za4 {
    public static final o67 w = new o67((byte) 27);
    public final int a;
    public final long b;
    public final m88 c;
    public final up7 d;
    public final az4 e;
    public final zd3 f;
    public final sr3 g;
    public bb4 h;
    public wec i;
    public wec j;
    public int k;
    public pn7 l;
    public pn7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public aaa s;
    public boolean t;
    public boolean u;
    public long v;

    public ip7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new m88(10);
        this.d = new Object();
        this.e = new az4();
        this.n = -9223372036854775807L;
        this.f = new zd3((byte) 15);
        sr3 sr3Var = new sr3();
        this.g = sr3Var;
        this.j = sr3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.ab4 r50, defpackage.b31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip7.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return j((sd3) ab4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        aaa aaaVar = this.s;
        if (aaaVar instanceof iw5) {
            qd qdVar = ((iw5) aaaVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.h = bb4Var;
        wec r0 = bb4Var.r0(0, 1);
        this.i = r0;
        this.j = r0;
        this.h.j0();
    }

    public final yv2 g(sd3 sd3Var) {
        m88 m88Var = this.c;
        boolean z = false;
        sd3Var.d(m88Var.a, 0, 4, false);
        m88Var.N(0);
        int m = m88Var.m();
        up7 up7Var = this.d;
        up7Var.a(m);
        long j = sd3Var.c;
        long j2 = sd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new yv2(j, j2, up7Var.f, up7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        aaa aaaVar = this.s;
        if ((aaaVar instanceof yv2) && ((xv2) aaaVar).d()) {
            long j = this.q;
            if (j != -1 && j != this.s.b()) {
                yv2 yv2Var = (yv2) this.s;
                this.s = new yv2(this.q, yv2Var.b, yv2Var.e, yv2Var.c, yv2Var.g, false, yv2Var.i);
                bb4 bb4Var = this.h;
                bb4Var.getClass();
                bb4Var.u0(this.s);
                wec wecVar = this.i;
                wecVar.getClass();
                wecVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.sd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip7.i(sd3):boolean");
    }

    public final boolean j(sd3 sd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        rs5 rs5Var;
        sd3Var.f = 0;
        if (sd3Var.d == 0) {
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
                rs5Var = w;
            } else if (z3) {
                rs5Var = ts5.c;
            } else {
                rs5Var = null;
            }
            pn7 G0 = this.f.G0(sd3Var, rs5Var, 131072);
            this.l = G0;
            if (G0 != null) {
                this.e.b(G0);
            }
            i = (int) sd3Var.e();
            if (!z) {
                sd3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(sd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                m88 m88Var = this.c;
                m88Var.N(0);
                int m = m88Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = aud.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        sd3Var.f = 0;
                        sd3Var.a(i + i6, false);
                    } else {
                        sd3Var.m(1, false);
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
                    sd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            sd3Var.m(i + i5, false);
        } else {
            sd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public ip7(int i) {
        this(i, -9223372036854775807L);
    }
}
