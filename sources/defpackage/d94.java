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
public final class d94 implements Handler.Callback, sx6, tkc {
    public static final long x0 = gic.i0(10000);
    public final ArrayList E;
    public final qmb F;
    public final k84 G;
    public final wx6 H;
    public final e47 I;
    public final be3 J;
    public final short K;
    public final nl8 L;
    public final boolean M;
    public final dc3 N;
    public final smb O;
    public final boolean P;
    public final a10 Q;
    public boolean R;
    public k4a S;
    public o0a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public sk8 Y;
    public a94 Z;
    public final ag9[] a;
    public boolean a0;
    public final sh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final a8c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final smb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final prf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final vxb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final txb w;
    public float w0;
    public final long x;
    public final ee3 y;

    public d94(Context context, sh0[] sh0VarArr, sh0[] sh0VarArr2, lf3 lf3Var, a8c a8cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, k4a k4aVar, be3 be3Var, long j, boolean z2, Looper looper, qmb qmbVar, k84 k84Var, nl8 nl8Var, final tkc tkcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = a8cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = k4aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = qmbVar;
        this.L = nl8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = o0a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        sxb sxbVar = wxb.a;
        sk8 k = sk8.k(a8cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new sh0[sh0VarArr.length];
        this.c = new boolean[sh0VarArr.length];
        lf3Var.getClass();
        this.a = new ag9[sh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < sh0VarArr.length; i2++) {
            sh0 sh0Var = sh0VarArr[i2];
            sh0Var.e = i2;
            sh0Var.f = nl8Var;
            sh0Var.h = qmbVar;
            this.b[i2] = sh0Var;
            sh0 sh0Var2 = this.b[i2];
            synchronized (sh0Var2.a) {
                sh0Var2.J = lf3Var;
            }
            sh0 sh0Var3 = sh0VarArr2[i2];
            if (sh0Var3 != null) {
                sh0Var3.e = i2;
                sh0Var3.f = nl8Var;
                sh0Var3.h = qmbVar;
                z4 = true;
            }
            this.a[i2] = new ag9(sh0VarArr[i2], sh0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, qmbVar);
        this.E = new ArrayList();
        this.s = new vxb();
        this.w = new txb();
        v2f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        smb a = qmbVar.a(looper, null);
        this.O = a;
        this.H = new wx6(dc3Var, a, new iw3(this, (byte) 15), sh0VarArr.length);
        this.I = new e47(this, dc3Var, a, nl8Var, kc3Var);
        prf prfVar = new prf((byte) 2);
        this.n = prfVar;
        Looper p = prfVar.p();
        this.r = p;
        smb a2 = qmbVar.a(p, this);
        this.h = a2;
        this.Q = new a10(context, p, this);
        a2.c(35, new tkc() {
            @Override
            public final void b(long j2, long j3, cr4 cr4Var, MediaFormat mediaFormat) {
                tkcVar.b(j2, j3, cr4Var, mediaFormat);
                d94.this.b(j2, j3, cr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(wxb wxbVar, c94 c94Var, boolean z, int i, boolean z2, vxb vxbVar, txb txbVar) {
        wxb wxbVar2;
        int T;
        wxb wxbVar3 = c94Var.a;
        if (!wxbVar.p()) {
            if (wxbVar3.p()) {
                wxbVar2 = wxbVar;
            } else {
                wxbVar2 = wxbVar3;
            }
            try {
                Pair i2 = wxbVar2.i(vxbVar, txbVar, c94Var.b, c94Var.c);
                if (!wxbVar.equals(wxbVar2)) {
                    if (wxbVar.b(i2.first) != -1) {
                        if (wxbVar2.g(i2.first, txbVar).f && wxbVar2.m(txbVar.c, vxbVar, 0L).m == wxbVar2.b(i2.first)) {
                            return wxbVar.i(vxbVar, txbVar, wxbVar.g(i2.first, txbVar).c, c94Var.c);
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

    public static boolean y(ux6 ux6Var) {
        jy9[] jy9VarArr;
        long e;
        if (ux6Var != null) {
            try {
                hp6 hp6Var = ux6Var.a;
                if (!ux6Var.e) {
                    hp6Var.j();
                } else {
                    for (jy9 jy9Var : ux6Var.c) {
                        if (jy9Var != null) {
                            jy9Var.g();
                        }
                    }
                }
                if (!ux6Var.e) {
                    e = 0;
                } else {
                    e = hp6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, r37 r37Var) {
        wx6 wx6Var = this.H;
        ux6 ux6Var = wx6Var.k[i];
        if (ux6Var != null && ux6Var.g.a.equals(r37Var)) {
            return this.a[i].h(wx6Var.k[i]);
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
        sk8 sk8Var = this.Y;
        if (sk8Var.l != z2 || sk8Var.n != i2 || sk8Var.m != i3) {
            this.Y = sk8Var.e(i3, i2, z2);
            D0(false, false);
            wx6 wx6Var = this.H;
            for (ux6 ux6Var = wx6Var.i; ux6Var != null; ux6Var = ux6Var.m) {
                for (f94 f94Var : (f94[]) ux6Var.o.d) {
                    if (f94Var != null) {
                        f94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                sk8 sk8Var2 = this.Y;
                if (sk8Var2.p) {
                    this.Y = sk8Var2.i(false);
                }
                wx6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            smb smbVar = this.h;
            if (i4 == 3) {
                ee3 ee3Var = this.y;
                ee3Var.b = true;
                ((pg2) ee3Var.c).b();
                u0();
                smbVar.h(2);
            } else if (i4 == 2) {
                smbVar.h(2);
            }
        }
    }

    public final boolean B() {
        ux6 ux6Var = this.H.i;
        long j = ux6Var.g.e;
        if (ux6Var.e) {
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
        ux6 ux6Var = this.H.i;
        if (ux6Var != null) {
            if (ux6Var.e) {
                j = ux6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!ux6Var.g()) {
                    this.H.s(ux6Var);
                    f();
                    s(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    sk8 sk8Var = this.Y;
                    this.Y = x(sk8Var.b, j, sk8Var.c, j, true, 5);
                }
            } else {
                ee3 ee3Var = this.y;
                boolean z = z();
                pg2 pg2Var = (pg2) ee3Var.c;
                sh0 sh0Var = (sh0) ee3Var.e;
                if (sh0Var != null && !sh0Var.n() && ((!z || ((sh0) ee3Var.e).n == 2) && (((sh0) ee3Var.e).o() || (!z && !((sh0) ee3Var.e).m())))) {
                    fq6 fq6Var = (fq6) ee3Var.f;
                    fq6Var.getClass();
                    long j5 = fq6Var.j();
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
                    tk8 i = fq6Var.i();
                    if (!i.equals((tk8) pg2Var.e)) {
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
                long j7 = j6 - ux6Var.p;
                long j8 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    sk8 sk8Var2 = this.Y;
                    sk8Var2.a.b(sk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        qkc.c();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        qkc.c();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    sk8 sk8Var3 = this.Y;
                    this.Y = x(sk8Var3.b, j7, sk8Var3.c, j7, z2, 6);
                } else {
                    sk8 sk8Var4 = this.Y;
                    sk8Var4.s = j7;
                    sk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            sk8 sk8Var5 = this.Y;
            sk8Var5.r = n(sk8Var5.q);
            sk8 sk8Var6 = this.Y;
            if (sk8Var6.l && sk8Var6.e == 3 && t0(sk8Var6.a, sk8Var6.b)) {
                sk8 sk8Var7 = this.Y;
                float f2 = 1.0f;
                if (sk8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long k = k(sk8Var7.a, sk8Var7.b.a, sk8Var7.s);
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
                            float T = (float) gic.T(j3);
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
                            j4 = gic.j(k - (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f), be3Var.h, j11);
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
                            f2 = gic.h((f * ((float) j14)) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        tk8 tk8Var = new tk8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(tk8Var);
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
            ux6 ux6Var = this.H.l;
            if (!ux6Var.e) {
                e = 0;
            } else {
                e = ux6Var.a.e();
            }
            long n = n(e);
            ux6 ux6Var2 = this.H.i;
            if (t0(this.Y.a, ux6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            nl8 nl8Var = this.L;
            wxb wxbVar = this.Y.a;
            r37 r37Var = ux6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            ee6 ee6Var = new ee6(nl8Var, wxbVar, r37Var, n, f, this.d0, j);
            c = this.f.c(ee6Var);
            ux6 ux6Var3 = this.H.i;
            if (!c && ux6Var3.e && n < 500000 && this.x > 0) {
                ux6Var3.a.l(this.Y.s);
                c = this.f.c(ee6Var);
            }
        }
        this.f0 = c;
        if (c) {
            ux6 ux6Var4 = this.H.l;
            ux6Var4.getClass();
            ve6 ve6Var = new ve6();
            ve6Var.a = this.n0 - ux6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            v2f.f(z);
            ve6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            v2f.f(z2);
            ve6Var.c = j2;
            we6 we6Var = new we6(ve6Var);
            if (ux6Var4.m == null) {
                z3 = true;
            }
            v2f.p(z3);
            ux6Var4.a.r(we6Var);
        }
        x0();
    }

    public final void C0(wxb wxbVar, r37 r37Var, wxb wxbVar2, r37 r37Var2, long j, boolean z) {
        Object obj;
        tk8 tk8Var;
        boolean t0 = t0(wxbVar, r37Var);
        Object obj2 = r37Var.a;
        if (!t0) {
            if (r37Var.c()) {
                tk8Var = tk8.d;
            } else {
                tk8Var = this.Y.o;
            }
            ee3 ee3Var = this.y;
            if (!ee3Var.i().equals(tk8Var)) {
                this.h.g(16);
                ee3Var.c(tk8Var);
                w(this.Y.o, tk8Var.a, false, false);
                return;
            }
            return;
        }
        txb txbVar = this.w;
        int i = wxbVar.g(obj2, txbVar).c;
        vxb vxbVar = this.s;
        wxbVar.n(i, vxbVar);
        vw6 vw6Var = vxbVar.i;
        String str = gic.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = gic.T(vw6Var.a);
        be3Var.f = gic.T(vw6Var.b);
        be3Var.g = gic.T(vw6Var.c);
        float f = vw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = vw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = k(wxbVar, obj2, j);
            be3Var.a();
            return;
        }
        Object obj3 = vxbVar.a;
        if (!wxbVar2.p()) {
            obj = wxbVar2.m(wxbVar2.g(r37Var2.a, txbVar).c, vxbVar, 0L).a;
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
        wx6 wx6Var = this.H;
        wx6Var.p();
        ux6 ux6Var = wx6Var.m;
        if (ux6Var != null) {
            hp6 hp6Var = ux6Var.a;
            if ((!ux6Var.d || ux6Var.e) && !hp6Var.f()) {
                wxb wxbVar = this.Y.a;
                if (ux6Var.e) {
                    hp6Var.s();
                }
                for (ce3 ce3Var : this.f.o.values()) {
                    if (ce3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!ux6Var.d) {
                    long j = ux6Var.g.b;
                    ux6Var.d = true;
                    hp6Var.o(this, j);
                    return;
                }
                ve6 ve6Var = new ve6();
                ve6Var.a = this.n0 - ux6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                v2f.f(z);
                ve6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                v2f.f(z2);
                ve6Var.c = j2;
                we6 we6Var = new we6(ve6Var);
                if (ux6Var.m != null) {
                    z3 = false;
                }
                v2f.p(z3);
                hp6Var.r(we6Var);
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
        sk8 sk8Var = this.Y;
        boolean z3 = a94Var.a;
        if (a94Var.b != sk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        a94Var.a = z4;
        a94Var.b = sk8Var;
        if (z4) {
            if (!sk8Var.a.p()) {
                sk8 sk8Var2 = this.Y;
                if (sk8Var2.a.b(sk8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                sk8 sk8Var3 = this.Y;
                v2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", sk8Var3.b.a, sk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new c24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        ag9 ag9Var = this.a[i];
        try {
            ux6 ux6Var = this.H.i;
            ux6Var.getClass();
            sh0 d = ag9Var.d(ux6Var);
            d.getClass();
            jy9 jy9Var = d.r;
            jy9Var.getClass();
            jy9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = ag9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            a8c a8cVar = this.H.i.o;
            amd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(cr4.c(((f94[]) a8cVar.d)[i].n())), e);
            a8c a8cVar2 = new a8c((zf9[]) ((zf9[]) a8cVar.c).clone(), (f94[]) ((f94[]) a8cVar.d).clone(), (c8c) a8cVar.e, (ix4) a8cVar.f);
            ((zf9[]) a8cVar2.c)[i] = null;
            ((f94[]) a8cVar2.d)[i] = null;
            g(i);
            ux6 ux6Var2 = this.H.i;
            ux6Var2.a(a8cVar2, this.Y.s, false, new boolean[ux6Var2.j.length]);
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
        wxb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        fqa fqaVar = z84Var.d;
        e47 e47Var = this.I;
        ArrayList arrayList = e47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        e47Var.k = fqaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((d47) arrayList.get(min)).d;
            gic.S(i, i2, i3, arrayList);
            while (min <= max) {
                d47 d47Var = (d47) arrayList.get(min);
                d47Var.d = i4;
                i4 += d47Var.a.o.e.o();
                min++;
            }
            b = e47Var.b();
        } else {
            b = e47Var.b();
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
        v2f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        de3Var.p = id;
        nl8 nl8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
        if (ce3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(nl8Var, obj);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var2 = (ce3) concurrentHashMap.get(nl8Var);
        ce3Var2.getClass();
        Integer num = (Integer) de3Var.n.get(nl8Var.a);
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
        sk8 sk8Var = this.Y;
        boolean z2 = sk8Var.l;
        A0(this.Q.c(sk8Var.e, z2), sk8Var.n, sk8Var.m, z2);
        e47 e47Var = this.I;
        ArrayList arrayList = e47Var.c;
        v2f.p(!e47Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            d47 d47Var = (d47) arrayList.get(i3);
            e47Var.e(d47Var);
            e47Var.h.add(d47Var);
        }
        e47Var.l = true;
        this.h.h(2);
    }

    public final void K(jt2 jt2Var) {
        eua euaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            nl8 nl8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(nl8Var);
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
                v2f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (euaVar = lf3Var.i) != null) {
                euaVar.e();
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
            ag9 ag9Var = this.a[i];
            sh0 sh0Var2 = ag9Var.a;
            boolean z2 = true;
            if (sh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            sh0Var2.t();
            ag9Var.e = false;
            sh0 sh0Var3 = ag9Var.c;
            if (sh0Var3 != null) {
                if (sh0Var3.n != 0) {
                    z2 = false;
                }
                v2f.p(z2);
                sh0Var3.t();
                ag9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, fqa fqaVar) {
        boolean z = true;
        this.Z.a(1);
        e47 e47Var = this.I;
        e47Var.getClass();
        if (i < 0 || i > i2 || i2 > e47Var.c.size()) {
            z = false;
        }
        v2f.f(z);
        e47Var.k = fqaVar;
        e47Var.f(i, i2);
        u(e47Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        ux6 ux6Var = this.H.i;
        if (ux6Var != null && ux6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        wx6 wx6Var;
        long j2;
        ag9[] ag9VarArr;
        f94[] f94VarArr;
        ux6 ux6Var = this.H.i;
        if (ux6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = ux6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((pg2) this.y.c).a(j3);
        for (ag9 ag9Var : this.a) {
            long j4 = this.n0;
            sh0 d = ag9Var.d(ux6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (ux6 ux6Var2 = wx6Var.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            for (f94 f94Var : (f94[]) ux6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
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
            wt2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ag9[] ag9VarArr;
        ux6 ux6Var;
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
        for (ag9 ag9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            sh0 sh0Var = ag9Var.c;
            sh0 sh0Var2 = ag9Var.a;
            if (ag9.k(sh0Var2)) {
                j2 = sh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (sh0Var != null && sh0Var.n != 0) {
                j2 = Math.min(j2, sh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, gic.i0(j2));
        }
        if (this.Y.m()) {
            ux6 ux6Var2 = this.H.i;
            if (ux6Var2 != null) {
                ux6Var = ux6Var2.m;
            } else {
                ux6Var = null;
            }
            if (ux6Var != null) {
                if ((((float) gic.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) ux6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        r37 r37Var = this.H.i.g.a;
        long X = X(r37Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            sk8 sk8Var = this.Y;
            this.Y = x(r37Var, X, sk8Var.c, sk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.c94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.W(c94):void");
    }

    public final long X(r37 r37Var, long j, boolean z, boolean z2) {
        wx6 wx6Var;
        ag9[] ag9VarArr;
        boolean z3;
        ag9[] ag9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        ux6 ux6Var = this.H.i;
        ux6 ux6Var2 = ux6Var;
        while (ux6Var2 != null && !r37Var.equals(ux6Var2.g.a)) {
            ux6Var2 = ux6Var2.m;
        }
        if (z || ux6Var != ux6Var2 || (ux6Var2 != null && ux6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (ux6Var2 != null) {
                while (true) {
                    wx6Var = this.H;
                    if (wx6Var.i == ux6Var2) {
                        break;
                    }
                    wx6Var.a();
                }
                wx6Var.s(ux6Var2);
                ux6Var2.p = 1000000000000L;
                v2f.p(!z());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(ux6Var2);
            }
        }
        f();
        if (this.U) {
            for (ag9 ag9Var : this.a) {
                if (ag9Var.j() && ((b = ag9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        wx6 wx6Var2 = this.H;
        if (ux6Var2 != null) {
            wx6Var2.s(ux6Var2);
            if (!ux6Var2.e) {
                ux6Var2.g = ux6Var2.g.b(j, -9223372036854775807L);
            } else if (ux6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && ux6Var2.g.a.equals(this.Y.b)) {
                        long j2 = ux6Var2.p + j;
                        boolean z5 = true;
                        for (ag9 ag9Var2 : this.a) {
                            if (ag9Var2.j()) {
                                sh0 d = ag9Var2.d(ux6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            hp6 hp6Var = ux6Var2.a;
                            long j3 = this.Y.s;
                            k4a k4aVar = k4a.e;
                            if (hp6Var.h(j3, k4aVar) == ux6Var2.a.h(j, k4aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = ux6Var2.a.k(j);
                ux6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            wx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(rl8 rl8Var) {
        rl8Var.getClass();
        smb smbVar = this.h;
        if (rl8Var.e == this.r) {
            synchronized (rl8Var) {
            }
            try {
                rl8Var.a.d(rl8Var.c, rl8Var.d);
                rl8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                smbVar.h(2);
                return;
            } catch (Throwable th) {
                rl8Var.a(true);
                throw th;
            }
        }
        smbVar.c(15, rl8Var).b();
    }

    public final void Z(rl8 rl8Var) {
        Looper looper = rl8Var.e;
        if (!looper.getThread().isAlive()) {
            amd.f("TAG", "Trying to send message on a dead thread.");
            rl8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new xx3(this, rl8Var));
    }

    @Override
    public final void a(tx6 tx6Var) {
        this.h.c(8, tx6Var).b();
    }

    public final void a0(ux6 ux6Var) {
        for (int i = 0; i < this.a.length; i++) {
            ux6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.n00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.b0(n00, boolean):void");
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        e47 e47Var = this.I;
        if (i == -1) {
            i = e47Var.c.size();
        }
        u(e47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        ag9[] ag9VarArr;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            byte b = sh0Var.b;
            if (b == 1 || b == 2) {
                sh0Var.d(10, Integer.valueOf(i));
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        ag9[] ag9VarArr;
        o0a o0aVar;
        for (ag9 ag9Var : this.a) {
            if (this.U) {
                o0aVar = this.T;
            } else {
                o0aVar = null;
            }
            ag9Var.a.d(18, o0aVar);
            sh0 sh0Var = ag9Var.c;
            if (sh0Var != null) {
                sh0Var.d(18, o0aVar);
            }
        }
    }

    public final void d0(boolean z, jt2 jt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ag9 ag9Var : this.a) {
                    ag9Var.n();
                }
            }
        }
        if (jt2Var != null) {
            jt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ag9 ag9Var : this.a) {
                if (ag9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        ag9[] ag9VarArr;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 4) {
                sh0Var.d(23, w84Var);
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        ag9[] ag9VarArr;
        boolean z;
        sh0 sh0Var;
        if (this.P && e()) {
            for (ag9 ag9Var : this.a) {
                int c = ag9Var.c();
                ee3 ee3Var = this.y;
                if (ag9Var.g()) {
                    byte b = ag9Var.d;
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
                            sh0Var = ag9Var.a;
                        } catch (RuntimeException e) {
                            amd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        sh0Var = ag9Var.c;
                        sh0Var.getClass();
                    }
                    ag9Var.a(sh0Var, ee3Var);
                    try {
                        ag9Var.l(z);
                    } catch (RuntimeException e2) {
                        amd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ag9Var.d = b2;
                }
                this.l0 -= c - ag9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        fqa fqaVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new wl8(arrayList, fqaVar), y84Var.c, y84Var.d);
        }
        e47 e47Var = this.I;
        ArrayList arrayList2 = e47Var.c;
        e47Var.f(0, arrayList2.size());
        u(e47Var.a(arrayList2.size(), arrayList, fqaVar), false);
    }

    public final void g(int i) {
        ag9[] ag9VarArr = this.a;
        int c = ag9VarArr[i].c();
        ag9 ag9Var = ag9VarArr[i];
        sh0 sh0Var = ag9Var.a;
        ee3 ee3Var = this.y;
        ag9Var.a(sh0Var, ee3Var);
        sh0 sh0Var2 = ag9Var.c;
        if (sh0Var2 != null) {
            byte b = ag9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ag9Var.a(sh0Var2, ee3Var);
            ag9Var.l(false);
            if (z) {
                sh0 sh0Var3 = ag9Var.a;
                sh0Var2.getClass();
                sh0Var2.d(17, sh0Var3);
            }
        }
        ag9Var.d = (byte) 0;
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

    public final void h0(tk8 tk8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(tk8Var);
        tk8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        smb smbVar;
        int i;
        ux6 ux6Var;
        r37 r37Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((tk8) message.obj);
                    break;
                case 5:
                    this.S = (k4a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((jt2) message.obj);
                    return true;
                case 8:
                    v((tx6) message.obj);
                    break;
                case 9:
                    q((tx6) message.obj);
                    break;
                case 10:
                    this.d.i((z7c) message.obj);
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
                    Y((rl8) message.obj);
                    break;
                case 15:
                    Z((rl8) message.obj);
                    break;
                case 16:
                    tk8 tk8Var = (tk8) message.obj;
                    w(tk8Var, tk8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (fqa) message.obj);
                    break;
                case 21:
                    n0((fqa) message.obj);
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
                    p0((tkc) message.obj);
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
                    l0((o0a) message.obj);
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
        } catch (f38 e) {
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
        } catch (f84 e2) {
            e = e2;
            byte b2 = e.d;
            wx6 wx6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ag9 ag9Var = this.a[e.f];
                ux6 ux6Var2 = wx6Var.i;
                while (true) {
                    if (ux6Var2 != null) {
                        if (ag9Var.i(ux6Var2)) {
                            break;
                        }
                        ux6Var2 = ux6Var2.m;
                    } else {
                        ux6Var2 = wx6Var.d();
                        break;
                    }
                }
                if (ux6Var2 != null) {
                    e = e.a(ux6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            smb smbVar2 = this.h;
            if (b3 == 1 && (r37Var = e.r) != null && A(i5, r37Var)) {
                this.v0 = true;
                f();
                ux6 k = wx6Var.k(i5);
                ux6 ux6Var3 = wx6Var.i;
                if (ux6Var3 != k) {
                    while (ux6Var3 != null) {
                        ux6 ux6Var4 = ux6Var3.m;
                        if (ux6Var4 == k) {
                            break;
                        }
                        ux6Var3 = ux6Var4;
                    }
                }
                wx6Var.s(ux6Var3);
                if (this.Y.e != 4) {
                    C();
                    smbVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && wx6Var.i != wx6Var.f()) {
                    ux6 ux6Var5 = wx6Var.i;
                    while (true) {
                        if (ux6Var5 != null) {
                            if (ux6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            ux6Var5 = ux6Var5.m;
                        } else {
                            ux6Var5 = wx6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        ux6Var = wx6Var.i;
                        if (ux6Var == ux6Var5) {
                            break;
                        }
                        wx6Var.a();
                    }
                    v2f.k(ux6Var);
                    E(message.what);
                    vx6 vx6Var = ux6Var.g;
                    r37 r37Var2 = vx6Var.a;
                    long j = vx6Var.b;
                    smbVar = smbVar2;
                    this.Y = x(r37Var2, j, vx6Var.d, j, true, 0);
                } else {
                    smbVar = smbVar2;
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    amd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    rmb c = smbVar.c(25, e);
                    Handler handler = smbVar.a;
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
        } catch (hi0 e3) {
            r(e3, 1002);
        } catch (j93 e4) {
            r(e4, e4.a);
        } catch (RuntimeException e5) {
            f84 f84Var2 = new f84(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            amd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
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

    public final void i(ux6 ux6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ag9 ag9Var = this.a[i];
        boolean j2 = ag9Var.j();
        sh0 sh0Var = ag9Var.a;
        if (!j2) {
            if (ux6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            a8c a8cVar = ux6Var.o;
            zf9 zf9Var = ((zf9[]) a8cVar.c)[i];
            f94 f94Var = ((f94[]) a8cVar.d)[i];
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
            jy9 jy9Var = ux6Var.c[i];
            long j3 = ux6Var.p;
            r37 r37Var = ux6Var.g.a;
            sh0 sh0Var2 = ag9Var.c;
            if (f94Var != null) {
                i2 = f94Var.length();
            } else {
                i2 = 0;
            }
            cr4[] cr4VarArr = new cr4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                f94Var.getClass();
                cr4VarArr[i3] = f94Var.i(i3);
            }
            byte b = ag9Var.d;
            ee3 ee3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ag9Var.f = true;
                sh0Var2.getClass();
                if (sh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                v2f.p(z6);
                sh0Var2.d = zf9Var;
                sh0Var2.H = r37Var;
                sh0Var2.n = (byte) 1;
                sh0Var2.r(z4, z2);
                sh0Var2.C(cr4VarArr, jy9Var, j, j3, r37Var);
                sh0Var2.D(j, z4, true);
                ee3Var.f(sh0Var2);
            } else {
                ag9Var.e = true;
                if (sh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                v2f.p(z5);
                sh0Var.d = zf9Var;
                sh0Var.H = r37Var;
                sh0Var.n = (byte) 1;
                sh0Var.r(z4, z2);
                sh0Var.C(cr4VarArr, jy9Var, j, j3, r37Var);
                sh0Var.D(j, z4, true);
                ee3Var.f(sh0Var);
            }
            x84 x84Var = new x84(this);
            sh0 d = ag9Var.d(ux6Var);
            d.getClass();
            d.d(11, x84Var);
            if (z3 && z2) {
                ag9Var.p();
            }
        }
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.getClass();
        h84Var.getClass();
        if (!wx6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < wx6Var.q.size(); i++) {
                ((ux6) wx6Var.q.get(i)).i();
            }
            wx6Var.q = arrayList;
            wx6Var.m = null;
            wx6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        ag9[] ag9VarArr;
        d94 d94Var;
        long j2;
        v2f.p(!z());
        ux6 d = this.H.d();
        a8c a8cVar = d.o;
        int i = 0;
        while (true) {
            ag9VarArr = this.a;
            if (i >= ag9VarArr.length) {
                break;
            }
            if (!a8cVar.q(i)) {
                ag9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ag9VarArr.length) {
            if (a8cVar.q(i2) && !ag9VarArr[i2].i(d)) {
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
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.g = i;
        int w = wx6Var.w(wxbVar);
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
        return gic.T(gic.E(vxbVar.f) - vxbVar.e) - (j + txbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            smb smbVar = this.h;
            if (c94Var != null && this.V && !smbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3(this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            smbVar.g(37);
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

    public final Pair l(wxb wxbVar) {
        long j = 0;
        if (wxbVar.p()) {
            return Pair.create(sk8.u, 0L);
        }
        int a = wxbVar.a(this.h0);
        Pair i = wxbVar.i(this.s, this.w, a, -9223372036854775807L);
        r37 u = this.H.u(this.Y, wxbVar, i.first, 0L, true, false);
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

    public final void l0(o0a o0aVar) {
        this.T = o0aVar;
        d();
    }

    public final long m(ux6 ux6Var, int i) {
        if (ux6Var == null) {
            return 0L;
        }
        if (ux6Var.e) {
            ag9[] ag9VarArr = this.a;
            if (ag9VarArr[i].i(ux6Var)) {
                sh0 d = ag9VarArr[i].d(ux6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return ux6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        wxb wxbVar = this.Y.a;
        wx6 wx6Var = this.H;
        wx6Var.h = z;
        int w = wx6Var.w(wxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        ux6 ux6Var = this.H.l;
        if (ux6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - ux6Var.p));
    }

    public final void n0(fqa fqaVar) {
        this.Z.a(1);
        e47 e47Var = this.I;
        int size = e47Var.c.size();
        if (fqaVar.c() != size) {
            fqaVar = fqaVar.a().b(0, size);
        }
        e47Var.k = fqaVar;
        u(e47Var.b(), false);
    }

    public final void o(int i) {
        sk8 sk8Var = this.Y;
        A0(i, sk8Var.n, sk8Var.m, sk8Var.l);
    }

    public final void o0(int i) {
        sk8 sk8Var = this.Y;
        if (sk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && sk8Var.p) {
                sk8Var = sk8Var.i(false);
                this.Y = sk8Var;
            }
            this.Y = sk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(tkc tkcVar) {
        ag9[] ag9VarArr;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            byte b = sh0Var.b;
            if (b == 2 || b == 4) {
                sh0Var.d(7, tkcVar);
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(7, tkcVar);
                }
            }
        }
    }

    public final void q(tx6 tx6Var) {
        wx6 wx6Var = this.H;
        ux6 ux6Var = wx6Var.l;
        if (ux6Var != null && ux6Var.a == tx6Var) {
            wx6Var.r(this.n0);
            C();
            return;
        }
        ux6 ux6Var2 = wx6Var.m;
        if (ux6Var2 != null && ux6Var2.a == tx6Var) {
            D();
        }
    }

    public final void q0(Object obj, jt2 jt2Var) {
        ag9[] ag9VarArr;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 2) {
                byte b = ag9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    sh0Var.d(1, obj);
                } else {
                    sh0 sh0Var2 = ag9Var.c;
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
        ux6 ux6Var = this.H.i;
        if (ux6Var != null) {
            f84Var = f84Var.a(ux6Var.g.a);
        }
        amd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final void r0(float f) {
        ag9[] ag9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.a;
            if (sh0Var.b == 1) {
                sh0Var.d(2, Float.valueOf(f2));
                sh0 sh0Var2 = ag9Var.c;
                if (sh0Var2 != null) {
                    sh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        r37 r37Var;
        long d;
        ux6 ux6Var = this.H.l;
        if (ux6Var == null) {
            r37Var = this.Y.b;
        } else {
            r37Var = ux6Var.g.a;
        }
        boolean equals = this.Y.k.equals(r37Var);
        if (!equals) {
            this.Y = this.Y.c(r37Var);
        }
        sk8 sk8Var = this.Y;
        if (ux6Var == null) {
            d = sk8Var.s;
        } else {
            d = ux6Var.d();
        }
        sk8Var.q = d;
        sk8 sk8Var2 = this.Y;
        sk8Var2.r = n(sk8Var2.q);
        if ((!equals || z) && ux6Var != null && ux6Var.e) {
            y0(ux6Var.g.a, ux6Var.o);
        }
    }

    public final boolean s0() {
        sk8 sk8Var = this.Y;
        if (sk8Var.l && sk8Var.n == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(uda udaVar) {
        this.h.c(9, (tx6) udaVar).b();
    }

    public final boolean t0(wxb wxbVar, r37 r37Var) {
        if (!r37Var.c() && !wxbVar.p()) {
            int i = wxbVar.g(r37Var.a, this.w).c;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.u(wxb, boolean):void");
    }

    public final void u0() {
        ux6 ux6Var = this.H.i;
        if (ux6Var != null) {
            a8c a8cVar = ux6Var.o;
            int i = 0;
            while (true) {
                ag9[] ag9VarArr = this.a;
                if (i < ag9VarArr.length) {
                    if (a8cVar.q(i)) {
                        ag9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(tx6 tx6Var) {
        ux6 ux6Var;
        d94 d94Var;
        wx6 wx6Var = this.H;
        ux6 ux6Var2 = wx6Var.l;
        ee3 ee3Var = this.y;
        if (ux6Var2 != null && ux6Var2.a == tx6Var) {
            ux6Var2.getClass();
            if (!ux6Var2.e) {
                float f = ee3Var.i().a;
                sk8 sk8Var = this.Y;
                ux6Var2.f(f, sk8Var.a, sk8Var.l);
            }
            y0(ux6Var2.g.a, ux6Var2.o);
            if (ux6Var2 == wx6Var.i) {
                Q(ux6Var2.g.b, true);
                v2f.p(!z());
                j(wx6Var.d().e(), new boolean[this.a.length]);
                a0(ux6Var2);
                sk8 sk8Var2 = this.Y;
                r37 r37Var = sk8Var2.b;
                long j = ux6Var2.g.b;
                d94Var = this;
                d94Var.Y = x(r37Var, j, sk8Var2.c, j, false, 5);
            } else {
                d94Var = this;
            }
            d94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < wx6Var.q.size()) {
                ux6Var = (ux6) wx6Var.q.get(i);
                if (ux6Var.a == tx6Var) {
                    break;
                }
                i++;
            } else {
                ux6Var = null;
                break;
            }
        }
        if (ux6Var != null) {
            v2f.p(!ux6Var.e);
            float f2 = ee3Var.i().a;
            sk8 sk8Var3 = this.Y;
            ux6Var.f(f2, sk8Var3.a, sk8Var3.l);
            ux6 ux6Var3 = wx6Var.m;
            if (ux6Var3 != null && ux6Var3.a == tx6Var) {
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
        nl8 nl8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(nl8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(nl8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(tk8 tk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(tk8Var);
        }
        float f2 = tk8Var.a;
        ux6 ux6Var = this.H.i;
        while (true) {
            i = 0;
            if (ux6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) ux6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            ux6Var = ux6Var.m;
        }
        ag9[] ag9VarArr = this.a;
        int length2 = ag9VarArr.length;
        while (i < length2) {
            ag9 ag9Var = ag9VarArr[i];
            float f3 = tk8Var.a;
            ag9Var.a.E(f, f3);
            sh0 sh0Var = ag9Var.c;
            if (sh0Var != null) {
                sh0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ag9[] ag9VarArr;
        ee3 ee3Var = this.y;
        ee3Var.b = false;
        pg2 pg2Var = (pg2) ee3Var.c;
        if (pg2Var.c) {
            pg2Var.a(pg2Var.j());
            pg2Var.c = false;
        }
        for (ag9 ag9Var : this.a) {
            sh0 sh0Var = ag9Var.c;
            sh0 sh0Var2 = ag9Var.a;
            if (ag9.k(sh0Var2)) {
                ag9.b(sh0Var2);
            }
            if (sh0Var != null && sh0Var.n != 0) {
                ag9.b(sh0Var);
            }
        }
    }

    public final sk8 x(r37 r37Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        se9 se9Var;
        ux6 ux6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && r37Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        sk8 sk8Var = this.Y;
        r7c r7cVar = sk8Var.h;
        a8c a8cVar = sk8Var.i;
        List list = sk8Var.j;
        if (this.I.l) {
            ux6 ux6Var2 = this.H.i;
            if (ux6Var2 == null) {
                r7cVar = r7c.d;
                a8cVar = this.e;
            } else {
                r7cVar = ux6Var2.n;
                a8cVar = ux6Var2.o;
            }
            f94[] f94VarArr = (f94[]) a8cVar.d;
            ?? as5Var = new as5(4);
            boolean z6 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    zj7 zj7Var = f94Var.i(0).m;
                    if (zj7Var == null) {
                        as5Var.c(new zj7(new xj7[0]));
                    } else {
                        as5Var.c(zj7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                se9Var = as5Var.f();
            } else {
                gs5 gs5Var = is5.b;
                se9Var = se9.e;
            }
            list = se9Var;
            if (ux6Var2 != null) {
                vx6 vx6Var = ux6Var2.g;
                if (vx6Var.d != j2) {
                    ux6Var2.g = vx6Var.a(j2);
                }
            }
            ag9[] ag9VarArr = this.a;
            if (!z() && (ux6Var = this.H.i) != null) {
                a8c a8cVar2 = ux6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ag9VarArr.length) {
                        if (a8cVar2.q(i2)) {
                            if (ag9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((zf9[]) a8cVar2.c)[i2].a != 0) {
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
        } else if (!r37Var.equals(sk8Var.b)) {
            r7cVar = r7c.d;
            a8cVar = this.e;
            gs5 gs5Var2 = is5.b;
            list = se9.e;
        }
        a8c a8cVar3 = a8cVar;
        List list2 = list;
        r7c r7cVar2 = r7cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (a94Var.d && a94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                v2f.f(z3);
            } else {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            }
        }
        sk8 sk8Var2 = this.Y;
        return sk8Var2.d(r37Var, j, j2, j3, n(sk8Var2.q), r7cVar2, a8cVar3, list2);
    }

    public final void x0() {
        boolean z;
        ux6 ux6Var = this.H.l;
        if (!this.f0 && (ux6Var == null || !ux6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        sk8 sk8Var = this.Y;
        if (z != sk8Var.g) {
            this.Y = sk8Var.b(z);
        }
    }

    public final void y0(defpackage.r37 r9, defpackage.a8c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.y0(r37, a8c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            wx6 wx6Var = this.H;
            if (wx6Var.i != wx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        e47 e47Var = this.I;
        e47Var.getClass();
        ArrayList arrayList = e47Var.c;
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
            ((d47) arrayList.get(i3)).a.t((bx6) list.get(i3 - i));
        }
        u(e47Var.b(), false);
    }
}
