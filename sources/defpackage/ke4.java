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
public final class ke4 implements Handler.Callback, i77, u0d {
    public static final long A0 = ayc.n0(10000);
    public final ArrayList H;
    public final f1c I;
    public final qd4 J;
    public final m77 K;
    public final sd7 L;
    public final wh3 M;
    public final short N;
    public final jx8 O;
    public final boolean P;
    public final nf3 Q;
    public final h1c R;
    public final boolean S;
    public final p20 T;
    public boolean U;
    public jha V;
    public jda W;
    public boolean X;
    public boolean Y;
    public je4 Z;
    public final hs9[] a;
    public int a0;
    public final qj0[] b;
    public nw8 b0;
    public final boolean[] c;
    public he4 c0;
    public final kj3 d;
    public boolean d0;
    public final dy6 e;
    public boolean e0;
    public final yh3 f;
    public boolean f0;
    public boolean g0;
    public final h1c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final u8g n;
    public boolean n0;
    public int o0;
    public je4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final vcc s;
    public int s0;
    public boolean t0;
    public jd4 u0;
    public long v0;
    public final tcc w;
    public ld4 w0;
    public final long x;
    public long x0;
    public final zh3 y;
    public boolean y0;
    public float z0;

    public ke4(Context context, qj0[] qj0VarArr, qj0[] qj0VarArr2, kj3 kj3Var, dy6 dy6Var, yh3 yh3Var, yf3 yf3Var, int i, boolean z, nf3 nf3Var, jha jhaVar, wh3 wh3Var, long j, boolean z2, Looper looper, f1c f1cVar, qd4 qd4Var, jx8 jx8Var, final u0d u0dVar, boolean z3) {
        ld4 ld4Var = ld4.a;
        this.x0 = -9223372036854775807L;
        this.J = qd4Var;
        this.d = kj3Var;
        this.e = dy6Var;
        this.f = yh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = jhaVar;
        this.M = wh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = f1cVar;
        this.O = jx8Var;
        this.w0 = ld4Var;
        this.Q = nf3Var;
        this.z0 = 1.0f;
        this.W = jda.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = yh3Var.n;
        scc sccVar = wcc.a;
        nw8 k = nw8.k(dy6Var);
        this.b0 = k;
        this.c0 = new he4(k);
        this.b = new qj0[qj0VarArr.length];
        this.c = new boolean[qj0VarArr.length];
        kj3Var.getClass();
        this.a = new hs9[qj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qj0VarArr.length; i2++) {
            qj0 qj0Var = qj0VarArr[i2];
            qj0Var.e = i2;
            qj0Var.f = jx8Var;
            qj0Var.h = f1cVar;
            this.b[i2] = qj0Var;
            qj0 qj0Var2 = this.b[i2];
            synchronized (qj0Var2.a) {
                qj0Var2.M = kj3Var;
            }
            qj0 qj0Var3 = qj0VarArr2[i2];
            if (qj0Var3 != null) {
                qj0Var3.e = i2;
                qj0Var3.f = jx8Var;
                qj0Var3.h = f1cVar;
                z4 = true;
            }
            this.a[i2] = new hs9(qj0VarArr[i2], qj0Var3, i2);
        }
        this.S = z4;
        this.y = new zh3(this, f1cVar);
        this.H = new ArrayList();
        this.s = new vcc();
        this.w = new tcc();
        alf.q(kj3Var.a == null);
        kj3Var.a = this;
        kj3Var.b = yf3Var;
        kj3Var.g = kj3Var.f;
        this.t0 = true;
        h1c a = f1cVar.a(looper, null);
        this.R = a;
        this.K = new m77(nf3Var, a, new ay3(this, (byte) 17), qj0VarArr.length);
        this.L = new sd7(this, nf3Var, a, jx8Var, yf3Var);
        u8g u8gVar = new u8g((byte) 3);
        this.n = u8gVar;
        Looper p = u8gVar.p();
        this.r = p;
        h1c a2 = f1cVar.a(p, this);
        this.h = a2;
        this.T = new p20(context, p, this);
        a2.c(35, new u0d() {
            @Override
            public final void a(long j2, long j3, ix4 ix4Var, MediaFormat mediaFormat) {
                u0dVar.a(j2, j3, ix4Var, mediaFormat);
                ke4.this.a(j2, j3, ix4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new de4(this)).b();
    }

    public static Pair S(wcc wccVar, je4 je4Var, boolean z, int i, boolean z2, vcc vccVar, tcc tccVar) {
        wcc wccVar2;
        int T;
        wcc wccVar3 = je4Var.a;
        if (!wccVar.p()) {
            if (wccVar3.p()) {
                wccVar2 = wccVar;
            } else {
                wccVar2 = wccVar3;
            }
            try {
                Pair i2 = wccVar2.i(vccVar, tccVar, je4Var.b, je4Var.c);
                if (!wccVar.equals(wccVar2)) {
                    if (wccVar.b(i2.first) != -1) {
                        if (wccVar2.g(i2.first, tccVar).f && wccVar2.m(tccVar.c, vccVar, 0L).m == wccVar2.b(i2.first)) {
                            return wccVar.i(vccVar, tccVar, wccVar.g(i2.first, tccVar).c, je4Var.c);
                        }
                    } else if (z && (T = T(vccVar, tccVar, i, z2, i2.first, wccVar2, wccVar)) != -1) {
                        return wccVar.i(vccVar, tccVar, T, -9223372036854775807L);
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

    public static int T(vcc vccVar, tcc tccVar, int i, boolean z, Object obj, wcc wccVar, wcc wccVar2) {
        vcc vccVar2 = vccVar;
        wcc wccVar3 = wccVar;
        Object obj2 = wccVar3.m(wccVar3.g(obj, tccVar).c, vccVar, 0L).a;
        for (int i2 = 0; i2 < wccVar2.o(); i2++) {
            if (wccVar2.m(i2, vccVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = wccVar3.b(obj);
        int h = wccVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            wcc wccVar4 = wccVar3;
            int d = wccVar4.d(b, tccVar, vccVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = wccVar2.b(wccVar4.l(d));
            i4++;
            wccVar3 = wccVar4;
            b = d;
            vccVar2 = vccVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return wccVar2.f(i3, tccVar, false).c;
    }

    public static boolean x(k77 k77Var) {
        cba[] cbaVarArr;
        long h;
        if (k77Var != null) {
            try {
                jz6 jz6Var = k77Var.a;
                if (!k77Var.e) {
                    jz6Var.k();
                } else {
                    for (cba cbaVar : k77Var.c) {
                        if (cbaVar != null) {
                            cbaVar.g();
                        }
                    }
                }
                if (!k77Var.e) {
                    h = 0;
                } else {
                    h = jz6Var.h();
                }
                if (h != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        k77 k77Var = this.K.i;
        long j = k77Var.g.e;
        if (k77Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        ne4[] ne4VarArr;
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
        nw8 nw8Var = this.b0;
        if (nw8Var.l != z2 || nw8Var.n != i2 || nw8Var.m != i3) {
            this.b0 = nw8Var.e(i3, i2, z2);
            D0(false, false);
            m77 m77Var = this.K;
            for (k77 k77Var = m77Var.i; k77Var != null; k77Var = k77Var.m) {
                for (ne4 ne4Var : (ne4[]) k77Var.o.d) {
                    if (ne4Var != null) {
                        ne4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                nw8 nw8Var2 = this.b0;
                if (nw8Var2.p) {
                    this.b0 = nw8Var2.i(false);
                }
                m77Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            h1c h1cVar = this.h;
            if (i4 == 3) {
                zh3 zh3Var = this.y;
                zh3Var.b = true;
                ((nj2) zh3Var.c).c();
                u0();
                h1cVar.j(2);
            } else if (i4 == 2) {
                h1cVar.j(2);
            }
        }
    }

    public final void B() {
        long h;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!x(this.K.l)) {
            c = false;
        } else {
            k77 k77Var = this.K.l;
            if (!k77Var.e) {
                h = 0;
            } else {
                h = k77Var.a.h();
            }
            long m = m(h);
            k77 k77Var2 = this.K.i;
            if (t0(this.b0.a, k77Var.g.a)) {
                j = this.M.h;
            } else {
                j = -9223372036854775807L;
            }
            jx8 jx8Var = this.O;
            wcc wccVar = this.b0.a;
            fd7 fd7Var = k77Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            nn6 nn6Var = new nn6(jx8Var, wccVar, fd7Var, m, f, this.g0, j);
            c = this.f.c(nn6Var);
            k77 k77Var3 = this.K.i;
            if (!c && k77Var3.e && m < 500000 && this.x > 0) {
                k77Var3.a.n(this.b0.s);
                c = this.f.c(nn6Var);
            }
        }
        this.i0 = c;
        if (c) {
            k77 k77Var4 = this.K.l;
            k77Var4.getClass();
            eo6 eo6Var = new eo6();
            eo6Var.a = this.q0 - k77Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            alf.f(z);
            eo6Var.b = f2;
            long j2 = this.h0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            alf.f(z2);
            eo6Var.c = j2;
            fo6 fo6Var = new fo6(eo6Var);
            if (k77Var4.m == null) {
                z3 = true;
            }
            alf.q(z3);
            k77Var4.a.t(fo6Var);
        }
        x0();
    }

    public final void B0() {
        long j;
        long j2;
        long max;
        long j3;
        float f;
        long k;
        k77 k77Var = this.K.i;
        if (k77Var != null) {
            if (k77Var.e) {
                j = k77Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!k77Var.g()) {
                    this.K.s(k77Var);
                    e();
                    s(false);
                    B();
                }
                P(j, true);
                if (j != this.b0.s) {
                    nw8 nw8Var = this.b0;
                    this.b0 = w(nw8Var.b, j, nw8Var.c, j, true, 5);
                }
            } else {
                zh3 zh3Var = this.y;
                boolean y = y();
                nj2 nj2Var = (nj2) zh3Var.c;
                qj0 qj0Var = (qj0) zh3Var.e;
                if (qj0Var != null && !qj0Var.l() && ((!y || ((qj0) zh3Var.e).n == 2) && (((qj0) zh3Var.e).m() || (!y && !((qj0) zh3Var.e).k())))) {
                    i07 i07Var = (i07) zh3Var.f;
                    i07Var.getClass();
                    long p = i07Var.p();
                    if (zh3Var.a) {
                        if (p < nj2Var.p()) {
                            if (nj2Var.c) {
                                nj2Var.a(nj2Var.p());
                                nj2Var.c = false;
                            }
                        } else {
                            zh3Var.a = false;
                            if (zh3Var.b) {
                                nj2Var.c();
                            }
                        }
                    }
                    nj2Var.a(p);
                    ow8 j4 = i07Var.j();
                    if (!j4.equals((ow8) nj2Var.e)) {
                        nj2Var.b(j4);
                        ((ke4) zh3Var.d).h.c(16, j4).b();
                    }
                } else {
                    zh3Var.a = true;
                    if (zh3Var.b) {
                        nj2Var.c();
                    }
                }
                long p2 = zh3Var.p();
                this.q0 = p2;
                long j5 = p2 - k77Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    nw8 nw8Var2 = this.b0;
                    nw8Var2.a.b(nw8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        w5c.o();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        w5c.o();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z = !this.c0.d;
                    nw8 nw8Var3 = this.b0;
                    this.b0 = w(nw8Var3.b, j5, nw8Var3.c, j5, z, 6);
                } else {
                    nw8 nw8Var4 = this.b0;
                    nw8Var4.s = j5;
                    nw8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            nw8 nw8Var5 = this.b0;
            nw8Var5.r = m(nw8Var5.q);
            nw8 nw8Var6 = this.b0;
            if (nw8Var6.l && nw8Var6.e == 3 && t0(nw8Var6.a, nw8Var6.b)) {
                nw8 nw8Var7 = this.b0;
                float f2 = 1.0f;
                if (nw8Var7.o.a == 1.0f) {
                    wh3 wh3Var = this.M;
                    long j7 = j(nw8Var7.a, nw8Var7.b.a, nw8Var7.s);
                    long j8 = this.b0.r;
                    if (wh3Var.c != -9223372036854775807L) {
                        long j9 = j7 - j8;
                        if (wh3Var.m == -9223372036854775807L) {
                            wh3Var.m = j9;
                            wh3Var.n = 0L;
                        } else {
                            wh3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            wh3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) wh3Var.n) * 0.999f);
                        }
                        if (wh3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - wh3Var.l < 1000) {
                                f2 = wh3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        wh3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (wh3Var.n * 3) + wh3Var.m;
                        if (wh3Var.h > j10) {
                            float X = (float) ayc.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, wh3Var.e, wh3Var.h - (((wh3Var.k - 1.0f) * X) + ((wh3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > k) {
                                    k = j11;
                                }
                            }
                            wh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ayc.k(j7 - (Math.max(0.0f, wh3Var.k - 1.0f) / 1.0E-7f), wh3Var.h, j10);
                            wh3Var.h = k;
                            long j12 = wh3Var.g;
                            if (j12 != -9223372036854775807L && k > j12) {
                                wh3Var.h = j12;
                                k = j12;
                            }
                        }
                        long j13 = j7 - k;
                        if (Math.abs(j13) < wh3Var.a) {
                            wh3Var.k = 1.0f;
                        } else {
                            f2 = ayc.i((f * ((float) j13)) + 1.0f, wh3Var.j, wh3Var.i);
                            wh3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        ow8 ow8Var = new ow8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(ow8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean z;
        boolean z2;
        m77 m77Var = this.K;
        m77Var.p();
        k77 k77Var = m77Var.m;
        if (k77Var != null) {
            jz6 jz6Var = k77Var.a;
            if ((!k77Var.d || k77Var.e) && !jz6Var.f()) {
                wcc wccVar = this.b0.a;
                if (k77Var.e) {
                    jz6Var.v();
                }
                for (xh3 xh3Var : this.f.p.values()) {
                    if (xh3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!k77Var.d) {
                    long j = k77Var.g.b;
                    k77Var.d = true;
                    jz6Var.q(this, j);
                    return;
                }
                eo6 eo6Var = new eo6();
                eo6Var.a = this.q0 - k77Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                alf.f(z);
                eo6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                alf.f(z2);
                eo6Var.c = j2;
                fo6 fo6Var = new fo6(eo6Var);
                if (k77Var.m != null) {
                    z3 = false;
                }
                alf.q(z3);
                jz6Var.t(fo6Var);
            }
        }
    }

    public final void C0(wcc wccVar, fd7 fd7Var, wcc wccVar2, fd7 fd7Var2, long j, boolean z) {
        Object obj;
        ow8 ow8Var;
        boolean t0 = t0(wccVar, fd7Var);
        Object obj2 = fd7Var.a;
        if (!t0) {
            if (fd7Var.c()) {
                ow8Var = ow8.d;
            } else {
                ow8Var = this.b0.o;
            }
            zh3 zh3Var = this.y;
            if (!zh3Var.j().equals(ow8Var)) {
                this.h.i(16);
                zh3Var.b(ow8Var);
                v(this.b0.o, ow8Var.a, false, false);
                return;
            }
            return;
        }
        tcc tccVar = this.w;
        int i = wccVar.g(obj2, tccVar).c;
        vcc vccVar = this.s;
        wccVar.n(i, vccVar);
        m67 m67Var = vccVar.i;
        String str = ayc.a;
        wh3 wh3Var = this.M;
        wh3Var.getClass();
        wh3Var.c = ayc.X(m67Var.a);
        wh3Var.f = ayc.X(m67Var.b);
        wh3Var.g = ayc.X(m67Var.c);
        float f = m67Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        wh3Var.j = f;
        float f2 = m67Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        wh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            wh3Var.c = -9223372036854775807L;
        }
        wh3Var.a();
        if (j != -9223372036854775807L) {
            wh3Var.d = j(wccVar, obj2, j);
            wh3Var.a();
            return;
        }
        Object obj3 = vccVar.a;
        if (!wccVar2.p()) {
            obj = wccVar2.m(wccVar2.g(fd7Var2.a, tccVar).c, vccVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        wh3Var.d = -9223372036854775807L;
        wh3Var.a();
    }

    public final void D(int i) {
        boolean z;
        boolean z2;
        he4 he4Var = this.c0;
        nw8 nw8Var = this.b0;
        boolean z3 = he4Var.a;
        if (he4Var.b != nw8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        he4Var.a = z4;
        he4Var.b = nw8Var;
        if (z4) {
            if (!nw8Var.a.p()) {
                nw8 nw8Var2 = this.b0;
                if (nw8Var2.a.b(nw8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                nw8 nw8Var3 = this.b0;
                alf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", nw8Var3.b.a, nw8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            he4 he4Var2 = this.c0;
            ae4 ae4Var = this.J.b;
            ae4Var.j.f(new j34(ae4Var, he4Var2, (byte) 10));
            this.c0 = new he4(this.b0);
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
        hs9 hs9Var = this.a[i];
        try {
            k77 k77Var = this.K.i;
            k77Var.getClass();
            qj0 d = hs9Var.d(k77Var);
            d.getClass();
            cba cbaVar = d.r;
            cbaVar.getClass();
            cbaVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = hs9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            dy6 dy6Var = this.K.i.o;
            j3e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ix4.d(((ne4[]) dy6Var.d)[i].n())), e);
            dy6 dy6Var2 = new dy6((gs9[]) ((gs9[]) dy6Var.c).clone(), (ne4[]) ((ne4[]) dy6Var.d).clone(), (cnc) dy6Var.e, (y35) dy6Var.f);
            ((gs9[]) dy6Var2.c)[i] = null;
            ((ne4[]) dy6Var2.d)[i] = null;
            f(i);
            k77 k77Var2 = this.K.i;
            k77Var2.a(dy6Var2, this.b0.s, false, new boolean[k77Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new be4(this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(ge4 ge4Var) {
        boolean z;
        wcc b;
        this.c0.a(1);
        int i = ge4Var.a;
        int i2 = ge4Var.b;
        int i3 = ge4Var.c;
        k3b k3bVar = ge4Var.d;
        sd7 sd7Var = this.L;
        ArrayList arrayList = sd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        sd7Var.k = k3bVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((rd7) arrayList.get(min)).d;
            ayc.W(i, i2, i3, arrayList);
            while (min <= max) {
                rd7 rd7Var = (rd7) arrayList.get(min);
                rd7Var.d = i4;
                i4 += rd7Var.a.o.e.o();
                min++;
            }
            b = sd7Var.b();
        } else {
            b = sd7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        N(false, false, false, true);
        yh3 yh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = yh3Var.p;
        long id = Thread.currentThread().getId();
        long j = yh3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        alf.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        yh3Var.q = id;
        jx8 jx8Var = this.O;
        xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
        if (xh3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(jx8Var, obj);
        } else {
            xh3Var.a++;
        }
        xh3 xh3Var2 = (xh3) concurrentHashMap.get(jx8Var);
        xh3Var2.getClass();
        Integer num = (Integer) yh3Var.o.get(jx8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = yh3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        xh3Var2.c = i;
        xh3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        nw8 nw8Var = this.b0;
        boolean z2 = nw8Var.l;
        A0(this.T.c(nw8Var.e, z2), nw8Var.n, nw8Var.m, z2);
        sd7 sd7Var = this.L;
        ArrayList arrayList = sd7Var.c;
        alf.q(!sd7Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            rd7 rd7Var = (rd7) arrayList.get(i3);
            sd7Var.e(rd7Var);
            sd7Var.h.add(rd7Var);
        }
        sd7Var.l = true;
        this.h.j(2);
    }

    public final void J(nw2 nw2Var) {
        x7b x7bVar;
        try {
            N(true, false, true, false);
            K();
            yh3 yh3Var = this.f;
            jx8 jx8Var = this.O;
            ConcurrentHashMap concurrentHashMap = yh3Var.p;
            xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
            if (xh3Var != null) {
                int i = xh3Var.a - 1;
                xh3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jx8Var);
                    yh3Var.d();
                }
            }
            if (yh3Var.p.isEmpty()) {
                yh3Var.q = -1L;
            }
            p20 p20Var = this.T;
            p20Var.c = null;
            p20Var.a();
            p20Var.b(0);
            kj3 kj3Var = this.d;
            if (kj3Var.h != null) {
                alf.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(kj3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (x7bVar = kj3Var.i) != null) {
                x7bVar.e();
                kj3Var.i = null;
            }
            kj3Var.a = null;
            kj3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            nw2Var.e();
        }
    }

    public final void K() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            qj0 qj0Var = this.b[i];
            synchronized (qj0Var.a) {
                qj0Var.M = null;
            }
            hs9 hs9Var = this.a[i];
            qj0 qj0Var2 = hs9Var.a;
            boolean z2 = true;
            if (qj0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            qj0Var2.t();
            hs9Var.e = false;
            qj0 qj0Var3 = hs9Var.c;
            if (qj0Var3 != null) {
                if (qj0Var3.n != 0) {
                    z2 = false;
                }
                alf.q(z2);
                qj0Var3.t();
                hs9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, k3b k3bVar) {
        boolean z = true;
        this.c0.a(1);
        sd7 sd7Var = this.L;
        sd7Var.getClass();
        if (i < 0 || i > i2 || i2 > sd7Var.c.size()) {
            z = false;
        }
        alf.f(z);
        sd7Var.k = k3bVar;
        sd7Var.f(i, i2);
        t(sd7Var.b(), false);
    }

    public final void M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.M():void");
    }

    public final void N(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.N(boolean, boolean, boolean, boolean):void");
    }

    public final void O() {
        boolean z;
        k77 k77Var = this.K.i;
        if (k77Var != null && k77Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void P(long j, boolean z) {
        m77 m77Var;
        long j2;
        hs9[] hs9VarArr;
        ne4[] ne4VarArr;
        k77 k77Var = this.K.i;
        if (k77Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = k77Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((nj2) this.y.c).a(j3);
        for (hs9 hs9Var : this.a) {
            long j4 = this.q0;
            qj0 d = hs9Var.d(k77Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (k77 k77Var2 = m77Var.i; k77Var2 != null; k77Var2 = k77Var2.m) {
            for (ne4 ne4Var : (ne4[]) k77Var2.o.d) {
                if (ne4Var != null) {
                    ne4Var.s();
                }
            }
        }
    }

    public final void Q(wcc wccVar, wcc wccVar2) {
        if (wccVar.p() && wccVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ax2.u(arrayList.get(size));
            throw null;
        }
    }

    @Override
    public final void R(zqa zqaVar) {
        this.h.c(9, (j77) zqaVar).b();
    }

    public final void U(long j) {
        hs9[] hs9VarArr;
        k77 k77Var;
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
        for (hs9 hs9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            qj0 qj0Var = hs9Var.c;
            qj0 qj0Var2 = hs9Var.a;
            if (hs9.k(qj0Var2)) {
                j2 = qj0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (qj0Var != null && qj0Var.n != 0) {
                j2 = Math.min(j2, qj0Var.g(j5, j6));
            }
            j3 = Math.min(j3, ayc.n0(j2));
        }
        if (this.b0.m()) {
            k77 k77Var2 = this.K.i;
            if (k77Var2 != null) {
                k77Var = k77Var2.m;
            } else {
                k77Var = null;
            }
            if (k77Var != null) {
                if ((((float) ayc.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) k77Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        fd7 fd7Var = this.K.i.g.a;
        long X = X(fd7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            nw8 nw8Var = this.b0;
            this.b0 = w(fd7Var, X, nw8Var.c, nw8Var.d, z, 5);
        }
    }

    public final void W(defpackage.je4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.W(je4):void");
    }

    public final long X(fd7 fd7Var, long j, boolean z, boolean z2) {
        m77 m77Var;
        hs9[] hs9VarArr;
        boolean z3;
        hs9[] hs9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        k77 k77Var = this.K.i;
        k77 k77Var2 = k77Var;
        while (k77Var2 != null && !fd7Var.equals(k77Var2.g.a)) {
            k77Var2 = k77Var2.m;
        }
        if (z || k77Var != k77Var2 || (k77Var2 != null && k77Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (k77Var2 != null) {
                while (true) {
                    m77Var = this.K;
                    if (m77Var.i == k77Var2) {
                        break;
                    }
                    m77Var.a();
                }
                m77Var.s(k77Var2);
                k77Var2.p = 1000000000000L;
                alf.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(k77Var2);
            }
        }
        e();
        if (this.X) {
            for (hs9 hs9Var : this.a) {
                if (hs9Var.j() && ((b = hs9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        m77 m77Var2 = this.K;
        if (k77Var2 != null) {
            m77Var2.s(k77Var2);
            if (!k77Var2.e) {
                k77Var2.g = k77Var2.g.b(j, -9223372036854775807L);
            } else if (k77Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && k77Var2.g.a.equals(this.b0.b)) {
                        long j2 = k77Var2.p + j;
                        boolean z5 = true;
                        for (hs9 hs9Var2 : this.a) {
                            if (hs9Var2.j()) {
                                qj0 d = hs9Var2.d(k77Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            jz6 jz6Var = k77Var2.a;
                            long j3 = this.b0.s;
                            jha jhaVar = jha.e;
                            if (jz6Var.i(j3, jhaVar) == k77Var2.a.i(j, jhaVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = k77Var2.a.m(j);
                k77Var2.a.n(j - this.x);
            }
            P(j, z4);
            B();
        } else {
            m77Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(nx8 nx8Var) {
        nx8Var.getClass();
        h1c h1cVar = this.h;
        if (nx8Var.e == this.r) {
            synchronized (nx8Var) {
            }
            try {
                nx8Var.a.d(nx8Var.c, nx8Var.d);
                nx8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                h1cVar.j(2);
                return;
            } catch (Throwable th) {
                nx8Var.a(true);
                throw th;
            }
        }
        h1cVar.c(15, nx8Var).b();
    }

    public final void Z(nx8 nx8Var) {
        Looper looper = nx8Var.e;
        if (!looper.getThread().isAlive()) {
            j3e.g("TAG", "Trying to send message on a dead thread.");
            nx8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new j24(this, nx8Var));
    }

    @Override
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(k77 k77Var) {
        for (int i = 0; i < this.a.length; i++) {
            k77Var.h[i] = true;
        }
    }

    public final void b(fe4 fe4Var, int i) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        if (i == -1) {
            i = sd7Var.c.size();
        }
        t(sd7Var.a(i, fe4Var.a, fe4Var.b), false);
    }

    public final void b0(defpackage.e20 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.b0(e20, boolean):void");
    }

    public final void c() {
        hs9[] hs9VarArr;
        jda jdaVar;
        for (hs9 hs9Var : this.a) {
            if (this.X) {
                jdaVar = this.W;
            } else {
                jdaVar = null;
            }
            hs9Var.a.d(18, jdaVar);
            qj0 qj0Var = hs9Var.c;
            if (qj0Var != null) {
                qj0Var.d(18, jdaVar);
            }
        }
    }

    public final void c0(int i) {
        hs9[] hs9VarArr;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            byte b = qj0Var.b;
            if (b == 1 || b == 2) {
                qj0Var.d(10, Integer.valueOf(i));
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (hs9 hs9Var : this.a) {
                if (hs9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, nw2 nw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (hs9 hs9Var : this.a) {
                    hs9Var.n();
                }
            }
        }
        if (nw2Var != null) {
            nw2Var.e();
        }
    }

    public final void e() {
        hs9[] hs9VarArr;
        boolean z;
        qj0 qj0Var;
        if (this.S && d()) {
            for (hs9 hs9Var : this.a) {
                int c = hs9Var.c();
                zh3 zh3Var = this.y;
                if (hs9Var.g()) {
                    byte b = hs9Var.d;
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
                            qj0Var = hs9Var.a;
                        } catch (RuntimeException e) {
                            j3e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qj0Var = hs9Var.c;
                        qj0Var.getClass();
                    }
                    hs9Var.a(qj0Var, zh3Var);
                    try {
                        hs9Var.l(z);
                    } catch (RuntimeException e2) {
                        j3e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    hs9Var.d = b2;
                }
                this.o0 -= c - hs9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(de4 de4Var) {
        hs9[] hs9VarArr;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 4) {
                qj0Var.d(23, de4Var);
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(23, de4Var);
                }
            }
        }
    }

    public final void f(int i) {
        hs9[] hs9VarArr = this.a;
        int c = hs9VarArr[i].c();
        hs9 hs9Var = hs9VarArr[i];
        qj0 qj0Var = hs9Var.a;
        zh3 zh3Var = this.y;
        hs9Var.a(qj0Var, zh3Var);
        qj0 qj0Var2 = hs9Var.c;
        if (qj0Var2 != null) {
            byte b = hs9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            hs9Var.a(qj0Var2, zh3Var);
            hs9Var.l(false);
            if (z) {
                qj0 qj0Var3 = hs9Var.a;
                qj0Var2.getClass();
                qj0Var2.d(17, qj0Var3);
            }
        }
        hs9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(fe4 fe4Var) {
        this.c0.a(1);
        int i = fe4Var.c;
        k3b k3bVar = fe4Var.b;
        ArrayList arrayList = fe4Var.a;
        if (i != -1) {
            this.p0 = new je4(new sx8(arrayList, k3bVar), fe4Var.c, fe4Var.d);
        }
        sd7 sd7Var = this.L;
        ArrayList arrayList2 = sd7Var.c;
        sd7Var.f(0, arrayList2.size());
        t(sd7Var.a(arrayList2.size(), arrayList, k3bVar), false);
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.g():void");
    }

    public final void g0(boolean z) {
        this.e0 = z;
        O();
        if (this.f0 && y()) {
            V(true);
            s(false);
        }
    }

    public final void h(k77 k77Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        hs9 hs9Var = this.a[i];
        boolean j2 = hs9Var.j();
        qj0 qj0Var = hs9Var.a;
        if (!j2) {
            if (k77Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            dy6 dy6Var = k77Var.o;
            gs9 gs9Var = ((gs9[]) dy6Var.c)[i];
            ne4 ne4Var = ((ne4[]) dy6Var.d)[i];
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
            cba cbaVar = k77Var.c[i];
            long j3 = k77Var.p;
            fd7 fd7Var = k77Var.g.a;
            qj0 qj0Var2 = hs9Var.c;
            if (ne4Var != null) {
                i2 = ne4Var.length();
            } else {
                i2 = 0;
            }
            ix4[] ix4VarArr = new ix4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                ne4Var.getClass();
                ix4VarArr[i3] = ne4Var.i(i3);
            }
            byte b = hs9Var.d;
            zh3 zh3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                hs9Var.f = true;
                qj0Var2.getClass();
                if (qj0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                alf.q(z6);
                qj0Var2.d = gs9Var;
                qj0Var2.K = fd7Var;
                qj0Var2.n = (byte) 1;
                qj0Var2.q(z4, z2);
                qj0Var2.C(ix4VarArr, cbaVar, j, j3, fd7Var);
                qj0Var2.D(j, z4, true);
                zh3Var.f(qj0Var2);
            } else {
                hs9Var.e = true;
                if (qj0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                alf.q(z5);
                qj0Var.d = gs9Var;
                qj0Var.K = fd7Var;
                qj0Var.n = (byte) 1;
                qj0Var.q(z4, z2);
                qj0Var.C(ix4VarArr, cbaVar, j, j3, fd7Var);
                qj0Var.D(j, z4, true);
                zh3Var.f(qj0Var);
            }
            ee4 ee4Var = new ee4(this);
            qj0 d = hs9Var.d(k77Var);
            d.getClass();
            d.d(11, ee4Var);
            if (z3 && z2) {
                hs9Var.p();
            }
        }
    }

    public final void h0(ow8 ow8Var) {
        this.h.i(16);
        zh3 zh3Var = this.y;
        zh3Var.b(ow8Var);
        ow8 j = zh3Var.j();
        v(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        h1c h1cVar;
        int i;
        k77 k77Var;
        fd7 fd7Var;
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
                    W((je4) message.obj);
                    break;
                case 4:
                    h0((ow8) message.obj);
                    break;
                case 5:
                    this.V = (jha) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((nw2) message.obj);
                    return true;
                case 8:
                    u((j77) message.obj);
                    break;
                case 9:
                    p((j77) message.obj);
                    break;
                case 10:
                    this.d.i((anc) message.obj);
                    M();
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
                    d0(z3, (nw2) message.obj);
                    break;
                case 14:
                    Y((nx8) message.obj);
                    break;
                case 15:
                    Z((nx8) message.obj);
                    break;
                case 16:
                    ow8 ow8Var = (ow8) message.obj;
                    v(ow8Var, ow8Var.a, true, false);
                    break;
                case 17:
                    f0((fe4) message.obj);
                    break;
                case 18:
                    b((fe4) message.obj, message.arg1);
                    break;
                case 19:
                    H((ge4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (k3b) message.obj);
                    break;
                case 21:
                    n0((k3b) message.obj);
                    break;
                case 22:
                    G();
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
                    M();
                    V(true);
                    break;
                case 26:
                    M();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((ld4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (nw2) pair.second);
                    break;
                case 31:
                    e20 e20Var = (e20) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(e20Var, z6);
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
                    p0((u0d) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    je4 je4Var = this.Z;
                    if (je4Var != null) {
                        W(je4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((jda) message.obj);
                    break;
                case 39:
                    e0((de4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (bf8 e) {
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
                q(e, i3);
            }
            i3 = i2;
            q(e, i3);
        } catch (ey3 e2) {
            q(e2, e2.a);
        } catch (fk0 e3) {
            q(e3, 1002);
        } catch (RuntimeException e4) {
            jd4 jd4Var = new jd4(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1004);
            j3e.e("ExoPlayerImplInternal", "Playback error", jd4Var);
            v0(true, false);
            this.b0 = this.b0.f(jd4Var);
        } catch (pc3 e5) {
            q(e5, e5.a);
        } catch (IOException e6) {
            q(e6, 2000);
        } catch (jd4 e7) {
            e = e7;
            byte b2 = e.d;
            m77 m77Var = this.K;
            if (b2 == 1 && e.r == null) {
                hs9 hs9Var = this.a[e.f];
                k77 k77Var2 = m77Var.i;
                while (true) {
                    if (k77Var2 != null) {
                        if (hs9Var.i(k77Var2)) {
                            break;
                        }
                        k77Var2 = k77Var2.m;
                    } else {
                        k77Var2 = m77Var.d();
                        break;
                    }
                }
                if (k77Var2 != null) {
                    e = e.a(k77Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            h1c h1cVar2 = this.h;
            if (b3 == 1 && (fd7Var = e.r) != null && z(i5, fd7Var)) {
                this.y0 = true;
                e();
                k77 k = m77Var.k(i5);
                k77 k77Var3 = m77Var.i;
                if (k77Var3 != k) {
                    while (k77Var3 != null) {
                        k77 k77Var4 = k77Var3.m;
                        if (k77Var4 == k) {
                            break;
                        }
                        k77Var3 = k77Var4;
                    }
                }
                m77Var.s(k77Var3);
                if (this.b0.e != 4) {
                    B();
                    h1cVar2.j(2);
                }
            } else {
                jd4 jd4Var2 = this.u0;
                if (jd4Var2 != null) {
                    jd4Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && m77Var.i != m77Var.f()) {
                    k77 k77Var5 = m77Var.i;
                    while (true) {
                        if (k77Var5 != null) {
                            if (k77Var5.g.a.equals(e.r)) {
                                break;
                            }
                            k77Var5 = k77Var5.m;
                        } else {
                            k77Var5 = m77Var.d();
                            break;
                        }
                    }
                    while (true) {
                        k77Var = m77Var.i;
                        if (k77Var == k77Var5) {
                            break;
                        }
                        m77Var.a();
                    }
                    alf.k(k77Var);
                    D(message.what);
                    l77 l77Var = k77Var.g;
                    fd7 fd7Var2 = l77Var.a;
                    long j = l77Var.b;
                    h1cVar = h1cVar2;
                    this.b0 = w(fd7Var2, j, l77Var.d, j, true, 0);
                } else {
                    h1cVar = h1cVar2;
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    j3e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    g1c c = h1cVar.c(25, e);
                    Handler handler = h1cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    j3e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        hs9[] hs9VarArr;
        ke4 ke4Var;
        long j2;
        alf.q(!y());
        k77 d = this.K.d();
        dy6 dy6Var = d.o;
        int i = 0;
        while (true) {
            hs9VarArr = this.a;
            if (i >= hs9VarArr.length) {
                break;
            }
            if (!dy6Var.r(i)) {
                hs9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < hs9VarArr.length) {
            if (dy6Var.r(i2) && !hs9VarArr[i2].i(d)) {
                ke4Var = this;
                j2 = j;
                ke4Var.h(d, i2, zArr[i2], j2);
            } else {
                ke4Var = this;
                j2 = j;
            }
            i2++;
            this = ke4Var;
            j = j2;
        }
    }

    public final void i0(ld4 ld4Var) {
        this.w0 = ld4Var;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.getClass();
        ld4Var.getClass();
        if (!m77Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < m77Var.q.size(); i++) {
                ((k77) m77Var.q.get(i)).i();
            }
            m77Var.q = arrayList;
            m77Var.m = null;
            m77Var.p();
        }
    }

    public final long j(wcc wccVar, Object obj, long j) {
        tcc tccVar = this.w;
        int i = wccVar.g(obj, tccVar).c;
        vcc vccVar = this.s;
        wccVar.n(i, vccVar);
        if (vccVar.e == -9223372036854775807L || !vccVar.a() || !vccVar.h) {
            return -9223372036854775807L;
        }
        return ayc.X(ayc.G(vccVar.f) - vccVar.e) - (j + tccVar.e);
    }

    public final void j0(int i) {
        this.j0 = i;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.g = i;
        int w = m77Var.w(wccVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(wcc wccVar) {
        long j = 0;
        if (wccVar.p()) {
            return Pair.create(nw8.u, 0L);
        }
        int a = wccVar.a(this.k0);
        Pair i = wccVar.i(this.s, this.w, a, -9223372036854775807L);
        fd7 u = this.K.u(this.b0, wccVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            tcc tccVar = this.w;
            wccVar.g(obj, tccVar);
            if (u.c == tccVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            je4 je4Var = this.Z;
            h1c h1cVar = this.h;
            if (je4Var != null && this.Y && !h1cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new n53(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            h1cVar.i(37);
            je4 je4Var2 = this.Z;
            if (je4Var2 != null) {
                W(je4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(k77 k77Var, int i) {
        if (k77Var == null) {
            return 0L;
        }
        if (k77Var.e) {
            hs9[] hs9VarArr = this.a;
            if (hs9VarArr[i].i(k77Var)) {
                qj0 d = hs9VarArr[i].d(k77Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return k77Var.p;
    }

    public final void l0(jda jdaVar) {
        this.W = jdaVar;
        c();
    }

    public final long m(long j) {
        k77 k77Var = this.K.l;
        if (k77Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - k77Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        wcc wccVar = this.b0.a;
        m77 m77Var = this.K;
        m77Var.h = z;
        int w = m77Var.w(wccVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        nw8 nw8Var = this.b0;
        A0(i, nw8Var.n, nw8Var.m, nw8Var.l);
    }

    public final void n0(k3b k3bVar) {
        this.c0.a(1);
        sd7 sd7Var = this.L;
        int size = sd7Var.c.size();
        if (k3bVar.c() != size) {
            k3bVar = k3bVar.a().b(0, size);
        }
        sd7Var.k = k3bVar;
        t(sd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        nw8 nw8Var = this.b0;
        if (nw8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && nw8Var.p) {
                nw8Var = nw8Var.i(false);
                this.b0 = nw8Var;
            }
            this.b0 = nw8Var.h(i);
        }
    }

    public final void p(j77 j77Var) {
        m77 m77Var = this.K;
        k77 k77Var = m77Var.l;
        if (k77Var != null && k77Var.a == j77Var) {
            m77Var.r(this.q0);
            B();
            return;
        }
        k77 k77Var2 = m77Var.m;
        if (k77Var2 != null && k77Var2.a == j77Var) {
            C();
        }
    }

    public final void p0(u0d u0dVar) {
        hs9[] hs9VarArr;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            byte b = qj0Var.b;
            if (b == 2 || b == 4) {
                qj0Var.d(7, u0dVar);
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(7, u0dVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        jd4 jd4Var = new jd4(0, iOException, i);
        k77 k77Var = this.K.i;
        if (k77Var != null) {
            jd4Var = jd4Var.a(k77Var.g.a);
        }
        j3e.e("ExoPlayerImplInternal", "Playback error", jd4Var);
        v0(false, false);
        this.b0 = this.b0.f(jd4Var);
    }

    public final void q0(Object obj, nw2 nw2Var) {
        hs9[] hs9VarArr;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 2) {
                byte b = hs9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    qj0Var.d(1, obj);
                } else {
                    qj0 qj0Var2 = hs9Var.c;
                    qj0Var2.getClass();
                    qj0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (nw2Var != null) {
            nw2Var.e();
        }
    }

    @Override
    public final void r(j77 j77Var) {
        this.h.c(8, j77Var).b();
    }

    public final void r0(float f) {
        hs9[] hs9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.a;
            if (qj0Var.b == 1) {
                qj0Var.d(2, Float.valueOf(f2));
                qj0 qj0Var2 = hs9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        fd7 fd7Var;
        long d;
        k77 k77Var = this.K.l;
        if (k77Var == null) {
            fd7Var = this.b0.b;
        } else {
            fd7Var = k77Var.g.a;
        }
        boolean equals = this.b0.k.equals(fd7Var);
        if (!equals) {
            this.b0 = this.b0.c(fd7Var);
        }
        nw8 nw8Var = this.b0;
        if (k77Var == null) {
            d = nw8Var.s;
        } else {
            d = k77Var.d();
        }
        nw8Var.q = d;
        nw8 nw8Var2 = this.b0;
        nw8Var2.r = m(nw8Var2.q);
        if ((!equals || z) && k77Var != null && k77Var.e) {
            y0(k77Var.g.a, k77Var.o);
        }
    }

    public final boolean s0() {
        nw8 nw8Var = this.b0;
        if (nw8Var.l && nw8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.wcc r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.t(wcc, boolean):void");
    }

    public final boolean t0(wcc wccVar, fd7 fd7Var) {
        if (!fd7Var.c() && !wccVar.p()) {
            int i = wccVar.g(fd7Var.a, this.w).c;
            vcc vccVar = this.s;
            wccVar.n(i, vccVar);
            if (vccVar.a() && vccVar.h && vccVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(j77 j77Var) {
        k77 k77Var;
        ke4 ke4Var;
        m77 m77Var = this.K;
        k77 k77Var2 = m77Var.l;
        zh3 zh3Var = this.y;
        if (k77Var2 != null && k77Var2.a == j77Var) {
            k77Var2.getClass();
            if (!k77Var2.e) {
                float f = zh3Var.j().a;
                nw8 nw8Var = this.b0;
                k77Var2.f(f, nw8Var.a, nw8Var.l);
            }
            y0(k77Var2.g.a, k77Var2.o);
            if (k77Var2 == m77Var.i) {
                P(k77Var2.g.b, true);
                alf.q(!y());
                i(m77Var.d().e(), new boolean[this.a.length]);
                a0(k77Var2);
                nw8 nw8Var2 = this.b0;
                fd7 fd7Var = nw8Var2.b;
                long j = k77Var2.g.b;
                ke4Var = this;
                ke4Var.b0 = w(fd7Var, j, nw8Var2.c, j, false, 5);
            } else {
                ke4Var = this;
            }
            ke4Var.B();
            return;
        }
        int i = 0;
        while (true) {
            if (i < m77Var.q.size()) {
                k77Var = (k77) m77Var.q.get(i);
                if (k77Var.a == j77Var) {
                    break;
                }
                i++;
            } else {
                k77Var = null;
                break;
            }
        }
        if (k77Var != null) {
            alf.q(!k77Var.e);
            float f2 = zh3Var.j().a;
            nw8 nw8Var3 = this.b0;
            k77Var.f(f2, nw8Var3.a, nw8Var3.l);
            k77 k77Var3 = m77Var.m;
            if (k77Var3 != null && k77Var3.a == j77Var) {
                C();
            }
        }
    }

    public final void u0() {
        k77 k77Var = this.K.i;
        if (k77Var != null) {
            dy6 dy6Var = k77Var.o;
            int i = 0;
            while (true) {
                hs9[] hs9VarArr = this.a;
                if (i < hs9VarArr.length) {
                    if (dy6Var.r(i)) {
                        hs9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ow8 ow8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(ow8Var);
        }
        float f2 = ow8Var.a;
        k77 k77Var = this.K.i;
        while (true) {
            i = 0;
            if (k77Var == null) {
                break;
            }
            ne4[] ne4VarArr = (ne4[]) k77Var.o.d;
            int length = ne4VarArr.length;
            while (i < length) {
                ne4 ne4Var = ne4VarArr[i];
                if (ne4Var != null) {
                    ne4Var.q(f2);
                }
                i++;
            }
            k77Var = k77Var.m;
        }
        hs9[] hs9VarArr = this.a;
        int length2 = hs9VarArr.length;
        while (i < length2) {
            hs9 hs9Var = hs9VarArr[i];
            float f3 = ow8Var.a;
            hs9Var.a.E(f, f3);
            qj0 qj0Var = hs9Var.c;
            if (qj0Var != null) {
                qj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.l0) {
            z3 = false;
        } else {
            z3 = true;
        }
        N(z3, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        yh3 yh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = yh3Var.p;
        jx8 jx8Var = this.O;
        xh3 xh3Var = (xh3) concurrentHashMap.get(jx8Var);
        if (xh3Var != null) {
            int i = xh3Var.a - 1;
            xh3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jx8Var);
                yh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final nw8 w(fd7 fd7Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        zq9 zq9Var;
        k77 k77Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && fd7Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        O();
        nw8 nw8Var = this.b0;
        smc smcVar = nw8Var.h;
        dy6 dy6Var = nw8Var.i;
        List list = nw8Var.j;
        if (this.L.l) {
            k77 k77Var2 = this.K.i;
            if (k77Var2 == null) {
                smcVar = smc.d;
                dy6Var = this.e;
            } else {
                smcVar = k77Var2.n;
                dy6Var = k77Var2.o;
            }
            ne4[] ne4VarArr = (ne4[]) dy6Var.d;
            ?? u06Var = new u06(4);
            boolean z6 = false;
            for (ne4 ne4Var : ne4VarArr) {
                if (ne4Var != null) {
                    qt7 qt7Var = ne4Var.i(0).m;
                    if (qt7Var == null) {
                        u06Var.c(new qt7(new ot7[0]));
                    } else {
                        u06Var.c(qt7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                zq9Var = u06Var.g();
            } else {
                bw4 bw4Var = b16.b;
                zq9Var = zq9.e;
            }
            list = zq9Var;
            if (k77Var2 != null) {
                l77 l77Var = k77Var2.g;
                if (l77Var.d != j2) {
                    k77Var2.g = l77Var.a(j2);
                }
            }
            hs9[] hs9VarArr = this.a;
            if (!y() && (k77Var = this.K.i) != null) {
                dy6 dy6Var2 = k77Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < hs9VarArr.length) {
                        if (dy6Var2.r(i2)) {
                            if (hs9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((gs9[]) dy6Var2.c)[i2].a != 0) {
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
        } else if (!fd7Var.equals(nw8Var.b)) {
            smcVar = smc.d;
            dy6Var = this.e;
            bw4 bw4Var2 = b16.b;
            list = zq9.e;
        }
        dy6 dy6Var3 = dy6Var;
        List list2 = list;
        smc smcVar2 = smcVar;
        if (z) {
            he4 he4Var = this.c0;
            if (he4Var.d && he4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                alf.f(z3);
            } else {
                he4Var.a = true;
                he4Var.d = true;
                he4Var.e = i;
            }
        }
        nw8 nw8Var2 = this.b0;
        return nw8Var2.d(fd7Var, j, j2, j3, m(nw8Var2.q), smcVar2, dy6Var3, list2);
    }

    public final void w0() {
        hs9[] hs9VarArr;
        zh3 zh3Var = this.y;
        zh3Var.b = false;
        nj2 nj2Var = (nj2) zh3Var.c;
        if (nj2Var.c) {
            nj2Var.a(nj2Var.p());
            nj2Var.c = false;
        }
        for (hs9 hs9Var : this.a) {
            qj0 qj0Var = hs9Var.c;
            qj0 qj0Var2 = hs9Var.a;
            if (hs9.k(qj0Var2)) {
                hs9.b(qj0Var2);
            }
            if (qj0Var != null && qj0Var.n != 0) {
                hs9.b(qj0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        k77 k77Var = this.K.l;
        if (!this.i0 && (k77Var == null || !k77Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        nw8 nw8Var = this.b0;
        if (z != nw8Var.g) {
            this.b0 = nw8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            m77 m77Var = this.K;
            if (m77Var.i != m77Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.fd7 r9, defpackage.dy6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.y0(fd7, dy6):void");
    }

    public final boolean z(int i, fd7 fd7Var) {
        m77 m77Var = this.K;
        k77 k77Var = m77Var.k[i];
        if (k77Var != null && k77Var.g.a.equals(fd7Var)) {
            return this.a[i].h(m77Var.k[i]);
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        sd7 sd7Var = this.L;
        sd7Var.getClass();
        ArrayList arrayList = sd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        alf.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((rd7) arrayList.get(i3)).a.t((s67) list.get(i3 - i));
        }
        t(sd7Var.b(), false);
    }
}
