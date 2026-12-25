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
public final class ie4 implements Handler.Callback, t67, izc {
    public static final long A0 = swc.n0(10000);
    public final ArrayList H;
    public final yzb I;
    public final od4 J;
    public final x67 K;
    public final dd7 L;
    public final uh3 M;
    public final short N;
    public final jw8 O;
    public final boolean P;
    public final lf3 Q;
    public final a0c R;
    public final boolean S;
    public final p20 T;
    public boolean U;
    public jga V;
    public jca W;
    public boolean X;
    public boolean Y;
    public he4 Z;
    public final hr9[] a;
    public int a0;
    public final qj0[] b;
    public nv8 b0;
    public final boolean[] c;
    public fe4 c0;
    public final ij3 d;
    public boolean d0;
    public final rlc e;
    public boolean e0;
    public final wh3 f;
    public boolean f0;
    public boolean g0;
    public final a0c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final l7g n;
    public boolean n0;
    public int o0;
    public he4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final kbc s;
    public int s0;
    public boolean t0;
    public hd4 u0;
    public long v0;
    public final ibc w;
    public jd4 w0;
    public final long x;
    public long x0;
    public final xh3 y;
    public boolean y0;
    public float z0;

    public ie4(Context context, qj0[] qj0VarArr, qj0[] qj0VarArr2, ij3 ij3Var, rlc rlcVar, wh3 wh3Var, wf3 wf3Var, int i, boolean z, lf3 lf3Var, jga jgaVar, uh3 uh3Var, long j, boolean z2, Looper looper, yzb yzbVar, od4 od4Var, jw8 jw8Var, final izc izcVar, boolean z3) {
        jd4 jd4Var = jd4.a;
        this.x0 = -9223372036854775807L;
        this.J = od4Var;
        this.d = ij3Var;
        this.e = rlcVar;
        this.f = wh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = jgaVar;
        this.M = uh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = yzbVar;
        this.O = jw8Var;
        this.w0 = jd4Var;
        this.Q = lf3Var;
        this.z0 = 1.0f;
        this.W = jca.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = wh3Var.n;
        hbc hbcVar = lbc.a;
        nv8 k = nv8.k(rlcVar);
        this.b0 = k;
        this.c0 = new fe4(k);
        this.b = new qj0[qj0VarArr.length];
        this.c = new boolean[qj0VarArr.length];
        ij3Var.getClass();
        this.a = new hr9[qj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qj0VarArr.length; i2++) {
            qj0 qj0Var = qj0VarArr[i2];
            qj0Var.e = i2;
            qj0Var.f = jw8Var;
            qj0Var.h = yzbVar;
            this.b[i2] = qj0Var;
            qj0 qj0Var2 = this.b[i2];
            synchronized (qj0Var2.a) {
                qj0Var2.M = ij3Var;
            }
            qj0 qj0Var3 = qj0VarArr2[i2];
            if (qj0Var3 != null) {
                qj0Var3.e = i2;
                qj0Var3.f = jw8Var;
                qj0Var3.h = yzbVar;
                z4 = true;
            }
            this.a[i2] = new hr9(qj0VarArr[i2], qj0Var3, i2);
        }
        this.S = z4;
        this.y = new xh3(this, yzbVar);
        this.H = new ArrayList();
        this.s = new kbc();
        this.w = new ibc();
        tjf.q(ij3Var.a == null);
        ij3Var.a = this;
        ij3Var.b = wf3Var;
        ij3Var.g = ij3Var.f;
        this.t0 = true;
        a0c a = yzbVar.a(looper, null);
        this.R = a;
        this.K = new x67(lf3Var, a, new yx3(this, (byte) 17), qj0VarArr.length);
        this.L = new dd7(this, lf3Var, a, jw8Var, wf3Var);
        l7g l7gVar = new l7g((byte) 3);
        this.n = l7gVar;
        Looper p = l7gVar.p();
        this.r = p;
        a0c a2 = yzbVar.a(p, this);
        this.h = a2;
        this.T = new p20(context, p, this);
        a2.c(35, new izc() {
            @Override
            public final void a(long j2, long j3, gx4 gx4Var, MediaFormat mediaFormat) {
                izcVar.a(j2, j3, gx4Var, mediaFormat);
                ie4.this.a(j2, j3, gx4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new be4(this)).b();
    }

    public static Pair S(lbc lbcVar, he4 he4Var, boolean z, int i, boolean z2, kbc kbcVar, ibc ibcVar) {
        lbc lbcVar2;
        int T;
        lbc lbcVar3 = he4Var.a;
        if (!lbcVar.p()) {
            if (lbcVar3.p()) {
                lbcVar2 = lbcVar;
            } else {
                lbcVar2 = lbcVar3;
            }
            try {
                Pair i2 = lbcVar2.i(kbcVar, ibcVar, he4Var.b, he4Var.c);
                if (!lbcVar.equals(lbcVar2)) {
                    if (lbcVar.b(i2.first) != -1) {
                        if (lbcVar2.g(i2.first, ibcVar).f && lbcVar2.m(ibcVar.c, kbcVar, 0L).m == lbcVar2.b(i2.first)) {
                            return lbcVar.i(kbcVar, ibcVar, lbcVar.g(i2.first, ibcVar).c, he4Var.c);
                        }
                    } else if (z && (T = T(kbcVar, ibcVar, i, z2, i2.first, lbcVar2, lbcVar)) != -1) {
                        return lbcVar.i(kbcVar, ibcVar, T, -9223372036854775807L);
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

    public static int T(kbc kbcVar, ibc ibcVar, int i, boolean z, Object obj, lbc lbcVar, lbc lbcVar2) {
        kbc kbcVar2 = kbcVar;
        lbc lbcVar3 = lbcVar;
        Object obj2 = lbcVar3.m(lbcVar3.g(obj, ibcVar).c, kbcVar, 0L).a;
        for (int i2 = 0; i2 < lbcVar2.o(); i2++) {
            if (lbcVar2.m(i2, kbcVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = lbcVar3.b(obj);
        int h = lbcVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            lbc lbcVar4 = lbcVar3;
            int d = lbcVar4.d(b, ibcVar, kbcVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = lbcVar2.b(lbcVar4.l(d));
            i4++;
            lbcVar3 = lbcVar4;
            b = d;
            kbcVar2 = kbcVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return lbcVar2.f(i3, ibcVar, false).c;
    }

    public static boolean x(v67 v67Var) {
        caa[] caaVarArr;
        long h;
        if (v67Var != null) {
            try {
                uy6 uy6Var = v67Var.a;
                if (!v67Var.e) {
                    uy6Var.k();
                } else {
                    for (caa caaVar : v67Var.c) {
                        if (caaVar != null) {
                            caaVar.g();
                        }
                    }
                }
                if (!v67Var.e) {
                    h = 0;
                } else {
                    h = uy6Var.h();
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
        v67 v67Var = this.K.i;
        long j = v67Var.g.e;
        if (v67Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        le4[] le4VarArr;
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
        nv8 nv8Var = this.b0;
        if (nv8Var.l != z2 || nv8Var.n != i2 || nv8Var.m != i3) {
            this.b0 = nv8Var.e(i3, i2, z2);
            D0(false, false);
            x67 x67Var = this.K;
            for (v67 v67Var = x67Var.i; v67Var != null; v67Var = v67Var.m) {
                for (le4 le4Var : (le4[]) v67Var.o.d) {
                    if (le4Var != null) {
                        le4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                nv8 nv8Var2 = this.b0;
                if (nv8Var2.p) {
                    this.b0 = nv8Var2.i(false);
                }
                x67Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            a0c a0cVar = this.h;
            if (i4 == 3) {
                xh3 xh3Var = this.y;
                xh3Var.b = true;
                ((lj2) xh3Var.c).c();
                u0();
                a0cVar.j(2);
            } else if (i4 == 2) {
                a0cVar.j(2);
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
            v67 v67Var = this.K.l;
            if (!v67Var.e) {
                h = 0;
            } else {
                h = v67Var.a.h();
            }
            long m = m(h);
            v67 v67Var2 = this.K.i;
            if (t0(this.b0.a, v67Var.g.a)) {
                j = this.M.h;
            } else {
                j = -9223372036854775807L;
            }
            jw8 jw8Var = this.O;
            lbc lbcVar = this.b0.a;
            qc7 qc7Var = v67Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            kn6 kn6Var = new kn6(jw8Var, lbcVar, qc7Var, m, f, this.g0, j);
            c = this.f.c(kn6Var);
            v67 v67Var3 = this.K.i;
            if (!c && v67Var3.e && m < 500000 && this.x > 0) {
                v67Var3.a.n(this.b0.s);
                c = this.f.c(kn6Var);
            }
        }
        this.i0 = c;
        if (c) {
            v67 v67Var4 = this.K.l;
            v67Var4.getClass();
            bo6 bo6Var = new bo6();
            bo6Var.a = this.q0 - v67Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            tjf.f(z);
            bo6Var.b = f2;
            long j2 = this.h0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            tjf.f(z2);
            bo6Var.c = j2;
            co6 co6Var = new co6(bo6Var);
            if (v67Var4.m == null) {
                z3 = true;
            }
            tjf.q(z3);
            v67Var4.a.t(co6Var);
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
        v67 v67Var = this.K.i;
        if (v67Var != null) {
            if (v67Var.e) {
                j = v67Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!v67Var.g()) {
                    this.K.s(v67Var);
                    e();
                    s(false);
                    B();
                }
                P(j, true);
                if (j != this.b0.s) {
                    nv8 nv8Var = this.b0;
                    this.b0 = w(nv8Var.b, j, nv8Var.c, j, true, 5);
                }
            } else {
                xh3 xh3Var = this.y;
                boolean y = y();
                lj2 lj2Var = (lj2) xh3Var.c;
                qj0 qj0Var = (qj0) xh3Var.e;
                if (qj0Var != null && !qj0Var.l() && ((!y || ((qj0) xh3Var.e).n == 2) && (((qj0) xh3Var.e).m() || (!y && !((qj0) xh3Var.e).k())))) {
                    tz6 tz6Var = (tz6) xh3Var.f;
                    tz6Var.getClass();
                    long p = tz6Var.p();
                    if (xh3Var.a) {
                        if (p < lj2Var.p()) {
                            if (lj2Var.c) {
                                lj2Var.a(lj2Var.p());
                                lj2Var.c = false;
                            }
                        } else {
                            xh3Var.a = false;
                            if (xh3Var.b) {
                                lj2Var.c();
                            }
                        }
                    }
                    lj2Var.a(p);
                    ov8 j4 = tz6Var.j();
                    if (!j4.equals((ov8) lj2Var.e)) {
                        lj2Var.b(j4);
                        ((ie4) xh3Var.d).h.c(16, j4).b();
                    }
                } else {
                    xh3Var.a = true;
                    if (xh3Var.b) {
                        lj2Var.c();
                    }
                }
                long p2 = xh3Var.p();
                this.q0 = p2;
                long j5 = p2 - v67Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    nv8 nv8Var2 = this.b0;
                    nv8Var2.a.b(nv8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        qac.n();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        qac.n();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z = !this.c0.d;
                    nv8 nv8Var3 = this.b0;
                    this.b0 = w(nv8Var3.b, j5, nv8Var3.c, j5, z, 6);
                } else {
                    nv8 nv8Var4 = this.b0;
                    nv8Var4.s = j5;
                    nv8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            nv8 nv8Var5 = this.b0;
            nv8Var5.r = m(nv8Var5.q);
            nv8 nv8Var6 = this.b0;
            if (nv8Var6.l && nv8Var6.e == 3 && t0(nv8Var6.a, nv8Var6.b)) {
                nv8 nv8Var7 = this.b0;
                float f2 = 1.0f;
                if (nv8Var7.o.a == 1.0f) {
                    uh3 uh3Var = this.M;
                    long j7 = j(nv8Var7.a, nv8Var7.b.a, nv8Var7.s);
                    long j8 = this.b0.r;
                    if (uh3Var.c != -9223372036854775807L) {
                        long j9 = j7 - j8;
                        if (uh3Var.m == -9223372036854775807L) {
                            uh3Var.m = j9;
                            uh3Var.n = 0L;
                        } else {
                            uh3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            uh3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) uh3Var.n) * 0.999f);
                        }
                        if (uh3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - uh3Var.l < 1000) {
                                f2 = uh3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        uh3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (uh3Var.n * 3) + uh3Var.m;
                        if (uh3Var.h > j10) {
                            float X = (float) swc.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, uh3Var.e, uh3Var.h - (((uh3Var.k - 1.0f) * X) + ((uh3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > k) {
                                    k = j11;
                                }
                            }
                            uh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = swc.k(j7 - (Math.max(0.0f, uh3Var.k - 1.0f) / 1.0E-7f), uh3Var.h, j10);
                            uh3Var.h = k;
                            long j12 = uh3Var.g;
                            if (j12 != -9223372036854775807L && k > j12) {
                                uh3Var.h = j12;
                                k = j12;
                            }
                        }
                        long j13 = j7 - k;
                        if (Math.abs(j13) < uh3Var.a) {
                            uh3Var.k = 1.0f;
                        } else {
                            f2 = swc.i((f * ((float) j13)) + 1.0f, uh3Var.j, uh3Var.i);
                            uh3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        ov8 ov8Var = new ov8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(ov8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean z;
        boolean z2;
        x67 x67Var = this.K;
        x67Var.p();
        v67 v67Var = x67Var.m;
        if (v67Var != null) {
            uy6 uy6Var = v67Var.a;
            if ((!v67Var.d || v67Var.e) && !uy6Var.f()) {
                lbc lbcVar = this.b0.a;
                if (v67Var.e) {
                    uy6Var.v();
                }
                for (vh3 vh3Var : this.f.p.values()) {
                    if (vh3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!v67Var.d) {
                    long j = v67Var.g.b;
                    v67Var.d = true;
                    uy6Var.q(this, j);
                    return;
                }
                bo6 bo6Var = new bo6();
                bo6Var.a = this.q0 - v67Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                tjf.f(z);
                bo6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                tjf.f(z2);
                bo6Var.c = j2;
                co6 co6Var = new co6(bo6Var);
                if (v67Var.m != null) {
                    z3 = false;
                }
                tjf.q(z3);
                uy6Var.t(co6Var);
            }
        }
    }

    public final void C0(lbc lbcVar, qc7 qc7Var, lbc lbcVar2, qc7 qc7Var2, long j, boolean z) {
        Object obj;
        ov8 ov8Var;
        boolean t0 = t0(lbcVar, qc7Var);
        Object obj2 = qc7Var.a;
        if (!t0) {
            if (qc7Var.c()) {
                ov8Var = ov8.d;
            } else {
                ov8Var = this.b0.o;
            }
            xh3 xh3Var = this.y;
            if (!xh3Var.j().equals(ov8Var)) {
                this.h.i(16);
                xh3Var.b(ov8Var);
                v(this.b0.o, ov8Var.a, false, false);
                return;
            }
            return;
        }
        ibc ibcVar = this.w;
        int i = lbcVar.g(obj2, ibcVar).c;
        kbc kbcVar = this.s;
        lbcVar.n(i, kbcVar);
        x57 x57Var = kbcVar.i;
        String str = swc.a;
        uh3 uh3Var = this.M;
        uh3Var.getClass();
        uh3Var.c = swc.X(x57Var.a);
        uh3Var.f = swc.X(x57Var.b);
        uh3Var.g = swc.X(x57Var.c);
        float f = x57Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        uh3Var.j = f;
        float f2 = x57Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        uh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            uh3Var.c = -9223372036854775807L;
        }
        uh3Var.a();
        if (j != -9223372036854775807L) {
            uh3Var.d = j(lbcVar, obj2, j);
            uh3Var.a();
            return;
        }
        Object obj3 = kbcVar.a;
        if (!lbcVar2.p()) {
            obj = lbcVar2.m(lbcVar2.g(qc7Var2.a, ibcVar).c, kbcVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        uh3Var.d = -9223372036854775807L;
        uh3Var.a();
    }

    public final void D(int i) {
        boolean z;
        boolean z2;
        fe4 fe4Var = this.c0;
        nv8 nv8Var = this.b0;
        boolean z3 = fe4Var.a;
        if (fe4Var.b != nv8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        fe4Var.a = z4;
        fe4Var.b = nv8Var;
        if (z4) {
            if (!nv8Var.a.p()) {
                nv8 nv8Var2 = this.b0;
                if (nv8Var2.a.b(nv8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                nv8 nv8Var3 = this.b0;
                tjf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", nv8Var3.b.a, nv8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            fe4 fe4Var2 = this.c0;
            yd4 yd4Var = this.J.b;
            yd4Var.j.f(new h34(yd4Var, fe4Var2, (byte) 10));
            this.c0 = new fe4(this.b0);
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
        hr9 hr9Var = this.a[i];
        try {
            v67 v67Var = this.K.i;
            v67Var.getClass();
            qj0 d = hr9Var.d(v67Var);
            d.getClass();
            caa caaVar = d.r;
            caaVar.getClass();
            caaVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = hr9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            rlc rlcVar = this.K.i.o;
            b2e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(gx4.d(((le4[]) rlcVar.d)[i].n())), e);
            rlc rlcVar2 = new rlc((gr9[]) ((gr9[]) rlcVar.c).clone(), (le4[]) ((le4[]) rlcVar.d).clone(), (tlc) rlcVar.e, (w35) rlcVar.f);
            ((gr9[]) rlcVar2.c)[i] = null;
            ((le4[]) rlcVar2.d)[i] = null;
            f(i);
            v67 v67Var2 = this.K.i;
            v67Var2.a(rlcVar2, this.b0.s, false, new boolean[v67Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new zd4(this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(ee4 ee4Var) {
        boolean z;
        lbc b;
        this.c0.a(1);
        int i = ee4Var.a;
        int i2 = ee4Var.b;
        int i3 = ee4Var.c;
        k2b k2bVar = ee4Var.d;
        dd7 dd7Var = this.L;
        ArrayList arrayList = dd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        dd7Var.k = k2bVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((cd7) arrayList.get(min)).d;
            swc.W(i, i2, i3, arrayList);
            while (min <= max) {
                cd7 cd7Var = (cd7) arrayList.get(min);
                cd7Var.d = i4;
                i4 += cd7Var.a.o.e.o();
                min++;
            }
            b = dd7Var.b();
        } else {
            b = dd7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        N(false, false, false, true);
        wh3 wh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = wh3Var.p;
        long id = Thread.currentThread().getId();
        long j = wh3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        tjf.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        wh3Var.q = id;
        jw8 jw8Var = this.O;
        vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
        if (vh3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(jw8Var, obj);
        } else {
            vh3Var.a++;
        }
        vh3 vh3Var2 = (vh3) concurrentHashMap.get(jw8Var);
        vh3Var2.getClass();
        Integer num = (Integer) wh3Var.o.get(jw8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = wh3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        vh3Var2.c = i;
        vh3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        nv8 nv8Var = this.b0;
        boolean z2 = nv8Var.l;
        A0(this.T.c(nv8Var.e, z2), nv8Var.n, nv8Var.m, z2);
        dd7 dd7Var = this.L;
        ArrayList arrayList = dd7Var.c;
        tjf.q(!dd7Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            cd7 cd7Var = (cd7) arrayList.get(i3);
            dd7Var.e(cd7Var);
            dd7Var.h.add(cd7Var);
        }
        dd7Var.l = true;
        this.h.j(2);
    }

    public final void J(lw2 lw2Var) {
        y6b y6bVar;
        try {
            N(true, false, true, false);
            K();
            wh3 wh3Var = this.f;
            jw8 jw8Var = this.O;
            ConcurrentHashMap concurrentHashMap = wh3Var.p;
            vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
            if (vh3Var != null) {
                int i = vh3Var.a - 1;
                vh3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(jw8Var);
                    wh3Var.d();
                }
            }
            if (wh3Var.p.isEmpty()) {
                wh3Var.q = -1L;
            }
            p20 p20Var = this.T;
            p20Var.c = null;
            p20Var.a();
            p20Var.b(0);
            ij3 ij3Var = this.d;
            if (ij3Var.h != null) {
                tjf.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ij3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (y6bVar = ij3Var.i) != null) {
                y6bVar.e();
                ij3Var.i = null;
            }
            ij3Var.a = null;
            ij3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            lw2Var.e();
        }
    }

    public final void K() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            qj0 qj0Var = this.b[i];
            synchronized (qj0Var.a) {
                qj0Var.M = null;
            }
            hr9 hr9Var = this.a[i];
            qj0 qj0Var2 = hr9Var.a;
            boolean z2 = true;
            if (qj0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            qj0Var2.t();
            hr9Var.e = false;
            qj0 qj0Var3 = hr9Var.c;
            if (qj0Var3 != null) {
                if (qj0Var3.n != 0) {
                    z2 = false;
                }
                tjf.q(z2);
                qj0Var3.t();
                hr9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, k2b k2bVar) {
        boolean z = true;
        this.c0.a(1);
        dd7 dd7Var = this.L;
        dd7Var.getClass();
        if (i < 0 || i > i2 || i2 > dd7Var.c.size()) {
            z = false;
        }
        tjf.f(z);
        dd7Var.k = k2bVar;
        dd7Var.f(i, i2);
        t(dd7Var.b(), false);
    }

    public final void M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.M():void");
    }

    public final void N(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.N(boolean, boolean, boolean, boolean):void");
    }

    public final void O() {
        boolean z;
        v67 v67Var = this.K.i;
        if (v67Var != null && v67Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void P(long j, boolean z) {
        x67 x67Var;
        long j2;
        hr9[] hr9VarArr;
        le4[] le4VarArr;
        v67 v67Var = this.K.i;
        if (v67Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = v67Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((lj2) this.y.c).a(j3);
        for (hr9 hr9Var : this.a) {
            long j4 = this.q0;
            qj0 d = hr9Var.d(v67Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (v67 v67Var2 = x67Var.i; v67Var2 != null; v67Var2 = v67Var2.m) {
            for (le4 le4Var : (le4[]) v67Var2.o.d) {
                if (le4Var != null) {
                    le4Var.s();
                }
            }
        }
    }

    public final void Q(lbc lbcVar, lbc lbcVar2) {
        if (lbcVar.p() && lbcVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            yw2.u(arrayList.get(size));
            throw null;
        }
    }

    @Override
    public final void R(zpa zpaVar) {
        this.h.c(9, (u67) zpaVar).b();
    }

    public final void U(long j) {
        hr9[] hr9VarArr;
        v67 v67Var;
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
        for (hr9 hr9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            qj0 qj0Var = hr9Var.c;
            qj0 qj0Var2 = hr9Var.a;
            if (hr9.k(qj0Var2)) {
                j2 = qj0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (qj0Var != null && qj0Var.n != 0) {
                j2 = Math.min(j2, qj0Var.g(j5, j6));
            }
            j3 = Math.min(j3, swc.n0(j2));
        }
        if (this.b0.m()) {
            v67 v67Var2 = this.K.i;
            if (v67Var2 != null) {
                v67Var = v67Var2.m;
            } else {
                v67Var = null;
            }
            if (v67Var != null) {
                if ((((float) swc.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) v67Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        qc7 qc7Var = this.K.i.g.a;
        long X = X(qc7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            nv8 nv8Var = this.b0;
            this.b0 = w(qc7Var, X, nv8Var.c, nv8Var.d, z, 5);
        }
    }

    public final void W(defpackage.he4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.W(he4):void");
    }

    public final long X(qc7 qc7Var, long j, boolean z, boolean z2) {
        x67 x67Var;
        hr9[] hr9VarArr;
        boolean z3;
        hr9[] hr9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        v67 v67Var = this.K.i;
        v67 v67Var2 = v67Var;
        while (v67Var2 != null && !qc7Var.equals(v67Var2.g.a)) {
            v67Var2 = v67Var2.m;
        }
        if (z || v67Var != v67Var2 || (v67Var2 != null && v67Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (v67Var2 != null) {
                while (true) {
                    x67Var = this.K;
                    if (x67Var.i == v67Var2) {
                        break;
                    }
                    x67Var.a();
                }
                x67Var.s(v67Var2);
                v67Var2.p = 1000000000000L;
                tjf.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(v67Var2);
            }
        }
        e();
        if (this.X) {
            for (hr9 hr9Var : this.a) {
                if (hr9Var.j() && ((b = hr9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        x67 x67Var2 = this.K;
        if (v67Var2 != null) {
            x67Var2.s(v67Var2);
            if (!v67Var2.e) {
                v67Var2.g = v67Var2.g.b(j, -9223372036854775807L);
            } else if (v67Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && v67Var2.g.a.equals(this.b0.b)) {
                        long j2 = v67Var2.p + j;
                        boolean z5 = true;
                        for (hr9 hr9Var2 : this.a) {
                            if (hr9Var2.j()) {
                                qj0 d = hr9Var2.d(v67Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            uy6 uy6Var = v67Var2.a;
                            long j3 = this.b0.s;
                            jga jgaVar = jga.e;
                            if (uy6Var.i(j3, jgaVar) == v67Var2.a.i(j, jgaVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = v67Var2.a.m(j);
                v67Var2.a.n(j - this.x);
            }
            P(j, z4);
            B();
        } else {
            x67Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(nw8 nw8Var) {
        nw8Var.getClass();
        a0c a0cVar = this.h;
        if (nw8Var.e == this.r) {
            synchronized (nw8Var) {
            }
            try {
                nw8Var.a.d(nw8Var.c, nw8Var.d);
                nw8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                a0cVar.j(2);
                return;
            } catch (Throwable th) {
                nw8Var.a(true);
                throw th;
            }
        }
        a0cVar.c(15, nw8Var).b();
    }

    public final void Z(nw8 nw8Var) {
        Looper looper = nw8Var.e;
        if (!looper.getThread().isAlive()) {
            b2e.g("TAG", "Trying to send message on a dead thread.");
            nw8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new b24(this, nw8Var));
    }

    @Override
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(v67 v67Var) {
        for (int i = 0; i < this.a.length; i++) {
            v67Var.h[i] = true;
        }
    }

    public final void b(de4 de4Var, int i) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        if (i == -1) {
            i = dd7Var.c.size();
        }
        t(dd7Var.a(i, de4Var.a, de4Var.b), false);
    }

    public final void b0(defpackage.e20 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.b0(e20, boolean):void");
    }

    public final void c() {
        hr9[] hr9VarArr;
        jca jcaVar;
        for (hr9 hr9Var : this.a) {
            if (this.X) {
                jcaVar = this.W;
            } else {
                jcaVar = null;
            }
            hr9Var.a.d(18, jcaVar);
            qj0 qj0Var = hr9Var.c;
            if (qj0Var != null) {
                qj0Var.d(18, jcaVar);
            }
        }
    }

    public final void c0(int i) {
        hr9[] hr9VarArr;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            byte b = qj0Var.b;
            if (b == 1 || b == 2) {
                qj0Var.d(10, Integer.valueOf(i));
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (hr9 hr9Var : this.a) {
                if (hr9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, lw2 lw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (hr9 hr9Var : this.a) {
                    hr9Var.n();
                }
            }
        }
        if (lw2Var != null) {
            lw2Var.e();
        }
    }

    public final void e() {
        hr9[] hr9VarArr;
        boolean z;
        qj0 qj0Var;
        if (this.S && d()) {
            for (hr9 hr9Var : this.a) {
                int c = hr9Var.c();
                xh3 xh3Var = this.y;
                if (hr9Var.g()) {
                    byte b = hr9Var.d;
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
                            qj0Var = hr9Var.a;
                        } catch (RuntimeException e) {
                            b2e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qj0Var = hr9Var.c;
                        qj0Var.getClass();
                    }
                    hr9Var.a(qj0Var, xh3Var);
                    try {
                        hr9Var.l(z);
                    } catch (RuntimeException e2) {
                        b2e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    hr9Var.d = b2;
                }
                this.o0 -= c - hr9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(be4 be4Var) {
        hr9[] hr9VarArr;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 4) {
                qj0Var.d(23, be4Var);
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(23, be4Var);
                }
            }
        }
    }

    public final void f(int i) {
        hr9[] hr9VarArr = this.a;
        int c = hr9VarArr[i].c();
        hr9 hr9Var = hr9VarArr[i];
        qj0 qj0Var = hr9Var.a;
        xh3 xh3Var = this.y;
        hr9Var.a(qj0Var, xh3Var);
        qj0 qj0Var2 = hr9Var.c;
        if (qj0Var2 != null) {
            byte b = hr9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            hr9Var.a(qj0Var2, xh3Var);
            hr9Var.l(false);
            if (z) {
                qj0 qj0Var3 = hr9Var.a;
                qj0Var2.getClass();
                qj0Var2.d(17, qj0Var3);
            }
        }
        hr9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(de4 de4Var) {
        this.c0.a(1);
        int i = de4Var.c;
        k2b k2bVar = de4Var.b;
        ArrayList arrayList = de4Var.a;
        if (i != -1) {
            this.p0 = new he4(new sw8(arrayList, k2bVar), de4Var.c, de4Var.d);
        }
        dd7 dd7Var = this.L;
        ArrayList arrayList2 = dd7Var.c;
        dd7Var.f(0, arrayList2.size());
        t(dd7Var.a(arrayList2.size(), arrayList, k2bVar), false);
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.g():void");
    }

    public final void g0(boolean z) {
        this.e0 = z;
        O();
        if (this.f0 && y()) {
            V(true);
            s(false);
        }
    }

    public final void h(v67 v67Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        hr9 hr9Var = this.a[i];
        boolean j2 = hr9Var.j();
        qj0 qj0Var = hr9Var.a;
        if (!j2) {
            if (v67Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            rlc rlcVar = v67Var.o;
            gr9 gr9Var = ((gr9[]) rlcVar.c)[i];
            le4 le4Var = ((le4[]) rlcVar.d)[i];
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
            caa caaVar = v67Var.c[i];
            long j3 = v67Var.p;
            qc7 qc7Var = v67Var.g.a;
            qj0 qj0Var2 = hr9Var.c;
            if (le4Var != null) {
                i2 = le4Var.length();
            } else {
                i2 = 0;
            }
            gx4[] gx4VarArr = new gx4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                le4Var.getClass();
                gx4VarArr[i3] = le4Var.i(i3);
            }
            byte b = hr9Var.d;
            xh3 xh3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                hr9Var.f = true;
                qj0Var2.getClass();
                if (qj0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tjf.q(z6);
                qj0Var2.d = gr9Var;
                qj0Var2.K = qc7Var;
                qj0Var2.n = (byte) 1;
                qj0Var2.q(z4, z2);
                qj0Var2.C(gx4VarArr, caaVar, j, j3, qc7Var);
                qj0Var2.D(j, z4, true);
                xh3Var.f(qj0Var2);
            } else {
                hr9Var.e = true;
                if (qj0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                tjf.q(z5);
                qj0Var.d = gr9Var;
                qj0Var.K = qc7Var;
                qj0Var.n = (byte) 1;
                qj0Var.q(z4, z2);
                qj0Var.C(gx4VarArr, caaVar, j, j3, qc7Var);
                qj0Var.D(j, z4, true);
                xh3Var.f(qj0Var);
            }
            ce4 ce4Var = new ce4(this);
            qj0 d = hr9Var.d(v67Var);
            d.getClass();
            d.d(11, ce4Var);
            if (z3 && z2) {
                hr9Var.p();
            }
        }
    }

    public final void h0(ov8 ov8Var) {
        this.h.i(16);
        xh3 xh3Var = this.y;
        xh3Var.b(ov8Var);
        ov8 j = xh3Var.j();
        v(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        a0c a0cVar;
        int i;
        v67 v67Var;
        qc7 qc7Var;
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
                    W((he4) message.obj);
                    break;
                case 4:
                    h0((ov8) message.obj);
                    break;
                case 5:
                    this.V = (jga) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((lw2) message.obj);
                    return true;
                case 8:
                    u((u67) message.obj);
                    break;
                case 9:
                    p((u67) message.obj);
                    break;
                case 10:
                    this.d.i((qlc) message.obj);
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
                    d0(z3, (lw2) message.obj);
                    break;
                case 14:
                    Y((nw8) message.obj);
                    break;
                case 15:
                    Z((nw8) message.obj);
                    break;
                case 16:
                    ov8 ov8Var = (ov8) message.obj;
                    v(ov8Var, ov8Var.a, true, false);
                    break;
                case 17:
                    f0((de4) message.obj);
                    break;
                case 18:
                    b((de4) message.obj, message.arg1);
                    break;
                case 19:
                    H((ee4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (k2b) message.obj);
                    break;
                case 21:
                    n0((k2b) message.obj);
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
                    i0((jd4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (lw2) pair.second);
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
                    p0((izc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    he4 he4Var = this.Z;
                    if (he4Var != null) {
                        W(he4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((jca) message.obj);
                    break;
                case 39:
                    e0((be4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (be8 e) {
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
        } catch (cy3 e2) {
            q(e2, e2.a);
        } catch (fk0 e3) {
            q(e3, 1002);
        } catch (hd4 e4) {
            e = e4;
            byte b2 = e.d;
            x67 x67Var = this.K;
            if (b2 == 1 && e.r == null) {
                hr9 hr9Var = this.a[e.f];
                v67 v67Var2 = x67Var.i;
                while (true) {
                    if (v67Var2 != null) {
                        if (hr9Var.i(v67Var2)) {
                            break;
                        }
                        v67Var2 = v67Var2.m;
                    } else {
                        v67Var2 = x67Var.d();
                        break;
                    }
                }
                if (v67Var2 != null) {
                    e = e.a(v67Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            a0c a0cVar2 = this.h;
            if (b3 == 1 && (qc7Var = e.r) != null && z(i5, qc7Var)) {
                this.y0 = true;
                e();
                v67 k = x67Var.k(i5);
                v67 v67Var3 = x67Var.i;
                if (v67Var3 != k) {
                    while (v67Var3 != null) {
                        v67 v67Var4 = v67Var3.m;
                        if (v67Var4 == k) {
                            break;
                        }
                        v67Var3 = v67Var4;
                    }
                }
                x67Var.s(v67Var3);
                if (this.b0.e != 4) {
                    B();
                    a0cVar2.j(2);
                }
            } else {
                hd4 hd4Var = this.u0;
                if (hd4Var != null) {
                    hd4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && x67Var.i != x67Var.f()) {
                    v67 v67Var5 = x67Var.i;
                    while (true) {
                        if (v67Var5 != null) {
                            if (v67Var5.g.a.equals(e.r)) {
                                break;
                            }
                            v67Var5 = v67Var5.m;
                        } else {
                            v67Var5 = x67Var.d();
                            break;
                        }
                    }
                    while (true) {
                        v67Var = x67Var.i;
                        if (v67Var == v67Var5) {
                            break;
                        }
                        x67Var.a();
                    }
                    tjf.k(v67Var);
                    D(message.what);
                    w67 w67Var = v67Var.g;
                    qc7 qc7Var2 = w67Var.a;
                    long j = w67Var.b;
                    a0cVar = a0cVar2;
                    this.b0 = w(qc7Var2, j, w67Var.d, j, true, 0);
                } else {
                    a0cVar = a0cVar2;
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    b2e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    zzb c = a0cVar.c(25, e);
                    Handler handler = a0cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    b2e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (nc3 e5) {
            q(e5, e5.a);
        } catch (IOException e6) {
            q(e6, 2000);
        } catch (RuntimeException e7) {
            hd4 hd4Var2 = new hd4(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1004);
            b2e.e("ExoPlayerImplInternal", "Playback error", hd4Var2);
            v0(true, false);
            this.b0 = this.b0.f(hd4Var2);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        hr9[] hr9VarArr;
        ie4 ie4Var;
        long j2;
        tjf.q(!y());
        v67 d = this.K.d();
        rlc rlcVar = d.o;
        int i = 0;
        while (true) {
            hr9VarArr = this.a;
            if (i >= hr9VarArr.length) {
                break;
            }
            if (!rlcVar.q(i)) {
                hr9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < hr9VarArr.length) {
            if (rlcVar.q(i2) && !hr9VarArr[i2].i(d)) {
                ie4Var = this;
                j2 = j;
                ie4Var.h(d, i2, zArr[i2], j2);
            } else {
                ie4Var = this;
                j2 = j;
            }
            i2++;
            this = ie4Var;
            j = j2;
        }
    }

    public final void i0(jd4 jd4Var) {
        this.w0 = jd4Var;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.getClass();
        jd4Var.getClass();
        if (!x67Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < x67Var.q.size(); i++) {
                ((v67) x67Var.q.get(i)).i();
            }
            x67Var.q = arrayList;
            x67Var.m = null;
            x67Var.p();
        }
    }

    public final long j(lbc lbcVar, Object obj, long j) {
        ibc ibcVar = this.w;
        int i = lbcVar.g(obj, ibcVar).c;
        kbc kbcVar = this.s;
        lbcVar.n(i, kbcVar);
        if (kbcVar.e == -9223372036854775807L || !kbcVar.a() || !kbcVar.h) {
            return -9223372036854775807L;
        }
        return swc.X(swc.G(kbcVar.f) - kbcVar.e) - (j + ibcVar.e);
    }

    public final void j0(int i) {
        this.j0 = i;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.g = i;
        int w = x67Var.w(lbcVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(lbc lbcVar) {
        long j = 0;
        if (lbcVar.p()) {
            return Pair.create(nv8.u, 0L);
        }
        int a = lbcVar.a(this.k0);
        Pair i = lbcVar.i(this.s, this.w, a, -9223372036854775807L);
        qc7 u = this.K.u(this.b0, lbcVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            ibc ibcVar = this.w;
            lbcVar.g(obj, ibcVar);
            if (u.c == ibcVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            he4 he4Var = this.Z;
            a0c a0cVar = this.h;
            if (he4Var != null && this.Y && !a0cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new l53(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            a0cVar.i(37);
            he4 he4Var2 = this.Z;
            if (he4Var2 != null) {
                W(he4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(v67 v67Var, int i) {
        if (v67Var == null) {
            return 0L;
        }
        if (v67Var.e) {
            hr9[] hr9VarArr = this.a;
            if (hr9VarArr[i].i(v67Var)) {
                qj0 d = hr9VarArr[i].d(v67Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return v67Var.p;
    }

    public final void l0(jca jcaVar) {
        this.W = jcaVar;
        c();
    }

    public final long m(long j) {
        v67 v67Var = this.K.l;
        if (v67Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - v67Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        lbc lbcVar = this.b0.a;
        x67 x67Var = this.K;
        x67Var.h = z;
        int w = x67Var.w(lbcVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        nv8 nv8Var = this.b0;
        A0(i, nv8Var.n, nv8Var.m, nv8Var.l);
    }

    public final void n0(k2b k2bVar) {
        this.c0.a(1);
        dd7 dd7Var = this.L;
        int size = dd7Var.c.size();
        if (k2bVar.c() != size) {
            k2bVar = k2bVar.a().b(0, size);
        }
        dd7Var.k = k2bVar;
        t(dd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        nv8 nv8Var = this.b0;
        if (nv8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && nv8Var.p) {
                nv8Var = nv8Var.i(false);
                this.b0 = nv8Var;
            }
            this.b0 = nv8Var.h(i);
        }
    }

    public final void p(u67 u67Var) {
        x67 x67Var = this.K;
        v67 v67Var = x67Var.l;
        if (v67Var != null && v67Var.a == u67Var) {
            x67Var.r(this.q0);
            B();
            return;
        }
        v67 v67Var2 = x67Var.m;
        if (v67Var2 != null && v67Var2.a == u67Var) {
            C();
        }
    }

    public final void p0(izc izcVar) {
        hr9[] hr9VarArr;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            byte b = qj0Var.b;
            if (b == 2 || b == 4) {
                qj0Var.d(7, izcVar);
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(7, izcVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        hd4 hd4Var = new hd4(0, iOException, i);
        v67 v67Var = this.K.i;
        if (v67Var != null) {
            hd4Var = hd4Var.a(v67Var.g.a);
        }
        b2e.e("ExoPlayerImplInternal", "Playback error", hd4Var);
        v0(false, false);
        this.b0 = this.b0.f(hd4Var);
    }

    public final void q0(Object obj, lw2 lw2Var) {
        hr9[] hr9VarArr;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 2) {
                byte b = hr9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    qj0Var.d(1, obj);
                } else {
                    qj0 qj0Var2 = hr9Var.c;
                    qj0Var2.getClass();
                    qj0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (lw2Var != null) {
            lw2Var.e();
        }
    }

    @Override
    public final void r(u67 u67Var) {
        this.h.c(8, u67Var).b();
    }

    public final void r0(float f) {
        hr9[] hr9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.a;
            if (qj0Var.b == 1) {
                qj0Var.d(2, Float.valueOf(f2));
                qj0 qj0Var2 = hr9Var.c;
                if (qj0Var2 != null) {
                    qj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        qc7 qc7Var;
        long d;
        v67 v67Var = this.K.l;
        if (v67Var == null) {
            qc7Var = this.b0.b;
        } else {
            qc7Var = v67Var.g.a;
        }
        boolean equals = this.b0.k.equals(qc7Var);
        if (!equals) {
            this.b0 = this.b0.c(qc7Var);
        }
        nv8 nv8Var = this.b0;
        if (v67Var == null) {
            d = nv8Var.s;
        } else {
            d = v67Var.d();
        }
        nv8Var.q = d;
        nv8 nv8Var2 = this.b0;
        nv8Var2.r = m(nv8Var2.q);
        if ((!equals || z) && v67Var != null && v67Var.e) {
            y0(v67Var.g.a, v67Var.o);
        }
    }

    public final boolean s0() {
        nv8 nv8Var = this.b0;
        if (nv8Var.l && nv8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.lbc r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.t(lbc, boolean):void");
    }

    public final boolean t0(lbc lbcVar, qc7 qc7Var) {
        if (!qc7Var.c() && !lbcVar.p()) {
            int i = lbcVar.g(qc7Var.a, this.w).c;
            kbc kbcVar = this.s;
            lbcVar.n(i, kbcVar);
            if (kbcVar.a() && kbcVar.h && kbcVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(u67 u67Var) {
        v67 v67Var;
        ie4 ie4Var;
        x67 x67Var = this.K;
        v67 v67Var2 = x67Var.l;
        xh3 xh3Var = this.y;
        if (v67Var2 != null && v67Var2.a == u67Var) {
            v67Var2.getClass();
            if (!v67Var2.e) {
                float f = xh3Var.j().a;
                nv8 nv8Var = this.b0;
                v67Var2.f(f, nv8Var.a, nv8Var.l);
            }
            y0(v67Var2.g.a, v67Var2.o);
            if (v67Var2 == x67Var.i) {
                P(v67Var2.g.b, true);
                tjf.q(!y());
                i(x67Var.d().e(), new boolean[this.a.length]);
                a0(v67Var2);
                nv8 nv8Var2 = this.b0;
                qc7 qc7Var = nv8Var2.b;
                long j = v67Var2.g.b;
                ie4Var = this;
                ie4Var.b0 = w(qc7Var, j, nv8Var2.c, j, false, 5);
            } else {
                ie4Var = this;
            }
            ie4Var.B();
            return;
        }
        int i = 0;
        while (true) {
            if (i < x67Var.q.size()) {
                v67Var = (v67) x67Var.q.get(i);
                if (v67Var.a == u67Var) {
                    break;
                }
                i++;
            } else {
                v67Var = null;
                break;
            }
        }
        if (v67Var != null) {
            tjf.q(!v67Var.e);
            float f2 = xh3Var.j().a;
            nv8 nv8Var3 = this.b0;
            v67Var.f(f2, nv8Var3.a, nv8Var3.l);
            v67 v67Var3 = x67Var.m;
            if (v67Var3 != null && v67Var3.a == u67Var) {
                C();
            }
        }
    }

    public final void u0() {
        v67 v67Var = this.K.i;
        if (v67Var != null) {
            rlc rlcVar = v67Var.o;
            int i = 0;
            while (true) {
                hr9[] hr9VarArr = this.a;
                if (i < hr9VarArr.length) {
                    if (rlcVar.q(i)) {
                        hr9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ov8 ov8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(ov8Var);
        }
        float f2 = ov8Var.a;
        v67 v67Var = this.K.i;
        while (true) {
            i = 0;
            if (v67Var == null) {
                break;
            }
            le4[] le4VarArr = (le4[]) v67Var.o.d;
            int length = le4VarArr.length;
            while (i < length) {
                le4 le4Var = le4VarArr[i];
                if (le4Var != null) {
                    le4Var.q(f2);
                }
                i++;
            }
            v67Var = v67Var.m;
        }
        hr9[] hr9VarArr = this.a;
        int length2 = hr9VarArr.length;
        while (i < length2) {
            hr9 hr9Var = hr9VarArr[i];
            float f3 = ov8Var.a;
            hr9Var.a.E(f, f3);
            qj0 qj0Var = hr9Var.c;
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
        wh3 wh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = wh3Var.p;
        jw8 jw8Var = this.O;
        vh3 vh3Var = (vh3) concurrentHashMap.get(jw8Var);
        if (vh3Var != null) {
            int i = vh3Var.a - 1;
            vh3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(jw8Var);
                wh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final nv8 w(qc7 qc7Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        zp9 zp9Var;
        v67 v67Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && qc7Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        O();
        nv8 nv8Var = this.b0;
        ilc ilcVar = nv8Var.h;
        rlc rlcVar = nv8Var.i;
        List list = nv8Var.j;
        if (this.L.l) {
            v67 v67Var2 = this.K.i;
            if (v67Var2 == null) {
                ilcVar = ilc.d;
                rlcVar = this.e;
            } else {
                ilcVar = v67Var2.n;
                rlcVar = v67Var2.o;
            }
            le4[] le4VarArr = (le4[]) rlcVar.d;
            ?? q06Var = new q06(4);
            boolean z6 = false;
            for (le4 le4Var : le4VarArr) {
                if (le4Var != null) {
                    ct7 ct7Var = le4Var.i(0).m;
                    if (ct7Var == null) {
                        q06Var.c(new ct7(new at7[0]));
                    } else {
                        q06Var.c(ct7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                zp9Var = q06Var.g();
            } else {
                zv4 zv4Var = x06.b;
                zp9Var = zp9.e;
            }
            list = zp9Var;
            if (v67Var2 != null) {
                w67 w67Var = v67Var2.g;
                if (w67Var.d != j2) {
                    v67Var2.g = w67Var.a(j2);
                }
            }
            hr9[] hr9VarArr = this.a;
            if (!y() && (v67Var = this.K.i) != null) {
                rlc rlcVar2 = v67Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < hr9VarArr.length) {
                        if (rlcVar2.q(i2)) {
                            if (hr9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((gr9[]) rlcVar2.c)[i2].a != 0) {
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
        } else if (!qc7Var.equals(nv8Var.b)) {
            ilcVar = ilc.d;
            rlcVar = this.e;
            zv4 zv4Var2 = x06.b;
            list = zp9.e;
        }
        rlc rlcVar3 = rlcVar;
        List list2 = list;
        ilc ilcVar2 = ilcVar;
        if (z) {
            fe4 fe4Var = this.c0;
            if (fe4Var.d && fe4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tjf.f(z3);
            } else {
                fe4Var.a = true;
                fe4Var.d = true;
                fe4Var.e = i;
            }
        }
        nv8 nv8Var2 = this.b0;
        return nv8Var2.d(qc7Var, j, j2, j3, m(nv8Var2.q), ilcVar2, rlcVar3, list2);
    }

    public final void w0() {
        hr9[] hr9VarArr;
        xh3 xh3Var = this.y;
        xh3Var.b = false;
        lj2 lj2Var = (lj2) xh3Var.c;
        if (lj2Var.c) {
            lj2Var.a(lj2Var.p());
            lj2Var.c = false;
        }
        for (hr9 hr9Var : this.a) {
            qj0 qj0Var = hr9Var.c;
            qj0 qj0Var2 = hr9Var.a;
            if (hr9.k(qj0Var2)) {
                hr9.b(qj0Var2);
            }
            if (qj0Var != null && qj0Var.n != 0) {
                hr9.b(qj0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        v67 v67Var = this.K.l;
        if (!this.i0 && (v67Var == null || !v67Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        nv8 nv8Var = this.b0;
        if (z != nv8Var.g) {
            this.b0 = nv8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            x67 x67Var = this.K;
            if (x67Var.i != x67Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.qc7 r9, defpackage.rlc r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie4.y0(qc7, rlc):void");
    }

    public final boolean z(int i, qc7 qc7Var) {
        x67 x67Var = this.K;
        v67 v67Var = x67Var.k[i];
        if (v67Var != null && v67Var.g.a.equals(qc7Var)) {
            return this.a[i].h(x67Var.k[i]);
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        dd7 dd7Var = this.L;
        dd7Var.getClass();
        ArrayList arrayList = dd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        tjf.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((cd7) arrayList.get(i3)).a.t((d67) list.get(i3 - i));
        }
        t(dd7Var.b(), false);
    }
}
