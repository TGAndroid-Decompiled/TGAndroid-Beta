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
public final class ba4 implements Handler.Callback, e07, fpc {
    public static final long x0 = smc.i0(10000);
    public final ArrayList E;
    public final crb F;
    public final i94 G;
    public final i07 H;
    public final p67 I;
    public final ye3 J;
    public final short K;
    public final fp8 L;
    public final boolean M;
    public final zc3 N;
    public final erb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public b8a S;
    public f4a T;
    public boolean U;
    public boolean V;
    public aa4 W;
    public int X;
    public ko8 Y;
    public y94 Z;
    public final tj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final ncc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final erb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public aa4 m0;
    public final cwf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public d94 r0;
    public final k2c s;
    public long s0;
    public f94 t0;
    public long u0;
    public boolean v0;
    public final i2c w;
    public float w0;
    public final long x;
    public final bf3 y;

    public ba4(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, ncc nccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, b8a b8aVar, ye3 ye3Var, long j, boolean z2, Looper looper, crb crbVar, i94 i94Var, fp8 fp8Var, final fpc fpcVar, boolean z3) {
        f94 f94Var = f94.a;
        this.u0 = -9223372036854775807L;
        this.G = i94Var;
        this.d = hg3Var;
        this.e = nccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = b8aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = crbVar;
        this.L = fp8Var;
        this.t0 = f94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = f4a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        h2c h2cVar = l2c.a;
        ko8 k = ko8.k(nccVar);
        this.Y = k;
        this.Z = new y94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new tj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = fp8Var;
            ei0Var.h = crbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = fp8Var;
                ei0Var3.h = crbVar;
                z4 = true;
            }
            this.a[i2] = new tj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, crbVar);
        this.E = new ArrayList();
        this.s = new k2c();
        this.w = new i2c();
        o7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        erb a = crbVar.a(looper, null);
        this.O = a;
        this.H = new i07(zc3Var, a, new hx3(this, (byte) 15), ei0VarArr.length);
        this.I = new p67(this, zc3Var, a, fp8Var, gd3Var);
        cwf cwfVar = new cwf((byte) 2);
        this.n = cwfVar;
        Looper p = cwfVar.p();
        this.r = p;
        erb a2 = crbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new fpc() {
            @Override
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                fpcVar.b(j2, j3, is4Var, mediaFormat);
                ba4.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new u94(this)).b();
    }

    public static Pair S(l2c l2cVar, aa4 aa4Var, boolean z, int i, boolean z2, k2c k2cVar, i2c i2cVar) {
        l2c l2cVar2;
        int T;
        l2c l2cVar3 = aa4Var.a;
        if (!l2cVar.p()) {
            if (l2cVar3.p()) {
                l2cVar2 = l2cVar;
            } else {
                l2cVar2 = l2cVar3;
            }
            try {
                Pair i2 = l2cVar2.i(k2cVar, i2cVar, aa4Var.b, aa4Var.c);
                if (!l2cVar.equals(l2cVar2)) {
                    if (l2cVar.b(i2.first) != -1) {
                        if (l2cVar2.g(i2.first, i2cVar).f && l2cVar2.m(i2cVar.c, k2cVar, 0L).m == l2cVar2.b(i2.first)) {
                            return l2cVar.i(k2cVar, i2cVar, l2cVar.g(i2.first, i2cVar).c, aa4Var.c);
                        }
                    } else if (z && (T = T(k2cVar, i2cVar, i, z2, i2.first, l2cVar2, l2cVar)) != -1) {
                        return l2cVar.i(k2cVar, i2cVar, T, -9223372036854775807L);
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

    public static int T(k2c k2cVar, i2c i2cVar, int i, boolean z, Object obj, l2c l2cVar, l2c l2cVar2) {
        k2c k2cVar2 = k2cVar;
        l2c l2cVar3 = l2cVar;
        Object obj2 = l2cVar3.m(l2cVar3.g(obj, i2cVar).c, k2cVar, 0L).a;
        for (int i2 = 0; i2 < l2cVar2.o(); i2++) {
            if (l2cVar2.m(i2, k2cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = l2cVar3.b(obj);
        int h = l2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            l2c l2cVar4 = l2cVar3;
            int d = l2cVar4.d(b, i2cVar, k2cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = l2cVar2.b(l2cVar4.l(d));
            i4++;
            l2cVar3 = l2cVar4;
            b = d;
            k2cVar2 = k2cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return l2cVar2.f(i3, i2cVar, false).c;
    }

    public static boolean y(g07 g07Var) {
        a2a[] a2aVarArr;
        long g;
        if (g07Var != null) {
            try {
                es6 es6Var = g07Var.a;
                if (!g07Var.e) {
                    es6Var.k();
                } else {
                    for (a2a a2aVar : g07Var.c) {
                        if (a2aVar != null) {
                            a2aVar.b();
                        }
                    }
                }
                if (!g07Var.e) {
                    g = 0;
                } else {
                    g = es6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, c67 c67Var) {
        i07 i07Var = this.H;
        g07 g07Var = i07Var.k[i];
        if (g07Var != null && g07Var.g.a.equals(c67Var)) {
            return this.a[i].h(i07Var.k[i]);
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
        ko8 ko8Var = this.Y;
        if (ko8Var.l != z2 || ko8Var.n != i2 || ko8Var.m != i3) {
            this.Y = ko8Var.e(i3, i2, z2);
            D0(false, false);
            i07 i07Var = this.H;
            for (g07 g07Var = i07Var.i; g07Var != null; g07Var = g07Var.m) {
                for (da4 da4Var : (da4[]) g07Var.o.d) {
                    if (da4Var != null) {
                        da4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                ko8 ko8Var2 = this.Y;
                if (ko8Var2.p) {
                    this.Y = ko8Var2.i(false);
                }
                i07Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            erb erbVar = this.h;
            if (i4 == 3) {
                bf3 bf3Var = this.y;
                bf3Var.b = true;
                ((gh2) bf3Var.c).c();
                u0();
                erbVar.h(2);
            } else if (i4 == 2) {
                erbVar.h(2);
            }
        }
    }

    public final boolean B() {
        g07 g07Var = this.H.i;
        long j = g07Var.g.e;
        if (g07Var.e) {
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
        g07 g07Var = this.H.i;
        if (g07Var != null) {
            if (g07Var.e) {
                j = g07Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!g07Var.g()) {
                    this.H.s(g07Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    ko8 ko8Var = this.Y;
                    this.Y = x(ko8Var.b, j, ko8Var.c, j, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) bf3Var.e).n == 2) && (((ei0) bf3Var.e).o() || (!z && !((ei0) bf3Var.e).m())))) {
                    ct6 ct6Var = (ct6) bf3Var.f;
                    ct6Var.getClass();
                    long f2 = ct6Var.f();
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
                    lo8 e = ct6Var.e();
                    if (!e.equals((lo8) gh2Var.e)) {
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
                long j5 = f3 - g07Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ko8 ko8Var2 = this.Y;
                    ko8Var2.a.b(ko8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        rfc.e();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        rfc.e();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    ko8 ko8Var3 = this.Y;
                    this.Y = x(ko8Var3.b, j5, ko8Var3.c, j5, z2, 6);
                } else {
                    ko8 ko8Var4 = this.Y;
                    ko8Var4.s = j5;
                    ko8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ko8 ko8Var5 = this.Y;
            ko8Var5.r = o(ko8Var5.q);
            ko8 ko8Var6 = this.Y;
            if (ko8Var6.l && ko8Var6.e == 3 && t0(ko8Var6.a, ko8Var6.b)) {
                ko8 ko8Var7 = this.Y;
                float f4 = 1.0f;
                if (ko8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(ko8Var7.a, ko8Var7.b.a, ko8Var7.s);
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
                            float T = (float) smc.T(j3);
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
                            j4 = smc.j(l - (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f), ye3Var.h, j9);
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
                            f4 = smc.h((f * ((float) j12)) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        lo8 lo8Var = new lo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(lo8Var);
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
            g07 g07Var = this.H.l;
            if (!g07Var.e) {
                g = 0;
            } else {
                g = g07Var.a.g();
            }
            long o = o(g);
            g07 g07Var2 = this.H.i;
            if (t0(this.Y.a, g07Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            fp8 fp8Var = this.L;
            l2c l2cVar = this.Y.a;
            c67 c67Var = g07Var.g.a;
            float f = this.y.e().a;
            boolean z4 = this.Y.l;
            ah6 ah6Var = new ah6(fp8Var, l2cVar, c67Var, o, f, this.d0, j);
            c = this.f.c(ah6Var);
            g07 g07Var3 = this.H.i;
            if (!c && g07Var3.e && o < 500000 && this.x > 0) {
                g07Var3.a.n(this.Y.s);
                c = this.f.c(ah6Var);
            }
        }
        this.f0 = c;
        if (c) {
            g07 g07Var4 = this.H.l;
            g07Var4.getClass();
            rh6 rh6Var = new rh6();
            rh6Var.a = this.n0 - g07Var4.p;
            float f2 = this.y.e().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            o7f.f(z);
            rh6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            o7f.f(z2);
            rh6Var.c = j2;
            sh6 sh6Var = new sh6(rh6Var);
            if (g07Var4.m == null) {
                z3 = true;
            }
            o7f.p(z3);
            g07Var4.a.u(sh6Var);
        }
        x0();
    }

    public final void C0(l2c l2cVar, c67 c67Var, l2c l2cVar2, c67 c67Var2, long j, boolean z) {
        Object obj;
        lo8 lo8Var;
        boolean t0 = t0(l2cVar, c67Var);
        Object obj2 = c67Var.a;
        if (!t0) {
            if (c67Var.c()) {
                lo8Var = lo8.d;
            } else {
                lo8Var = this.Y.o;
            }
            bf3 bf3Var = this.y;
            if (!bf3Var.e().equals(lo8Var)) {
                this.h.g(16);
                bf3Var.b(lo8Var);
                w(this.Y.o, lo8Var.a, false, false);
                return;
            }
            return;
        }
        i2c i2cVar = this.w;
        int i = l2cVar.g(obj2, i2cVar).c;
        k2c k2cVar = this.s;
        l2cVar.n(i, k2cVar);
        hz6 hz6Var = k2cVar.i;
        String str = smc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = smc.T(hz6Var.a);
        ye3Var.f = smc.T(hz6Var.b);
        ye3Var.g = smc.T(hz6Var.c);
        float f = hz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = hz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(l2cVar, obj2, j);
            ye3Var.a();
            return;
        }
        Object obj3 = k2cVar.a;
        if (!l2cVar2.p()) {
            obj = l2cVar2.m(l2cVar2.g(c67Var2.a, i2cVar).c, k2cVar, 0L).a;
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
        i07 i07Var = this.H;
        i07Var.p();
        g07 g07Var = i07Var.m;
        if (g07Var != null) {
            es6 es6Var = g07Var.a;
            if ((!g07Var.d || g07Var.e) && !es6Var.d()) {
                l2c l2cVar = this.Y.a;
                if (g07Var.e) {
                    es6Var.v();
                }
                for (ze3 ze3Var : this.f.o.values()) {
                    if (ze3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!g07Var.d) {
                    long j = g07Var.g.b;
                    g07Var.d = true;
                    es6Var.q(this, j);
                    return;
                }
                rh6 rh6Var = new rh6();
                rh6Var.a = this.n0 - g07Var.p;
                float f = this.y.e().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                o7f.f(z);
                rh6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                o7f.f(z2);
                rh6Var.c = j2;
                sh6 sh6Var = new sh6(rh6Var);
                if (g07Var.m != null) {
                    z3 = false;
                }
                o7f.p(z3);
                es6Var.u(sh6Var);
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
        ko8 ko8Var = this.Y;
        boolean z3 = y94Var.a;
        if (y94Var.b != ko8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        y94Var.a = z4;
        y94Var.b = ko8Var;
        if (z4) {
            if (!ko8Var.a.p()) {
                ko8 ko8Var2 = this.Y;
                if (ko8Var2.a.b(ko8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                ko8 ko8Var3 = this.Y;
                o7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ko8Var3.b.a, ko8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            y94 y94Var2 = this.Z;
            r94 r94Var = this.G.b;
            r94Var.j.e(new a34(r94Var, y94Var2, (byte) 7));
            this.Z = new y94(this.Y);
        }
    }

    public final void F(int i) {
        tj9 tj9Var = this.a[i];
        try {
            g07 g07Var = this.H.i;
            g07Var.getClass();
            ei0 d = tj9Var.d(g07Var);
            d.getClass();
            a2a a2aVar = d.r;
            a2aVar.getClass();
            a2aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = tj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            ncc nccVar = this.H.i.o;
            nqd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((da4[]) nccVar.d)[i].n())), e);
            ncc nccVar2 = new ncc((sj9[]) ((sj9[]) nccVar.c).clone(), (da4[]) ((da4[]) nccVar.d).clone(), (pcc) nccVar.e, (ty4) nccVar.f);
            ((sj9[]) nccVar2.c)[i] = null;
            ((da4[]) nccVar2.d)[i] = null;
            h(i);
            g07 g07Var2 = this.H.i;
            g07Var2.a(nccVar2, this.Y.s, false, new boolean[g07Var2.j.length]);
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
        l2c b;
        this.Z.a(1);
        int i = x94Var.a;
        int i2 = x94Var.b;
        int i3 = x94Var.c;
        cua cuaVar = x94Var.d;
        p67 p67Var = this.I;
        ArrayList arrayList = p67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        p67Var.k = cuaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((o67) arrayList.get(min)).d;
            smc.S(i, i2, i3, arrayList);
            while (min <= max) {
                o67 o67Var = (o67) arrayList.get(min);
                o67Var.d = i4;
                i4 += o67Var.a.o.e.o();
                min++;
            }
            b = p67Var.b();
        } else {
            b = p67Var.b();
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
        o7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        af3Var.p = id;
        fp8 fp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
        if (ze3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(fp8Var, obj);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var2 = (ze3) concurrentHashMap.get(fp8Var);
        ze3Var2.getClass();
        Integer num = (Integer) af3Var.n.get(fp8Var.a);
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
        ko8 ko8Var = this.Y;
        boolean z2 = ko8Var.l;
        A0(this.Q.c(ko8Var.e, z2), ko8Var.n, ko8Var.m, z2);
        p67 p67Var = this.I;
        ArrayList arrayList = p67Var.c;
        o7f.p(!p67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            o67 o67Var = (o67) arrayList.get(i3);
            p67Var.e(o67Var);
            p67Var.h.add(o67Var);
        }
        p67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        fya fyaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            fp8 fp8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(fp8Var);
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
                o7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fyaVar = hg3Var.i) != null) {
                fyaVar.e();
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
            tj9 tj9Var = this.a[i];
            ei0 ei0Var2 = tj9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
            ei0Var2.t();
            tj9Var.e = false;
            ei0 ei0Var3 = tj9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                o7f.p(z2);
                ei0Var3.t();
                tj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, cua cuaVar) {
        boolean z = true;
        this.Z.a(1);
        p67 p67Var = this.I;
        p67Var.getClass();
        if (i < 0 || i > i2 || i2 > p67Var.c.size()) {
            z = false;
        }
        o7f.f(z);
        p67Var.k = cuaVar;
        p67Var.f(i, i2);
        u(p67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        g07 g07Var = this.H.i;
        if (g07Var != null && g07Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        i07 i07Var;
        long j2;
        tj9[] tj9VarArr;
        da4[] da4VarArr;
        g07 g07Var = this.H.i;
        if (g07Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = g07Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((gh2) this.y.c).a(j3);
        for (tj9 tj9Var : this.a) {
            long j4 = this.n0;
            ei0 d = tj9Var.d(g07Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (g07 g07Var2 = i07Var.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            for (da4 da4Var : (da4[]) g07Var2.o.d) {
                if (da4Var != null) {
                    da4Var.s();
                }
            }
        }
    }

    public final void R(l2c l2cVar, l2c l2cVar2) {
        if (l2cVar.p() && l2cVar2.p()) {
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
        tj9[] tj9VarArr;
        g07 g07Var;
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
        for (tj9 tj9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = tj9Var.c;
            ei0 ei0Var2 = tj9Var.a;
            if (tj9.k(ei0Var2)) {
                j2 = ei0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.j(j5, j6));
            }
            j3 = Math.min(j3, smc.i0(j2));
        }
        if (this.Y.m()) {
            g07 g07Var2 = this.H.i;
            if (g07Var2 != null) {
                g07Var = g07Var2.m;
            } else {
                g07Var = null;
            }
            if (g07Var != null) {
                if ((((float) smc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) g07Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        c67 c67Var = this.H.i.g.a;
        long X = X(c67Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ko8 ko8Var = this.Y;
            this.Y = x(c67Var, X, ko8Var.c, ko8Var.d, z, 5);
        }
    }

    public final void W(defpackage.aa4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.W(aa4):void");
    }

    public final long X(c67 c67Var, long j, boolean z, boolean z2) {
        i07 i07Var;
        tj9[] tj9VarArr;
        boolean z3;
        tj9[] tj9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        g07 g07Var = this.H.i;
        g07 g07Var2 = g07Var;
        while (g07Var2 != null && !c67Var.equals(g07Var2.g.a)) {
            g07Var2 = g07Var2.m;
        }
        if (z || g07Var != g07Var2 || (g07Var2 != null && g07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (g07Var2 != null) {
                while (true) {
                    i07Var = this.H;
                    if (i07Var.i == g07Var2) {
                        break;
                    }
                    i07Var.a();
                }
                i07Var.s(g07Var2);
                g07Var2.p = 1000000000000L;
                o7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
            }
        }
        g();
        if (this.U) {
            for (tj9 tj9Var : this.a) {
                if (tj9Var.j() && ((b = tj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        i07 i07Var2 = this.H;
        if (g07Var2 != null) {
            i07Var2.s(g07Var2);
            if (!g07Var2.e) {
                g07Var2.g = g07Var2.g.b(j, -9223372036854775807L);
            } else if (g07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && g07Var2.g.a.equals(this.Y.b)) {
                        long j2 = g07Var2.p + j;
                        boolean z5 = true;
                        for (tj9 tj9Var2 : this.a) {
                            if (tj9Var2.j()) {
                                ei0 d = tj9Var2.d(g07Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            es6 es6Var = g07Var2.a;
                            long j3 = this.Y.s;
                            b8a b8aVar = b8a.e;
                            if (es6Var.h(j3, b8aVar) == g07Var2.a.h(j, b8aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = g07Var2.a.m(j);
                g07Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            i07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(jp8 jp8Var) {
        jp8Var.getClass();
        erb erbVar = this.h;
        if (jp8Var.e == this.r) {
            synchronized (jp8Var) {
            }
            try {
                jp8Var.a.d(jp8Var.c, jp8Var.d);
                jp8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                erbVar.h(2);
                return;
            } catch (Throwable th) {
                jp8Var.a(true);
                throw th;
            }
        }
        erbVar.c(15, jp8Var).b();
    }

    public final void Z(jp8 jp8Var) {
        Looper looper = jp8Var.e;
        if (!looper.getThread().isAlive()) {
            nqd.f("TAG", "Trying to send message on a dead thread.");
            jp8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new wy3(this, jp8Var));
    }

    @Override
    public final void a(f07 f07Var) {
        this.h.c(8, f07Var).b();
    }

    public final void a0(g07 g07Var) {
        for (int i = 0; i < this.a.length; i++) {
            g07Var.h[i] = true;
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
    public final void c(lha lhaVar) {
        this.h.c(9, (f07) lhaVar).b();
    }

    public final void c0(int i) {
        tj9[] tj9VarArr;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(w94 w94Var, int i) {
        this.Z.a(1);
        p67 p67Var = this.I;
        if (i == -1) {
            i = p67Var.c.size();
        }
        u(p67Var.a(i, w94Var.a, w94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (tj9 tj9Var : this.a) {
                    tj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        tj9[] tj9VarArr;
        f4a f4aVar;
        for (tj9 tj9Var : this.a) {
            if (this.U) {
                f4aVar = this.T;
            } else {
                f4aVar = null;
            }
            tj9Var.a.d(18, f4aVar);
            ei0 ei0Var = tj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, f4aVar);
            }
        }
    }

    public final void e0(u94 u94Var) {
        tj9[] tj9VarArr;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, u94Var);
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, u94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (tj9 tj9Var : this.a) {
                if (tj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(w94 w94Var) {
        this.Z.a(1);
        int i = w94Var.c;
        cua cuaVar = w94Var.b;
        ArrayList arrayList = w94Var.a;
        if (i != -1) {
            this.m0 = new aa4(new op8(arrayList, cuaVar), w94Var.c, w94Var.d);
        }
        p67 p67Var = this.I;
        ArrayList arrayList2 = p67Var.c;
        p67Var.f(0, arrayList2.size());
        u(p67Var.a(arrayList2.size(), arrayList, cuaVar), false);
    }

    public final void g() {
        tj9[] tj9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && f()) {
            for (tj9 tj9Var : this.a) {
                int c = tj9Var.c();
                bf3 bf3Var = this.y;
                if (tj9Var.g()) {
                    byte b = tj9Var.d;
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
                            ei0Var = tj9Var.a;
                        } catch (RuntimeException e) {
                            nqd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = tj9Var.c;
                        ei0Var.getClass();
                    }
                    tj9Var.a(ei0Var, bf3Var);
                    try {
                        tj9Var.l(z);
                    } catch (RuntimeException e2) {
                        nqd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    tj9Var.d = b2;
                }
                this.l0 -= c - tj9Var.c();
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
        tj9[] tj9VarArr = this.a;
        int c = tj9VarArr[i].c();
        tj9 tj9Var = tj9VarArr[i];
        ei0 ei0Var = tj9Var.a;
        bf3 bf3Var = this.y;
        tj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = tj9Var.c;
        if (ei0Var2 != null) {
            byte b = tj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            tj9Var.a(ei0Var2, bf3Var);
            tj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = tj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        tj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(lo8 lo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(lo8Var);
        lo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        erb erbVar;
        int i2;
        g07 g07Var;
        c67 c67Var;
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
                    h0((lo8) message.obj);
                    break;
                case 5:
                    this.S = (b8a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((f07) message.obj);
                    break;
                case 9:
                    r((f07) message.obj);
                    break;
                case 10:
                    this.d.i((mcc) message.obj);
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
                    Y((jp8) message.obj);
                    break;
                case 15:
                    Z((jp8) message.obj);
                    break;
                case 16:
                    lo8 lo8Var = (lo8) message.obj;
                    w(lo8Var, lo8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (cua) message.obj);
                    break;
                case 21:
                    n0((cua) message.obj);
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
                    p0((fpc) message.obj);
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
                    l0((f4a) message.obj);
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
            i07 i07Var = this.H;
            if (b == 1 && e.r == null) {
                tj9 tj9Var = this.a[e.f];
                g07 g07Var2 = i07Var.i;
                while (true) {
                    if (g07Var2 != null) {
                        if (tj9Var.i(g07Var2)) {
                            break;
                        }
                        g07Var2 = g07Var2.m;
                    } else {
                        g07Var2 = i07Var.d();
                        break;
                    }
                }
                if (g07Var2 != null) {
                    e = e.a(g07Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            erb erbVar2 = this.h;
            if (b2 == 1 && (c67Var = e.r) != null && A(i5, c67Var)) {
                this.v0 = true;
                g();
                g07 k = i07Var.k(i5);
                g07 g07Var3 = i07Var.i;
                if (g07Var3 != k) {
                    while (g07Var3 != null) {
                        g07 g07Var4 = g07Var3.m;
                        if (g07Var4 == k) {
                            break;
                        }
                        g07Var3 = g07Var4;
                    }
                }
                i07Var.s(g07Var3);
                if (this.Y.e != 4) {
                    C();
                    erbVar2.h(2);
                }
            } else {
                d94 d94Var = this.r0;
                if (d94Var != null) {
                    d94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && i07Var.i != i07Var.f()) {
                    g07 g07Var5 = i07Var.i;
                    while (true) {
                        if (g07Var5 != null) {
                            if (g07Var5.g.a.equals(e.r)) {
                                break;
                            }
                            g07Var5 = g07Var5.m;
                        } else {
                            g07Var5 = i07Var.d();
                            break;
                        }
                    }
                    while (true) {
                        g07Var = i07Var.i;
                        if (g07Var == g07Var5) {
                            break;
                        }
                        i07Var.a();
                    }
                    o7f.k(g07Var);
                    E(message.what);
                    h07 h07Var = g07Var.g;
                    c67 c67Var2 = h07Var.a;
                    long j = h07Var.b;
                    erbVar = erbVar2;
                    this.Y = x(c67Var2, j, h07Var.d, j, true, 0);
                } else {
                    erbVar = erbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    nqd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    drb c = erbVar.c(25, e);
                    Handler handler = erbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    nqd.d("ExoPlayerImplInternal", "Playback error", e);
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
            nqd.d("ExoPlayerImplInternal", "Playback error", d94Var2);
            v0(true, false);
            this.Y = this.Y.f(d94Var2);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (y68 e7) {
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
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.getClass();
        f94Var.getClass();
        if (!i07Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < i07Var.q.size(); i++) {
                ((g07) i07Var.q.get(i)).i();
            }
            i07Var.q = arrayList;
            i07Var.m = null;
            i07Var.p();
        }
    }

    public final void j(g07 g07Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        tj9 tj9Var = this.a[i];
        boolean j2 = tj9Var.j();
        ei0 ei0Var = tj9Var.a;
        if (!j2) {
            if (g07Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            ncc nccVar = g07Var.o;
            sj9 sj9Var = ((sj9[]) nccVar.c)[i];
            da4 da4Var = ((da4[]) nccVar.d)[i];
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
            a2a a2aVar = g07Var.c[i];
            long j3 = g07Var.p;
            c67 c67Var = g07Var.g.a;
            ei0 ei0Var2 = tj9Var.c;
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
            byte b = tj9Var.d;
            bf3 bf3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                tj9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                o7f.p(z6);
                ei0Var2.d = sj9Var;
                ei0Var2.H = c67Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(is4VarArr, a2aVar, j, j3, c67Var);
                ei0Var2.D(j, z4, true);
                bf3Var.i(ei0Var2);
            } else {
                tj9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                o7f.p(z5);
                ei0Var.d = sj9Var;
                ei0Var.H = c67Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(is4VarArr, a2aVar, j, j3, c67Var);
                ei0Var.D(j, z4, true);
                bf3Var.i(ei0Var);
            }
            v94 v94Var = new v94(this);
            ei0 d = tj9Var.d(g07Var);
            d.getClass();
            d.d(11, v94Var);
            if (z3 && z2) {
                tj9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.g = i;
        int w = i07Var.w(l2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        tj9[] tj9VarArr;
        ba4 ba4Var;
        long j2;
        o7f.p(!z());
        g07 d = this.H.d();
        ncc nccVar = d.o;
        int i = 0;
        while (true) {
            tj9VarArr = this.a;
            if (i >= tj9VarArr.length) {
                break;
            }
            if (!nccVar.q(i)) {
                tj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < tj9VarArr.length) {
            if (nccVar.q(i2) && !tj9VarArr[i2].i(d)) {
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
            erb erbVar = this.h;
            if (aa4Var != null && this.V && !erbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            erbVar.g(37);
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

    public final long l(l2c l2cVar, Object obj, long j) {
        i2c i2cVar = this.w;
        int i = l2cVar.g(obj, i2cVar).c;
        k2c k2cVar = this.s;
        l2cVar.n(i, k2cVar);
        if (k2cVar.e == -9223372036854775807L || !k2cVar.a() || !k2cVar.h) {
            return -9223372036854775807L;
        }
        return smc.T(smc.E(k2cVar.f) - k2cVar.e) - (j + i2cVar.e);
    }

    public final void l0(f4a f4aVar) {
        this.T = f4aVar;
        e();
    }

    public final Pair m(l2c l2cVar) {
        long j = 0;
        if (l2cVar.p()) {
            return Pair.create(ko8.u, 0L);
        }
        int a = l2cVar.a(this.h0);
        Pair i = l2cVar.i(this.s, this.w, a, -9223372036854775807L);
        c67 u = this.H.u(this.Y, l2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            i2c i2cVar = this.w;
            l2cVar.g(obj, i2cVar);
            if (u.c == i2cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        l2c l2cVar = this.Y.a;
        i07 i07Var = this.H;
        i07Var.h = z;
        int w = i07Var.w(l2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(g07 g07Var, int i) {
        if (g07Var == null) {
            return 0L;
        }
        if (g07Var.e) {
            tj9[] tj9VarArr = this.a;
            if (tj9VarArr[i].i(g07Var)) {
                ei0 d = tj9VarArr[i].d(g07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return g07Var.p;
    }

    public final void n0(cua cuaVar) {
        this.Z.a(1);
        p67 p67Var = this.I;
        int size = p67Var.c.size();
        if (cuaVar.c() != size) {
            cuaVar = cuaVar.a().b(0, size);
        }
        p67Var.k = cuaVar;
        u(p67Var.b(), false);
    }

    public final long o(long j) {
        g07 g07Var = this.H.l;
        if (g07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - g07Var.p));
    }

    public final void o0(int i) {
        ko8 ko8Var = this.Y;
        if (ko8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ko8Var.p) {
                ko8Var = ko8Var.i(false);
                this.Y = ko8Var;
            }
            this.Y = ko8Var.h(i);
        }
    }

    public final void p(int i) {
        ko8 ko8Var = this.Y;
        A0(i, ko8Var.n, ko8Var.m, ko8Var.l);
    }

    public final void p0(fpc fpcVar) {
        tj9[] tj9VarArr;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, fpcVar);
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, fpcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        tj9[] tj9VarArr;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 2) {
                byte b = tj9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = tj9Var.c;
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

    public final void r(f07 f07Var) {
        i07 i07Var = this.H;
        g07 g07Var = i07Var.l;
        if (g07Var != null && g07Var.a == f07Var) {
            i07Var.r(this.n0);
            C();
            return;
        }
        g07 g07Var2 = i07Var.m;
        if (g07Var2 != null && g07Var2.a == f07Var) {
            D();
        }
    }

    public final void r0(float f) {
        tj9[] tj9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = tj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        d94 d94Var = new d94(0, iOException, i);
        g07 g07Var = this.H.i;
        if (g07Var != null) {
            d94Var = d94Var.a(g07Var.g.a);
        }
        nqd.d("ExoPlayerImplInternal", "Playback error", d94Var);
        v0(false, false);
        this.Y = this.Y.f(d94Var);
    }

    public final boolean s0() {
        ko8 ko8Var = this.Y;
        if (ko8Var.l && ko8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        c67 c67Var;
        long d;
        g07 g07Var = this.H.l;
        if (g07Var == null) {
            c67Var = this.Y.b;
        } else {
            c67Var = g07Var.g.a;
        }
        boolean equals = this.Y.k.equals(c67Var);
        if (!equals) {
            this.Y = this.Y.c(c67Var);
        }
        ko8 ko8Var = this.Y;
        if (g07Var == null) {
            d = ko8Var.s;
        } else {
            d = g07Var.d();
        }
        ko8Var.q = d;
        ko8 ko8Var2 = this.Y;
        ko8Var2.r = o(ko8Var2.q);
        if ((!equals || z) && g07Var != null && g07Var.e) {
            y0(g07Var.g.a, g07Var.o);
        }
    }

    public final boolean t0(l2c l2cVar, c67 c67Var) {
        if (!c67Var.c() && !l2cVar.p()) {
            int i = l2cVar.g(c67Var.a, this.w).c;
            k2c k2cVar = this.s;
            l2cVar.n(i, k2cVar);
            if (k2cVar.a() && k2cVar.h && k2cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.l2c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.u(l2c, boolean):void");
    }

    public final void u0() {
        g07 g07Var = this.H.i;
        if (g07Var != null) {
            ncc nccVar = g07Var.o;
            int i = 0;
            while (true) {
                tj9[] tj9VarArr = this.a;
                if (i < tj9VarArr.length) {
                    if (nccVar.q(i)) {
                        tj9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(f07 f07Var) {
        g07 g07Var;
        ba4 ba4Var;
        i07 i07Var = this.H;
        g07 g07Var2 = i07Var.l;
        bf3 bf3Var = this.y;
        if (g07Var2 != null && g07Var2.a == f07Var) {
            g07Var2.getClass();
            if (!g07Var2.e) {
                float f = bf3Var.e().a;
                ko8 ko8Var = this.Y;
                g07Var2.f(f, ko8Var.a, ko8Var.l);
            }
            y0(g07Var2.g.a, g07Var2.o);
            if (g07Var2 == i07Var.i) {
                Q(g07Var2.g.b, true);
                o7f.p(!z());
                k(i07Var.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
                ko8 ko8Var2 = this.Y;
                c67 c67Var = ko8Var2.b;
                long j = g07Var2.g.b;
                ba4Var = this;
                ba4Var.Y = x(c67Var, j, ko8Var2.c, j, false, 5);
            } else {
                ba4Var = this;
            }
            ba4Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < i07Var.q.size()) {
                g07Var = (g07) i07Var.q.get(i);
                if (g07Var.a == f07Var) {
                    break;
                }
                i++;
            } else {
                g07Var = null;
                break;
            }
        }
        if (g07Var != null) {
            o7f.p(!g07Var.e);
            float f2 = bf3Var.e().a;
            ko8 ko8Var3 = this.Y;
            g07Var.f(f2, ko8Var3.a, ko8Var3.l);
            g07 g07Var3 = i07Var.m;
            if (g07Var3 != null && g07Var3.a == f07Var) {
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
        fp8 fp8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(fp8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(fp8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(lo8 lo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(lo8Var);
        }
        float f2 = lo8Var.a;
        g07 g07Var = this.H.i;
        while (true) {
            i = 0;
            if (g07Var == null) {
                break;
            }
            da4[] da4VarArr = (da4[]) g07Var.o.d;
            int length = da4VarArr.length;
            while (i < length) {
                da4 da4Var = da4VarArr[i];
                if (da4Var != null) {
                    da4Var.q(f2);
                }
                i++;
            }
            g07Var = g07Var.m;
        }
        tj9[] tj9VarArr = this.a;
        int length2 = tj9VarArr.length;
        while (i < length2) {
            tj9 tj9Var = tj9VarArr[i];
            float f3 = lo8Var.a;
            tj9Var.a.E(f, f3);
            ei0 ei0Var = tj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        tj9[] tj9VarArr;
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (tj9 tj9Var : this.a) {
            ei0 ei0Var = tj9Var.c;
            ei0 ei0Var2 = tj9Var.a;
            if (tj9.k(ei0Var2)) {
                tj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                tj9.b(ei0Var);
            }
        }
    }

    public final ko8 x(c67 c67Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        li9 li9Var;
        g07 g07Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && c67Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        ko8 ko8Var = this.Y;
        ecc eccVar = ko8Var.h;
        ncc nccVar = ko8Var.i;
        List list = ko8Var.j;
        if (this.I.l) {
            g07 g07Var2 = this.H.i;
            if (g07Var2 == null) {
                eccVar = ecc.d;
                nccVar = this.e;
            } else {
                eccVar = g07Var2.n;
                nccVar = g07Var2.o;
            }
            da4[] da4VarArr = (da4[]) nccVar.d;
            ?? tu5Var = new tu5(4);
            boolean z6 = false;
            for (da4 da4Var : da4VarArr) {
                if (da4Var != null) {
                    nm7 nm7Var = da4Var.i(0).m;
                    if (nm7Var == null) {
                        tu5Var.c(new nm7(new lm7[0]));
                    } else {
                        tu5Var.c(nm7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                li9Var = tu5Var.f();
            } else {
                zu5 zu5Var = bv5.b;
                li9Var = li9.e;
            }
            list = li9Var;
            if (g07Var2 != null) {
                h07 h07Var = g07Var2.g;
                if (h07Var.d != j2) {
                    g07Var2.g = h07Var.a(j2);
                }
            }
            tj9[] tj9VarArr = this.a;
            if (!z() && (g07Var = this.H.i) != null) {
                ncc nccVar2 = g07Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < tj9VarArr.length) {
                        if (nccVar2.q(i2)) {
                            if (tj9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((sj9[]) nccVar2.c)[i2].a != 0) {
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
        } else if (!c67Var.equals(ko8Var.b)) {
            eccVar = ecc.d;
            nccVar = this.e;
            zu5 zu5Var2 = bv5.b;
            list = li9.e;
        }
        ncc nccVar3 = nccVar;
        List list2 = list;
        ecc eccVar2 = eccVar;
        if (z) {
            y94 y94Var = this.Z;
            if (y94Var.d && y94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o7f.f(z3);
            } else {
                y94Var.a = true;
                y94Var.d = true;
                y94Var.e = i;
            }
        }
        ko8 ko8Var2 = this.Y;
        return ko8Var2.d(c67Var, j, j2, j3, o(ko8Var2.q), eccVar2, nccVar3, list2);
    }

    public final void x0() {
        boolean z;
        g07 g07Var = this.H.l;
        if (!this.f0 && (g07Var == null || !g07Var.a.d())) {
            z = false;
        } else {
            z = true;
        }
        ko8 ko8Var = this.Y;
        if (z != ko8Var.g) {
            this.Y = ko8Var.b(z);
        }
    }

    public final void y0(defpackage.c67 r9, defpackage.ncc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba4.y0(c67, ncc):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            i07 i07Var = this.H;
            if (i07Var.i != i07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        p67 p67Var = this.I;
        p67Var.getClass();
        ArrayList arrayList = p67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        o7f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((o67) arrayList.get(i3)).a.t((nz6) list.get(i3 - i));
        }
        u(p67Var.b(), false);
    }
}
