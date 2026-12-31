package defpackage;

import java.io.EOFException;
import java.util.List;
public final class bl7 implements w94 {
    public static final xi7 w = new xi7((byte) 1);
    public final int a;
    public final long b;
    public final h48 c;
    public final ql7 d;
    public final gx4 e;
    public final lh3 f;
    public final pq3 g;
    public y94 h;
    public m8f i;
    public m8f j;
    public int k;
    public ij7 l;
    public ij7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public f3a s;
    public boolean t;
    public boolean u;
    public long v;

    public bl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new h48(10);
        this.d = new Object();
        this.e = new gx4();
        this.n = -9223372036854775807L;
        this.f = new lh3((byte) 12);
        pq3 pq3Var = new pq3();
        this.g = pq3Var;
        this.j = pq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.x94 r50, defpackage.d31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl7.b(x94, d31):int");
    }

    @Override
    public final boolean c(x94 x94Var) {
        return j((ec3) x94Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        f3a f3aVar = this.s;
        if (f3aVar instanceof us5) {
            pe peVar = ((us5) f3aVar).d.b;
            int i = peVar.b;
            if (i == 0 || j2 - peVar.G(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.h = y94Var;
        m8f D1 = y94Var.D1(0, 1);
        this.i = D1;
        this.j = D1;
        this.h.O0();
    }

    public final ut2 g(ec3 ec3Var) {
        h48 h48Var = this.c;
        boolean z = false;
        ec3Var.f(h48Var.a, 0, 4, false);
        h48Var.N(0);
        int m = h48Var.m();
        ql7 ql7Var = this.d;
        ql7Var.a(m);
        long j = ec3Var.c;
        long j2 = ec3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new ut2(j, j2, ql7Var.f, ql7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        f3a f3aVar = this.s;
        if ((f3aVar instanceof ut2) && ((tt2) f3aVar).d()) {
            long j = this.q;
            if (j != -1 && j != this.s.b()) {
                ut2 ut2Var = (ut2) this.s;
                this.s = new ut2(this.q, ut2Var.b, ut2Var.e, ut2Var.c, ut2Var.g, false, ut2Var.i);
                y94 y94Var = this.h;
                y94Var.getClass();
                y94Var.S1(this.s);
                m8f m8fVar = this.i;
                m8fVar.getClass();
                m8fVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.ec3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl7.i(ec3):boolean");
    }

    public final boolean j(ec3 ec3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        cp5 cp5Var;
        ec3Var.f = 0;
        if (ec3Var.d == 0) {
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
                cp5Var = w;
            } else if (z3) {
                cp5Var = ep5.c;
            } else {
                cp5Var = null;
            }
            ij7 E0 = this.f.E0(ec3Var, cp5Var, 131072);
            this.l = E0;
            if (E0 != null) {
                this.e.b(E0);
            }
            i = (int) ec3Var.i();
            if (!z) {
                ec3Var.j(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(ec3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                h48 h48Var = this.c;
                h48Var.N(0);
                int m = h48Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = tog.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        ec3Var.f = 0;
                        ec3Var.a(i + i6, false);
                    } else {
                        ec3Var.j(1, false);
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
                    ec3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            ec3Var.j(i + i5, false);
        } else {
            ec3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final w94 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public bl7(int i) {
        this(i, -9223372036854775807L);
    }
}
