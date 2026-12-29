package defpackage;

import java.io.EOFException;
import java.util.List;
public final class hp7 implements xb4 {
    public static final dn7 w = new dn7((byte) 1);
    public final int a;
    public final long b;
    public final r88 c;
    public final wp7 d;
    public final wz4 e;
    public final cf3 f;
    public final fs3 g;
    public zb4 h;
    public e0f i;
    public e0f j;
    public int k;
    public on7 l;
    public on7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public g9a s;
    public boolean t;
    public boolean u;
    public long v;

    public hp7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r88(10);
        this.d = new Object();
        this.e = new wz4();
        this.n = -9223372036854775807L;
        this.f = new cf3((byte) 13);
        fs3 fs3Var = new fs3();
        this.g = fs3Var;
        this.j = fs3Var;
        this.q = -1L;
    }

    @Override
    public final int b(defpackage.yb4 r50, defpackage.p31 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp7.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        return j((td3) yb4Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        g9a g9aVar = this.s;
        if (g9aVar instanceof ew5) {
            ne neVar = ((ew5) g9aVar).d.b;
            int i = neVar.b;
            if (i == 0 || j2 - neVar.H(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.h = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 1);
        this.i = Z0;
        this.j = Z0;
        this.h.z0();
    }

    public final jv2 g(td3 td3Var) {
        r88 r88Var = this.c;
        boolean z = false;
        td3Var.i(r88Var.a, 0, 4, false);
        r88Var.N(0);
        int m = r88Var.m();
        wp7 wp7Var = this.d;
        wp7Var.a(m);
        long j = td3Var.c;
        long j2 = td3Var.d;
        if ((this.a & 2) != 0) {
            z = true;
        }
        return new jv2(j, j2, wp7Var.f, wp7Var.c, z, true, -9223372036854775807L);
    }

    public final void h() {
        g9a g9aVar = this.s;
        if ((g9aVar instanceof jv2) && ((iv2) g9aVar).d()) {
            long j = this.q;
            if (j != -1 && j != this.s.a()) {
                jv2 jv2Var = (jv2) this.s;
                this.s = new jv2(this.q, jv2Var.b, jv2Var.e, jv2Var.c, jv2Var.g, false, jv2Var.i);
                zb4 zb4Var = this.h;
                zb4Var.getClass();
                zb4Var.h1(this.s);
                e0f e0fVar = this.i;
                e0fVar.getClass();
                e0fVar.d(this.s.h());
            }
        }
    }

    public final boolean i(defpackage.td3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp7.i(td3):boolean");
    }

    public final boolean j(td3 td3Var, boolean z) {
        int i;
        int i2;
        int a;
        boolean z2;
        boolean z3;
        js5 js5Var;
        td3Var.f = 0;
        if (td3Var.d == 0) {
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
                js5Var = w;
            } else if (z3) {
                js5Var = ls5.c;
            } else {
                js5Var = null;
            }
            on7 u = this.f.u(td3Var, js5Var, 131072);
            this.l = u;
            if (u != null) {
                this.e.b(u);
            }
            i = (int) td3Var.l();
            if (!z) {
                td3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (i(td3Var)) {
                if (i4 <= 0) {
                    h();
                    throw new EOFException();
                }
            } else {
                r88 r88Var = this.c;
                r88Var.N(0);
                int m = r88Var.m();
                if ((i2 != 0 && ((-128000) & m) != (i2 & (-128000))) || (a = chg.a(m)) == -1) {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        td3Var.f = 0;
                        td3Var.a(i + i6, false);
                    } else {
                        td3Var.h(1, false);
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
                    td3Var.a(a - 4, false);
                }
            }
        }
        if (z) {
            td3Var.h(i + i5, false);
        } else {
            td3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }

    public hp7(int i) {
        this(i, -9223372036854775807L);
    }
}
