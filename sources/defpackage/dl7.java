package defpackage;

import java.io.EOFException;
import java.util.List;
public final class dl7 implements k94 {
    public static final h27 w = new h27((byte) 27);
    public final int a;
    public final long b;
    public final n28 c;
    public final pl7 d;
    public final rw4 e;
    public final eo3 f;
    public final vp3 g;
    public m94 h;
    public c7c i;
    public c7c j;
    public int k;
    public gj7 l;
    public gj7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public z3a s;
    public boolean t;
    public boolean u;
    public long v;

    public dl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new n28(10);
        this.d = new Object();
        this.e = new rw4();
        this.n = -9223372036854775807L;
        this.f = new eo3((byte) 11);
        vp3 vp3Var = new vp3();
        this.g = vp3Var;
        this.j = vp3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.l94 r50, defpackage.h21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl7.b(l94, h21):int");
    }

    @Override
    public final boolean c(l94 l94Var) {
        return j((ic3) l94Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        z3a z3aVar = this.s;
        if (z3aVar instanceof ls5) {
            dd ddVar = ((ls5) z3aVar).d.b;
            int i = ddVar.b;
            if (i == 0 || j2 - ddVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.h = m94Var;
        c7c c0 = m94Var.c0(0, 1);
        this.i = c0;
        this.j = c0;
        this.h.B();
    }

    public final nu2 g(ic3 ic3Var) {
        n28 n28Var = this.c;
        boolean z = false;
        ic3Var.d(n28Var.a, 0, 4, false);
        n28Var.N(0);
        int m = n28Var.m();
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
        z3a z3aVar = this.s;
        if ((z3aVar instanceof nu2) && ((mu2) z3aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                nu2 nu2Var = (nu2) this.s;
                this.s = new nu2(this.q, nu2Var.b, nu2Var.e, nu2Var.c, nu2Var.g, false, nu2Var.i);
                m94 m94Var = this.h;
                m94Var.getClass();
                m94Var.f0(this.s);
                c7c c7cVar = this.i;
                c7cVar.getClass();
                c7cVar.d(this.s.h());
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
        to5 to5Var;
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
                to5Var = w;
            } else if (z3) {
                to5Var = vo5.c;
            } else {
                to5Var = null;
            }
            gj7 P = this.f.P(ic3Var, to5Var, 131072);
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
                n28 n28Var = this.c;
                n28Var.N(0);
                int m = n28Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = ild.a(m)) == -1) {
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
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public dl7(int i) {
        this(i, -9223372036854775807L);
    }
}
