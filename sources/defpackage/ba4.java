package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
public final class ba4 implements Handler.Callback, c07, dpc {
    public static final long x0 = pmc.i0(10000);
    public final ArrayList E;
    public final arb F;
    public final i94 G;
    public final g07 H;
    public final n67 I;
    public final ye3 J;
    public final short K;
    public final dp8 L;
    public final boolean M;
    public final zc3 N;
    public final crb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public z7a S;
    public d4a T;
    public boolean U;
    public boolean V;
    public aa4 W;
    public int X;
    public io8 Y;
    public y94 Z;
    public final rj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final lcc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final crb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public aa4 m0;
    public final awf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public d94 r0;
    public final i2c s;
    public long s0;
    public f94 t0;
    public long u0;
    public boolean v0;
    public final g2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    public ba4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, lcc lccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, z7a z7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, arb arbVar, i94 i94Var, dp8 dp8Var, final dpc dpcVar, boolean z3) {
        f94 f94Var = f94.a;
        this.u0 = -9223372036854775807L;
        this.G = i94Var;
        this.d = hg3Var;
        this.e = lccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = z7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = arbVar;
        this.L = dp8Var;
        this.t0 = f94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = d4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        f2c f2cVar = j2c.a;
        io8 k = io8.k(lccVar);
        this.Y = k;
        this.Z = new y94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new rj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = dp8Var;
            ei0Var.h = arbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = dp8Var;
                ei0Var3.h = arbVar;
                z4 = true;
            }
            this.a[i2] = new rj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, arbVar);
        this.E = new ArrayList();
        this.s = new i2c();
        this.w = new g2c();
        m7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        crb a = arbVar.a(looper, null);
        this.O = a;
        this.H = new g07(zc3Var, a, new hx3(this, (byte) 15), ei0VarArr.length);
        this.I = new n67(this, zc3Var, a, dp8Var, gd3Var);
        awf awfVar = new awf((byte) 2);
        this.n = awfVar;
        Looper p = awfVar.p();
        this.r = p;
        crb a2 = arbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new dpc() {
            @Override
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                dpcVar.b(j2, j3, is4Var, mediaFormat);
                ba4.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new u94(this)).b();
    }

    public static Pair S(j2c j2cVar, aa4 aa4Var, boolean z, int i, boolean z2, i2c i2cVar, g2c g2cVar) {
        j2c j2cVar2;
        int T;
        j2c j2cVar3 = aa4Var.a;
        if (!j2cVar.p()) {
            if (j2cVar3.p()) {
                j2cVar2 = j2cVar;
            } else {
                j2cVar2 = j2cVar3;
            }
            try {
                Pair i2 = j2cVar2.i(i2cVar, g2cVar, aa4Var.b, aa4Var.c);
                if (!j2cVar.equals(j2cVar2)) {
                    if (j2cVar.b(i2.first) != -1) {
                        if (j2cVar2.g(i2.first, g2cVar).f && j2cVar2.m(g2cVar.c, i2cVar, 0L).m == j2cVar2.b(i2.first)) {
                            return j2cVar.i(i2cVar, g2cVar, j2cVar.g(i2.first, g2cVar).c, aa4Var.c);
                        }
                    } else if (z && (T = T(i2cVar, g2cVar, i, z2, i2.first, j2cVar2, j2cVar)) != -1) {
                        return j2cVar.i(i2cVar, g2cVar, T, -9223372036854775807L);
                    } else {
                        return null;
                    }
                }
                return i2;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return null;
    }

    public static int T(i2c i2cVar, g2c g2cVar, int i, boolean z, Object obj, j2c j2cVar, j2c j2cVar2) {
        i2c i2cVar2 = i2cVar;
        j2c j2cVar3 = j2cVar;
        Object obj2 = j2cVar3.m(j2cVar3.g(obj, g2cVar).c, i2cVar, 0L).a;
        for (int i2 = 0; i2 < j2cVar2.o(); i2++) {
            if (j2cVar2.m(i2, i2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = j2cVar3.b(obj);
        int h = j2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            j2c j2cVar4 = j2cVar3;
            int d = j2cVar4.d(b, g2cVar, i2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = j2cVar2.b(j2cVar4.l(d));
            i4++;
            j2cVar3 = j2cVar4;
            b = d;
            i2cVar2 = i2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return j2cVar2.f(i3, g2cVar, false).c;
    }

    public static boolean y(e07 e07Var) {
        y1a[] y1aVarArr;
        long g;
        if (e07Var != null) {
            try {
                cs6 cs6Var = e07Var.a;
                if (!e07Var.e) {
                    cs6Var.k();
                } else {
                    for (y1a y1aVar : e07Var.c) {
                        if (y1aVar != null) {
                            y1aVar.b();
                        }
                    }
                }
                if (!e07Var.e) {
                    g = 0;
                } else {
                    g = cs6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a67 a67Var) {
        g07 g07Var = this.H;
        e07 e07Var = g07Var.k[i];
        if (e07Var != null && e07Var.g.a.equals(a67Var)) {
            return this.a[i].h(g07Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        da4[] da4VarArr;
        if (z && i != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.U;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            if (z3) {
                i2 = 4;
            } else {
                i2 = 0;
            }
        }
        io8 io8Var = this.Y;
        if (io8Var.l != z2 || io8Var.n != i2 || io8Var.m != i3) {
            this.Y = io8Var.e(i3, i2, z2);
            D0(false, false);
            g07 g07Var = this.H;
            for (e07 e07Var = g07Var.i; e07Var != null; e07Var = e07Var.m) {
                for (da4 da4Var : (da4[]) e07Var.o.d) {
                    if (da4Var != null) {
                        da4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                io8 io8Var2 = this.Y;
                if (io8Var2.p) {
                    this.Y = io8Var2.i(false);
                }
                g07Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            crb crbVar = this.h;
            if (i4 == 3) {
                bf3 bf3Var = this.y;
                bf3Var.b = true;
                ((gh2) bf3Var.c).c();
                u0();
                crbVar.h(2);
            } else if (i4 == 2) {
                crbVar.h(2);
            }
        }
    }

    public final boolean B() {
        e07 e07Var = this.H.i;
        long j = e07Var.g.e;
        if (e07Var.e) {
            if (j == -9223372036854775807L || this.Y.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B0() {
        long j;
        long j2;
        long max;
        long j3;
        float f;
        long j4;
        e07 e07Var = this.H.i;
        if (e07Var != null) {
            if (e07Var.e) {
                j = e07Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!e07Var.g()) {
                    this.H.s(e07Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    io8 io8Var = this.Y;
                    this.Y = x(io8Var.b, j, io8Var.c, j, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) bf3Var.e).n == 2) && (((ei0) bf3Var.e).o() || (!z && !((ei0) bf3Var.e).m())))) {
                    at6 at6Var = (at6) bf3Var.f;
                    at6Var.getClass();
                    long f2 = at6Var.f();
                    if (bf3Var.a) {
                        if (f2 < gh2Var.f()) {
                            if (gh2Var.c) {
                                gh2Var.a(gh2Var.f());
                                gh2Var.c = false;
                            }
                        } else {
                            bf3Var.a = false;
                            if (bf3Var.b) {
                                gh2Var.c();
                            }
                        }
                    }
                    gh2Var.a(f2);
                    jo8 e = at6Var.e();
                    if (!e.equals((jo8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((ba4) bf3Var.d).h.c(16, e).b();
                    }
                } else {
                    bf3Var.a = true;
                    if (bf3Var.b) {
                        gh2Var.c();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j5 = f3 - e07Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    io8 io8Var2 = this.Y;
                    io8Var2.a.b(io8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        pfc.e();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        pfc.e();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    io8 io8Var3 = this.Y;
                    this.Y = x(io8Var3.b, j5, io8Var3.c, j5, z2, 6);
                } else {
                    io8 io8Var4 = this.Y;
                    io8Var4.s = j5;
                    io8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            io8 io8Var5 = this.Y;
            io8Var5.r = o(io8Var5.q);
            io8 io8Var6 = this.Y;
            if (io8Var6.l && io8Var6.e == 3 && t0(io8Var6.a, io8Var6.b)) {
                io8 io8Var7 = this.Y;
                float f4 = 1.0f;
                if (io8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(io8Var7.a, io8Var7.b.a, io8Var7.s);
                    long j7 = this.Y.r;
                    if (ye3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
                        if (ye3Var.m == -9223372036854775807L) {
                            ye3Var.m = j8;
                            ye3Var.n = 0L;
                        } else {
                            ye3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            ye3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) ye3Var.n) * 0.999f);
                        }
                        if (ye3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - ye3Var.l < 1000) {
                                f4 = ye3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        ye3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (ye3Var.n * 3) + ye3Var.m;
                        if (ye3Var.h > j9) {
                            float T = (float) pmc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, ye3Var.e, ye3Var.h - (((ye3Var.k - 1.0f) * T) + ((ye3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            ye3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = pmc.j(l - (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f), ye3Var.h, j9);
                            ye3Var.h = j4;
                            long j11 = ye3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                ye3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = l - j4;
                        if (Math.abs(j12) < ye3Var.a) {
                            ye3Var.k = 1.0f;
                        } else {
                            f4 = pmc.h((f * ((float) j12)) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        jo8 jo8Var = new jo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(jo8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long g;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            e07 e07Var = this.H.l;
            if (!e07Var.e) {
                g = 0;
            } else {
                g = e07Var.a.g();
            }
            long o = o(g);
            e07 e07Var2 = this.H.i;
            if (t0(this.Y.a, e07Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            dp8 dp8Var = this.L;
            j2c j2cVar = this.Y.a;
            a67 a67Var = e07Var.g.a;
            float f = this.y.e().a;
            boolean z4 = this.Y.l;
            yg6 yg6Var = new yg6(dp8Var, j2cVar, a67Var, o, f, this.d0, j);
            c = this.f.c(yg6Var);
            e07 e07Var3 = this.H.i;
            if (!c && e07Var3.e && o < 500000 && this.x > 0) {
                e07Var3.a.n(this.Y.s);
                c = this.f.c(yg6Var);
            }
        }
        this.f0 = c;
        if (c) {
            e07 e07Var4 = this.H.l;
            e07Var4.getClass();
            ph6 ph6Var = new ph6();
            ph6Var.a = this.n0 - e07Var4.p;
            float f2 = this.y.e().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            m7f.f(z);
            ph6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            m7f.f(z2);
            ph6Var.c = j2;
            qh6 qh6Var = new qh6(ph6Var);
            if (e07Var4.m == null) {
                z3 = true;
            }
            m7f.p(z3);
            e07Var4.a.u(qh6Var);
        }
        x0();
    }

    public final void C0(j2c j2cVar, a67 a67Var, j2c j2cVar2, a67 a67Var2, long j, boolean z) {
        Object obj;
        jo8 jo8Var;
        boolean t0 = t0(j2cVar, a67Var);
        Object obj2 = a67Var.a;
        if (!t0) {
            if (a67Var.c()) {
                jo8Var = jo8.d;
            } else {
                jo8Var = this.Y.o;
            }
            bf3 bf3Var = this.y;
            if (!bf3Var.e().equals(jo8Var)) {
                this.h.g(16);
                bf3Var.b(jo8Var);
                w(this.Y.o, jo8Var.a, false, false);
                return;
            }
            return;
        }
        g2c g2cVar = this.w;
        int i = j2cVar.g(obj2, g2cVar).c;
        i2c i2cVar = this.s;
        j2cVar.n(i, i2cVar);
        fz6 fz6Var = i2cVar.i;
        String str = pmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = pmc.T(fz6Var.a);
        ye3Var.f = pmc.T(fz6Var.b);
        ye3Var.g = pmc.T(fz6Var.c);
        float f = fz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = fz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(j2cVar, obj2, j);
            ye3Var.a();
            return;
        }
        Object obj3 = i2cVar.a;
        if (!j2cVar2.p()) {
            obj = j2cVar2.m(j2cVar2.g(a67Var2.a, g2cVar).c, i2cVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        ye3Var.d = -9223372036854775807L;
        ye3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        g07 g07Var = this.H;
        g07Var.p();
        e07 e07Var = g07Var.m;
        if (e07Var != null) {
            cs6 cs6Var = e07Var.a;
            if ((!e07Var.d || e07Var.e) && !cs6Var.d()) {
                j2c j2cVar = this.Y.a;
                if (e07Var.e) {
                    cs6Var.v();
                }
                for (ze3 ze3Var : this.f.o.values()) {
                    if (ze3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!e07Var.d) {
                    long j = e07Var.g.b;
                    e07Var.d = true;
                    cs6Var.q(this, j);
                    return;
                }
                ph6 ph6Var = new ph6();
                ph6Var.a = this.n0 - e07Var.p;
                float f = this.y.e().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                m7f.f(z);
                ph6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                m7f.f(z2);
                ph6Var.c = j2;
                qh6 qh6Var = new qh6(ph6Var);
                if (e07Var.m != null) {
                    z3 = false;
                }
                m7f.p(z3);
                cs6Var.u(qh6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.d0 = z;
        if (z && !z2) {
            this.F.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = -9223372036854775807L;
        }
        this.e0 = j;
    }

    public final void E(int i) {
        boolean z;
        boolean z2;
        y94 y94Var = this.Z;
        io8 io8Var = this.Y;
        boolean z3 = y94Var.a;
        if (y94Var.b != io8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        y94Var.a = z4;
        y94Var.b = io8Var;
        if (z4) {
            if (!io8Var.a.p()) {
                io8 io8Var2 = this.Y;
                if (io8Var2.a.b(io8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                io8 io8Var3 = this.Y;
                m7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", io8Var3.b.a, io8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            y94 y94Var2 = this.Z;
            r94 r94Var = this.G.b;
            r94Var.j.e(new a34(r94Var, y94Var2, (byte) 7));
            this.Z = new y94(this.Y);
        }
    }

    public final void F(int i) {
        rj9 rj9Var = this.a[i];
        try {
            e07 e07Var = this.H.i;
            e07Var.getClass();
            ei0 d = rj9Var.d(e07Var);
            d.getClass();
            y1a y1aVar = d.r;
            y1aVar.getClass();
            y1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = rj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            lcc lccVar = this.H.i.o;
            lqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((da4[]) lccVar.d)[i].n())), e);
            lcc lccVar2 = new lcc((qj9[]) ((qj9[]) lccVar.c).clone(), (da4[]) ((da4[]) lccVar.d).clone(), (ncc) lccVar.e, (ry4) lccVar.f);
            ((qj9[]) lccVar2.c)[i] = null;
            ((da4[]) lccVar2.d)[i] = null;
            h(i);
            e07 e07Var2 = this.H.i;
            e07Var2.a(lccVar2, this.Y.s, false, new boolean[e07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new s94(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(x94 x94Var) {
        boolean z;
        j2c b;
        this.Z.a(1);
        int i = x94Var.a;
        int i2 = x94Var.b;
        int i3 = x94Var.c;
        aua auaVar = x94Var.d;
        n67 n67Var = this.I;
        ArrayList arrayList = n67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        n67Var.k = auaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m67) arrayList.get(min)).d;
            pmc.S(i, i2, i3, arrayList);
            while (min <= max) {
                m67 m67Var = (m67) arrayList.get(min);
                m67Var.d = i4;
                i4 += m67Var.a.o.e.o();
                min++;
            }
            b = n67Var.b();
        } else {
            b = n67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        long id = Thread.currentThread().getId();
        long j = af3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        m7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        af3Var.p = id;
        dp8 dp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
        if (ze3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(dp8Var, obj);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var2 = (ze3) concurrentHashMap.get(dp8Var);
        ze3Var2.getClass();
        Integer num = (Integer) af3Var.n.get(dp8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ze3Var2.c = i;
        ze3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        io8 io8Var = this.Y;
        boolean z2 = io8Var.l;
        A0(this.Q.c(io8Var.e, z2), io8Var.n, io8Var.m, z2);
        n67 n67Var = this.I;
        ArrayList arrayList = n67Var.c;
        m7f.p(!n67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m67 m67Var = (m67) arrayList.get(i3);
            n67Var.e(m67Var);
            n67Var.h.add(m67Var);
        }
        n67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        dya dyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            dp8 dp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(dp8Var);
                    af3Var.d();
                }
            }
            if (af3Var.o.isEmpty()) {
                af3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                m7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (dyaVar = hg3Var.i) != null) {
                dyaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            eu2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            rj9 rj9Var = this.a[i];
            ei0 ei0Var2 = rj9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
            ei0Var2.t();
            rj9Var.e = false;
            ei0 ei0Var3 = rj9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                m7f.p(z2);
                ei0Var3.t();
                rj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, aua auaVar) {
        boolean z = true;
        this.Z.a(1);
        n67 n67Var = this.I;
        n67Var.getClass();
        if (i < 0 || i > i2 || i2 > n67Var.c.size()) {
            z = false;
        }
        m7f.f(z);
        n67Var.k = auaVar;
        n67Var.f(i, i2);
        u(n67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        e07 e07Var = this.H.i;
        if (e07Var != null && e07Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        g07 g07Var;
        long j2;
        rj9[] rj9VarArr;
        da4[] da4VarArr;
        e07 e07Var = this.H.i;
        if (e07Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = e07Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((gh2) this.y.c).a(j3);
        for (rj9 rj9Var : this.a) {
            long j4 = this.n0;
            ei0 d = rj9Var.d(e07Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (e07 e07Var2 = g07Var.i; e07Var2 != null; e07Var2 = e07Var2.m) {
            for (da4 da4Var : (da4[]) e07Var2.o.d) {
                if (da4Var != null) {
                    da4Var.s();
                }
            }
        }
    }

    public final void R(j2c j2cVar, j2c j2cVar2) {
        if (j2cVar.p() && j2cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        rj9[] rj9VarArr;
        e07 e07Var;
        long j2;
        boolean z = this.M;
        long j3 = 1000;
        long j4 = x0;
        if (!z) {
            if (this.U) {
                this.T.getClass();
            } else {
                if (this.Y.e != 3 || s0()) {
                    j3 = j4;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + j3);
            }
        }
        if (this.Y.e != 3) {
            j3 = j4;
        }
        for (rj9 rj9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = rj9Var.c;
            ei0 ei0Var2 = rj9Var.a;
            if (rj9.k(ei0Var2)) {
                j2 = ei0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.j(j5, j6));
            }
            j3 = Math.min(j3, pmc.i0(j2));
        }
        if (this.Y.m()) {
            e07 e07Var2 = this.H.i;
            if (e07Var2 != null) {
                e07Var = e07Var2.m;
            } else {
                e07Var = null;
            }
            if (e07Var != null) {
                if ((((float) pmc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) e07Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        a67 a67Var = this.H.i.g.a;
        long X = X(a67Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            io8 io8Var = this.Y;
            this.Y = x(a67Var, X, io8Var.c, io8Var.d, z, 5);
        }
    }

    public final void W(defpackage.aa4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.W(aa4):void");
    }

    public final long X(a67 a67Var, long j, boolean z, boolean z2) {
        g07 g07Var;
        rj9[] rj9VarArr;
        boolean z3;
        rj9[] rj9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        e07 e07Var = this.H.i;
        e07 e07Var2 = e07Var;
        while (e07Var2 != null && !a67Var.equals(e07Var2.g.a)) {
            e07Var2 = e07Var2.m;
        }
        if (z || e07Var != e07Var2 || (e07Var2 != null && e07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (e07Var2 != null) {
                while (true) {
                    g07Var = this.H;
                    if (g07Var.i == e07Var2) {
                        break;
                    }
                    g07Var.a();
                }
                g07Var.s(e07Var2);
                e07Var2.p = 1000000000000L;
                m7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(e07Var2);
            }
        }
        g();
        if (this.U) {
            for (rj9 rj9Var : this.a) {
                if (rj9Var.j() && ((b = rj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        g07 g07Var2 = this.H;
        if (e07Var2 != null) {
            g07Var2.s(e07Var2);
            if (!e07Var2.e) {
                e07Var2.g = e07Var2.g.b(j, -9223372036854775807L);
            } else if (e07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && e07Var2.g.a.equals(this.Y.b)) {
                        long j2 = e07Var2.p + j;
                        boolean z5 = true;
                        for (rj9 rj9Var2 : this.a) {
                            if (rj9Var2.j()) {
                                ei0 d = rj9Var2.d(e07Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            cs6 cs6Var = e07Var2.a;
                            long j3 = this.Y.s;
                            z7a z7aVar = z7a.e;
                            if (cs6Var.h(j3, z7aVar) == e07Var2.a.h(j, z7aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = e07Var2.a.m(j);
                e07Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            g07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(hp8 hp8Var) {
        hp8Var.getClass();
        crb crbVar = this.h;
        if (hp8Var.e == this.r) {
            synchronized (hp8Var) {
            }
            try {
                hp8Var.a.d(hp8Var.c, hp8Var.d);
                hp8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                crbVar.h(2);
                return;
            } catch (Throwable th) {
                hp8Var.a(true);
                throw th;
            }
        }
        crbVar.c(15, hp8Var).b();
    }

    public final void Z(hp8 hp8Var) {
        Looper looper = hp8Var.e;
        if (!looper.getThread().isAlive()) {
            lqd.f("TAG", "Trying to send message on a dead thread.");
            hp8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new wy3(this, hp8Var));
    }

    @Override
    public final void a(d07 d07Var) {
        this.h.c(8, d07Var).b();
    }

    public final void a0(e07 e07Var) {
        for (int i = 0; i < this.a.length; i++) {
            e07Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.y00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.b0(y00, boolean):void");
    }

    @Override
    public final void c(jha jhaVar) {
        this.h.c(9, (d07) jhaVar).b();
    }

    public final void c0(int i) {
        rj9[] rj9VarArr;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(w94 w94Var, int i) {
        this.Z.a(1);
        n67 n67Var = this.I;
        if (i == -1) {
            i = n67Var.c.size();
        }
        u(n67Var.a(i, w94Var.a, w94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (rj9 rj9Var : this.a) {
                    rj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        rj9[] rj9VarArr;
        d4a d4aVar;
        for (rj9 rj9Var : this.a) {
            if (this.U) {
                d4aVar = this.T;
            } else {
                d4aVar = null;
            }
            rj9Var.a.d(18, d4aVar);
            ei0 ei0Var = rj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, d4aVar);
            }
        }
    }

    public final void e0(u94 u94Var) {
        rj9[] rj9VarArr;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, u94Var);
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, u94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (rj9 rj9Var : this.a) {
                if (rj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(w94 w94Var) {
        this.Z.a(1);
        int i = w94Var.c;
        aua auaVar = w94Var.b;
        ArrayList arrayList = w94Var.a;
        if (i != -1) {
            this.m0 = new aa4(new mp8(arrayList, auaVar), w94Var.c, w94Var.d);
        }
        n67 n67Var = this.I;
        ArrayList arrayList2 = n67Var.c;
        n67Var.f(0, arrayList2.size());
        u(n67Var.a(arrayList2.size(), arrayList, auaVar), false);
    }

    public final void g() {
        rj9[] rj9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && f()) {
            for (rj9 rj9Var : this.a) {
                int c = rj9Var.c();
                bf3 bf3Var = this.y;
                if (rj9Var.g()) {
                    byte b = rj9Var.d;
                    byte b2 = 1;
                    if (b != 5 && b != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = rj9Var.a;
                        } catch (RuntimeException e) {
                            lqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = rj9Var.c;
                        ei0Var.getClass();
                    }
                    rj9Var.a(ei0Var, bf3Var);
                    try {
                        rj9Var.l(z);
                    } catch (RuntimeException e2) {
                        lqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    rj9Var.d = b2;
                }
                this.l0 -= c - rj9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(int i) {
        rj9[] rj9VarArr = this.a;
        int c = rj9VarArr[i].c();
        rj9 rj9Var = rj9VarArr[i];
        ei0 ei0Var = rj9Var.a;
        bf3 bf3Var = this.y;
        rj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = rj9Var.c;
        if (ei0Var2 != null) {
            byte b = rj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            rj9Var.a(ei0Var2, bf3Var);
            rj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = rj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        rj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(jo8 jo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(jo8Var);
        jo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        crb crbVar;
        int i2;
        e07 e07Var;
        a67 a67Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    if (message.arg1 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((aa4) message.obj);
                    break;
                case 4:
                    h0((jo8) message.obj);
                    break;
                case 5:
                    this.S = (z7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((d07) message.obj);
                    break;
                case 9:
                    r((d07) message.obj);
                    break;
                case 10:
                    this.d.i((kcc) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    if (message.arg1 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m0(z2);
                    break;
                case 13:
                    if (message.arg1 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    d0(z3, (eu2) message.obj);
                    break;
                case 14:
                    Y((hp8) message.obj);
                    break;
                case 15:
                    Z((hp8) message.obj);
                    break;
                case 16:
                    jo8 jo8Var = (jo8) message.obj;
                    w(jo8Var, jo8Var.a, true, false);
                    break;
                case 17:
                    f0((w94) message.obj);
                    break;
                case 18:
                    d((w94) message.obj, message.arg1);
                    break;
                case 19:
                    I((x94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (aua) message.obj);
                    break;
                case 21:
                    n0((aua) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    if (message.arg1 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    g0(z4);
                    break;
                case 24:
                    if (message.arg1 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.R = z5;
                    break;
                case 25:
                    N();
                    V(true);
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((f94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (eu2) pair.second);
                    break;
                case 31:
                    y00 y00Var = (y00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(y00Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((dpc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    aa4 aa4Var = this.W;
                    if (aa4Var != null) {
                        W(aa4Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((d4a) message.obj);
                    break;
                case 39:
                    e0((u94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (d94 e) {
            e = e;
            byte b = e.d;
            g07 g07Var = this.H;
            if (b == 1 && e.r == null) {
                rj9 rj9Var = this.a[e.f];
                e07 e07Var2 = g07Var.i;
                while (true) {
                    if (e07Var2 != null) {
                        if (rj9Var.i(e07Var2)) {
                            break;
                        }
                        e07Var2 = e07Var2.m;
                    } else {
                        e07Var2 = g07Var.d();
                        break;
                    }
                }
                if (e07Var2 != null) {
                    e = e.a(e07Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            crb crbVar2 = this.h;
            if (b2 == 1 && (a67Var = e.r) != null && A(i5, a67Var)) {
                this.v0 = true;
                g();
                e07 k = g07Var.k(i5);
                e07 e07Var3 = g07Var.i;
                if (e07Var3 != k) {
                    while (e07Var3 != null) {
                        e07 e07Var4 = e07Var3.m;
                        if (e07Var4 == k) {
                            break;
                        }
                        e07Var3 = e07Var4;
                    }
                }
                g07Var.s(e07Var3);
                if (this.Y.e != 4) {
                    C();
                    crbVar2.h(2);
                }
            } else {
                d94 d94Var = this.r0;
                if (d94Var != null) {
                    d94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && g07Var.i != g07Var.f()) {
                    e07 e07Var5 = g07Var.i;
                    while (true) {
                        if (e07Var5 != null) {
                            if (e07Var5.g.a.equals(e.r)) {
                                break;
                            }
                            e07Var5 = e07Var5.m;
                        } else {
                            e07Var5 = g07Var.d();
                            break;
                        }
                    }
                    while (true) {
                        e07Var = g07Var.i;
                        if (e07Var == e07Var5) {
                            break;
                        }
                        g07Var.a();
                    }
                    m7f.k(e07Var);
                    E(message.what);
                    f07 f07Var = e07Var.g;
                    a67 a67Var2 = f07Var.a;
                    long j = f07Var.b;
                    crbVar = crbVar2;
                    this.Y = x(a67Var2, j, f07Var.d, j, true, 0);
                } else {
                    crbVar = crbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    lqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    brb c = crbVar.c(25, e);
                    Handler handler = crbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    lqd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (iu3 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            d94 d94Var2 = new d94(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            lqd.d("ExoPlayerImplInternal", "Playback error", d94Var2);
            v0(true, false);
            this.Y = this.Y.f(d94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (w68 e7) {
            boolean z7 = e7.a;
            byte b3 = e7.b;
            if (b3 == 1) {
                if (z7) {
                    i = 3001;
                } else {
                    i = 3003;
                }
            } else {
                if (b3 == 4) {
                    if (z7) {
                        i = 3002;
                    } else {
                        i = 3004;
                    }
                }
                s(e7, i3);
            }
            i3 = i;
            s(e7, i3);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.i():void");
    }

    public final void i0(f94 f94Var) {
        this.t0 = f94Var;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.getClass();
        f94Var.getClass();
        if (!g07Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < g07Var.q.size(); i++) {
                ((e07) g07Var.q.get(i)).i();
            }
            g07Var.q = arrayList;
            g07Var.m = null;
            g07Var.p();
        }
    }

    public final void j(e07 e07Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        rj9 rj9Var = this.a[i];
        boolean j2 = rj9Var.j();
        ei0 ei0Var = rj9Var.a;
        if (!j2) {
            if (e07Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            lcc lccVar = e07Var.o;
            qj9 qj9Var = ((qj9[]) lccVar.c)[i];
            da4 da4Var = ((da4[]) lccVar.d)[i];
            if (s0() && this.Y.e == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.l0++;
            y1a y1aVar = e07Var.c[i];
            long j3 = e07Var.p;
            a67 a67Var = e07Var.g.a;
            ei0 ei0Var2 = rj9Var.c;
            if (da4Var != null) {
                i2 = da4Var.length();
            } else {
                i2 = 0;
            }
            is4[] is4VarArr = new is4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                da4Var.getClass();
                is4VarArr[i3] = da4Var.i(i3);
            }
            byte b = rj9Var.d;
            bf3 bf3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                rj9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                m7f.p(z6);
                ei0Var2.d = qj9Var;
                ei0Var2.H = a67Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(is4VarArr, y1aVar, j, j3, a67Var);
                ei0Var2.D(j, z4, true);
                bf3Var.i(ei0Var2);
            } else {
                rj9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                m7f.p(z5);
                ei0Var.d = qj9Var;
                ei0Var.H = a67Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(is4VarArr, y1aVar, j, j3, a67Var);
                ei0Var.D(j, z4, true);
                bf3Var.i(ei0Var);
            }
            v94 v94Var = new v94(this);
            ei0 d = rj9Var.d(e07Var);
            d.getClass();
            d.d(11, v94Var);
            if (z3 && z2) {
                rj9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.g = i;
        int w = g07Var.w(j2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        rj9[] rj9VarArr;
        ba4 ba4Var;
        long j2;
        m7f.p(!z());
        e07 d = this.H.d();
        lcc lccVar = d.o;
        int i = 0;
        while (true) {
            rj9VarArr = this.a;
            if (i >= rj9VarArr.length) {
                break;
            }
            if (!lccVar.q(i)) {
                rj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < rj9VarArr.length) {
            if (lccVar.q(i2) && !rj9VarArr[i2].i(d)) {
                ba4Var = this;
                j2 = j;
                ba4Var.j(d, i2, zArr[i2], j2);
            } else {
                ba4Var = this;
                j2 = j;
            }
            i2++;
            this = ba4Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            aa4 aa4Var = this.W;
            crb crbVar = this.h;
            if (aa4Var != null && this.V && !crbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            crbVar.g(37);
            aa4 aa4Var2 = this.W;
            if (aa4Var2 != null) {
                W(aa4Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(j2c j2cVar, Object obj, long j) {
        g2c g2cVar = this.w;
        int i = j2cVar.g(obj, g2cVar).c;
        i2c i2cVar = this.s;
        j2cVar.n(i, i2cVar);
        if (i2cVar.e == -9223372036854775807L || !i2cVar.a() || !i2cVar.h) {
            return -9223372036854775807L;
        }
        return pmc.T(pmc.E(i2cVar.f) - i2cVar.e) - (j + g2cVar.e);
    }

    public final void l0(d4a d4aVar) {
        this.T = d4aVar;
        e();
    }

    public final Pair m(j2c j2cVar) {
        long j = 0;
        if (j2cVar.p()) {
            return Pair.create(io8.u, 0L);
        }
        int a = j2cVar.a(this.h0);
        Pair i = j2cVar.i(this.s, this.w, a, -9223372036854775807L);
        a67 u = this.H.u(this.Y, j2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            g2c g2cVar = this.w;
            j2cVar.g(obj, g2cVar);
            if (u.c == g2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        j2c j2cVar = this.Y.a;
        g07 g07Var = this.H;
        g07Var.h = z;
        int w = g07Var.w(j2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(e07 e07Var, int i) {
        if (e07Var == null) {
            return 0L;
        }
        if (e07Var.e) {
            rj9[] rj9VarArr = this.a;
            if (rj9VarArr[i].i(e07Var)) {
                ei0 d = rj9VarArr[i].d(e07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return e07Var.p;
    }

    public final void n0(aua auaVar) {
        this.Z.a(1);
        n67 n67Var = this.I;
        int size = n67Var.c.size();
        if (auaVar.c() != size) {
            auaVar = auaVar.a().b(0, size);
        }
        n67Var.k = auaVar;
        u(n67Var.b(), false);
    }

    public final long o(long j) {
        e07 e07Var = this.H.l;
        if (e07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - e07Var.p));
    }

    public final void o0(int i) {
        io8 io8Var = this.Y;
        if (io8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && io8Var.p) {
                io8Var = io8Var.i(false);
                this.Y = io8Var;
            }
            this.Y = io8Var.h(i);
        }
    }

    public final void p(int i) {
        io8 io8Var = this.Y;
        A0(i, io8Var.n, io8Var.m, io8Var.l);
    }

    public final void p0(dpc dpcVar) {
        rj9[] rj9VarArr;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, dpcVar);
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, dpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        rj9[] rj9VarArr;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 2) {
                byte b = rj9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = rj9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void r(d07 d07Var) {
        g07 g07Var = this.H;
        e07 e07Var = g07Var.l;
        if (e07Var != null && e07Var.a == d07Var) {
            g07Var.r(this.n0);
            C();
            return;
        }
        e07 e07Var2 = g07Var.m;
        if (e07Var2 != null && e07Var2.a == d07Var) {
            D();
        }
    }

    public final void r0(float f) {
        rj9[] rj9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = rj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        d94 d94Var = new d94(0, iOException, i);
        e07 e07Var = this.H.i;
        if (e07Var != null) {
            d94Var = d94Var.a(e07Var.g.a);
        }
        lqd.d("ExoPlayerImplInternal", "Playback error", d94Var);
        v0(false, false);
        this.Y = this.Y.f(d94Var);
    }

    public final boolean s0() {
        io8 io8Var = this.Y;
        if (io8Var.l && io8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        a67 a67Var;
        long d;
        e07 e07Var = this.H.l;
        if (e07Var == null) {
            a67Var = this.Y.b;
        } else {
            a67Var = e07Var.g.a;
        }
        boolean equals = this.Y.k.equals(a67Var);
        if (!equals) {
            this.Y = this.Y.c(a67Var);
        }
        io8 io8Var = this.Y;
        if (e07Var == null) {
            d = io8Var.s;
        } else {
            d = e07Var.d();
        }
        io8Var.q = d;
        io8 io8Var2 = this.Y;
        io8Var2.r = o(io8Var2.q);
        if ((!equals || z) && e07Var != null && e07Var.e) {
            y0(e07Var.g.a, e07Var.o);
        }
    }

    public final boolean t0(j2c j2cVar, a67 a67Var) {
        if (!a67Var.c() && !j2cVar.p()) {
            int i = j2cVar.g(a67Var.a, this.w).c;
            i2c i2cVar = this.s;
            j2cVar.n(i, i2cVar);
            if (i2cVar.a() && i2cVar.h && i2cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.j2c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.u(j2c, boolean):void");
    }

    public final void u0() {
        e07 e07Var = this.H.i;
        if (e07Var != null) {
            lcc lccVar = e07Var.o;
            int i = 0;
            while (true) {
                rj9[] rj9VarArr = this.a;
                if (i < rj9VarArr.length) {
                    if (lccVar.q(i)) {
                        rj9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(d07 d07Var) {
        e07 e07Var;
        ba4 ba4Var;
        g07 g07Var = this.H;
        e07 e07Var2 = g07Var.l;
        bf3 bf3Var = this.y;
        if (e07Var2 != null && e07Var2.a == d07Var) {
            e07Var2.getClass();
            if (!e07Var2.e) {
                float f = bf3Var.e().a;
                io8 io8Var = this.Y;
                e07Var2.f(f, io8Var.a, io8Var.l);
            }
            y0(e07Var2.g.a, e07Var2.o);
            if (e07Var2 == g07Var.i) {
                Q(e07Var2.g.b, true);
                m7f.p(!z());
                k(g07Var.d().e(), new boolean[this.a.length]);
                a0(e07Var2);
                io8 io8Var2 = this.Y;
                a67 a67Var = io8Var2.b;
                long j = e07Var2.g.b;
                ba4Var = this;
                ba4Var.Y = x(a67Var, j, io8Var2.c, j, false, 5);
            } else {
                ba4Var = this;
            }
            ba4Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < g07Var.q.size()) {
                e07Var = (e07) g07Var.q.get(i);
                if (e07Var.a == d07Var) {
                    break;
                }
                i++;
            } else {
                e07Var = null;
                break;
            }
        }
        if (e07Var != null) {
            m7f.p(!e07Var.e);
            float f2 = bf3Var.e().a;
            io8 io8Var3 = this.Y;
            e07Var.f(f2, io8Var3.a, io8Var3.l);
            e07 e07Var3 = g07Var.m;
            if (e07Var3 != null && e07Var3.a == d07Var) {
                D();
            }
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.i0) {
            z3 = false;
        } else {
            z3 = true;
        }
        O(z3, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        dp8 dp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(dp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(dp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(jo8 jo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(jo8Var);
        }
        float f2 = jo8Var.a;
        e07 e07Var = this.H.i;
        while (true) {
            i = 0;
            if (e07Var == null) {
                break;
            }
            da4[] da4VarArr = (da4[]) e07Var.o.d;
            int length = da4VarArr.length;
            while (i < length) {
                da4 da4Var = da4VarArr[i];
                if (da4Var != null) {
                    da4Var.q(f2);
                }
                i++;
            }
            e07Var = e07Var.m;
        }
        rj9[] rj9VarArr = this.a;
        int length2 = rj9VarArr.length;
        while (i < length2) {
            rj9 rj9Var = rj9VarArr[i];
            float f3 = jo8Var.a;
            rj9Var.a.E(f, f3);
            ei0 ei0Var = rj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        rj9[] rj9VarArr;
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (rj9 rj9Var : this.a) {
            ei0 ei0Var = rj9Var.c;
            ei0 ei0Var2 = rj9Var.a;
            if (rj9.k(ei0Var2)) {
                rj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                rj9.b(ei0Var);
            }
        }
    }

    public final io8 x(a67 a67Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        ji9 ji9Var;
        e07 e07Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && a67Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        io8 io8Var = this.Y;
        ccc cccVar = io8Var.h;
        lcc lccVar = io8Var.i;
        List list = io8Var.j;
        if (this.I.l) {
            e07 e07Var2 = this.H.i;
            if (e07Var2 == null) {
                cccVar = ccc.d;
                lccVar = this.e;
            } else {
                cccVar = e07Var2.n;
                lccVar = e07Var2.o;
            }
            da4[] da4VarArr = (da4[]) lccVar.d;
            ?? ru5Var = new ru5(4);
            boolean z6 = false;
            for (da4 da4Var : da4VarArr) {
                if (da4Var != null) {
                    lm7 lm7Var = da4Var.i(0).m;
                    if (lm7Var == null) {
                        ru5Var.c(new lm7(new jm7[0]));
                    } else {
                        ru5Var.c(lm7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                ji9Var = ru5Var.f();
            } else {
                xu5 xu5Var = zu5.b;
                ji9Var = ji9.e;
            }
            list = ji9Var;
            if (e07Var2 != null) {
                f07 f07Var = e07Var2.g;
                if (f07Var.d != j2) {
                    e07Var2.g = f07Var.a(j2);
                }
            }
            rj9[] rj9VarArr = this.a;
            if (!z() && (e07Var = this.H.i) != null) {
                lcc lccVar2 = e07Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < rj9VarArr.length) {
                        if (lccVar2.q(i2)) {
                            if (rj9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((qj9[]) lccVar2.c)[i2].a != 0) {
                                z7 = true;
                            }
                        }
                        i2++;
                    } else {
                        z4 = true;
                        break;
                    }
                }
                if (z7 && z4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != this.k0) {
                    this.k0 = z5;
                    if (!z5 && this.Y.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!a67Var.equals(io8Var.b)) {
            cccVar = ccc.d;
            lccVar = this.e;
            xu5 xu5Var2 = zu5.b;
            list = ji9.e;
        }
        lcc lccVar3 = lccVar;
        List list2 = list;
        ccc cccVar2 = cccVar;
        if (z) {
            y94 y94Var = this.Z;
            if (y94Var.d && y94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                m7f.f(z3);
            } else {
                y94Var.a = true;
                y94Var.d = true;
                y94Var.e = i;
            }
        }
        io8 io8Var2 = this.Y;
        return io8Var2.d(a67Var, j, j2, j3, o(io8Var2.q), cccVar2, lccVar3, list2);
    }

    public final void x0() {
        boolean z;
        e07 e07Var = this.H.l;
        if (!this.f0 && (e07Var == null || !e07Var.a.d())) {
            z = false;
        } else {
            z = true;
        }
        io8 io8Var = this.Y;
        if (z != io8Var.g) {
            this.Y = io8Var.b(z);
        }
    }

    public final void y0(defpackage.a67 r9, defpackage.lcc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.y0(a67, lcc):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            g07 g07Var = this.H;
            if (g07Var.i != g07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        n67 n67Var = this.I;
        n67Var.getClass();
        ArrayList arrayList = n67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        m7f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((m67) arrayList.get(i3)).a.t((lz6) list.get(i3 - i));
        }
        u(n67Var.b(), false);
    }
}
