package defpackage;

import java.io.EOFException;
import java.util.List;
public final class qn7 implements ma4 {
    public static final w47 w = new w47((byte) 26);
    public final int a;
    public final long b;
    public final z58 c;
    public final co7 d;
    public final fy4 e;
    public final cv4 f;
    public final zq3 g;
    public oa4 h;
    public jac i;
    public jac j;
    public int k;
    public xl7 l;
    public xl7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public b7a s;
    public boolean t;
    public boolean u;
    public long v;

    public qn7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new z58(10);
        this.d = new Object();
        this.e = new fy4();
        this.n = -9223372036854775807L;
        this.f = new cv4((byte) 6);
        zq3 zq3Var = new zq3();
        this.g = zq3Var;
        this.j = zq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.na4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        return j((md3) na4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        b7a b7aVar = this.s;
        if (b7aVar instanceof zu5) {
            qd qdVar = ((zu5) b7aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.h = oa4Var;
        jac m0 = oa4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.A();
    }

    public final qv2 g(md3 md3Var) {
        z58 z58Var = this.c;
        boolean z = false;
        md3Var.d(z58Var.a, 0, 4, false);
        z58Var.N(0);
        int m = z58Var.m();
        co7 co7Var = this.d;
        co7Var.a(m);
        long j = md3Var.c;
        long j2 = md3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new qv2(j, j2, co7Var.f, co7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        b7a b7aVar = this.s;
        if ((b7aVar instanceof qv2) && ((pv2) b7aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                qv2 qv2Var = (qv2) this.s;
                this.s = new qv2(this.q, qv2Var.b, qv2Var.e, qv2Var.c, qv2Var.g, false, qv2Var.i);
                oa4 oa4Var = this.h;
                oa4Var.getClass();
                oa4Var.x0(this.s);
                jac jacVar = this.i;
                jacVar.getClass();
                jacVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.md3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn7.i(md3):boolean");
    }

    public final boolean j(md3 md3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        hr5 hr5Var;
        md3Var.f = 0;
        if (md3Var.d == 0) {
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
                hr5Var = w;
            } else if (z3) {
                hr5Var = jr5.c;
            } else {
                hr5Var = null;
            }
            xl7 e0 = this.f.e0(md3Var, hr5Var, 131072);
            this.l = e0;
            if (e0 != null) {
                this.e.b(e0);
            }
            i = (int) md3Var.f();
            if (!z) {
                md3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(md3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                z58 z58Var = this.c;
                z58Var.N(0);
                int m = z58Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = vod.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        md3Var.f = 0;
                        md3Var.a(i + i6, false);
                    } else {
                        md3Var.l(1, false);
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
                    md3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            md3Var.l(i + i5, false);
        } else {
            md3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public qn7(int i) {
        this(i, -9223372036854775807L);
    }
}
