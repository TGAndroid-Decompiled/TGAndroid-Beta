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
public final class i84 implements Handler.Callback, ax6, tjc {
    public static final long x0 = ghc.i0(10000);
    public final ArrayList E;
    public final ulb F;
    public final p74 G;
    public final ex6 H;
    public final l37 I;
    public final id3 J;
    public final short K;
    public final uk8 L;
    public final boolean M;
    public final kb3 N;
    public final wlb O;
    public final boolean P;
    public final n00 Q;
    public boolean R;
    public r3a S;
    public vz9 T;
    public boolean U;
    public boolean V;
    public h84 W;
    public int X;
    public zj8 Y;
    public f84 Z;
    public final hf9[] a;
    public boolean a0;
    public final fh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final se3 d;
    public boolean d0;
    public final d7c e;
    public long e0;
    public final kd3 f;
    public boolean f0;
    public int g0;
    public final wlb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public h84 m0;
    public final mqf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public k74 r0;
    public final ywb s;
    public long s0;
    public m74 t0;
    public long u0;
    public boolean v0;
    public final wwb w;
    public float w0;
    public final long x;
    public final ld3 y;

    public i84(Context context, fh0[] fh0VarArr, fh0[] fh0VarArr2, se3 se3Var, d7c d7cVar, kd3 kd3Var, rb3 rb3Var, int i, boolean z, kb3 kb3Var, r3a r3aVar, id3 id3Var, long j, boolean z2, Looper looper, ulb ulbVar, p74 p74Var, uk8 uk8Var, final tjc tjcVar, boolean z3) {
        m74 m74Var = m74.a;
        this.u0 = -9223372036854775807L;
        this.G = p74Var;
        this.d = se3Var;
        this.e = d7cVar;
        this.f = kd3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = r3aVar;
        this.J = id3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ulbVar;
        this.L = uk8Var;
        this.t0 = m74Var;
        this.N = kb3Var;
        this.w0 = 1.0f;
        this.T = vz9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = kd3Var.m;
        vwb vwbVar = zwb.a;
        zj8 k = zj8.k(d7cVar);
        this.Y = k;
        this.Z = new f84(k);
        this.b = new fh0[fh0VarArr.length];
        this.c = new boolean[fh0VarArr.length];
        se3Var.getClass();
        this.a = new hf9[fh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < fh0VarArr.length; i2++) {
            fh0 fh0Var = fh0VarArr[i2];
            fh0Var.e = i2;
            fh0Var.f = uk8Var;
            fh0Var.h = ulbVar;
            this.b[i2] = fh0Var;
            fh0 fh0Var2 = this.b[i2];
            synchronized (fh0Var2.a) {
                fh0Var2.J = se3Var;
            }
            fh0 fh0Var3 = fh0VarArr2[i2];
            if (fh0Var3 != null) {
                fh0Var3.e = i2;
                fh0Var3.f = uk8Var;
                fh0Var3.h = ulbVar;
                z4 = true;
            }
            this.a[i2] = new hf9(fh0VarArr[i2], fh0Var3, i2);
        }
        this.P = z4;
        this.y = new ld3(this, ulbVar);
        this.E = new ArrayList();
        this.s = new ywb();
        this.w = new wwb();
        u1f.p(se3Var.a == null);
        se3Var.a = this;
        se3Var.b = rb3Var;
        se3Var.g = se3Var.f;
        this.q0 = true;
        wlb a = ulbVar.a(looper, null);
        this.O = a;
        this.H = new ex6(kb3Var, a, new ov3(this, (byte) 15), fh0VarArr.length);
        this.I = new l37(this, kb3Var, a, uk8Var, rb3Var);
        mqf mqfVar = new mqf((byte) 2);
        this.n = mqfVar;
        Looper p = mqfVar.p();
        this.r = p;
        wlb a2 = ulbVar.a(p, this);
        this.h = a2;
        this.Q = new n00(context, p, this);
        a2.c(35, new tjc() {
            @Override
            public final void b(long j2, long j3, jq4 jq4Var, MediaFormat mediaFormat) {
                tjcVar.b(j2, j3, jq4Var, mediaFormat);
                i84.this.b(j2, j3, jq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new b84(this)).b();
    }

    public static Pair S(zwb zwbVar, h84 h84Var, boolean z, int i, boolean z2, ywb ywbVar, wwb wwbVar) {
        zwb zwbVar2;
        int T;
        zwb zwbVar3 = h84Var.a;
        if (!zwbVar.p()) {
            if (zwbVar3.p()) {
                zwbVar2 = zwbVar;
            } else {
                zwbVar2 = zwbVar3;
            }
            try {
                Pair i2 = zwbVar2.i(ywbVar, wwbVar, h84Var.b, h84Var.c);
                if (!zwbVar.equals(zwbVar2)) {
                    if (zwbVar.b(i2.first) != -1) {
                        if (zwbVar2.g(i2.first, wwbVar).f && zwbVar2.m(wwbVar.c, ywbVar, 0L).m == zwbVar2.b(i2.first)) {
                            return zwbVar.i(ywbVar, wwbVar, zwbVar.g(i2.first, wwbVar).c, h84Var.c);
                        }
                    } else if (z && (T = T(ywbVar, wwbVar, i, z2, i2.first, zwbVar2, zwbVar)) != -1) {
                        return zwbVar.i(ywbVar, wwbVar, T, -9223372036854775807L);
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

    public static int T(ywb ywbVar, wwb wwbVar, int i, boolean z, Object obj, zwb zwbVar, zwb zwbVar2) {
        ywb ywbVar2 = ywbVar;
        zwb zwbVar3 = zwbVar;
        Object obj2 = zwbVar3.m(zwbVar3.g(obj, wwbVar).c, ywbVar, 0L).a;
        for (int i2 = 0; i2 < zwbVar2.o(); i2++) {
            if (zwbVar2.m(i2, ywbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = zwbVar3.b(obj);
        int h = zwbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            zwb zwbVar4 = zwbVar3;
            int d = zwbVar4.d(b, wwbVar, ywbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = zwbVar2.b(zwbVar4.l(d));
            i4++;
            zwbVar3 = zwbVar4;
            b = d;
            ywbVar2 = ywbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return zwbVar2.f(i3, wwbVar, false).c;
    }

    public static boolean x(cx6 cx6Var) {
        qx9[] qx9VarArr;
        long e;
        if (cx6Var != null) {
            try {
                oo6 oo6Var = cx6Var.a;
                if (!cx6Var.e) {
                    oo6Var.j();
                } else {
                    for (qx9 qx9Var : cx6Var.c) {
                        if (qx9Var != null) {
                            qx9Var.g();
                        }
                    }
                }
                if (!cx6Var.e) {
                    e = 0;
                } else {
                    e = oo6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, y27 y27Var) {
        ex6 ex6Var = this.H;
        cx6 cx6Var = ex6Var.k[i];
        if (cx6Var != null && cx6Var.g.a.equals(y27Var)) {
            return this.a[i].h(ex6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        k84[] k84VarArr;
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
        zj8 zj8Var = this.Y;
        if (zj8Var.l != z2 || zj8Var.n != i2 || zj8Var.m != i3) {
            this.Y = zj8Var.e(i3, i2, z2);
            D0(false, false);
            ex6 ex6Var = this.H;
            for (cx6 cx6Var = ex6Var.i; cx6Var != null; cx6Var = cx6Var.m) {
                for (k84 k84Var : (k84[]) cx6Var.o.d) {
                    if (k84Var != null) {
                        k84Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                zj8 zj8Var2 = this.Y;
                if (zj8Var2.p) {
                    this.Y = zj8Var2.i(false);
                }
                ex6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            wlb wlbVar = this.h;
            if (i4 == 3) {
                ld3 ld3Var = this.y;
                ld3Var.b = true;
                ((cg2) ld3Var.c).b();
                u0();
                wlbVar.h(2);
            } else if (i4 == 2) {
                wlbVar.h(2);
            }
        }
    }

    public final boolean B() {
        cx6 cx6Var = this.H.i;
        long j = cx6Var.g.e;
        if (cx6Var.e) {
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
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            if (cx6Var.e) {
                j = cx6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!cx6Var.g()) {
                    this.H.s(cx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    zj8 zj8Var = this.Y;
                    this.Y = w(zj8Var.b, j, zj8Var.c, j, true, 5);
                }
            } else {
                ld3 ld3Var = this.y;
                boolean y = y();
                cg2 cg2Var = (cg2) ld3Var.c;
                fh0 fh0Var = (fh0) ld3Var.e;
                if (fh0Var != null && !fh0Var.n() && ((!y || ((fh0) ld3Var.e).n == 2) && (((fh0) ld3Var.e).o() || (!y && !((fh0) ld3Var.e).m())))) {
                    mp6 mp6Var = (mp6) ld3Var.f;
                    mp6Var.getClass();
                    long j5 = mp6Var.j();
                    if (ld3Var.a) {
                        if (j5 < cg2Var.j()) {
                            if (cg2Var.c) {
                                cg2Var.a(cg2Var.j());
                                cg2Var.c = false;
                            }
                        } else {
                            ld3Var.a = false;
                            if (ld3Var.b) {
                                cg2Var.b();
                            }
                        }
                    }
                    cg2Var.a(j5);
                    ak8 i = mp6Var.i();
                    if (!i.equals((ak8) cg2Var.e)) {
                        cg2Var.c(i);
                        ((i84) ld3Var.d).h.c(16, i).b();
                    }
                } else {
                    ld3Var.a = true;
                    if (ld3Var.b) {
                        cg2Var.b();
                    }
                }
                long j6 = ld3Var.j();
                this.n0 = j6;
                long j7 = j6 - cx6Var.p;
                long j8 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    zj8 zj8Var2 = this.Y;
                    zj8Var2.a.b(zj8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        hic.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        hic.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z = !this.Z.d;
                    zj8 zj8Var3 = this.Y;
                    this.Y = w(zj8Var3.b, j7, zj8Var3.c, j7, z, 6);
                } else {
                    zj8 zj8Var4 = this.Y;
                    zj8Var4.s = j7;
                    zj8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            zj8 zj8Var5 = this.Y;
            zj8Var5.r = n(zj8Var5.q);
            zj8 zj8Var6 = this.Y;
            if (zj8Var6.l && zj8Var6.e == 3 && t0(zj8Var6.a, zj8Var6.b)) {
                zj8 zj8Var7 = this.Y;
                float f2 = 1.0f;
                if (zj8Var7.o.a == 1.0f) {
                    id3 id3Var = this.J;
                    long k = k(zj8Var7.a, zj8Var7.b.a, zj8Var7.s);
                    long j9 = this.Y.r;
                    if (id3Var.c != -9223372036854775807L) {
                        long j10 = k - j9;
                        if (id3Var.m == -9223372036854775807L) {
                            id3Var.m = j10;
                            id3Var.n = 0L;
                        } else {
                            id3Var.m = Math.max(j10, (((float) j10) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            id3Var.n = (9.999871E-4f * ((float) Math.abs(j10 - max))) + (((float) id3Var.n) * 0.999f);
                        }
                        if (id3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - id3Var.l < 1000) {
                                f2 = id3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        id3Var.l = SystemClock.elapsedRealtime();
                        long j11 = (id3Var.n * 3) + id3Var.m;
                        if (id3Var.h > j11) {
                            float T = (float) ghc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j11, id3Var.e, id3Var.h - (((id3Var.k - 1.0f) * T) + ((id3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i2 = 1; i2 < 3; i2++) {
                                long j12 = jArr[i2];
                                if (j12 > j4) {
                                    j4 = j12;
                                }
                            }
                            id3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = ghc.j(k - (Math.max(0.0f, id3Var.k - 1.0f) / 1.0E-7f), id3Var.h, j11);
                            id3Var.h = j4;
                            long j13 = id3Var.g;
                            if (j13 != -9223372036854775807L && j4 > j13) {
                                id3Var.h = j13;
                                j4 = j13;
                            }
                        }
                        long j14 = k - j4;
                        if (Math.abs(j14) < id3Var.a) {
                            id3Var.k = 1.0f;
                        } else {
                            f2 = ghc.h((f * ((float) j14)) + 1.0f, id3Var.j, id3Var.i);
                            id3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        ak8 ak8Var = new ak8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(ak8Var);
                        v(this.Y.o, this.y.i().a, false, false);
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
        if (!x(this.H.l)) {
            c = false;
        } else {
            cx6 cx6Var = this.H.l;
            if (!cx6Var.e) {
                e = 0;
            } else {
                e = cx6Var.a.e();
            }
            long n = n(e);
            cx6 cx6Var2 = this.H.i;
            if (t0(this.Y.a, cx6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            uk8 uk8Var = this.L;
            zwb zwbVar = this.Y.a;
            y27 y27Var = cx6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            kd6 kd6Var = new kd6(uk8Var, zwbVar, y27Var, n, f, this.d0, j);
            c = this.f.c(kd6Var);
            cx6 cx6Var3 = this.H.i;
            if (!c && cx6Var3.e && n < 500000 && this.x > 0) {
                cx6Var3.a.l(this.Y.s);
                c = this.f.c(kd6Var);
            }
        }
        this.f0 = c;
        if (c) {
            cx6 cx6Var4 = this.H.l;
            cx6Var4.getClass();
            be6 be6Var = new be6();
            be6Var.a = this.n0 - cx6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            u1f.f(z);
            be6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            u1f.f(z2);
            be6Var.c = j2;
            ce6 ce6Var = new ce6(be6Var);
            if (cx6Var4.m == null) {
                z3 = true;
            }
            u1f.p(z3);
            cx6Var4.a.r(ce6Var);
        }
        x0();
    }

    public final void C0(zwb zwbVar, y27 y27Var, zwb zwbVar2, y27 y27Var2, long j, boolean z) {
        Object obj;
        ak8 ak8Var;
        boolean t0 = t0(zwbVar, y27Var);
        Object obj2 = y27Var.a;
        if (!t0) {
            if (y27Var.c()) {
                ak8Var = ak8.d;
            } else {
                ak8Var = this.Y.o;
            }
            ld3 ld3Var = this.y;
            if (!ld3Var.i().equals(ak8Var)) {
                this.h.g(16);
                ld3Var.c(ak8Var);
                v(this.Y.o, ak8Var.a, false, false);
                return;
            }
            return;
        }
        wwb wwbVar = this.w;
        int i = zwbVar.g(obj2, wwbVar).c;
        ywb ywbVar = this.s;
        zwbVar.n(i, ywbVar);
        cw6 cw6Var = ywbVar.i;
        String str = ghc.a;
        id3 id3Var = this.J;
        id3Var.getClass();
        id3Var.c = ghc.T(cw6Var.a);
        id3Var.f = ghc.T(cw6Var.b);
        id3Var.g = ghc.T(cw6Var.c);
        float f = cw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        id3Var.j = f;
        float f2 = cw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        id3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            id3Var.c = -9223372036854775807L;
        }
        id3Var.a();
        if (j != -9223372036854775807L) {
            id3Var.d = k(zwbVar, obj2, j);
            id3Var.a();
            return;
        }
        Object obj3 = ywbVar.a;
        if (!zwbVar2.p()) {
            obj = zwbVar2.m(zwbVar2.g(y27Var2.a, wwbVar).c, ywbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        id3Var.d = -9223372036854775807L;
        id3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        ex6 ex6Var = this.H;
        ex6Var.p();
        cx6 cx6Var = ex6Var.m;
        if (cx6Var != null) {
            oo6 oo6Var = cx6Var.a;
            if ((!cx6Var.d || cx6Var.e) && !oo6Var.f()) {
                zwb zwbVar = this.Y.a;
                if (cx6Var.e) {
                    oo6Var.s();
                }
                for (jd3 jd3Var : this.f.o.values()) {
                    if (jd3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!cx6Var.d) {
                    long j = cx6Var.g.b;
                    cx6Var.d = true;
                    oo6Var.o(this, j);
                    return;
                }
                be6 be6Var = new be6();
                be6Var.a = this.n0 - cx6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                u1f.f(z);
                be6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                u1f.f(z2);
                be6Var.c = j2;
                ce6 ce6Var = new ce6(be6Var);
                if (cx6Var.m != null) {
                    z3 = false;
                }
                u1f.p(z3);
                oo6Var.r(ce6Var);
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
        f84 f84Var = this.Z;
        zj8 zj8Var = this.Y;
        boolean z3 = f84Var.a;
        if (f84Var.b != zj8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        f84Var.a = z4;
        f84Var.b = zj8Var;
        if (z4) {
            if (!zj8Var.a.p()) {
                zj8 zj8Var2 = this.Y;
                if (zj8Var2.a.b(zj8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                zj8 zj8Var3 = this.Y;
                u1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", zj8Var3.b.a, zj8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            f84 f84Var2 = this.Z;
            y74 y74Var = this.G.b;
            y74Var.j.e(new h14(y74Var, f84Var2, (byte) 8));
            this.Z = new f84(this.Y);
        }
    }

    public final void F(int i) {
        hf9 hf9Var = this.a[i];
        try {
            cx6 cx6Var = this.H.i;
            cx6Var.getClass();
            fh0 d = hf9Var.d(cx6Var);
            d.getClass();
            qx9 qx9Var = d.r;
            qx9Var.getClass();
            qx9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = hf9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            d7c d7cVar = this.H.i.o;
            xkd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(jq4.c(((k84[]) d7cVar.d)[i].n())), e);
            d7c d7cVar2 = new d7c((gf9[]) ((gf9[]) d7cVar.c).clone(), (k84[]) ((k84[]) d7cVar.d).clone(), (f7c) d7cVar.e, (ow4) d7cVar.f);
            ((gf9[]) d7cVar2.c)[i] = null;
            ((k84[]) d7cVar2.d)[i] = null;
            g(i);
            cx6 cx6Var2 = this.H.i;
            cx6Var2.a(d7cVar2, this.Y.s, false, new boolean[cx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new z74(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        t(this.I.b(), true);
    }

    public final void I(e84 e84Var) {
        boolean z;
        zwb b;
        this.Z.a(1);
        int i = e84Var.a;
        int i2 = e84Var.b;
        int i3 = e84Var.c;
        mpa mpaVar = e84Var.d;
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        l37Var.k = mpaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((k37) arrayList.get(min)).d;
            ghc.S(i, i2, i3, arrayList);
            while (min <= max) {
                k37 k37Var = (k37) arrayList.get(min);
                k37Var.d = i4;
                i4 += k37Var.a.o.e.o();
                min++;
            }
            b = l37Var.b();
        } else {
            b = l37Var.b();
        }
        t(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        kd3 kd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = kd3Var.o;
        long id = Thread.currentThread().getId();
        long j = kd3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        u1f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        kd3Var.p = id;
        uk8 uk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(uk8Var);
        if (jd3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(uk8Var, obj);
        } else {
            jd3Var.a++;
        }
        jd3 jd3Var2 = (jd3) concurrentHashMap.get(uk8Var);
        jd3Var2.getClass();
        Integer num = (Integer) kd3Var.n.get(uk8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        jd3Var2.c = i;
        jd3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        zj8 zj8Var = this.Y;
        boolean z2 = zj8Var.l;
        A0(this.Q.c(zj8Var.e, z2), zj8Var.n, zj8Var.m, z2);
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        u1f.p(!l37Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            k37 k37Var = (k37) arrayList.get(i3);
            l37Var.e(k37Var);
            l37Var.h.add(k37Var);
        }
        l37Var.l = true;
        this.h.h(2);
    }

    public final void K(rs2 rs2Var) {
        ita itaVar;
        try {
            O(true, false, true, false);
            L();
            kd3 kd3Var = this.f;
            uk8 uk8Var = this.L;
            ConcurrentHashMap concurrentHashMap = kd3Var.o;
            jd3 jd3Var = (jd3) concurrentHashMap.get(uk8Var);
            if (jd3Var != null) {
                int i = jd3Var.a - 1;
                jd3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(uk8Var);
                    kd3Var.d();
                }
            }
            if (kd3Var.o.isEmpty()) {
                kd3Var.p = -1L;
            }
            n00 n00Var = this.Q;
            n00Var.c = null;
            n00Var.a();
            n00Var.b(0);
            se3 se3Var = this.d;
            if (se3Var.h != null) {
                u1f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(se3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (itaVar = se3Var.i) != null) {
                itaVar.e();
                se3Var.i = null;
            }
            se3Var.a = null;
            se3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            rs2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            fh0 fh0Var = this.b[i];
            synchronized (fh0Var.a) {
                fh0Var.J = null;
            }
            hf9 hf9Var = this.a[i];
            fh0 fh0Var2 = hf9Var.a;
            boolean z2 = true;
            if (fh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            fh0Var2.t();
            hf9Var.e = false;
            fh0 fh0Var3 = hf9Var.c;
            if (fh0Var3 != null) {
                if (fh0Var3.n != 0) {
                    z2 = false;
                }
                u1f.p(z2);
                fh0Var3.t();
                hf9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, mpa mpaVar) {
        boolean z = true;
        this.Z.a(1);
        l37 l37Var = this.I;
        l37Var.getClass();
        if (i < 0 || i > i2 || i2 > l37Var.c.size()) {
            z = false;
        }
        u1f.f(z);
        l37Var.k = mpaVar;
        l37Var.f(i, i2);
        t(l37Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        cx6 cx6Var = this.H.i;
        if (cx6Var != null && cx6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        ex6 ex6Var;
        long j2;
        hf9[] hf9VarArr;
        k84[] k84VarArr;
        cx6 cx6Var = this.H.i;
        if (cx6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = cx6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((cg2) this.y.c).a(j3);
        for (hf9 hf9Var : this.a) {
            long j4 = this.n0;
            fh0 d = hf9Var.d(cx6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (cx6 cx6Var2 = ex6Var.i; cx6Var2 != null; cx6Var2 = cx6Var2.m) {
            for (k84 k84Var : (k84[]) cx6Var2.o.d) {
                if (k84Var != null) {
                    k84Var.s();
                }
            }
        }
    }

    public final void R(zwb zwbVar, zwb zwbVar2) {
        if (zwbVar.p() && zwbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            et2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        hf9[] hf9VarArr;
        cx6 cx6Var;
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
        for (hf9 hf9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            fh0 fh0Var = hf9Var.c;
            fh0 fh0Var2 = hf9Var.a;
            if (hf9.k(fh0Var2)) {
                j2 = fh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (fh0Var != null && fh0Var.n != 0) {
                j2 = Math.min(j2, fh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, ghc.i0(j2));
        }
        if (this.Y.m()) {
            cx6 cx6Var2 = this.H.i;
            if (cx6Var2 != null) {
                cx6Var = cx6Var2.m;
            } else {
                cx6Var = null;
            }
            if (cx6Var != null) {
                if ((((float) ghc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) cx6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        y27 y27Var = this.H.i.g.a;
        long X = X(y27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            zj8 zj8Var = this.Y;
            this.Y = w(y27Var, X, zj8Var.c, zj8Var.d, z, 5);
        }
    }

    public final void W(defpackage.h84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.W(h84):void");
    }

    public final long X(y27 y27Var, long j, boolean z, boolean z2) {
        ex6 ex6Var;
        hf9[] hf9VarArr;
        boolean z3;
        hf9[] hf9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        cx6 cx6Var = this.H.i;
        cx6 cx6Var2 = cx6Var;
        while (cx6Var2 != null && !y27Var.equals(cx6Var2.g.a)) {
            cx6Var2 = cx6Var2.m;
        }
        if (z || cx6Var != cx6Var2 || (cx6Var2 != null && cx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (cx6Var2 != null) {
                while (true) {
                    ex6Var = this.H;
                    if (ex6Var.i == cx6Var2) {
                        break;
                    }
                    ex6Var.a();
                }
                ex6Var.s(cx6Var2);
                cx6Var2.p = 1000000000000L;
                u1f.p(!y());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(cx6Var2);
            }
        }
        f();
        if (this.U) {
            for (hf9 hf9Var : this.a) {
                if (hf9Var.j() && ((b = hf9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        ex6 ex6Var2 = this.H;
        if (cx6Var2 != null) {
            ex6Var2.s(cx6Var2);
            if (!cx6Var2.e) {
                cx6Var2.g = cx6Var2.g.b(j, -9223372036854775807L);
            } else if (cx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && cx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = cx6Var2.p + j;
                        boolean z5 = true;
                        for (hf9 hf9Var2 : this.a) {
                            if (hf9Var2.j()) {
                                fh0 d = hf9Var2.d(cx6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            oo6 oo6Var = cx6Var2.a;
                            long j3 = this.Y.s;
                            r3a r3aVar = r3a.e;
                            if (oo6Var.h(j3, r3aVar) == cx6Var2.a.h(j, r3aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = cx6Var2.a.k(j);
                cx6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            ex6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(yk8 yk8Var) {
        yk8Var.getClass();
        wlb wlbVar = this.h;
        if (yk8Var.e == this.r) {
            synchronized (yk8Var) {
            }
            try {
                yk8Var.a.d(yk8Var.c, yk8Var.d);
                yk8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                wlbVar.h(2);
                return;
            } catch (Throwable th) {
                yk8Var.a(true);
                throw th;
            }
        }
        wlbVar.c(15, yk8Var).b();
    }

    public final void Z(yk8 yk8Var) {
        Looper looper = yk8Var.e;
        if (!looper.getThread().isAlive()) {
            xkd.f("TAG", "Trying to send message on a dead thread.");
            yk8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new zw3(this, yk8Var));
    }

    @Override
    public final void a(bx6 bx6Var) {
        this.h.c(8, bx6Var).b();
    }

    public final void a0(cx6 cx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            cx6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.a00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.b0(a00, boolean):void");
    }

    public final void c(d84 d84Var, int i) {
        this.Z.a(1);
        l37 l37Var = this.I;
        if (i == -1) {
            i = l37Var.c.size();
        }
        t(l37Var.a(i, d84Var.a, d84Var.b), false);
    }

    public final void c0(int i) {
        hf9[] hf9VarArr;
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.a;
            byte b = fh0Var.b;
            if (b == 1 || b == 2) {
                fh0Var.d(10, Integer.valueOf(i));
                fh0 fh0Var2 = hf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        hf9[] hf9VarArr;
        vz9 vz9Var;
        for (hf9 hf9Var : this.a) {
            if (this.U) {
                vz9Var = this.T;
            } else {
                vz9Var = null;
            }
            hf9Var.a.d(18, vz9Var);
            fh0 fh0Var = hf9Var.c;
            if (fh0Var != null) {
                fh0Var.d(18, vz9Var);
            }
        }
    }

    public final void d0(boolean z, rs2 rs2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (hf9 hf9Var : this.a) {
                    hf9Var.n();
                }
            }
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (hf9 hf9Var : this.a) {
                if (hf9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(b84 b84Var) {
        hf9[] hf9VarArr;
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.a;
            if (fh0Var.b == 4) {
                fh0Var.d(23, b84Var);
                fh0 fh0Var2 = hf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(23, b84Var);
                }
            }
        }
    }

    public final void f() {
        hf9[] hf9VarArr;
        boolean z;
        fh0 fh0Var;
        if (this.P && e()) {
            for (hf9 hf9Var : this.a) {
                int c = hf9Var.c();
                ld3 ld3Var = this.y;
                if (hf9Var.g()) {
                    byte b = hf9Var.d;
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
                            fh0Var = hf9Var.a;
                        } catch (RuntimeException e) {
                            xkd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        fh0Var = hf9Var.c;
                        fh0Var.getClass();
                    }
                    hf9Var.a(fh0Var, ld3Var);
                    try {
                        hf9Var.l(z);
                    } catch (RuntimeException e2) {
                        xkd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    hf9Var.d = b2;
                }
                this.l0 -= c - hf9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(d84 d84Var) {
        this.Z.a(1);
        int i = d84Var.c;
        mpa mpaVar = d84Var.b;
        ArrayList arrayList = d84Var.a;
        if (i != -1) {
            this.m0 = new h84(new dl8(arrayList, mpaVar), d84Var.c, d84Var.d);
        }
        l37 l37Var = this.I;
        ArrayList arrayList2 = l37Var.c;
        l37Var.f(0, arrayList2.size());
        t(l37Var.a(arrayList2.size(), arrayList, mpaVar), false);
    }

    public final void g(int i) {
        hf9[] hf9VarArr = this.a;
        int c = hf9VarArr[i].c();
        hf9 hf9Var = hf9VarArr[i];
        fh0 fh0Var = hf9Var.a;
        ld3 ld3Var = this.y;
        hf9Var.a(fh0Var, ld3Var);
        fh0 fh0Var2 = hf9Var.c;
        if (fh0Var2 != null) {
            byte b = hf9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            hf9Var.a(fh0Var2, ld3Var);
            hf9Var.l(false);
            if (z) {
                fh0 fh0Var3 = hf9Var.a;
                fh0Var2.getClass();
                fh0Var2.d(17, fh0Var3);
            }
        }
        hf9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && y()) {
            V(true);
            s(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.h():void");
    }

    public final void h0(ak8 ak8Var) {
        this.h.g(16);
        ld3 ld3Var = this.y;
        ld3Var.c(ak8Var);
        ak8 i = ld3Var.i();
        v(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        wlb wlbVar;
        int i2;
        cx6 cx6Var;
        y27 y27Var;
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
                    W((h84) message.obj);
                    break;
                case 4:
                    h0((ak8) message.obj);
                    break;
                case 5:
                    this.S = (r3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rs2) message.obj);
                    return true;
                case 8:
                    u((bx6) message.obj);
                    break;
                case 9:
                    q((bx6) message.obj);
                    break;
                case 10:
                    this.d.i((c7c) message.obj);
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
                    d0(z3, (rs2) message.obj);
                    break;
                case 14:
                    Y((yk8) message.obj);
                    break;
                case 15:
                    Z((yk8) message.obj);
                    break;
                case 16:
                    ak8 ak8Var = (ak8) message.obj;
                    v(ak8Var, ak8Var.a, true, false);
                    break;
                case 17:
                    f0((d84) message.obj);
                    break;
                case 18:
                    c((d84) message.obj, message.arg1);
                    break;
                case 19:
                    I((e84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (mpa) message.obj);
                    break;
                case 21:
                    n0((mpa) message.obj);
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
                    i0((m74) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (rs2) pair.second);
                    break;
                case 31:
                    a00 a00Var = (a00) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(a00Var, z6);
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
                    p0((tjc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    h84 h84Var = this.W;
                    if (h84Var != null) {
                        W(h84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((vz9) message.obj);
                    break;
                case 39:
                    e0((b84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            k74 k74Var = new k74(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1004);
            xkd.d("ExoPlayerImplInternal", "Playback error", k74Var);
            v0(true, false);
            this.Y = this.Y.f(k74Var);
        } catch (k74 e2) {
            e = e2;
            byte b = e.d;
            ex6 ex6Var = this.H;
            if (b == 1 && e.r == null) {
                hf9 hf9Var = this.a[e.f];
                cx6 cx6Var2 = ex6Var.i;
                while (true) {
                    if (cx6Var2 != null) {
                        if (hf9Var.i(cx6Var2)) {
                            break;
                        }
                        cx6Var2 = cx6Var2.m;
                    } else {
                        cx6Var2 = ex6Var.d();
                        break;
                    }
                }
                if (cx6Var2 != null) {
                    e = e.a(cx6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            wlb wlbVar2 = this.h;
            if (b2 == 1 && (y27Var = e.r) != null && A(i5, y27Var)) {
                this.v0 = true;
                f();
                cx6 k = ex6Var.k(i5);
                cx6 cx6Var3 = ex6Var.i;
                if (cx6Var3 != k) {
                    while (cx6Var3 != null) {
                        cx6 cx6Var4 = cx6Var3.m;
                        if (cx6Var4 == k) {
                            break;
                        }
                        cx6Var3 = cx6Var4;
                    }
                }
                ex6Var.s(cx6Var3);
                if (this.Y.e != 4) {
                    C();
                    wlbVar2.h(2);
                }
            } else {
                k74 k74Var2 = this.r0;
                if (k74Var2 != null) {
                    k74Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && ex6Var.i != ex6Var.f()) {
                    cx6 cx6Var5 = ex6Var.i;
                    while (true) {
                        if (cx6Var5 != null) {
                            if (cx6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            cx6Var5 = cx6Var5.m;
                        } else {
                            cx6Var5 = ex6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        cx6Var = ex6Var.i;
                        if (cx6Var == cx6Var5) {
                            break;
                        }
                        ex6Var.a();
                    }
                    u1f.k(cx6Var);
                    E(message.what);
                    dx6 dx6Var = cx6Var.g;
                    y27 y27Var2 = dx6Var.a;
                    long j = dx6Var.b;
                    wlbVar = wlbVar2;
                    this.Y = w(y27Var2, j, dx6Var.d, j, true, 0);
                } else {
                    wlbVar = wlbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    xkd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    vlb c = wlbVar.c(25, e);
                    Handler handler = wlbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    xkd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (m28 e3) {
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
                r(e3, i3);
            }
            i3 = i;
            r(e3, i3);
        } catch (ps3 e4) {
            r(e4, e4.a);
        } catch (q83 e5) {
            r(e5, e5.a);
        } catch (uh0 e6) {
            r(e6, 1002);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(cx6 cx6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        hf9 hf9Var = this.a[i];
        boolean j2 = hf9Var.j();
        fh0 fh0Var = hf9Var.a;
        if (!j2) {
            if (cx6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            d7c d7cVar = cx6Var.o;
            gf9 gf9Var = ((gf9[]) d7cVar.c)[i];
            k84 k84Var = ((k84[]) d7cVar.d)[i];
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
            qx9 qx9Var = cx6Var.c[i];
            long j3 = cx6Var.p;
            y27 y27Var = cx6Var.g.a;
            fh0 fh0Var2 = hf9Var.c;
            if (k84Var != null) {
                i2 = k84Var.length();
            } else {
                i2 = 0;
            }
            jq4[] jq4VarArr = new jq4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                k84Var.getClass();
                jq4VarArr[i3] = k84Var.i(i3);
            }
            byte b = hf9Var.d;
            ld3 ld3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                hf9Var.f = true;
                fh0Var2.getClass();
                if (fh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u1f.p(z6);
                fh0Var2.d = gf9Var;
                fh0Var2.H = y27Var;
                fh0Var2.n = (byte) 1;
                fh0Var2.r(z4, z2);
                fh0Var2.C(jq4VarArr, qx9Var, j, j3, y27Var);
                fh0Var2.D(j, z4, true);
                ld3Var.f(fh0Var2);
            } else {
                hf9Var.e = true;
                if (fh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u1f.p(z5);
                fh0Var.d = gf9Var;
                fh0Var.H = y27Var;
                fh0Var.n = (byte) 1;
                fh0Var.r(z4, z2);
                fh0Var.C(jq4VarArr, qx9Var, j, j3, y27Var);
                fh0Var.D(j, z4, true);
                ld3Var.f(fh0Var);
            }
            c84 c84Var = new c84(this);
            fh0 d = hf9Var.d(cx6Var);
            d.getClass();
            d.d(11, c84Var);
            if (z3 && z2) {
                hf9Var.p();
            }
        }
    }

    public final void i0(m74 m74Var) {
        this.t0 = m74Var;
        zwb zwbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.getClass();
        m74Var.getClass();
        if (!ex6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < ex6Var.q.size(); i++) {
                ((cx6) ex6Var.q.get(i)).i();
            }
            ex6Var.q = arrayList;
            ex6Var.m = null;
            ex6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        hf9[] hf9VarArr;
        i84 i84Var;
        long j2;
        u1f.p(!y());
        cx6 d = this.H.d();
        d7c d7cVar = d.o;
        int i = 0;
        while (true) {
            hf9VarArr = this.a;
            if (i >= hf9VarArr.length) {
                break;
            }
            if (!d7cVar.q(i)) {
                hf9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < hf9VarArr.length) {
            if (d7cVar.q(i2) && !hf9VarArr[i2].i(d)) {
                i84Var = this;
                j2 = j;
                i84Var.i(d, i2, zArr[i2], j2);
            } else {
                i84Var = this;
                j2 = j;
            }
            i2++;
            this = i84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        zwb zwbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.g = i;
        int w = ex6Var.w(zwbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(zwb zwbVar, Object obj, long j) {
        wwb wwbVar = this.w;
        int i = zwbVar.g(obj, wwbVar).c;
        ywb ywbVar = this.s;
        zwbVar.n(i, ywbVar);
        if (ywbVar.e == -9223372036854775807L || !ywbVar.a() || !ywbVar.h) {
            return -9223372036854775807L;
        }
        return ghc.T(ghc.E(ywbVar.f) - ywbVar.e) - (j + wwbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            h84 h84Var = this.W;
            wlb wlbVar = this.h;
            if (h84Var != null && this.V && !wlbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new lm3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            wlbVar.g(37);
            h84 h84Var2 = this.W;
            if (h84Var2 != null) {
                W(h84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(zwb zwbVar) {
        long j = 0;
        if (zwbVar.p()) {
            return Pair.create(zj8.u, 0L);
        }
        int a = zwbVar.a(this.h0);
        Pair i = zwbVar.i(this.s, this.w, a, -9223372036854775807L);
        y27 u = this.H.u(this.Y, zwbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            wwb wwbVar = this.w;
            zwbVar.g(obj, wwbVar);
            if (u.c == wwbVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(vz9 vz9Var) {
        this.T = vz9Var;
        d();
    }

    public final long m(cx6 cx6Var, int i) {
        if (cx6Var == null) {
            return 0L;
        }
        if (cx6Var.e) {
            hf9[] hf9VarArr = this.a;
            if (hf9VarArr[i].i(cx6Var)) {
                fh0 d = hf9VarArr[i].d(cx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return cx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        zwb zwbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.h = z;
        int w = ex6Var.w(zwbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        cx6 cx6Var = this.H.l;
        if (cx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - cx6Var.p));
    }

    public final void n0(mpa mpaVar) {
        this.Z.a(1);
        l37 l37Var = this.I;
        int size = l37Var.c.size();
        if (mpaVar.c() != size) {
            mpaVar = mpaVar.a().b(0, size);
        }
        l37Var.k = mpaVar;
        t(l37Var.b(), false);
    }

    public final void o(int i) {
        zj8 zj8Var = this.Y;
        A0(i, zj8Var.n, zj8Var.m, zj8Var.l);
    }

    public final void o0(int i) {
        zj8 zj8Var = this.Y;
        if (zj8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && zj8Var.p) {
                zj8Var = zj8Var.i(false);
                this.Y = zj8Var;
            }
            this.Y = zj8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(tjc tjcVar) {
        hf9[] hf9VarArr;
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.a;
            byte b = fh0Var.b;
            if (b == 2 || b == 4) {
                fh0Var.d(7, tjcVar);
                fh0 fh0Var2 = hf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(7, tjcVar);
                }
            }
        }
    }

    public final void q(bx6 bx6Var) {
        ex6 ex6Var = this.H;
        cx6 cx6Var = ex6Var.l;
        if (cx6Var != null && cx6Var.a == bx6Var) {
            ex6Var.r(this.n0);
            C();
            return;
        }
        cx6 cx6Var2 = ex6Var.m;
        if (cx6Var2 != null && cx6Var2.a == bx6Var) {
            D();
        }
    }

    public final void q0(Object obj, rs2 rs2Var) {
        hf9[] hf9VarArr;
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.a;
            if (fh0Var.b == 2) {
                byte b = hf9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    fh0Var.d(1, obj);
                } else {
                    fh0 fh0Var2 = hf9Var.c;
                    fh0Var2.getClass();
                    fh0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final void r(IOException iOException, int i) {
        k74 k74Var = new k74(0, iOException, i);
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            k74Var = k74Var.a(cx6Var.g.a);
        }
        xkd.d("ExoPlayerImplInternal", "Playback error", k74Var);
        v0(false, false);
        this.Y = this.Y.f(k74Var);
    }

    public final void r0(float f) {
        hf9[] hf9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.a;
            if (fh0Var.b == 1) {
                fh0Var.d(2, Float.valueOf(f2));
                fh0 fh0Var2 = hf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        y27 y27Var;
        long d;
        cx6 cx6Var = this.H.l;
        if (cx6Var == null) {
            y27Var = this.Y.b;
        } else {
            y27Var = cx6Var.g.a;
        }
        boolean equals = this.Y.k.equals(y27Var);
        if (!equals) {
            this.Y = this.Y.c(y27Var);
        }
        zj8 zj8Var = this.Y;
        if (cx6Var == null) {
            d = zj8Var.s;
        } else {
            d = cx6Var.d();
        }
        zj8Var.q = d;
        zj8 zj8Var2 = this.Y;
        zj8Var2.r = n(zj8Var2.q);
        if ((!equals || z) && cx6Var != null && cx6Var.e) {
            y0(cx6Var.g.a, cx6Var.o);
        }
    }

    public final boolean s0() {
        zj8 zj8Var = this.Y;
        if (zj8Var.l && zj8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.zwb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.t(zwb, boolean):void");
    }

    public final boolean t0(zwb zwbVar, y27 y27Var) {
        if (!y27Var.c() && !zwbVar.p()) {
            int i = zwbVar.g(y27Var.a, this.w).c;
            ywb ywbVar = this.s;
            zwbVar.n(i, ywbVar);
            if (ywbVar.a() && ywbVar.h && ywbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(bx6 bx6Var) {
        cx6 cx6Var;
        i84 i84Var;
        ex6 ex6Var = this.H;
        cx6 cx6Var2 = ex6Var.l;
        ld3 ld3Var = this.y;
        if (cx6Var2 != null && cx6Var2.a == bx6Var) {
            cx6Var2.getClass();
            if (!cx6Var2.e) {
                float f = ld3Var.i().a;
                zj8 zj8Var = this.Y;
                cx6Var2.f(f, zj8Var.a, zj8Var.l);
            }
            y0(cx6Var2.g.a, cx6Var2.o);
            if (cx6Var2 == ex6Var.i) {
                Q(cx6Var2.g.b, true);
                u1f.p(!y());
                j(ex6Var.d().e(), new boolean[this.a.length]);
                a0(cx6Var2);
                zj8 zj8Var2 = this.Y;
                y27 y27Var = zj8Var2.b;
                long j = cx6Var2.g.b;
                i84Var = this;
                i84Var.Y = w(y27Var, j, zj8Var2.c, j, false, 5);
            } else {
                i84Var = this;
            }
            i84Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < ex6Var.q.size()) {
                cx6Var = (cx6) ex6Var.q.get(i);
                if (cx6Var.a == bx6Var) {
                    break;
                }
                i++;
            } else {
                cx6Var = null;
                break;
            }
        }
        if (cx6Var != null) {
            u1f.p(!cx6Var.e);
            float f2 = ld3Var.i().a;
            zj8 zj8Var3 = this.Y;
            cx6Var.f(f2, zj8Var3.a, zj8Var3.l);
            cx6 cx6Var3 = ex6Var.m;
            if (cx6Var3 != null && cx6Var3.a == bx6Var) {
                D();
            }
        }
    }

    public final void u0() {
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            d7c d7cVar = cx6Var.o;
            int i = 0;
            while (true) {
                hf9[] hf9VarArr = this.a;
                if (i < hf9VarArr.length) {
                    if (d7cVar.q(i)) {
                        hf9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ak8 ak8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(ak8Var);
        }
        float f2 = ak8Var.a;
        cx6 cx6Var = this.H.i;
        while (true) {
            i = 0;
            if (cx6Var == null) {
                break;
            }
            k84[] k84VarArr = (k84[]) cx6Var.o.d;
            int length = k84VarArr.length;
            while (i < length) {
                k84 k84Var = k84VarArr[i];
                if (k84Var != null) {
                    k84Var.q(f2);
                }
                i++;
            }
            cx6Var = cx6Var.m;
        }
        hf9[] hf9VarArr = this.a;
        int length2 = hf9VarArr.length;
        while (i < length2) {
            hf9 hf9Var = hf9VarArr[i];
            float f3 = ak8Var.a;
            hf9Var.a.E(f, f3);
            fh0 fh0Var = hf9Var.c;
            if (fh0Var != null) {
                fh0Var.E(f, f3);
            }
            i++;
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
        kd3 kd3Var = this.f;
        ConcurrentHashMap concurrentHashMap = kd3Var.o;
        uk8 uk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(uk8Var);
        if (jd3Var != null) {
            int i = jd3Var.a - 1;
            jd3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(uk8Var);
                kd3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final zj8 w(y27 y27Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        zd9 zd9Var;
        cx6 cx6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && y27Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        zj8 zj8Var = this.Y;
        u6c u6cVar = zj8Var.h;
        d7c d7cVar = zj8Var.i;
        List list = zj8Var.j;
        if (this.I.l) {
            cx6 cx6Var2 = this.H.i;
            if (cx6Var2 == null) {
                u6cVar = u6c.d;
                d7cVar = this.e;
            } else {
                u6cVar = cx6Var2.n;
                d7cVar = cx6Var2.o;
            }
            k84[] k84VarArr = (k84[]) d7cVar.d;
            ?? gr5Var = new gr5(4);
            boolean z6 = false;
            for (k84 k84Var : k84VarArr) {
                if (k84Var != null) {
                    fj7 fj7Var = k84Var.i(0).m;
                    if (fj7Var == null) {
                        gr5Var.c(new fj7(new dj7[0]));
                    } else {
                        gr5Var.c(fj7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                zd9Var = gr5Var.f();
            } else {
                mr5 mr5Var = or5.b;
                zd9Var = zd9.e;
            }
            list = zd9Var;
            if (cx6Var2 != null) {
                dx6 dx6Var = cx6Var2.g;
                if (dx6Var.d != j2) {
                    cx6Var2.g = dx6Var.a(j2);
                }
            }
            hf9[] hf9VarArr = this.a;
            if (!y() && (cx6Var = this.H.i) != null) {
                d7c d7cVar2 = cx6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < hf9VarArr.length) {
                        if (d7cVar2.q(i2)) {
                            if (hf9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((gf9[]) d7cVar2.c)[i2].a != 0) {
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
        } else if (!y27Var.equals(zj8Var.b)) {
            u6cVar = u6c.d;
            d7cVar = this.e;
            mr5 mr5Var2 = or5.b;
            list = zd9.e;
        }
        d7c d7cVar3 = d7cVar;
        List list2 = list;
        u6c u6cVar2 = u6cVar;
        if (z) {
            f84 f84Var = this.Z;
            if (f84Var.d && f84Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u1f.f(z3);
            } else {
                f84Var.a = true;
                f84Var.d = true;
                f84Var.e = i;
            }
        }
        zj8 zj8Var2 = this.Y;
        return zj8Var2.d(y27Var, j, j2, j3, n(zj8Var2.q), u6cVar2, d7cVar3, list2);
    }

    public final void w0() {
        hf9[] hf9VarArr;
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        for (hf9 hf9Var : this.a) {
            fh0 fh0Var = hf9Var.c;
            fh0 fh0Var2 = hf9Var.a;
            if (hf9.k(fh0Var2)) {
                hf9.b(fh0Var2);
            }
            if (fh0Var != null && fh0Var.n != 0) {
                hf9.b(fh0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        cx6 cx6Var = this.H.l;
        if (!this.f0 && (cx6Var == null || !cx6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        zj8 zj8Var = this.Y;
        if (z != zj8Var.g) {
            this.Y = zj8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            ex6 ex6Var = this.H;
            if (ex6Var.i != ex6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.y27 r9, defpackage.d7c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.y0(y27, d7c):void");
    }

    @Override
    public final void z(cda cdaVar) {
        this.h.c(9, (bx6) cdaVar).b();
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        l37 l37Var = this.I;
        l37Var.getClass();
        ArrayList arrayList = l37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        u1f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((k37) arrayList.get(i3)).a.t((iw6) list.get(i3 - i));
        }
        t(l37Var.b(), false);
    }
}
