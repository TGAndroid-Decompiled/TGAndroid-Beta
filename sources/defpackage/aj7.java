package defpackage;

import java.io.EOFException;
import java.util.List;
public final class aj7 implements n84 {
    public static final l07 w = new l07((byte) 17);
    public final int a;
    public final long b;
    public final b08 c;
    public final mj7 d;
    public final av4 e;
    public final jj3 f;
    public final zo3 g;
    public p84 h;
    public o4c i;
    public o4c j;
    public int k;
    public ch7 l;
    public ch7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public p1a s;
    public boolean t;
    public boolean u;
    public long v;

    public aj7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new b08(10);
        this.d = new Object();
        this.e = new av4();
        this.n = -9223372036854775807L;
        this.f = new jj3((byte) 12);
        zo3 zo3Var = new zo3();
        this.g = zo3Var;
        this.j = zo3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.o84 r50, defpackage.w11 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj7.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
        return j((lb3) o84Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        p1a p1aVar = this.s;
        if (p1aVar instanceof lq5) {
            dd ddVar = ((lq5) p1aVar).d.b;
            int i = ddVar.b;
            if (i == 0 || j2 - ddVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.h = p84Var;
        o4c e0 = p84Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.D();
    }

    public final tt2 g(lb3 lb3Var) {
        b08 b08Var = this.c;
        boolean z = false;
        lb3Var.d(b08Var.a, 0, 4, false);
        b08Var.N(0);
        int m = b08Var.m();
        mj7 mj7Var = this.d;
        mj7Var.a(m);
        long j = lb3Var.c;
        long j2 = lb3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new tt2(j, j2, mj7Var.f, mj7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        p1a p1aVar = this.s;
        if ((p1aVar instanceof tt2) && ((st2) p1aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                tt2 tt2Var = (tt2) this.s;
                this.s = new tt2(this.q, tt2Var.b, tt2Var.e, tt2Var.c, tt2Var.g, false, tt2Var.i);
                p84 p84Var = this.h;
                p84Var.getClass();
                p84Var.m0(this.s);
                o4c o4cVar = this.i;
                o4cVar.getClass();
                o4cVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.lb3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj7.i(lb3):boolean");
    }

    public final boolean j(lb3 lb3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        sm5 sm5Var;
        lb3Var.f = 0;
        if (lb3Var.d == 0) {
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
                sm5Var = w;
            } else if (z3) {
                sm5Var = um5.c;
            } else {
                sm5Var = null;
            }
            ch7 c0 = this.f.c0(lb3Var, sm5Var, 131072);
            this.l = c0;
            if (c0 != null) {
                this.e.b(c0);
            }
            i = (int) lb3Var.e();
            if (!z) {
                lb3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(lb3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                b08 b08Var = this.c;
                b08Var.N(0);
                int m = b08Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = kid.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        lb3Var.f = 0;
                        lb3Var.a(i + i6, false);
                    } else {
                        lb3Var.m(1, false);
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
                    lb3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            lb3Var.m(i + i5, false);
        } else {
            lb3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public aj7(int i) {
        this(i, -9223372036854775807L);
    }
}
