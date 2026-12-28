package defpackage;

import java.io.EOFException;
import java.util.List;
public final class co7 implements wb4 {
    public static final yl7 w = new yl7((byte) 1);
    public final int a;
    public final long b;
    public final z68 c;
    public final ro7 d;
    public final vz4 e;
    public final bf3 f;
    public final es3 g;
    public yb4 h;
    public axe i;
    public axe j;
    public int k;
    public jm7 l;
    public jm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public l7a s;
    public boolean t;
    public boolean u;
    public long v;

    public co7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new z68(10);
        this.d = new Object();
        this.e = new vz4();
        this.n = -9223372036854775807L;
        this.f = new bf3((byte) 13);
        es3 es3Var = new es3();
        this.g = es3Var;
        this.j = es3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.xb4 r50, defpackage.o31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co7.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        return j((sd3) xb4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        l7a l7aVar = this.s;
        if (l7aVar instanceof cw5) {
            ne neVar = ((cw5) l7aVar).d.b;
            int i = neVar.b;
            if (i == 0 || j2 - neVar.H(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.h = yb4Var;
        axe X0 = yb4Var.X0(0, 1);
        this.i = X0;
        this.j = X0;
        this.h.n0();
    }

    public final iv2 g(sd3 sd3Var) {
        z68 z68Var = this.c;
        boolean z = false;
        sd3Var.i(z68Var.a, 0, 4, false);
        z68Var.N(0);
        int m = z68Var.m();
        ro7 ro7Var = this.d;
        ro7Var.a(m);
        long j = sd3Var.c;
        long j2 = sd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new iv2(j, j2, ro7Var.f, ro7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        l7a l7aVar = this.s;
        if ((l7aVar instanceof iv2) && ((hv2) l7aVar).d()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                iv2 iv2Var = (iv2) this.s;
                this.s = new iv2(this.q, iv2Var.b, iv2Var.e, iv2Var.c, iv2Var.g, false, iv2Var.i);
                yb4 yb4Var = this.h;
                yb4Var.getClass();
                yb4Var.Z0(this.s);
                axe axeVar = this.i;
                axeVar.getClass();
                axeVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.sd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co7.i(sd3):boolean");
    }

    public final boolean j(sd3 sd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        hs5 hs5Var;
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
                hs5Var = w;
            } else if (z3) {
                hs5Var = js5.c;
            } else {
                hs5Var = null;
            }
            jm7 u = this.f.u(sd3Var, hs5Var, 131072);
            this.l = u;
            if (u != null) {
                this.e.b(u);
            }
            i = (int) sd3Var.l();
            if (!z) {
                sd3Var.h(i, false);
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
                z68 z68Var = this.c;
                z68Var.N(0);
                int m = z68Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = kdg.a(m)) == -1) {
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
                        sd3Var.h(1, false);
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
            sd3Var.h(i + i5, false);
        } else {
            sd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final wb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public co7(int i) {
        this(i, -9223372036854775807L);
    }
}
