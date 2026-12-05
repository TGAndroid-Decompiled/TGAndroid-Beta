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
public final class d94 implements Handler.Callback, fy6, imc {
    public static final long x0 = wjc.i0(10000);
    public final ArrayList E;
    public final eob F;
    public final k84 G;
    public final jy6 H;
    public final q47 I;
    public final be3 J;
    public final short K;
    public final vm8 L;
    public final boolean M;
    public final dc3 N;
    public final gob O;
    public final boolean P;
    public final b10 Q;
    public boolean R;
    public t5a S;
    public w1a T;
    public boolean U;
    public boolean V;
    public c94 W;
    public int X;
    public am8 Y;
    public a94 Z;
    public final gh9[] a;
    public boolean a0;
    public final th0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final lf3 d;
    public boolean d0;
    public final p9c e;
    public long e0;
    public final de3 f;
    public boolean f0;
    public int g0;
    public final gob h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public c94 m0;
    public final etf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public f84 r0;
    public final mzb s;
    public long s0;
    public h84 t0;
    public long u0;
    public boolean v0;
    public final kzb w;
    public float w0;
    public final long x;
    public final ee3 y;

    public d94(Context context, th0[] th0VarArr, th0[] th0VarArr2, lf3 lf3Var, p9c p9cVar, de3 de3Var, kc3 kc3Var, int i, boolean z, dc3 dc3Var, t5a t5aVar, be3 be3Var, long j, boolean z2, Looper looper, eob eobVar, k84 k84Var, vm8 vm8Var, final imc imcVar, boolean z3) {
        h84 h84Var = h84.a;
        this.u0 = -9223372036854775807L;
        this.G = k84Var;
        this.d = lf3Var;
        this.e = p9cVar;
        this.f = de3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = t5aVar;
        this.J = be3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = eobVar;
        this.L = vm8Var;
        this.t0 = h84Var;
        this.N = dc3Var;
        this.w0 = 1.0f;
        this.T = w1a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = de3Var.m;
        jzb jzbVar = nzb.a;
        am8 k = am8.k(p9cVar);
        this.Y = k;
        this.Z = new a94(k);
        this.b = new th0[th0VarArr.length];
        this.c = new boolean[th0VarArr.length];
        lf3Var.getClass();
        this.a = new gh9[th0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < th0VarArr.length; i2++) {
            th0 th0Var = th0VarArr[i2];
            th0Var.e = i2;
            th0Var.f = vm8Var;
            th0Var.h = eobVar;
            this.b[i2] = th0Var;
            th0 th0Var2 = this.b[i2];
            synchronized (th0Var2.a) {
                th0Var2.J = lf3Var;
            }
            th0 th0Var3 = th0VarArr2[i2];
            if (th0Var3 != null) {
                th0Var3.e = i2;
                th0Var3.f = vm8Var;
                th0Var3.h = eobVar;
                z4 = true;
            }
            this.a[i2] = new gh9(th0VarArr[i2], th0Var3, i2);
        }
        this.P = z4;
        this.y = new ee3(this, eobVar);
        this.E = new ArrayList();
        this.s = new mzb();
        this.w = new kzb();
        q4f.p(lf3Var.a == null);
        lf3Var.a = this;
        lf3Var.b = kc3Var;
        lf3Var.g = lf3Var.f;
        this.q0 = true;
        gob a = eobVar.a(looper, null);
        this.O = a;
        this.H = new jy6(dc3Var, a, new kw3(this, (byte) 15), th0VarArr.length);
        this.I = new q47(this, dc3Var, a, vm8Var, kc3Var);
        etf etfVar = new etf((byte) 2);
        this.n = etfVar;
        Looper p = etfVar.p();
        this.r = p;
        gob a2 = eobVar.a(p, this);
        this.h = a2;
        this.Q = new b10(context, p, this);
        a2.c(35, new imc() {
            @Override
            public final void b(long j2, long j3, mr4 mr4Var, MediaFormat mediaFormat) {
                imcVar.b(j2, j3, mr4Var, mediaFormat);
                d94.this.b(j2, j3, mr4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new w84(this)).b();
    }

    public static Pair S(nzb nzbVar, c94 c94Var, boolean z, int i, boolean z2, mzb mzbVar, kzb kzbVar) {
        nzb nzbVar2;
        int T;
        nzb nzbVar3 = c94Var.a;
        if (!nzbVar.p()) {
            if (nzbVar3.p()) {
                nzbVar2 = nzbVar;
            } else {
                nzbVar2 = nzbVar3;
            }
            try {
                Pair i2 = nzbVar2.i(mzbVar, kzbVar, c94Var.b, c94Var.c);
                if (!nzbVar.equals(nzbVar2)) {
                    if (nzbVar.b(i2.first) != -1) {
                        if (nzbVar2.g(i2.first, kzbVar).f && nzbVar2.m(kzbVar.c, mzbVar, 0L).m == nzbVar2.b(i2.first)) {
                            return nzbVar.i(mzbVar, kzbVar, nzbVar.g(i2.first, kzbVar).c, c94Var.c);
                        }
                    } else if (z && (T = T(mzbVar, kzbVar, i, z2, i2.first, nzbVar2, nzbVar)) != -1) {
                        return nzbVar.i(mzbVar, kzbVar, T, -9223372036854775807L);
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

    public static int T(mzb mzbVar, kzb kzbVar, int i, boolean z, Object obj, nzb nzbVar, nzb nzbVar2) {
        mzb mzbVar2 = mzbVar;
        nzb nzbVar3 = nzbVar;
        Object obj2 = nzbVar3.m(nzbVar3.g(obj, kzbVar).c, mzbVar, 0L).a;
        for (int i2 = 0; i2 < nzbVar2.o(); i2++) {
            if (nzbVar2.m(i2, mzbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = nzbVar3.b(obj);
        int h = nzbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            nzb nzbVar4 = nzbVar3;
            int d = nzbVar4.d(b, kzbVar, mzbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = nzbVar2.b(nzbVar4.l(d));
            i4++;
            nzbVar3 = nzbVar4;
            b = d;
            mzbVar2 = mzbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return nzbVar2.f(i3, kzbVar, false).c;
    }

    public static boolean y(hy6 hy6Var) {
        rz9[] rz9VarArr;
        long e;
        if (hy6Var != null) {
            try {
                tp6 tp6Var = hy6Var.a;
                if (!hy6Var.e) {
                    tp6Var.j();
                } else {
                    for (rz9 rz9Var : hy6Var.c) {
                        if (rz9Var != null) {
                            rz9Var.g();
                        }
                    }
                }
                if (!hy6Var.e) {
                    e = 0;
                } else {
                    e = tp6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, d47 d47Var) {
        jy6 jy6Var = this.H;
        hy6 hy6Var = jy6Var.k[i];
        if (hy6Var != null && hy6Var.g.a.equals(d47Var)) {
            return this.a[i].h(jy6Var.k[i]);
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
        am8 am8Var = this.Y;
        if (am8Var.l != z2 || am8Var.n != i2 || am8Var.m != i3) {
            this.Y = am8Var.e(i3, i2, z2);
            D0(false, false);
            jy6 jy6Var = this.H;
            for (hy6 hy6Var = jy6Var.i; hy6Var != null; hy6Var = hy6Var.m) {
                for (f94 f94Var : (f94[]) hy6Var.o.d) {
                    if (f94Var != null) {
                        f94Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                am8 am8Var2 = this.Y;
                if (am8Var2.p) {
                    this.Y = am8Var2.i(false);
                }
                jy6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            gob gobVar = this.h;
            if (i4 == 3) {
                ee3 ee3Var = this.y;
                ee3Var.b = true;
                ((pg2) ee3Var.c).b();
                u0();
                gobVar.h(2);
            } else if (i4 == 2) {
                gobVar.h(2);
            }
        }
    }

    public final boolean B() {
        hy6 hy6Var = this.H.i;
        long j = hy6Var.g.e;
        if (hy6Var.e) {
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
        hy6 hy6Var = this.H.i;
        if (hy6Var != null) {
            if (hy6Var.e) {
                j = hy6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!hy6Var.g()) {
                    this.H.s(hy6Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    am8 am8Var = this.Y;
                    this.Y = x(am8Var.b, j, am8Var.c, j, true, 5);
                }
            } else {
                ee3 ee3Var = this.y;
                boolean z = z();
                pg2 pg2Var = (pg2) ee3Var.c;
                th0 th0Var = (th0) ee3Var.e;
                if (th0Var != null && !th0Var.n() && ((!z || ((th0) ee3Var.e).n == 2) && (((th0) ee3Var.e).o() || (!z && !((th0) ee3Var.e).m())))) {
                    sq6 sq6Var = (sq6) ee3Var.f;
                    sq6Var.getClass();
                    long j5 = sq6Var.j();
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
                    bm8 i = sq6Var.i();
                    if (!i.equals((bm8) pg2Var.e)) {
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
                long j7 = j6 - hy6Var.p;
                long j8 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    am8 am8Var2 = this.Y;
                    am8Var2.a.b(am8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        ucc.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        ucc.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z2 = !this.Z.d;
                    am8 am8Var3 = this.Y;
                    this.Y = x(am8Var3.b, j7, am8Var3.c, j7, z2, 6);
                } else {
                    am8 am8Var4 = this.Y;
                    am8Var4.s = j7;
                    am8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            am8 am8Var5 = this.Y;
            am8Var5.r = o(am8Var5.q);
            am8 am8Var6 = this.Y;
            if (am8Var6.l && am8Var6.e == 3 && t0(am8Var6.a, am8Var6.b)) {
                am8 am8Var7 = this.Y;
                float f2 = 1.0f;
                if (am8Var7.o.a == 1.0f) {
                    be3 be3Var = this.J;
                    long l = l(am8Var7.a, am8Var7.b.a, am8Var7.s);
                    long j9 = this.Y.r;
                    if (be3Var.c != -9223372036854775807L) {
                        long j10 = l - j9;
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
                            float T = (float) wjc.T(j3);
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
                            j4 = wjc.j(l - (Math.max(0.0f, be3Var.k - 1.0f) / 1.0E-7f), be3Var.h, j11);
                            be3Var.h = j4;
                            long j13 = be3Var.g;
                            if (j13 != -9223372036854775807L && j4 > j13) {
                                be3Var.h = j13;
                                j4 = j13;
                            }
                        }
                        long j14 = l - j4;
                        if (Math.abs(j14) < be3Var.a) {
                            be3Var.k = 1.0f;
                        } else {
                            f2 = wjc.h((f * ((float) j14)) + 1.0f, be3Var.j, be3Var.i);
                            be3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        bm8 bm8Var = new bm8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(bm8Var);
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
            hy6 hy6Var = this.H.l;
            if (!hy6Var.e) {
                e = 0;
            } else {
                e = hy6Var.a.e();
            }
            long o = o(e);
            hy6 hy6Var2 = this.H.i;
            if (t0(this.Y.a, hy6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            vm8 vm8Var = this.L;
            nzb nzbVar = this.Y.a;
            d47 d47Var = hy6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            qe6 qe6Var = new qe6(vm8Var, nzbVar, d47Var, o, f, this.d0, j);
            c = this.f.c(qe6Var);
            hy6 hy6Var3 = this.H.i;
            if (!c && hy6Var3.e && o < 500000 && this.x > 0) {
                hy6Var3.a.l(this.Y.s);
                c = this.f.c(qe6Var);
            }
        }
        this.f0 = c;
        if (c) {
            hy6 hy6Var4 = this.H.l;
            hy6Var4.getClass();
            hf6 hf6Var = new hf6();
            hf6Var.a = this.n0 - hy6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            q4f.f(z);
            hf6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            q4f.f(z2);
            hf6Var.c = j2;
            if6 if6Var = new if6(hf6Var);
            if (hy6Var4.m == null) {
                z3 = true;
            }
            q4f.p(z3);
            hy6Var4.a.r(if6Var);
        }
        x0();
    }

    public final void C0(nzb nzbVar, d47 d47Var, nzb nzbVar2, d47 d47Var2, long j, boolean z) {
        Object obj;
        bm8 bm8Var;
        boolean t0 = t0(nzbVar, d47Var);
        Object obj2 = d47Var.a;
        if (!t0) {
            if (d47Var.c()) {
                bm8Var = bm8.d;
            } else {
                bm8Var = this.Y.o;
            }
            ee3 ee3Var = this.y;
            if (!ee3Var.i().equals(bm8Var)) {
                this.h.g(16);
                ee3Var.c(bm8Var);
                w(this.Y.o, bm8Var.a, false, false);
                return;
            }
            return;
        }
        kzb kzbVar = this.w;
        int i = nzbVar.g(obj2, kzbVar).c;
        mzb mzbVar = this.s;
        nzbVar.n(i, mzbVar);
        hx6 hx6Var = mzbVar.i;
        String str = wjc.a;
        be3 be3Var = this.J;
        be3Var.getClass();
        be3Var.c = wjc.T(hx6Var.a);
        be3Var.f = wjc.T(hx6Var.b);
        be3Var.g = wjc.T(hx6Var.c);
        float f = hx6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        be3Var.j = f;
        float f2 = hx6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        be3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            be3Var.c = -9223372036854775807L;
        }
        be3Var.a();
        if (j != -9223372036854775807L) {
            be3Var.d = l(nzbVar, obj2, j);
            be3Var.a();
            return;
        }
        Object obj3 = mzbVar.a;
        if (!nzbVar2.p()) {
            obj = nzbVar2.m(nzbVar2.g(d47Var2.a, kzbVar).c, mzbVar, 0L).a;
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
        jy6 jy6Var = this.H;
        jy6Var.p();
        hy6 hy6Var = jy6Var.m;
        if (hy6Var != null) {
            tp6 tp6Var = hy6Var.a;
            if ((!hy6Var.d || hy6Var.e) && !tp6Var.f()) {
                nzb nzbVar = this.Y.a;
                if (hy6Var.e) {
                    tp6Var.s();
                }
                for (ce3 ce3Var : this.f.o.values()) {
                    if (ce3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!hy6Var.d) {
                    long j = hy6Var.g.b;
                    hy6Var.d = true;
                    tp6Var.o(this, j);
                    return;
                }
                hf6 hf6Var = new hf6();
                hf6Var.a = this.n0 - hy6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                q4f.f(z);
                hf6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                q4f.f(z2);
                hf6Var.c = j2;
                if6 if6Var = new if6(hf6Var);
                if (hy6Var.m != null) {
                    z3 = false;
                }
                q4f.p(z3);
                tp6Var.r(if6Var);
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
        am8 am8Var = this.Y;
        boolean z3 = a94Var.a;
        if (a94Var.b != am8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        a94Var.a = z4;
        a94Var.b = am8Var;
        if (z4) {
            if (!am8Var.a.p()) {
                am8 am8Var2 = this.Y;
                if (am8Var2.a.b(am8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                am8 am8Var3 = this.Y;
                q4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", am8Var3.b.a, am8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            a94 a94Var2 = this.Z;
            t84 t84Var = this.G.b;
            t84Var.j.e(new d24(t84Var, a94Var2, (byte) 8));
            this.Z = new a94(this.Y);
        }
    }

    public final void F(int i) {
        gh9 gh9Var = this.a[i];
        try {
            hy6 hy6Var = this.H.i;
            hy6Var.getClass();
            th0 d = gh9Var.d(hy6Var);
            d.getClass();
            rz9 rz9Var = d.r;
            rz9Var.getClass();
            rz9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = gh9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            p9c p9cVar = this.H.i.o;
            qnd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(mr4.c(((f94[]) p9cVar.d)[i].n())), e);
            p9c p9cVar2 = new p9c((fh9[]) ((fh9[]) p9cVar.c).clone(), (f94[]) ((f94[]) p9cVar.d).clone(), (r9c) p9cVar.e, (sx4) p9cVar.f);
            ((fh9[]) p9cVar2.c)[i] = null;
            ((f94[]) p9cVar2.d)[i] = null;
            h(i);
            hy6 hy6Var2 = this.H.i;
            hy6Var2.a(p9cVar2, this.Y.s, false, new boolean[hy6Var2.j.length]);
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
        nzb b;
        this.Z.a(1);
        int i = z84Var.a;
        int i2 = z84Var.b;
        int i3 = z84Var.c;
        mra mraVar = z84Var.d;
        q47 q47Var = this.I;
        ArrayList arrayList = q47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        q47Var.k = mraVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((p47) arrayList.get(min)).d;
            wjc.S(i, i2, i3, arrayList);
            while (min <= max) {
                p47 p47Var = (p47) arrayList.get(min);
                p47Var.d = i4;
                i4 += p47Var.a.o.e.o();
                min++;
            }
            b = q47Var.b();
        } else {
            b = q47Var.b();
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
        q4f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        de3Var.p = id;
        vm8 vm8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
        if (ce3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(vm8Var, obj);
        } else {
            ce3Var.a++;
        }
        ce3 ce3Var2 = (ce3) concurrentHashMap.get(vm8Var);
        ce3Var2.getClass();
        Integer num = (Integer) de3Var.n.get(vm8Var.a);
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
        am8 am8Var = this.Y;
        boolean z2 = am8Var.l;
        A0(this.Q.c(am8Var.e, z2), am8Var.n, am8Var.m, z2);
        q47 q47Var = this.I;
        ArrayList arrayList = q47Var.c;
        q4f.p(!q47Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            p47 p47Var = (p47) arrayList.get(i3);
            q47Var.e(p47Var);
            q47Var.h.add(p47Var);
        }
        q47Var.l = true;
        this.h.h(2);
    }

    public final void K(kt2 kt2Var) {
        sva svaVar;
        try {
            O(true, false, true, false);
            L();
            de3 de3Var = this.f;
            vm8 vm8Var = this.L;
            ConcurrentHashMap concurrentHashMap = de3Var.o;
            ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
            if (ce3Var != null) {
                int i = ce3Var.a - 1;
                ce3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(vm8Var);
                    de3Var.d();
                }
            }
            if (de3Var.o.isEmpty()) {
                de3Var.p = -1L;
            }
            b10 b10Var = this.Q;
            b10Var.c = null;
            b10Var.a();
            b10Var.b(0);
            lf3 lf3Var = this.d;
            if (lf3Var.h != null) {
                q4f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(lf3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (svaVar = lf3Var.i) != null) {
                svaVar.e();
                lf3Var.i = null;
            }
            lf3Var.a = null;
            lf3Var.b = null;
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
            gh9 gh9Var = this.a[i];
            th0 th0Var2 = gh9Var.a;
            boolean z2 = true;
            if (th0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
            th0Var2.t();
            gh9Var.e = false;
            th0 th0Var3 = gh9Var.c;
            if (th0Var3 != null) {
                if (th0Var3.n != 0) {
                    z2 = false;
                }
                q4f.p(z2);
                th0Var3.t();
                gh9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, mra mraVar) {
        boolean z = true;
        this.Z.a(1);
        q47 q47Var = this.I;
        q47Var.getClass();
        if (i < 0 || i > i2 || i2 > q47Var.c.size()) {
            z = false;
        }
        q4f.f(z);
        q47Var.k = mraVar;
        q47Var.f(i, i2);
        u(q47Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        hy6 hy6Var = this.H.i;
        if (hy6Var != null && hy6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        jy6 jy6Var;
        long j2;
        gh9[] gh9VarArr;
        f94[] f94VarArr;
        hy6 hy6Var = this.H.i;
        if (hy6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = hy6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((pg2) this.y.c).a(j3);
        for (gh9 gh9Var : this.a) {
            long j4 = this.n0;
            th0 d = gh9Var.d(hy6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (hy6 hy6Var2 = jy6Var.i; hy6Var2 != null; hy6Var2 = hy6Var2.m) {
            for (f94 f94Var : (f94[]) hy6Var2.o.d) {
                if (f94Var != null) {
                    f94Var.s();
                }
            }
        }
    }

    public final void R(nzb nzbVar, nzb nzbVar2) {
        if (nzbVar.p() && nzbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zt2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        gh9[] gh9VarArr;
        hy6 hy6Var;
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
        for (gh9 gh9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            th0 th0Var = gh9Var.c;
            th0 th0Var2 = gh9Var.a;
            if (gh9.k(th0Var2)) {
                j2 = th0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (th0Var != null && th0Var.n != 0) {
                j2 = Math.min(j2, th0Var.g(j5, j6));
            }
            j3 = Math.min(j3, wjc.i0(j2));
        }
        if (this.Y.m()) {
            hy6 hy6Var2 = this.H.i;
            if (hy6Var2 != null) {
                hy6Var = hy6Var2.m;
            } else {
                hy6Var = null;
            }
            if (hy6Var != null) {
                if ((((float) wjc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) hy6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        d47 d47Var = this.H.i.g.a;
        long X = X(d47Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            am8 am8Var = this.Y;
            this.Y = x(d47Var, X, am8Var.c, am8Var.d, z, 5);
        }
    }

    public final void W(defpackage.c94 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.W(c94):void");
    }

    public final long X(d47 d47Var, long j, boolean z, boolean z2) {
        jy6 jy6Var;
        gh9[] gh9VarArr;
        boolean z3;
        gh9[] gh9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        hy6 hy6Var = this.H.i;
        hy6 hy6Var2 = hy6Var;
        while (hy6Var2 != null && !d47Var.equals(hy6Var2.g.a)) {
            hy6Var2 = hy6Var2.m;
        }
        if (z || hy6Var != hy6Var2 || (hy6Var2 != null && hy6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (hy6Var2 != null) {
                while (true) {
                    jy6Var = this.H;
                    if (jy6Var.i == hy6Var2) {
                        break;
                    }
                    jy6Var.a();
                }
                jy6Var.s(hy6Var2);
                hy6Var2.p = 1000000000000L;
                q4f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(hy6Var2);
            }
        }
        f();
        if (this.U) {
            for (gh9 gh9Var : this.a) {
                if (gh9Var.j() && ((b = gh9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        jy6 jy6Var2 = this.H;
        if (hy6Var2 != null) {
            jy6Var2.s(hy6Var2);
            if (!hy6Var2.e) {
                hy6Var2.g = hy6Var2.g.b(j, -9223372036854775807L);
            } else if (hy6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && hy6Var2.g.a.equals(this.Y.b)) {
                        long j2 = hy6Var2.p + j;
                        boolean z5 = true;
                        for (gh9 gh9Var2 : this.a) {
                            if (gh9Var2.j()) {
                                th0 d = gh9Var2.d(hy6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            tp6 tp6Var = hy6Var2.a;
                            long j3 = this.Y.s;
                            t5a t5aVar = t5a.e;
                            if (tp6Var.h(j3, t5aVar) == hy6Var2.a.h(j, t5aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = hy6Var2.a.k(j);
                hy6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            jy6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(zm8 zm8Var) {
        zm8Var.getClass();
        gob gobVar = this.h;
        if (zm8Var.e == this.r) {
            synchronized (zm8Var) {
            }
            try {
                zm8Var.a.d(zm8Var.c, zm8Var.d);
                zm8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                gobVar.h(2);
                return;
            } catch (Throwable th) {
                zm8Var.a(true);
                throw th;
            }
        }
        gobVar.c(15, zm8Var).b();
    }

    public final void Z(zm8 zm8Var) {
        Looper looper = zm8Var.e;
        if (!looper.getThread().isAlive()) {
            qnd.f("TAG", "Trying to send message on a dead thread.");
            zm8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new zx3(this, zm8Var));
    }

    @Override
    public final void a(gy6 gy6Var) {
        this.h.c(8, gy6Var).b();
    }

    public final void a0(hy6 hy6Var) {
        for (int i = 0; i < this.a.length; i++) {
            hy6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, mr4 mr4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.o00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.b0(o00, boolean):void");
    }

    public final void c(y84 y84Var, int i) {
        this.Z.a(1);
        q47 q47Var = this.I;
        if (i == -1) {
            i = q47Var.c.size();
        }
        u(q47Var.a(i, y84Var.a, y84Var.b), false);
    }

    public final void c0(int i) {
        gh9[] gh9VarArr;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            byte b = th0Var.b;
            if (b == 1 || b == 2) {
                th0Var.d(10, Integer.valueOf(i));
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        gh9[] gh9VarArr;
        w1a w1aVar;
        for (gh9 gh9Var : this.a) {
            if (this.U) {
                w1aVar = this.T;
            } else {
                w1aVar = null;
            }
            gh9Var.a.d(18, w1aVar);
            th0 th0Var = gh9Var.c;
            if (th0Var != null) {
                th0Var.d(18, w1aVar);
            }
        }
    }

    public final void d0(boolean z, kt2 kt2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (gh9 gh9Var : this.a) {
                    gh9Var.n();
                }
            }
        }
        if (kt2Var != null) {
            kt2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (gh9 gh9Var : this.a) {
                if (gh9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(w84 w84Var) {
        gh9[] gh9VarArr;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 4) {
                th0Var.d(23, w84Var);
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(23, w84Var);
                }
            }
        }
    }

    public final void f() {
        gh9[] gh9VarArr;
        boolean z;
        th0 th0Var;
        if (this.P && e()) {
            for (gh9 gh9Var : this.a) {
                int c = gh9Var.c();
                ee3 ee3Var = this.y;
                if (gh9Var.g()) {
                    byte b = gh9Var.d;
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
                            th0Var = gh9Var.a;
                        } catch (RuntimeException e) {
                            qnd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        th0Var = gh9Var.c;
                        th0Var.getClass();
                    }
                    gh9Var.a(th0Var, ee3Var);
                    try {
                        gh9Var.l(z);
                    } catch (RuntimeException e2) {
                        qnd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    gh9Var.d = b2;
                }
                this.l0 -= c - gh9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(y84 y84Var) {
        this.Z.a(1);
        int i = y84Var.c;
        mra mraVar = y84Var.b;
        ArrayList arrayList = y84Var.a;
        if (i != -1) {
            this.m0 = new c94(new en8(arrayList, mraVar), y84Var.c, y84Var.d);
        }
        q47 q47Var = this.I;
        ArrayList arrayList2 = q47Var.c;
        q47Var.f(0, arrayList2.size());
        u(q47Var.a(arrayList2.size(), arrayList, mraVar), false);
    }

    @Override
    public final void g(cfa cfaVar) {
        this.h.c(9, (gy6) cfaVar).b();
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
        gh9[] gh9VarArr = this.a;
        int c = gh9VarArr[i].c();
        gh9 gh9Var = gh9VarArr[i];
        th0 th0Var = gh9Var.a;
        ee3 ee3Var = this.y;
        gh9Var.a(th0Var, ee3Var);
        th0 th0Var2 = gh9Var.c;
        if (th0Var2 != null) {
            byte b = gh9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            gh9Var.a(th0Var2, ee3Var);
            gh9Var.l(false);
            if (z) {
                th0 th0Var3 = gh9Var.a;
                th0Var2.getClass();
                th0Var2.d(17, th0Var3);
            }
        }
        gh9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(bm8 bm8Var) {
        this.h.g(16);
        ee3 ee3Var = this.y;
        ee3Var.c(bm8Var);
        bm8 i = ee3Var.i();
        w(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        gob gobVar;
        int i2;
        hy6 hy6Var;
        d47 d47Var;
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
                    W((c94) message.obj);
                    break;
                case 4:
                    h0((bm8) message.obj);
                    break;
                case 5:
                    this.S = (t5a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((kt2) message.obj);
                    return true;
                case 8:
                    v((gy6) message.obj);
                    break;
                case 9:
                    r((gy6) message.obj);
                    break;
                case 10:
                    this.d.i((o9c) message.obj);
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
                    Y((zm8) message.obj);
                    break;
                case 15:
                    Z((zm8) message.obj);
                    break;
                case 16:
                    bm8 bm8Var = (bm8) message.obj;
                    w(bm8Var, bm8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (mra) message.obj);
                    break;
                case 21:
                    n0((mra) message.obj);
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
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((imc) message.obj);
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
                    l0((w1a) message.obj);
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
            jy6 jy6Var = this.H;
            if (b == 1 && e.r == null) {
                gh9 gh9Var = this.a[e.f];
                hy6 hy6Var2 = jy6Var.i;
                while (true) {
                    if (hy6Var2 != null) {
                        if (gh9Var.i(hy6Var2)) {
                            break;
                        }
                        hy6Var2 = hy6Var2.m;
                    } else {
                        hy6Var2 = jy6Var.d();
                        break;
                    }
                }
                if (hy6Var2 != null) {
                    e = e.a(hy6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            gob gobVar2 = this.h;
            if (b2 == 1 && (d47Var = e.r) != null && A(i5, d47Var)) {
                this.v0 = true;
                f();
                hy6 k = jy6Var.k(i5);
                hy6 hy6Var3 = jy6Var.i;
                if (hy6Var3 != k) {
                    while (hy6Var3 != null) {
                        hy6 hy6Var4 = hy6Var3.m;
                        if (hy6Var4 == k) {
                            break;
                        }
                        hy6Var3 = hy6Var4;
                    }
                }
                jy6Var.s(hy6Var3);
                if (this.Y.e != 4) {
                    C();
                    gobVar2.h(2);
                }
            } else {
                f84 f84Var = this.r0;
                if (f84Var != null) {
                    f84Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && jy6Var.i != jy6Var.f()) {
                    hy6 hy6Var5 = jy6Var.i;
                    while (true) {
                        if (hy6Var5 != null) {
                            if (hy6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            hy6Var5 = hy6Var5.m;
                        } else {
                            hy6Var5 = jy6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        hy6Var = jy6Var.i;
                        if (hy6Var == hy6Var5) {
                            break;
                        }
                        jy6Var.a();
                    }
                    q4f.k(hy6Var);
                    E(message.what);
                    iy6 iy6Var = hy6Var.g;
                    d47 d47Var2 = iy6Var.a;
                    long j = iy6Var.b;
                    gobVar = gobVar2;
                    this.Y = x(d47Var2, j, iy6Var.d, j, true, 0);
                } else {
                    gobVar = gobVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    qnd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    fob c = gobVar.c(25, e);
                    Handler handler = gobVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    qnd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ii0 e2) {
            s(e2, 1002);
        } catch (j93 e3) {
            s(e3, e3.a);
        } catch (RuntimeException e4) {
            f84 f84Var2 = new f84(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1004);
            qnd.d("ExoPlayerImplInternal", "Playback error", f84Var2);
            v0(true, false);
            this.Y = this.Y.f(f84Var2);
        } catch (lt3 e5) {
            s(e5, e5.a);
        } catch (o48 e6) {
            boolean z7 = e6.a;
            byte b3 = e6.b;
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
                s(e6, i3);
            }
            i3 = i;
            s(e6, i3);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.i():void");
    }

    public final void i0(h84 h84Var) {
        this.t0 = h84Var;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.getClass();
        h84Var.getClass();
        if (!jy6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jy6Var.q.size(); i++) {
                ((hy6) jy6Var.q.get(i)).i();
            }
            jy6Var.q = arrayList;
            jy6Var.m = null;
            jy6Var.p();
        }
    }

    public final void j(hy6 hy6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        gh9 gh9Var = this.a[i];
        boolean j2 = gh9Var.j();
        th0 th0Var = gh9Var.a;
        if (!j2) {
            if (hy6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            p9c p9cVar = hy6Var.o;
            fh9 fh9Var = ((fh9[]) p9cVar.c)[i];
            f94 f94Var = ((f94[]) p9cVar.d)[i];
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
            rz9 rz9Var = hy6Var.c[i];
            long j3 = hy6Var.p;
            d47 d47Var = hy6Var.g.a;
            th0 th0Var2 = gh9Var.c;
            if (f94Var != null) {
                i2 = f94Var.length();
            } else {
                i2 = 0;
            }
            mr4[] mr4VarArr = new mr4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                f94Var.getClass();
                mr4VarArr[i3] = f94Var.i(i3);
            }
            byte b = gh9Var.d;
            ee3 ee3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                gh9Var.f = true;
                th0Var2.getClass();
                if (th0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                q4f.p(z6);
                th0Var2.d = fh9Var;
                th0Var2.H = d47Var;
                th0Var2.n = (byte) 1;
                th0Var2.r(z4, z2);
                th0Var2.C(mr4VarArr, rz9Var, j, j3, d47Var);
                th0Var2.D(j, z4, true);
                ee3Var.f(th0Var2);
            } else {
                gh9Var.e = true;
                if (th0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                q4f.p(z5);
                th0Var.d = fh9Var;
                th0Var.H = d47Var;
                th0Var.n = (byte) 1;
                th0Var.r(z4, z2);
                th0Var.C(mr4VarArr, rz9Var, j, j3, d47Var);
                th0Var.D(j, z4, true);
                ee3Var.f(th0Var);
            }
            x84 x84Var = new x84(this);
            th0 d = gh9Var.d(hy6Var);
            d.getClass();
            d.d(11, x84Var);
            if (z3 && z2) {
                gh9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.g = i;
        int w = jy6Var.w(nzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        gh9[] gh9VarArr;
        d94 d94Var;
        long j2;
        q4f.p(!z());
        hy6 d = this.H.d();
        p9c p9cVar = d.o;
        int i = 0;
        while (true) {
            gh9VarArr = this.a;
            if (i >= gh9VarArr.length) {
                break;
            }
            if (!p9cVar.q(i)) {
                gh9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < gh9VarArr.length) {
            if (p9cVar.q(i2) && !gh9VarArr[i2].i(d)) {
                d94Var = this;
                j2 = j;
                d94Var.j(d, i2, zArr[i2], j2);
            } else {
                d94Var = this;
                j2 = j;
            }
            i2++;
            this = d94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            c94 c94Var = this.W;
            gob gobVar = this.h;
            if (c94Var != null && this.V && !gobVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new en3(this, i, (byte) 7));
            }
            this.X = 0;
            this.V = false;
            gobVar.g(37);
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

    public final long l(nzb nzbVar, Object obj, long j) {
        kzb kzbVar = this.w;
        int i = nzbVar.g(obj, kzbVar).c;
        mzb mzbVar = this.s;
        nzbVar.n(i, mzbVar);
        if (mzbVar.e == -9223372036854775807L || !mzbVar.a() || !mzbVar.h) {
            return -9223372036854775807L;
        }
        return wjc.T(wjc.E(mzbVar.f) - mzbVar.e) - (j + kzbVar.e);
    }

    public final void l0(w1a w1aVar) {
        this.T = w1aVar;
        d();
    }

    public final Pair m(nzb nzbVar) {
        long j = 0;
        if (nzbVar.p()) {
            return Pair.create(am8.u, 0L);
        }
        int a = nzbVar.a(this.h0);
        Pair i = nzbVar.i(this.s, this.w, a, -9223372036854775807L);
        d47 u = this.H.u(this.Y, nzbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            kzb kzbVar = this.w;
            nzbVar.g(obj, kzbVar);
            if (u.c == kzbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        nzb nzbVar = this.Y.a;
        jy6 jy6Var = this.H;
        jy6Var.h = z;
        int w = jy6Var.w(nzbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(hy6 hy6Var, int i) {
        if (hy6Var == null) {
            return 0L;
        }
        if (hy6Var.e) {
            gh9[] gh9VarArr = this.a;
            if (gh9VarArr[i].i(hy6Var)) {
                th0 d = gh9VarArr[i].d(hy6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return hy6Var.p;
    }

    public final void n0(mra mraVar) {
        this.Z.a(1);
        q47 q47Var = this.I;
        int size = q47Var.c.size();
        if (mraVar.c() != size) {
            mraVar = mraVar.a().b(0, size);
        }
        q47Var.k = mraVar;
        u(q47Var.b(), false);
    }

    public final long o(long j) {
        hy6 hy6Var = this.H.l;
        if (hy6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - hy6Var.p));
    }

    public final void o0(int i) {
        am8 am8Var = this.Y;
        if (am8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && am8Var.p) {
                am8Var = am8Var.i(false);
                this.Y = am8Var;
            }
            this.Y = am8Var.h(i);
        }
    }

    public final void p(int i) {
        am8 am8Var = this.Y;
        A0(i, am8Var.n, am8Var.m, am8Var.l);
    }

    public final void p0(imc imcVar) {
        gh9[] gh9VarArr;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            byte b = th0Var.b;
            if (b == 2 || b == 4) {
                th0Var.d(7, imcVar);
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(7, imcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, kt2 kt2Var) {
        gh9[] gh9VarArr;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 2) {
                byte b = gh9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    th0Var.d(1, obj);
                } else {
                    th0 th0Var2 = gh9Var.c;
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

    public final void r(gy6 gy6Var) {
        jy6 jy6Var = this.H;
        hy6 hy6Var = jy6Var.l;
        if (hy6Var != null && hy6Var.a == gy6Var) {
            jy6Var.r(this.n0);
            C();
            return;
        }
        hy6 hy6Var2 = jy6Var.m;
        if (hy6Var2 != null && hy6Var2.a == gy6Var) {
            D();
        }
    }

    public final void r0(float f) {
        gh9[] gh9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.a;
            if (th0Var.b == 1) {
                th0Var.d(2, Float.valueOf(f2));
                th0 th0Var2 = gh9Var.c;
                if (th0Var2 != null) {
                    th0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        f84 f84Var = new f84(0, iOException, i);
        hy6 hy6Var = this.H.i;
        if (hy6Var != null) {
            f84Var = f84Var.a(hy6Var.g.a);
        }
        qnd.d("ExoPlayerImplInternal", "Playback error", f84Var);
        v0(false, false);
        this.Y = this.Y.f(f84Var);
    }

    public final boolean s0() {
        am8 am8Var = this.Y;
        if (am8Var.l && am8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        d47 d47Var;
        long d;
        hy6 hy6Var = this.H.l;
        if (hy6Var == null) {
            d47Var = this.Y.b;
        } else {
            d47Var = hy6Var.g.a;
        }
        boolean equals = this.Y.k.equals(d47Var);
        if (!equals) {
            this.Y = this.Y.c(d47Var);
        }
        am8 am8Var = this.Y;
        if (hy6Var == null) {
            d = am8Var.s;
        } else {
            d = hy6Var.d();
        }
        am8Var.q = d;
        am8 am8Var2 = this.Y;
        am8Var2.r = o(am8Var2.q);
        if ((!equals || z) && hy6Var != null && hy6Var.e) {
            y0(hy6Var.g.a, hy6Var.o);
        }
    }

    public final boolean t0(nzb nzbVar, d47 d47Var) {
        if (!d47Var.c() && !nzbVar.p()) {
            int i = nzbVar.g(d47Var.a, this.w).c;
            mzb mzbVar = this.s;
            nzbVar.n(i, mzbVar);
            if (mzbVar.a() && mzbVar.h && mzbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.nzb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.u(nzb, boolean):void");
    }

    public final void u0() {
        hy6 hy6Var = this.H.i;
        if (hy6Var != null) {
            p9c p9cVar = hy6Var.o;
            int i = 0;
            while (true) {
                gh9[] gh9VarArr = this.a;
                if (i < gh9VarArr.length) {
                    if (p9cVar.q(i)) {
                        gh9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(gy6 gy6Var) {
        hy6 hy6Var;
        d94 d94Var;
        jy6 jy6Var = this.H;
        hy6 hy6Var2 = jy6Var.l;
        ee3 ee3Var = this.y;
        if (hy6Var2 != null && hy6Var2.a == gy6Var) {
            hy6Var2.getClass();
            if (!hy6Var2.e) {
                float f = ee3Var.i().a;
                am8 am8Var = this.Y;
                hy6Var2.f(f, am8Var.a, am8Var.l);
            }
            y0(hy6Var2.g.a, hy6Var2.o);
            if (hy6Var2 == jy6Var.i) {
                Q(hy6Var2.g.b, true);
                q4f.p(!z());
                k(jy6Var.d().e(), new boolean[this.a.length]);
                a0(hy6Var2);
                am8 am8Var2 = this.Y;
                d47 d47Var = am8Var2.b;
                long j = hy6Var2.g.b;
                d94Var = this;
                d94Var.Y = x(d47Var, j, am8Var2.c, j, false, 5);
            } else {
                d94Var = this;
            }
            d94Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < jy6Var.q.size()) {
                hy6Var = (hy6) jy6Var.q.get(i);
                if (hy6Var.a == gy6Var) {
                    break;
                }
                i++;
            } else {
                hy6Var = null;
                break;
            }
        }
        if (hy6Var != null) {
            q4f.p(!hy6Var.e);
            float f2 = ee3Var.i().a;
            am8 am8Var3 = this.Y;
            hy6Var.f(f2, am8Var3.a, am8Var3.l);
            hy6 hy6Var3 = jy6Var.m;
            if (hy6Var3 != null && hy6Var3.a == gy6Var) {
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
        vm8 vm8Var = this.L;
        ce3 ce3Var = (ce3) concurrentHashMap.get(vm8Var);
        if (ce3Var != null) {
            int i = ce3Var.a - 1;
            ce3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(vm8Var);
                de3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(bm8 bm8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(bm8Var);
        }
        float f2 = bm8Var.a;
        hy6 hy6Var = this.H.i;
        while (true) {
            i = 0;
            if (hy6Var == null) {
                break;
            }
            f94[] f94VarArr = (f94[]) hy6Var.o.d;
            int length = f94VarArr.length;
            while (i < length) {
                f94 f94Var = f94VarArr[i];
                if (f94Var != null) {
                    f94Var.q(f2);
                }
                i++;
            }
            hy6Var = hy6Var.m;
        }
        gh9[] gh9VarArr = this.a;
        int length2 = gh9VarArr.length;
        while (i < length2) {
            gh9 gh9Var = gh9VarArr[i];
            float f3 = bm8Var.a;
            gh9Var.a.E(f, f3);
            th0 th0Var = gh9Var.c;
            if (th0Var != null) {
                th0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        gh9[] gh9VarArr;
        ee3 ee3Var = this.y;
        ee3Var.b = false;
        pg2 pg2Var = (pg2) ee3Var.c;
        if (pg2Var.c) {
            pg2Var.a(pg2Var.j());
            pg2Var.c = false;
        }
        for (gh9 gh9Var : this.a) {
            th0 th0Var = gh9Var.c;
            th0 th0Var2 = gh9Var.a;
            if (gh9.k(th0Var2)) {
                gh9.b(th0Var2);
            }
            if (th0Var != null && th0Var.n != 0) {
                gh9.b(th0Var);
            }
        }
    }

    public final am8 x(d47 d47Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        yf9 yf9Var;
        hy6 hy6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && d47Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        am8 am8Var = this.Y;
        g9c g9cVar = am8Var.h;
        p9c p9cVar = am8Var.i;
        List list = am8Var.j;
        if (this.I.l) {
            hy6 hy6Var2 = this.H.i;
            if (hy6Var2 == null) {
                g9cVar = g9c.d;
                p9cVar = this.e;
            } else {
                g9cVar = hy6Var2.n;
                p9cVar = hy6Var2.o;
            }
            f94[] f94VarArr = (f94[]) p9cVar.d;
            ?? js5Var = new js5(4);
            boolean z6 = false;
            for (f94 f94Var : f94VarArr) {
                if (f94Var != null) {
                    lk7 lk7Var = f94Var.i(0).m;
                    if (lk7Var == null) {
                        js5Var.c(new lk7(new jk7[0]));
                    } else {
                        js5Var.c(lk7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                yf9Var = js5Var.f();
            } else {
                ps5 ps5Var = rs5.b;
                yf9Var = yf9.e;
            }
            list = yf9Var;
            if (hy6Var2 != null) {
                iy6 iy6Var = hy6Var2.g;
                if (iy6Var.d != j2) {
                    hy6Var2.g = iy6Var.a(j2);
                }
            }
            gh9[] gh9VarArr = this.a;
            if (!z() && (hy6Var = this.H.i) != null) {
                p9c p9cVar2 = hy6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < gh9VarArr.length) {
                        if (p9cVar2.q(i2)) {
                            if (gh9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((fh9[]) p9cVar2.c)[i2].a != 0) {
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
        } else if (!d47Var.equals(am8Var.b)) {
            g9cVar = g9c.d;
            p9cVar = this.e;
            ps5 ps5Var2 = rs5.b;
            list = yf9.e;
        }
        p9c p9cVar3 = p9cVar;
        List list2 = list;
        g9c g9cVar2 = g9cVar;
        if (z) {
            a94 a94Var = this.Z;
            if (a94Var.d && a94Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                q4f.f(z3);
            } else {
                a94Var.a = true;
                a94Var.d = true;
                a94Var.e = i;
            }
        }
        am8 am8Var2 = this.Y;
        return am8Var2.d(d47Var, j, j2, j3, o(am8Var2.q), g9cVar2, p9cVar3, list2);
    }

    public final void x0() {
        boolean z;
        hy6 hy6Var = this.H.l;
        if (!this.f0 && (hy6Var == null || !hy6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        am8 am8Var = this.Y;
        if (z != am8Var.g) {
            this.Y = am8Var.b(z);
        }
    }

    public final void y0(defpackage.d47 r9, defpackage.p9c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d94.y0(d47, p9c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            jy6 jy6Var = this.H;
            if (jy6Var.i != jy6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        q47 q47Var = this.I;
        q47Var.getClass();
        ArrayList arrayList = q47Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        q4f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((p47) arrayList.get(i3)).a.t((nx6) list.get(i3 - i));
        }
        u(q47Var.b(), false);
    }
}
