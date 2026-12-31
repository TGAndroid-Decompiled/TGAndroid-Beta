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
public final class o84 implements Handler.Callback, ox6, jmf {
    public static final long A0 = pjf.n0(10000);
    public final ArrayList H;
    public final xjb I;
    public final u74 J;
    public final sx6 K;
    public final x37 L;
    public final dd3 M;
    public final short N;
    public final sl8 O;
    public final boolean P;
    public final ua3 Q;
    public final zjb R;
    public final boolean S;
    public final t10 T;
    public boolean U;
    public b3a V;
    public gz9 W;
    public boolean X;
    public boolean Y;
    public n84 Z;
    public final ef9[] a;
    public int a0;
    public final oi0[] b;
    public wk8 b0;
    public final boolean[] c;
    public l84 c0;
    public final qe3 d;
    public boolean d0;
    public final mo6 e;
    public boolean e0;
    public final fd3 f;
    public boolean f0;
    public boolean g0;
    public final zjb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final nti n;
    public boolean n0;
    public int o0;
    public n84 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final yye s;
    public int s0;
    public boolean t0;
    public n74 u0;
    public long v0;
    public final wye w;
    public p74 w0;
    public final long x;
    public long x0;
    public final gd3 y;
    public boolean y0;
    public float z0;

    public o84(Context context, oi0[] oi0VarArr, oi0[] oi0VarArr2, qe3 qe3Var, mo6 mo6Var, fd3 fd3Var, fb3 fb3Var, int i, boolean z, ua3 ua3Var, b3a b3aVar, dd3 dd3Var, long j, boolean z2, Looper looper, xjb xjbVar, u74 u74Var, sl8 sl8Var, final jmf jmfVar, boolean z3) {
        p74 p74Var = p74.a;
        this.x0 = -9223372036854775807L;
        this.J = u74Var;
        this.d = qe3Var;
        this.e = mo6Var;
        this.f = fd3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = b3aVar;
        this.M = dd3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = xjbVar;
        this.O = sl8Var;
        this.w0 = p74Var;
        this.Q = ua3Var;
        this.z0 = 1.0f;
        this.W = gz9.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = fd3Var.n;
        vye vyeVar = zye.a;
        wk8 k = wk8.k(mo6Var);
        this.b0 = k;
        this.c0 = new l84(k);
        this.b = new oi0[oi0VarArr.length];
        this.c = new boolean[oi0VarArr.length];
        qe3Var.getClass();
        this.a = new ef9[oi0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < oi0VarArr.length; i2++) {
            oi0 oi0Var = oi0VarArr[i2];
            oi0Var.e = i2;
            oi0Var.f = sl8Var;
            oi0Var.h = xjbVar;
            this.b[i2] = oi0Var;
            oi0 oi0Var2 = this.b[i2];
            synchronized (oi0Var2.a) {
                oi0Var2.M = qe3Var;
            }
            oi0 oi0Var3 = oi0VarArr2[i2];
            if (oi0Var3 != null) {
                oi0Var3.e = i2;
                oi0Var3.f = sl8Var;
                oi0Var3.h = xjbVar;
                z4 = true;
            }
            this.a[i2] = new ef9(oi0VarArr[i2], oi0Var3, i2);
        }
        this.S = z4;
        this.y = new gd3(this, xjbVar);
        this.H = new ArrayList();
        this.s = new yye();
        this.w = new wye();
        a7i.q(qe3Var.a == null);
        qe3Var.a = this;
        qe3Var.b = fb3Var;
        qe3Var.g = qe3Var.f;
        this.t0 = true;
        zjb a = xjbVar.a(looper, null);
        this.R = a;
        this.K = new sx6(ua3Var, a, new et3(this, (byte) 17), oi0VarArr.length);
        this.L = new x37(this, ua3Var, a, sl8Var, fb3Var);
        nti ntiVar = new nti((byte) 3);
        this.n = ntiVar;
        Looper p = ntiVar.p();
        this.r = p;
        zjb a2 = xjbVar.a(p, this);
        this.h = a2;
        this.T = new t10(context, p, this);
        a2.c(35, new jmf() {
            @Override
            public final void a(long j2, long j3, qq4 qq4Var, MediaFormat mediaFormat) {
                jmfVar.a(j2, j3, qq4Var, mediaFormat);
                o84.this.a(j2, j3, qq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new h84(this)).b();
    }

    public static Pair S(zye zyeVar, n84 n84Var, boolean z, int i, boolean z2, yye yyeVar, wye wyeVar) {
        zye zyeVar2;
        int T;
        zye zyeVar3 = n84Var.a;
        if (!zyeVar.p()) {
            if (zyeVar3.p()) {
                zyeVar2 = zyeVar;
            } else {
                zyeVar2 = zyeVar3;
            }
            try {
                Pair i2 = zyeVar2.i(yyeVar, wyeVar, n84Var.b, n84Var.c);
                if (!zyeVar.equals(zyeVar2)) {
                    if (zyeVar.b(i2.first) != -1) {
                        if (zyeVar2.g(i2.first, wyeVar).f && zyeVar2.m(wyeVar.c, yyeVar, 0L).m == zyeVar2.b(i2.first)) {
                            return zyeVar.i(yyeVar, wyeVar, zyeVar.g(i2.first, wyeVar).c, n84Var.c);
                        }
                    } else if (z && (T = T(yyeVar, wyeVar, i, z2, i2.first, zyeVar2, zyeVar)) != -1) {
                        return zyeVar.i(yyeVar, wyeVar, T, -9223372036854775807L);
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

    public static int T(yye yyeVar, wye wyeVar, int i, boolean z, Object obj, zye zyeVar, zye zyeVar2) {
        yye yyeVar2 = yyeVar;
        zye zyeVar3 = zyeVar;
        Object obj2 = zyeVar3.m(zyeVar3.g(obj, wyeVar).c, yyeVar, 0L).a;
        for (int i2 = 0; i2 < zyeVar2.o(); i2++) {
            if (zyeVar2.m(i2, yyeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = zyeVar3.b(obj);
        int h = zyeVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            zye zyeVar4 = zyeVar3;
            int d = zyeVar4.d(b, wyeVar, yyeVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = zyeVar2.b(zyeVar4.l(d));
            i4++;
            zyeVar3 = zyeVar4;
            b = d;
            yyeVar2 = yyeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return zyeVar2.f(i3, wyeVar, false).c;
    }

    public static boolean y(qx6 qx6Var) {
        ax9[] ax9VarArr;
        long h;
        if (qx6Var != null) {
            try {
                pp6 pp6Var = qx6Var.a;
                if (!qx6Var.e) {
                    pp6Var.k();
                } else {
                    for (ax9 ax9Var : qx6Var.c) {
                        if (ax9Var != null) {
                            ax9Var.c();
                        }
                    }
                }
                if (!qx6Var.e) {
                    h = 0;
                } else {
                    h = pp6Var.h();
                }
                if (h != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, k37 k37Var) {
        sx6 sx6Var = this.K;
        qx6 qx6Var = sx6Var.k[i];
        if (qx6Var != null && qx6Var.g.a.equals(k37Var)) {
            return this.a[i].h(sx6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        r84[] r84VarArr;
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
        boolean z3 = this.X;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            if (z3) {
                i2 = 4;
            } else {
                i2 = 0;
            }
        }
        wk8 wk8Var = this.b0;
        if (wk8Var.l != z2 || wk8Var.n != i2 || wk8Var.m != i3) {
            this.b0 = wk8Var.e(i3, i2, z2);
            D0(false, false);
            sx6 sx6Var = this.K;
            for (qx6 qx6Var = sx6Var.i; qx6Var != null; qx6Var = qx6Var.m) {
                for (r84 r84Var : (r84[]) qx6Var.o.d) {
                    if (r84Var != null) {
                        r84Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                wk8 wk8Var2 = this.b0;
                if (wk8Var2.p) {
                    this.b0 = wk8Var2.i(false);
                }
                sx6Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            zjb zjbVar = this.h;
            if (i4 == 3) {
                gd3 gd3Var = this.y;
                gd3Var.b = true;
                ((ff2) gd3Var.c).c();
                u0();
                zjbVar.j(2);
            } else if (i4 == 2) {
                zjbVar.j(2);
            }
        }
    }

    public final boolean B() {
        qx6 qx6Var = this.K.i;
        long j = qx6Var.g.e;
        if (qx6Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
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
        long k;
        qx6 qx6Var = this.K.i;
        if (qx6Var != null) {
            if (qx6Var.e) {
                j = qx6Var.a.o();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!qx6Var.g()) {
                    this.K.s(qx6Var);
                    e();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.b0.s) {
                    wk8 wk8Var = this.b0;
                    this.b0 = x(wk8Var.b, j, wk8Var.c, j, true, 5);
                }
            } else {
                gd3 gd3Var = this.y;
                boolean z = z();
                ff2 ff2Var = (ff2) gd3Var.c;
                oi0 oi0Var = (oi0) gd3Var.e;
                if (oi0Var != null && !oi0Var.l() && ((!z || ((oi0) gd3Var.e).n == 2) && (((oi0) gd3Var.e).m() || (!z && !((oi0) gd3Var.e).k())))) {
                    mq6 mq6Var = (mq6) gd3Var.f;
                    mq6Var.getClass();
                    long q = mq6Var.q();
                    if (gd3Var.a) {
                        if (q < ff2Var.q()) {
                            if (ff2Var.c) {
                                ff2Var.a(ff2Var.q());
                                ff2Var.c = false;
                            }
                        } else {
                            gd3Var.a = false;
                            if (gd3Var.b) {
                                ff2Var.c();
                            }
                        }
                    }
                    ff2Var.a(q);
                    xk8 j4 = mq6Var.j();
                    if (!j4.equals((xk8) ff2Var.e)) {
                        ff2Var.b(j4);
                        ((o84) gd3Var.d).h.c(16, j4).b();
                    }
                } else {
                    gd3Var.a = true;
                    if (gd3Var.b) {
                        ff2Var.c();
                    }
                }
                long q2 = gd3Var.q();
                this.q0 = q2;
                long j5 = q2 - qx6Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    wk8 wk8Var2 = this.b0;
                    wk8Var2.a.b(wk8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        v8f.e();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        v8f.e();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    wk8 wk8Var3 = this.b0;
                    this.b0 = x(wk8Var3.b, j5, wk8Var3.c, j5, z2, 6);
                } else {
                    wk8 wk8Var4 = this.b0;
                    wk8Var4.s = j5;
                    wk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            wk8 wk8Var5 = this.b0;
            wk8Var5.r = m(wk8Var5.q);
            wk8 wk8Var6 = this.b0;
            if (wk8Var6.l && wk8Var6.e == 3 && t0(wk8Var6.a, wk8Var6.b)) {
                wk8 wk8Var7 = this.b0;
                float f2 = 1.0f;
                if (wk8Var7.o.a == 1.0f) {
                    dd3 dd3Var = this.M;
                    long j7 = j(wk8Var7.a, wk8Var7.b.a, wk8Var7.s);
                    long j8 = this.b0.r;
                    if (dd3Var.c != -9223372036854775807L) {
                        long j9 = j7 - j8;
                        if (dd3Var.m == -9223372036854775807L) {
                            dd3Var.m = j9;
                            dd3Var.n = 0L;
                        } else {
                            dd3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            dd3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) dd3Var.n) * 0.999f);
                        }
                        if (dd3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - dd3Var.l < 1000) {
                                f2 = dd3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        dd3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (dd3Var.n * 3) + dd3Var.m;
                        if (dd3Var.h > j10) {
                            float X = (float) pjf.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, dd3Var.e, dd3Var.h - (((dd3Var.k - 1.0f) * X) + ((dd3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > k) {
                                    k = j11;
                                }
                            }
                            dd3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = pjf.k(j7 - (Math.max(0.0f, dd3Var.k - 1.0f) / 1.0E-7f), dd3Var.h, j10);
                            dd3Var.h = k;
                            long j12 = dd3Var.g;
                            if (j12 != -9223372036854775807L && k > j12) {
                                dd3Var.h = j12;
                                k = j12;
                            }
                        }
                        long j13 = j7 - k;
                        if (Math.abs(j13) < dd3Var.a) {
                            dd3Var.k = 1.0f;
                        } else {
                            f2 = pjf.i((f * ((float) j13)) + 1.0f, dd3Var.j, dd3Var.i);
                            dd3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        xk8 xk8Var = new xk8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(xk8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long h;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.K.l)) {
            c = false;
        } else {
            qx6 qx6Var = this.K.l;
            if (!qx6Var.e) {
                h = 0;
            } else {
                h = qx6Var.a.h();
            }
            long m = m(h);
            qx6 qx6Var2 = this.K.i;
            if (t0(this.b0.a, qx6Var.g.a)) {
                j = this.M.h;
            } else {
                j = -9223372036854775807L;
            }
            sl8 sl8Var = this.O;
            zye zyeVar = this.b0.a;
            k37 k37Var = qx6Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            qd6 qd6Var = new qd6(sl8Var, zyeVar, k37Var, m, f, this.g0, j);
            c = this.f.c(qd6Var);
            qx6 qx6Var3 = this.K.i;
            if (!c && qx6Var3.e && m < 500000 && this.x > 0) {
                qx6Var3.a.m(this.b0.s);
                c = this.f.c(qd6Var);
            }
        }
        this.i0 = c;
        if (c) {
            qx6 qx6Var4 = this.K.l;
            qx6Var4.getClass();
            he6 he6Var = new he6();
            he6Var.a = this.q0 - qx6Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            a7i.f(z);
            he6Var.b = f2;
            long j2 = this.h0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            a7i.f(z2);
            he6Var.c = j2;
            ie6 ie6Var = new ie6(he6Var);
            if (qx6Var4.m == null) {
                z3 = true;
            }
            a7i.q(z3);
            qx6Var4.a.u(ie6Var);
        }
        x0();
    }

    public final void C0(zye zyeVar, k37 k37Var, zye zyeVar2, k37 k37Var2, long j, boolean z) {
        Object obj;
        xk8 xk8Var;
        boolean t0 = t0(zyeVar, k37Var);
        Object obj2 = k37Var.a;
        if (!t0) {
            if (k37Var.c()) {
                xk8Var = xk8.d;
            } else {
                xk8Var = this.b0.o;
            }
            gd3 gd3Var = this.y;
            if (!gd3Var.j().equals(xk8Var)) {
                this.h.i(16);
                gd3Var.b(xk8Var);
                w(this.b0.o, xk8Var.a, false, false);
                return;
            }
            return;
        }
        wye wyeVar = this.w;
        int i = zyeVar.g(obj2, wyeVar).c;
        yye yyeVar = this.s;
        zyeVar.n(i, yyeVar);
        rw6 rw6Var = yyeVar.i;
        String str = pjf.a;
        dd3 dd3Var = this.M;
        dd3Var.getClass();
        dd3Var.c = pjf.X(rw6Var.a);
        dd3Var.f = pjf.X(rw6Var.b);
        dd3Var.g = pjf.X(rw6Var.c);
        float f = rw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        dd3Var.j = f;
        float f2 = rw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        dd3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            dd3Var.c = -9223372036854775807L;
        }
        dd3Var.a();
        if (j != -9223372036854775807L) {
            dd3Var.d = j(zyeVar, obj2, j);
            dd3Var.a();
            return;
        }
        Object obj3 = yyeVar.a;
        if (!zyeVar2.p()) {
            obj = zyeVar2.m(zyeVar2.g(k37Var2.a, wyeVar).c, yyeVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        dd3Var.d = -9223372036854775807L;
        dd3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        sx6 sx6Var = this.K;
        sx6Var.p();
        qx6 qx6Var = sx6Var.m;
        if (qx6Var != null) {
            pp6 pp6Var = qx6Var.a;
            if ((!qx6Var.d || qx6Var.e) && !pp6Var.d()) {
                zye zyeVar = this.b0.a;
                if (qx6Var.e) {
                    pp6Var.v();
                }
                for (ed3 ed3Var : this.f.p.values()) {
                    if (ed3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!qx6Var.d) {
                    long j = qx6Var.g.b;
                    qx6Var.d = true;
                    pp6Var.q(this, j);
                    return;
                }
                he6 he6Var = new he6();
                he6Var.a = this.q0 - qx6Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                a7i.f(z);
                he6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                a7i.f(z2);
                he6Var.c = j2;
                ie6 ie6Var = new ie6(he6Var);
                if (qx6Var.m != null) {
                    z3 = false;
                }
                a7i.q(z3);
                pp6Var.u(ie6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.g0 = z;
        if (z && !z2) {
            this.I.getClass();
            j = SystemClock.elapsedRealtime();
        } else {
            j = -9223372036854775807L;
        }
        this.h0 = j;
    }

    public final void E(int i) {
        boolean z;
        boolean z2;
        l84 l84Var = this.c0;
        wk8 wk8Var = this.b0;
        boolean z3 = l84Var.a;
        if (l84Var.b != wk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        l84Var.a = z4;
        l84Var.b = wk8Var;
        if (z4) {
            if (!wk8Var.a.p()) {
                wk8 wk8Var2 = this.b0;
                if (wk8Var2.a.b(wk8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                wk8 wk8Var3 = this.b0;
                a7i.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", wk8Var3.b.a, wk8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            l84 l84Var2 = this.c0;
            e84 e84Var = this.J.b;
            e84Var.j.f(new ly3(e84Var, l84Var2, (byte) 10));
            this.c0 = new l84(this.b0);
        }
    }

    public final void F(int i) {
        ef9 ef9Var = this.a[i];
        try {
            qx6 qx6Var = this.K.i;
            qx6Var.getClass();
            oi0 d = ef9Var.d(qx6Var);
            d.getClass();
            ax9 ax9Var = d.r;
            ax9Var.getClass();
            ax9Var.c();
        } catch (IOException | RuntimeException e) {
            byte b = ef9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            mo6 mo6Var = this.K.i.o;
            log.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(qq4.d(((r84[]) mo6Var.d)[i].n())), e);
            mo6 mo6Var2 = new mo6((df9[]) ((df9[]) mo6Var.c).clone(), (r84[]) ((r84[]) mo6Var.d).clone(), (t8f) mo6Var.e, (dx4) mo6Var.f);
            ((df9[]) mo6Var2.c)[i] = null;
            ((r84[]) mo6Var2.d)[i] = null;
            f(i);
            qx6 qx6Var2 = this.K.i;
            qx6Var2.a(mo6Var2, this.b0.s, false, new boolean[qx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new f84(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(k84 k84Var) {
        boolean z;
        zye b;
        this.c0.a(1);
        int i = k84Var.a;
        int i2 = k84Var.b;
        int i3 = k84Var.c;
        fna fnaVar = k84Var.d;
        x37 x37Var = this.L;
        ArrayList arrayList = x37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        x37Var.k = fnaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((w37) arrayList.get(min)).d;
            pjf.W(i, i2, i3, arrayList);
            while (min <= max) {
                w37 w37Var = (w37) arrayList.get(min);
                w37Var.d = i4;
                i4 += w37Var.a.o.e.o();
                min++;
            }
            b = x37Var.b();
        } else {
            b = x37Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        O(false, false, false, true);
        fd3 fd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = fd3Var.p;
        long id = Thread.currentThread().getId();
        long j = fd3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        a7i.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        fd3Var.q = id;
        sl8 sl8Var = this.O;
        ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
        if (ed3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(sl8Var, obj);
        } else {
            ed3Var.a++;
        }
        ed3 ed3Var2 = (ed3) concurrentHashMap.get(sl8Var);
        ed3Var2.getClass();
        Integer num = (Integer) fd3Var.o.get(sl8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = fd3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        ed3Var2.c = i;
        ed3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        wk8 wk8Var = this.b0;
        boolean z2 = wk8Var.l;
        A0(this.T.c(wk8Var.e, z2), wk8Var.n, wk8Var.m, z2);
        x37 x37Var = this.L;
        ArrayList arrayList = x37Var.c;
        a7i.q(!x37Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            w37 w37Var = (w37) arrayList.get(i3);
            x37Var.e(w37Var);
            x37Var.h.add(w37Var);
        }
        x37Var.l = true;
        this.h.j(2);
    }

    public final void K(bs2 bs2Var) {
        rra rraVar;
        try {
            O(true, false, true, false);
            L();
            fd3 fd3Var = this.f;
            sl8 sl8Var = this.O;
            ConcurrentHashMap concurrentHashMap = fd3Var.p;
            ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
            if (ed3Var != null) {
                int i = ed3Var.a - 1;
                ed3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(sl8Var);
                    fd3Var.d();
                }
            }
            if (fd3Var.p.isEmpty()) {
                fd3Var.q = -1L;
            }
            t10 t10Var = this.T;
            t10Var.c = null;
            t10Var.a();
            t10Var.b(0);
            qe3 qe3Var = this.d;
            if (qe3Var.h != null) {
                a7i.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(qe3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (rraVar = qe3Var.i) != null) {
                rraVar.e();
                qe3Var.i = null;
            }
            qe3Var.a = null;
            qe3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            bs2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            oi0 oi0Var = this.b[i];
            synchronized (oi0Var.a) {
                oi0Var.M = null;
            }
            ef9 ef9Var = this.a[i];
            oi0 oi0Var2 = ef9Var.a;
            boolean z2 = true;
            if (oi0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            oi0Var2.t();
            ef9Var.e = false;
            oi0 oi0Var3 = ef9Var.c;
            if (oi0Var3 != null) {
                if (oi0Var3.n != 0) {
                    z2 = false;
                }
                a7i.q(z2);
                oi0Var3.t();
                ef9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, fna fnaVar) {
        boolean z = true;
        this.c0.a(1);
        x37 x37Var = this.L;
        x37Var.getClass();
        if (i < 0 || i > i2 || i2 > x37Var.c.size()) {
            z = false;
        }
        a7i.f(z);
        x37Var.k = fnaVar;
        x37Var.f(i, i2);
        u(x37Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        qx6 qx6Var = this.K.i;
        if (qx6Var != null && qx6Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void Q(long j, boolean z) {
        sx6 sx6Var;
        long j2;
        ef9[] ef9VarArr;
        r84[] r84VarArr;
        qx6 qx6Var = this.K.i;
        if (qx6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = qx6Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((ff2) this.y.c).a(j3);
        for (ef9 ef9Var : this.a) {
            long j4 = this.q0;
            oi0 d = ef9Var.d(qx6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (qx6 qx6Var2 = sx6Var.i; qx6Var2 != null; qx6Var2 = qx6Var2.m) {
            for (r84 r84Var : (r84[]) qx6Var2.o.d) {
                if (r84Var != null) {
                    r84Var.s();
                }
            }
        }
    }

    public final void R(zye zyeVar, zye zyeVar2) {
        if (zyeVar.p() && zyeVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            os2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ef9[] ef9VarArr;
        qx6 qx6Var;
        long j2;
        boolean z = this.P;
        long j3 = 1000;
        long j4 = A0;
        if (!z) {
            if (this.X) {
                this.W.getClass();
            } else {
                if (this.b0.e != 3 || s0()) {
                    j3 = j4;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + j3);
            }
        }
        if (this.b0.e != 3) {
            j3 = j4;
        }
        for (ef9 ef9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            oi0 oi0Var = ef9Var.c;
            oi0 oi0Var2 = ef9Var.a;
            if (ef9.k(oi0Var2)) {
                j2 = oi0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (oi0Var != null && oi0Var.n != 0) {
                j2 = Math.min(j2, oi0Var.g(j5, j6));
            }
            j3 = Math.min(j3, pjf.n0(j2));
        }
        if (this.b0.m()) {
            qx6 qx6Var2 = this.K.i;
            if (qx6Var2 != null) {
                qx6Var = qx6Var2.m;
            } else {
                qx6Var = null;
            }
            if (qx6Var != null) {
                if ((((float) pjf.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) qx6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        k37 k37Var = this.K.i.g.a;
        long X = X(k37Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            wk8 wk8Var = this.b0;
            this.b0 = x(k37Var, X, wk8Var.c, wk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.n84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.W(n84):void");
    }

    public final long X(k37 k37Var, long j, boolean z, boolean z2) {
        sx6 sx6Var;
        ef9[] ef9VarArr;
        boolean z3;
        ef9[] ef9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        qx6 qx6Var = this.K.i;
        qx6 qx6Var2 = qx6Var;
        while (qx6Var2 != null && !k37Var.equals(qx6Var2.g.a)) {
            qx6Var2 = qx6Var2.m;
        }
        if (z || qx6Var != qx6Var2 || (qx6Var2 != null && qx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (qx6Var2 != null) {
                while (true) {
                    sx6Var = this.K;
                    if (sx6Var.i == qx6Var2) {
                        break;
                    }
                    sx6Var.a();
                }
                sx6Var.s(qx6Var2);
                qx6Var2.p = 1000000000000L;
                a7i.q(!z());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(qx6Var2);
            }
        }
        e();
        if (this.X) {
            for (ef9 ef9Var : this.a) {
                if (ef9Var.j() && ((b = ef9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        sx6 sx6Var2 = this.K;
        if (qx6Var2 != null) {
            sx6Var2.s(qx6Var2);
            if (!qx6Var2.e) {
                qx6Var2.g = qx6Var2.g.b(j, -9223372036854775807L);
            } else if (qx6Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && qx6Var2.g.a.equals(this.b0.b)) {
                        long j2 = qx6Var2.p + j;
                        boolean z5 = true;
                        for (ef9 ef9Var2 : this.a) {
                            if (ef9Var2.j()) {
                                oi0 d = ef9Var2.d(qx6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            pp6 pp6Var = qx6Var2.a;
                            long j3 = this.b0.s;
                            b3a b3aVar = b3a.e;
                            if (pp6Var.i(j3, b3aVar) == qx6Var2.a.i(j, b3aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = qx6Var2.a.l(j);
                qx6Var2.a.m(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            sx6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(wl8 wl8Var) {
        wl8Var.getClass();
        zjb zjbVar = this.h;
        if (wl8Var.e == this.r) {
            synchronized (wl8Var) {
            }
            try {
                wl8Var.a.d(wl8Var.c, wl8Var.d);
                wl8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                zjbVar.j(2);
                return;
            } catch (Throwable th) {
                wl8Var.a(true);
                throw th;
            }
        }
        zjbVar.c(15, wl8Var).b();
    }

    public final void Z(wl8 wl8Var) {
        Looper looper = wl8Var.e;
        if (!looper.getThread().isAlive()) {
            log.g("TAG", "Trying to send message on a dead thread.");
            wl8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new xx3(this, wl8Var));
    }

    @Override
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(qx6 qx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            qx6Var.h[i] = true;
        }
    }

    public final void b(j84 j84Var, int i) {
        this.c0.a(1);
        x37 x37Var = this.L;
        if (i == -1) {
            i = x37Var.c.size();
        }
        u(x37Var.a(i, j84Var.a, j84Var.b), false);
    }

    public final void b0(defpackage.i10 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.b0(i10, boolean):void");
    }

    public final void c() {
        ef9[] ef9VarArr;
        gz9 gz9Var;
        for (ef9 ef9Var : this.a) {
            if (this.X) {
                gz9Var = this.W;
            } else {
                gz9Var = null;
            }
            ef9Var.a.d(18, gz9Var);
            oi0 oi0Var = ef9Var.c;
            if (oi0Var != null) {
                oi0Var.d(18, gz9Var);
            }
        }
    }

    public final void c0(int i) {
        ef9[] ef9VarArr;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            byte b = oi0Var.b;
            if (b == 1 || b == 2) {
                oi0Var.d(10, Integer.valueOf(i));
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (ef9 ef9Var : this.a) {
                if (ef9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, bs2 bs2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (ef9 ef9Var : this.a) {
                    ef9Var.n();
                }
            }
        }
        if (bs2Var != null) {
            bs2Var.e();
        }
    }

    public final void e() {
        ef9[] ef9VarArr;
        boolean z;
        oi0 oi0Var;
        if (this.S && d()) {
            for (ef9 ef9Var : this.a) {
                int c = ef9Var.c();
                gd3 gd3Var = this.y;
                if (ef9Var.g()) {
                    byte b = ef9Var.d;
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
                            oi0Var = ef9Var.a;
                        } catch (RuntimeException e) {
                            log.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        oi0Var = ef9Var.c;
                        oi0Var.getClass();
                    }
                    ef9Var.a(oi0Var, gd3Var);
                    try {
                        ef9Var.l(z);
                    } catch (RuntimeException e2) {
                        log.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ef9Var.d = b2;
                }
                this.o0 -= c - ef9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(h84 h84Var) {
        ef9[] ef9VarArr;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 4) {
                oi0Var.d(23, h84Var);
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(23, h84Var);
                }
            }
        }
    }

    public final void f(int i) {
        ef9[] ef9VarArr = this.a;
        int c = ef9VarArr[i].c();
        ef9 ef9Var = ef9VarArr[i];
        oi0 oi0Var = ef9Var.a;
        gd3 gd3Var = this.y;
        ef9Var.a(oi0Var, gd3Var);
        oi0 oi0Var2 = ef9Var.c;
        if (oi0Var2 != null) {
            byte b = ef9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ef9Var.a(oi0Var2, gd3Var);
            ef9Var.l(false);
            if (z) {
                oi0 oi0Var3 = ef9Var.a;
                oi0Var2.getClass();
                oi0Var2.d(17, oi0Var3);
            }
        }
        ef9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void f0(j84 j84Var) {
        this.c0.a(1);
        int i = j84Var.c;
        fna fnaVar = j84Var.b;
        ArrayList arrayList = j84Var.a;
        if (i != -1) {
            this.p0 = new n84(new bm8(arrayList, fnaVar), j84Var.c, j84Var.d);
        }
        x37 x37Var = this.L;
        ArrayList arrayList2 = x37Var.c;
        x37Var.f(0, arrayList2.size());
        u(x37Var.a(arrayList2.size(), arrayList, fnaVar), false);
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.g():void");
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(qx6 qx6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ef9 ef9Var = this.a[i];
        boolean j2 = ef9Var.j();
        oi0 oi0Var = ef9Var.a;
        if (!j2) {
            if (qx6Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            mo6 mo6Var = qx6Var.o;
            df9 df9Var = ((df9[]) mo6Var.c)[i];
            r84 r84Var = ((r84[]) mo6Var.d)[i];
            if (s0() && this.b0.e == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z && z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.o0++;
            ax9 ax9Var = qx6Var.c[i];
            long j3 = qx6Var.p;
            k37 k37Var = qx6Var.g.a;
            oi0 oi0Var2 = ef9Var.c;
            if (r84Var != null) {
                i2 = r84Var.length();
            } else {
                i2 = 0;
            }
            qq4[] qq4VarArr = new qq4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                r84Var.getClass();
                qq4VarArr[i3] = r84Var.i(i3);
            }
            byte b = ef9Var.d;
            gd3 gd3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ef9Var.f = true;
                oi0Var2.getClass();
                if (oi0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a7i.q(z6);
                oi0Var2.d = df9Var;
                oi0Var2.K = k37Var;
                oi0Var2.n = (byte) 1;
                oi0Var2.p(z4, z2);
                oi0Var2.C(qq4VarArr, ax9Var, j, j3, k37Var);
                oi0Var2.D(j, z4, true);
                gd3Var.f(oi0Var2);
            } else {
                ef9Var.e = true;
                if (oi0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                a7i.q(z5);
                oi0Var.d = df9Var;
                oi0Var.K = k37Var;
                oi0Var.n = (byte) 1;
                oi0Var.p(z4, z2);
                oi0Var.C(qq4VarArr, ax9Var, j, j3, k37Var);
                oi0Var.D(j, z4, true);
                gd3Var.f(oi0Var);
            }
            i84 i84Var = new i84(this);
            oi0 d = ef9Var.d(qx6Var);
            d.getClass();
            d.d(11, i84Var);
            if (z3 && z2) {
                ef9Var.p();
            }
        }
    }

    public final void h0(xk8 xk8Var) {
        this.h.i(16);
        gd3 gd3Var = this.y;
        gd3Var.b(xk8Var);
        xk8 j = gd3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        zjb zjbVar;
        int i;
        qx6 qx6Var;
        k37 k37Var;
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
                    this.c0.a(1);
                    A0(this.T.c(this.b0.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    g();
                    break;
                case 3:
                    W((n84) message.obj);
                    break;
                case 4:
                    h0((xk8) message.obj);
                    break;
                case 5:
                    this.V = (b3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((bs2) message.obj);
                    return true;
                case 8:
                    v((px6) message.obj);
                    break;
                case 9:
                    q((px6) message.obj);
                    break;
                case 10:
                    this.d.i((r8f) message.obj);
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
                    d0(z3, (bs2) message.obj);
                    break;
                case 14:
                    Y((wl8) message.obj);
                    break;
                case 15:
                    Z((wl8) message.obj);
                    break;
                case 16:
                    xk8 xk8Var = (xk8) message.obj;
                    w(xk8Var, xk8Var.a, true, false);
                    break;
                case 17:
                    f0((j84) message.obj);
                    break;
                case 18:
                    b((j84) message.obj, message.arg1);
                    break;
                case 19:
                    I((k84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (fna) message.obj);
                    break;
                case 21:
                    n0((fna) message.obj);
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
                    this.U = z5;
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
                    i0((p74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (bs2) pair.second);
                    break;
                case 31:
                    i10 i10Var = (i10) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(i10Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    n(message.arg1);
                    break;
                case 34:
                    o();
                    break;
                case 35:
                    p0((jmf) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    n84 n84Var = this.Z;
                    if (n84Var != null) {
                        W(n84Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((gz9) message.obj);
                    break;
                case 39:
                    e0((h84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (dj0 e) {
            s(e, 1002);
        } catch (it3 e2) {
            s(e2, e2.a);
        } catch (RuntimeException e3) {
            n74 n74Var = new n74(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1004);
            log.e("ExoPlayerImplInternal", "Playback error", n74Var);
            v0(true, false);
            this.b0 = this.b0.f(n74Var);
        } catch (k48 e4) {
            boolean z7 = e4.a;
            byte b = e4.b;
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
                s(e4, i3);
            }
            i3 = i2;
            s(e4, i3);
        } catch (n74 e5) {
            e = e5;
            byte b2 = e.d;
            sx6 sx6Var = this.K;
            if (b2 == 1 && e.r == null) {
                ef9 ef9Var = this.a[e.f];
                qx6 qx6Var2 = sx6Var.i;
                while (true) {
                    if (qx6Var2 != null) {
                        if (ef9Var.i(qx6Var2)) {
                            break;
                        }
                        qx6Var2 = qx6Var2.m;
                    } else {
                        qx6Var2 = sx6Var.d();
                        break;
                    }
                }
                if (qx6Var2 != null) {
                    e = e.a(qx6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            zjb zjbVar2 = this.h;
            if (b3 == 1 && (k37Var = e.r) != null && A(i5, k37Var)) {
                this.y0 = true;
                e();
                qx6 k = sx6Var.k(i5);
                qx6 qx6Var3 = sx6Var.i;
                if (qx6Var3 != k) {
                    while (qx6Var3 != null) {
                        qx6 qx6Var4 = qx6Var3.m;
                        if (qx6Var4 == k) {
                            break;
                        }
                        qx6Var3 = qx6Var4;
                    }
                }
                sx6Var.s(qx6Var3);
                if (this.b0.e != 4) {
                    C();
                    zjbVar2.j(2);
                }
            } else {
                n74 n74Var2 = this.u0;
                if (n74Var2 != null) {
                    n74Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && sx6Var.i != sx6Var.f()) {
                    qx6 qx6Var5 = sx6Var.i;
                    while (true) {
                        if (qx6Var5 != null) {
                            if (qx6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            qx6Var5 = qx6Var5.m;
                        } else {
                            qx6Var5 = sx6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        qx6Var = sx6Var.i;
                        if (qx6Var == qx6Var5) {
                            break;
                        }
                        sx6Var.a();
                    }
                    a7i.k(qx6Var);
                    E(message.what);
                    rx6 rx6Var = qx6Var.g;
                    k37 k37Var2 = rx6Var.a;
                    long j = rx6Var.b;
                    zjbVar = zjbVar2;
                    this.b0 = x(k37Var2, j, rx6Var.d, j, true, 0);
                } else {
                    zjbVar = zjbVar2;
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    log.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    yjb c = zjbVar.c(25, e);
                    Handler handler = zjbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    log.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (w73 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        ef9[] ef9VarArr;
        o84 o84Var;
        long j2;
        a7i.q(!z());
        qx6 d = this.K.d();
        mo6 mo6Var = d.o;
        int i = 0;
        while (true) {
            ef9VarArr = this.a;
            if (i >= ef9VarArr.length) {
                break;
            }
            if (!mo6Var.u(i)) {
                ef9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ef9VarArr.length) {
            if (mo6Var.u(i2) && !ef9VarArr[i2].i(d)) {
                o84Var = this;
                j2 = j;
                o84Var.h(d, i2, zArr[i2], j2);
            } else {
                o84Var = this;
                j2 = j;
            }
            i2++;
            this = o84Var;
            j = j2;
        }
    }

    public final void i0(p74 p74Var) {
        this.w0 = p74Var;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.getClass();
        p74Var.getClass();
        if (!sx6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sx6Var.q.size(); i++) {
                ((qx6) sx6Var.q.get(i)).i();
            }
            sx6Var.q = arrayList;
            sx6Var.m = null;
            sx6Var.p();
        }
    }

    public final long j(zye zyeVar, Object obj, long j) {
        wye wyeVar = this.w;
        int i = zyeVar.g(obj, wyeVar).c;
        yye yyeVar = this.s;
        zyeVar.n(i, yyeVar);
        if (yyeVar.e == -9223372036854775807L || !yyeVar.a() || !yyeVar.h) {
            return -9223372036854775807L;
        }
        return pjf.X(pjf.G(yyeVar.f) - yyeVar.e) - (j + wyeVar.e);
    }

    public final void j0(int i) {
        this.j0 = i;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.g = i;
        int w = sx6Var.w(zyeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        t(false);
    }

    public final Pair k(zye zyeVar) {
        long j = 0;
        if (zyeVar.p()) {
            return Pair.create(wk8.u, 0L);
        }
        int a = zyeVar.a(this.k0);
        Pair i = zyeVar.i(this.s, this.w, a, -9223372036854775807L);
        k37 u = this.K.u(this.b0, zyeVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            wye wyeVar = this.w;
            zyeVar.g(obj, wyeVar);
            if (u.c == wyeVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            n84 n84Var = this.Z;
            zjb zjbVar = this.h;
            if (n84Var != null && this.Y && !zjbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new w03(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            zjbVar.i(37);
            n84 n84Var2 = this.Z;
            if (n84Var2 != null) {
                W(n84Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(qx6 qx6Var, int i) {
        if (qx6Var == null) {
            return 0L;
        }
        if (qx6Var.e) {
            ef9[] ef9VarArr = this.a;
            if (ef9VarArr[i].i(qx6Var)) {
                oi0 d = ef9VarArr[i].d(qx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return qx6Var.p;
    }

    public final void l0(gz9 gz9Var) {
        this.W = gz9Var;
        c();
    }

    public final long m(long j) {
        qx6 qx6Var = this.K.l;
        if (qx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - qx6Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        zye zyeVar = this.b0.a;
        sx6 sx6Var = this.K;
        sx6Var.h = z;
        int w = sx6Var.w(zyeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        t(false);
    }

    public final void n(int i) {
        wk8 wk8Var = this.b0;
        A0(i, wk8Var.n, wk8Var.m, wk8Var.l);
    }

    public final void n0(fna fnaVar) {
        this.c0.a(1);
        x37 x37Var = this.L;
        int size = x37Var.c.size();
        if (fnaVar.c() != size) {
            fnaVar = fnaVar.a().b(0, size);
        }
        x37Var.k = fnaVar;
        u(x37Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        wk8 wk8Var = this.b0;
        if (wk8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && wk8Var.p) {
                wk8Var = wk8Var.i(false);
                this.b0 = wk8Var;
            }
            this.b0 = wk8Var.h(i);
        }
    }

    @Override
    public final void p(px6 px6Var) {
        this.h.c(8, px6Var).b();
    }

    public final void p0(jmf jmfVar) {
        ef9[] ef9VarArr;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            byte b = oi0Var.b;
            if (b == 2 || b == 4) {
                oi0Var.d(7, jmfVar);
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(7, jmfVar);
                }
            }
        }
    }

    public final void q(px6 px6Var) {
        sx6 sx6Var = this.K;
        qx6 qx6Var = sx6Var.l;
        if (qx6Var != null && qx6Var.a == px6Var) {
            sx6Var.r(this.q0);
            C();
            return;
        }
        qx6 qx6Var2 = sx6Var.m;
        if (qx6Var2 != null && qx6Var2.a == px6Var) {
            D();
        }
    }

    public final void q0(Object obj, bs2 bs2Var) {
        ef9[] ef9VarArr;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 2) {
                byte b = ef9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    oi0Var.d(1, obj);
                } else {
                    oi0 oi0Var2 = ef9Var.c;
                    oi0Var2.getClass();
                    oi0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (bs2Var != null) {
            bs2Var.e();
        }
    }

    @Override
    public final void r(bca bcaVar) {
        this.h.c(9, (px6) bcaVar).b();
    }

    public final void r0(float f) {
        ef9[] ef9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.a;
            if (oi0Var.b == 1) {
                oi0Var.d(2, Float.valueOf(f2));
                oi0 oi0Var2 = ef9Var.c;
                if (oi0Var2 != null) {
                    oi0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n74 n74Var = new n74(0, iOException, i);
        qx6 qx6Var = this.K.i;
        if (qx6Var != null) {
            n74Var = n74Var.a(qx6Var.g.a);
        }
        log.e("ExoPlayerImplInternal", "Playback error", n74Var);
        v0(false, false);
        this.b0 = this.b0.f(n74Var);
    }

    public final boolean s0() {
        wk8 wk8Var = this.b0;
        if (wk8Var.l && wk8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        k37 k37Var;
        long d;
        qx6 qx6Var = this.K.l;
        if (qx6Var == null) {
            k37Var = this.b0.b;
        } else {
            k37Var = qx6Var.g.a;
        }
        boolean equals = this.b0.k.equals(k37Var);
        if (!equals) {
            this.b0 = this.b0.c(k37Var);
        }
        wk8 wk8Var = this.b0;
        if (qx6Var == null) {
            d = wk8Var.s;
        } else {
            d = qx6Var.d();
        }
        wk8Var.q = d;
        wk8 wk8Var2 = this.b0;
        wk8Var2.r = m(wk8Var2.q);
        if ((!equals || z) && qx6Var != null && qx6Var.e) {
            y0(qx6Var.g.a, qx6Var.o);
        }
    }

    public final boolean t0(zye zyeVar, k37 k37Var) {
        if (!k37Var.c() && !zyeVar.p()) {
            int i = zyeVar.g(k37Var.a, this.w).c;
            yye yyeVar = this.s;
            zyeVar.n(i, yyeVar);
            if (yyeVar.a() && yyeVar.h && yyeVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.zye r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.u(zye, boolean):void");
    }

    public final void u0() {
        qx6 qx6Var = this.K.i;
        if (qx6Var != null) {
            mo6 mo6Var = qx6Var.o;
            int i = 0;
            while (true) {
                ef9[] ef9VarArr = this.a;
                if (i < ef9VarArr.length) {
                    if (mo6Var.u(i)) {
                        ef9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(px6 px6Var) {
        qx6 qx6Var;
        o84 o84Var;
        sx6 sx6Var = this.K;
        qx6 qx6Var2 = sx6Var.l;
        gd3 gd3Var = this.y;
        if (qx6Var2 != null && qx6Var2.a == px6Var) {
            qx6Var2.getClass();
            if (!qx6Var2.e) {
                float f = gd3Var.j().a;
                wk8 wk8Var = this.b0;
                qx6Var2.f(f, wk8Var.a, wk8Var.l);
            }
            y0(qx6Var2.g.a, qx6Var2.o);
            if (qx6Var2 == sx6Var.i) {
                Q(qx6Var2.g.b, true);
                a7i.q(!z());
                i(sx6Var.d().e(), new boolean[this.a.length]);
                a0(qx6Var2);
                wk8 wk8Var2 = this.b0;
                k37 k37Var = wk8Var2.b;
                long j = qx6Var2.g.b;
                o84Var = this;
                o84Var.b0 = x(k37Var, j, wk8Var2.c, j, false, 5);
            } else {
                o84Var = this;
            }
            o84Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < sx6Var.q.size()) {
                qx6Var = (qx6) sx6Var.q.get(i);
                if (qx6Var.a == px6Var) {
                    break;
                }
                i++;
            } else {
                qx6Var = null;
                break;
            }
        }
        if (qx6Var != null) {
            a7i.q(!qx6Var.e);
            float f2 = gd3Var.j().a;
            wk8 wk8Var3 = this.b0;
            qx6Var.f(f2, wk8Var3.a, wk8Var3.l);
            qx6 qx6Var3 = sx6Var.m;
            if (qx6Var3 != null && qx6Var3.a == px6Var) {
                D();
            }
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.l0) {
            z3 = false;
        } else {
            z3 = true;
        }
        O(z3, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        fd3 fd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = fd3Var.p;
        sl8 sl8Var = this.O;
        ed3 ed3Var = (ed3) concurrentHashMap.get(sl8Var);
        if (ed3Var != null) {
            int i = ed3Var.a - 1;
            ed3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(sl8Var);
                fd3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(xk8 xk8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(xk8Var);
        }
        float f2 = xk8Var.a;
        qx6 qx6Var = this.K.i;
        while (true) {
            i = 0;
            if (qx6Var == null) {
                break;
            }
            r84[] r84VarArr = (r84[]) qx6Var.o.d;
            int length = r84VarArr.length;
            while (i < length) {
                r84 r84Var = r84VarArr[i];
                if (r84Var != null) {
                    r84Var.q(f2);
                }
                i++;
            }
            qx6Var = qx6Var.m;
        }
        ef9[] ef9VarArr = this.a;
        int length2 = ef9VarArr.length;
        while (i < length2) {
            ef9 ef9Var = ef9VarArr[i];
            float f3 = xk8Var.a;
            ef9Var.a.E(f, f3);
            oi0 oi0Var = ef9Var.c;
            if (oi0Var != null) {
                oi0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ef9[] ef9VarArr;
        gd3 gd3Var = this.y;
        gd3Var.b = false;
        ff2 ff2Var = (ff2) gd3Var.c;
        if (ff2Var.c) {
            ff2Var.a(ff2Var.q());
            ff2Var.c = false;
        }
        for (ef9 ef9Var : this.a) {
            oi0 oi0Var = ef9Var.c;
            oi0 oi0Var2 = ef9Var.a;
            if (ef9.k(oi0Var2)) {
                ef9.b(oi0Var2);
            }
            if (oi0Var != null && oi0Var.n != 0) {
                ef9.b(oi0Var);
            }
        }
    }

    public final wk8 x(k37 k37Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        wd9 wd9Var;
        qx6 qx6Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && k37Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        P();
        wk8 wk8Var = this.b0;
        j8f j8fVar = wk8Var.h;
        mo6 mo6Var = wk8Var.i;
        List list = wk8Var.j;
        if (this.L.l) {
            qx6 qx6Var2 = this.K.i;
            if (qx6Var2 == null) {
                j8fVar = j8f.d;
                mo6Var = this.e;
            } else {
                j8fVar = qx6Var2.n;
                mo6Var = qx6Var2.o;
            }
            r84[] r84VarArr = (r84[]) mo6Var.d;
            ?? pr5Var = new pr5(4);
            boolean z6 = false;
            for (r84 r84Var : r84VarArr) {
                if (r84Var != null) {
                    ij7 ij7Var = r84Var.i(0).m;
                    if (ij7Var == null) {
                        pr5Var.c(new ij7(new gj7[0]));
                    } else {
                        pr5Var.c(ij7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                wd9Var = pr5Var.g();
            } else {
                mp4 mp4Var = vr5.b;
                wd9Var = wd9.e;
            }
            list = wd9Var;
            if (qx6Var2 != null) {
                rx6 rx6Var = qx6Var2.g;
                if (rx6Var.d != j2) {
                    qx6Var2.g = rx6Var.a(j2);
                }
            }
            ef9[] ef9VarArr = this.a;
            if (!z() && (qx6Var = this.K.i) != null) {
                mo6 mo6Var2 = qx6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ef9VarArr.length) {
                        if (mo6Var2.u(i2)) {
                            if (ef9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((df9[]) mo6Var2.c)[i2].a != 0) {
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
                if (z5 != this.n0) {
                    this.n0 = z5;
                    if (!z5 && this.b0.p) {
                        this.h.j(2);
                    }
                }
            }
        } else if (!k37Var.equals(wk8Var.b)) {
            j8fVar = j8f.d;
            mo6Var = this.e;
            mp4 mp4Var2 = vr5.b;
            list = wd9.e;
        }
        mo6 mo6Var3 = mo6Var;
        List list2 = list;
        j8f j8fVar2 = j8fVar;
        if (z) {
            l84 l84Var = this.c0;
            if (l84Var.d && l84Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a7i.f(z3);
            } else {
                l84Var.a = true;
                l84Var.d = true;
                l84Var.e = i;
            }
        }
        wk8 wk8Var2 = this.b0;
        return wk8Var2.d(k37Var, j, j2, j3, m(wk8Var2.q), j8fVar2, mo6Var3, list2);
    }

    public final void x0() {
        boolean z;
        qx6 qx6Var = this.K.l;
        if (!this.i0 && (qx6Var == null || !qx6Var.a.d())) {
            z = false;
        } else {
            z = true;
        }
        wk8 wk8Var = this.b0;
        if (z != wk8Var.g) {
            this.b0 = wk8Var.b(z);
        }
    }

    public final void y0(defpackage.k37 r9, defpackage.mo6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o84.y0(k37, mo6):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            sx6 sx6Var = this.K;
            if (sx6Var.i != sx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        x37 x37Var = this.L;
        x37Var.getClass();
        ArrayList arrayList = x37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        a7i.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((w37) arrayList.get(i3)).a.t((ww6) list.get(i3 - i));
        }
        u(x37Var.b(), false);
    }
}
