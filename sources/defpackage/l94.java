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
public final class l94 implements Handler.Callback, pz6, lnc {
    public static final long x0 = wkc.i0(10000);
    public final ArrayList E;
    public final ipb F;
    public final s84 G;
    public final tz6 H;
    public final a67 I;
    public final me3 J;
    public final short K;
    public final jo8 L;
    public final boolean M;
    public final nc3 N;
    public final kpb O;
    public final boolean P;
    public final l10 Q;
    public boolean R;
    public x6a S;
    public c3a T;
    public boolean U;
    public boolean V;
    public k94 W;
    public int X;
    public on8 Y;
    public i94 Z;
    public final ui9[] a;
    public boolean a0;
    public final di0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final vf3 d;
    public boolean d0;
    public final pac e;
    public long e0;
    public final oe3 f;
    public boolean f0;
    public int g0;
    public final kpb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public k94 m0;
    public final duf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public n84 r0;
    public final n0c s;
    public long s0;
    public p84 t0;
    public long u0;
    public boolean v0;
    public final l0c w;
    public float w0;
    public final long x;
    public final pe3 y;

    public l94(Context context, di0[] di0VarArr, di0[] di0VarArr2, vf3 vf3Var, pac pacVar, oe3 oe3Var, uc3 uc3Var, int i, boolean z, nc3 nc3Var, x6a x6aVar, me3 me3Var, long j, boolean z2, Looper looper, ipb ipbVar, s84 s84Var, jo8 jo8Var, final lnc lncVar, boolean z3) {
        p84 p84Var = p84.a;
        this.u0 = -9223372036854775807L;
        this.G = s84Var;
        this.d = vf3Var;
        this.e = pacVar;
        this.f = oe3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = x6aVar;
        this.J = me3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ipbVar;
        this.L = jo8Var;
        this.t0 = p84Var;
        this.N = nc3Var;
        this.w0 = 1.0f;
        this.T = c3a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = oe3Var.m;
        k0c k0cVar = o0c.a;
        on8 k = on8.k(pacVar);
        this.Y = k;
        this.Z = new i94(k);
        this.b = new di0[di0VarArr.length];
        this.c = new boolean[di0VarArr.length];
        vf3Var.getClass();
        this.a = new ui9[di0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < di0VarArr.length; i2++) {
            di0 di0Var = di0VarArr[i2];
            di0Var.e = i2;
            di0Var.f = jo8Var;
            di0Var.h = ipbVar;
            this.b[i2] = di0Var;
            di0 di0Var2 = this.b[i2];
            synchronized (di0Var2.a) {
                di0Var2.J = vf3Var;
            }
            di0 di0Var3 = di0VarArr2[i2];
            if (di0Var3 != null) {
                di0Var3.e = i2;
                di0Var3.f = jo8Var;
                di0Var3.h = ipbVar;
                z4 = true;
            }
            this.a[i2] = new ui9(di0VarArr[i2], di0Var3, i2);
        }
        this.P = z4;
        this.y = new pe3(this, ipbVar);
        this.E = new ArrayList();
        this.s = new n0c();
        this.w = new l0c();
        p5f.p(vf3Var.a == null);
        vf3Var.a = this;
        vf3Var.b = uc3Var;
        vf3Var.g = vf3Var.f;
        this.q0 = true;
        kpb a = ipbVar.a(looper, null);
        this.O = a;
        this.H = new tz6(nc3Var, a, new nw3(this, (byte) 16), di0VarArr.length);
        this.I = new a67(this, nc3Var, a, jo8Var, uc3Var);
        duf dufVar = new duf((byte) 2);
        this.n = dufVar;
        Looper p = dufVar.p();
        this.r = p;
        kpb a2 = ipbVar.a(p, this);
        this.h = a2;
        this.Q = new l10(context, p, this);
        a2.c(35, new lnc() {
            @Override
            public final void b(long j2, long j3, ur4 ur4Var, MediaFormat mediaFormat) {
                lncVar.b(j2, j3, ur4Var, mediaFormat);
                l94.this.b(j2, j3, ur4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new e94(this)).b();
    }

    public static Pair S(o0c o0cVar, k94 k94Var, boolean z, int i, boolean z2, n0c n0cVar, l0c l0cVar) {
        o0c o0cVar2;
        int T;
        o0c o0cVar3 = k94Var.a;
        if (!o0cVar.p()) {
            if (o0cVar3.p()) {
                o0cVar2 = o0cVar;
            } else {
                o0cVar2 = o0cVar3;
            }
            try {
                Pair i2 = o0cVar2.i(n0cVar, l0cVar, k94Var.b, k94Var.c);
                if (!o0cVar.equals(o0cVar2)) {
                    if (o0cVar.b(i2.first) != -1) {
                        if (o0cVar2.g(i2.first, l0cVar).f && o0cVar2.m(l0cVar.c, n0cVar, 0L).m == o0cVar2.b(i2.first)) {
                            return o0cVar.i(n0cVar, l0cVar, o0cVar.g(i2.first, l0cVar).c, k94Var.c);
                        }
                    } else if (z && (T = T(n0cVar, l0cVar, i, z2, i2.first, o0cVar2, o0cVar)) != -1) {
                        return o0cVar.i(n0cVar, l0cVar, T, -9223372036854775807L);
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

    public static int T(n0c n0cVar, l0c l0cVar, int i, boolean z, Object obj, o0c o0cVar, o0c o0cVar2) {
        n0c n0cVar2 = n0cVar;
        o0c o0cVar3 = o0cVar;
        Object obj2 = o0cVar3.m(o0cVar3.g(obj, l0cVar).c, n0cVar, 0L).a;
        for (int i2 = 0; i2 < o0cVar2.o(); i2++) {
            if (o0cVar2.m(i2, n0cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = o0cVar3.b(obj);
        int h = o0cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            o0c o0cVar4 = o0cVar3;
            int d = o0cVar4.d(b, l0cVar, n0cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = o0cVar2.b(o0cVar4.l(d));
            i4++;
            o0cVar3 = o0cVar4;
            b = d;
            n0cVar2 = n0cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return o0cVar2.f(i3, l0cVar, false).c;
    }

    public static boolean y(rz6 rz6Var) {
        x0a[] x0aVarArr;
        long g;
        if (rz6Var != null) {
            try {
                gr6 gr6Var = rz6Var.a;
                if (!rz6Var.e) {
                    gr6Var.k();
                } else {
                    for (x0a x0aVar : rz6Var.c) {
                        if (x0aVar != null) {
                            x0aVar.f();
                        }
                    }
                }
                if (!rz6Var.e) {
                    g = 0;
                } else {
                    g = gr6Var.g();
                }
                if (g != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, n57 n57Var) {
        tz6 tz6Var = this.H;
        rz6 rz6Var = tz6Var.k[i];
        if (rz6Var != null && rz6Var.g.a.equals(n57Var)) {
            return this.a[i].h(tz6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        n94[] n94VarArr;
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
        on8 on8Var = this.Y;
        if (on8Var.l != z2 || on8Var.n != i2 || on8Var.m != i3) {
            this.Y = on8Var.e(i3, i2, z2);
            D0(false, false);
            tz6 tz6Var = this.H;
            for (rz6 rz6Var = tz6Var.i; rz6Var != null; rz6Var = rz6Var.m) {
                for (n94 n94Var : (n94[]) rz6Var.o.d) {
                    if (n94Var != null) {
                        n94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                on8 on8Var2 = this.Y;
                if (on8Var2.p) {
                    this.Y = on8Var2.i(false);
                }
                tz6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            kpb kpbVar = this.h;
            if (i4 == 3) {
                pe3 pe3Var = this.y;
                pe3Var.b = true;
                ((yg2) pe3Var.c).b();
                u0();
                kpbVar.h(2);
            } else if (i4 == 2) {
                kpbVar.h(2);
            }
        }
    }

    public final boolean B() {
        rz6 rz6Var = this.H.i;
        long j = rz6Var.g.e;
        if (rz6Var.e) {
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
        rz6 rz6Var = this.H.i;
        if (rz6Var != null) {
            if (rz6Var.e) {
                j = rz6Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!rz6Var.g()) {
                    this.H.s(rz6Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    on8 on8Var = this.Y;
                    this.Y = x(on8Var.b, j, on8Var.c, j, true, 5);
                }
            } else {
                pe3 pe3Var = this.y;
                boolean z = z();
                yg2 yg2Var = (yg2) pe3Var.c;
                di0 di0Var = (di0) pe3Var.e;
                if (di0Var != null && !di0Var.n() && ((!z || ((di0) pe3Var.e).n == 2) && (((di0) pe3Var.e).o() || (!z && !((di0) pe3Var.e).m())))) {
                    ds6 ds6Var = (ds6) pe3Var.f;
                    ds6Var.getClass();
                    long k = ds6Var.k();
                    if (pe3Var.a) {
                        if (k < yg2Var.k()) {
                            if (yg2Var.c) {
                                yg2Var.a(yg2Var.k());
                                yg2Var.c = false;
                            }
                        } else {
                            pe3Var.a = false;
                            if (pe3Var.b) {
                                yg2Var.b();
                            }
                        }
                    }
                    yg2Var.a(k);
                    pn8 j5 = ds6Var.j();
                    if (!j5.equals((pn8) yg2Var.e)) {
                        yg2Var.c(j5);
                        ((l94) pe3Var.d).h.c(16, j5).b();
                    }
                } else {
                    pe3Var.a = true;
                    if (pe3Var.b) {
                        yg2Var.b();
                    }
                }
                long k2 = pe3Var.k();
                this.n0 = k2;
                long j6 = k2 - rz6Var.p;
                long j7 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    on8 on8Var2 = this.Y;
                    on8Var2.a.b(on8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        ffc.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        ffc.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    on8 on8Var3 = this.Y;
                    this.Y = x(on8Var3.b, j6, on8Var3.c, j6, z2, 6);
                } else {
                    on8 on8Var4 = this.Y;
                    on8Var4.s = j6;
                    on8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            on8 on8Var5 = this.Y;
            on8Var5.r = n(on8Var5.q);
            on8 on8Var6 = this.Y;
            if (on8Var6.l && on8Var6.e == 3 && t0(on8Var6.a, on8Var6.b)) {
                on8 on8Var7 = this.Y;
                float f2 = 1.0f;
                if (on8Var7.o.a == 1.0f) {
                    me3 me3Var = this.J;
                    long k3 = k(on8Var7.a, on8Var7.b.a, on8Var7.s);
                    long j8 = this.Y.r;
                    if (me3Var.c != -9223372036854775807L) {
                        long j9 = k3 - j8;
                        if (me3Var.m == -9223372036854775807L) {
                            me3Var.m = j9;
                            me3Var.n = 0L;
                        } else {
                            me3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            me3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) me3Var.n) * 0.999f);
                        }
                        if (me3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - me3Var.l < 1000) {
                                f2 = me3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        me3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (me3Var.n * 3) + me3Var.m;
                        if (me3Var.h > j10) {
                            float T = (float) wkc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, me3Var.e, me3Var.h - (((me3Var.k - 1.0f) * T) + ((me3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > j4) {
                                    j4 = j11;
                                }
                            }
                            me3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = wkc.j(k3 - (Math.max(0.0f, me3Var.k - 1.0f) / 1.0E-7f), me3Var.h, j10);
                            me3Var.h = j4;
                            long j12 = me3Var.g;
                            if (j12 != -9223372036854775807L && j4 > j12) {
                                me3Var.h = j12;
                                j4 = j12;
                            }
                        }
                        long j13 = k3 - j4;
                        if (Math.abs(j13) < me3Var.a) {
                            me3Var.k = 1.0f;
                        } else {
                            f2 = wkc.h((f * ((float) j13)) + 1.0f, me3Var.j, me3Var.i);
                            me3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        pn8 pn8Var = new pn8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(pn8Var);
                        w(this.Y.o, this.y.j().a, false, false);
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
            rz6 rz6Var = this.H.l;
            if (!rz6Var.e) {
                g = 0;
            } else {
                g = rz6Var.a.g();
            }
            long n = n(g);
            rz6 rz6Var2 = this.H.i;
            if (t0(this.Y.a, rz6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            jo8 jo8Var = this.L;
            o0c o0cVar = this.Y.a;
            n57 n57Var = rz6Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.Y.l;
            ag6 ag6Var = new ag6(jo8Var, o0cVar, n57Var, n, f, this.d0, j);
            c = this.f.c(ag6Var);
            rz6 rz6Var3 = this.H.i;
            if (!c && rz6Var3.e && n < 500000 && this.x > 0) {
                rz6Var3.a.m(this.Y.s);
                c = this.f.c(ag6Var);
            }
        }
        this.f0 = c;
        if (c) {
            rz6 rz6Var4 = this.H.l;
            rz6Var4.getClass();
            rg6 rg6Var = new rg6();
            rg6Var.a = this.n0 - rz6Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            p5f.f(z);
            rg6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            p5f.f(z2);
            rg6Var.c = j2;
            sg6 sg6Var = new sg6(rg6Var);
            if (rz6Var4.m == null) {
                z3 = true;
            }
            p5f.p(z3);
            rz6Var4.a.s(sg6Var);
        }
        x0();
    }

    public final void C0(o0c o0cVar, n57 n57Var, o0c o0cVar2, n57 n57Var2, long j, boolean z) {
        Object obj;
        pn8 pn8Var;
        boolean t0 = t0(o0cVar, n57Var);
        Object obj2 = n57Var.a;
        if (!t0) {
            if (n57Var.c()) {
                pn8Var = pn8.d;
            } else {
                pn8Var = this.Y.o;
            }
            pe3 pe3Var = this.y;
            if (!pe3Var.j().equals(pn8Var)) {
                this.h.g(16);
                pe3Var.c(pn8Var);
                w(this.Y.o, pn8Var.a, false, false);
                return;
            }
            return;
        }
        l0c l0cVar = this.w;
        int i = o0cVar.g(obj2, l0cVar).c;
        n0c n0cVar = this.s;
        o0cVar.n(i, n0cVar);
        sy6 sy6Var = n0cVar.i;
        String str = wkc.a;
        me3 me3Var = this.J;
        me3Var.getClass();
        me3Var.c = wkc.T(sy6Var.a);
        me3Var.f = wkc.T(sy6Var.b);
        me3Var.g = wkc.T(sy6Var.c);
        float f = sy6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        me3Var.j = f;
        float f2 = sy6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        me3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            me3Var.c = -9223372036854775807L;
        }
        me3Var.a();
        if (j != -9223372036854775807L) {
            me3Var.d = k(o0cVar, obj2, j);
            me3Var.a();
            return;
        }
        Object obj3 = n0cVar.a;
        if (!o0cVar2.p()) {
            obj = o0cVar2.m(o0cVar2.g(n57Var2.a, l0cVar).c, n0cVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        me3Var.d = -9223372036854775807L;
        me3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        tz6 tz6Var = this.H;
        tz6Var.p();
        rz6 rz6Var = tz6Var.m;
        if (rz6Var != null) {
            gr6 gr6Var = rz6Var.a;
            if ((!rz6Var.d || rz6Var.e) && !gr6Var.e()) {
                o0c o0cVar = this.Y.a;
                if (rz6Var.e) {
                    gr6Var.t();
                }
                for (ne3 ne3Var : this.f.o.values()) {
                    if (ne3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!rz6Var.d) {
                    long j = rz6Var.g.b;
                    rz6Var.d = true;
                    gr6Var.q(this, j);
                    return;
                }
                rg6 rg6Var = new rg6();
                rg6Var.a = this.n0 - rz6Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                p5f.f(z);
                rg6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                p5f.f(z2);
                rg6Var.c = j2;
                sg6 sg6Var = new sg6(rg6Var);
                if (rz6Var.m != null) {
                    z3 = false;
                }
                p5f.p(z3);
                gr6Var.s(sg6Var);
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
        i94 i94Var = this.Z;
        on8 on8Var = this.Y;
        boolean z3 = i94Var.a;
        if (i94Var.b != on8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        i94Var.a = z4;
        i94Var.b = on8Var;
        if (z4) {
            if (!on8Var.a.p()) {
                on8 on8Var2 = this.Y;
                if (on8Var2.a.b(on8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                on8 on8Var3 = this.Y;
                p5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", on8Var3.b.a, on8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            i94 i94Var2 = this.Z;
            b94 b94Var = this.G.b;
            b94Var.j.e(new i04(b94Var, i94Var2, (byte) 9));
            this.Z = new i94(this.Y);
        }
    }

    public final void F(int i) {
        ui9 ui9Var = this.a[i];
        try {
            rz6 rz6Var = this.H.i;
            rz6Var.getClass();
            di0 d = ui9Var.d(rz6Var);
            d.getClass();
            x0a x0aVar = d.r;
            x0aVar.getClass();
            x0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = ui9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            pac pacVar = this.H.i.o;
            ood.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ur4.c(((n94[]) pacVar.d)[i].n())), e);
            pac pacVar2 = new pac((ti9[]) ((ti9[]) pacVar.c).clone(), (n94[]) ((n94[]) pacVar.d).clone(), (rac) pacVar.e, (cy4) pacVar.f);
            ((ti9[]) pacVar2.c)[i] = null;
            ((n94[]) pacVar2.d)[i] = null;
            g(i);
            rz6 rz6Var2 = this.H.i;
            rz6Var2.a(pacVar2, this.Y.s, false, new boolean[rz6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new c94(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(h94 h94Var) {
        boolean z;
        o0c b;
        this.Z.a(1);
        int i = h94Var.a;
        int i2 = h94Var.b;
        int i3 = h94Var.c;
        vsa vsaVar = h94Var.d;
        a67 a67Var = this.I;
        ArrayList arrayList = a67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        a67Var.k = vsaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((z57) arrayList.get(min)).d;
            wkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                z57 z57Var = (z57) arrayList.get(min);
                z57Var.d = i4;
                i4 += z57Var.a.o.e.o();
                min++;
            }
            b = a67Var.b();
        } else {
            b = a67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        oe3 oe3Var = this.f;
        ConcurrentHashMap concurrentHashMap = oe3Var.o;
        long id = Thread.currentThread().getId();
        long j = oe3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        p5f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        oe3Var.p = id;
        jo8 jo8Var = this.L;
        ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
        if (ne3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(jo8Var, obj);
        } else {
            ne3Var.a++;
        }
        ne3 ne3Var2 = (ne3) concurrentHashMap.get(jo8Var);
        ne3Var2.getClass();
        Integer num = (Integer) oe3Var.n.get(jo8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ne3Var2.c = i;
        ne3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        on8 on8Var = this.Y;
        boolean z2 = on8Var.l;
        A0(this.Q.c(on8Var.e, z2), on8Var.n, on8Var.m, z2);
        a67 a67Var = this.I;
        ArrayList arrayList = a67Var.c;
        p5f.p(!a67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            z57 z57Var = (z57) arrayList.get(i3);
            a67Var.e(z57Var);
            a67Var.h.add(z57Var);
        }
        a67Var.l = true;
        this.h.h(2);
    }

    public final void K(tt2 tt2Var) {
        wwa wwaVar;
        try {
            O(true, false, true, false);
            L();
            oe3 oe3Var = this.f;
            jo8 jo8Var = this.L;
            ConcurrentHashMap concurrentHashMap = oe3Var.o;
            ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
            if (ne3Var != null) {
                int i = ne3Var.a - 1;
                ne3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jo8Var);
                    oe3Var.d();
                }
            }
            if (oe3Var.o.isEmpty()) {
                oe3Var.p = -1L;
            }
            l10 l10Var = this.Q;
            l10Var.c = null;
            l10Var.a();
            l10Var.b(0);
            vf3 vf3Var = this.d;
            if (vf3Var.h != null) {
                p5f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(vf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (wwaVar = vf3Var.i) != null) {
                wwaVar.e();
                vf3Var.i = null;
            }
            vf3Var.a = null;
            vf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            tt2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            di0 di0Var = this.b[i];
            synchronized (di0Var.a) {
                di0Var.J = null;
            }
            ui9 ui9Var = this.a[i];
            di0 di0Var2 = ui9Var.a;
            boolean z2 = true;
            if (di0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            di0Var2.t();
            ui9Var.e = false;
            di0 di0Var3 = ui9Var.c;
            if (di0Var3 != null) {
                if (di0Var3.n != 0) {
                    z2 = false;
                }
                p5f.p(z2);
                di0Var3.t();
                ui9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, vsa vsaVar) {
        boolean z = true;
        this.Z.a(1);
        a67 a67Var = this.I;
        a67Var.getClass();
        if (i < 0 || i > i2 || i2 > a67Var.c.size()) {
            z = false;
        }
        p5f.f(z);
        a67Var.k = vsaVar;
        a67Var.f(i, i2);
        u(a67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        rz6 rz6Var = this.H.i;
        if (rz6Var != null && rz6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        tz6 tz6Var;
        long j2;
        ui9[] ui9VarArr;
        n94[] n94VarArr;
        rz6 rz6Var = this.H.i;
        if (rz6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = rz6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((yg2) this.y.c).a(j3);
        for (ui9 ui9Var : this.a) {
            long j4 = this.n0;
            di0 d = ui9Var.d(rz6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (rz6 rz6Var2 = tz6Var.i; rz6Var2 != null; rz6Var2 = rz6Var2.m) {
            for (n94 n94Var : (n94[]) rz6Var2.o.d) {
                if (n94Var != null) {
                    n94Var.s();
                }
            }
        }
    }

    public final void R(o0c o0cVar, o0c o0cVar2) {
        if (o0cVar.p() && o0cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            lu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ui9[] ui9VarArr;
        rz6 rz6Var;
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
        for (ui9 ui9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            di0 di0Var = ui9Var.c;
            di0 di0Var2 = ui9Var.a;
            if (ui9.k(di0Var2)) {
                j2 = di0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (di0Var != null && di0Var.n != 0) {
                j2 = Math.min(j2, di0Var.g(j5, j6));
            }
            j3 = Math.min(j3, wkc.i0(j2));
        }
        if (this.Y.m()) {
            rz6 rz6Var2 = this.H.i;
            if (rz6Var2 != null) {
                rz6Var = rz6Var2.m;
            } else {
                rz6Var = null;
            }
            if (rz6Var != null) {
                if ((((float) wkc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) rz6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        n57 n57Var = this.H.i.g.a;
        long X = X(n57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            on8 on8Var = this.Y;
            this.Y = x(n57Var, X, on8Var.c, on8Var.d, z, 5);
        }
    }

    public final void W(defpackage.k94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.W(k94):void");
    }

    public final long X(n57 n57Var, long j, boolean z, boolean z2) {
        tz6 tz6Var;
        ui9[] ui9VarArr;
        boolean z3;
        ui9[] ui9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        rz6 rz6Var = this.H.i;
        rz6 rz6Var2 = rz6Var;
        while (rz6Var2 != null && !n57Var.equals(rz6Var2.g.a)) {
            rz6Var2 = rz6Var2.m;
        }
        if (z || rz6Var != rz6Var2 || (rz6Var2 != null && rz6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (rz6Var2 != null) {
                while (true) {
                    tz6Var = this.H;
                    if (tz6Var.i == rz6Var2) {
                        break;
                    }
                    tz6Var.a();
                }
                tz6Var.s(rz6Var2);
                rz6Var2.p = 1000000000000L;
                p5f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(rz6Var2);
            }
        }
        f();
        if (this.U) {
            for (ui9 ui9Var : this.a) {
                if (ui9Var.j() && ((b = ui9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        tz6 tz6Var2 = this.H;
        if (rz6Var2 != null) {
            tz6Var2.s(rz6Var2);
            if (!rz6Var2.e) {
                rz6Var2.g = rz6Var2.g.b(j, -9223372036854775807L);
            } else if (rz6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && rz6Var2.g.a.equals(this.Y.b)) {
                        long j2 = rz6Var2.p + j;
                        boolean z5 = true;
                        for (ui9 ui9Var2 : this.a) {
                            if (ui9Var2.j()) {
                                di0 d = ui9Var2.d(rz6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            gr6 gr6Var = rz6Var2.a;
                            long j3 = this.Y.s;
                            x6a x6aVar = x6a.e;
                            if (gr6Var.i(j3, x6aVar) == rz6Var2.a.i(j, x6aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = rz6Var2.a.l(j);
                rz6Var2.a.m(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            tz6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(no8 no8Var) {
        no8Var.getClass();
        kpb kpbVar = this.h;
        if (no8Var.e == this.r) {
            synchronized (no8Var) {
            }
            try {
                no8Var.a.d(no8Var.c, no8Var.d);
                no8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                kpbVar.h(2);
                return;
            } catch (Throwable th) {
                no8Var.a(true);
                throw th;
            }
        }
        kpbVar.c(15, no8Var).b();
    }

    public final void Z(no8 no8Var) {
        Looper looper = no8Var.e;
        if (!looper.getThread().isAlive()) {
            ood.f("TAG", "Trying to send message on a dead thread.");
            no8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new ux3(this, no8Var));
    }

    @Override
    public final void a(qz6 qz6Var) {
        this.h.c(8, qz6Var).b();
    }

    public final void a0(rz6 rz6Var) {
        for (int i = 0; i < this.a.length; i++) {
            rz6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, ur4 ur4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.y00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.b0(y00, boolean):void");
    }

    public final void c(g94 g94Var, int i) {
        this.Z.a(1);
        a67 a67Var = this.I;
        if (i == -1) {
            i = a67Var.c.size();
        }
        u(a67Var.a(i, g94Var.a, g94Var.b), false);
    }

    public final void c0(int i) {
        ui9[] ui9VarArr;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            byte b = di0Var.b;
            if (b == 1 || b == 2) {
                di0Var.d(10, Integer.valueOf(i));
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        ui9[] ui9VarArr;
        c3a c3aVar;
        for (ui9 ui9Var : this.a) {
            if (this.U) {
                c3aVar = this.T;
            } else {
                c3aVar = null;
            }
            ui9Var.a.d(18, c3aVar);
            di0 di0Var = ui9Var.c;
            if (di0Var != null) {
                di0Var.d(18, c3aVar);
            }
        }
    }

    public final void d0(boolean z, tt2 tt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ui9 ui9Var : this.a) {
                    ui9Var.n();
                }
            }
        }
        if (tt2Var != null) {
            tt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ui9 ui9Var : this.a) {
                if (ui9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(e94 e94Var) {
        ui9[] ui9VarArr;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 4) {
                di0Var.d(23, e94Var);
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(23, e94Var);
                }
            }
        }
    }

    public final void f() {
        ui9[] ui9VarArr;
        boolean z;
        di0 di0Var;
        if (this.P && e()) {
            for (ui9 ui9Var : this.a) {
                int c = ui9Var.c();
                pe3 pe3Var = this.y;
                if (ui9Var.g()) {
                    byte b = ui9Var.d;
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
                            di0Var = ui9Var.a;
                        } catch (RuntimeException e) {
                            ood.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        di0Var = ui9Var.c;
                        di0Var.getClass();
                    }
                    ui9Var.a(di0Var, pe3Var);
                    try {
                        ui9Var.l(z);
                    } catch (RuntimeException e2) {
                        ood.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ui9Var.d = b2;
                }
                this.l0 -= c - ui9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(g94 g94Var) {
        this.Z.a(1);
        int i = g94Var.c;
        vsa vsaVar = g94Var.b;
        ArrayList arrayList = g94Var.a;
        if (i != -1) {
            this.m0 = new k94(new so8(arrayList, vsaVar), g94Var.c, g94Var.d);
        }
        a67 a67Var = this.I;
        ArrayList arrayList2 = a67Var.c;
        a67Var.f(0, arrayList2.size());
        u(a67Var.a(arrayList2.size(), arrayList, vsaVar), false);
    }

    public final void g(int i) {
        ui9[] ui9VarArr = this.a;
        int c = ui9VarArr[i].c();
        ui9 ui9Var = ui9VarArr[i];
        di0 di0Var = ui9Var.a;
        pe3 pe3Var = this.y;
        ui9Var.a(di0Var, pe3Var);
        di0 di0Var2 = ui9Var.c;
        if (di0Var2 != null) {
            byte b = ui9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ui9Var.a(di0Var2, pe3Var);
            ui9Var.l(false);
            if (z) {
                di0 di0Var3 = ui9Var.a;
                di0Var2.getClass();
                di0Var2.d(17, di0Var3);
            }
        }
        ui9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.h():void");
    }

    public final void h0(pn8 pn8Var) {
        this.h.g(16);
        pe3 pe3Var = this.y;
        pe3Var.c(pn8Var);
        pn8 j = pe3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        kpb kpbVar;
        int i;
        rz6 rz6Var;
        n57 n57Var;
        int i2;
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
                    h();
                    break;
                case 3:
                    W((k94) message.obj);
                    break;
                case 4:
                    h0((pn8) message.obj);
                    break;
                case 5:
                    this.S = (x6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((tt2) message.obj);
                    return true;
                case 8:
                    v((qz6) message.obj);
                    break;
                case 9:
                    r((qz6) message.obj);
                    break;
                case 10:
                    this.d.i((oac) message.obj);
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
                    d0(z3, (tt2) message.obj);
                    break;
                case 14:
                    Y((no8) message.obj);
                    break;
                case 15:
                    Z((no8) message.obj);
                    break;
                case 16:
                    pn8 pn8Var = (pn8) message.obj;
                    w(pn8Var, pn8Var.a, true, false);
                    break;
                case 17:
                    f0((g94) message.obj);
                    break;
                case 18:
                    c((g94) message.obj, message.arg1);
                    break;
                case 19:
                    I((h94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (vsa) message.obj);
                    break;
                case 21:
                    n0((vsa) message.obj);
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
                    i0((p84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (tt2) pair.second);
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
                    p0((lnc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    k94 k94Var = this.W;
                    if (k94Var != null) {
                        W(k94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((c3a) message.obj);
                    break;
                case 39:
                    e0((e94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c68 e) {
            boolean z7 = e.a;
            byte b = e.b;
            if (b == 1) {
                if (z7) {
                    i2 = 3001;
                } else {
                    i2 = 3003;
                }
            } else {
                if (b == 4) {
                    if (z7) {
                        i2 = 3002;
                    } else {
                        i2 = 3004;
                    }
                }
                s(e, i3);
            }
            i3 = i2;
            s(e, i3);
        } catch (RuntimeException e2) {
            n84 n84Var = new n84(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1004);
            ood.d("ExoPlayerImplInternal", "Playback error", n84Var);
            v0(true, false);
            this.Y = this.Y.f(n84Var);
        } catch (n84 e3) {
            e = e3;
            byte b2 = e.d;
            tz6 tz6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ui9 ui9Var = this.a[e.f];
                rz6 rz6Var2 = tz6Var.i;
                while (true) {
                    if (rz6Var2 != null) {
                        if (ui9Var.i(rz6Var2)) {
                            break;
                        }
                        rz6Var2 = rz6Var2.m;
                    } else {
                        rz6Var2 = tz6Var.d();
                        break;
                    }
                }
                if (rz6Var2 != null) {
                    e = e.a(rz6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            kpb kpbVar2 = this.h;
            if (b3 == 1 && (n57Var = e.r) != null && A(i5, n57Var)) {
                this.v0 = true;
                f();
                rz6 k = tz6Var.k(i5);
                rz6 rz6Var3 = tz6Var.i;
                if (rz6Var3 != k) {
                    while (rz6Var3 != null) {
                        rz6 rz6Var4 = rz6Var3.m;
                        if (rz6Var4 == k) {
                            break;
                        }
                        rz6Var3 = rz6Var4;
                    }
                }
                tz6Var.s(rz6Var3);
                if (this.Y.e != 4) {
                    C();
                    kpbVar2.h(2);
                }
            } else {
                n84 n84Var2 = this.r0;
                if (n84Var2 != null) {
                    n84Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && tz6Var.i != tz6Var.f()) {
                    rz6 rz6Var5 = tz6Var.i;
                    while (true) {
                        if (rz6Var5 != null) {
                            if (rz6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            rz6Var5 = rz6Var5.m;
                        } else {
                            rz6Var5 = tz6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        rz6Var = tz6Var.i;
                        if (rz6Var == rz6Var5) {
                            break;
                        }
                        tz6Var.a();
                    }
                    p5f.k(rz6Var);
                    E(message.what);
                    sz6 sz6Var = rz6Var.g;
                    n57 n57Var2 = sz6Var.a;
                    long j = sz6Var.b;
                    kpbVar = kpbVar2;
                    this.Y = x(n57Var2, j, sz6Var.d, j, true, 0);
                } else {
                    kpbVar = kpbVar2;
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    ood.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    jpb c = kpbVar.c(25, e);
                    Handler handler = kpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    ood.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (si0 e4) {
            s(e4, 1002);
        } catch (t93 e5) {
            s(e5, e5.a);
        } catch (tt3 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(rz6 rz6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ui9 ui9Var = this.a[i];
        boolean j2 = ui9Var.j();
        di0 di0Var = ui9Var.a;
        if (!j2) {
            if (rz6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            pac pacVar = rz6Var.o;
            ti9 ti9Var = ((ti9[]) pacVar.c)[i];
            n94 n94Var = ((n94[]) pacVar.d)[i];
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
            x0a x0aVar = rz6Var.c[i];
            long j3 = rz6Var.p;
            n57 n57Var = rz6Var.g.a;
            di0 di0Var2 = ui9Var.c;
            if (n94Var != null) {
                i2 = n94Var.length();
            } else {
                i2 = 0;
            }
            ur4[] ur4VarArr = new ur4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                n94Var.getClass();
                ur4VarArr[i3] = n94Var.i(i3);
            }
            byte b = ui9Var.d;
            pe3 pe3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ui9Var.f = true;
                di0Var2.getClass();
                if (di0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                p5f.p(z6);
                di0Var2.d = ti9Var;
                di0Var2.H = n57Var;
                di0Var2.n = (byte) 1;
                di0Var2.r(z4, z2);
                di0Var2.C(ur4VarArr, x0aVar, j, j3, n57Var);
                di0Var2.D(j, z4, true);
                pe3Var.f(di0Var2);
            } else {
                ui9Var.e = true;
                if (di0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                p5f.p(z5);
                di0Var.d = ti9Var;
                di0Var.H = n57Var;
                di0Var.n = (byte) 1;
                di0Var.r(z4, z2);
                di0Var.C(ur4VarArr, x0aVar, j, j3, n57Var);
                di0Var.D(j, z4, true);
                pe3Var.f(di0Var);
            }
            f94 f94Var = new f94(this);
            di0 d = ui9Var.d(rz6Var);
            d.getClass();
            d.d(11, f94Var);
            if (z3 && z2) {
                ui9Var.p();
            }
        }
    }

    public final void i0(p84 p84Var) {
        this.t0 = p84Var;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.getClass();
        p84Var.getClass();
        if (!tz6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < tz6Var.q.size(); i++) {
                ((rz6) tz6Var.q.get(i)).i();
            }
            tz6Var.q = arrayList;
            tz6Var.m = null;
            tz6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        ui9[] ui9VarArr;
        l94 l94Var;
        long j2;
        p5f.p(!z());
        rz6 d = this.H.d();
        pac pacVar = d.o;
        int i = 0;
        while (true) {
            ui9VarArr = this.a;
            if (i >= ui9VarArr.length) {
                break;
            }
            if (!pacVar.q(i)) {
                ui9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ui9VarArr.length) {
            if (pacVar.q(i2) && !ui9VarArr[i2].i(d)) {
                l94Var = this;
                j2 = j;
                l94Var.i(d, i2, zArr[i2], j2);
            } else {
                l94Var = this;
                j2 = j;
            }
            i2++;
            this = l94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.g = i;
        int w = tz6Var.w(o0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(o0c o0cVar, Object obj, long j) {
        l0c l0cVar = this.w;
        int i = o0cVar.g(obj, l0cVar).c;
        n0c n0cVar = this.s;
        o0cVar.n(i, n0cVar);
        if (n0cVar.e == -9223372036854775807L || !n0cVar.a() || !n0cVar.h) {
            return -9223372036854775807L;
        }
        return wkc.T(wkc.E(n0cVar.f) - n0cVar.e) - (j + l0cVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            k94 k94Var = this.W;
            kpb kpbVar = this.h;
            if (k94Var != null && this.V && !kpbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new v23(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            kpbVar.g(37);
            k94 k94Var2 = this.W;
            if (k94Var2 != null) {
                W(k94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(o0c o0cVar) {
        long j = 0;
        if (o0cVar.p()) {
            return Pair.create(on8.u, 0L);
        }
        int a = o0cVar.a(this.h0);
        Pair i = o0cVar.i(this.s, this.w, a, -9223372036854775807L);
        n57 u = this.H.u(this.Y, o0cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            l0c l0cVar = this.w;
            o0cVar.g(obj, l0cVar);
            if (u.c == l0cVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(c3a c3aVar) {
        this.T = c3aVar;
        d();
    }

    public final long m(rz6 rz6Var, int i) {
        if (rz6Var == null) {
            return 0L;
        }
        if (rz6Var.e) {
            ui9[] ui9VarArr = this.a;
            if (ui9VarArr[i].i(rz6Var)) {
                di0 d = ui9VarArr[i].d(rz6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return rz6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        o0c o0cVar = this.Y.a;
        tz6 tz6Var = this.H;
        tz6Var.h = z;
        int w = tz6Var.w(o0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        rz6 rz6Var = this.H.l;
        if (rz6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - rz6Var.p));
    }

    public final void n0(vsa vsaVar) {
        this.Z.a(1);
        a67 a67Var = this.I;
        int size = a67Var.c.size();
        if (vsaVar.c() != size) {
            vsaVar = vsaVar.a().b(0, size);
        }
        a67Var.k = vsaVar;
        u(a67Var.b(), false);
    }

    @Override
    public final void o(iga igaVar) {
        this.h.c(9, (qz6) igaVar).b();
    }

    public final void o0(int i) {
        on8 on8Var = this.Y;
        if (on8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && on8Var.p) {
                on8Var = on8Var.i(false);
                this.Y = on8Var;
            }
            this.Y = on8Var.h(i);
        }
    }

    public final void p(int i) {
        on8 on8Var = this.Y;
        A0(i, on8Var.n, on8Var.m, on8Var.l);
    }

    public final void p0(lnc lncVar) {
        ui9[] ui9VarArr;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            byte b = di0Var.b;
            if (b == 2 || b == 4) {
                di0Var.d(7, lncVar);
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(7, lncVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, tt2 tt2Var) {
        ui9[] ui9VarArr;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 2) {
                byte b = ui9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    di0Var.d(1, obj);
                } else {
                    di0 di0Var2 = ui9Var.c;
                    di0Var2.getClass();
                    di0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (tt2Var != null) {
            tt2Var.e();
        }
    }

    public final void r(qz6 qz6Var) {
        tz6 tz6Var = this.H;
        rz6 rz6Var = tz6Var.l;
        if (rz6Var != null && rz6Var.a == qz6Var) {
            tz6Var.r(this.n0);
            C();
            return;
        }
        rz6 rz6Var2 = tz6Var.m;
        if (rz6Var2 != null && rz6Var2.a == qz6Var) {
            D();
        }
    }

    public final void r0(float f) {
        ui9[] ui9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.a;
            if (di0Var.b == 1) {
                di0Var.d(2, Float.valueOf(f2));
                di0 di0Var2 = ui9Var.c;
                if (di0Var2 != null) {
                    di0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n84 n84Var = new n84(0, iOException, i);
        rz6 rz6Var = this.H.i;
        if (rz6Var != null) {
            n84Var = n84Var.a(rz6Var.g.a);
        }
        ood.d("ExoPlayerImplInternal", "Playback error", n84Var);
        v0(false, false);
        this.Y = this.Y.f(n84Var);
    }

    public final boolean s0() {
        on8 on8Var = this.Y;
        if (on8Var.l && on8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        n57 n57Var;
        long d;
        rz6 rz6Var = this.H.l;
        if (rz6Var == null) {
            n57Var = this.Y.b;
        } else {
            n57Var = rz6Var.g.a;
        }
        boolean equals = this.Y.k.equals(n57Var);
        if (!equals) {
            this.Y = this.Y.c(n57Var);
        }
        on8 on8Var = this.Y;
        if (rz6Var == null) {
            d = on8Var.s;
        } else {
            d = rz6Var.d();
        }
        on8Var.q = d;
        on8 on8Var2 = this.Y;
        on8Var2.r = n(on8Var2.q);
        if ((!equals || z) && rz6Var != null && rz6Var.e) {
            y0(rz6Var.g.a, rz6Var.o);
        }
    }

    public final boolean t0(o0c o0cVar, n57 n57Var) {
        if (!n57Var.c() && !o0cVar.p()) {
            int i = o0cVar.g(n57Var.a, this.w).c;
            n0c n0cVar = this.s;
            o0cVar.n(i, n0cVar);
            if (n0cVar.a() && n0cVar.h && n0cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.o0c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.u(o0c, boolean):void");
    }

    public final void u0() {
        rz6 rz6Var = this.H.i;
        if (rz6Var != null) {
            pac pacVar = rz6Var.o;
            int i = 0;
            while (true) {
                ui9[] ui9VarArr = this.a;
                if (i < ui9VarArr.length) {
                    if (pacVar.q(i)) {
                        ui9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(qz6 qz6Var) {
        rz6 rz6Var;
        l94 l94Var;
        tz6 tz6Var = this.H;
        rz6 rz6Var2 = tz6Var.l;
        pe3 pe3Var = this.y;
        if (rz6Var2 != null && rz6Var2.a == qz6Var) {
            rz6Var2.getClass();
            if (!rz6Var2.e) {
                float f = pe3Var.j().a;
                on8 on8Var = this.Y;
                rz6Var2.f(f, on8Var.a, on8Var.l);
            }
            y0(rz6Var2.g.a, rz6Var2.o);
            if (rz6Var2 == tz6Var.i) {
                Q(rz6Var2.g.b, true);
                p5f.p(!z());
                j(tz6Var.d().e(), new boolean[this.a.length]);
                a0(rz6Var2);
                on8 on8Var2 = this.Y;
                n57 n57Var = on8Var2.b;
                long j = rz6Var2.g.b;
                l94Var = this;
                l94Var.Y = x(n57Var, j, on8Var2.c, j, false, 5);
            } else {
                l94Var = this;
            }
            l94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < tz6Var.q.size()) {
                rz6Var = (rz6) tz6Var.q.get(i);
                if (rz6Var.a == qz6Var) {
                    break;
                }
                i++;
            } else {
                rz6Var = null;
                break;
            }
        }
        if (rz6Var != null) {
            p5f.p(!rz6Var.e);
            float f2 = pe3Var.j().a;
            on8 on8Var3 = this.Y;
            rz6Var.f(f2, on8Var3.a, on8Var3.l);
            rz6 rz6Var3 = tz6Var.m;
            if (rz6Var3 != null && rz6Var3.a == qz6Var) {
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
        oe3 oe3Var = this.f;
        ConcurrentHashMap concurrentHashMap = oe3Var.o;
        jo8 jo8Var = this.L;
        ne3 ne3Var = (ne3) concurrentHashMap.get(jo8Var);
        if (ne3Var != null) {
            int i = ne3Var.a - 1;
            ne3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jo8Var);
                oe3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(pn8 pn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(pn8Var);
        }
        float f2 = pn8Var.a;
        rz6 rz6Var = this.H.i;
        while (true) {
            i = 0;
            if (rz6Var == null) {
                break;
            }
            n94[] n94VarArr = (n94[]) rz6Var.o.d;
            int length = n94VarArr.length;
            while (i < length) {
                n94 n94Var = n94VarArr[i];
                if (n94Var != null) {
                    n94Var.q(f2);
                }
                i++;
            }
            rz6Var = rz6Var.m;
        }
        ui9[] ui9VarArr = this.a;
        int length2 = ui9VarArr.length;
        while (i < length2) {
            ui9 ui9Var = ui9VarArr[i];
            float f3 = pn8Var.a;
            ui9Var.a.E(f, f3);
            di0 di0Var = ui9Var.c;
            if (di0Var != null) {
                di0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ui9[] ui9VarArr;
        pe3 pe3Var = this.y;
        pe3Var.b = false;
        yg2 yg2Var = (yg2) pe3Var.c;
        if (yg2Var.c) {
            yg2Var.a(yg2Var.k());
            yg2Var.c = false;
        }
        for (ui9 ui9Var : this.a) {
            di0 di0Var = ui9Var.c;
            di0 di0Var2 = ui9Var.a;
            if (ui9.k(di0Var2)) {
                ui9.b(di0Var2);
            }
            if (di0Var != null && di0Var.n != 0) {
                ui9.b(di0Var);
            }
        }
    }

    public final on8 x(n57 n57Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        mh9 mh9Var;
        rz6 rz6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && n57Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        on8 on8Var = this.Y;
        gac gacVar = on8Var.h;
        pac pacVar = on8Var.i;
        List list = on8Var.j;
        if (this.I.l) {
            rz6 rz6Var2 = this.H.i;
            if (rz6Var2 == null) {
                gacVar = gac.d;
                pacVar = this.e;
            } else {
                gacVar = rz6Var2.n;
                pacVar = rz6Var2.o;
            }
            n94[] n94VarArr = (n94[]) pacVar.d;
            ?? ut5Var = new ut5(4);
            boolean z6 = false;
            for (n94 n94Var : n94VarArr) {
                if (n94Var != null) {
                    xl7 xl7Var = n94Var.i(0).m;
                    if (xl7Var == null) {
                        ut5Var.c(new xl7(new vl7[0]));
                    } else {
                        ut5Var.c(xl7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                mh9Var = ut5Var.f();
            } else {
                au5 au5Var = cu5.b;
                mh9Var = mh9.e;
            }
            list = mh9Var;
            if (rz6Var2 != null) {
                sz6 sz6Var = rz6Var2.g;
                if (sz6Var.d != j2) {
                    rz6Var2.g = sz6Var.a(j2);
                }
            }
            ui9[] ui9VarArr = this.a;
            if (!z() && (rz6Var = this.H.i) != null) {
                pac pacVar2 = rz6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ui9VarArr.length) {
                        if (pacVar2.q(i2)) {
                            if (ui9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((ti9[]) pacVar2.c)[i2].a != 0) {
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
        } else if (!n57Var.equals(on8Var.b)) {
            gacVar = gac.d;
            pacVar = this.e;
            au5 au5Var2 = cu5.b;
            list = mh9.e;
        }
        pac pacVar3 = pacVar;
        List list2 = list;
        gac gacVar2 = gacVar;
        if (z) {
            i94 i94Var = this.Z;
            if (i94Var.d && i94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                p5f.f(z3);
            } else {
                i94Var.a = true;
                i94Var.d = true;
                i94Var.e = i;
            }
        }
        on8 on8Var2 = this.Y;
        return on8Var2.d(n57Var, j, j2, j3, n(on8Var2.q), gacVar2, pacVar3, list2);
    }

    public final void x0() {
        boolean z;
        rz6 rz6Var = this.H.l;
        if (!this.f0 && (rz6Var == null || !rz6Var.a.e())) {
            z = false;
        } else {
            z = true;
        }
        on8 on8Var = this.Y;
        if (z != on8Var.g) {
            this.Y = on8Var.b(z);
        }
    }

    public final void y0(defpackage.n57 r9, defpackage.pac r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l94.y0(n57, pac):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            tz6 tz6Var = this.H;
            if (tz6Var.i != tz6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        a67 a67Var = this.I;
        a67Var.getClass();
        ArrayList arrayList = a67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        p5f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((z57) arrayList.get(i3)).a.t((yy6) list.get(i3 - i));
        }
        u(a67Var.b(), false);
    }
}
