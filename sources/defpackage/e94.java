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
public final class e94 implements Handler.Callback, ux6, ukc {
    public static final long x0 = hic.i0(10000);
    public final ArrayList E;
    public final rmb F;
    public final l84 G;
    public final yx6 H;
    public final g47 I;
    public final ce3 J;
    public final short K;
    public final ol8 L;
    public final boolean M;
    public final ec3 N;
    public final tmb O;
    public final boolean P;
    public final b10 Q;
    public boolean R;
    public l4a S;
    public p0a T;
    public boolean U;
    public boolean V;
    public d94 W;
    public int X;
    public tk8 Y;
    public b94 Z;
    public final bg9[] a;
    public boolean a0;
    public final th0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final mf3 d;
    public boolean d0;
    public final b8c e;
    public long e0;
    public final ee3 f;
    public boolean f0;
    public int g0;
    public final tmb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public d94 m0;
    public final prf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public g84 r0;
    public final vxb s;
    public long s0;
    public i84 t0;
    public long u0;
    public boolean v0;
    public final txb w;
    public float w0;
    public final long x;
    public final fe3 y;

    public e94(Context context, th0[] th0VarArr, th0[] th0VarArr2, mf3 mf3Var, b8c b8cVar, ee3 ee3Var, lc3 lc3Var, int i, boolean z, ec3 ec3Var, l4a l4aVar, ce3 ce3Var, long j, boolean z2, Looper looper, rmb rmbVar, l84 l84Var, ol8 ol8Var, final ukc ukcVar, boolean z3) {
        i84 i84Var = i84.a;
        this.u0 = -9223372036854775807L;
        this.G = l84Var;
        this.d = mf3Var;
        this.e = b8cVar;
        this.f = ee3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l4aVar;
        this.J = ce3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = rmbVar;
        this.L = ol8Var;
        this.t0 = i84Var;
        this.N = ec3Var;
        this.w0 = 1.0f;
        this.T = p0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = ee3Var.m;
        sxb sxbVar = wxb.a;
        tk8 k = tk8.k(b8cVar);
        this.Y = k;
        this.Z = new b94(k);
        this.b = new th0[th0VarArr.length];
        this.c = new boolean[th0VarArr.length];
        mf3Var.getClass();
        this.a = new bg9[th0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < th0VarArr.length; i2++) {
            th0 th0Var = th0VarArr[i2];
            th0Var.e = i2;
            th0Var.f = ol8Var;
            th0Var.h = rmbVar;
            this.b[i2] = th0Var;
            th0 th0Var2 = this.b[i2];
            synchronized (th0Var2.a) {
                th0Var2.J = mf3Var;
            }
            th0 th0Var3 = th0VarArr2[i2];
            if (th0Var3 != null) {
                th0Var3.e = i2;
                th0Var3.f = ol8Var;
                th0Var3.h = rmbVar;
                z4 = true;
            }
            this.a[i2] = new bg9(th0VarArr[i2], th0Var3, i2);
        }
        this.P = z4;
        this.y = new fe3(this, rmbVar);
        this.E = new ArrayList();
        this.s = new vxb();
        this.w = new txb();
        v2f.p(mf3Var.a == null);
        mf3Var.a = this;
        mf3Var.b = lc3Var;
        mf3Var.g = mf3Var.f;
        this.q0 = true;
        tmb a = rmbVar.a(looper, null);
        this.O = a;
        this.H = new yx6(ec3Var, a, new jw3(this, (byte) 15), th0VarArr.length);
        this.I = new g47(this, ec3Var, a, ol8Var, lc3Var);
        prf prfVar = new prf((byte) 2);
        this.n = prfVar;
        Looper p = prfVar.p();
        this.r = p;
        tmb a2 = rmbVar.a(p, this);
        this.h = a2;
        this.Q = new b10(context, p, this);
        a2.c(35, new ukc() {
            @Override
            public final void b(long j2, long j3, er4 er4Var, MediaFormat mediaFormat) {
                ukcVar.b(j2, j3, er4Var, mediaFormat);
                e94.this.b(j2, j3, er4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new x84(this)).b();
    }

    public static Pair S(wxb wxbVar, d94 d94Var, boolean z, int i, boolean z2, vxb vxbVar, txb txbVar) {
        wxb wxbVar2;
        int T;
        wxb wxbVar3 = d94Var.a;
        if (!wxbVar.p()) {
            if (wxbVar3.p()) {
                wxbVar2 = wxbVar;
            } else {
                wxbVar2 = wxbVar3;
            }
            try {
                Pair i2 = wxbVar2.i(vxbVar, txbVar, d94Var.b, d94Var.c);
                if (!wxbVar.equals(wxbVar2)) {
                    if (wxbVar.b(i2.first) != -1) {
                        if (wxbVar2.g(i2.first, txbVar).f && wxbVar2.m(txbVar.c, vxbVar, 0L).m == wxbVar2.b(i2.first)) {
                            return wxbVar.i(vxbVar, txbVar, wxbVar.g(i2.first, txbVar).c, d94Var.c);
                        }
                    } else if (z && (T = T(vxbVar, txbVar, i, z2, i2.first, wxbVar2, wxbVar)) != -1) {
                        return wxbVar.i(vxbVar, txbVar, T, -9223372036854775807L);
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

    public static int T(vxb vxbVar, txb txbVar, int i, boolean z, Object obj, wxb wxbVar, wxb wxbVar2) {
        vxb vxbVar2 = vxbVar;
        wxb wxbVar3 = wxbVar;
        Object obj2 = wxbVar3.m(wxbVar3.g(obj, txbVar).c, vxbVar, 0L).a;
        for (int i2 = 0; i2 < wxbVar2.o(); i2++) {
            if (wxbVar2.m(i2, vxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = wxbVar3.b(obj);
        int h = wxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            wxb wxbVar4 = wxbVar3;
            int d = wxbVar4.d(b, txbVar, vxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = wxbVar2.b(wxbVar4.l(d));
            i4++;
            wxbVar3 = wxbVar4;
            b = d;
            vxbVar2 = vxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return wxbVar2.f(i3, txbVar, false).c;
    }

    public static boolean y(wx6 wx6Var) {
        ky9[] ky9VarArr;
        long e;
        if (wx6Var != null) {
            try {
                jp6 jp6Var = wx6Var.a;
                if (!wx6Var.e) {
                    jp6Var.j();
                } else {
                    for (ky9 ky9Var : wx6Var.c) {
                        if (ky9Var != null) {
                            ky9Var.g();
                        }
                    }
                }
                if (!wx6Var.e) {
                    e = 0;
                } else {
                    e = jp6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, t37 t37Var) {
        yx6 yx6Var = this.H;
        wx6 wx6Var = yx6Var.k[i];
        if (wx6Var != null && wx6Var.g.a.equals(t37Var)) {
            return this.a[i].h(yx6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        g94[] g94VarArr;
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
            yx6 yx6Var = this.H;
            for (wx6 wx6Var = yx6Var.i; wx6Var != null; wx6Var = wx6Var.m) {
                for (g94 g94Var : (g94[]) wx6Var.o.d) {
                    if (g94Var != null) {
                        g94Var.h(z2);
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
                yx6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            tmb tmbVar = this.h;
            if (i4 == 3) {
                fe3 fe3Var = this.y;
                fe3Var.b = true;
                ((qg2) fe3Var.c).b();
                u0();
                tmbVar.h(2);
            } else if (i4 == 2) {
                tmbVar.h(2);
            }
        }
    }

    public final boolean B() {
        wx6 wx6Var = this.H.i;
        long j = wx6Var.g.e;
        if (wx6Var.e) {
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
        wx6 wx6Var = this.H.i;
        if (wx6Var != null) {
            if (wx6Var.e) {
                j = wx6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!wx6Var.g()) {
                    this.H.s(wx6Var);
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
                fe3 fe3Var = this.y;
                boolean z = z();
                qg2 qg2Var = (qg2) fe3Var.c;
                th0 th0Var = (th0) fe3Var.e;
                if (th0Var != null && !th0Var.n() && ((!z || ((th0) fe3Var.e).n == 2) && (((th0) fe3Var.e).o() || (!z && !((th0) fe3Var.e).m())))) {
                    hq6 hq6Var = (hq6) fe3Var.f;
                    hq6Var.getClass();
                    long j5 = hq6Var.j();
                    if (fe3Var.a) {
                        if (j5 < qg2Var.j()) {
                            if (qg2Var.c) {
                                qg2Var.a(qg2Var.j());
                                qg2Var.c = false;
                            }
                        } else {
                            fe3Var.a = false;
                            if (fe3Var.b) {
                                qg2Var.b();
                            }
                        }
                    }
                    qg2Var.a(j5);
                    uk8 i = hq6Var.i();
                    if (!i.equals((uk8) qg2Var.e)) {
                        qg2Var.c(i);
                        ((e94) fe3Var.d).h.c(16, i).b();
                    }
                } else {
                    fe3Var.a = true;
                    if (fe3Var.b) {
                        qg2Var.b();
                    }
                }
                long j6 = fe3Var.j();
                this.n0 = j6;
                long j7 = j6 - wx6Var.p;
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
                    ce3 ce3Var = this.J;
                    long k = k(tk8Var7.a, tk8Var7.b.a, tk8Var7.s);
                    long j9 = this.Y.r;
                    if (ce3Var.c != -9223372036854775807L) {
                        long j10 = k - j9;
                        if (ce3Var.m == -9223372036854775807L) {
                            ce3Var.m = j10;
                            ce3Var.n = 0L;
                        } else {
                            ce3Var.m = Math.max(j10, (((float) j10) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            ce3Var.n = (9.999871E-4f * ((float) Math.abs(j10 - max))) + (((float) ce3Var.n) * 0.999f);
                        }
                        if (ce3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - ce3Var.l < 1000) {
                                f2 = ce3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        ce3Var.l = SystemClock.elapsedRealtime();
                        long j11 = (ce3Var.n * 3) + ce3Var.m;
                        if (ce3Var.h > j11) {
                            float T = (float) hic.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j11, ce3Var.e, ce3Var.h - (((ce3Var.k - 1.0f) * T) + ((ce3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j12 = jArr[i2];
                                if (j12 > j4) {
                                    j4 = j12;
                                }
                            }
                            ce3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = hic.j(k - (Math.max(0.0f, ce3Var.k - 1.0f) / 1.0E-7f), ce3Var.h, j11);
                            ce3Var.h = j4;
                            long j13 = ce3Var.g;
                            if (j13 != -9223372036854775807L && j4 > j13) {
                                ce3Var.h = j13;
                                j4 = j13;
                            }
                        }
                        long j14 = k - j4;
                        if (Math.abs(j14) < ce3Var.a) {
                            ce3Var.k = 1.0f;
                        } else {
                            f2 = hic.h((f * ((float) j14)) + 1.0f, ce3Var.j, ce3Var.i);
                            ce3Var.k = f2;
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
            wx6 wx6Var = this.H.l;
            if (!wx6Var.e) {
                e = 0;
            } else {
                e = wx6Var.a.e();
            }
            long n = n(e);
            wx6 wx6Var2 = this.H.i;
            if (t0(this.Y.a, wx6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            ol8 ol8Var = this.L;
            wxb wxbVar = this.Y.a;
            t37 t37Var = wx6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            ge6 ge6Var = new ge6(ol8Var, wxbVar, t37Var, n, f, this.d0, j);
            c = this.f.c(ge6Var);
            wx6 wx6Var3 = this.H.i;
            if (!c && wx6Var3.e && n < 500000 && this.x > 0) {
                wx6Var3.a.l(this.Y.s);
                c = this.f.c(ge6Var);
            }
        }
        this.f0 = c;
        if (c) {
            wx6 wx6Var4 = this.H.l;
            wx6Var4.getClass();
            xe6 xe6Var = new xe6();
            xe6Var.a = this.n0 - wx6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            v2f.f(z);
            xe6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            v2f.f(z2);
            xe6Var.c = j2;
            ye6 ye6Var = new ye6(xe6Var);
            if (wx6Var4.m == null) {
                z3 = true;
            }
            v2f.p(z3);
            wx6Var4.a.r(ye6Var);
        }
        x0();
    }

    public final void C0(wxb wxbVar, t37 t37Var, wxb wxbVar2, t37 t37Var2, long j, boolean z) {
        Object obj;
        uk8 uk8Var;
        boolean t0 = t0(wxbVar, t37Var);
        Object obj2 = t37Var.a;
        if (!t0) {
            if (t37Var.c()) {
                uk8Var = uk8.d;
            } else {
                uk8Var = this.Y.o;
            }
            fe3 fe3Var = this.y;
            if (!fe3Var.i().equals(uk8Var)) {
                this.h.g(16);
                fe3Var.c(uk8Var);
                w(this.Y.o, uk8Var.a, false, false);
                return;
            }
            return;
        }
        txb txbVar = this.w;
        int i = wxbVar.g(obj2, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        xw6 xw6Var = vxbVar.i;
        String str = hic.a;
        ce3 ce3Var = this.J;
        ce3Var.getClass();
        ce3Var.c = hic.T(xw6Var.a);
        ce3Var.f = hic.T(xw6Var.b);
        ce3Var.g = hic.T(xw6Var.c);
        float f = xw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ce3Var.j = f;
        float f2 = xw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ce3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ce3Var.c = -9223372036854775807L;
        }
        ce3Var.a();
        if (j != -9223372036854775807L) {
            ce3Var.d = k(wxbVar, obj2, j);
            ce3Var.a();
            return;
        }
        Object obj3 = vxbVar.a;
        if (!wxbVar2.p()) {
            obj = wxbVar2.m(wxbVar2.g(t37Var2.a, txbVar).c, vxbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        ce3Var.d = -9223372036854775807L;
        ce3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        yx6 yx6Var = this.H;
        yx6Var.p();
        wx6 wx6Var = yx6Var.m;
        if (wx6Var != null) {
            jp6 jp6Var = wx6Var.a;
            if ((!wx6Var.d || wx6Var.e) && !jp6Var.f()) {
                wxb wxbVar = this.Y.a;
                if (wx6Var.e) {
                    jp6Var.s();
                }
                for (de3 de3Var : this.f.o.values()) {
                    if (de3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!wx6Var.d) {
                    long j = wx6Var.g.b;
                    wx6Var.d = true;
                    jp6Var.o(this, j);
                    return;
                }
                xe6 xe6Var = new xe6();
                xe6Var.a = this.n0 - wx6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                v2f.f(z);
                xe6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                v2f.f(z2);
                xe6Var.c = j2;
                ye6 ye6Var = new ye6(xe6Var);
                if (wx6Var.m != null) {
                    z3 = false;
                }
                v2f.p(z3);
                jp6Var.r(ye6Var);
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
        b94 b94Var = this.Z;
        tk8 tk8Var = this.Y;
        boolean z3 = b94Var.a;
        if (b94Var.b != tk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        b94Var.a = z4;
        b94Var.b = tk8Var;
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
                v2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", tk8Var3.b.a, tk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            b94 b94Var2 = this.Z;
            u84 u84Var = this.G.b;
            u84Var.j.e(new d24(u84Var, b94Var2, (byte) 8));
            this.Z = new b94(this.Y);
        }
    }

    public final void F(int i) {
        bg9 bg9Var = this.a[i];
        try {
            wx6 wx6Var = this.H.i;
            wx6Var.getClass();
            th0 d = bg9Var.d(wx6Var);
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
            amd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(er4.c(((g94[]) b8cVar.d)[i].n())), e);
            b8c b8cVar2 = new b8c((ag9[]) ((ag9[]) b8cVar.c).clone(), (g94[]) ((g94[]) b8cVar.d).clone(), (d8c) b8cVar.e, (kx4) b8cVar.f);
            ((ag9[]) b8cVar2.c)[i] = null;
            ((g94[]) b8cVar2.d)[i] = null;
            g(i);
            wx6 wx6Var2 = this.H.i;
            wx6Var2.a(b8cVar2, this.Y.s, false, new boolean[wx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new v84(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(a94 a94Var) {
        boolean z;
        wxb b;
        this.Z.a(1);
        int i = a94Var.a;
        int i2 = a94Var.b;
        int i3 = a94Var.c;
        gqa gqaVar = a94Var.d;
        g47 g47Var = this.I;
        ArrayList arrayList = g47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        g47Var.k = gqaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((f47) arrayList.get(min)).d;
            hic.S(i, i2, i3, arrayList);
            while (min <= max) {
                f47 f47Var = (f47) arrayList.get(min);
                f47Var.d = i4;
                i4 += f47Var.a.o.e.o();
                min++;
            }
            b = g47Var.b();
        } else {
            b = g47Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        ee3 ee3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ee3Var.o;
        long id = Thread.currentThread().getId();
        long j = ee3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        v2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        ee3Var.p = id;
        ol8 ol8Var = this.L;
        de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
        if (de3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(ol8Var, obj);
        } else {
            de3Var.a++;
        }
        de3 de3Var2 = (de3) concurrentHashMap.get(ol8Var);
        de3Var2.getClass();
        Integer num = (Integer) ee3Var.n.get(ol8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        de3Var2.c = i;
        de3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        tk8 tk8Var = this.Y;
        boolean z2 = tk8Var.l;
        A0(this.Q.c(tk8Var.e, z2), tk8Var.n, tk8Var.m, z2);
        g47 g47Var = this.I;
        ArrayList arrayList = g47Var.c;
        v2f.p(!g47Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            f47 f47Var = (f47) arrayList.get(i3);
            g47Var.e(f47Var);
            g47Var.h.add(f47Var);
        }
        g47Var.l = true;
        this.h.h(2);
    }

    public final void K(kt2 kt2Var) {
        fua fuaVar;
        try {
            O(true, false, true, false);
            L();
            ee3 ee3Var = this.f;
            ol8 ol8Var = this.L;
            ConcurrentHashMap concurrentHashMap = ee3Var.o;
            de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
            if (de3Var != null) {
                int i = de3Var.a - 1;
                de3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ol8Var);
                    ee3Var.d();
                }
            }
            if (ee3Var.o.isEmpty()) {
                ee3Var.p = -1L;
            }
            b10 b10Var = this.Q;
            b10Var.c = null;
            b10Var.a();
            b10Var.b(0);
            mf3 mf3Var = this.d;
            if (mf3Var.h != null) {
                v2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(mf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fuaVar = mf3Var.i) != null) {
                fuaVar.e();
                mf3Var.i = null;
            }
            mf3Var.a = null;
            mf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            kt2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            th0 th0Var = this.b[i];
            synchronized (th0Var.a) {
                th0Var.J = null;
            }
            bg9 bg9Var = this.a[i];
            th0 th0Var2 = bg9Var.a;
            boolean z2 = true;
            if (th0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            th0Var2.t();
            bg9Var.e = false;
            th0 th0Var3 = bg9Var.c;
            if (th0Var3 != null) {
                if (th0Var3.n != 0) {
                    z2 = false;
                }
                v2f.p(z2);
                th0Var3.t();
                bg9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, gqa gqaVar) {
        boolean z = true;
        this.Z.a(1);
        g47 g47Var = this.I;
        g47Var.getClass();
        if (i < 0 || i > i2 || i2 > g47Var.c.size()) {
            z = false;
        }
        v2f.f(z);
        g47Var.k = gqaVar;
        g47Var.f(i, i2);
        u(g47Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        wx6 wx6Var = this.H.i;
        if (wx6Var != null && wx6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        yx6 yx6Var;
        long j2;
        bg9[] bg9VarArr;
        g94[] g94VarArr;
        wx6 wx6Var = this.H.i;
        if (wx6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = wx6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((qg2) this.y.c).a(j3);
        for (bg9 bg9Var : this.a) {
            long j4 = this.n0;
            th0 d = bg9Var.d(wx6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (wx6 wx6Var2 = yx6Var.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            for (g94 g94Var : (g94[]) wx6Var2.o.d) {
                if (g94Var != null) {
                    g94Var.s();
                }
            }
        }
    }

    public final void R(wxb wxbVar, wxb wxbVar2) {
        if (wxbVar.p() && wxbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zt2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        bg9[] bg9VarArr;
        wx6 wx6Var;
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
            th0 th0Var = bg9Var.c;
            th0 th0Var2 = bg9Var.a;
            if (bg9.k(th0Var2)) {
                j2 = th0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (th0Var != null && th0Var.n != 0) {
                j2 = Math.min(j2, th0Var.g(j5, j6));
            }
            j3 = Math.min(j3, hic.i0(j2));
        }
        if (this.Y.m()) {
            wx6 wx6Var2 = this.H.i;
            if (wx6Var2 != null) {
                wx6Var = wx6Var2.m;
            } else {
                wx6Var = null;
            }
            if (wx6Var != null) {
                if ((((float) hic.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) wx6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        t37 t37Var = this.H.i.g.a;
        long X = X(t37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            tk8 tk8Var = this.Y;
            this.Y = x(t37Var, X, tk8Var.c, tk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.d94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.W(d94):void");
    }

    public final long X(t37 t37Var, long j, boolean z, boolean z2) {
        yx6 yx6Var;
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
        wx6 wx6Var = this.H.i;
        wx6 wx6Var2 = wx6Var;
        while (wx6Var2 != null && !t37Var.equals(wx6Var2.g.a)) {
            wx6Var2 = wx6Var2.m;
        }
        if (z || wx6Var != wx6Var2 || (wx6Var2 != null && wx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (wx6Var2 != null) {
                while (true) {
                    yx6Var = this.H;
                    if (yx6Var.i == wx6Var2) {
                        break;
                    }
                    yx6Var.a();
                }
                yx6Var.s(wx6Var2);
                wx6Var2.p = 1000000000000L;
                v2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(wx6Var2);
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
        yx6 yx6Var2 = this.H;
        if (wx6Var2 != null) {
            yx6Var2.s(wx6Var2);
            if (!wx6Var2.e) {
                wx6Var2.g = wx6Var2.g.b(j, -9223372036854775807L);
            } else if (wx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && wx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = wx6Var2.p + j;
                        boolean z5 = true;
                        for (bg9 bg9Var2 : this.a) {
                            if (bg9Var2.j()) {
                                th0 d = bg9Var2.d(wx6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            jp6 jp6Var = wx6Var2.a;
                            long j3 = this.Y.s;
                            l4a l4aVar = l4a.e;
                            if (jp6Var.h(j3, l4aVar) == wx6Var2.a.h(j, l4aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = wx6Var2.a.k(j);
                wx6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            yx6Var2.b();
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
            amd.f("TAG", "Trying to send message on a dead thread.");
            sl8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new yx3(this, sl8Var));
    }

    @Override
    public final void a(vx6 vx6Var) {
        this.h.c(8, vx6Var).b();
    }

    public final void a0(wx6 wx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            wx6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, er4 er4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.o00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.b0(o00, boolean):void");
    }

    public final void c(z84 z84Var, int i) {
        this.Z.a(1);
        g47 g47Var = this.I;
        if (i == -1) {
            i = g47Var.c.size();
        }
        u(g47Var.a(i, z84Var.a, z84Var.b), false);
    }

    public final void c0(int i) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            byte b = th0Var.b;
            if (b == 1 || b == 2) {
                th0Var.d(10, Integer.valueOf(i));
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(10, Integer.valueOf(i));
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
            th0 th0Var = bg9Var.c;
            if (th0Var != null) {
                th0Var.d(18, p0aVar);
            }
        }
    }

    public final void d0(boolean z, kt2 kt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (bg9 bg9Var : this.a) {
                    bg9Var.n();
                }
            }
        }
        if (kt2Var != null) {
            kt2Var.e();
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

    public final void e0(x84 x84Var) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 4) {
                th0Var.d(23, x84Var);
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(23, x84Var);
                }
            }
        }
    }

    public final void f() {
        bg9[] bg9VarArr;
        boolean z;
        th0 th0Var;
        if (this.P && e()) {
            for (bg9 bg9Var : this.a) {
                int c = bg9Var.c();
                fe3 fe3Var = this.y;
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
                            th0Var = bg9Var.a;
                        } catch (RuntimeException e) {
                            amd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        th0Var = bg9Var.c;
                        th0Var.getClass();
                    }
                    bg9Var.a(th0Var, fe3Var);
                    try {
                        bg9Var.l(z);
                    } catch (RuntimeException e2) {
                        amd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bg9Var.d = b2;
                }
                this.l0 -= c - bg9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(z84 z84Var) {
        this.Z.a(1);
        int i = z84Var.c;
        gqa gqaVar = z84Var.b;
        ArrayList arrayList = z84Var.a;
        if (i != -1) {
            this.m0 = new d94(new xl8(arrayList, gqaVar), z84Var.c, z84Var.d);
        }
        g47 g47Var = this.I;
        ArrayList arrayList2 = g47Var.c;
        g47Var.f(0, arrayList2.size());
        u(g47Var.a(arrayList2.size(), arrayList, gqaVar), false);
    }

    public final void g(int i) {
        bg9[] bg9VarArr = this.a;
        int c = bg9VarArr[i].c();
        bg9 bg9Var = bg9VarArr[i];
        th0 th0Var = bg9Var.a;
        fe3 fe3Var = this.y;
        bg9Var.a(th0Var, fe3Var);
        th0 th0Var2 = bg9Var.c;
        if (th0Var2 != null) {
            byte b = bg9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bg9Var.a(th0Var2, fe3Var);
            bg9Var.l(false);
            if (z) {
                th0 th0Var3 = bg9Var.a;
                th0Var2.getClass();
                th0Var2.d(17, th0Var3);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.h():void");
    }

    public final void h0(uk8 uk8Var) {
        this.h.g(16);
        fe3 fe3Var = this.y;
        fe3Var.c(uk8Var);
        uk8 i = fe3Var.i();
        w(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        tmb tmbVar;
        int i;
        wx6 wx6Var;
        t37 t37Var;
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
                    W((d94) message.obj);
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
                    K((kt2) message.obj);
                    return true;
                case 8:
                    v((vx6) message.obj);
                    break;
                case 9:
                    q((vx6) message.obj);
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
                    d0(z3, (kt2) message.obj);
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
                    f0((z84) message.obj);
                    break;
                case 18:
                    c((z84) message.obj, message.arg1);
                    break;
                case 19:
                    I((a94) message.obj);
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
                    i0((i84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (kt2) pair.second);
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
                    p0((ukc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    d94 d94Var = this.W;
                    if (d94Var != null) {
                        W(d94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((p0a) message.obj);
                    break;
                case 39:
                    e0((x84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (g38 e) {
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
                r(e, i3);
            }
            i3 = i2;
            r(e, i3);
        } catch (g84 e2) {
            e = e2;
            byte b2 = e.d;
            yx6 yx6Var = this.H;
            if (b2 == 1 && e.r == null) {
                bg9 bg9Var = this.a[e.f];
                wx6 wx6Var2 = yx6Var.i;
                while (true) {
                    if (wx6Var2 != null) {
                        if (bg9Var.i(wx6Var2)) {
                            break;
                        }
                        wx6Var2 = wx6Var2.m;
                    } else {
                        wx6Var2 = yx6Var.d();
                        break;
                    }
                }
                if (wx6Var2 != null) {
                    e = e.a(wx6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            tmb tmbVar2 = this.h;
            if (b3 == 1 && (t37Var = e.r) != null && A(i5, t37Var)) {
                this.v0 = true;
                f();
                wx6 k = yx6Var.k(i5);
                wx6 wx6Var3 = yx6Var.i;
                if (wx6Var3 != k) {
                    while (wx6Var3 != null) {
                        wx6 wx6Var4 = wx6Var3.m;
                        if (wx6Var4 == k) {
                            break;
                        }
                        wx6Var3 = wx6Var4;
                    }
                }
                yx6Var.s(wx6Var3);
                if (this.Y.e != 4) {
                    C();
                    tmbVar2.h(2);
                }
            } else {
                g84 g84Var = this.r0;
                if (g84Var != null) {
                    g84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && yx6Var.i != yx6Var.f()) {
                    wx6 wx6Var5 = yx6Var.i;
                    while (true) {
                        if (wx6Var5 != null) {
                            if (wx6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            wx6Var5 = wx6Var5.m;
                        } else {
                            wx6Var5 = yx6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        wx6Var = yx6Var.i;
                        if (wx6Var == wx6Var5) {
                            break;
                        }
                        yx6Var.a();
                    }
                    v2f.k(wx6Var);
                    E(message.what);
                    xx6 xx6Var = wx6Var.g;
                    t37 t37Var2 = xx6Var.a;
                    long j = xx6Var.b;
                    tmbVar = tmbVar2;
                    this.Y = x(t37Var2, j, xx6Var.d, j, true, 0);
                } else {
                    tmbVar = tmbVar2;
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    amd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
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
                    amd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ii0 e3) {
            r(e3, 1002);
        } catch (RuntimeException e4) {
            g84 g84Var2 = new g84(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1004);
            amd.d("ExoPlayerImplInternal", "Playback error", g84Var2);
            v0(true, false);
            this.Y = this.Y.f(g84Var2);
        } catch (k93 e5) {
            r(e5, e5.a);
        } catch (kt3 e6) {
            r(e6, e6.a);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(wx6 wx6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        bg9 bg9Var = this.a[i];
        boolean j2 = bg9Var.j();
        th0 th0Var = bg9Var.a;
        if (!j2) {
            if (wx6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            b8c b8cVar = wx6Var.o;
            ag9 ag9Var = ((ag9[]) b8cVar.c)[i];
            g94 g94Var = ((g94[]) b8cVar.d)[i];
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
            ky9 ky9Var = wx6Var.c[i];
            long j3 = wx6Var.p;
            t37 t37Var = wx6Var.g.a;
            th0 th0Var2 = bg9Var.c;
            if (g94Var != null) {
                i2 = g94Var.length();
            } else {
                i2 = 0;
            }
            er4[] er4VarArr = new er4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                g94Var.getClass();
                er4VarArr[i3] = g94Var.i(i3);
            }
            byte b = bg9Var.d;
            fe3 fe3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                bg9Var.f = true;
                th0Var2.getClass();
                if (th0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                v2f.p(z6);
                th0Var2.d = ag9Var;
                th0Var2.H = t37Var;
                th0Var2.n = (byte) 1;
                th0Var2.r(z4, z2);
                th0Var2.C(er4VarArr, ky9Var, j, j3, t37Var);
                th0Var2.D(j, z4, true);
                fe3Var.f(th0Var2);
            } else {
                bg9Var.e = true;
                if (th0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                v2f.p(z5);
                th0Var.d = ag9Var;
                th0Var.H = t37Var;
                th0Var.n = (byte) 1;
                th0Var.r(z4, z2);
                th0Var.C(er4VarArr, ky9Var, j, j3, t37Var);
                th0Var.D(j, z4, true);
                fe3Var.f(th0Var);
            }
            y84 y84Var = new y84(this);
            th0 d = bg9Var.d(wx6Var);
            d.getClass();
            d.d(11, y84Var);
            if (z3 && z2) {
                bg9Var.p();
            }
        }
    }

    public final void i0(i84 i84Var) {
        this.t0 = i84Var;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.getClass();
        i84Var.getClass();
        if (!yx6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < yx6Var.q.size(); i++) {
                ((wx6) yx6Var.q.get(i)).i();
            }
            yx6Var.q = arrayList;
            yx6Var.m = null;
            yx6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        bg9[] bg9VarArr;
        e94 e94Var;
        long j2;
        v2f.p(!z());
        wx6 d = this.H.d();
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
                e94Var = this;
                j2 = j;
                e94Var.i(d, i2, zArr[i2], j2);
            } else {
                e94Var = this;
                j2 = j;
            }
            i2++;
            this = e94Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.g = i;
        int w = yx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(wxb wxbVar, Object obj, long j) {
        txb txbVar = this.w;
        int i = wxbVar.g(obj, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        if (vxbVar.e == -9223372036854775807L || !vxbVar.a() || !vxbVar.h) {
            return -9223372036854775807L;
        }
        return hic.T(hic.E(vxbVar.f) - vxbVar.e) - (j + txbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            d94 d94Var = this.W;
            tmb tmbVar = this.h;
            if (d94Var != null && this.V && !tmbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new fn3(this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            tmbVar.g(37);
            d94 d94Var2 = this.W;
            if (d94Var2 != null) {
                W(d94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(wxb wxbVar) {
        long j = 0;
        if (wxbVar.p()) {
            return Pair.create(tk8.u, 0L);
        }
        int a = wxbVar.a(this.h0);
        Pair i = wxbVar.i(this.s, this.w, a, -9223372036854775807L);
        t37 u = this.H.u(this.Y, wxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            txb txbVar = this.w;
            wxbVar.g(obj, txbVar);
            if (u.c == txbVar.e(u.b)) {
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

    public final long m(wx6 wx6Var, int i) {
        if (wx6Var == null) {
            return 0L;
        }
        if (wx6Var.e) {
            bg9[] bg9VarArr = this.a;
            if (bg9VarArr[i].i(wx6Var)) {
                th0 d = bg9VarArr[i].d(wx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return wx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        wxb wxbVar = this.Y.a;
        yx6 yx6Var = this.H;
        yx6Var.h = z;
        int w = yx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        wx6 wx6Var = this.H.l;
        if (wx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - wx6Var.p));
    }

    public final void n0(gqa gqaVar) {
        this.Z.a(1);
        g47 g47Var = this.I;
        int size = g47Var.c.size();
        if (gqaVar.c() != size) {
            gqaVar = gqaVar.a().b(0, size);
        }
        g47Var.k = gqaVar;
        u(g47Var.b(), false);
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
            th0 th0Var = bg9Var.a;
            byte b = th0Var.b;
            if (b == 2 || b == 4) {
                th0Var.d(7, ukcVar);
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(7, ukcVar);
                }
            }
        }
    }

    public final void q(vx6 vx6Var) {
        yx6 yx6Var = this.H;
        wx6 wx6Var = yx6Var.l;
        if (wx6Var != null && wx6Var.a == vx6Var) {
            yx6Var.r(this.n0);
            C();
            return;
        }
        wx6 wx6Var2 = yx6Var.m;
        if (wx6Var2 != null && wx6Var2.a == vx6Var) {
            D();
        }
    }

    public final void q0(Object obj, kt2 kt2Var) {
        bg9[] bg9VarArr;
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 2) {
                byte b = bg9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    th0Var.d(1, obj);
                } else {
                    th0 th0Var2 = bg9Var.c;
                    th0Var2.getClass();
                    th0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (kt2Var != null) {
            kt2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        g84 g84Var = new g84(0, iOException, i);
        wx6 wx6Var = this.H.i;
        if (wx6Var != null) {
            g84Var = g84Var.a(wx6Var.g.a);
        }
        amd.d("ExoPlayerImplInternal", "Playback error", g84Var);
        v0(false, false);
        this.Y = this.Y.f(g84Var);
    }

    public final void r0(float f) {
        bg9[] bg9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.a;
            if (th0Var.b == 1) {
                th0Var.d(2, Float.valueOf(f2));
                th0 th0Var2 = bg9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        t37 t37Var;
        long d;
        wx6 wx6Var = this.H.l;
        if (wx6Var == null) {
            t37Var = this.Y.b;
        } else {
            t37Var = wx6Var.g.a;
        }
        boolean equals = this.Y.k.equals(t37Var);
        if (!equals) {
            this.Y = this.Y.c(t37Var);
        }
        tk8 tk8Var = this.Y;
        if (wx6Var == null) {
            d = tk8Var.s;
        } else {
            d = wx6Var.d();
        }
        tk8Var.q = d;
        tk8 tk8Var2 = this.Y;
        tk8Var2.r = n(tk8Var2.q);
        if ((!equals || z) && wx6Var != null && wx6Var.e) {
            y0(wx6Var.g.a, wx6Var.o);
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
        this.h.c(9, (vx6) vdaVar).b();
    }

    public final boolean t0(wxb wxbVar, t37 t37Var) {
        if (!t37Var.c() && !wxbVar.p()) {
            int i = wxbVar.g(t37Var.a, this.w).c;
            vxb vxbVar = this.s;
            wxbVar.n(i, vxbVar);
            if (vxbVar.a() && vxbVar.h && vxbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.wxb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.u(wxb, boolean):void");
    }

    public final void u0() {
        wx6 wx6Var = this.H.i;
        if (wx6Var != null) {
            b8c b8cVar = wx6Var.o;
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

    public final void v(vx6 vx6Var) {
        wx6 wx6Var;
        e94 e94Var;
        yx6 yx6Var = this.H;
        wx6 wx6Var2 = yx6Var.l;
        fe3 fe3Var = this.y;
        if (wx6Var2 != null && wx6Var2.a == vx6Var) {
            wx6Var2.getClass();
            if (!wx6Var2.e) {
                float f = fe3Var.i().a;
                tk8 tk8Var = this.Y;
                wx6Var2.f(f, tk8Var.a, tk8Var.l);
            }
            y0(wx6Var2.g.a, wx6Var2.o);
            if (wx6Var2 == yx6Var.i) {
                Q(wx6Var2.g.b, true);
                v2f.p(!z());
                j(yx6Var.d().e(), new boolean[this.a.length]);
                a0(wx6Var2);
                tk8 tk8Var2 = this.Y;
                t37 t37Var = tk8Var2.b;
                long j = wx6Var2.g.b;
                e94Var = this;
                e94Var.Y = x(t37Var, j, tk8Var2.c, j, false, 5);
            } else {
                e94Var = this;
            }
            e94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < yx6Var.q.size()) {
                wx6Var = (wx6) yx6Var.q.get(i);
                if (wx6Var.a == vx6Var) {
                    break;
                }
                i++;
            } else {
                wx6Var = null;
                break;
            }
        }
        if (wx6Var != null) {
            v2f.p(!wx6Var.e);
            float f2 = fe3Var.i().a;
            tk8 tk8Var3 = this.Y;
            wx6Var.f(f2, tk8Var3.a, tk8Var3.l);
            wx6 wx6Var3 = yx6Var.m;
            if (wx6Var3 != null && wx6Var3.a == vx6Var) {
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
        ee3 ee3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ee3Var.o;
        ol8 ol8Var = this.L;
        de3 de3Var = (de3) concurrentHashMap.get(ol8Var);
        if (de3Var != null) {
            int i = de3Var.a - 1;
            de3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ol8Var);
                ee3Var.d();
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
        wx6 wx6Var = this.H.i;
        while (true) {
            i = 0;
            if (wx6Var == null) {
                break;
            }
            g94[] g94VarArr = (g94[]) wx6Var.o.d;
            int length = g94VarArr.length;
            while (i < length) {
                g94 g94Var = g94VarArr[i];
                if (g94Var != null) {
                    g94Var.q(f2);
                }
                i++;
            }
            wx6Var = wx6Var.m;
        }
        bg9[] bg9VarArr = this.a;
        int length2 = bg9VarArr.length;
        while (i < length2) {
            bg9 bg9Var = bg9VarArr[i];
            float f3 = uk8Var.a;
            bg9Var.a.E(f, f3);
            th0 th0Var = bg9Var.c;
            if (th0Var != null) {
                th0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        bg9[] bg9VarArr;
        fe3 fe3Var = this.y;
        fe3Var.b = false;
        qg2 qg2Var = (qg2) fe3Var.c;
        if (qg2Var.c) {
            qg2Var.a(qg2Var.j());
            qg2Var.c = false;
        }
        for (bg9 bg9Var : this.a) {
            th0 th0Var = bg9Var.c;
            th0 th0Var2 = bg9Var.a;
            if (bg9.k(th0Var2)) {
                bg9.b(th0Var2);
            }
            if (th0Var != null && th0Var.n != 0) {
                bg9.b(th0Var);
            }
        }
    }

    public final tk8 x(t37 t37Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        te9 te9Var;
        wx6 wx6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && t37Var.equals(this.Y.b)) {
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
            wx6 wx6Var2 = this.H.i;
            if (wx6Var2 == null) {
                s7cVar = s7c.d;
                b8cVar = this.e;
            } else {
                s7cVar = wx6Var2.n;
                b8cVar = wx6Var2.o;
            }
            g94[] g94VarArr = (g94[]) b8cVar.d;
            ?? cs5Var = new cs5(4);
            boolean z6 = false;
            for (g94 g94Var : g94VarArr) {
                if (g94Var != null) {
                    ak7 ak7Var = g94Var.i(0).m;
                    if (ak7Var == null) {
                        cs5Var.c(new ak7(new yj7[0]));
                    } else {
                        cs5Var.c(ak7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                te9Var = cs5Var.f();
            } else {
                is5 is5Var = ks5.b;
                te9Var = te9.e;
            }
            list = te9Var;
            if (wx6Var2 != null) {
                xx6 xx6Var = wx6Var2.g;
                if (xx6Var.d != j2) {
                    wx6Var2.g = xx6Var.a(j2);
                }
            }
            bg9[] bg9VarArr = this.a;
            if (!z() && (wx6Var = this.H.i) != null) {
                b8c b8cVar2 = wx6Var.o;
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
        } else if (!t37Var.equals(tk8Var.b)) {
            s7cVar = s7c.d;
            b8cVar = this.e;
            is5 is5Var2 = ks5.b;
            list = te9.e;
        }
        b8c b8cVar3 = b8cVar;
        List list2 = list;
        s7c s7cVar2 = s7cVar;
        if (z) {
            b94 b94Var = this.Z;
            if (b94Var.d && b94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2f.f(z3);
            } else {
                b94Var.a = true;
                b94Var.d = true;
                b94Var.e = i;
            }
        }
        tk8 tk8Var2 = this.Y;
        return tk8Var2.d(t37Var, j, j2, j3, n(tk8Var2.q), s7cVar2, b8cVar3, list2);
    }

    public final void x0() {
        boolean z;
        wx6 wx6Var = this.H.l;
        if (!this.f0 && (wx6Var == null || !wx6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        tk8 tk8Var = this.Y;
        if (z != tk8Var.g) {
            this.Y = tk8Var.b(z);
        }
    }

    public final void y0(defpackage.t37 r9, defpackage.b8c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.y0(t37, b8c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            yx6 yx6Var = this.H;
            if (yx6Var.i != yx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        g47 g47Var = this.I;
        g47Var.getClass();
        ArrayList arrayList = g47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        v2f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((f47) arrayList.get(i3)).a.t((dx6) list.get(i3 - i));
        }
        u(g47Var.b(), false);
    }
}
