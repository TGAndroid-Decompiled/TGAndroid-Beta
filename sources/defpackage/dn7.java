package defpackage;

import java.io.EOFException;
import java.util.List;
public final class dn7 implements la4 {
    public static final k47 w = new k47((byte) 26);
    public final int a;
    public final long b;
    public final o58 c;
    public final pn7 d;
    public final dy4 e;
    public final av4 f;
    public final yq3 g;
    public na4 h;
    public dac i;
    public dac j;
    public int k;
    public kl7 l;
    public kl7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public v6a s;
    public boolean t;
    public boolean u;
    public long v;

    public dn7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new o58(10);
        this.d = new Object();
        this.e = new dy4();
        this.n = -9223372036854775807L;
        this.f = new av4((byte) 6);
        yq3 yq3Var = new yq3();
        this.g = yq3Var;
        this.j = yq3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.ma4 r50, defpackage.e31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn7.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        return j((kd3) ma4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        v6a v6aVar = this.s;
        if (v6aVar instanceof yu5) {
            pd pdVar = ((yu5) v6aVar).d.b;
            int i = pdVar.b;
            if (i == 0 || j2 - pdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.h = na4Var;
        dac o0 = na4Var.o0(0, 1);
        this.i = o0;
        this.j = o0;
        this.h.B();
    }

    public final ov2 g(kd3 kd3Var) {
        o58 o58Var = this.c;
        boolean z = false;
        kd3Var.d(o58Var.a, 0, 4, false);
        o58Var.N(0);
        int m = o58Var.m();
        pn7 pn7Var = this.d;
        pn7Var.a(m);
        long j = kd3Var.c;
        long j2 = kd3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new ov2(j, j2, pn7Var.f, pn7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        v6a v6aVar = this.s;
        if ((v6aVar instanceof ov2) && ((nv2) v6aVar).c()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                ov2 ov2Var = (ov2) this.s;
                this.s = new ov2(this.q, ov2Var.b, ov2Var.e, ov2Var.c, ov2Var.g, false, ov2Var.i);
                na4 na4Var = this.h;
                na4Var.getClass();
                na4Var.Q0(this.s);
                dac dacVar = this.i;
                dacVar.getClass();
                dacVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.kd3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn7.i(kd3):boolean");
    }

    public final boolean j(kd3 kd3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        gr5 gr5Var;
        kd3Var.f = 0;
        if (kd3Var.d == 0) {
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
                gr5Var = w;
            } else if (z3) {
                gr5Var = ir5.c;
            } else {
                gr5Var = null;
            }
            kl7 Y = this.f.Y(kd3Var, gr5Var, 131072);
            this.l = Y;
            if (Y != null) {
                this.e.b(Y);
            }
            i = (int) kd3Var.f();
            if (!z) {
                kd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(kd3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                o58 o58Var = this.c;
                o58Var.N(0);
                int m = o58Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = ood.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        kd3Var.f = 0;
                        kd3Var.a(i + i6, false);
                    } else {
                        kd3Var.l(1, false);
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
                    kd3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            kd3Var.l(i + i5, false);
        } else {
            kd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public dn7(int i) {
        this(i, -9223372036854775807L);
    }
}
