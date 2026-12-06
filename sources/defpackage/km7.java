package defpackage;

import java.io.EOFException;
import java.util.List;
public final class km7 implements ia4 {
    public static final s37 w = new s37((byte) 26);
    public final int a;
    public final long b;
    public final r48 c;
    public final wm7 d;
    public final by4 e;
    public final pm4 f;
    public final wq3 g;
    public ka4 h;
    public p9c i;
    public p9c j;
    public int k;
    public rk7 l;
    public rk7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public h6a s;
    public boolean t;
    public boolean u;
    public long v;

    public km7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r48(10);
        this.d = new Object();
        this.e = new by4();
        this.n = -9223372036854775807L;
        this.f = new pm4((byte) 7);
        wq3 wq3Var = new wq3();
        this.g = wq3Var;
        this.j = wq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.ja4 r50, defpackage.z21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km7.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        return j((hd3) ja4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        h6a h6aVar = this.s;
        if (h6aVar instanceof vt5) {
            rd rdVar = ((vt5) h6aVar).d.b;
            int i = rdVar.b;
            if (i == 0 || j2 - rdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.h = ka4Var;
        p9c a0 = ka4Var.a0(0, 1);
        this.i = a0;
        this.j = a0;
        this.h.B();
    }

    public final kv2 g(hd3 hd3Var) {
        r48 r48Var = this.c;
        boolean z = false;
        hd3Var.d(r48Var.a, 0, 4, false);
        r48Var.N(0);
        int m = r48Var.m();
        wm7 wm7Var = this.d;
        wm7Var.a(m);
        long j = hd3Var.c;
        long j2 = hd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new kv2(j, j2, wm7Var.f, wm7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        h6a h6aVar = this.s;
        if ((h6aVar instanceof kv2) && ((jv2) h6aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                kv2 kv2Var = (kv2) this.s;
                this.s = new kv2(this.q, kv2Var.b, kv2Var.e, kv2Var.c, kv2Var.g, false, kv2Var.i);
                ka4 ka4Var = this.h;
                ka4Var.getClass();
                ka4Var.l0(this.s);
                p9c p9cVar = this.i;
                p9cVar.getClass();
                p9cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.hd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km7.i(hd3):boolean");
    }

    public final boolean j(hd3 hd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        dq5 dq5Var;
        hd3Var.f = 0;
        if (hd3Var.d == 0) {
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
                dq5Var = w;
            } else if (z3) {
                dq5Var = fq5.c;
            } else {
                dq5Var = null;
            }
            rk7 Z = this.f.Z(hd3Var, dq5Var, 131072);
            this.l = Z;
            if (Z != null) {
                this.e.b(Z);
            }
            i = (int) hd3Var.f();
            if (!z) {
                hd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(hd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                r48 r48Var = this.c;
                r48Var.N(0);
                int m = r48Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = cod.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        hd3Var.f = 0;
                        hd3Var.a(i + i6, false);
                    } else {
                        hd3Var.l(1, false);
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
                    hd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            hd3Var.l(i + i5, false);
        } else {
            hd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public km7(int i) {
        this(i, -9223372036854775807L);
    }
}
