package defpackage;

import java.io.EOFException;
import java.util.List;
public final class jv7 implements tf4 {
    public static final ft7 w = new ft7((byte) 1);
    public final int a;
    public final long b;
    public final ye8 c;
    public final zv7 d;
    public final b45 e;
    public final ei3 f;
    public final lv3 g;
    public vf4 h;
    public vmc i;
    public vmc j;
    public int k;
    public qt7 l;
    public qt7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public nha s;
    public boolean t;
    public boolean u;
    public long v;

    public jv7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new ye8(10);
        this.d = new Object();
        this.e = new b45();
        this.n = -9223372036854775807L;
        this.f = new ei3((byte) 14);
        lv3 lv3Var = new lv3();
        this.g = lv3Var;
        this.j = lv3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.uf4 r50, defpackage.w41 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        return j((xg3) uf4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        nha nhaVar = this.s;
        if (nhaVar instanceof a26) {
            re reVar = ((a26) nhaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.h = vf4Var;
        vmc n1 = vf4Var.n1(0, 1);
        this.i = n1;
        this.j = n1;
        this.h.a0();
    }

    public final iy2 g(xg3 xg3Var) {
        ye8 ye8Var = this.c;
        boolean z = false;
        xg3Var.h(ye8Var.a, 0, 4, false);
        ye8Var.N(0);
        int m = ye8Var.m();
        zv7 zv7Var = this.d;
        zv7Var.a(m);
        long j = xg3Var.c;
        long j2 = xg3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new iy2(j, j2, zv7Var.f, zv7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        nha nhaVar = this.s;
        if ((nhaVar instanceof iy2) && ((hy2) nhaVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                iy2 iy2Var = (iy2) this.s;
                this.s = new iy2(this.q, iy2Var.b, iy2Var.e, iy2Var.c, iy2Var.g, false, iy2Var.i);
                vf4 vf4Var = this.h;
                vf4Var.getClass();
                vf4Var.A1(this.s);
                vmc vmcVar = this.i;
                vmcVar.getClass();
                vmcVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.xg3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.i(xg3):boolean");
    }

    public final boolean j(xg3 xg3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        fy5 fy5Var;
        xg3Var.f = 0;
        if (xg3Var.d == 0) {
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
                fy5Var = w;
            } else if (z3) {
                fy5Var = hy5.c;
            } else {
                fy5Var = null;
            }
            qt7 P0 = this.f.P0(xg3Var, fy5Var, 131072);
            this.l = P0;
            if (P0 != null) {
                this.e.b(P0);
            }
            i = (int) xg3Var.m();
            if (!z) {
                xg3Var.i(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(xg3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                ye8 ye8Var = this.c;
                ye8Var.N(0);
                int m = ye8Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = s3e.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        xg3Var.f = 0;
                        xg3Var.a(i + i6, false);
                    } else {
                        xg3Var.i(1, false);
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
                    xg3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            xg3Var.i(i + i5, false);
        } else {
            xg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public jv7(int i) {
        this(i, -9223372036854775807L);
    }
}
