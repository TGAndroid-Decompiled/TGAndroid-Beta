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
public final class oa4 implements Handler.Callback, e07, kaf {
    public static final long A0 = t7f.n0(10000);
    public final ArrayList H;
    public final apb I;
    public final u94 J;
    public final i07 K;
    public final n67 L;
    public final te3 M;
    public final short N;
    public final uo8 O;
    public final boolean P;
    public final ic3 Q;
    public final cpb R;
    public final boolean S;
    public final y10 T;
    public boolean U;
    public g7a V;
    public j3a W;
    public boolean X;
    public boolean Y;
    public na4 Z;
    public final wi9[] a;
    public int a0;
    public final ui0[] b;
    public yn8 b0;
    public final boolean[] c;
    public la4 c0;
    public final gg3 d;
    public boolean d0;
    public final gxe e;
    public boolean e0;
    public final ve3 f;
    public boolean f0;
    public boolean g0;
    public final cpb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final iii n;
    public boolean n0;
    public int o0;
    public na4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final bne s;
    public int s0;
    public boolean t0;
    public n94 u0;
    public long v0;
    public final zme w;
    public p94 w0;
    public final long x;
    public long x0;
    public final we3 y;
    public boolean y0;
    public float z0;

    public oa4(Context context, ui0[] ui0VarArr, ui0[] ui0VarArr2, gg3 gg3Var, gxe gxeVar, ve3 ve3Var, tc3 tc3Var, int i, boolean z, ic3 ic3Var, g7a g7aVar, te3 te3Var, long j, boolean z2, Looper looper, apb apbVar, u94 u94Var, uo8 uo8Var, final kaf kafVar, boolean z3) {
        p94 p94Var = p94.a;
        this.x0 = -9223372036854775807L;
        this.J = u94Var;
        this.d = gg3Var;
        this.e = gxeVar;
        this.f = ve3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = g7aVar;
        this.M = te3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = apbVar;
        this.O = uo8Var;
        this.w0 = p94Var;
        this.Q = ic3Var;
        this.z0 = 1.0f;
        this.W = j3a.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = ve3Var.n;
        yme ymeVar = cne.a;
        yn8 k = yn8.k(gxeVar);
        this.b0 = k;
        this.c0 = new la4(k);
        this.b = new ui0[ui0VarArr.length];
        this.c = new boolean[ui0VarArr.length];
        gg3Var.getClass();
        this.a = new wi9[ui0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ui0VarArr.length; i2++) {
            ui0 ui0Var = ui0VarArr[i2];
            ui0Var.e = i2;
            ui0Var.f = uo8Var;
            ui0Var.h = apbVar;
            this.b[i2] = ui0Var;
            ui0 ui0Var2 = this.b[i2];
            synchronized (ui0Var2.a) {
                ui0Var2.M = gg3Var;
            }
            ui0 ui0Var3 = ui0VarArr2[i2];
            if (ui0Var3 != null) {
                ui0Var3.e = i2;
                ui0Var3.f = uo8Var;
                ui0Var3.h = apbVar;
                z4 = true;
            }
            this.a[i2] = new wi9(ui0VarArr[i2], ui0Var3, i2);
        }
        this.S = z4;
        this.y = new we3(this, apbVar);
        this.H = new ArrayList();
        this.s = new bne();
        this.w = new zme();
        evh.q(gg3Var.a == null);
        gg3Var.a = this;
        gg3Var.b = tc3Var;
        gg3Var.g = gg3Var.f;
        this.t0 = true;
        cpb a = apbVar.a(looper, null);
        this.R = a;
        this.K = new i07(ic3Var, a, new tu3(this, (byte) 17), ui0VarArr.length);
        this.L = new n67(this, ic3Var, a, uo8Var, tc3Var);
        iii iiiVar = new iii((byte) 3);
        this.n = iiiVar;
        Looper p = iiiVar.p();
        this.r = p;
        cpb a2 = apbVar.a(p, this);
        this.h = a2;
        this.T = new y10(context, p, this);
        a2.c(35, new kaf() {
            @Override
            public final void a(long j2, long j3, dt4 dt4Var, MediaFormat mediaFormat) {
                kafVar.a(j2, j3, dt4Var, mediaFormat);
                oa4.this.a(j2, j3, dt4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new ha4(this)).b();
    }

    public static Pair S(cne cneVar, na4 na4Var, boolean z, int i, boolean z2, bne bneVar, zme zmeVar) {
        cne cneVar2;
        int T;
        cne cneVar3 = na4Var.a;
        if (!cneVar.p()) {
            if (cneVar3.p()) {
                cneVar2 = cneVar;
            } else {
                cneVar2 = cneVar3;
            }
            try {
                Pair i2 = cneVar2.i(bneVar, zmeVar, na4Var.b, na4Var.c);
                if (!cneVar.equals(cneVar2)) {
                    if (cneVar.b(i2.first) != -1) {
                        if (cneVar2.g(i2.first, zmeVar).f && cneVar2.m(zmeVar.c, bneVar, 0L).m == cneVar2.b(i2.first)) {
                            return cneVar.i(bneVar, zmeVar, cneVar.g(i2.first, zmeVar).c, na4Var.c);
                        }
                    } else if (z && (T = T(bneVar, zmeVar, i, z2, i2.first, cneVar2, cneVar)) != -1) {
                        return cneVar.i(bneVar, zmeVar, T, -9223372036854775807L);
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

    public static int T(bne bneVar, zme zmeVar, int i, boolean z, Object obj, cne cneVar, cne cneVar2) {
        bne bneVar2 = bneVar;
        cne cneVar3 = cneVar;
        Object obj2 = cneVar3.m(cneVar3.g(obj, zmeVar).c, bneVar, 0L).a;
        for (int i2 = 0; i2 < cneVar2.o(); i2++) {
            if (cneVar2.m(i2, bneVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cneVar3.b(obj);
        int h = cneVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cne cneVar4 = cneVar3;
            int d = cneVar4.d(b, zmeVar, bneVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cneVar2.b(cneVar4.l(d));
            i4++;
            cneVar3 = cneVar4;
            b = d;
            bneVar2 = bneVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cneVar2.f(i3, zmeVar, false).c;
    }

    public static boolean y(g07 g07Var) {
        f1a[] f1aVarArr;
        long j;
        if (g07Var != null) {
            try {
                ds6 ds6Var = g07Var.a;
                if (!g07Var.e) {
                    ds6Var.l();
                } else {
                    for (f1a f1aVar : g07Var.c) {
                        if (f1aVar != null) {
                            f1aVar.e();
                        }
                    }
                }
                if (!g07Var.e) {
                    j = 0;
                } else {
                    j = ds6Var.j();
                }
                if (j != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a67 a67Var) {
        i07 i07Var = this.K;
        g07 g07Var = i07Var.k[i];
        if (g07Var != null && g07Var.g.a.equals(a67Var)) {
            return this.a[i].h(i07Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        ra4[] ra4VarArr;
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
        yn8 yn8Var = this.b0;
        if (yn8Var.l != z2 || yn8Var.n != i2 || yn8Var.m != i3) {
            this.b0 = yn8Var.e(i3, i2, z2);
            D0(false, false);
            i07 i07Var = this.K;
            for (g07 g07Var = i07Var.i; g07Var != null; g07Var = g07Var.m) {
                for (ra4 ra4Var : (ra4[]) g07Var.o.d) {
                    if (ra4Var != null) {
                        ra4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                yn8 yn8Var2 = this.b0;
                if (yn8Var2.p) {
                    this.b0 = yn8Var2.i(false);
                }
                i07Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            cpb cpbVar = this.h;
            if (i4 == 3) {
                we3 we3Var = this.y;
                we3Var.b = true;
                ((rg2) we3Var.c).b();
                u0();
                cpbVar.j(2);
            } else if (i4 == 2) {
                cpbVar.j(2);
            }
        }
    }

    public final boolean B() {
        g07 g07Var = this.K.i;
        long j = g07Var.g.e;
        if (g07Var.e) {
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
        g07 g07Var = this.K.i;
        if (g07Var != null) {
            if (g07Var.e) {
                j = g07Var.a.q();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!g07Var.g()) {
                    this.K.s(g07Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.b0.s) {
                    yn8 yn8Var = this.b0;
                    this.b0 = x(yn8Var.b, j, yn8Var.c, j, true, 5);
                }
            } else {
                we3 we3Var = this.y;
                boolean z = z();
                rg2 rg2Var = (rg2) we3Var.c;
                ui0 ui0Var = (ui0) we3Var.e;
                if (ui0Var != null && !ui0Var.l() && ((!z || ((ui0) we3Var.e).n == 2) && (((ui0) we3Var.e).m() || (!z && !((ui0) we3Var.e).k())))) {
                    ct6 ct6Var = (ct6) we3Var.f;
                    ct6Var.getClass();
                    long o = ct6Var.o();
                    if (we3Var.a) {
                        if (o < rg2Var.o()) {
                            if (rg2Var.c) {
                                rg2Var.a(rg2Var.o());
                                rg2Var.c = false;
                            }
                        } else {
                            we3Var.a = false;
                            if (we3Var.b) {
                                rg2Var.b();
                            }
                        }
                    }
                    rg2Var.a(o);
                    zn8 j4 = ct6Var.j();
                    if (!j4.equals((zn8) rg2Var.e)) {
                        rg2Var.c(j4);
                        ((oa4) we3Var.d).h.c(16, j4).b();
                    }
                } else {
                    we3Var.a = true;
                    if (we3Var.b) {
                        rg2Var.b();
                    }
                }
                long o2 = we3Var.o();
                this.q0 = o2;
                long j5 = o2 - g07Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    yn8 yn8Var2 = this.b0;
                    yn8Var2.a.b(yn8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        wte.g();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        wte.g();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    yn8 yn8Var3 = this.b0;
                    this.b0 = x(yn8Var3.b, j5, yn8Var3.c, j5, z2, 6);
                } else {
                    yn8 yn8Var4 = this.b0;
                    yn8Var4.s = j5;
                    yn8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            yn8 yn8Var5 = this.b0;
            yn8Var5.r = n(yn8Var5.q);
            yn8 yn8Var6 = this.b0;
            if (yn8Var6.l && yn8Var6.e == 3 && t0(yn8Var6.a, yn8Var6.b)) {
                yn8 yn8Var7 = this.b0;
                float f2 = 1.0f;
                if (yn8Var7.o.a == 1.0f) {
                    te3 te3Var = this.M;
                    long k2 = k(yn8Var7.a, yn8Var7.b.a, yn8Var7.s);
                    long j7 = this.b0.r;
                    if (te3Var.c != -9223372036854775807L) {
                        long j8 = k2 - j7;
                        if (te3Var.m == -9223372036854775807L) {
                            te3Var.m = j8;
                            te3Var.n = 0L;
                        } else {
                            te3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            te3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) te3Var.n) * 0.999f);
                        }
                        if (te3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - te3Var.l < 1000) {
                                f2 = te3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        te3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (te3Var.n * 3) + te3Var.m;
                        if (te3Var.h > j9) {
                            float X = (float) t7f.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, te3Var.e, te3Var.h - (((te3Var.k - 1.0f) * X) + ((te3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            te3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = t7f.k(k2 - (Math.max(0.0f, te3Var.k - 1.0f) / 1.0E-7f), te3Var.h, j9);
                            te3Var.h = k;
                            long j11 = te3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                te3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = k2 - k;
                        if (Math.abs(j12) < te3Var.a) {
                            te3Var.k = 1.0f;
                        } else {
                            f2 = t7f.i((f * ((float) j12)) + 1.0f, te3Var.j, te3Var.i);
                            te3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        zn8 zn8Var = new zn8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.c(zn8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long j;
        long j2;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.K.l)) {
            c = false;
        } else {
            g07 g07Var = this.K.l;
            if (!g07Var.e) {
                j = 0;
            } else {
                j = g07Var.a.j();
            }
            long n = n(j);
            g07 g07Var2 = this.K.i;
            if (t0(this.b0.a, g07Var.g.a)) {
                j2 = this.M.h;
            } else {
                j2 = -9223372036854775807L;
            }
            uo8 uo8Var = this.O;
            cne cneVar = this.b0.a;
            a67 a67Var = g07Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            ah6 ah6Var = new ah6(uo8Var, cneVar, a67Var, n, f, this.g0, j2);
            c = this.f.c(ah6Var);
            g07 g07Var3 = this.K.i;
            if (!c && g07Var3.e && n < 500000 && this.x > 0) {
                g07Var3.a.n(this.b0.s);
                c = this.f.c(ah6Var);
            }
        }
        this.i0 = c;
        if (c) {
            g07 g07Var4 = this.K.l;
            g07Var4.getClass();
            rh6 rh6Var = new rh6();
            rh6Var.a = this.q0 - g07Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            evh.f(z);
            rh6Var.b = f2;
            long j3 = this.h0;
            if (j3 < 0 && j3 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            evh.f(z2);
            rh6Var.c = j3;
            sh6 sh6Var = new sh6(rh6Var);
            if (g07Var4.m == null) {
                z3 = true;
            }
            evh.q(z3);
            g07Var4.a.t(sh6Var);
        }
        x0();
    }

    public final void C0(cne cneVar, a67 a67Var, cne cneVar2, a67 a67Var2, long j, boolean z) {
        Object obj;
        zn8 zn8Var;
        boolean t0 = t0(cneVar, a67Var);
        Object obj2 = a67Var.a;
        if (!t0) {
            if (a67Var.c()) {
                zn8Var = zn8.d;
            } else {
                zn8Var = this.b0.o;
            }
            we3 we3Var = this.y;
            if (!we3Var.j().equals(zn8Var)) {
                this.h.i(16);
                we3Var.c(zn8Var);
                w(this.b0.o, zn8Var.a, false, false);
                return;
            }
            return;
        }
        zme zmeVar = this.w;
        int i = cneVar.g(obj2, zmeVar).c;
        bne bneVar = this.s;
        cneVar.n(i, bneVar);
        hz6 hz6Var = bneVar.i;
        String str = t7f.a;
        te3 te3Var = this.M;
        te3Var.getClass();
        te3Var.c = t7f.X(hz6Var.a);
        te3Var.f = t7f.X(hz6Var.b);
        te3Var.g = t7f.X(hz6Var.c);
        float f = hz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        te3Var.j = f;
        float f2 = hz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        te3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            te3Var.c = -9223372036854775807L;
        }
        te3Var.a();
        if (j != -9223372036854775807L) {
            te3Var.d = k(cneVar, obj2, j);
            te3Var.a();
            return;
        }
        Object obj3 = bneVar.a;
        if (!cneVar2.p()) {
            obj = cneVar2.m(cneVar2.g(a67Var2.a, zmeVar).c, bneVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        te3Var.d = -9223372036854775807L;
        te3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        i07 i07Var = this.K;
        i07Var.p();
        g07 g07Var = i07Var.m;
        if (g07Var != null) {
            ds6 ds6Var = g07Var.a;
            if ((!g07Var.d || g07Var.e) && !ds6Var.f()) {
                cne cneVar = this.b0.a;
                if (g07Var.e) {
                    ds6Var.u();
                }
                for (ue3 ue3Var : this.f.p.values()) {
                    if (ue3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!g07Var.d) {
                    long j = g07Var.g.b;
                    g07Var.d = true;
                    ds6Var.r(this, j);
                    return;
                }
                rh6 rh6Var = new rh6();
                rh6Var.a = this.q0 - g07Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                evh.f(z);
                rh6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                evh.f(z2);
                rh6Var.c = j2;
                sh6 sh6Var = new sh6(rh6Var);
                if (g07Var.m != null) {
                    z3 = false;
                }
                evh.q(z3);
                ds6Var.t(sh6Var);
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
        la4 la4Var = this.c0;
        yn8 yn8Var = this.b0;
        boolean z3 = la4Var.a;
        if (la4Var.b != yn8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        la4Var.a = z4;
        la4Var.b = yn8Var;
        if (z4) {
            if (!yn8Var.a.p()) {
                yn8 yn8Var2 = this.b0;
                if (yn8Var2.a.b(yn8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                yn8 yn8Var3 = this.b0;
                evh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", yn8Var3.b.a, yn8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            la4 la4Var2 = this.c0;
            ea4 ea4Var = this.J.b;
            ea4Var.j.f(new b04(ea4Var, la4Var2, (byte) 10));
            this.c0 = new la4(this.b0);
        }
    }

    public final void F(int i) {
        wi9 wi9Var = this.a[i];
        try {
            g07 g07Var = this.K.i;
            g07Var.getClass();
            ui0 d = wi9Var.d(g07Var);
            d.getClass();
            f1a f1aVar = d.r;
            f1aVar.getClass();
            f1aVar.e();
        } catch (IOException | RuntimeException e) {
            byte b = wi9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            gxe gxeVar = this.K.i.o;
            cdg.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(dt4.d(((ra4[]) gxeVar.d)[i].n())), e);
            gxe gxeVar2 = new gxe((vi9[]) ((vi9[]) gxeVar.c).clone(), (ra4[]) ((ra4[]) gxeVar.d).clone(), (ixe) gxeVar.e, (sz4) gxeVar.f);
            ((vi9[]) gxeVar2.c)[i] = null;
            ((ra4[]) gxeVar2.d)[i] = null;
            g(i);
            g07 g07Var2 = this.K.i;
            g07Var2.a(gxeVar2, this.b0.s, false, new boolean[g07Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new fa4(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(ka4 ka4Var) {
        boolean z;
        cne b;
        this.c0.a(1);
        int i = ka4Var.a;
        int i2 = ka4Var.b;
        int i3 = ka4Var.c;
        esa esaVar = ka4Var.d;
        n67 n67Var = this.L;
        ArrayList arrayList = n67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        n67Var.k = esaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m67) arrayList.get(min)).d;
            t7f.W(i, i2, i3, arrayList);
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
        this.c0.a(1);
        O(false, false, false, true);
        ve3 ve3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ve3Var.p;
        long id = Thread.currentThread().getId();
        long j = ve3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        evh.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        ve3Var.q = id;
        uo8 uo8Var = this.O;
        ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
        if (ue3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(uo8Var, obj);
        } else {
            ue3Var.a++;
        }
        ue3 ue3Var2 = (ue3) concurrentHashMap.get(uo8Var);
        ue3Var2.getClass();
        Integer num = (Integer) ve3Var.o.get(uo8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = ve3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        ue3Var2.c = i;
        ue3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        yn8 yn8Var = this.b0;
        boolean z2 = yn8Var.l;
        A0(this.T.c(yn8Var.e, z2), yn8Var.n, yn8Var.m, z2);
        n67 n67Var = this.L;
        ArrayList arrayList = n67Var.c;
        evh.q(!n67Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m67 m67Var = (m67) arrayList.get(i3);
            n67Var.e(m67Var);
            n67Var.h.add(m67Var);
        }
        n67Var.l = true;
        this.h.j(2);
    }

    public final void K(qt2 qt2Var) {
        owa owaVar;
        try {
            O(true, false, true, false);
            L();
            ve3 ve3Var = this.f;
            uo8 uo8Var = this.O;
            ConcurrentHashMap concurrentHashMap = ve3Var.p;
            ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
            if (ue3Var != null) {
                int i = ue3Var.a - 1;
                ue3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(uo8Var);
                    ve3Var.d();
                }
            }
            if (ve3Var.p.isEmpty()) {
                ve3Var.q = -1L;
            }
            y10 y10Var = this.T;
            y10Var.c = null;
            y10Var.a();
            y10Var.b(0);
            gg3 gg3Var = this.d;
            if (gg3Var.h != null) {
                evh.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(gg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (owaVar = gg3Var.i) != null) {
                owaVar.e();
                gg3Var.i = null;
            }
            gg3Var.a = null;
            gg3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            qt2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ui0 ui0Var = this.b[i];
            synchronized (ui0Var.a) {
                ui0Var.M = null;
            }
            wi9 wi9Var = this.a[i];
            ui0 ui0Var2 = wi9Var.a;
            boolean z2 = true;
            if (ui0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            ui0Var2.t();
            wi9Var.e = false;
            ui0 ui0Var3 = wi9Var.c;
            if (ui0Var3 != null) {
                if (ui0Var3.n != 0) {
                    z2 = false;
                }
                evh.q(z2);
                ui0Var3.t();
                wi9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, esa esaVar) {
        boolean z = true;
        this.c0.a(1);
        n67 n67Var = this.L;
        n67Var.getClass();
        if (i < 0 || i > i2 || i2 > n67Var.c.size()) {
            z = false;
        }
        evh.f(z);
        n67Var.k = esaVar;
        n67Var.f(i, i2);
        u(n67Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        g07 g07Var = this.K.i;
        if (g07Var != null && g07Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void Q(long j, boolean z) {
        i07 i07Var;
        long j2;
        wi9[] wi9VarArr;
        ra4[] ra4VarArr;
        g07 g07Var = this.K.i;
        if (g07Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = g07Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((rg2) this.y.c).a(j3);
        for (wi9 wi9Var : this.a) {
            long j4 = this.q0;
            ui0 d = wi9Var.d(g07Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (g07 g07Var2 = i07Var.i; g07Var2 != null; g07Var2 = g07Var2.m) {
            for (ra4 ra4Var : (ra4[]) g07Var2.o.d) {
                if (ra4Var != null) {
                    ra4Var.s();
                }
            }
        }
    }

    public final void R(cne cneVar, cne cneVar2) {
        if (cneVar.p() && cneVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            du2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        wi9[] wi9VarArr;
        g07 g07Var;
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
        for (wi9 wi9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            ui0 ui0Var = wi9Var.c;
            ui0 ui0Var2 = wi9Var.a;
            if (wi9.k(ui0Var2)) {
                j2 = ui0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ui0Var != null && ui0Var.n != 0) {
                j2 = Math.min(j2, ui0Var.g(j5, j6));
            }
            j3 = Math.min(j3, t7f.n0(j2));
        }
        if (this.b0.m()) {
            g07 g07Var2 = this.K.i;
            if (g07Var2 != null) {
                g07Var = g07Var2.m;
            } else {
                g07Var = null;
            }
            if (g07Var != null) {
                if ((((float) t7f.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) g07Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        a67 a67Var = this.K.i.g.a;
        long X = X(a67Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            yn8 yn8Var = this.b0;
            this.b0 = x(a67Var, X, yn8Var.c, yn8Var.d, z, 5);
        }
    }

    public final void W(defpackage.na4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.W(na4):void");
    }

    public final long X(a67 a67Var, long j, boolean z, boolean z2) {
        i07 i07Var;
        wi9[] wi9VarArr;
        boolean z3;
        wi9[] wi9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        g07 g07Var = this.K.i;
        g07 g07Var2 = g07Var;
        while (g07Var2 != null && !a67Var.equals(g07Var2.g.a)) {
            g07Var2 = g07Var2.m;
        }
        if (z || g07Var != g07Var2 || (g07Var2 != null && g07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.x0 = -9223372036854775807L;
            if (g07Var2 != null) {
                while (true) {
                    i07Var = this.K;
                    if (i07Var.i == g07Var2) {
                        break;
                    }
                    i07Var.a();
                }
                i07Var.s(g07Var2);
                g07Var2.p = 1000000000000L;
                evh.q(!z());
                j(this.K.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
            }
        }
        f();
        if (this.X) {
            for (wi9 wi9Var : this.a) {
                if (wi9Var.j() && ((b = wi9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        i07 i07Var2 = this.K;
        if (g07Var2 != null) {
            i07Var2.s(g07Var2);
            if (!g07Var2.e) {
                g07Var2.g = g07Var2.g.b(j, -9223372036854775807L);
            } else if (g07Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && g07Var2.g.a.equals(this.b0.b)) {
                        long j2 = g07Var2.p + j;
                        boolean z5 = true;
                        for (wi9 wi9Var2 : this.a) {
                            if (wi9Var2.j()) {
                                ui0 d = wi9Var2.d(g07Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            ds6 ds6Var = g07Var2.a;
                            long j3 = this.b0.s;
                            g7a g7aVar = g7a.e;
                            if (ds6Var.k(j3, g7aVar) == g07Var2.a.k(j, g7aVar)) {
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
        this.h.j(2);
        return j;
    }

    public final void Y(yo8 yo8Var) {
        yo8Var.getClass();
        cpb cpbVar = this.h;
        if (yo8Var.e == this.r) {
            synchronized (yo8Var) {
            }
            try {
                yo8Var.a.d(yo8Var.c, yo8Var.d);
                yo8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                cpbVar.j(2);
                return;
            } catch (Throwable th) {
                yo8Var.a(true);
                throw th;
            }
        }
        cpbVar.c(15, yo8Var).b();
    }

    public final void Z(yo8 yo8Var) {
        Looper looper = yo8Var.e;
        if (!looper.getThread().isAlive()) {
            cdg.g("TAG", "Trying to send message on a dead thread.");
            yo8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new wy3(this, yo8Var));
    }

    @Override
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(g07 g07Var) {
        for (int i = 0; i < this.a.length; i++) {
            g07Var.h[i] = true;
        }
    }

    public final void b(ja4 ja4Var, int i) {
        this.c0.a(1);
        n67 n67Var = this.L;
        if (i == -1) {
            i = n67Var.c.size();
        }
        u(n67Var.a(i, ja4Var.a, ja4Var.b), false);
    }

    public final void b0(defpackage.n10 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.b0(n10, boolean):void");
    }

    public final void c() {
        wi9[] wi9VarArr;
        j3a j3aVar;
        for (wi9 wi9Var : this.a) {
            if (this.X) {
                j3aVar = this.W;
            } else {
                j3aVar = null;
            }
            wi9Var.a.d(18, j3aVar);
            ui0 ui0Var = wi9Var.c;
            if (ui0Var != null) {
                ui0Var.d(18, j3aVar);
            }
        }
    }

    public final void c0(int i) {
        wi9[] wi9VarArr;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            byte b = ui0Var.b;
            if (b == 1 || b == 2) {
                ui0Var.d(10, Integer.valueOf(i));
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override
    public final void d(f07 f07Var) {
        this.h.c(8, f07Var).b();
    }

    public final void d0(boolean z, qt2 qt2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (wi9 wi9Var : this.a) {
                    wi9Var.n();
                }
            }
        }
        if (qt2Var != null) {
            qt2Var.e();
        }
    }

    public final boolean e() {
        if (this.S) {
            for (wi9 wi9Var : this.a) {
                if (wi9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(ha4 ha4Var) {
        wi9[] wi9VarArr;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 4) {
                ui0Var.d(23, ha4Var);
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(23, ha4Var);
                }
            }
        }
    }

    public final void f() {
        wi9[] wi9VarArr;
        boolean z;
        ui0 ui0Var;
        if (this.S && e()) {
            for (wi9 wi9Var : this.a) {
                int c = wi9Var.c();
                we3 we3Var = this.y;
                if (wi9Var.g()) {
                    byte b = wi9Var.d;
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
                            ui0Var = wi9Var.a;
                        } catch (RuntimeException e) {
                            cdg.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ui0Var = wi9Var.c;
                        ui0Var.getClass();
                    }
                    wi9Var.a(ui0Var, we3Var);
                    try {
                        wi9Var.l(z);
                    } catch (RuntimeException e2) {
                        cdg.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    wi9Var.d = b2;
                }
                this.o0 -= c - wi9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void f0(ja4 ja4Var) {
        this.c0.a(1);
        int i = ja4Var.c;
        esa esaVar = ja4Var.b;
        ArrayList arrayList = ja4Var.a;
        if (i != -1) {
            this.p0 = new na4(new dp8(arrayList, esaVar), ja4Var.c, ja4Var.d);
        }
        n67 n67Var = this.L;
        ArrayList arrayList2 = n67Var.c;
        n67Var.f(0, arrayList2.size());
        u(n67Var.a(arrayList2.size(), arrayList, esaVar), false);
    }

    public final void g(int i) {
        wi9[] wi9VarArr = this.a;
        int c = wi9VarArr[i].c();
        wi9 wi9Var = wi9VarArr[i];
        ui0 ui0Var = wi9Var.a;
        we3 we3Var = this.y;
        wi9Var.a(ui0Var, we3Var);
        ui0 ui0Var2 = wi9Var.c;
        if (ui0Var2 != null) {
            byte b = wi9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            wi9Var.a(ui0Var2, we3Var);
            wi9Var.l(false);
            if (z) {
                ui0 ui0Var3 = wi9Var.a;
                ui0Var2.getClass();
                ui0Var2.d(17, ui0Var3);
            }
        }
        wi9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.h():void");
    }

    public final void h0(zn8 zn8Var) {
        this.h.i(16);
        we3 we3Var = this.y;
        we3Var.c(zn8Var);
        zn8 j = we3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        cpb cpbVar;
        int i;
        g07 g07Var;
        a67 a67Var;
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
                    h();
                    break;
                case 3:
                    W((na4) message.obj);
                    break;
                case 4:
                    h0((zn8) message.obj);
                    break;
                case 5:
                    this.V = (g7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((qt2) message.obj);
                    return true;
                case 8:
                    v((f07) message.obj);
                    break;
                case 9:
                    r((f07) message.obj);
                    break;
                case 10:
                    this.d.i((fxe) message.obj);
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
                    d0(z3, (qt2) message.obj);
                    break;
                case 14:
                    Y((yo8) message.obj);
                    break;
                case 15:
                    Z((yo8) message.obj);
                    break;
                case 16:
                    zn8 zn8Var = (zn8) message.obj;
                    w(zn8Var, zn8Var.a, true, false);
                    break;
                case 17:
                    f0((ja4) message.obj);
                    break;
                case 18:
                    b((ja4) message.obj, message.arg1);
                    break;
                case 19:
                    I((ka4) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (esa) message.obj);
                    break;
                case 21:
                    n0((esa) message.obj);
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
                    i0((p94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (qt2) pair.second);
                    break;
                case 31:
                    n10 n10Var = (n10) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(n10Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((kaf) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    na4 na4Var = this.Z;
                    if (na4Var != null) {
                        W(na4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((j3a) message.obj);
                    break;
                case 39:
                    e0((ha4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (c78 e) {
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
            n94 n94Var = new n94(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1004);
            cdg.e("ExoPlayerImplInternal", "Playback error", n94Var);
            v0(true, false);
            this.b0 = this.b0.f(n94Var);
        } catch (jj0 e3) {
            s(e3, 1002);
        } catch (k93 e4) {
            s(e4, e4.a);
        } catch (n94 e5) {
            e = e5;
            byte b2 = e.d;
            i07 i07Var = this.K;
            if (b2 == 1 && e.r == null) {
                wi9 wi9Var = this.a[e.f];
                g07 g07Var2 = i07Var.i;
                while (true) {
                    if (g07Var2 != null) {
                        if (wi9Var.i(g07Var2)) {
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
            byte b3 = e.d;
            cpb cpbVar2 = this.h;
            if (b3 == 1 && (a67Var = e.r) != null && A(i5, a67Var)) {
                this.y0 = true;
                f();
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
                if (this.b0.e != 4) {
                    C();
                    cpbVar2.j(2);
                }
            } else {
                n94 n94Var2 = this.u0;
                if (n94Var2 != null) {
                    n94Var2.addSuppressed(e);
                    e = this.u0;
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
                    evh.k(g07Var);
                    E(message.what);
                    h07 h07Var = g07Var.g;
                    a67 a67Var2 = h07Var.a;
                    long j = h07Var.b;
                    cpbVar = cpbVar2;
                    this.b0 = x(a67Var2, j, h07Var.d, j, true, 0);
                } else {
                    cpbVar = cpbVar2;
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    cdg.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    bpb c = cpbVar.c(25, e);
                    Handler handler = cpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    cdg.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (xu3 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(g07 g07Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        wi9 wi9Var = this.a[i];
        boolean j2 = wi9Var.j();
        ui0 ui0Var = wi9Var.a;
        if (!j2) {
            if (g07Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            gxe gxeVar = g07Var.o;
            vi9 vi9Var = ((vi9[]) gxeVar.c)[i];
            ra4 ra4Var = ((ra4[]) gxeVar.d)[i];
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
            f1a f1aVar = g07Var.c[i];
            long j3 = g07Var.p;
            a67 a67Var = g07Var.g.a;
            ui0 ui0Var2 = wi9Var.c;
            if (ra4Var != null) {
                i2 = ra4Var.length();
            } else {
                i2 = 0;
            }
            dt4[] dt4VarArr = new dt4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                ra4Var.getClass();
                dt4VarArr[i3] = ra4Var.i(i3);
            }
            byte b = wi9Var.d;
            we3 we3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                wi9Var.f = true;
                ui0Var2.getClass();
                if (ui0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                evh.q(z6);
                ui0Var2.d = vi9Var;
                ui0Var2.K = a67Var;
                ui0Var2.n = (byte) 1;
                ui0Var2.q(z4, z2);
                ui0Var2.C(dt4VarArr, f1aVar, j, j3, a67Var);
                ui0Var2.D(j, z4, true);
                we3Var.f(ui0Var2);
            } else {
                wi9Var.e = true;
                if (ui0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                evh.q(z5);
                ui0Var.d = vi9Var;
                ui0Var.K = a67Var;
                ui0Var.n = (byte) 1;
                ui0Var.q(z4, z2);
                ui0Var.C(dt4VarArr, f1aVar, j, j3, a67Var);
                ui0Var.D(j, z4, true);
                we3Var.f(ui0Var);
            }
            ia4 ia4Var = new ia4(this);
            ui0 d = wi9Var.d(g07Var);
            d.getClass();
            d.d(11, ia4Var);
            if (z3 && z2) {
                wi9Var.p();
            }
        }
    }

    public final void i0(p94 p94Var) {
        this.w0 = p94Var;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.getClass();
        p94Var.getClass();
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

    public final void j(long j, boolean[] zArr) {
        wi9[] wi9VarArr;
        oa4 oa4Var;
        long j2;
        evh.q(!z());
        g07 d = this.K.d();
        gxe gxeVar = d.o;
        int i = 0;
        while (true) {
            wi9VarArr = this.a;
            if (i >= wi9VarArr.length) {
                break;
            }
            if (!gxeVar.r(i)) {
                wi9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < wi9VarArr.length) {
            if (gxeVar.r(i2) && !wi9VarArr[i2].i(d)) {
                oa4Var = this;
                j2 = j;
                oa4Var.i(d, i2, zArr[i2], j2);
            } else {
                oa4Var = this;
                j2 = j;
            }
            i2++;
            this = oa4Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.j0 = i;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.g = i;
        int w = i07Var.w(cneVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(cne cneVar, Object obj, long j) {
        zme zmeVar = this.w;
        int i = cneVar.g(obj, zmeVar).c;
        bne bneVar = this.s;
        cneVar.n(i, bneVar);
        if (bneVar.e == -9223372036854775807L || !bneVar.a() || !bneVar.h) {
            return -9223372036854775807L;
        }
        return t7f.X(t7f.G(bneVar.f) - bneVar.e) - (j + zmeVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            na4 na4Var = this.Z;
            cpb cpbVar = this.h;
            if (na4Var != null && this.Y && !cpbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new k23(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            cpbVar.i(37);
            na4 na4Var2 = this.Z;
            if (na4Var2 != null) {
                W(na4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final Pair l(cne cneVar) {
        long j = 0;
        if (cneVar.p()) {
            return Pair.create(yn8.u, 0L);
        }
        int a = cneVar.a(this.k0);
        Pair i = cneVar.i(this.s, this.w, a, -9223372036854775807L);
        a67 u = this.K.u(this.b0, cneVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zme zmeVar = this.w;
            cneVar.g(obj, zmeVar);
            if (u.c == zmeVar.e(u.b)) {
                fa faVar = fa.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(j3a j3aVar) {
        this.W = j3aVar;
        c();
    }

    public final long m(g07 g07Var, int i) {
        if (g07Var == null) {
            return 0L;
        }
        if (g07Var.e) {
            wi9[] wi9VarArr = this.a;
            if (wi9VarArr[i].i(g07Var)) {
                ui0 d = wi9VarArr[i].d(g07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return g07Var.p;
    }

    public final void m0(boolean z) {
        this.k0 = z;
        cne cneVar = this.b0.a;
        i07 i07Var = this.K;
        i07Var.h = z;
        int w = i07Var.w(cneVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        g07 g07Var = this.K.l;
        if (g07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - g07Var.p));
    }

    public final void n0(esa esaVar) {
        this.c0.a(1);
        n67 n67Var = this.L;
        int size = n67Var.c.size();
        if (esaVar.c() != size) {
            esaVar = esaVar.a().b(0, size);
        }
        n67Var.k = esaVar;
        u(n67Var.b(), false);
    }

    public final void o(int i) {
        yn8 yn8Var = this.b0;
        A0(i, yn8Var.n, yn8Var.m, yn8Var.l);
    }

    public final void o0(int i) {
        yn8 yn8Var = this.b0;
        if (yn8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && yn8Var.p) {
                yn8Var = yn8Var.i(false);
                this.b0 = yn8Var;
            }
            this.b0 = yn8Var.h(i);
        }
    }

    @Override
    public final void p(oga ogaVar) {
        this.h.c(9, (f07) ogaVar).b();
    }

    public final void p0(kaf kafVar) {
        wi9[] wi9VarArr;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            byte b = ui0Var.b;
            if (b == 2 || b == 4) {
                ui0Var.d(7, kafVar);
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(7, kafVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.z0);
    }

    public final void q0(Object obj, qt2 qt2Var) {
        wi9[] wi9VarArr;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 2) {
                byte b = wi9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ui0Var.d(1, obj);
                } else {
                    ui0 ui0Var2 = wi9Var.c;
                    ui0Var2.getClass();
                    ui0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (qt2Var != null) {
            qt2Var.e();
        }
    }

    public final void r(f07 f07Var) {
        i07 i07Var = this.K;
        g07 g07Var = i07Var.l;
        if (g07Var != null && g07Var.a == f07Var) {
            i07Var.r(this.q0);
            C();
            return;
        }
        g07 g07Var2 = i07Var.m;
        if (g07Var2 != null && g07Var2.a == f07Var) {
            D();
        }
    }

    public final void r0(float f) {
        wi9[] wi9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.a;
            if (ui0Var.b == 1) {
                ui0Var.d(2, Float.valueOf(f2));
                ui0 ui0Var2 = wi9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n94 n94Var = new n94(0, iOException, i);
        g07 g07Var = this.K.i;
        if (g07Var != null) {
            n94Var = n94Var.a(g07Var.g.a);
        }
        cdg.e("ExoPlayerImplInternal", "Playback error", n94Var);
        v0(false, false);
        this.b0 = this.b0.f(n94Var);
    }

    public final boolean s0() {
        yn8 yn8Var = this.b0;
        if (yn8Var.l && yn8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        a67 a67Var;
        long d;
        g07 g07Var = this.K.l;
        if (g07Var == null) {
            a67Var = this.b0.b;
        } else {
            a67Var = g07Var.g.a;
        }
        boolean equals = this.b0.k.equals(a67Var);
        if (!equals) {
            this.b0 = this.b0.c(a67Var);
        }
        yn8 yn8Var = this.b0;
        if (g07Var == null) {
            d = yn8Var.s;
        } else {
            d = g07Var.d();
        }
        yn8Var.q = d;
        yn8 yn8Var2 = this.b0;
        yn8Var2.r = n(yn8Var2.q);
        if ((!equals || z) && g07Var != null && g07Var.e) {
            y0(g07Var.g.a, g07Var.o);
        }
    }

    public final boolean t0(cne cneVar, a67 a67Var) {
        if (!a67Var.c() && !cneVar.p()) {
            int i = cneVar.g(a67Var.a, this.w).c;
            bne bneVar = this.s;
            cneVar.n(i, bneVar);
            if (bneVar.a() && bneVar.h && bneVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.cne r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.u(cne, boolean):void");
    }

    public final void u0() {
        g07 g07Var = this.K.i;
        if (g07Var != null) {
            gxe gxeVar = g07Var.o;
            int i = 0;
            while (true) {
                wi9[] wi9VarArr = this.a;
                if (i < wi9VarArr.length) {
                    if (gxeVar.r(i)) {
                        wi9VarArr[i].p();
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
        oa4 oa4Var;
        i07 i07Var = this.K;
        g07 g07Var2 = i07Var.l;
        we3 we3Var = this.y;
        if (g07Var2 != null && g07Var2.a == f07Var) {
            g07Var2.getClass();
            if (!g07Var2.e) {
                float f = we3Var.j().a;
                yn8 yn8Var = this.b0;
                g07Var2.f(f, yn8Var.a, yn8Var.l);
            }
            y0(g07Var2.g.a, g07Var2.o);
            if (g07Var2 == i07Var.i) {
                Q(g07Var2.g.b, true);
                evh.q(!z());
                j(i07Var.d().e(), new boolean[this.a.length]);
                a0(g07Var2);
                yn8 yn8Var2 = this.b0;
                a67 a67Var = yn8Var2.b;
                long j = g07Var2.g.b;
                oa4Var = this;
                oa4Var.b0 = x(a67Var, j, yn8Var2.c, j, false, 5);
            } else {
                oa4Var = this;
            }
            oa4Var.C();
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
            evh.q(!g07Var.e);
            float f2 = we3Var.j().a;
            yn8 yn8Var3 = this.b0;
            g07Var.f(f2, yn8Var3.a, yn8Var3.l);
            g07 g07Var3 = i07Var.m;
            if (g07Var3 != null && g07Var3.a == f07Var) {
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
        ve3 ve3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ve3Var.p;
        uo8 uo8Var = this.O;
        ue3 ue3Var = (ue3) concurrentHashMap.get(uo8Var);
        if (ue3Var != null) {
            int i = ue3Var.a - 1;
            ue3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(uo8Var);
                ve3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(zn8 zn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(zn8Var);
        }
        float f2 = zn8Var.a;
        g07 g07Var = this.K.i;
        while (true) {
            i = 0;
            if (g07Var == null) {
                break;
            }
            ra4[] ra4VarArr = (ra4[]) g07Var.o.d;
            int length = ra4VarArr.length;
            while (i < length) {
                ra4 ra4Var = ra4VarArr[i];
                if (ra4Var != null) {
                    ra4Var.q(f2);
                }
                i++;
            }
            g07Var = g07Var.m;
        }
        wi9[] wi9VarArr = this.a;
        int length2 = wi9VarArr.length;
        while (i < length2) {
            wi9 wi9Var = wi9VarArr[i];
            float f3 = zn8Var.a;
            wi9Var.a.E(f, f3);
            ui0 ui0Var = wi9Var.c;
            if (ui0Var != null) {
                ui0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        wi9[] wi9VarArr;
        we3 we3Var = this.y;
        we3Var.b = false;
        rg2 rg2Var = (rg2) we3Var.c;
        if (rg2Var.c) {
            rg2Var.a(rg2Var.o());
            rg2Var.c = false;
        }
        for (wi9 wi9Var : this.a) {
            ui0 ui0Var = wi9Var.c;
            ui0 ui0Var2 = wi9Var.a;
            if (wi9.k(ui0Var2)) {
                wi9.b(ui0Var2);
            }
            if (ui0Var != null && ui0Var.n != 0) {
                wi9.b(ui0Var);
            }
        }
    }

    public final yn8 x(a67 a67Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        oh9 oh9Var;
        g07 g07Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && a67Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        P();
        yn8 yn8Var = this.b0;
        xwe xweVar = yn8Var.h;
        gxe gxeVar = yn8Var.i;
        List list = yn8Var.j;
        if (this.L.l) {
            g07 g07Var2 = this.K.i;
            if (g07Var2 == null) {
                xweVar = xwe.d;
                gxeVar = this.e;
            } else {
                xweVar = g07Var2.n;
                gxeVar = g07Var2.o;
            }
            ra4[] ra4VarArr = (ra4[]) gxeVar.d;
            ?? wu5Var = new wu5(4);
            boolean z6 = false;
            for (ra4 ra4Var : ra4VarArr) {
                if (ra4Var != null) {
                    jm7 jm7Var = ra4Var.i(0).m;
                    if (jm7Var == null) {
                        wu5Var.c(new jm7(new hm7[0]));
                    } else {
                        wu5Var.c(jm7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                oh9Var = wu5Var.g();
            } else {
                xr4 xr4Var = dv5.b;
                oh9Var = oh9.e;
            }
            list = oh9Var;
            if (g07Var2 != null) {
                h07 h07Var = g07Var2.g;
                if (h07Var.d != j2) {
                    g07Var2.g = h07Var.a(j2);
                }
            }
            wi9[] wi9VarArr = this.a;
            if (!z() && (g07Var = this.K.i) != null) {
                gxe gxeVar2 = g07Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < wi9VarArr.length) {
                        if (gxeVar2.r(i2)) {
                            if (wi9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((vi9[]) gxeVar2.c)[i2].a != 0) {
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
        } else if (!a67Var.equals(yn8Var.b)) {
            xweVar = xwe.d;
            gxeVar = this.e;
            xr4 xr4Var2 = dv5.b;
            list = oh9.e;
        }
        gxe gxeVar3 = gxeVar;
        List list2 = list;
        xwe xweVar2 = xweVar;
        if (z) {
            la4 la4Var = this.c0;
            if (la4Var.d && la4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                evh.f(z3);
            } else {
                la4Var.a = true;
                la4Var.d = true;
                la4Var.e = i;
            }
        }
        yn8 yn8Var2 = this.b0;
        return yn8Var2.d(a67Var, j, j2, j3, n(yn8Var2.q), xweVar2, gxeVar3, list2);
    }

    public final void x0() {
        boolean z;
        g07 g07Var = this.K.l;
        if (!this.i0 && (g07Var == null || !g07Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        yn8 yn8Var = this.b0;
        if (z != yn8Var.g) {
            this.b0 = yn8Var.b(z);
        }
    }

    public final void y0(defpackage.a67 r9, defpackage.gxe r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa4.y0(a67, gxe):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            i07 i07Var = this.K;
            if (i07Var.i != i07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        n67 n67Var = this.L;
        n67Var.getClass();
        ArrayList arrayList = n67Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        evh.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((m67) arrayList.get(i3)).a.t((nz6) list.get(i3 - i));
        }
        u(n67Var.b(), false);
    }
}
