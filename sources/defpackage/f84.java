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
public final class f84 implements Handler.Callback, uv6, uhc {
    public static final long x0 = ifc.i0(10000);
    public final ArrayList E;
    public final vjb F;
    public final m74 G;
    public final yv6 H;
    public final f27 I;
    public final kd3 J;
    public final short K;
    public final ti8 L;
    public final boolean M;
    public final mb3 N;
    public final xjb O;
    public final boolean P;
    public final c10 Q;
    public boolean R;
    public t1a S;
    public xx9 T;
    public boolean U;
    public boolean V;
    public e84 W;
    public int X;
    public yh8 Y;
    public c84 Z;
    public final jd9[] a;
    public boolean a0;
    public final vh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final ue3 d;
    public boolean d0;
    public final e5c e;
    public long e0;
    public final md3 f;
    public boolean f0;
    public int g0;
    public final xjb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public e84 m0;
    public final hof n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public i74 r0;
    public final bvb s;
    public long s0;
    public k74 t0;
    public long u0;
    public boolean v0;
    public final zub w;
    public float w0;
    public final long x;
    public final nd3 y;

    public f84(Context context, vh0[] vh0VarArr, vh0[] vh0VarArr2, ue3 ue3Var, e5c e5cVar, md3 md3Var, tb3 tb3Var, int i, boolean z, mb3 mb3Var, t1a t1aVar, kd3 kd3Var, long j, boolean z2, Looper looper, vjb vjbVar, m74 m74Var, ti8 ti8Var, final uhc uhcVar, boolean z3) {
        k74 k74Var = k74.a;
        this.u0 = -9223372036854775807L;
        this.G = m74Var;
        this.d = ue3Var;
        this.e = e5cVar;
        this.f = md3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = t1aVar;
        this.J = kd3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = vjbVar;
        this.L = ti8Var;
        this.t0 = k74Var;
        this.N = mb3Var;
        this.w0 = 1.0f;
        this.T = xx9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = md3Var.m;
        yub yubVar = cvb.a;
        yh8 k = yh8.k(e5cVar);
        this.Y = k;
        this.Z = new c84(k);
        this.b = new vh0[vh0VarArr.length];
        this.c = new boolean[vh0VarArr.length];
        ue3Var.getClass();
        this.a = new jd9[vh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vh0VarArr.length; i2++) {
            vh0 vh0Var = vh0VarArr[i2];
            vh0Var.e = i2;
            vh0Var.f = ti8Var;
            vh0Var.h = vjbVar;
            this.b[i2] = vh0Var;
            vh0 vh0Var2 = this.b[i2];
            synchronized (vh0Var2.a) {
                vh0Var2.J = ue3Var;
            }
            vh0 vh0Var3 = vh0VarArr2[i2];
            if (vh0Var3 != null) {
                vh0Var3.e = i2;
                vh0Var3.f = ti8Var;
                vh0Var3.h = vjbVar;
                z4 = true;
            }
            this.a[i2] = new jd9(vh0VarArr[i2], vh0Var3, i2);
        }
        this.P = z4;
        this.y = new nd3(this, vjbVar);
        this.E = new ArrayList();
        this.s = new bvb();
        this.w = new zub();
        kze.p(ue3Var.a == null);
        ue3Var.a = this;
        ue3Var.b = tb3Var;
        ue3Var.g = ue3Var.f;
        this.q0 = true;
        xjb a = vjbVar.a(looper, null);
        this.O = a;
        this.H = new yv6(mb3Var, a, new ks3(this, (byte) 17), vh0VarArr.length);
        this.I = new f27(this, mb3Var, a, ti8Var, tb3Var);
        hof hofVar = new hof((byte) 2);
        this.n = hofVar;
        Looper p = hofVar.p();
        this.r = p;
        xjb a2 = vjbVar.a(p, this);
        this.h = a2;
        this.Q = new c10(context, p, this);
        a2.c(35, new uhc() {
            @Override
            public final void b(long j2, long j3, np4 np4Var, MediaFormat mediaFormat) {
                uhcVar.b(j2, j3, np4Var, mediaFormat);
                f84.this.b(j2, j3, np4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new y74(this)).b();
    }

    public static Pair S(cvb cvbVar, e84 e84Var, boolean z, int i, boolean z2, bvb bvbVar, zub zubVar) {
        cvb cvbVar2;
        int T;
        cvb cvbVar3 = e84Var.a;
        if (!cvbVar.p()) {
            if (cvbVar3.p()) {
                cvbVar2 = cvbVar;
            } else {
                cvbVar2 = cvbVar3;
            }
            try {
                Pair i2 = cvbVar2.i(bvbVar, zubVar, e84Var.b, e84Var.c);
                if (!cvbVar.equals(cvbVar2)) {
                    if (cvbVar.b(i2.first) != -1) {
                        if (cvbVar2.g(i2.first, zubVar).f && cvbVar2.m(zubVar.c, bvbVar, 0L).m == cvbVar2.b(i2.first)) {
                            return cvbVar.i(bvbVar, zubVar, cvbVar.g(i2.first, zubVar).c, e84Var.c);
                        }
                    } else if (z && (T = T(bvbVar, zubVar, i, z2, i2.first, cvbVar2, cvbVar)) != -1) {
                        return cvbVar.i(bvbVar, zubVar, T, -9223372036854775807L);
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

    public static int T(bvb bvbVar, zub zubVar, int i, boolean z, Object obj, cvb cvbVar, cvb cvbVar2) {
        bvb bvbVar2 = bvbVar;
        cvb cvbVar3 = cvbVar;
        Object obj2 = cvbVar3.m(cvbVar3.g(obj, zubVar).c, bvbVar, 0L).a;
        for (int i2 = 0; i2 < cvbVar2.o(); i2++) {
            if (cvbVar2.m(i2, bvbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cvbVar3.b(obj);
        int h = cvbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cvb cvbVar4 = cvbVar3;
            int d = cvbVar4.d(b, zubVar, bvbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cvbVar2.b(cvbVar4.l(d));
            i4++;
            cvbVar3 = cvbVar4;
            b = d;
            bvbVar2 = bvbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cvbVar2.f(i3, zubVar, false).c;
    }

    public static boolean y(wv6 wv6Var) {
        tv9[] tv9VarArr;
        long f;
        if (wv6Var != null) {
            try {
                in6 in6Var = wv6Var.a;
                if (!wv6Var.e) {
                    in6Var.j();
                } else {
                    for (tv9 tv9Var : wv6Var.c) {
                        if (tv9Var != null) {
                            tv9Var.g();
                        }
                    }
                }
                if (!wv6Var.e) {
                    f = 0;
                } else {
                    f = in6Var.f();
                }
                if (f != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, s17 s17Var) {
        yv6 yv6Var = this.H;
        wv6 wv6Var = yv6Var.k[i];
        if (wv6Var != null && wv6Var.g.a.equals(s17Var)) {
            return this.a[i].h(yv6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        h84[] h84VarArr;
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
        yh8 yh8Var = this.Y;
        if (yh8Var.l != z2 || yh8Var.n != i2 || yh8Var.m != i3) {
            this.Y = yh8Var.e(i3, i2, z2);
            D0(false, false);
            yv6 yv6Var = this.H;
            for (wv6 wv6Var = yv6Var.i; wv6Var != null; wv6Var = wv6Var.m) {
                for (h84 h84Var : (h84[]) wv6Var.o.d) {
                    if (h84Var != null) {
                        h84Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                yh8 yh8Var2 = this.Y;
                if (yh8Var2.p) {
                    this.Y = yh8Var2.i(false);
                }
                yv6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            xjb xjbVar = this.h;
            if (i4 == 3) {
                nd3 nd3Var = this.y;
                nd3Var.b = true;
                ((fg2) nd3Var.c).b();
                u0();
                xjbVar.h(2);
            } else if (i4 == 2) {
                xjbVar.h(2);
            }
        }
    }

    public final boolean B() {
        wv6 wv6Var = this.H.i;
        long j = wv6Var.g.e;
        if (wv6Var.e) {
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
        wv6 wv6Var = this.H.i;
        if (wv6Var != null) {
            if (wv6Var.e) {
                j = wv6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!wv6Var.g()) {
                    this.H.s(wv6Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    yh8 yh8Var = this.Y;
                    this.Y = x(yh8Var.b, j, yh8Var.c, j, true, 5);
                }
            } else {
                nd3 nd3Var = this.y;
                boolean z = z();
                fg2 fg2Var = (fg2) nd3Var.c;
                vh0 vh0Var = (vh0) nd3Var.e;
                if (vh0Var != null && !vh0Var.n() && ((!z || ((vh0) nd3Var.e).n == 2) && (((vh0) nd3Var.e).o() || (!z && !((vh0) nd3Var.e).m())))) {
                    fo6 fo6Var = (fo6) nd3Var.f;
                    fo6Var.getClass();
                    long g = fo6Var.g();
                    if (nd3Var.a) {
                        if (g < fg2Var.g()) {
                            if (fg2Var.c) {
                                fg2Var.a(fg2Var.g());
                                fg2Var.c = false;
                            }
                        } else {
                            nd3Var.a = false;
                            if (nd3Var.b) {
                                fg2Var.b();
                            }
                        }
                    }
                    fg2Var.a(g);
                    zh8 f2 = fo6Var.f();
                    if (!f2.equals((zh8) fg2Var.e)) {
                        fg2Var.c(f2);
                        ((f84) nd3Var.d).h.c(16, f2).b();
                    }
                } else {
                    nd3Var.a = true;
                    if (nd3Var.b) {
                        fg2Var.b();
                    }
                }
                long g2 = nd3Var.g();
                this.n0 = g2;
                long j5 = g2 - wv6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    yh8 yh8Var2 = this.Y;
                    yh8Var2.a.b(yh8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        xjc.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        xjc.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    yh8 yh8Var3 = this.Y;
                    this.Y = x(yh8Var3.b, j5, yh8Var3.c, j5, z2, 6);
                } else {
                    yh8 yh8Var4 = this.Y;
                    yh8Var4.s = j5;
                    yh8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            yh8 yh8Var5 = this.Y;
            yh8Var5.r = n(yh8Var5.q);
            yh8 yh8Var6 = this.Y;
            if (yh8Var6.l && yh8Var6.e == 3 && t0(yh8Var6.a, yh8Var6.b)) {
                yh8 yh8Var7 = this.Y;
                float f3 = 1.0f;
                if (yh8Var7.o.a == 1.0f) {
                    kd3 kd3Var = this.J;
                    long k = k(yh8Var7.a, yh8Var7.b.a, yh8Var7.s);
                    long j7 = this.Y.r;
                    if (kd3Var.c != -9223372036854775807L) {
                        long j8 = k - j7;
                        if (kd3Var.m == -9223372036854775807L) {
                            kd3Var.m = j8;
                            kd3Var.n = 0L;
                        } else {
                            kd3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            kd3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) kd3Var.n) * 0.999f);
                        }
                        if (kd3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - kd3Var.l < 1000) {
                                f3 = kd3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        kd3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (kd3Var.n * 3) + kd3Var.m;
                        if (kd3Var.h > j9) {
                            float T = (float) ifc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, kd3Var.e, kd3Var.h - (((kd3Var.k - 1.0f) * T) + ((kd3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            kd3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = ifc.j(k - (Math.max(0.0f, kd3Var.k - 1.0f) / 1.0E-7f), kd3Var.h, j9);
                            kd3Var.h = j4;
                            long j11 = kd3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                kd3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = k - j4;
                        if (Math.abs(j12) < kd3Var.a) {
                            kd3Var.k = 1.0f;
                        } else {
                            f3 = ifc.h((f * ((float) j12)) + 1.0f, kd3Var.j, kd3Var.i);
                            kd3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        zh8 zh8Var = new zh8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(zh8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long f;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            wv6 wv6Var = this.H.l;
            if (!wv6Var.e) {
                f = 0;
            } else {
                f = wv6Var.a.f();
            }
            long n = n(f);
            wv6 wv6Var2 = this.H.i;
            if (t0(this.Y.a, wv6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            ti8 ti8Var = this.L;
            cvb cvbVar = this.Y.a;
            s17 s17Var = wv6Var.g.a;
            float f2 = this.y.f().a;
            boolean z4 = this.Y.l;
            ec6 ec6Var = new ec6(ti8Var, cvbVar, s17Var, n, f2, this.d0, j);
            c = this.f.c(ec6Var);
            wv6 wv6Var3 = this.H.i;
            if (!c && wv6Var3.e && n < 500000 && this.x > 0) {
                wv6Var3.a.l(this.Y.s);
                c = this.f.c(ec6Var);
            }
        }
        this.f0 = c;
        if (c) {
            wv6 wv6Var4 = this.H.l;
            wv6Var4.getClass();
            vc6 vc6Var = new vc6();
            vc6Var.a = this.n0 - wv6Var4.p;
            float f3 = this.y.f().a;
            if (f3 <= 0.0f && f3 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            kze.f(z);
            vc6Var.b = f3;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            kze.f(z2);
            vc6Var.c = j2;
            wc6 wc6Var = new wc6(vc6Var);
            if (wv6Var4.m == null) {
                z3 = true;
            }
            kze.p(z3);
            wv6Var4.a.s(wc6Var);
        }
        x0();
    }

    public final void C0(cvb cvbVar, s17 s17Var, cvb cvbVar2, s17 s17Var2, long j, boolean z) {
        Object obj;
        zh8 zh8Var;
        boolean t0 = t0(cvbVar, s17Var);
        Object obj2 = s17Var.a;
        if (!t0) {
            if (s17Var.c()) {
                zh8Var = zh8.d;
            } else {
                zh8Var = this.Y.o;
            }
            nd3 nd3Var = this.y;
            if (!nd3Var.f().equals(zh8Var)) {
                this.h.g(16);
                nd3Var.c(zh8Var);
                w(this.Y.o, zh8Var.a, false, false);
                return;
            }
            return;
        }
        zub zubVar = this.w;
        int i = cvbVar.g(obj2, zubVar).c;
        bvb bvbVar = this.s;
        cvbVar.n(i, bvbVar);
        xu6 xu6Var = bvbVar.i;
        String str = ifc.a;
        kd3 kd3Var = this.J;
        kd3Var.getClass();
        kd3Var.c = ifc.T(xu6Var.a);
        kd3Var.f = ifc.T(xu6Var.b);
        kd3Var.g = ifc.T(xu6Var.c);
        float f = xu6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        kd3Var.j = f;
        float f2 = xu6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        kd3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            kd3Var.c = -9223372036854775807L;
        }
        kd3Var.a();
        if (j != -9223372036854775807L) {
            kd3Var.d = k(cvbVar, obj2, j);
            kd3Var.a();
            return;
        }
        Object obj3 = bvbVar.a;
        if (!cvbVar2.p()) {
            obj = cvbVar2.m(cvbVar2.g(s17Var2.a, zubVar).c, bvbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        kd3Var.d = -9223372036854775807L;
        kd3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        yv6 yv6Var = this.H;
        yv6Var.p();
        wv6 wv6Var = yv6Var.m;
        if (wv6Var != null) {
            in6 in6Var = wv6Var.a;
            if ((!wv6Var.d || wv6Var.e) && !in6Var.e()) {
                cvb cvbVar = this.Y.a;
                if (wv6Var.e) {
                    in6Var.t();
                }
                for (ld3 ld3Var : this.f.o.values()) {
                    if (ld3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!wv6Var.d) {
                    long j = wv6Var.g.b;
                    wv6Var.d = true;
                    in6Var.o(this, j);
                    return;
                }
                vc6 vc6Var = new vc6();
                vc6Var.a = this.n0 - wv6Var.p;
                float f = this.y.f().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                kze.f(z);
                vc6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                kze.f(z2);
                vc6Var.c = j2;
                wc6 wc6Var = new wc6(vc6Var);
                if (wv6Var.m != null) {
                    z3 = false;
                }
                kze.p(z3);
                in6Var.s(wc6Var);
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
        c84 c84Var = this.Z;
        yh8 yh8Var = this.Y;
        boolean z3 = c84Var.a;
        if (c84Var.b != yh8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        c84Var.a = z4;
        c84Var.b = yh8Var;
        if (z4) {
            if (!yh8Var.a.p()) {
                yh8 yh8Var2 = this.Y;
                if (yh8Var2.a.b(yh8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                yh8 yh8Var3 = this.Y;
                kze.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", yh8Var3.b.a, yh8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            c84 c84Var2 = this.Z;
            v74 v74Var = this.G.b;
            v74Var.j.e(new lx3(v74Var, c84Var2, (byte) 10));
            this.Z = new c84(this.Y);
        }
    }

    public final void F(int i) {
        jd9 jd9Var = this.a[i];
        try {
            wv6 wv6Var = this.H.i;
            wv6Var.getClass();
            vh0 d = jd9Var.d(wv6Var);
            d.getClass();
            tv9 tv9Var = d.r;
            tv9Var.getClass();
            tv9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = jd9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            e5c e5cVar = this.H.i.o;
            rid.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(np4.c(((h84[]) e5cVar.d)[i].n())), e);
            e5c e5cVar2 = new e5c((id9[]) ((id9[]) e5cVar.c).clone(), (h84[]) ((h84[]) e5cVar.d).clone(), (g5c) e5cVar.e, (sv4) e5cVar.f);
            ((id9[]) e5cVar2.c)[i] = null;
            ((h84[]) e5cVar2.d)[i] = null;
            g(i);
            wv6 wv6Var2 = this.H.i;
            wv6Var2.a(e5cVar2, this.Y.s, false, new boolean[wv6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new w74(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(b84 b84Var) {
        boolean z;
        cvb b;
        this.Z.a(1);
        int i = b84Var.a;
        int i2 = b84Var.b;
        int i3 = b84Var.c;
        kna knaVar = b84Var.d;
        f27 f27Var = this.I;
        ArrayList arrayList = f27Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        f27Var.k = knaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((e27) arrayList.get(min)).d;
            ifc.S(i, i2, i3, arrayList);
            while (min <= max) {
                e27 e27Var = (e27) arrayList.get(min);
                e27Var.d = i4;
                i4 += e27Var.a.o.e.o();
                min++;
            }
            b = f27Var.b();
        } else {
            b = f27Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        md3 md3Var = this.f;
        ConcurrentHashMap concurrentHashMap = md3Var.o;
        long id = Thread.currentThread().getId();
        long j = md3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        kze.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        md3Var.p = id;
        ti8 ti8Var = this.L;
        ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
        if (ld3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(ti8Var, obj);
        } else {
            ld3Var.a++;
        }
        ld3 ld3Var2 = (ld3) concurrentHashMap.get(ti8Var);
        ld3Var2.getClass();
        Integer num = (Integer) md3Var.n.get(ti8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ld3Var2.c = i;
        ld3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        yh8 yh8Var = this.Y;
        boolean z2 = yh8Var.l;
        A0(this.Q.c(yh8Var.e, z2), yh8Var.n, yh8Var.m, z2);
        f27 f27Var = this.I;
        ArrayList arrayList = f27Var.c;
        kze.p(!f27Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            e27 e27Var = (e27) arrayList.get(i3);
            f27Var.e(e27Var);
            f27Var.h.add(e27Var);
        }
        f27Var.l = true;
        this.h.h(2);
    }

    public final void K(us2 us2Var) {
        ira iraVar;
        try {
            O(true, false, true, false);
            L();
            md3 md3Var = this.f;
            ti8 ti8Var = this.L;
            ConcurrentHashMap concurrentHashMap = md3Var.o;
            ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
            if (ld3Var != null) {
                int i = ld3Var.a - 1;
                ld3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ti8Var);
                    md3Var.d();
                }
            }
            if (md3Var.o.isEmpty()) {
                md3Var.p = -1L;
            }
            c10 c10Var = this.Q;
            c10Var.c = null;
            c10Var.a();
            c10Var.b(0);
            ue3 ue3Var = this.d;
            if (ue3Var.h != null) {
                kze.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ue3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (iraVar = ue3Var.i) != null) {
                iraVar.e();
                ue3Var.i = null;
            }
            ue3Var.a = null;
            ue3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            us2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            vh0 vh0Var = this.b[i];
            synchronized (vh0Var.a) {
                vh0Var.J = null;
            }
            jd9 jd9Var = this.a[i];
            vh0 vh0Var2 = jd9Var.a;
            boolean z2 = true;
            if (vh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            vh0Var2.t();
            jd9Var.e = false;
            vh0 vh0Var3 = jd9Var.c;
            if (vh0Var3 != null) {
                if (vh0Var3.n != 0) {
                    z2 = false;
                }
                kze.p(z2);
                vh0Var3.t();
                jd9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, kna knaVar) {
        boolean z = true;
        this.Z.a(1);
        f27 f27Var = this.I;
        f27Var.getClass();
        if (i < 0 || i > i2 || i2 > f27Var.c.size()) {
            z = false;
        }
        kze.f(z);
        f27Var.k = knaVar;
        f27Var.f(i, i2);
        u(f27Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        wv6 wv6Var = this.H.i;
        if (wv6Var != null && wv6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        yv6 yv6Var;
        long j2;
        jd9[] jd9VarArr;
        h84[] h84VarArr;
        wv6 wv6Var = this.H.i;
        if (wv6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = wv6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((fg2) this.y.c).a(j3);
        for (jd9 jd9Var : this.a) {
            long j4 = this.n0;
            vh0 d = jd9Var.d(wv6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (wv6 wv6Var2 = yv6Var.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            for (h84 h84Var : (h84[]) wv6Var2.o.d) {
                if (h84Var != null) {
                    h84Var.s();
                }
            }
        }
    }

    public final void R(cvb cvbVar, cvb cvbVar2) {
        if (cvbVar.p() && cvbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ht2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        jd9[] jd9VarArr;
        wv6 wv6Var;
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
        for (jd9 jd9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            vh0 vh0Var = jd9Var.c;
            vh0 vh0Var2 = jd9Var.a;
            if (jd9.k(vh0Var2)) {
                j2 = vh0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (vh0Var != null && vh0Var.n != 0) {
                j2 = Math.min(j2, vh0Var.j(j5, j6));
            }
            j3 = Math.min(j3, ifc.i0(j2));
        }
        if (this.Y.m()) {
            wv6 wv6Var2 = this.H.i;
            if (wv6Var2 != null) {
                wv6Var = wv6Var2.m;
            } else {
                wv6Var = null;
            }
            if (wv6Var != null) {
                if ((((float) ifc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) wv6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        s17 s17Var = this.H.i.g.a;
        long X = X(s17Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            yh8 yh8Var = this.Y;
            this.Y = x(s17Var, X, yh8Var.c, yh8Var.d, z, 5);
        }
    }

    public final void W(defpackage.e84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.W(e84):void");
    }

    public final long X(s17 s17Var, long j, boolean z, boolean z2) {
        yv6 yv6Var;
        jd9[] jd9VarArr;
        boolean z3;
        jd9[] jd9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        wv6 wv6Var = this.H.i;
        wv6 wv6Var2 = wv6Var;
        while (wv6Var2 != null && !s17Var.equals(wv6Var2.g.a)) {
            wv6Var2 = wv6Var2.m;
        }
        if (z || wv6Var != wv6Var2 || (wv6Var2 != null && wv6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (wv6Var2 != null) {
                while (true) {
                    yv6Var = this.H;
                    if (yv6Var.i == wv6Var2) {
                        break;
                    }
                    yv6Var.a();
                }
                yv6Var.s(wv6Var2);
                wv6Var2.p = 1000000000000L;
                kze.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(wv6Var2);
            }
        }
        f();
        if (this.U) {
            for (jd9 jd9Var : this.a) {
                if (jd9Var.j() && ((b = jd9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        yv6 yv6Var2 = this.H;
        if (wv6Var2 != null) {
            yv6Var2.s(wv6Var2);
            if (!wv6Var2.e) {
                wv6Var2.g = wv6Var2.g.b(j, -9223372036854775807L);
            } else if (wv6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && wv6Var2.g.a.equals(this.Y.b)) {
                        long j2 = wv6Var2.p + j;
                        boolean z5 = true;
                        for (jd9 jd9Var2 : this.a) {
                            if (jd9Var2.j()) {
                                vh0 d = jd9Var2.d(wv6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            in6 in6Var = wv6Var2.a;
                            long j3 = this.Y.s;
                            t1a t1aVar = t1a.e;
                            if (in6Var.h(j3, t1aVar) == wv6Var2.a.h(j, t1aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = wv6Var2.a.k(j);
                wv6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            yv6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(xi8 xi8Var) {
        xi8Var.getClass();
        xjb xjbVar = this.h;
        if (xi8Var.e == this.r) {
            synchronized (xi8Var) {
            }
            try {
                xi8Var.a.d(xi8Var.c, xi8Var.d);
                xi8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                xjbVar.h(2);
                return;
            } catch (Throwable th) {
                xi8Var.a(true);
                throw th;
            }
        }
        xjbVar.c(15, xi8Var).b();
    }

    public final void Z(xi8 xi8Var) {
        Looper looper = xi8Var.e;
        if (!looper.getThread().isAlive()) {
            rid.f("TAG", "Trying to send message on a dead thread.");
            xi8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new zw3(this, xi8Var));
    }

    @Override
    public final void a(vv6 vv6Var) {
        this.h.c(8, vv6Var).b();
    }

    public final void a0(wv6 wv6Var) {
        for (int i = 0; i < this.a.length; i++) {
            wv6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.o00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.b0(o00, boolean):void");
    }

    public final void c(a84 a84Var, int i) {
        this.Z.a(1);
        f27 f27Var = this.I;
        if (i == -1) {
            i = f27Var.c.size();
        }
        u(f27Var.a(i, a84Var.a, a84Var.b), false);
    }

    public final void c0(int i) {
        jd9[] jd9VarArr;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            byte b = vh0Var.b;
            if (b == 1 || b == 2) {
                vh0Var.d(10, Integer.valueOf(i));
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        jd9[] jd9VarArr;
        xx9 xx9Var;
        for (jd9 jd9Var : this.a) {
            if (this.U) {
                xx9Var = this.T;
            } else {
                xx9Var = null;
            }
            jd9Var.a.d(18, xx9Var);
            vh0 vh0Var = jd9Var.c;
            if (vh0Var != null) {
                vh0Var.d(18, xx9Var);
            }
        }
    }

    public final void d0(boolean z, us2 us2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (jd9 jd9Var : this.a) {
                    jd9Var.n();
                }
            }
        }
        if (us2Var != null) {
            us2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (jd9 jd9Var : this.a) {
                if (jd9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(y74 y74Var) {
        jd9[] jd9VarArr;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 4) {
                vh0Var.d(23, y74Var);
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(23, y74Var);
                }
            }
        }
    }

    public final void f() {
        jd9[] jd9VarArr;
        boolean z;
        vh0 vh0Var;
        if (this.P && e()) {
            for (jd9 jd9Var : this.a) {
                int c = jd9Var.c();
                nd3 nd3Var = this.y;
                if (jd9Var.g()) {
                    byte b = jd9Var.d;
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
                            vh0Var = jd9Var.a;
                        } catch (RuntimeException e) {
                            rid.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vh0Var = jd9Var.c;
                        vh0Var.getClass();
                    }
                    jd9Var.a(vh0Var, nd3Var);
                    try {
                        jd9Var.l(z);
                    } catch (RuntimeException e2) {
                        rid.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    jd9Var.d = b2;
                }
                this.l0 -= c - jd9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(a84 a84Var) {
        this.Z.a(1);
        int i = a84Var.c;
        kna knaVar = a84Var.b;
        ArrayList arrayList = a84Var.a;
        if (i != -1) {
            this.m0 = new e84(new dj8(arrayList, knaVar), a84Var.c, a84Var.d);
        }
        f27 f27Var = this.I;
        ArrayList arrayList2 = f27Var.c;
        f27Var.f(0, arrayList2.size());
        u(f27Var.a(arrayList2.size(), arrayList, knaVar), false);
    }

    public final void g(int i) {
        jd9[] jd9VarArr = this.a;
        int c = jd9VarArr[i].c();
        jd9 jd9Var = jd9VarArr[i];
        vh0 vh0Var = jd9Var.a;
        nd3 nd3Var = this.y;
        jd9Var.a(vh0Var, nd3Var);
        vh0 vh0Var2 = jd9Var.c;
        if (vh0Var2 != null) {
            byte b = jd9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            jd9Var.a(vh0Var2, nd3Var);
            jd9Var.l(false);
            if (z) {
                vh0 vh0Var3 = jd9Var.a;
                vh0Var2.getClass();
                vh0Var2.d(17, vh0Var3);
            }
        }
        jd9Var.d = (byte) 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.h():void");
    }

    public final void h0(zh8 zh8Var) {
        this.h.g(16);
        nd3 nd3Var = this.y;
        nd3Var.c(zh8Var);
        zh8 f = nd3Var.f();
        w(f, f.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        xjb xjbVar;
        int i2;
        wv6 wv6Var;
        s17 s17Var;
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
                    W((e84) message.obj);
                    break;
                case 4:
                    h0((zh8) message.obj);
                    break;
                case 5:
                    this.S = (t1a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((us2) message.obj);
                    return true;
                case 8:
                    v((vv6) message.obj);
                    break;
                case 9:
                    q((vv6) message.obj);
                    break;
                case 10:
                    this.d.i((d5c) message.obj);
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
                    d0(z3, (us2) message.obj);
                    break;
                case 14:
                    Y((xi8) message.obj);
                    break;
                case 15:
                    Z((xi8) message.obj);
                    break;
                case 16:
                    zh8 zh8Var = (zh8) message.obj;
                    w(zh8Var, zh8Var.a, true, false);
                    break;
                case 17:
                    f0((a84) message.obj);
                    break;
                case 18:
                    c((a84) message.obj, message.arg1);
                    break;
                case 19:
                    I((b84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (kna) message.obj);
                    break;
                case 21:
                    n0((kna) message.obj);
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
                    i0((k74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (us2) pair.second);
                    break;
                case 31:
                    o00 o00Var = (o00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(o00Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    p();
                    break;
                case 35:
                    p0((uhc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    e84 e84Var = this.W;
                    if (e84Var != null) {
                        W(e84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((xx9) message.obj);
                    break;
                case 39:
                    e0((y74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (i74 e) {
            e = e;
            byte b = e.d;
            yv6 yv6Var = this.H;
            if (b == 1 && e.r == null) {
                jd9 jd9Var = this.a[e.f];
                wv6 wv6Var2 = yv6Var.i;
                while (true) {
                    if (wv6Var2 != null) {
                        if (jd9Var.i(wv6Var2)) {
                            break;
                        }
                        wv6Var2 = wv6Var2.m;
                    } else {
                        wv6Var2 = yv6Var.d();
                        break;
                    }
                }
                if (wv6Var2 != null) {
                    e = e.a(wv6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            xjb xjbVar2 = this.h;
            if (b2 == 1 && (s17Var = e.r) != null && A(i5, s17Var)) {
                this.v0 = true;
                f();
                wv6 k = yv6Var.k(i5);
                wv6 wv6Var3 = yv6Var.i;
                if (wv6Var3 != k) {
                    while (wv6Var3 != null) {
                        wv6 wv6Var4 = wv6Var3.m;
                        if (wv6Var4 == k) {
                            break;
                        }
                        wv6Var3 = wv6Var4;
                    }
                }
                yv6Var.s(wv6Var3);
                if (this.Y.e != 4) {
                    C();
                    xjbVar2.h(2);
                }
            } else {
                i74 i74Var = this.r0;
                if (i74Var != null) {
                    i74Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && yv6Var.i != yv6Var.f()) {
                    wv6 wv6Var5 = yv6Var.i;
                    while (true) {
                        if (wv6Var5 != null) {
                            if (wv6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            wv6Var5 = wv6Var5.m;
                        } else {
                            wv6Var5 = yv6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        wv6Var = yv6Var.i;
                        if (wv6Var == wv6Var5) {
                            break;
                        }
                        yv6Var.a();
                    }
                    kze.k(wv6Var);
                    E(message.what);
                    xv6 xv6Var = wv6Var.g;
                    s17 s17Var2 = xv6Var.a;
                    long j = xv6Var.b;
                    xjbVar = xjbVar2;
                    this.Y = x(s17Var2, j, xv6Var.d, j, true, 0);
                } else {
                    xjbVar = xjbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rid.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    wjb c = xjbVar.c(25, e);
                    Handler handler = xjbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rid.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (RuntimeException e2) {
            i74 i74Var2 = new i74(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1004);
            rid.d("ExoPlayerImplInternal", "Playback error", i74Var2);
            v0(true, false);
            this.Y = this.Y.f(i74Var2);
        } catch (ki0 e3) {
            s(e3, 1002);
        } catch (q08 e4) {
            boolean z7 = e4.a;
            byte b3 = e4.b;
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
                s(e4, i3);
            }
            i3 = i;
            s(e4, i3);
        } catch (qs3 e5) {
            s(e5, e5.a);
        } catch (s83 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(wv6 wv6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        jd9 jd9Var = this.a[i];
        boolean j2 = jd9Var.j();
        vh0 vh0Var = jd9Var.a;
        if (!j2) {
            if (wv6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            e5c e5cVar = wv6Var.o;
            id9 id9Var = ((id9[]) e5cVar.c)[i];
            h84 h84Var = ((h84[]) e5cVar.d)[i];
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
            tv9 tv9Var = wv6Var.c[i];
            long j3 = wv6Var.p;
            s17 s17Var = wv6Var.g.a;
            vh0 vh0Var2 = jd9Var.c;
            if (h84Var != null) {
                i2 = h84Var.length();
            } else {
                i2 = 0;
            }
            np4[] np4VarArr = new np4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                h84Var.getClass();
                np4VarArr[i3] = h84Var.i(i3);
            }
            byte b = jd9Var.d;
            nd3 nd3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                jd9Var.f = true;
                vh0Var2.getClass();
                if (vh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                kze.p(z6);
                vh0Var2.d = id9Var;
                vh0Var2.H = s17Var;
                vh0Var2.n = (byte) 1;
                vh0Var2.r(z4, z2);
                vh0Var2.C(np4VarArr, tv9Var, j, j3, s17Var);
                vh0Var2.D(j, z4, true);
                nd3Var.i(vh0Var2);
            } else {
                jd9Var.e = true;
                if (vh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                kze.p(z5);
                vh0Var.d = id9Var;
                vh0Var.H = s17Var;
                vh0Var.n = (byte) 1;
                vh0Var.r(z4, z2);
                vh0Var.C(np4VarArr, tv9Var, j, j3, s17Var);
                vh0Var.D(j, z4, true);
                nd3Var.i(vh0Var);
            }
            z74 z74Var = new z74(this);
            vh0 d = jd9Var.d(wv6Var);
            d.getClass();
            d.d(11, z74Var);
            if (z3 && z2) {
                jd9Var.p();
            }
        }
    }

    public final void i0(k74 k74Var) {
        this.t0 = k74Var;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.getClass();
        k74Var.getClass();
        if (!yv6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < yv6Var.q.size(); i++) {
                ((wv6) yv6Var.q.get(i)).i();
            }
            yv6Var.q = arrayList;
            yv6Var.m = null;
            yv6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        jd9[] jd9VarArr;
        f84 f84Var;
        long j2;
        kze.p(!z());
        wv6 d = this.H.d();
        e5c e5cVar = d.o;
        int i = 0;
        while (true) {
            jd9VarArr = this.a;
            if (i >= jd9VarArr.length) {
                break;
            }
            if (!e5cVar.q(i)) {
                jd9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < jd9VarArr.length) {
            if (e5cVar.q(i2) && !jd9VarArr[i2].i(d)) {
                f84Var = this;
                j2 = j;
                f84Var.i(d, i2, zArr[i2], j2);
            } else {
                f84Var = this;
                j2 = j;
            }
            i2++;
            this = f84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.g = i;
        int w = yv6Var.w(cvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(cvb cvbVar, Object obj, long j) {
        zub zubVar = this.w;
        int i = cvbVar.g(obj, zubVar).c;
        bvb bvbVar = this.s;
        cvbVar.n(i, bvbVar);
        if (bvbVar.e == -9223372036854775807L || !bvbVar.a() || !bvbVar.h) {
            return -9223372036854775807L;
        }
        return ifc.T(ifc.E(bvbVar.f) - bvbVar.e) - (j + zubVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            e84 e84Var = this.W;
            xjb xjbVar = this.h;
            if (e84Var != null && this.V && !xjbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new om3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            xjbVar.g(37);
            e84 e84Var2 = this.W;
            if (e84Var2 != null) {
                W(e84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(cvb cvbVar) {
        long j = 0;
        if (cvbVar.p()) {
            return Pair.create(yh8.u, 0L);
        }
        int a = cvbVar.a(this.h0);
        Pair i = cvbVar.i(this.s, this.w, a, -9223372036854775807L);
        s17 u = this.H.u(this.Y, cvbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zub zubVar = this.w;
            cvbVar.g(obj, zubVar);
            if (u.c == zubVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(xx9 xx9Var) {
        this.T = xx9Var;
        d();
    }

    public final long m(wv6 wv6Var, int i) {
        if (wv6Var == null) {
            return 0L;
        }
        if (wv6Var.e) {
            jd9[] jd9VarArr = this.a;
            if (jd9VarArr[i].i(wv6Var)) {
                vh0 d = jd9VarArr[i].d(wv6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return wv6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        cvb cvbVar = this.Y.a;
        yv6 yv6Var = this.H;
        yv6Var.h = z;
        int w = yv6Var.w(cvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        wv6 wv6Var = this.H.l;
        if (wv6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - wv6Var.p));
    }

    public final void n0(kna knaVar) {
        this.Z.a(1);
        f27 f27Var = this.I;
        int size = f27Var.c.size();
        if (knaVar.c() != size) {
            knaVar = knaVar.a().b(0, size);
        }
        f27Var.k = knaVar;
        u(f27Var.b(), false);
    }

    public final void o(int i) {
        yh8 yh8Var = this.Y;
        A0(i, yh8Var.n, yh8Var.m, yh8Var.l);
    }

    public final void o0(int i) {
        yh8 yh8Var = this.Y;
        if (yh8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && yh8Var.p) {
                yh8Var = yh8Var.i(false);
                this.Y = yh8Var;
            }
            this.Y = yh8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(uhc uhcVar) {
        jd9[] jd9VarArr;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            byte b = vh0Var.b;
            if (b == 2 || b == 4) {
                vh0Var.d(7, uhcVar);
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(7, uhcVar);
                }
            }
        }
    }

    public final void q(vv6 vv6Var) {
        yv6 yv6Var = this.H;
        wv6 wv6Var = yv6Var.l;
        if (wv6Var != null && wv6Var.a == vv6Var) {
            yv6Var.r(this.n0);
            C();
            return;
        }
        wv6 wv6Var2 = yv6Var.m;
        if (wv6Var2 != null && wv6Var2.a == vv6Var) {
            D();
        }
    }

    public final void q0(Object obj, us2 us2Var) {
        jd9[] jd9VarArr;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 2) {
                byte b = jd9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    vh0Var.d(1, obj);
                } else {
                    vh0 vh0Var2 = jd9Var.c;
                    vh0Var2.getClass();
                    vh0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (us2Var != null) {
            us2Var.e();
        }
    }

    @Override
    public final void r(bba bbaVar) {
        this.h.c(9, (vv6) bbaVar).b();
    }

    public final void r0(float f) {
        jd9[] jd9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.a;
            if (vh0Var.b == 1) {
                vh0Var.d(2, Float.valueOf(f2));
                vh0 vh0Var2 = jd9Var.c;
                if (vh0Var2 != null) {
                    vh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        i74 i74Var = new i74(0, iOException, i);
        wv6 wv6Var = this.H.i;
        if (wv6Var != null) {
            i74Var = i74Var.a(wv6Var.g.a);
        }
        rid.d("ExoPlayerImplInternal", "Playback error", i74Var);
        v0(false, false);
        this.Y = this.Y.f(i74Var);
    }

    public final boolean s0() {
        yh8 yh8Var = this.Y;
        if (yh8Var.l && yh8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        s17 s17Var;
        long d;
        wv6 wv6Var = this.H.l;
        if (wv6Var == null) {
            s17Var = this.Y.b;
        } else {
            s17Var = wv6Var.g.a;
        }
        boolean equals = this.Y.k.equals(s17Var);
        if (!equals) {
            this.Y = this.Y.c(s17Var);
        }
        yh8 yh8Var = this.Y;
        if (wv6Var == null) {
            d = yh8Var.s;
        } else {
            d = wv6Var.d();
        }
        yh8Var.q = d;
        yh8 yh8Var2 = this.Y;
        yh8Var2.r = n(yh8Var2.q);
        if ((!equals || z) && wv6Var != null && wv6Var.e) {
            y0(wv6Var.g.a, wv6Var.o);
        }
    }

    public final boolean t0(cvb cvbVar, s17 s17Var) {
        if (!s17Var.c() && !cvbVar.p()) {
            int i = cvbVar.g(s17Var.a, this.w).c;
            bvb bvbVar = this.s;
            cvbVar.n(i, bvbVar);
            if (bvbVar.a() && bvbVar.h && bvbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.cvb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.u(cvb, boolean):void");
    }

    public final void u0() {
        wv6 wv6Var = this.H.i;
        if (wv6Var != null) {
            e5c e5cVar = wv6Var.o;
            int i = 0;
            while (true) {
                jd9[] jd9VarArr = this.a;
                if (i < jd9VarArr.length) {
                    if (e5cVar.q(i)) {
                        jd9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(vv6 vv6Var) {
        wv6 wv6Var;
        f84 f84Var;
        yv6 yv6Var = this.H;
        wv6 wv6Var2 = yv6Var.l;
        nd3 nd3Var = this.y;
        if (wv6Var2 != null && wv6Var2.a == vv6Var) {
            wv6Var2.getClass();
            if (!wv6Var2.e) {
                float f = nd3Var.f().a;
                yh8 yh8Var = this.Y;
                wv6Var2.f(f, yh8Var.a, yh8Var.l);
            }
            y0(wv6Var2.g.a, wv6Var2.o);
            if (wv6Var2 == yv6Var.i) {
                Q(wv6Var2.g.b, true);
                kze.p(!z());
                j(yv6Var.d().e(), new boolean[this.a.length]);
                a0(wv6Var2);
                yh8 yh8Var2 = this.Y;
                s17 s17Var = yh8Var2.b;
                long j = wv6Var2.g.b;
                f84Var = this;
                f84Var.Y = x(s17Var, j, yh8Var2.c, j, false, 5);
            } else {
                f84Var = this;
            }
            f84Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < yv6Var.q.size()) {
                wv6Var = (wv6) yv6Var.q.get(i);
                if (wv6Var.a == vv6Var) {
                    break;
                }
                i++;
            } else {
                wv6Var = null;
                break;
            }
        }
        if (wv6Var != null) {
            kze.p(!wv6Var.e);
            float f2 = nd3Var.f().a;
            yh8 yh8Var3 = this.Y;
            wv6Var.f(f2, yh8Var3.a, yh8Var3.l);
            wv6 wv6Var3 = yv6Var.m;
            if (wv6Var3 != null && wv6Var3.a == vv6Var) {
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
        md3 md3Var = this.f;
        ConcurrentHashMap concurrentHashMap = md3Var.o;
        ti8 ti8Var = this.L;
        ld3 ld3Var = (ld3) concurrentHashMap.get(ti8Var);
        if (ld3Var != null) {
            int i = ld3Var.a - 1;
            ld3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ti8Var);
                md3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(zh8 zh8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(zh8Var);
        }
        float f2 = zh8Var.a;
        wv6 wv6Var = this.H.i;
        while (true) {
            i = 0;
            if (wv6Var == null) {
                break;
            }
            h84[] h84VarArr = (h84[]) wv6Var.o.d;
            int length = h84VarArr.length;
            while (i < length) {
                h84 h84Var = h84VarArr[i];
                if (h84Var != null) {
                    h84Var.q(f2);
                }
                i++;
            }
            wv6Var = wv6Var.m;
        }
        jd9[] jd9VarArr = this.a;
        int length2 = jd9VarArr.length;
        while (i < length2) {
            jd9 jd9Var = jd9VarArr[i];
            float f3 = zh8Var.a;
            jd9Var.a.E(f, f3);
            vh0 vh0Var = jd9Var.c;
            if (vh0Var != null) {
                vh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        jd9[] jd9VarArr;
        nd3 nd3Var = this.y;
        nd3Var.b = false;
        fg2 fg2Var = (fg2) nd3Var.c;
        if (fg2Var.c) {
            fg2Var.a(fg2Var.g());
            fg2Var.c = false;
        }
        for (jd9 jd9Var : this.a) {
            vh0 vh0Var = jd9Var.c;
            vh0 vh0Var2 = jd9Var.a;
            if (jd9.k(vh0Var2)) {
                jd9.b(vh0Var2);
            }
            if (vh0Var != null && vh0Var.n != 0) {
                jd9.b(vh0Var);
            }
        }
    }

    public final yh8 x(s17 s17Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        bc9 bc9Var;
        wv6 wv6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && s17Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        yh8 yh8Var = this.Y;
        v4c v4cVar = yh8Var.h;
        e5c e5cVar = yh8Var.i;
        List list = yh8Var.j;
        if (this.I.l) {
            wv6 wv6Var2 = this.H.i;
            if (wv6Var2 == null) {
                v4cVar = v4c.d;
                e5cVar = this.e;
            } else {
                v4cVar = wv6Var2.n;
                e5cVar = wv6Var2.o;
            }
            h84[] h84VarArr = (h84[]) e5cVar.d;
            ?? cq5Var = new cq5(4);
            boolean z6 = false;
            for (h84 h84Var : h84VarArr) {
                if (h84Var != null) {
                    yh7 yh7Var = h84Var.i(0).m;
                    if (yh7Var == null) {
                        cq5Var.c(new yh7(new wh7[0]));
                    } else {
                        cq5Var.c(yh7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                bc9Var = cq5Var.f();
            } else {
                iq5 iq5Var = kq5.b;
                bc9Var = bc9.e;
            }
            list = bc9Var;
            if (wv6Var2 != null) {
                xv6 xv6Var = wv6Var2.g;
                if (xv6Var.d != j2) {
                    wv6Var2.g = xv6Var.a(j2);
                }
            }
            jd9[] jd9VarArr = this.a;
            if (!z() && (wv6Var = this.H.i) != null) {
                e5c e5cVar2 = wv6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < jd9VarArr.length) {
                        if (e5cVar2.q(i2)) {
                            if (jd9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((id9[]) e5cVar2.c)[i2].a != 0) {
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
        } else if (!s17Var.equals(yh8Var.b)) {
            v4cVar = v4c.d;
            e5cVar = this.e;
            iq5 iq5Var2 = kq5.b;
            list = bc9.e;
        }
        e5c e5cVar3 = e5cVar;
        List list2 = list;
        v4c v4cVar2 = v4cVar;
        if (z) {
            c84 c84Var = this.Z;
            if (c84Var.d && c84Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kze.f(z3);
            } else {
                c84Var.a = true;
                c84Var.d = true;
                c84Var.e = i;
            }
        }
        yh8 yh8Var2 = this.Y;
        return yh8Var2.d(s17Var, j, j2, j3, n(yh8Var2.q), v4cVar2, e5cVar3, list2);
    }

    public final void x0() {
        boolean z;
        wv6 wv6Var = this.H.l;
        if (!this.f0 && (wv6Var == null || !wv6Var.a.e())) {
            z = false;
        } else {
            z = true;
        }
        yh8 yh8Var = this.Y;
        if (z != yh8Var.g) {
            this.Y = yh8Var.b(z);
        }
    }

    public final void y0(defpackage.s17 r9, defpackage.e5c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f84.y0(s17, e5c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            yv6 yv6Var = this.H;
            if (yv6Var.i != yv6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        f27 f27Var = this.I;
        f27Var.getClass();
        ArrayList arrayList = f27Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        kze.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((e27) arrayList.get(i3)).a.t((dv6) list.get(i3 - i));
        }
        u(f27Var.b(), false);
    }
}
