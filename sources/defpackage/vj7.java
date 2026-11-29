package defpackage;

import java.io.EOFException;
import java.util.List;
public final class vj7 implements h94 {
    public static final c17 w = new c17((byte) 22);
    public final int a;
    public final long b;
    public final n08 c;
    public final hk7 d;
    public final vv4 e;
    public final a54 f;
    public final wp3 g;
    public j94 h;
    public y4c i;
    public y4c j;
    public int k;
    public yh7 l;
    public yh7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public x1a s;
    public boolean t;
    public boolean u;
    public long v;

    public vj7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new n08(10);
        this.d = new Object();
        this.e = new vv4();
        this.n = -9223372036854775807L;
        this.f = new a54((byte) 10);
        wp3 wp3Var = new wp3();
        this.g = wp3Var;
        this.j = wp3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.i94 r50, defpackage.v21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj7.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        return j((kc3) i94Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        x1a x1aVar = this.s;
        if (x1aVar instanceof hr5) {
            ee eeVar = ((hr5) x1aVar).d.b;
            int i = eeVar.b;
            if (i == 0 || j2 - eeVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.h = j94Var;
        y4c e0 = j94Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final pu2 g(kc3 kc3Var) {
        n08 n08Var = this.c;
        boolean z = false;
        kc3Var.d(n08Var.a, 0, 4, false);
        n08Var.N(0);
        int m = n08Var.m();
        hk7 hk7Var = this.d;
        hk7Var.a(m);
        long j = kc3Var.c;
        long j2 = kc3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new pu2(j, j2, hk7Var.f, hk7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        x1a x1aVar = this.s;
        if ((x1aVar instanceof pu2) && ((ou2) x1aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                pu2 pu2Var = (pu2) this.s;
                this.s = new pu2(this.q, pu2Var.b, pu2Var.e, pu2Var.c, pu2Var.g, false, pu2Var.i);
                j94 j94Var = this.h;
                j94Var.getClass();
                j94Var.m0(this.s);
                y4c y4cVar = this.i;
                y4cVar.getClass();
                y4cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.kc3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj7.i(kc3):boolean");
    }

    public final boolean j(kc3 kc3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        nn5 nn5Var;
        kc3Var.f = 0;
        if (kc3Var.d == 0) {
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
                nn5Var = w;
            } else if (z3) {
                nn5Var = pn5.c;
            } else {
                nn5Var = null;
            }
            yh7 U = this.f.U(kc3Var, nn5Var, 131072);
            this.l = U;
            if (U != null) {
                this.e.b(U);
            }
            i = (int) kc3Var.e();
            if (!z) {
                kc3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(kc3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                n08 n08Var = this.c;
                n08Var.N(0);
                int m = n08Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = yid.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        kc3Var.f = 0;
                        kc3Var.a(i + i6, false);
                    } else {
                        kc3Var.m(1, false);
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
                    kc3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            kc3Var.m(i + i5, false);
        } else {
            kc3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public vj7(int i) {
        this(i, -9223372036854775807L);
    }
}
