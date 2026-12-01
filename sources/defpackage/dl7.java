package defpackage;

import java.io.EOFException;
import java.util.List;
public final class dl7 implements l94 {
    public static final i27 w = new i27((byte) 27);
    public final int a;
    public final long b;
    public final m28 c;
    public final pl7 d;
    public final sw4 e;
    public final fo3 f;
    public final wp3 g;
    public n94 h;
    public a7c i;
    public a7c j;
    public int k;
    public gj7 l;
    public gj7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public y3a s;
    public boolean t;
    public boolean u;
    public long v;

    public dl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new m28(10);
        this.d = new Object();
        this.e = new sw4();
        this.n = -9223372036854775807L;
        this.f = new fo3((byte) 11);
        wp3 wp3Var = new wp3();
        this.g = wp3Var;
        this.j = wp3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.m94 r50, defpackage.h21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl7.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        return j((ic3) m94Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        y3a y3aVar = this.s;
        if (y3aVar instanceof ms5) {
            dd ddVar = ((ms5) y3aVar).d.b;
            int i = ddVar.b;
            if (i == 0 || j2 - ddVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.h = n94Var;
        a7c c0 = n94Var.c0(0, 1);
        this.i = c0;
        this.j = c0;
        this.h.B();
    }

    public final nu2 g(ic3 ic3Var) {
        m28 m28Var = this.c;
        boolean z = false;
        ic3Var.d(m28Var.a, 0, 4, false);
        m28Var.N(0);
        int m = m28Var.m();
        pl7 pl7Var = this.d;
        pl7Var.a(m);
        long j = ic3Var.c;
        long j2 = ic3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new nu2(j, j2, pl7Var.f, pl7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        y3a y3aVar = this.s;
        if ((y3aVar instanceof nu2) && ((mu2) y3aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                nu2 nu2Var = (nu2) this.s;
                this.s = new nu2(this.q, nu2Var.b, nu2Var.e, nu2Var.c, nu2Var.g, false, nu2Var.i);
                n94 n94Var = this.h;
                n94Var.getClass();
                n94Var.f0(this.s);
                a7c a7cVar = this.i;
                a7cVar.getClass();
                a7cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.ic3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl7.i(ic3):boolean");
    }

    public final boolean j(ic3 ic3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        uo5 uo5Var;
        ic3Var.f = 0;
        if (ic3Var.d == 0) {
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
                uo5Var = w;
            } else if (z3) {
                uo5Var = wo5.c;
            } else {
                uo5Var = null;
            }
            gj7 P = this.f.P(ic3Var, uo5Var, 131072);
            this.l = P;
            if (P != null) {
                this.e.b(P);
            }
            i = (int) ic3Var.e();
            if (!z) {
                ic3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(ic3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                m28 m28Var = this.c;
                m28Var.N(0);
                int m = m28Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = hld.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        ic3Var.f = 0;
                        ic3Var.a(i + i6, false);
                    } else {
                        ic3Var.l(1, false);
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
                    ic3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            ic3Var.l(i + i5, false);
        } else {
            ic3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public dl7(int i) {
        this(i, -9223372036854775807L);
    }
}
