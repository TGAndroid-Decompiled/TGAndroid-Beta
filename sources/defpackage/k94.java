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
public final class k94 implements Handler.Callback, dz6, anc {
    public static final long x0 = nkc.i0(10000);
    public final ArrayList E;
    public final epb F;
    public final r84 G;
    public final hz6 H;
    public final o57 I;
    public final ke3 J;
    public final short K;
    public final zn8 L;
    public final boolean M;
    public final lc3 N;
    public final gpb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public r6a S;
    public t2a T;
    public boolean U;
    public boolean V;
    public j94 W;
    public int X;
    public en8 Y;
    public h94 Z;
    public final li9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final uf3 d;
    public boolean d0;
    public final jac e;
    public long e0;
    public final me3 f;
    public boolean f0;
    public int g0;
    public final gpb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public j94 m0;
    public final vtf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public m84 r0;
    public final i0c s;
    public long s0;
    public o84 t0;
    public long u0;
    public boolean v0;
    public final g0c w;
    public float w0;
    public final long x;
    public final ne3 y;

    public k94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, uf3 uf3Var, jac jacVar, me3 me3Var, sc3 sc3Var, int i, boolean z, lc3 lc3Var, r6a r6aVar, ke3 ke3Var, long j, boolean z2, Looper looper, epb epbVar, r84 r84Var, zn8 zn8Var, final anc ancVar, boolean z3) {
        o84 o84Var = o84.a;
        this.u0 = -9223372036854775807L;
        this.G = r84Var;
        this.d = uf3Var;
        this.e = jacVar;
        this.f = me3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = r6aVar;
        this.J = ke3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = epbVar;
        this.L = zn8Var;
        this.t0 = o84Var;
        this.N = lc3Var;
        this.w0 = 1.0f;
        this.T = t2a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = me3Var.m;
        f0c f0cVar = j0c.a;
        en8 k = en8.k(jacVar);
        this.Y = k;
        this.Z = new h94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        uf3Var.getClass();
        this.a = new li9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = zn8Var;
            ei0Var.h = epbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = uf3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = zn8Var;
                ei0Var3.h = epbVar;
                z4 = true;
            }
            this.a[i2] = new li9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new ne3(this, epbVar);
        this.E = new ArrayList();
        this.s = new i0c();
        this.w = new g0c();
        g5f.p(uf3Var.a == null);
        uf3Var.a = this;
        uf3Var.b = sc3Var;
        uf3Var.g = uf3Var.f;
        this.q0 = true;
        gpb a = epbVar.a(looper, null);
        this.O = a;
        this.H = new hz6(lc3Var, a, new lw3(this, (byte) 16), ei0VarArr.length);
        this.I = new o57(this, lc3Var, a, zn8Var, sc3Var);
        vtf vtfVar = new vtf((byte) 2);
        this.n = vtfVar;
        Looper p = vtfVar.p();
        this.r = p;
        gpb a2 = epbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new anc() {
            @Override
            public final void b(long j2, long j3, sr4 sr4Var, MediaFormat mediaFormat) {
                ancVar.b(j2, j3, sr4Var, mediaFormat);
                k94.this.b(j2, j3, sr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new d94(this)).b();
    }

    public static Pair S(j0c j0cVar, j94 j94Var, boolean z, int i, boolean z2, i0c i0cVar, g0c g0cVar) {
        j0c j0cVar2;
        int T;
        j0c j0cVar3 = j94Var.a;
        if (!j0cVar.p()) {
            if (j0cVar3.p()) {
                j0cVar2 = j0cVar;
            } else {
                j0cVar2 = j0cVar3;
            }
            try {
                Pair i2 = j0cVar2.i(i0cVar, g0cVar, j94Var.b, j94Var.c);
                if (!j0cVar.equals(j0cVar2)) {
                    if (j0cVar.b(i2.first) != -1) {
                        if (j0cVar2.g(i2.first, g0cVar).f && j0cVar2.m(g0cVar.c, i0cVar, 0L).m == j0cVar2.b(i2.first)) {
                            return j0cVar.i(i0cVar, g0cVar, j0cVar.g(i2.first, g0cVar).c, j94Var.c);
                        }
                    } else if (z && (T = T(i0cVar, g0cVar, i, z2, i2.first, j0cVar2, j0cVar)) != -1) {
                        return j0cVar.i(i0cVar, g0cVar, T, -9223372036854775807L);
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

    public static int T(i0c i0cVar, g0c g0cVar, int i, boolean z, Object obj, j0c j0cVar, j0c j0cVar2) {
        i0c i0cVar2 = i0cVar;
        j0c j0cVar3 = j0cVar;
        Object obj2 = j0cVar3.m(j0cVar3.g(obj, g0cVar).c, i0cVar, 0L).a;
        for (int i2 = 0; i2 < j0cVar2.o(); i2++) {
            if (j0cVar2.m(i2, i0cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = j0cVar3.b(obj);
        int h = j0cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            j0c j0cVar4 = j0cVar3;
            int d = j0cVar4.d(b, g0cVar, i0cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = j0cVar2.b(j0cVar4.l(d));
            i4++;
            j0cVar3 = j0cVar4;
            b = d;
            i0cVar2 = i0cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return j0cVar2.f(i3, g0cVar, false).c;
    }

    public static boolean y(fz6 fz6Var) {
        o0a[] o0aVarArr;
        long e;
        if (fz6Var != null) {
            try {
                fr6 fr6Var = fz6Var.a;
                if (!fz6Var.e) {
                    fr6Var.k();
                } else {
                    for (o0a o0aVar : fz6Var.c) {
                        if (o0aVar != null) {
                            o0aVar.f();
                        }
                    }
                }
                if (!fz6Var.e) {
                    e = 0;
                } else {
                    e = fr6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, b57 b57Var) {
        hz6 hz6Var = this.H;
        fz6 fz6Var = hz6Var.k[i];
        if (fz6Var != null && fz6Var.g.a.equals(b57Var)) {
            return this.a[i].h(hz6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        m94[] m94VarArr;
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
        en8 en8Var = this.Y;
        if (en8Var.l != z2 || en8Var.n != i2 || en8Var.m != i3) {
            this.Y = en8Var.e(i3, i2, z2);
            D0(false, false);
            hz6 hz6Var = this.H;
            for (fz6 fz6Var = hz6Var.i; fz6Var != null; fz6Var = fz6Var.m) {
                for (m94 m94Var : (m94[]) fz6Var.o.d) {
                    if (m94Var != null) {
                        m94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                en8 en8Var2 = this.Y;
                if (en8Var2.p) {
                    this.Y = en8Var2.i(false);
                }
                hz6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            gpb gpbVar = this.h;
            if (i4 == 3) {
                ne3 ne3Var = this.y;
                ne3Var.b = true;
                ((xg2) ne3Var.c).b();
                u0();
                gpbVar.h(2);
            } else if (i4 == 2) {
                gpbVar.h(2);
            }
        }
    }

    public final boolean B() {
        fz6 fz6Var = this.H.i;
        long j = fz6Var.g.e;
        if (fz6Var.e) {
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
        fz6 fz6Var = this.H.i;
        if (fz6Var != null) {
            if (fz6Var.e) {
                j = fz6Var.a.o();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!fz6Var.g()) {
                    this.H.s(fz6Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    en8 en8Var = this.Y;
                    this.Y = x(en8Var.b, j, en8Var.c, j, true, 5);
                }
            } else {
                ne3 ne3Var = this.y;
                boolean z = z();
                xg2 xg2Var = (xg2) ne3Var.c;
                ei0 ei0Var = (ei0) ne3Var.e;
                if (ei0Var != null && !ei0Var.n() && ((!z || ((ei0) ne3Var.e).n == 2) && (((ei0) ne3Var.e).o() || (!z && !((ei0) ne3Var.e).m())))) {
                    cs6 cs6Var = (cs6) ne3Var.f;
                    cs6Var.getClass();
                    long k = cs6Var.k();
                    if (ne3Var.a) {
                        if (k < xg2Var.k()) {
                            if (xg2Var.c) {
                                xg2Var.a(xg2Var.k());
                                xg2Var.c = false;
                            }
                        } else {
                            ne3Var.a = false;
                            if (ne3Var.b) {
                                xg2Var.b();
                            }
                        }
                    }
                    xg2Var.a(k);
                    fn8 j5 = cs6Var.j();
                    if (!j5.equals((fn8) xg2Var.e)) {
                        xg2Var.c(j5);
                        ((k94) ne3Var.d).h.c(16, j5).b();
                    }
                } else {
                    ne3Var.a = true;
                    if (ne3Var.b) {
                        xg2Var.b();
                    }
                }
                long k2 = ne3Var.k();
                this.n0 = k2;
                long j6 = k2 - fz6Var.p;
                long j7 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    en8 en8Var2 = this.Y;
                    en8Var2.a.b(en8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        odc.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        odc.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.l()) {
                    boolean z2 = !this.Z.d;
                    en8 en8Var3 = this.Y;
                    this.Y = x(en8Var3.b, j6, en8Var3.c, j6, z2, 6);
                } else {
                    en8 en8Var4 = this.Y;
                    en8Var4.s = j6;
                    en8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            en8 en8Var5 = this.Y;
            en8Var5.r = o(en8Var5.q);
            en8 en8Var6 = this.Y;
            if (en8Var6.l && en8Var6.e == 3 && t0(en8Var6.a, en8Var6.b)) {
                en8 en8Var7 = this.Y;
                float f2 = 1.0f;
                if (en8Var7.o.a == 1.0f) {
                    ke3 ke3Var = this.J;
                    long l = l(en8Var7.a, en8Var7.b.a, en8Var7.s);
                    long j8 = this.Y.r;
                    if (ke3Var.c != -9223372036854775807L) {
                        long j9 = l - j8;
                        if (ke3Var.m == -9223372036854775807L) {
                            ke3Var.m = j9;
                            ke3Var.n = 0L;
                        } else {
                            ke3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            ke3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) ke3Var.n) * 0.999f);
                        }
                        if (ke3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - ke3Var.l < 1000) {
                                f2 = ke3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        ke3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (ke3Var.n * 3) + ke3Var.m;
                        if (ke3Var.h > j10) {
                            float T = (float) nkc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, ke3Var.e, ke3Var.h - (((ke3Var.k - 1.0f) * T) + ((ke3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > j4) {
                                    j4 = j11;
                                }
                            }
                            ke3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = nkc.j(l - (Math.max(0.0f, ke3Var.k - 1.0f) / 1.0E-7f), ke3Var.h, j10);
                            ke3Var.h = j4;
                            long j12 = ke3Var.g;
                            if (j12 != -9223372036854775807L && j4 > j12) {
                                ke3Var.h = j12;
                                j4 = j12;
                            }
                        }
                        long j13 = l - j4;
                        if (Math.abs(j13) < ke3Var.a) {
                            ke3Var.k = 1.0f;
                        } else {
                            f2 = nkc.h((f * ((float) j13)) + 1.0f, ke3Var.j, ke3Var.i);
                            ke3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        fn8 fn8Var = new fn8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(fn8Var);
                        w(this.Y.o, this.y.j().a, false, false);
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
            fz6 fz6Var = this.H.l;
            if (!fz6Var.e) {
                e = 0;
            } else {
                e = fz6Var.a.e();
            }
            long o = o(e);
            fz6 fz6Var2 = this.H.i;
            if (t0(this.Y.a, fz6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            zn8 zn8Var = this.L;
            j0c j0cVar = this.Y.a;
            b57 b57Var = fz6Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.Y.l;
            zf6 zf6Var = new zf6(zn8Var, j0cVar, b57Var, o, f, this.d0, j);
            c = this.f.c(zf6Var);
            fz6 fz6Var3 = this.H.i;
            if (!c && fz6Var3.e && o < 500000 && this.x > 0) {
                fz6Var3.a.m(this.Y.s);
                c = this.f.c(zf6Var);
            }
        }
        this.f0 = c;
        if (c) {
            fz6 fz6Var4 = this.H.l;
            fz6Var4.getClass();
            qg6 qg6Var = new qg6();
            qg6Var.a = this.n0 - fz6Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            g5f.f(z);
            qg6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            g5f.f(z2);
            qg6Var.c = j2;
            rg6 rg6Var = new rg6(qg6Var);
            if (fz6Var4.m == null) {
                z3 = true;
            }
            g5f.p(z3);
            fz6Var4.a.s(rg6Var);
        }
        x0();
    }

    public final void C0(j0c j0cVar, b57 b57Var, j0c j0cVar2, b57 b57Var2, long j, boolean z) {
        Object obj;
        fn8 fn8Var;
        boolean t0 = t0(j0cVar, b57Var);
        Object obj2 = b57Var.a;
        if (!t0) {
            if (b57Var.c()) {
                fn8Var = fn8.d;
            } else {
                fn8Var = this.Y.o;
            }
            ne3 ne3Var = this.y;
            if (!ne3Var.j().equals(fn8Var)) {
                this.h.g(16);
                ne3Var.c(fn8Var);
                w(this.Y.o, fn8Var.a, false, false);
                return;
            }
            return;
        }
        g0c g0cVar = this.w;
        int i = j0cVar.g(obj2, g0cVar).c;
        i0c i0cVar = this.s;
        j0cVar.n(i, i0cVar);
        gy6 gy6Var = i0cVar.i;
        String str = nkc.a;
        ke3 ke3Var = this.J;
        ke3Var.getClass();
        ke3Var.c = nkc.T(gy6Var.a);
        ke3Var.f = nkc.T(gy6Var.b);
        ke3Var.g = nkc.T(gy6Var.c);
        float f = gy6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ke3Var.j = f;
        float f2 = gy6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ke3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ke3Var.c = -9223372036854775807L;
        }
        ke3Var.a();
        if (j != -9223372036854775807L) {
            ke3Var.d = l(j0cVar, obj2, j);
            ke3Var.a();
            return;
        }
        Object obj3 = i0cVar.a;
        if (!j0cVar2.p()) {
            obj = j0cVar2.m(j0cVar2.g(b57Var2.a, g0cVar).c, i0cVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        ke3Var.d = -9223372036854775807L;
        ke3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        hz6 hz6Var = this.H;
        hz6Var.p();
        fz6 fz6Var = hz6Var.m;
        if (fz6Var != null) {
            fr6 fr6Var = fz6Var.a;
            if ((!fz6Var.d || fz6Var.e) && !fr6Var.g()) {
                j0c j0cVar = this.Y.a;
                if (fz6Var.e) {
                    fr6Var.t();
                }
                for (le3 le3Var : this.f.o.values()) {
                    if (le3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!fz6Var.d) {
                    long j = fz6Var.g.b;
                    fz6Var.d = true;
                    fr6Var.p(this, j);
                    return;
                }
                qg6 qg6Var = new qg6();
                qg6Var.a = this.n0 - fz6Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                g5f.f(z);
                qg6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                g5f.f(z2);
                qg6Var.c = j2;
                rg6 rg6Var = new rg6(qg6Var);
                if (fz6Var.m != null) {
                    z3 = false;
                }
                g5f.p(z3);
                fr6Var.s(rg6Var);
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
        h94 h94Var = this.Z;
        en8 en8Var = this.Y;
        boolean z3 = h94Var.a;
        if (h94Var.b != en8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        h94Var.a = z4;
        h94Var.b = en8Var;
        if (z4) {
            if (!en8Var.a.p()) {
                en8 en8Var2 = this.Y;
                if (en8Var2.a.b(en8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                en8 en8Var3 = this.Y;
                g5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", en8Var3.b.a, en8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            h94 h94Var2 = this.Z;
            a94 a94Var = this.G.b;
            a94Var.j.e(new g04(a94Var, h94Var2, (byte) 9));
            this.Z = new h94(this.Y);
        }
    }

    public final void F(int i) {
        li9 li9Var = this.a[i];
        try {
            fz6 fz6Var = this.H.i;
            fz6Var.getClass();
            ei0 d = li9Var.d(fz6Var);
            d.getClass();
            o0a o0aVar = d.r;
            o0aVar.getClass();
            o0aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = li9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            jac jacVar = this.H.i.o;
            hod.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(sr4.c(((m94[]) jacVar.d)[i].n())), e);
            jac jacVar2 = new jac((ki9[]) ((ki9[]) jacVar.c).clone(), (m94[]) ((m94[]) jacVar.d).clone(), (lac) jacVar.e, (ay4) jacVar.f);
            ((ki9[]) jacVar2.c)[i] = null;
            ((m94[]) jacVar2.d)[i] = null;
            h(i);
            fz6 fz6Var2 = this.H.i;
            fz6Var2.a(jacVar2, this.Y.s, false, new boolean[fz6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new b94(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(g94 g94Var) {
        boolean z;
        j0c b;
        this.Z.a(1);
        int i = g94Var.a;
        int i2 = g94Var.b;
        int i3 = g94Var.c;
        nsa nsaVar = g94Var.d;
        o57 o57Var = this.I;
        ArrayList arrayList = o57Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        o57Var.k = nsaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((n57) arrayList.get(min)).d;
            nkc.S(i, i2, i3, arrayList);
            while (min <= max) {
                n57 n57Var = (n57) arrayList.get(min);
                n57Var.d = i4;
                i4 += n57Var.a.o.e.o();
                min++;
            }
            b = o57Var.b();
        } else {
            b = o57Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        me3 me3Var = this.f;
        ConcurrentHashMap concurrentHashMap = me3Var.o;
        long id = Thread.currentThread().getId();
        long j = me3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        g5f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        me3Var.p = id;
        zn8 zn8Var = this.L;
        le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
        if (le3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(zn8Var, obj);
        } else {
            le3Var.a++;
        }
        le3 le3Var2 = (le3) concurrentHashMap.get(zn8Var);
        le3Var2.getClass();
        Integer num = (Integer) me3Var.n.get(zn8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        le3Var2.c = i;
        le3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        en8 en8Var = this.Y;
        boolean z2 = en8Var.l;
        A0(this.Q.c(en8Var.e, z2), en8Var.n, en8Var.m, z2);
        o57 o57Var = this.I;
        ArrayList arrayList = o57Var.c;
        g5f.p(!o57Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            n57 n57Var = (n57) arrayList.get(i3);
            o57Var.e(n57Var);
            o57Var.h.add(n57Var);
        }
        o57Var.l = true;
        this.h.h(2);
    }

    public final void K(st2 st2Var) {
        qwa qwaVar;
        try {
            O(true, false, true, false);
            L();
            me3 me3Var = this.f;
            zn8 zn8Var = this.L;
            ConcurrentHashMap concurrentHashMap = me3Var.o;
            le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
            if (le3Var != null) {
                int i = le3Var.a - 1;
                le3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(zn8Var);
                    me3Var.d();
                }
            }
            if (me3Var.o.isEmpty()) {
                me3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            uf3 uf3Var = this.d;
            if (uf3Var.h != null) {
                g5f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(uf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (qwaVar = uf3Var.i) != null) {
                qwaVar.e();
                uf3Var.i = null;
            }
            uf3Var.a = null;
            uf3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            st2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            li9 li9Var = this.a[i];
            ei0 ei0Var2 = li9Var.a;
            boolean z2 = true;
            if (ei0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            ei0Var2.t();
            li9Var.e = false;
            ei0 ei0Var3 = li9Var.c;
            if (ei0Var3 != null) {
                if (ei0Var3.n != 0) {
                    z2 = false;
                }
                g5f.p(z2);
                ei0Var3.t();
                li9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, nsa nsaVar) {
        boolean z = true;
        this.Z.a(1);
        o57 o57Var = this.I;
        o57Var.getClass();
        if (i < 0 || i > i2 || i2 > o57Var.c.size()) {
            z = false;
        }
        g5f.f(z);
        o57Var.k = nsaVar;
        o57Var.f(i, i2);
        u(o57Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        fz6 fz6Var = this.H.i;
        if (fz6Var != null && fz6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        hz6 hz6Var;
        long j2;
        li9[] li9VarArr;
        m94[] m94VarArr;
        fz6 fz6Var = this.H.i;
        if (fz6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = fz6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((xg2) this.y.c).a(j3);
        for (li9 li9Var : this.a) {
            long j4 = this.n0;
            ei0 d = li9Var.d(fz6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (fz6 fz6Var2 = hz6Var.i; fz6Var2 != null; fz6Var2 = fz6Var2.m) {
            for (m94 m94Var : (m94[]) fz6Var2.o.d) {
                if (m94Var != null) {
                    m94Var.s();
                }
            }
        }
    }

    public final void R(j0c j0cVar, j0c j0cVar2) {
        if (j0cVar.p() && j0cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ku2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        li9[] li9VarArr;
        fz6 fz6Var;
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
        for (li9 li9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            ei0 ei0Var = li9Var.c;
            ei0 ei0Var2 = li9Var.a;
            if (li9.k(ei0Var2)) {
                j2 = ei0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ei0Var != null && ei0Var.n != 0) {
                j2 = Math.min(j2, ei0Var.g(j5, j6));
            }
            j3 = Math.min(j3, nkc.i0(j2));
        }
        if (this.Y.m()) {
            fz6 fz6Var2 = this.H.i;
            if (fz6Var2 != null) {
                fz6Var = fz6Var2.m;
            } else {
                fz6Var = null;
            }
            if (fz6Var != null) {
                if ((((float) nkc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) fz6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        b57 b57Var = this.H.i.g.a;
        long X = X(b57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            en8 en8Var = this.Y;
            this.Y = x(b57Var, X, en8Var.c, en8Var.d, z, 5);
        }
    }

    public final void W(defpackage.j94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.W(j94):void");
    }

    public final long X(b57 b57Var, long j, boolean z, boolean z2) {
        hz6 hz6Var;
        li9[] li9VarArr;
        boolean z3;
        li9[] li9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        fz6 fz6Var = this.H.i;
        fz6 fz6Var2 = fz6Var;
        while (fz6Var2 != null && !b57Var.equals(fz6Var2.g.a)) {
            fz6Var2 = fz6Var2.m;
        }
        if (z || fz6Var != fz6Var2 || (fz6Var2 != null && fz6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (fz6Var2 != null) {
                while (true) {
                    hz6Var = this.H;
                    if (hz6Var.i == fz6Var2) {
                        break;
                    }
                    hz6Var.a();
                }
                hz6Var.s(fz6Var2);
                fz6Var2.p = 1000000000000L;
                g5f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(fz6Var2);
            }
        }
        g();
        if (this.U) {
            for (li9 li9Var : this.a) {
                if (li9Var.j() && ((b = li9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        hz6 hz6Var2 = this.H;
        if (fz6Var2 != null) {
            hz6Var2.s(fz6Var2);
            if (!fz6Var2.e) {
                fz6Var2.g = fz6Var2.g.b(j, -9223372036854775807L);
            } else if (fz6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && fz6Var2.g.a.equals(this.Y.b)) {
                        long j2 = fz6Var2.p + j;
                        boolean z5 = true;
                        for (li9 li9Var2 : this.a) {
                            if (li9Var2.j()) {
                                ei0 d = li9Var2.d(fz6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            fr6 fr6Var = fz6Var2.a;
                            long j3 = this.Y.s;
                            r6a r6aVar = r6a.e;
                            if (fr6Var.i(j3, r6aVar) == fz6Var2.a.i(j, r6aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = fz6Var2.a.l(j);
                fz6Var2.a.m(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            hz6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(do8 do8Var) {
        do8Var.getClass();
        gpb gpbVar = this.h;
        if (do8Var.e == this.r) {
            synchronized (do8Var) {
            }
            try {
                do8Var.a.d(do8Var.c, do8Var.d);
                do8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                gpbVar.h(2);
                return;
            } catch (Throwable th) {
                do8Var.a(true);
                throw th;
            }
        }
        gpbVar.c(15, do8Var).b();
    }

    public final void Z(do8 do8Var) {
        Looper looper = do8Var.e;
        if (!looper.getThread().isAlive()) {
            hod.f("TAG", "Trying to send message on a dead thread.");
            do8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new fy3(this, do8Var));
    }

    @Override
    public final void a(ez6 ez6Var) {
        this.h.c(8, ez6Var).b();
    }

    public final void a0(fz6 fz6Var) {
        for (int i = 0; i < this.a.length; i++) {
            fz6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, sr4 sr4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.x00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.b0(x00, boolean):void");
    }

    public final void c(f94 f94Var, int i) {
        this.Z.a(1);
        o57 o57Var = this.I;
        if (i == -1) {
            i = o57Var.c.size();
        }
        u(o57Var.a(i, f94Var.a, f94Var.b), false);
    }

    public final void c0(int i) {
        li9[] li9VarArr;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        li9[] li9VarArr;
        t2a t2aVar;
        for (li9 li9Var : this.a) {
            if (this.U) {
                t2aVar = this.T;
            } else {
                t2aVar = null;
            }
            li9Var.a.d(18, t2aVar);
            ei0 ei0Var = li9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, t2aVar);
            }
        }
    }

    public final void d0(boolean z, st2 st2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (li9 li9Var : this.a) {
                    li9Var.n();
                }
            }
        }
        if (st2Var != null) {
            st2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (li9 li9Var : this.a) {
                if (li9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(d94 d94Var) {
        li9[] li9VarArr;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, d94Var);
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, d94Var);
                }
            }
        }
    }

    @Override
    public final void f(aga agaVar) {
        this.h.c(9, (ez6) agaVar).b();
    }

    public final void f0(f94 f94Var) {
        this.Z.a(1);
        int i = f94Var.c;
        nsa nsaVar = f94Var.b;
        ArrayList arrayList = f94Var.a;
        if (i != -1) {
            this.m0 = new j94(new io8(arrayList, nsaVar), f94Var.c, f94Var.d);
        }
        o57 o57Var = this.I;
        ArrayList arrayList2 = o57Var.c;
        o57Var.f(0, arrayList2.size());
        u(o57Var.a(arrayList2.size(), arrayList, nsaVar), false);
    }

    public final void g() {
        li9[] li9VarArr;
        boolean z;
        ei0 ei0Var;
        if (this.P && e()) {
            for (li9 li9Var : this.a) {
                int c = li9Var.c();
                ne3 ne3Var = this.y;
                if (li9Var.g()) {
                    byte b = li9Var.d;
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
                            ei0Var = li9Var.a;
                        } catch (RuntimeException e) {
                            hod.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = li9Var.c;
                        ei0Var.getClass();
                    }
                    li9Var.a(ei0Var, ne3Var);
                    try {
                        li9Var.l(z);
                    } catch (RuntimeException e2) {
                        hod.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    li9Var.d = b2;
                }
                this.l0 -= c - li9Var.c();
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
        li9[] li9VarArr = this.a;
        int c = li9VarArr[i].c();
        li9 li9Var = li9VarArr[i];
        ei0 ei0Var = li9Var.a;
        ne3 ne3Var = this.y;
        li9Var.a(ei0Var, ne3Var);
        ei0 ei0Var2 = li9Var.c;
        if (ei0Var2 != null) {
            byte b = li9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            li9Var.a(ei0Var2, ne3Var);
            li9Var.l(false);
            if (z) {
                ei0 ei0Var3 = li9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        li9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(fn8 fn8Var) {
        this.h.g(16);
        ne3 ne3Var = this.y;
        ne3Var.c(fn8Var);
        fn8 j = ne3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        gpb gpbVar;
        int i2;
        fz6 fz6Var;
        b57 b57Var;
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
                    W((j94) message.obj);
                    break;
                case 4:
                    h0((fn8) message.obj);
                    break;
                case 5:
                    this.S = (r6a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((st2) message.obj);
                    return true;
                case 8:
                    v((ez6) message.obj);
                    break;
                case 9:
                    r((ez6) message.obj);
                    break;
                case 10:
                    this.d.i((iac) message.obj);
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
                    d0(z3, (st2) message.obj);
                    break;
                case 14:
                    Y((do8) message.obj);
                    break;
                case 15:
                    Z((do8) message.obj);
                    break;
                case 16:
                    fn8 fn8Var = (fn8) message.obj;
                    w(fn8Var, fn8Var.a, true, false);
                    break;
                case 17:
                    f0((f94) message.obj);
                    break;
                case 18:
                    c((f94) message.obj, message.arg1);
                    break;
                case 19:
                    I((g94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (nsa) message.obj);
                    break;
                case 21:
                    n0((nsa) message.obj);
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
                    i0((o84) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (st2) pair.second);
                    break;
                case 31:
                    x00 x00Var = (x00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(x00Var, z6);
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
                    p0((anc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    j94 j94Var = this.W;
                    if (j94Var != null) {
                        W(j94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((t2a) message.obj);
                    break;
                case 39:
                    e0((d94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            m84 m84Var = new m84(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1004);
            hod.d("ExoPlayerImplInternal", "Playback error", m84Var);
            v0(true, false);
            this.Y = this.Y.f(m84Var);
        } catch (m84 e2) {
            e = e2;
            byte b = e.d;
            hz6 hz6Var = this.H;
            if (b == 1 && e.r == null) {
                li9 li9Var = this.a[e.f];
                fz6 fz6Var2 = hz6Var.i;
                while (true) {
                    if (fz6Var2 != null) {
                        if (li9Var.i(fz6Var2)) {
                            break;
                        }
                        fz6Var2 = fz6Var2.m;
                    } else {
                        fz6Var2 = hz6Var.d();
                        break;
                    }
                }
                if (fz6Var2 != null) {
                    e = e.a(fz6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            gpb gpbVar2 = this.h;
            if (b2 == 1 && (b57Var = e.r) != null && A(i5, b57Var)) {
                this.v0 = true;
                g();
                fz6 k = hz6Var.k(i5);
                fz6 fz6Var3 = hz6Var.i;
                if (fz6Var3 != k) {
                    while (fz6Var3 != null) {
                        fz6 fz6Var4 = fz6Var3.m;
                        if (fz6Var4 == k) {
                            break;
                        }
                        fz6Var3 = fz6Var4;
                    }
                }
                hz6Var.s(fz6Var3);
                if (this.Y.e != 4) {
                    C();
                    gpbVar2.h(2);
                }
            } else {
                m84 m84Var2 = this.r0;
                if (m84Var2 != null) {
                    m84Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && hz6Var.i != hz6Var.f()) {
                    fz6 fz6Var5 = hz6Var.i;
                    while (true) {
                        if (fz6Var5 != null) {
                            if (fz6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            fz6Var5 = fz6Var5.m;
                        } else {
                            fz6Var5 = hz6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        fz6Var = hz6Var.i;
                        if (fz6Var == fz6Var5) {
                            break;
                        }
                        hz6Var.a();
                    }
                    g5f.k(fz6Var);
                    E(message.what);
                    gz6 gz6Var = fz6Var.g;
                    b57 b57Var2 = gz6Var.a;
                    long j = gz6Var.b;
                    gpbVar = gpbVar2;
                    this.Y = x(b57Var2, j, gz6Var.d, j, true, 0);
                } else {
                    gpbVar = gpbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    hod.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    fpb c = gpbVar.c(25, e);
                    Handler handler = gpbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    hod.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (r58 e3) {
            boolean z7 = e3.a;
            byte b3 = e3.b;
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
                s(e3, i3);
            }
            i3 = i;
            s(e3, i3);
        } catch (r93 e4) {
            s(e4, e4.a);
        } catch (rt3 e5) {
            s(e5, e5.a);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.i():void");
    }

    public final void i0(o84 o84Var) {
        this.t0 = o84Var;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.getClass();
        o84Var.getClass();
        if (!hz6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < hz6Var.q.size(); i++) {
                ((fz6) hz6Var.q.get(i)).i();
            }
            hz6Var.q = arrayList;
            hz6Var.m = null;
            hz6Var.p();
        }
    }

    public final void j(fz6 fz6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        li9 li9Var = this.a[i];
        boolean j2 = li9Var.j();
        ei0 ei0Var = li9Var.a;
        if (!j2) {
            if (fz6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            jac jacVar = fz6Var.o;
            ki9 ki9Var = ((ki9[]) jacVar.c)[i];
            m94 m94Var = ((m94[]) jacVar.d)[i];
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
            o0a o0aVar = fz6Var.c[i];
            long j3 = fz6Var.p;
            b57 b57Var = fz6Var.g.a;
            ei0 ei0Var2 = li9Var.c;
            if (m94Var != null) {
                i2 = m94Var.length();
            } else {
                i2 = 0;
            }
            sr4[] sr4VarArr = new sr4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                m94Var.getClass();
                sr4VarArr[i3] = m94Var.i(i3);
            }
            byte b = li9Var.d;
            ne3 ne3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                li9Var.f = true;
                ei0Var2.getClass();
                if (ei0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                g5f.p(z6);
                ei0Var2.d = ki9Var;
                ei0Var2.H = b57Var;
                ei0Var2.n = (byte) 1;
                ei0Var2.r(z4, z2);
                ei0Var2.C(sr4VarArr, o0aVar, j, j3, b57Var);
                ei0Var2.D(j, z4, true);
                ne3Var.f(ei0Var2);
            } else {
                li9Var.e = true;
                if (ei0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                g5f.p(z5);
                ei0Var.d = ki9Var;
                ei0Var.H = b57Var;
                ei0Var.n = (byte) 1;
                ei0Var.r(z4, z2);
                ei0Var.C(sr4VarArr, o0aVar, j, j3, b57Var);
                ei0Var.D(j, z4, true);
                ne3Var.f(ei0Var);
            }
            e94 e94Var = new e94(this);
            ei0 d = li9Var.d(fz6Var);
            d.getClass();
            d.d(11, e94Var);
            if (z3 && z2) {
                li9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.g = i;
        int w = hz6Var.w(j0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        li9[] li9VarArr;
        k94 k94Var;
        long j2;
        g5f.p(!z());
        fz6 d = this.H.d();
        jac jacVar = d.o;
        int i = 0;
        while (true) {
            li9VarArr = this.a;
            if (i >= li9VarArr.length) {
                break;
            }
            if (!jacVar.q(i)) {
                li9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < li9VarArr.length) {
            if (jacVar.q(i2) && !li9VarArr[i2].i(d)) {
                k94Var = this;
                j2 = j;
                k94Var.j(d, i2, zArr[i2], j2);
            } else {
                k94Var = this;
                j2 = j;
            }
            i2++;
            this = k94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            j94 j94Var = this.W;
            gpb gpbVar = this.h;
            if (j94Var != null && this.V && !gpbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new t23(this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            gpbVar.g(37);
            j94 j94Var2 = this.W;
            if (j94Var2 != null) {
                W(j94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(j0c j0cVar, Object obj, long j) {
        g0c g0cVar = this.w;
        int i = j0cVar.g(obj, g0cVar).c;
        i0c i0cVar = this.s;
        j0cVar.n(i, i0cVar);
        if (i0cVar.e == -9223372036854775807L || !i0cVar.a() || !i0cVar.h) {
            return -9223372036854775807L;
        }
        return nkc.T(nkc.E(i0cVar.f) - i0cVar.e) - (j + g0cVar.e);
    }

    public final void l0(t2a t2aVar) {
        this.T = t2aVar;
        d();
    }

    public final Pair m(j0c j0cVar) {
        long j = 0;
        if (j0cVar.p()) {
            return Pair.create(en8.u, 0L);
        }
        int a = j0cVar.a(this.h0);
        Pair i = j0cVar.i(this.s, this.w, a, -9223372036854775807L);
        b57 u = this.H.u(this.Y, j0cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            g0c g0cVar = this.w;
            j0cVar.g(obj, g0cVar);
            if (u.c == g0cVar.e(u.b)) {
                ga gaVar = ga.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        j0c j0cVar = this.Y.a;
        hz6 hz6Var = this.H;
        hz6Var.h = z;
        int w = hz6Var.w(j0cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(fz6 fz6Var, int i) {
        if (fz6Var == null) {
            return 0L;
        }
        if (fz6Var.e) {
            li9[] li9VarArr = this.a;
            if (li9VarArr[i].i(fz6Var)) {
                ei0 d = li9VarArr[i].d(fz6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return fz6Var.p;
    }

    public final void n0(nsa nsaVar) {
        this.Z.a(1);
        o57 o57Var = this.I;
        int size = o57Var.c.size();
        if (nsaVar.c() != size) {
            nsaVar = nsaVar.a().b(0, size);
        }
        o57Var.k = nsaVar;
        u(o57Var.b(), false);
    }

    public final long o(long j) {
        fz6 fz6Var = this.H.l;
        if (fz6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - fz6Var.p));
    }

    public final void o0(int i) {
        en8 en8Var = this.Y;
        if (en8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && en8Var.p) {
                en8Var = en8Var.i(false);
                this.Y = en8Var;
            }
            this.Y = en8Var.h(i);
        }
    }

    public final void p(int i) {
        en8 en8Var = this.Y;
        A0(i, en8Var.n, en8Var.m, en8Var.l);
    }

    public final void p0(anc ancVar) {
        li9[] li9VarArr;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, ancVar);
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, ancVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, st2 st2Var) {
        li9[] li9VarArr;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 2) {
                byte b = li9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ei0Var.d(1, obj);
                } else {
                    ei0 ei0Var2 = li9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (st2Var != null) {
            st2Var.e();
        }
    }

    public final void r(ez6 ez6Var) {
        hz6 hz6Var = this.H;
        fz6 fz6Var = hz6Var.l;
        if (fz6Var != null && fz6Var.a == ez6Var) {
            hz6Var.r(this.n0);
            C();
            return;
        }
        fz6 fz6Var2 = hz6Var.m;
        if (fz6Var2 != null && fz6Var2.a == ez6Var) {
            D();
        }
    }

    public final void r0(float f) {
        li9[] li9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = li9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        m84 m84Var = new m84(0, iOException, i);
        fz6 fz6Var = this.H.i;
        if (fz6Var != null) {
            m84Var = m84Var.a(fz6Var.g.a);
        }
        hod.d("ExoPlayerImplInternal", "Playback error", m84Var);
        v0(false, false);
        this.Y = this.Y.f(m84Var);
    }

    public final boolean s0() {
        en8 en8Var = this.Y;
        if (en8Var.l && en8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        b57 b57Var;
        long d;
        fz6 fz6Var = this.H.l;
        if (fz6Var == null) {
            b57Var = this.Y.b;
        } else {
            b57Var = fz6Var.g.a;
        }
        boolean equals = this.Y.k.equals(b57Var);
        if (!equals) {
            this.Y = this.Y.c(b57Var);
        }
        en8 en8Var = this.Y;
        if (fz6Var == null) {
            d = en8Var.s;
        } else {
            d = fz6Var.d();
        }
        en8Var.q = d;
        en8 en8Var2 = this.Y;
        en8Var2.r = o(en8Var2.q);
        if ((!equals || z) && fz6Var != null && fz6Var.e) {
            y0(fz6Var.g.a, fz6Var.o);
        }
    }

    public final boolean t0(j0c j0cVar, b57 b57Var) {
        if (!b57Var.c() && !j0cVar.p()) {
            int i = j0cVar.g(b57Var.a, this.w).c;
            i0c i0cVar = this.s;
            j0cVar.n(i, i0cVar);
            if (i0cVar.a() && i0cVar.h && i0cVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.j0c r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.u(j0c, boolean):void");
    }

    public final void u0() {
        fz6 fz6Var = this.H.i;
        if (fz6Var != null) {
            jac jacVar = fz6Var.o;
            int i = 0;
            while (true) {
                li9[] li9VarArr = this.a;
                if (i < li9VarArr.length) {
                    if (jacVar.q(i)) {
                        li9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ez6 ez6Var) {
        fz6 fz6Var;
        k94 k94Var;
        hz6 hz6Var = this.H;
        fz6 fz6Var2 = hz6Var.l;
        ne3 ne3Var = this.y;
        if (fz6Var2 != null && fz6Var2.a == ez6Var) {
            fz6Var2.getClass();
            if (!fz6Var2.e) {
                float f = ne3Var.j().a;
                en8 en8Var = this.Y;
                fz6Var2.f(f, en8Var.a, en8Var.l);
            }
            y0(fz6Var2.g.a, fz6Var2.o);
            if (fz6Var2 == hz6Var.i) {
                Q(fz6Var2.g.b, true);
                g5f.p(!z());
                k(hz6Var.d().e(), new boolean[this.a.length]);
                a0(fz6Var2);
                en8 en8Var2 = this.Y;
                b57 b57Var = en8Var2.b;
                long j = fz6Var2.g.b;
                k94Var = this;
                k94Var.Y = x(b57Var, j, en8Var2.c, j, false, 5);
            } else {
                k94Var = this;
            }
            k94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < hz6Var.q.size()) {
                fz6Var = (fz6) hz6Var.q.get(i);
                if (fz6Var.a == ez6Var) {
                    break;
                }
                i++;
            } else {
                fz6Var = null;
                break;
            }
        }
        if (fz6Var != null) {
            g5f.p(!fz6Var.e);
            float f2 = ne3Var.j().a;
            en8 en8Var3 = this.Y;
            fz6Var.f(f2, en8Var3.a, en8Var3.l);
            fz6 fz6Var3 = hz6Var.m;
            if (fz6Var3 != null && fz6Var3.a == ez6Var) {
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
        me3 me3Var = this.f;
        ConcurrentHashMap concurrentHashMap = me3Var.o;
        zn8 zn8Var = this.L;
        le3 le3Var = (le3) concurrentHashMap.get(zn8Var);
        if (le3Var != null) {
            int i = le3Var.a - 1;
            le3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(zn8Var);
                me3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(fn8 fn8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(fn8Var);
        }
        float f2 = fn8Var.a;
        fz6 fz6Var = this.H.i;
        while (true) {
            i = 0;
            if (fz6Var == null) {
                break;
            }
            m94[] m94VarArr = (m94[]) fz6Var.o.d;
            int length = m94VarArr.length;
            while (i < length) {
                m94 m94Var = m94VarArr[i];
                if (m94Var != null) {
                    m94Var.q(f2);
                }
                i++;
            }
            fz6Var = fz6Var.m;
        }
        li9[] li9VarArr = this.a;
        int length2 = li9VarArr.length;
        while (i < length2) {
            li9 li9Var = li9VarArr[i];
            float f3 = fn8Var.a;
            li9Var.a.E(f, f3);
            ei0 ei0Var = li9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        li9[] li9VarArr;
        ne3 ne3Var = this.y;
        ne3Var.b = false;
        xg2 xg2Var = (xg2) ne3Var.c;
        if (xg2Var.c) {
            xg2Var.a(xg2Var.k());
            xg2Var.c = false;
        }
        for (li9 li9Var : this.a) {
            ei0 ei0Var = li9Var.c;
            ei0 ei0Var2 = li9Var.a;
            if (li9.k(ei0Var2)) {
                li9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                li9.b(ei0Var);
            }
        }
    }

    public final en8 x(b57 b57Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        dh9 dh9Var;
        fz6 fz6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && b57Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        en8 en8Var = this.Y;
        aac aacVar = en8Var.h;
        jac jacVar = en8Var.i;
        List list = en8Var.j;
        if (this.I.l) {
            fz6 fz6Var2 = this.H.i;
            if (fz6Var2 == null) {
                aacVar = aac.d;
                jacVar = this.e;
            } else {
                aacVar = fz6Var2.n;
                jacVar = fz6Var2.o;
            }
            m94[] m94VarArr = (m94[]) jacVar.d;
            ?? tt5Var = new tt5(4);
            boolean z6 = false;
            for (m94 m94Var : m94VarArr) {
                if (m94Var != null) {
                    kl7 kl7Var = m94Var.i(0).m;
                    if (kl7Var == null) {
                        tt5Var.c(new kl7(new il7[0]));
                    } else {
                        tt5Var.c(kl7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                dh9Var = tt5Var.f();
            } else {
                zt5 zt5Var = bu5.b;
                dh9Var = dh9.e;
            }
            list = dh9Var;
            if (fz6Var2 != null) {
                gz6 gz6Var = fz6Var2.g;
                if (gz6Var.d != j2) {
                    fz6Var2.g = gz6Var.a(j2);
                }
            }
            li9[] li9VarArr = this.a;
            if (!z() && (fz6Var = this.H.i) != null) {
                jac jacVar2 = fz6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < li9VarArr.length) {
                        if (jacVar2.q(i2)) {
                            if (li9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((ki9[]) jacVar2.c)[i2].a != 0) {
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
        } else if (!b57Var.equals(en8Var.b)) {
            aacVar = aac.d;
            jacVar = this.e;
            zt5 zt5Var2 = bu5.b;
            list = dh9.e;
        }
        jac jacVar3 = jacVar;
        List list2 = list;
        aac aacVar2 = aacVar;
        if (z) {
            h94 h94Var = this.Z;
            if (h94Var.d && h94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                g5f.f(z3);
            } else {
                h94Var.a = true;
                h94Var.d = true;
                h94Var.e = i;
            }
        }
        en8 en8Var2 = this.Y;
        return en8Var2.d(b57Var, j, j2, j3, o(en8Var2.q), aacVar2, jacVar3, list2);
    }

    public final void x0() {
        boolean z;
        fz6 fz6Var = this.H.l;
        if (!this.f0 && (fz6Var == null || !fz6Var.a.g())) {
            z = false;
        } else {
            z = true;
        }
        en8 en8Var = this.Y;
        if (z != en8Var.g) {
            this.Y = en8Var.b(z);
        }
    }

    public final void y0(defpackage.b57 r9, defpackage.jac r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k94.y0(b57, jac):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            hz6 hz6Var = this.H;
            if (hz6Var.i != hz6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        o57 o57Var = this.I;
        o57Var.getClass();
        ArrayList arrayList = o57Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        g5f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((n57) arrayList.get(i3)).a.t((my6) list.get(i3 - i));
        }
        u(o57Var.b(), false);
    }
}
