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
public final class d94 implements Handler.Callback, tx6, ukc {
    public static final long x0 = hic.i0(10000);
    public final ArrayList E;
    public final rmb F;
    public final k84 G;
    public final xx6 H;
    public final f47 I;
    public final be3 J;
    public final short K;
    public final ol8 L;
    public final boolean M;
    public final dc3 N;
    public final tmb O;
    public final boolean P;
    public final a10 Q;
    public boolean R;
    public l4a S;
    public p0a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public tk8 Y;
    public a94 Z;
    public final bg9[] a;
    public boolean a0;
    public final sh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final b8c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final tmb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final qrf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final wxb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final uxb w;
    public float w0;
    public final long x;
    public final ee3 y;

    public d94(Context context, sh0[] sh0VarArr, sh0[] sh0VarArr2, lf3 lf3Var, b8c b8cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, l4a l4aVar, be3 be3Var, long j, boolean z2, Looper looper, rmb rmbVar, k84 k84Var, ol8 ol8Var, final ukc ukcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = b8cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l4aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = rmbVar;
        this.L = ol8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = p0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        txb txbVar = xxb.a;
        tk8 k = tk8.k(b8cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new sh0[sh0VarArr.length];
        this.c = new boolean[sh0VarArr.length];
        lf3Var.getClass();
        this.a = new bg9[sh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < sh0VarArr.length; i2++) {
            sh0 sh0Var = sh0VarArr[i2];
            sh0Var.e = i2;
            sh0Var.f = ol8Var;
            sh0Var.h = rmbVar;
            this.b[i2] = sh0Var;
            sh0 sh0Var2 = this.b[i2];
            synchronized (sh0Var2.a) {
                sh0Var2.J = lf3Var;
            }
            sh0 sh0Var3 = sh0VarArr2[i2];
            if (sh0Var3 != null) {
                sh0Var3.e = i2;
                sh0Var3.f = ol8Var;
                sh0Var3.h = rmbVar;
                z4 = true;
            }
            this.a[i2] = new bg9(sh0VarArr[i2], sh0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, rmbVar);
        this.E = new ArrayList();
        this.s = new wxb();
        this.w = new uxb();
        w2f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        tmb a = rmbVar.a(looper, null);
        this.O = a;
        this.H = new xx6(dc3Var, a, new iw3(this, (byte) 15), sh0VarArr.length);
        this.I = new f47(this, dc3Var, a, ol8Var, kc3Var);
        qrf qrfVar = new qrf((byte) 2);
        this.n = qrfVar;
        Looper p = qrfVar.p();
        this.r = p;
        tmb a2 = rmbVar.a(p, this);
        this.h = a2;
        this.Q = new a10(context, p, this);
        a2.c(35, new ukc() {
            @Override
            public final void b(long j2, long j3, dr4 dr4Var, MediaFormat mediaFormat) {
                ukcVar.b(j2, j3, dr4Var, mediaFormat);
                d94.this.b(j2, j3, dr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(xxb xxbVar, c94 c94Var, boolean z, int i, boolean z2, wxb wxbVar, uxb uxbVar) {
        xxb xxbVar2;
        int T;
        xxb xxbVar3 = c94Var.a;
        if (!xxbVar.p()) {
            if (xxbVar3.p()) {
                xxbVar2 = xxbVar;
            } else {
                xxbVar2 = xxbVar3;
            }
            try {
                Pair i2 = xxbVar2.i(wxbVar, uxbVar, c94Var.b, c94Var.c);
                if (!xxbVar.equals(xxbVar2)) {
                    if (xxbVar.b(i2.first) != -1) {
                        if (xxbVar2.g(i2.first, uxbVar).f && xxbVar2.m(uxbVar.c, wxbVar, 0L).m == xxbVar2.b(i2.first)) {
                            return xxbVar.i(wxbVar, uxbVar, xxbVar.g(i2.first, uxbVar).c, c94Var.c);
                        }
                    } else if (z && (T = T(wxbVar, uxbVar, i, z2, i2.first, xxbVar2, xxbVar)) != -1) {
                        return xxbVar.i(wxbVar, uxbVar, T, -9223372036854775807L);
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

    public static int T(wxb wxbVar, uxb uxbVar, int i, boolean z, Object obj, xxb xxbVar, xxb xxbVar2) {
        wxb wxbVar2 = wxbVar;
        xxb xxbVar3 = xxbVar;
        Object obj2 = xxbVar3.m(xxbVar3.g(obj, uxbVar).c, wxbVar, 0L).a;
        for (int i2 = 0; i2 < xxbVar2.o(); i2++) {
            if (xxbVar2.m(i2, wxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = xxbVar3.b(obj);
        int h = xxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            xxb xxbVar4 = xxbVar3;
            int d = xxbVar4.d(b, uxbVar, wxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = xxbVar2.b(xxbVar4.l(d));
            i4++;
            xxbVar3 = xxbVar4;
            b = d;
            wxbVar2 = wxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return xxbVar2.f(i3, uxbVar, false).c;
    }

    public static boolean y(vx6 vx6Var) {
        ky9[] ky9VarArr;
        long e;
        if (vx6Var != null) {
            try {
                ip6 ip6Var = vx6Var.a;
                if (!vx6Var.e) {
                    ip6Var.j();
                } else {
                    for (ky9 ky9Var : vx6Var.c) {
                        if (ky9Var != null) {
                            ky9Var.g();
                        }
                    }
                }
                if (!vx6Var.e) {
                    e = 0;
                } else {
                    e = ip6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, s37 s37Var) {
        xx6 xx6Var = this.H;
        vx6 vx6Var = xx6Var.k[i];
        if (vx6Var != null && vx6Var.g.a.equals(s37Var)) {
            return this.a[i].h(xx6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        f94[] f94VarArr;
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
        tk8 tk8Var = this.Y;
        if (tk8Var.l != z2 || tk8Var.n != i2 || tk8Var.m != i3) {
            this.Y = tk8Var.e(i3, i2, z2);
            D0(false, false);
            xx6 xx6Var = this.H;
            for (vx6 vx6Var = xx6Var.i; vx6Var != null; vx6Var = vx6Var.m) {
                for (f94 f94Var : (f94[]) vx6Var.o.d) {
                    if (f94Var != null) {
                        f94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                tk8 tk8Var2 = this.Y;
                if (tk8Var2.p) {
                    this.Y = tk8Var2.i(false);
                }
                xx6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            tmb tmbVar = this.h;
            if (i4 == 3) {
                ee3 ee3Var = this.y;
                ee3Var.b = true;
                ((pg2) ee3Var.c).b();
                u0();
                tmbVar.h(2);
            } else if (i4 == 2) {
                tmbVar.h(2);
            }
        }
    }

    public final boolean B() {
        vx6 vx6Var = this.H.i;
        long j = vx6Var.g.e;
        if (vx6Var.e) {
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
        vx6 vx6Var = this.H.i;
        if (vx6Var != null) {
            if (vx6Var.e) {
                j = vx6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!vx6Var.g()) {
                    this.H.s(vx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    tk8 tk8Var = this.Y;
                    this.Y = x(tk8Var.b, j, tk8Var.c, j, true, 5);
                }
            } else {
                ee3 ee3Var = this.y;
                boolean z = z();
                pg2 pg2Var = (pg2) ee3Var.c;
                sh0 sh0Var = (sh0) ee3Var.e;
                if (sh0Var != null && !sh0Var.n() && ((!z || ((sh0) ee3Var.e).n == 2) && (((sh0) ee3Var.e).o() || (!z && !((sh0) ee3Var.e).m())))) {
                    gq6 gq6Var = (gq6) ee3Var.f;
                    gq6Var.getClass();
                    long j5 = gq6Var.j();
                    if (ee3Var.a) {
                        if (j5 < pg2Var.j()) {
                            if (pg2Var.c) {
                                pg2Var.a(pg2Var.j());
                                pg2Var.c = false;
                            }
                        } else {
                            ee3Var.a = false;
                            if (ee3Var.b) {
                                pg2Var.b();
                            }
                        }
                    }
                    pg2Var.a(j5);
                    uk8 i = gq6Var.i();
                    if (!i.equals((uk8) pg2Var.e)) {
                        pg2Var.c(i);
                        ((d94) ee3Var.d).h.c(16, i).b();
                    }
                } else {
                    ee3Var.a = true;
                    if (ee3Var.b) {
                        pg2Var.b();
                    }
                }
                long j6 = ee3Var.j();
                this.n0 = j6;
                long j7 = j6 - vx6Var.p;
                long j8 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    tk8 tk8Var2 = this.Y;
                    tk8Var2.a.b(tk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        rkc.c();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        rkc.c();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    tk8 tk8Var3 = this.Y;
                    this.Y = x(tk8Var3.b, j7, tk8Var3.c, j7, z2, 6);
                } else {
                    tk8 tk8Var4 = this.Y;
                    tk8Var4.s = j7;
                    tk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            tk8 tk8Var5 = this.Y;
            tk8Var5.r = n(tk8Var5.q);
            tk8 tk8Var6 = this.Y;
            if (tk8Var6.l && tk8Var6.e == 3 && t0(tk8Var6.a, tk8Var6.b)) {
                tk8 tk8Var7 = this.Y;
                float f2 = 1.0f;
                if (tk8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long k = k(tk8Var7.a, tk8Var7.b.a, tk8Var7.s);
                    long j9 = this.Y.r;
                    if (be3Var.c != -9223372036854775807L) {
                        long j10 = k - j9;
                        if (be3Var.m == -9223372036854775807L) {
                            be3Var.m = j10;
                            be3Var.n = 0L;
                        } else {
                            be3Var.m = Math.max(j10, (((float) j10) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            be3Var.n = (9.999871E-4f * ((float) Math.abs(j10 - max))) + (((float) be3Var.n) * 0.999f);
                        }
                        if (be3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - be3Var.l < 1000) {
                                f2 = be3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        be3Var.l = SystemClock.elapsedRealtime();
                        long j11 = (be3Var.n * 3) + be3Var.m;
                        if (be3Var.h > j11) {
                            float T = (float) hic.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j11, be3Var.e, be3Var.h - (((be3Var.k - 1.0f) * T) + ((be3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j12 = jArr[i2];
                                if (j12 > j4) {
                                    j4 = j12;
                                }
                            }
                            be3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = hic.j(k - (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f), be3Var.h, j11);
                            be3Var.h = j4;
                            long j13 = be3Var.g;
                            if (j13 != -9223372036854775807L && j4 > j13) {
                                be3Var.h = j13;
                                j4 = j13;
                            }
                        }
                        long j14 = k - j4;
                        if (Math.abs(j14) < be3Var.a) {
                            be3Var.k = 1.0f;
                        } else {
                            f2 = hic.h((f * ((float) j14)) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        uk8 uk8Var = new uk8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(uk8Var);
                        w(this.Y.o, this.y.i().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long e;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            vx6 vx6Var = this.H.l;
            if (!vx6Var.e) {
                e = 0;
            } else {
                e = vx6Var.a.e();
            }
            long n = n(e);
            vx6 vx6Var2 = this.H.i;
            if (t0(this.Y.a, vx6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            ol8 ol8Var = this.L;
            xxb xxbVar = this.Y.a;
            s37 s37Var = vx6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            fe6 fe6Var = new fe6(ol8Var, xxbVar, s37Var, n, f, this.d0, j);
            c = this.f.c(fe6Var);
            vx6 vx6Var3 = this.H.i;
            if (!c && vx6Var3.e && n < 500000 && this.x > 0) {
                vx6Var3.a.l(this.Y.s);
                c = this.f.c(fe6Var);
            }
        }
        this.f0 = c;
        if (c) {
            vx6 vx6Var4 = this.H.l;
            vx6Var4.getClass();
            we6 we6Var = new we6();
            we6Var.a = this.n0 - vx6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            w2f.f(z);
            we6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            w2f.f(z2);
            we6Var.c = j2;
            xe6 xe6Var = new xe6(we6Var);
            if (vx6Var4.m == null) {
                z3 = true;
            }
            w2f.p(z3);
            vx6Var4.a.r(xe6Var);
        }
        x0();
    }

    public final void C0(xxb xxbVar, s37 s37Var, xxb xxbVar2, s37 s37Var2, long j, boolean z) {
        Object obj;
        uk8 uk8Var;
        boolean t0 = t0(xxbVar, s37Var);
        Object obj2 = s37Var.a;
        if (!t0) {
            if (s37Var.c()) {
                uk8Var = uk8.d;
            } else {
                uk8Var = this.Y.o;
            }
            ee3 ee3Var = this.y;
            if (!ee3Var.i().equals(uk8Var)) {
                this.h.g(16);
                ee3Var.c(uk8Var);
                w(this.Y.o, uk8Var.a, false, false);
                return;
            }
            return;
        }
        uxb uxbVar = this.w;
        int i = xxbVar.g(obj2, uxbVar).c;
        wxb wxbVar = this.s;
        xxbVar.n(i, wxbVar);
        ww6 ww6Var = wxbVar.i;
        String str = hic.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = hic.T(ww6Var.a);
        be3Var.f = hic.T(ww6Var.b);
        be3Var.g = hic.T(ww6Var.c);
        float f = ww6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = ww6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = k(xxbVar, obj2, j);
            be3Var.a();
            return;
        }
        Object obj3 = wxbVar.a;
        if (!xxbVar2.p()) {
            obj = xxbVar2.m(xxbVar2.g(s37Var2.a, uxbVar).c, wxbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        be3Var.d = -9223372036854775807L;
        be3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        xx6 xx6Var = this.H;
        xx6Var.p();
        vx6 vx6Var = xx6Var.m;
        if (vx6Var != null) {
            ip6 ip6Var = vx6Var.a;
            if ((!vx6Var.d || vx6Var.e) && !ip6Var.f()) {
                xxb xxbVar = this.Y.a;
                if (vx6Var.e) {
                    ip6Var.s();
                }
                for (ce3 ce3Var : this.f.o.values()) {
                    if (ce3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!vx6Var.d) {
                    long j = vx6Var.g.b;
                    vx6Var.d = true;
                    ip6Var.o(this, j);
                    return;
                }
                we6 we6Var = new we6();
                we6Var.a = this.n0 - vx6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                w2f.f(z);
                we6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                w2f.f(z2);
                we6Var.c = j2;
                xe6 xe6Var = new xe6(we6Var);
                if (vx6Var.m != null) {
                    z3 = false;
                }
                w2f.p(z3);
                ip6Var.r(xe6Var);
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
        a94 a94Var = this.Z;
        tk8 tk8Var = this.Y;
        boolean z3 = a94Var.a;
        if (a94Var.b != tk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        a94Var.a = z4;
        a94Var.b = tk8Var;
        if (z4) {
            if (!tk8Var.a.p()) {
                tk8 tk8Var2 = this.Y;
                if (tk8Var2.a.b(tk8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                tk8 tk8Var3 = this.Y;
                w2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", tk8Var3.b.a, tk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new c24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        bg9 bg9Var = this.a[i];
        try {
            vx6 vx6Var = this.H.i;
            vx6Var.getClass();
            sh0 d = bg9Var.d(vx6Var);
            d.getClass();
            ky9 ky9Var = d.r;
            ky9Var.getClass();
            ky9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = bg9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            b8c b8cVar = this.H.i.o;
            bmd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(dr4.c(((f94[]) b8cVar.d)[i].n())), e);
            b8c b8cVar2 = new b8c((ag9[]) ((ag9[]) b8cVar.c).clone(), (f94[]) ((f94[]) b8cVar.d).clone(), (d8c) b8cVar.e, (jx4) b8cVar.f);
            ((ag9[]) b8cVar2.c)[i] = null;
            ((f94[]) b8cVar2.d)[i] = null;
            g(i);
            vx6 vx6Var2 = this.H.i;
            vx6Var2.a(b8cVar2, this.Y.s, false, new boolean[vx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new u84(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(z84 z84Var) {
        boolean z;
        xxb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        gqa gqaVar = z84Var.d;
        f47 f47Var = this.I;
        ArrayList arrayList = f47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        f47Var.k = gqaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((e47) arrayList.get(min)).d;
            hic.S(i, i2, i3, arrayList);
            while (min <= max) {
                e47 e47Var = (e47) arrayList.get(min);
                e47Var.d = i4;
                i4 += e47Var.a.o.e.o();
                min++;
            }
            b = f47Var.b();
        } else {
            b = f47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        de3 de3Var = this.f;
        ConcurrentHashMap concurrentHashMap = de3Var.o;
        long id = Thread.currentThread().getId();
        long j = de3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        w2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        de3Var.p = id;
        ol8 ol8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
        if (ce3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(ol8Var, obj);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var2 = (ce3) concurrentHashMap.get(ol8Var);
        ce3Var2.getClass();
        Integer num = (Integer) de3Var.n.get(ol8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        ce3Var2.c = i;
        ce3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        tk8 tk8Var = this.Y;
        boolean z2 = tk8Var.l;
        A0(this.Q.c(tk8Var.e, z2), tk8Var.n, tk8Var.m, z2);
        f47 f47Var = this.I;
        ArrayList arrayList = f47Var.c;
        w2f.p(!f47Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            e47 e47Var = (e47) arrayList.get(i3);
            f47Var.e(e47Var);
            f47Var.h.add(e47Var);
        }
        f47Var.l = true;
        this.h.h(2);
    }

    public final void K(jt2 jt2Var) {
        fua fuaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            ol8 ol8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ol8Var);
                    de3Var.d();
                }
            }
            if (de3Var.o.isEmpty()) {
                de3Var.p = -1L;
            }
            a10 a10Var = this.Q;
            a10Var.c = null;
            a10Var.a();
            a10Var.b(0);
            lf3 lf3Var = this.d;
            if (lf3Var.h != null) {
                w2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fuaVar = lf3Var.i) != null) {
                fuaVar.e();
                lf3Var.i = null;
            }
            lf3Var.a = null;
            lf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            jt2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            sh0 sh0Var = this.b[i];
            synchronized (sh0Var.a) {
                sh0Var.J = null;
            }
            bg9 bg9Var = this.a[i];
            sh0 sh0Var2 = bg9Var.a;
            boolean z2 = true;
            if (sh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            sh0Var2.t();
            bg9Var.e = false;
            sh0 sh0Var3 = bg9Var.c;
            if (sh0Var3 != null) {
                if (sh0Var3.n != 0) {
                    z2 = false;
                }
                w2f.p(z2);
                sh0Var3.t();
                bg9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, gqa gqaVar) {
        boolean z = true;
        this.Z.a(1);
        f47 f47Var = this.I;
        f47Var.getClass();
        if (i < 0 || i > i2 || i2 > f47Var.c.size()) {
            z = false;
        }
        w2f.f(z);
        f47Var.k = gqaVar;
        f47Var.f(i, i2);
        u(f47Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        vx6 vx6Var = this.H.i;
        if (vx6Var != null && vx6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        xx6 xx6Var;
        long j2;
        bg9[] bg9VarArr;
        f94[] f94VarArr;
        vx6 vx6Var = this.H.i;
        if (vx6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = vx6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((pg2) this.y.c).a(j3);
        for (bg9 bg9Var : this.a) {
            long j4 = this.n0;
            sh0 d = bg9Var.d(vx6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (vx6 vx6Var2 = xx6Var.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            for (f94 f94Var : (f94[]) vx6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
                }
            }
        }
    }

    public final void R(xxb xxbVar, xxb xxbVar2) {
        if (xxbVar.p() && xxbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            wt2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        bg9[] bg9VarArr;
        vx6 vx6Var;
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
        for (bg9 bg9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            sh0 sh0Var = bg9Var.c;
            sh0 sh0Var2 = bg9Var.a;
            if (bg9.k(sh0Var2)) {
                j2 = sh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (sh0Var != null && sh0Var.n != 0) {
                j2 = Math.min(j2, sh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, hic.i0(j2));
        }
        if (this.Y.m()) {
            vx6 vx6Var2 = this.H.i;
            if (vx6Var2 != null) {
                vx6Var = vx6Var2.m;
            } else {
                vx6Var = null;
            }
            if (vx6Var != null) {
                if ((((float) hic.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) vx6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        s37 s37Var = this.H.i.g.a;
        long X = X(s37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            tk8 tk8Var = this.Y;
            this.Y = x(s37Var, X, tk8Var.c, tk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.c94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.W(c94):void");
    }

    public final long X(s37 s37Var, long j, boolean z, boolean z2) {
        xx6 xx6Var;
        bg9[] bg9VarArr;
        boolean z3;
        bg9[] bg9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        vx6 vx6Var = this.H.i;
        vx6 vx6Var2 = vx6Var;
        while (vx6Var2 != null && !s37Var.equals(vx6Var2.g.a)) {
            vx6Var2 = vx6Var2.m;
        }
        if (z || vx6Var != vx6Var2 || (vx6Var2 != null && vx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (vx6Var2 != null) {
                while (true) {
                    xx6Var = this.H;
                    if (xx6Var.i == vx6Var2) {
                        break;
                    }
                    xx6Var.a();
                }
                xx6Var.s(vx6Var2);
                vx6Var2.p = 1000000000000L;
                w2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(vx6Var2);
            }
        }
        f();
        if (this.U) {
            for (bg9 bg9Var : this.a) {
                if (bg9Var.j() && ((b = bg9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        xx6 xx6Var2 = this.H;
        if (vx6Var2 != null) {
            xx6Var2.s(vx6Var2);
            if (!vx6Var2.e) {
                vx6Var2.g = vx6Var2.g.b(j, -9223372036854775807L);
            } else if (vx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && vx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = vx6Var2.p + j;
                        boolean z5 = true;
                        for (bg9 bg9Var2 : this.a) {
                            if (bg9Var2.j()) {
                                sh0 d = bg9Var2.d(vx6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            ip6 ip6Var = vx6Var2.a;
                            long j3 = this.Y.s;
                            l4a l4aVar = l4a.e;
                            if (ip6Var.h(j3, l4aVar) == vx6Var2.a.h(j, l4aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = vx6Var2.a.k(j);
                vx6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            xx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(sl8 sl8Var) {
        sl8Var.getClass();
        tmb tmbVar = this.h;
        if (sl8Var.e == this.r) {
            synchronized (sl8Var) {
            }
            try {
                sl8Var.a.d(sl8Var.c, sl8Var.d);
                sl8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                tmbVar.h(2);
                return;
            } catch (Throwable th) {
                sl8Var.a(true);
                throw th;
            }
        }
        tmbVar.c(15, sl8Var).b();
    }

    public final void Z(sl8 sl8Var) {
        Looper looper = sl8Var.e;
        if (!looper.getThread().isAlive()) {
            bmd.f("TAG", "Trying to send message on a dead thread.");
            sl8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new xx3(this, sl8Var));
    }

    @Override
    public final void a(ux6 ux6Var) {
        this.h.c(8, ux6Var).b();
    }

    public final void a0(vx6 vx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            vx6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.n00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.b0(n00, boolean):void");
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        f47 f47Var = this.I;
        if (i == -1) {
            i = f47Var.c.size();
        }
        u(f47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            byte b = sh0Var.b;
            if (b == 1 || b == 2) {
                sh0Var.d(10, Integer.valueOf(i));
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        bg9[] bg9VarArr;
        p0a p0aVar;
        for (bg9 bg9Var : this.a) {
            if (this.U) {
                p0aVar = this.T;
            } else {
                p0aVar = null;
            }
            bg9Var.a.d(18, p0aVar);
            sh0 sh0Var = bg9Var.c;
            if (sh0Var != null) {
                sh0Var.d(18, p0aVar);
            }
        }
    }

    public final void d0(boolean z, jt2 jt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (bg9 bg9Var : this.a) {
                    bg9Var.n();
                }
            }
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (bg9 bg9Var : this.a) {
                if (bg9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 4) {
                sh0Var.d(23, w84Var);
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        bg9[] bg9VarArr;
        boolean z;
        sh0 sh0Var;
        if (this.P && e()) {
            for (bg9 bg9Var : this.a) {
                int c = bg9Var.c();
                ee3 ee3Var = this.y;
                if (bg9Var.g()) {
                    byte b = bg9Var.d;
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
                            sh0Var = bg9Var.a;
                        } catch (RuntimeException e) {
                            bmd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        sh0Var = bg9Var.c;
                        sh0Var.getClass();
                    }
                    bg9Var.a(sh0Var, ee3Var);
                    try {
                        bg9Var.l(z);
                    } catch (RuntimeException e2) {
                        bmd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bg9Var.d = b2;
                }
                this.l0 -= c - bg9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        gqa gqaVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new xl8(arrayList, gqaVar), y84Var.c, y84Var.d);
        }
        f47 f47Var = this.I;
        ArrayList arrayList2 = f47Var.c;
        f47Var.f(0, arrayList2.size());
        u(f47Var.a(arrayList2.size(), arrayList, gqaVar), false);
    }

    public final void g(int i) {
        bg9[] bg9VarArr = this.a;
        int c = bg9VarArr[i].c();
        bg9 bg9Var = bg9VarArr[i];
        sh0 sh0Var = bg9Var.a;
        ee3 ee3Var = this.y;
        bg9Var.a(sh0Var, ee3Var);
        sh0 sh0Var2 = bg9Var.c;
        if (sh0Var2 != null) {
            byte b = bg9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bg9Var.a(sh0Var2, ee3Var);
            bg9Var.l(false);
            if (z) {
                sh0 sh0Var3 = bg9Var.a;
                sh0Var2.getClass();
                sh0Var2.d(17, sh0Var3);
            }
        }
        bg9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            s(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.h():void");
    }

    public final void h0(uk8 uk8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(uk8Var);
        uk8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        tmb tmbVar;
        int i2;
        vx6 vx6Var;
        s37 s37Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((uk8) message.obj);
                    break;
                case 5:
                    this.S = (l4a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((jt2) message.obj);
                    return true;
                case 8:
                    v((ux6) message.obj);
                    break;
                case 9:
                    q((ux6) message.obj);
                    break;
                case 10:
                    this.d.i((a8c) message.obj);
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
                    d0(z3, (jt2) message.obj);
                    break;
                case 14:
                    Y((sl8) message.obj);
                    break;
                case 15:
                    Z((sl8) message.obj);
                    break;
                case 16:
                    uk8 uk8Var = (uk8) message.obj;
                    w(uk8Var, uk8Var.a, true, false);
                    break;
                case 17:
                    f0((y84) message.obj);
                    break;
                case 18:
                    c((y84) message.obj, message.arg1);
                    break;
                case 19:
                    I((z84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (gqa) message.obj);
                    break;
                case 21:
                    n0((gqa) message.obj);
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
                    i0((h84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (jt2) pair.second);
                    break;
                case 31:
                    n00 n00Var = (n00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(n00Var, z6);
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
                    p0((ukc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    c94 c94Var = this.W;
                    if (c94Var != null) {
                        W(c94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((p0a) message.obj);
                    break;
                case 39:
                    e0((w84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (f84 e) {
            e = e;
            byte b = e.d;
            xx6 xx6Var = this.H;
            if (b == 1 && e.r == null) {
                bg9 bg9Var = this.a[e.f];
                vx6 vx6Var2 = xx6Var.i;
                while (true) {
                    if (vx6Var2 != null) {
                        if (bg9Var.i(vx6Var2)) {
                            break;
                        }
                        vx6Var2 = vx6Var2.m;
                    } else {
                        vx6Var2 = xx6Var.d();
                        break;
                    }
                }
                if (vx6Var2 != null) {
                    e = e.a(vx6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            tmb tmbVar2 = this.h;
            if (b2 == 1 && (s37Var = e.r) != null && A(i5, s37Var)) {
                this.v0 = true;
                f();
                vx6 k = xx6Var.k(i5);
                vx6 vx6Var3 = xx6Var.i;
                if (vx6Var3 != k) {
                    while (vx6Var3 != null) {
                        vx6 vx6Var4 = vx6Var3.m;
                        if (vx6Var4 == k) {
                            break;
                        }
                        vx6Var3 = vx6Var4;
                    }
                }
                xx6Var.s(vx6Var3);
                if (this.Y.e != 4) {
                    C();
                    tmbVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && xx6Var.i != xx6Var.f()) {
                    vx6 vx6Var5 = xx6Var.i;
                    while (true) {
                        if (vx6Var5 != null) {
                            if (vx6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            vx6Var5 = vx6Var5.m;
                        } else {
                            vx6Var5 = xx6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        vx6Var = xx6Var.i;
                        if (vx6Var == vx6Var5) {
                            break;
                        }
                        xx6Var.a();
                    }
                    w2f.k(vx6Var);
                    E(message.what);
                    wx6 wx6Var = vx6Var.g;
                    s37 s37Var2 = wx6Var.a;
                    long j = wx6Var.b;
                    tmbVar = tmbVar2;
                    this.Y = x(s37Var2, j, wx6Var.d, j, true, 0);
                } else {
                    tmbVar = tmbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    bmd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    smb c = tmbVar.c(25, e);
                    Handler handler = tmbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bmd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (g38 e2) {
            boolean z7 = e2.a;
            byte b3 = e2.b;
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
                r(e2, i3);
            }
            i3 = i;
            r(e2, i3);
        } catch (hi0 e3) {
            r(e3, 1002);
        } catch (j93 e4) {
            r(e4, e4.a);
        } catch (RuntimeException e5) {
            f84 f84Var2 = new f84(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            bmd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
            v0(true, false);
            this.Y = this.Y.f(f84Var2);
        } catch (jt3 e6) {
            r(e6, e6.a);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(vx6 vx6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        bg9 bg9Var = this.a[i];
        boolean j2 = bg9Var.j();
        sh0 sh0Var = bg9Var.a;
        if (!j2) {
            if (vx6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            b8c b8cVar = vx6Var.o;
            ag9 ag9Var = ((ag9[]) b8cVar.c)[i];
            f94 f94Var = ((f94[]) b8cVar.d)[i];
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
            ky9 ky9Var = vx6Var.c[i];
            long j3 = vx6Var.p;
            s37 s37Var = vx6Var.g.a;
            sh0 sh0Var2 = bg9Var.c;
            if (f94Var != null) {
                i2 = f94Var.length();
            } else {
                i2 = 0;
            }
            dr4[] dr4VarArr = new dr4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                f94Var.getClass();
                dr4VarArr[i3] = f94Var.i(i3);
            }
            byte b = bg9Var.d;
            ee3 ee3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                bg9Var.f = true;
                sh0Var2.getClass();
                if (sh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                w2f.p(z6);
                sh0Var2.d = ag9Var;
                sh0Var2.H = s37Var;
                sh0Var2.n = (byte) 1;
                sh0Var2.r(z4, z2);
                sh0Var2.C(dr4VarArr, ky9Var, j, j3, s37Var);
                sh0Var2.D(j, z4, true);
                ee3Var.f(sh0Var2);
            } else {
                bg9Var.e = true;
                if (sh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                w2f.p(z5);
                sh0Var.d = ag9Var;
                sh0Var.H = s37Var;
                sh0Var.n = (byte) 1;
                sh0Var.r(z4, z2);
                sh0Var.C(dr4VarArr, ky9Var, j, j3, s37Var);
                sh0Var.D(j, z4, true);
                ee3Var.f(sh0Var);
            }
            x84 x84Var = new x84(this);
            sh0 d = bg9Var.d(vx6Var);
            d.getClass();
            d.d(11, x84Var);
            if (z3 && z2) {
                bg9Var.p();
            }
        }
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.getClass();
        h84Var.getClass();
        if (!xx6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < xx6Var.q.size(); i++) {
                ((vx6) xx6Var.q.get(i)).i();
            }
            xx6Var.q = arrayList;
            xx6Var.m = null;
            xx6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        bg9[] bg9VarArr;
        d94 d94Var;
        long j2;
        w2f.p(!z());
        vx6 d = this.H.d();
        b8c b8cVar = d.o;
        int i = 0;
        while (true) {
            bg9VarArr = this.a;
            if (i >= bg9VarArr.length) {
                break;
            }
            if (!b8cVar.q(i)) {
                bg9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < bg9VarArr.length) {
            if (b8cVar.q(i2) && !bg9VarArr[i2].i(d)) {
                d94Var = this;
                j2 = j;
                d94Var.i(d, i2, zArr[i2], j2);
            } else {
                d94Var = this;
                j2 = j;
            }
            i2++;
            this = d94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.g = i;
        int w = xx6Var.w(xxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(xxb xxbVar, Object obj, long j) {
        uxb uxbVar = this.w;
        int i = xxbVar.g(obj, uxbVar).c;
        wxb wxbVar = this.s;
        xxbVar.n(i, wxbVar);
        if (wxbVar.e == -9223372036854775807L || !wxbVar.a() || !wxbVar.h) {
            return -9223372036854775807L;
        }
        return hic.T(hic.E(wxbVar.f) - wxbVar.e) - (j + uxbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            tmb tmbVar = this.h;
            if (c94Var != null && this.V && !tmbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3(this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            tmbVar.g(37);
            c94 c94Var2 = this.W;
            if (c94Var2 != null) {
                W(c94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(xxb xxbVar) {
        long j = 0;
        if (xxbVar.p()) {
            return Pair.create(tk8.u, 0L);
        }
        int a = xxbVar.a(this.h0);
        Pair i = xxbVar.i(this.s, this.w, a, -9223372036854775807L);
        s37 u = this.H.u(this.Y, xxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            uxb uxbVar = this.w;
            xxbVar.g(obj, uxbVar);
            if (u.c == uxbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(p0a p0aVar) {
        this.T = p0aVar;
        d();
    }

    public final long m(vx6 vx6Var, int i) {
        if (vx6Var == null) {
            return 0L;
        }
        if (vx6Var.e) {
            bg9[] bg9VarArr = this.a;
            if (bg9VarArr[i].i(vx6Var)) {
                sh0 d = bg9VarArr[i].d(vx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return vx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        xxb xxbVar = this.Y.a;
        xx6 xx6Var = this.H;
        xx6Var.h = z;
        int w = xx6Var.w(xxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        vx6 vx6Var = this.H.l;
        if (vx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - vx6Var.p));
    }

    public final void n0(gqa gqaVar) {
        this.Z.a(1);
        f47 f47Var = this.I;
        int size = f47Var.c.size();
        if (gqaVar.c() != size) {
            gqaVar = gqaVar.a().b(0, size);
        }
        f47Var.k = gqaVar;
        u(f47Var.b(), false);
    }

    public final void o(int i) {
        tk8 tk8Var = this.Y;
        A0(i, tk8Var.n, tk8Var.m, tk8Var.l);
    }

    public final void o0(int i) {
        tk8 tk8Var = this.Y;
        if (tk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && tk8Var.p) {
                tk8Var = tk8Var.i(false);
                this.Y = tk8Var;
            }
            this.Y = tk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(ukc ukcVar) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            byte b = sh0Var.b;
            if (b == 2 || b == 4) {
                sh0Var.d(7, ukcVar);
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(7, ukcVar);
                }
            }
        }
    }

    public final void q(ux6 ux6Var) {
        xx6 xx6Var = this.H;
        vx6 vx6Var = xx6Var.l;
        if (vx6Var != null && vx6Var.a == ux6Var) {
            xx6Var.r(this.n0);
            C();
            return;
        }
        vx6 vx6Var2 = xx6Var.m;
        if (vx6Var2 != null && vx6Var2.a == ux6Var) {
            D();
        }
    }

    public final void q0(Object obj, jt2 jt2Var) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 2) {
                byte b = bg9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    sh0Var.d(1, obj);
                } else {
                    sh0 sh0Var2 = bg9Var.c;
                    sh0Var2.getClass();
                    sh0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        f84 f84Var = new f84(0, iOException, i);
        vx6 vx6Var = this.H.i;
        if (vx6Var != null) {
            f84Var = f84Var.a(vx6Var.g.a);
        }
        bmd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final void r0(float f) {
        bg9[] bg9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.a;
            if (sh0Var.b == 1) {
                sh0Var.d(2, Float.valueOf(f2));
                sh0 sh0Var2 = bg9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        s37 s37Var;
        long d;
        vx6 vx6Var = this.H.l;
        if (vx6Var == null) {
            s37Var = this.Y.b;
        } else {
            s37Var = vx6Var.g.a;
        }
        boolean equals = this.Y.k.equals(s37Var);
        if (!equals) {
            this.Y = this.Y.c(s37Var);
        }
        tk8 tk8Var = this.Y;
        if (vx6Var == null) {
            d = tk8Var.s;
        } else {
            d = vx6Var.d();
        }
        tk8Var.q = d;
        tk8 tk8Var2 = this.Y;
        tk8Var2.r = n(tk8Var2.q);
        if ((!equals || z) && vx6Var != null && vx6Var.e) {
            y0(vx6Var.g.a, vx6Var.o);
        }
    }

    public final boolean s0() {
        tk8 tk8Var = this.Y;
        if (tk8Var.l && tk8Var.n == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(vda vdaVar) {
        this.h.c(9, (ux6) vdaVar).b();
    }

    public final boolean t0(xxb xxbVar, s37 s37Var) {
        if (!s37Var.c() && !xxbVar.p()) {
            int i = xxbVar.g(s37Var.a, this.w).c;
            wxb wxbVar = this.s;
            xxbVar.n(i, wxbVar);
            if (wxbVar.a() && wxbVar.h && wxbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.xxb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.u(xxb, boolean):void");
    }

    public final void u0() {
        vx6 vx6Var = this.H.i;
        if (vx6Var != null) {
            b8c b8cVar = vx6Var.o;
            int i = 0;
            while (true) {
                bg9[] bg9VarArr = this.a;
                if (i < bg9VarArr.length) {
                    if (b8cVar.q(i)) {
                        bg9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ux6 ux6Var) {
        vx6 vx6Var;
        d94 d94Var;
        xx6 xx6Var = this.H;
        vx6 vx6Var2 = xx6Var.l;
        ee3 ee3Var = this.y;
        if (vx6Var2 != null && vx6Var2.a == ux6Var) {
            vx6Var2.getClass();
            if (!vx6Var2.e) {
                float f = ee3Var.i().a;
                tk8 tk8Var = this.Y;
                vx6Var2.f(f, tk8Var.a, tk8Var.l);
            }
            y0(vx6Var2.g.a, vx6Var2.o);
            if (vx6Var2 == xx6Var.i) {
                Q(vx6Var2.g.b, true);
                w2f.p(!z());
                j(xx6Var.d().e(), new boolean[this.a.length]);
                a0(vx6Var2);
                tk8 tk8Var2 = this.Y;
                s37 s37Var = tk8Var2.b;
                long j = vx6Var2.g.b;
                d94Var = this;
                d94Var.Y = x(s37Var, j, tk8Var2.c, j, false, 5);
            } else {
                d94Var = this;
            }
            d94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < xx6Var.q.size()) {
                vx6Var = (vx6) xx6Var.q.get(i);
                if (vx6Var.a == ux6Var) {
                    break;
                }
                i++;
            } else {
                vx6Var = null;
                break;
            }
        }
        if (vx6Var != null) {
            w2f.p(!vx6Var.e);
            float f2 = ee3Var.i().a;
            tk8 tk8Var3 = this.Y;
            vx6Var.f(f2, tk8Var3.a, tk8Var3.l);
            vx6 vx6Var3 = xx6Var.m;
            if (vx6Var3 != null && vx6Var3.a == ux6Var) {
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
        de3 de3Var = this.f;
        ConcurrentHashMap concurrentHashMap = de3Var.o;
        ol8 ol8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(ol8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ol8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(uk8 uk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(uk8Var);
        }
        float f2 = uk8Var.a;
        vx6 vx6Var = this.H.i;
        while (true) {
            i = 0;
            if (vx6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) vx6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            vx6Var = vx6Var.m;
        }
        bg9[] bg9VarArr = this.a;
        int length2 = bg9VarArr.length;
        while (i < length2) {
            bg9 bg9Var = bg9VarArr[i];
            float f3 = uk8Var.a;
            bg9Var.a.E(f, f3);
            sh0 sh0Var = bg9Var.c;
            if (sh0Var != null) {
                sh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        bg9[] bg9VarArr;
        ee3 ee3Var = this.y;
        ee3Var.b = false;
        pg2 pg2Var = (pg2) ee3Var.c;
        if (pg2Var.c) {
            pg2Var.a(pg2Var.j());
            pg2Var.c = false;
        }
        for (bg9 bg9Var : this.a) {
            sh0 sh0Var = bg9Var.c;
            sh0 sh0Var2 = bg9Var.a;
            if (bg9.k(sh0Var2)) {
                bg9.b(sh0Var2);
            }
            if (sh0Var != null && sh0Var.n != 0) {
                bg9.b(sh0Var);
            }
        }
    }

    public final tk8 x(s37 s37Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        te9 te9Var;
        vx6 vx6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && s37Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        tk8 tk8Var = this.Y;
        s7c s7cVar = tk8Var.h;
        b8c b8cVar = tk8Var.i;
        List list = tk8Var.j;
        if (this.I.l) {
            vx6 vx6Var2 = this.H.i;
            if (vx6Var2 == null) {
                s7cVar = s7c.d;
                b8cVar = this.e;
            } else {
                s7cVar = vx6Var2.n;
                b8cVar = vx6Var2.o;
            }
            f94[] f94VarArr = (f94[]) b8cVar.d;
            ?? bs5Var = new bs5(4);
            boolean z6 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    ak7 ak7Var = f94Var.i(0).m;
                    if (ak7Var == null) {
                        bs5Var.c(new ak7(new yj7[0]));
                    } else {
                        bs5Var.c(ak7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                te9Var = bs5Var.f();
            } else {
                hs5 hs5Var = js5.b;
                te9Var = te9.e;
            }
            list = te9Var;
            if (vx6Var2 != null) {
                wx6 wx6Var = vx6Var2.g;
                if (wx6Var.d != j2) {
                    vx6Var2.g = wx6Var.a(j2);
                }
            }
            bg9[] bg9VarArr = this.a;
            if (!z() && (vx6Var = this.H.i) != null) {
                b8c b8cVar2 = vx6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < bg9VarArr.length) {
                        if (b8cVar2.q(i2)) {
                            if (bg9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((ag9[]) b8cVar2.c)[i2].a != 0) {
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
        } else if (!s37Var.equals(tk8Var.b)) {
            s7cVar = s7c.d;
            b8cVar = this.e;
            hs5 hs5Var2 = js5.b;
            list = te9.e;
        }
        b8c b8cVar3 = b8cVar;
        List list2 = list;
        s7c s7cVar2 = s7cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (a94Var.d && a94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w2f.f(z3);
            } else {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            }
        }
        tk8 tk8Var2 = this.Y;
        return tk8Var2.d(s37Var, j, j2, j3, n(tk8Var2.q), s7cVar2, b8cVar3, list2);
    }

    public final void x0() {
        boolean z;
        vx6 vx6Var = this.H.l;
        if (!this.f0 && (vx6Var == null || !vx6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        tk8 tk8Var = this.Y;
        if (z != tk8Var.g) {
            this.Y = tk8Var.b(z);
        }
    }

    public final void y0(defpackage.s37 r9, defpackage.b8c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.y0(s37, b8c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            xx6 xx6Var = this.H;
            if (xx6Var.i != xx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        f47 f47Var = this.I;
        f47Var.getClass();
        ArrayList arrayList = f47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        w2f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((e47) arrayList.get(i3)).a.t((cx6) list.get(i3 - i));
        }
        u(f47Var.b(), false);
    }
}
