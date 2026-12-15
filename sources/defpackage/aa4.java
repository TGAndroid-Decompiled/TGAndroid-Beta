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
public final class aa4 implements Handler.Callback, b07, bpc {
    public static final long x0 = nmc.i0(10000);
    public final ArrayList E;
    public final wqb F;
    public final h94 G;
    public final f07 H;
    public final m67 I;
    public final ye3 J;
    public final short K;
    public final cp8 L;
    public final boolean M;
    public final zc3 N;
    public final yqb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public y7a S;
    public c4a T;
    public boolean U;
    public boolean V;
    public z94 W;
    public int X;
    public ho8 Y;
    public x94 Z;
    public final qj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final jcc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final yqb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public z94 m0;
    public final yvf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public c94 r0;
    public final g2c s;
    public long s0;
    public e94 t0;
    public long u0;
    public boolean v0;
    public final e2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    public aa4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, jcc jccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, y7a y7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, wqb wqbVar, h94 h94Var, cp8 cp8Var, final bpc bpcVar, boolean z3) {
        e94 e94Var = e94.a;
        this.u0 = -9223372036854775807L;
        this.G = h94Var;
        this.d = hg3Var;
        this.e = jccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = y7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = wqbVar;
        this.L = cp8Var;
        this.t0 = e94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = c4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        d2c d2cVar = h2c.a;
        ho8 k = ho8.k(jccVar);
        this.Y = k;
        this.Z = new x94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new qj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = cp8Var;
            ei0Var.h = wqbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = cp8Var;
                ei0Var3.h = wqbVar;
                z4 = true;
            }
            this.a[i2] = new qj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, wqbVar);
        this.E = new ArrayList();
        this.s = new g2c();
        this.w = new e2c();
        k7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        yqb a = wqbVar.a(looper, null);
        this.O = a;
        this.H = new f07(zc3Var, a, new gx3(this, (byte) 15), ei0VarArr.length);
        this.I = new m67(this, zc3Var, a, cp8Var, gd3Var);
        yvf yvfVar = new yvf((byte) 2);
        this.n = yvfVar;
        Looper p = yvfVar.p();
        this.r = p;
        yqb a2 = wqbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new bpc() {
            @Override
            public final void b(long j2, long j3, hs4 hs4Var, MediaFormat mediaFormat) {
                bpcVar.b(j2, j3, hs4Var, mediaFormat);
                aa4.this.b(j2, j3, hs4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new t94(this)).b();
    }

    public static Pair S(h2c h2cVar, z94 z94Var, boolean z, int i, boolean z2, g2c g2cVar, e2c e2cVar) {
        h2c h2cVar2;
        int T;
        h2c h2cVar3 = z94Var.a;
        if (!h2cVar.p()) {
            if (h2cVar3.p()) {
                h2cVar2 = h2cVar;
            } else {
                h2cVar2 = h2cVar3;
            }
            try {
                Pair i2 = h2cVar2.i(g2cVar, e2cVar, z94Var.b, z94Var.c);
                if (!h2cVar.equals(h2cVar2)) {
                    if (h2cVar.b(i2.first) != -1) {
                        if (h2cVar2.g(i2.first, e2cVar).f && h2cVar2.m(e2cVar.c, g2cVar, 0L).m == h2cVar2.b(i2.first)) {
                            return h2cVar.i(g2cVar, e2cVar, h2cVar.g(i2.first, e2cVar).c, z94Var.c);
                        }
                    } else if (z && (T = T(g2cVar, e2cVar, i, z2, i2.first, h2cVar2, h2cVar)) != -1) {
                        return h2cVar.i(g2cVar, e2cVar, T, -9223372036854775807L);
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

    public static int T(g2c g2cVar, e2c e2cVar, int i, boolean z, Object obj, h2c h2cVar, h2c h2cVar2) {
        g2c g2cVar2 = g2cVar;
        h2c h2cVar3 = h2cVar;
        Object obj2 = h2cVar3.m(h2cVar3.g(obj, e2cVar).c, g2cVar, 0L).a;
        for (int i2 = 0; i2 < h2cVar2.o(); i2++) {
            if (h2cVar2.m(i2, g2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = h2cVar3.b(obj);
        int h = h2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            h2c h2cVar4 = h2cVar3;
            int d = h2cVar4.d(b, e2cVar, g2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = h2cVar2.b(h2cVar4.l(d));
            i4++;
            h2cVar3 = h2cVar4;
            b = d;
            g2cVar2 = g2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return h2cVar2.f(i3, e2cVar, false).c;
    }

    public static boolean y(d07 d07Var) {
        x1a[] x1aVarArr;
        long g;
        if (d07Var != null) {
            try {
                bs6 bs6Var = d07Var.a;
                if (!d07Var.e) {
                    bs6Var.k();
                } else {
                    for (x1a x1aVar : d07Var.c) {
                        if (x1aVar != null) {
                            x1aVar.b();
                        }
                    }
                }
                if (!d07Var.e) {
                    g = 0;
                } else {
                    g = bs6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z57 z57Var) {
        f07 f07Var = this.H;
        d07 d07Var = f07Var.k[i];
        if (d07Var != null && d07Var.g.a.equals(z57Var)) {
            return this.a[i].h(f07Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        ca4[] ca4VarArr;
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
        ho8 ho8Var = this.Y;
        if (ho8Var.l != z2 || ho8Var.n != i2 || ho8Var.m != i3) {
            this.Y = ho8Var.e(i3, i2, z2);
            D0(false, false);
            f07 f07Var = this.H;
            for (d07 d07Var = f07Var.i; d07Var != null; d07Var = d07Var.m) {
                for (ca4 ca4Var : (ca4[]) d07Var.o.d) {
                    if (ca4Var != null) {
                        ca4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                ho8 ho8Var2 = this.Y;
                if (ho8Var2.p) {
                    this.Y = ho8Var2.i(false);
                }
                f07Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            yqb yqbVar = this.h;
            if (i4 == 3) {
                bf3 bf3Var = this.y;
                bf3Var.b = true;
                ((gh2) bf3Var.c).c();
                u0();
                yqbVar.h(2);
            } else if (i4 == 2) {
                yqbVar.h(2);
            }
        }
    }

    public final boolean B() {
        d07 d07Var = this.H.i;
        long j = d07Var.g.e;
        if (d07Var.e) {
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
        d07 d07Var = this.H.i;
        if (d07Var != null) {
            if (d07Var.e) {
                j = d07Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!d07Var.g()) {
                    this.H.s(d07Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    ho8 ho8Var = this.Y;
                    this.Y = x(ho8Var.b, j, ho8Var.c, j, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) bf3Var.e).n == 2) && (((ei0) bf3Var.e).o() || (!z && !((ei0) bf3Var.e).m())))) {
                    zs6 zs6Var = (zs6) bf3Var.f;
                    zs6Var.getClass();
                    long f2 = zs6Var.f();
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
                    io8 e = zs6Var.e();
                    if (!e.equals((io8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((aa4) bf3Var.d).h.c(16, e).b();
                    }
                } else {
                    bf3Var.a = true;
                    if (bf3Var.b) {
                        gh2Var.c();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j5 = f3 - d07Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ho8 ho8Var2 = this.Y;
                    ho8Var2.a.b(ho8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        nfc.e();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        nfc.e();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    ho8 ho8Var3 = this.Y;
                    this.Y = x(ho8Var3.b, j5, ho8Var3.c, j5, z2, 6);
                } else {
                    ho8 ho8Var4 = this.Y;
                    ho8Var4.s = j5;
                    ho8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ho8 ho8Var5 = this.Y;
            ho8Var5.r = o(ho8Var5.q);
            ho8 ho8Var6 = this.Y;
            if (ho8Var6.l && ho8Var6.e == 3 && t0(ho8Var6.a, ho8Var6.b)) {
                ho8 ho8Var7 = this.Y;
                float f4 = 1.0f;
                if (ho8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(ho8Var7.a, ho8Var7.b.a, ho8Var7.s);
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
                            float T = (float) nmc.T(j3);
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
                            j4 = nmc.j(l - (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f), ye3Var.h, j9);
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
                            f4 = nmc.h((f * ((float) j12)) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        io8 io8Var = new io8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(io8Var);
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
            d07 d07Var = this.H.l;
            if (!d07Var.e) {
                g = 0;
            } else {
                g = d07Var.a.g();
            }
            long o = o(g);
            d07 d07Var2 = this.H.i;
            if (t0(this.Y.a, d07Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            cp8 cp8Var = this.L;
            h2c h2cVar = this.Y.a;
            z57 z57Var = d07Var.g.a;
            float f = this.y.e().a;
            boolean z4 = this.Y.l;
            xg6 xg6Var = new xg6(cp8Var, h2cVar, z57Var, o, f, this.d0, j);
            c = this.f.c(xg6Var);
            d07 d07Var3 = this.H.i;
            if (!c && d07Var3.e && o < 500000 && this.x > 0) {
                d07Var3.a.n(this.Y.s);
                c = this.f.c(xg6Var);
            }
        }
        this.f0 = c;
        if (c) {
            d07 d07Var4 = this.H.l;
            d07Var4.getClass();
            oh6 oh6Var = new oh6();
            oh6Var.a = this.n0 - d07Var4.p;
            float f2 = this.y.e().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            k7f.f(z);
            oh6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            k7f.f(z2);
            oh6Var.c = j2;
            ph6 ph6Var = new ph6(oh6Var);
            if (d07Var4.m == null) {
                z3 = true;
            }
            k7f.p(z3);
            d07Var4.a.u(ph6Var);
        }
        x0();
    }

    public final void C0(h2c h2cVar, z57 z57Var, h2c h2cVar2, z57 z57Var2, long j, boolean z) {
        Object obj;
        io8 io8Var;
        boolean t0 = t0(h2cVar, z57Var);
        Object obj2 = z57Var.a;
        if (!t0) {
            if (z57Var.c()) {
                io8Var = io8.d;
            } else {
                io8Var = this.Y.o;
            }
            bf3 bf3Var = this.y;
            if (!bf3Var.e().equals(io8Var)) {
                this.h.g(16);
                bf3Var.b(io8Var);
                w(this.Y.o, io8Var.a, false, false);
                return;
            }
            return;
        }
        e2c e2cVar = this.w;
        int i = h2cVar.g(obj2, e2cVar).c;
        g2c g2cVar = this.s;
        h2cVar.n(i, g2cVar);
        ez6 ez6Var = g2cVar.i;
        String str = nmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = nmc.T(ez6Var.a);
        ye3Var.f = nmc.T(ez6Var.b);
        ye3Var.g = nmc.T(ez6Var.c);
        float f = ez6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = ez6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(h2cVar, obj2, j);
            ye3Var.a();
            return;
        }
        Object obj3 = g2cVar.a;
        if (!h2cVar2.p()) {
            obj = h2cVar2.m(h2cVar2.g(z57Var2.a, e2cVar).c, g2cVar, 0L).a;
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
        f07 f07Var = this.H;
        f07Var.p();
        d07 d07Var = f07Var.m;
        if (d07Var != null) {
            bs6 bs6Var = d07Var.a;
            if ((!d07Var.d || d07Var.e) && !bs6Var.d()) {
                h2c h2cVar = this.Y.a;
                if (d07Var.e) {
                    bs6Var.v();
                }
                for (ze3 ze3Var : this.f.o.values()) {
                    if (ze3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!d07Var.d) {
                    long j = d07Var.g.b;
                    d07Var.d = true;
                    bs6Var.q(this, j);
                    return;
                }
                oh6 oh6Var = new oh6();
                oh6Var.a = this.n0 - d07Var.p;
                float f = this.y.e().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                k7f.f(z);
                oh6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                k7f.f(z2);
                oh6Var.c = j2;
                ph6 ph6Var = new ph6(oh6Var);
                if (d07Var.m != null) {
                    z3 = false;
                }
                k7f.p(z3);
                bs6Var.u(ph6Var);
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
        x94 x94Var = this.Z;
        ho8 ho8Var = this.Y;
        boolean z3 = x94Var.a;
        if (x94Var.b != ho8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        x94Var.a = z4;
        x94Var.b = ho8Var;
        if (z4) {
            if (!ho8Var.a.p()) {
                ho8 ho8Var2 = this.Y;
                if (ho8Var2.a.b(ho8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                ho8 ho8Var3 = this.Y;
                k7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ho8Var3.b.a, ho8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            x94 x94Var2 = this.Z;
            q94 q94Var = this.G.b;
            q94Var.j.e(new z24(q94Var, x94Var2, (byte) 7));
            this.Z = new x94(this.Y);
        }
    }

    public final void F(int i) {
        qj9 qj9Var = this.a[i];
        try {
            d07 d07Var = this.H.i;
            d07Var.getClass();
            ei0 d = qj9Var.d(d07Var);
            d.getClass();
            x1a x1aVar = d.r;
            x1aVar.getClass();
            x1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = qj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            jcc jccVar = this.H.i.o;
            jqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(hs4.c(((ca4[]) jccVar.d)[i].n())), e);
            jcc jccVar2 = new jcc((pj9[]) ((pj9[]) jccVar.c).clone(), (ca4[]) ((ca4[]) jccVar.d).clone(), (lcc) jccVar.e, (qy4) jccVar.f);
            ((pj9[]) jccVar2.c)[i] = null;
            ((ca4[]) jccVar2.d)[i] = null;
            h(i);
            d07 d07Var2 = this.H.i;
            d07Var2.a(jccVar2, this.Y.s, false, new boolean[d07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new r94(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(w94 w94Var) {
        boolean z;
        h2c b;
        this.Z.a(1);
        int i = w94Var.a;
        int i2 = w94Var.b;
        int i3 = w94Var.c;
        zta ztaVar = w94Var.d;
        m67 m67Var = this.I;
        ArrayList arrayList = m67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        m67Var.k = ztaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l67) arrayList.get(min)).d;
            nmc.S(i, i2, i3, arrayList);
            while (min <= max) {
                l67 l67Var = (l67) arrayList.get(min);
                l67Var.d = i4;
                i4 += l67Var.a.o.e.o();
                min++;
            }
            b = m67Var.b();
        } else {
            b = m67Var.b();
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
        k7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        af3Var.p = id;
        cp8 cp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
        if (ze3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(cp8Var, obj);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var2 = (ze3) concurrentHashMap.get(cp8Var);
        ze3Var2.getClass();
        Integer num = (Integer) af3Var.n.get(cp8Var.a);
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
        ho8 ho8Var = this.Y;
        boolean z2 = ho8Var.l;
        A0(this.Q.c(ho8Var.e, z2), ho8Var.n, ho8Var.m, z2);
        m67 m67Var = this.I;
        ArrayList arrayList = m67Var.c;
        k7f.p(!m67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            l67 l67Var = (l67) arrayList.get(i3);
            m67Var.e(l67Var);
            m67Var.h.add(l67Var);
        }
        m67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        cya cyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            cp8 cp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(cp8Var);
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
                k7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (cyaVar = hg3Var.i) != null) {
                cyaVar.e();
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
            qj9 qj9Var = this.a[i];
            ei0 ei0Var2 = qj9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            ei0Var2.t();
            qj9Var.e = false;
            ei0 ei0Var3 = qj9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                k7f.p(z2);
                ei0Var3.t();
                qj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, zta ztaVar) {
        boolean z = true;
        this.Z.a(1);
        m67 m67Var = this.I;
        m67Var.getClass();
        if (i < 0 || i > i2 || i2 > m67Var.c.size()) {
            z = false;
        }
        k7f.f(z);
        m67Var.k = ztaVar;
        m67Var.f(i, i2);
        u(m67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        d07 d07Var = this.H.i;
        if (d07Var != null && d07Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        f07 f07Var;
        long j2;
        qj9[] qj9VarArr;
        ca4[] ca4VarArr;
        d07 d07Var = this.H.i;
        if (d07Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = d07Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((gh2) this.y.c).a(j3);
        for (qj9 qj9Var : this.a) {
            long j4 = this.n0;
            ei0 d = qj9Var.d(d07Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (d07 d07Var2 = f07Var.i; d07Var2 != null; d07Var2 = d07Var2.m) {
            for (ca4 ca4Var : (ca4[]) d07Var2.o.d) {
                if (ca4Var != null) {
                    ca4Var.s();
                }
            }
        }
    }

    public final void R(h2c h2cVar, h2c h2cVar2) {
        if (h2cVar.p() && h2cVar2.p()) {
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
        qj9[] qj9VarArr;
        d07 d07Var;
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
        for (qj9 qj9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = qj9Var.c;
            ei0 ei0Var2 = qj9Var.a;
            if (qj9.k(ei0Var2)) {
                j2 = ei0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.j(j5, j6));
            }
            j3 = Math.min(j3, nmc.i0(j2));
        }
        if (this.Y.m()) {
            d07 d07Var2 = this.H.i;
            if (d07Var2 != null) {
                d07Var = d07Var2.m;
            } else {
                d07Var = null;
            }
            if (d07Var != null) {
                if ((((float) nmc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) d07Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        z57 z57Var = this.H.i.g.a;
        long X = X(z57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ho8 ho8Var = this.Y;
            this.Y = x(z57Var, X, ho8Var.c, ho8Var.d, z, 5);
        }
    }

    public final void W(defpackage.z94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.W(z94):void");
    }

    public final long X(z57 z57Var, long j, boolean z, boolean z2) {
        f07 f07Var;
        qj9[] qj9VarArr;
        boolean z3;
        qj9[] qj9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        d07 d07Var = this.H.i;
        d07 d07Var2 = d07Var;
        while (d07Var2 != null && !z57Var.equals(d07Var2.g.a)) {
            d07Var2 = d07Var2.m;
        }
        if (z || d07Var != d07Var2 || (d07Var2 != null && d07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (d07Var2 != null) {
                while (true) {
                    f07Var = this.H;
                    if (f07Var.i == d07Var2) {
                        break;
                    }
                    f07Var.a();
                }
                f07Var.s(d07Var2);
                d07Var2.p = 1000000000000L;
                k7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(d07Var2);
            }
        }
        g();
        if (this.U) {
            for (qj9 qj9Var : this.a) {
                if (qj9Var.j() && ((b = qj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        f07 f07Var2 = this.H;
        if (d07Var2 != null) {
            f07Var2.s(d07Var2);
            if (!d07Var2.e) {
                d07Var2.g = d07Var2.g.b(j, -9223372036854775807L);
            } else if (d07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && d07Var2.g.a.equals(this.Y.b)) {
                        long j2 = d07Var2.p + j;
                        boolean z5 = true;
                        for (qj9 qj9Var2 : this.a) {
                            if (qj9Var2.j()) {
                                ei0 d = qj9Var2.d(d07Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            bs6 bs6Var = d07Var2.a;
                            long j3 = this.Y.s;
                            y7a y7aVar = y7a.e;
                            if (bs6Var.h(j3, y7aVar) == d07Var2.a.h(j, y7aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = d07Var2.a.m(j);
                d07Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            f07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(gp8 gp8Var) {
        gp8Var.getClass();
        yqb yqbVar = this.h;
        if (gp8Var.e == this.r) {
            synchronized (gp8Var) {
            }
            try {
                gp8Var.a.d(gp8Var.c, gp8Var.d);
                gp8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                yqbVar.h(2);
                return;
            } catch (Throwable th) {
                gp8Var.a(true);
                throw th;
            }
        }
        yqbVar.c(15, gp8Var).b();
    }

    public final void Z(gp8 gp8Var) {
        Looper looper = gp8Var.e;
        if (!looper.getThread().isAlive()) {
            jqd.f("TAG", "Trying to send message on a dead thread.");
            gp8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new vy3(this, gp8Var));
    }

    @Override
    public final void a(c07 c07Var) {
        this.h.c(8, c07Var).b();
    }

    public final void a0(d07 d07Var) {
        for (int i = 0; i < this.a.length; i++) {
            d07Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.y00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.b0(y00, boolean):void");
    }

    @Override
    public final void c(iha ihaVar) {
        this.h.c(9, (c07) ihaVar).b();
    }

    public final void c0(int i) {
        qj9[] qj9VarArr;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(v94 v94Var, int i) {
        this.Z.a(1);
        m67 m67Var = this.I;
        if (i == -1) {
            i = m67Var.c.size();
        }
        u(m67Var.a(i, v94Var.a, v94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (qj9 qj9Var : this.a) {
                    qj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        qj9[] qj9VarArr;
        c4a c4aVar;
        for (qj9 qj9Var : this.a) {
            if (this.U) {
                c4aVar = this.T;
            } else {
                c4aVar = null;
            }
            qj9Var.a.d(18, c4aVar);
            ei0 ei0Var = qj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, c4aVar);
            }
        }
    }

    public final void e0(t94 t94Var) {
        qj9[] qj9VarArr;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, t94Var);
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, t94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (qj9 qj9Var : this.a) {
                if (qj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(v94 v94Var) {
        this.Z.a(1);
        int i = v94Var.c;
        zta ztaVar = v94Var.b;
        ArrayList arrayList = v94Var.a;
        if (i != -1) {
            this.m0 = new z94(new lp8(arrayList, ztaVar), v94Var.c, v94Var.d);
        }
        m67 m67Var = this.I;
        ArrayList arrayList2 = m67Var.c;
        m67Var.f(0, arrayList2.size());
        u(m67Var.a(arrayList2.size(), arrayList, ztaVar), false);
    }

    public final void g() {
        qj9[] qj9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && f()) {
            for (qj9 qj9Var : this.a) {
                int c = qj9Var.c();
                bf3 bf3Var = this.y;
                if (qj9Var.g()) {
                    byte b = qj9Var.d;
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
                            ei0Var = qj9Var.a;
                        } catch (RuntimeException e) {
                            jqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = qj9Var.c;
                        ei0Var.getClass();
                    }
                    qj9Var.a(ei0Var, bf3Var);
                    try {
                        qj9Var.l(z);
                    } catch (RuntimeException e2) {
                        jqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    qj9Var.d = b2;
                }
                this.l0 -= c - qj9Var.c();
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
        qj9[] qj9VarArr = this.a;
        int c = qj9VarArr[i].c();
        qj9 qj9Var = qj9VarArr[i];
        ei0 ei0Var = qj9Var.a;
        bf3 bf3Var = this.y;
        qj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = qj9Var.c;
        if (ei0Var2 != null) {
            byte b = qj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            qj9Var.a(ei0Var2, bf3Var);
            qj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = qj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        qj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(io8 io8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(io8Var);
        io8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        yqb yqbVar;
        int i2;
        d07 d07Var;
        z57 z57Var;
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
                    W((z94) message.obj);
                    break;
                case 4:
                    h0((io8) message.obj);
                    break;
                case 5:
                    this.S = (y7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((c07) message.obj);
                    break;
                case 9:
                    r((c07) message.obj);
                    break;
                case 10:
                    this.d.i((icc) message.obj);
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
                    Y((gp8) message.obj);
                    break;
                case 15:
                    Z((gp8) message.obj);
                    break;
                case 16:
                    io8 io8Var = (io8) message.obj;
                    w(io8Var, io8Var.a, true, false);
                    break;
                case 17:
                    f0((v94) message.obj);
                    break;
                case 18:
                    d((v94) message.obj, message.arg1);
                    break;
                case 19:
                    I((w94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (zta) message.obj);
                    break;
                case 21:
                    n0((zta) message.obj);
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
                    i0((e94) message.obj);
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
                    p0((bpc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    z94 z94Var = this.W;
                    if (z94Var != null) {
                        W(z94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((c4a) message.obj);
                    break;
                case 39:
                    e0((t94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c94 e) {
            e = e;
            byte b = e.d;
            f07 f07Var = this.H;
            if (b == 1 && e.r == null) {
                qj9 qj9Var = this.a[e.f];
                d07 d07Var2 = f07Var.i;
                while (true) {
                    if (d07Var2 != null) {
                        if (qj9Var.i(d07Var2)) {
                            break;
                        }
                        d07Var2 = d07Var2.m;
                    } else {
                        d07Var2 = f07Var.d();
                        break;
                    }
                }
                if (d07Var2 != null) {
                    e = e.a(d07Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            yqb yqbVar2 = this.h;
            if (b2 == 1 && (z57Var = e.r) != null && A(i5, z57Var)) {
                this.v0 = true;
                g();
                d07 k = f07Var.k(i5);
                d07 d07Var3 = f07Var.i;
                if (d07Var3 != k) {
                    while (d07Var3 != null) {
                        d07 d07Var4 = d07Var3.m;
                        if (d07Var4 == k) {
                            break;
                        }
                        d07Var3 = d07Var4;
                    }
                }
                f07Var.s(d07Var3);
                if (this.Y.e != 4) {
                    C();
                    yqbVar2.h(2);
                }
            } else {
                c94 c94Var = this.r0;
                if (c94Var != null) {
                    c94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && f07Var.i != f07Var.f()) {
                    d07 d07Var5 = f07Var.i;
                    while (true) {
                        if (d07Var5 != null) {
                            if (d07Var5.g.a.equals(e.r)) {
                                break;
                            }
                            d07Var5 = d07Var5.m;
                        } else {
                            d07Var5 = f07Var.d();
                            break;
                        }
                    }
                    while (true) {
                        d07Var = f07Var.i;
                        if (d07Var == d07Var5) {
                            break;
                        }
                        f07Var.a();
                    }
                    k7f.k(d07Var);
                    E(message.what);
                    e07 e07Var = d07Var.g;
                    z57 z57Var2 = e07Var.a;
                    long j = e07Var.b;
                    yqbVar = yqbVar2;
                    this.Y = x(z57Var2, j, e07Var.d, j, true, 0);
                } else {
                    yqbVar = yqbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    jqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    xqb c = yqbVar.c(25, e);
                    Handler handler = yqbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    jqd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (hu3 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            c94 c94Var2 = new c94(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            jqd.d("ExoPlayerImplInternal", "Playback error", c94Var2);
            v0(true, false);
            this.Y = this.Y.f(c94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (v68 e7) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.i():void");
    }

    public final void i0(e94 e94Var) {
        this.t0 = e94Var;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.getClass();
        e94Var.getClass();
        if (!f07Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < f07Var.q.size(); i++) {
                ((d07) f07Var.q.get(i)).i();
            }
            f07Var.q = arrayList;
            f07Var.m = null;
            f07Var.p();
        }
    }

    public final void j(d07 d07Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        qj9 qj9Var = this.a[i];
        boolean j2 = qj9Var.j();
        ei0 ei0Var = qj9Var.a;
        if (!j2) {
            if (d07Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            jcc jccVar = d07Var.o;
            pj9 pj9Var = ((pj9[]) jccVar.c)[i];
            ca4 ca4Var = ((ca4[]) jccVar.d)[i];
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
            x1a x1aVar = d07Var.c[i];
            long j3 = d07Var.p;
            z57 z57Var = d07Var.g.a;
            ei0 ei0Var2 = qj9Var.c;
            if (ca4Var != null) {
                i2 = ca4Var.length();
            } else {
                i2 = 0;
            }
            hs4[] hs4VarArr = new hs4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                ca4Var.getClass();
                hs4VarArr[i3] = ca4Var.i(i3);
            }
            byte b = qj9Var.d;
            bf3 bf3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                qj9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                k7f.p(z6);
                ei0Var2.d = pj9Var;
                ei0Var2.H = z57Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(hs4VarArr, x1aVar, j, j3, z57Var);
                ei0Var2.D(j, z4, true);
                bf3Var.i(ei0Var2);
            } else {
                qj9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                k7f.p(z5);
                ei0Var.d = pj9Var;
                ei0Var.H = z57Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(hs4VarArr, x1aVar, j, j3, z57Var);
                ei0Var.D(j, z4, true);
                bf3Var.i(ei0Var);
            }
            u94 u94Var = new u94(this);
            ei0 d = qj9Var.d(d07Var);
            d.getClass();
            d.d(11, u94Var);
            if (z3 && z2) {
                qj9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.g = i;
        int w = f07Var.w(h2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        qj9[] qj9VarArr;
        aa4 aa4Var;
        long j2;
        k7f.p(!z());
        d07 d = this.H.d();
        jcc jccVar = d.o;
        int i = 0;
        while (true) {
            qj9VarArr = this.a;
            if (i >= qj9VarArr.length) {
                break;
            }
            if (!jccVar.q(i)) {
                qj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < qj9VarArr.length) {
            if (jccVar.q(i2) && !qj9VarArr[i2].i(d)) {
                aa4Var = this;
                j2 = j;
                aa4Var.j(d, i2, zArr[i2], j2);
            } else {
                aa4Var = this;
                j2 = j;
            }
            i2++;
            this = aa4Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            z94 z94Var = this.W;
            yqb yqbVar = this.h;
            if (z94Var != null && this.V && !yqbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            yqbVar.g(37);
            z94 z94Var2 = this.W;
            if (z94Var2 != null) {
                W(z94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(h2c h2cVar, Object obj, long j) {
        e2c e2cVar = this.w;
        int i = h2cVar.g(obj, e2cVar).c;
        g2c g2cVar = this.s;
        h2cVar.n(i, g2cVar);
        if (g2cVar.e == -9223372036854775807L || !g2cVar.a() || !g2cVar.h) {
            return -9223372036854775807L;
        }
        return nmc.T(nmc.E(g2cVar.f) - g2cVar.e) - (j + e2cVar.e);
    }

    public final void l0(c4a c4aVar) {
        this.T = c4aVar;
        e();
    }

    public final Pair m(h2c h2cVar) {
        long j = 0;
        if (h2cVar.p()) {
            return Pair.create(ho8.u, 0L);
        }
        int a = h2cVar.a(this.h0);
        Pair i = h2cVar.i(this.s, this.w, a, -9223372036854775807L);
        z57 u = this.H.u(this.Y, h2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            e2c e2cVar = this.w;
            h2cVar.g(obj, e2cVar);
            if (u.c == e2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        h2c h2cVar = this.Y.a;
        f07 f07Var = this.H;
        f07Var.h = z;
        int w = f07Var.w(h2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(d07 d07Var, int i) {
        if (d07Var == null) {
            return 0L;
        }
        if (d07Var.e) {
            qj9[] qj9VarArr = this.a;
            if (qj9VarArr[i].i(d07Var)) {
                ei0 d = qj9VarArr[i].d(d07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return d07Var.p;
    }

    public final void n0(zta ztaVar) {
        this.Z.a(1);
        m67 m67Var = this.I;
        int size = m67Var.c.size();
        if (ztaVar.c() != size) {
            ztaVar = ztaVar.a().b(0, size);
        }
        m67Var.k = ztaVar;
        u(m67Var.b(), false);
    }

    public final long o(long j) {
        d07 d07Var = this.H.l;
        if (d07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - d07Var.p));
    }

    public final void o0(int i) {
        ho8 ho8Var = this.Y;
        if (ho8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ho8Var.p) {
                ho8Var = ho8Var.i(false);
                this.Y = ho8Var;
            }
            this.Y = ho8Var.h(i);
        }
    }

    public final void p(int i) {
        ho8 ho8Var = this.Y;
        A0(i, ho8Var.n, ho8Var.m, ho8Var.l);
    }

    public final void p0(bpc bpcVar) {
        qj9[] qj9VarArr;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, bpcVar);
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, bpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        qj9[] qj9VarArr;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 2) {
                byte b = qj9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = qj9Var.c;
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

    public final void r(c07 c07Var) {
        f07 f07Var = this.H;
        d07 d07Var = f07Var.l;
        if (d07Var != null && d07Var.a == c07Var) {
            f07Var.r(this.n0);
            C();
            return;
        }
        d07 d07Var2 = f07Var.m;
        if (d07Var2 != null && d07Var2.a == c07Var) {
            D();
        }
    }

    public final void r0(float f) {
        qj9[] qj9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = qj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        c94 c94Var = new c94(0, iOException, i);
        d07 d07Var = this.H.i;
        if (d07Var != null) {
            c94Var = c94Var.a(d07Var.g.a);
        }
        jqd.d("ExoPlayerImplInternal", "Playback error", c94Var);
        v0(false, false);
        this.Y = this.Y.f(c94Var);
    }

    public final boolean s0() {
        ho8 ho8Var = this.Y;
        if (ho8Var.l && ho8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        z57 z57Var;
        long d;
        d07 d07Var = this.H.l;
        if (d07Var == null) {
            z57Var = this.Y.b;
        } else {
            z57Var = d07Var.g.a;
        }
        boolean equals = this.Y.k.equals(z57Var);
        if (!equals) {
            this.Y = this.Y.c(z57Var);
        }
        ho8 ho8Var = this.Y;
        if (d07Var == null) {
            d = ho8Var.s;
        } else {
            d = d07Var.d();
        }
        ho8Var.q = d;
        ho8 ho8Var2 = this.Y;
        ho8Var2.r = o(ho8Var2.q);
        if ((!equals || z) && d07Var != null && d07Var.e) {
            y0(d07Var.g.a, d07Var.o);
        }
    }

    public final boolean t0(h2c h2cVar, z57 z57Var) {
        if (!z57Var.c() && !h2cVar.p()) {
            int i = h2cVar.g(z57Var.a, this.w).c;
            g2c g2cVar = this.s;
            h2cVar.n(i, g2cVar);
            if (g2cVar.a() && g2cVar.h && g2cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.h2c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.u(h2c, boolean):void");
    }

    public final void u0() {
        d07 d07Var = this.H.i;
        if (d07Var != null) {
            jcc jccVar = d07Var.o;
            int i = 0;
            while (true) {
                qj9[] qj9VarArr = this.a;
                if (i < qj9VarArr.length) {
                    if (jccVar.q(i)) {
                        qj9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(c07 c07Var) {
        d07 d07Var;
        aa4 aa4Var;
        f07 f07Var = this.H;
        d07 d07Var2 = f07Var.l;
        bf3 bf3Var = this.y;
        if (d07Var2 != null && d07Var2.a == c07Var) {
            d07Var2.getClass();
            if (!d07Var2.e) {
                float f = bf3Var.e().a;
                ho8 ho8Var = this.Y;
                d07Var2.f(f, ho8Var.a, ho8Var.l);
            }
            y0(d07Var2.g.a, d07Var2.o);
            if (d07Var2 == f07Var.i) {
                Q(d07Var2.g.b, true);
                k7f.p(!z());
                k(f07Var.d().e(), new boolean[this.a.length]);
                a0(d07Var2);
                ho8 ho8Var2 = this.Y;
                z57 z57Var = ho8Var2.b;
                long j = d07Var2.g.b;
                aa4Var = this;
                aa4Var.Y = x(z57Var, j, ho8Var2.c, j, false, 5);
            } else {
                aa4Var = this;
            }
            aa4Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < f07Var.q.size()) {
                d07Var = (d07) f07Var.q.get(i);
                if (d07Var.a == c07Var) {
                    break;
                }
                i++;
            } else {
                d07Var = null;
                break;
            }
        }
        if (d07Var != null) {
            k7f.p(!d07Var.e);
            float f2 = bf3Var.e().a;
            ho8 ho8Var3 = this.Y;
            d07Var.f(f2, ho8Var3.a, ho8Var3.l);
            d07 d07Var3 = f07Var.m;
            if (d07Var3 != null && d07Var3.a == c07Var) {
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
        cp8 cp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(cp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(cp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(io8 io8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(io8Var);
        }
        float f2 = io8Var.a;
        d07 d07Var = this.H.i;
        while (true) {
            i = 0;
            if (d07Var == null) {
                break;
            }
            ca4[] ca4VarArr = (ca4[]) d07Var.o.d;
            int length = ca4VarArr.length;
            while (i < length) {
                ca4 ca4Var = ca4VarArr[i];
                if (ca4Var != null) {
                    ca4Var.q(f2);
                }
                i++;
            }
            d07Var = d07Var.m;
        }
        qj9[] qj9VarArr = this.a;
        int length2 = qj9VarArr.length;
        while (i < length2) {
            qj9 qj9Var = qj9VarArr[i];
            float f3 = io8Var.a;
            qj9Var.a.E(f, f3);
            ei0 ei0Var = qj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        qj9[] qj9VarArr;
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (qj9 qj9Var : this.a) {
            ei0 ei0Var = qj9Var.c;
            ei0 ei0Var2 = qj9Var.a;
            if (qj9.k(ei0Var2)) {
                qj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                qj9.b(ei0Var);
            }
        }
    }

    public final ho8 x(z57 z57Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        ii9 ii9Var;
        d07 d07Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && z57Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        ho8 ho8Var = this.Y;
        acc accVar = ho8Var.h;
        jcc jccVar = ho8Var.i;
        List list = ho8Var.j;
        if (this.I.l) {
            d07 d07Var2 = this.H.i;
            if (d07Var2 == null) {
                accVar = acc.d;
                jccVar = this.e;
            } else {
                accVar = d07Var2.n;
                jccVar = d07Var2.o;
            }
            ca4[] ca4VarArr = (ca4[]) jccVar.d;
            ?? qu5Var = new qu5(4);
            boolean z6 = false;
            for (ca4 ca4Var : ca4VarArr) {
                if (ca4Var != null) {
                    km7 km7Var = ca4Var.i(0).m;
                    if (km7Var == null) {
                        qu5Var.c(new km7(new im7[0]));
                    } else {
                        qu5Var.c(km7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                ii9Var = qu5Var.f();
            } else {
                wu5 wu5Var = yu5.b;
                ii9Var = ii9.e;
            }
            list = ii9Var;
            if (d07Var2 != null) {
                e07 e07Var = d07Var2.g;
                if (e07Var.d != j2) {
                    d07Var2.g = e07Var.a(j2);
                }
            }
            qj9[] qj9VarArr = this.a;
            if (!z() && (d07Var = this.H.i) != null) {
                jcc jccVar2 = d07Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < qj9VarArr.length) {
                        if (jccVar2.q(i2)) {
                            if (qj9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((pj9[]) jccVar2.c)[i2].a != 0) {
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
        } else if (!z57Var.equals(ho8Var.b)) {
            accVar = acc.d;
            jccVar = this.e;
            wu5 wu5Var2 = yu5.b;
            list = ii9.e;
        }
        jcc jccVar3 = jccVar;
        List list2 = list;
        acc accVar2 = accVar;
        if (z) {
            x94 x94Var = this.Z;
            if (x94Var.d && x94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                k7f.f(z3);
            } else {
                x94Var.a = true;
                x94Var.d = true;
                x94Var.e = i;
            }
        }
        ho8 ho8Var2 = this.Y;
        return ho8Var2.d(z57Var, j, j2, j3, o(ho8Var2.q), accVar2, jccVar3, list2);
    }

    public final void x0() {
        boolean z;
        d07 d07Var = this.H.l;
        if (!this.f0 && (d07Var == null || !d07Var.a.d())) {
            z = false;
        } else {
            z = true;
        }
        ho8 ho8Var = this.Y;
        if (z != ho8Var.g) {
            this.Y = ho8Var.b(z);
        }
    }

    public final void y0(defpackage.z57 r9, defpackage.jcc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.y0(z57, jcc):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            f07 f07Var = this.H;
            if (f07Var.i != f07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        m67 m67Var = this.I;
        m67Var.getClass();
        ArrayList arrayList = m67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        k7f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((l67) arrayList.get(i3)).a.t((kz6) list.get(i3 - i));
        }
        u(m67Var.b(), false);
    }
}
