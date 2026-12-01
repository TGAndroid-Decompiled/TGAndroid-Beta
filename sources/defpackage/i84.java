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
public final class i84 implements Handler.Callback, ax6, zjc {
    public static final long x0 = mhc.i0(10000);
    public final ArrayList E;
    public final ylb F;
    public final p74 G;
    public final ex6 H;
    public final l37 I;
    public final id3 J;
    public final short K;
    public final yk8 L;
    public final boolean M;
    public final kb3 N;
    public final amb O;
    public final boolean P;
    public final n00 Q;
    public boolean R;
    public v3a S;
    public zz9 T;
    public boolean U;
    public boolean V;
    public h84 W;
    public int X;
    public dk8 Y;
    public f84 Z;
    public final lf9[] a;
    public boolean a0;
    public final fh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final se3 d;
    public boolean d0;
    public final i7c e;
    public long e0;
    public final kd3 f;
    public boolean f0;
    public int g0;
    public final amb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public h84 m0;
    public final qqf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public k74 r0;
    public final dxb s;
    public long s0;
    public m74 t0;
    public long u0;
    public boolean v0;
    public final bxb w;
    public float w0;
    public final long x;
    public final ld3 y;

    public i84(Context context, fh0[] fh0VarArr, fh0[] fh0VarArr2, se3 se3Var, i7c i7cVar, kd3 kd3Var, rb3 rb3Var, int i, boolean z, kb3 kb3Var, v3a v3aVar, id3 id3Var, long j, boolean z2, Looper looper, ylb ylbVar, p74 p74Var, yk8 yk8Var, final zjc zjcVar, boolean z3) {
        m74 m74Var = m74.a;
        this.u0 = -9223372036854775807L;
        this.G = p74Var;
        this.d = se3Var;
        this.e = i7cVar;
        this.f = kd3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = v3aVar;
        this.J = id3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ylbVar;
        this.L = yk8Var;
        this.t0 = m74Var;
        this.N = kb3Var;
        this.w0 = 1.0f;
        this.T = zz9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = kd3Var.m;
        axb axbVar = exb.a;
        dk8 k = dk8.k(i7cVar);
        this.Y = k;
        this.Z = new f84(k);
        this.b = new fh0[fh0VarArr.length];
        this.c = new boolean[fh0VarArr.length];
        se3Var.getClass();
        this.a = new lf9[fh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < fh0VarArr.length; i2++) {
            fh0 fh0Var = fh0VarArr[i2];
            fh0Var.e = i2;
            fh0Var.f = yk8Var;
            fh0Var.h = ylbVar;
            this.b[i2] = fh0Var;
            fh0 fh0Var2 = this.b[i2];
            synchronized (fh0Var2.a) {
                fh0Var2.J = se3Var;
            }
            fh0 fh0Var3 = fh0VarArr2[i2];
            if (fh0Var3 != null) {
                fh0Var3.e = i2;
                fh0Var3.f = yk8Var;
                fh0Var3.h = ylbVar;
                z4 = true;
            }
            this.a[i2] = new lf9(fh0VarArr[i2], fh0Var3, i2);
        }
        this.P = z4;
        this.y = new ld3(this, ylbVar);
        this.E = new ArrayList();
        this.s = new dxb();
        this.w = new bxb();
        y1f.p(se3Var.a == null);
        se3Var.a = this;
        se3Var.b = rb3Var;
        se3Var.g = se3Var.f;
        this.q0 = true;
        amb a = ylbVar.a(looper, null);
        this.O = a;
        this.H = new ex6(kb3Var, a, new ov3(this, (byte) 15), fh0VarArr.length);
        this.I = new l37(this, kb3Var, a, yk8Var, rb3Var);
        qqf qqfVar = new qqf((byte) 2);
        this.n = qqfVar;
        Looper p = qqfVar.p();
        this.r = p;
        amb a2 = ylbVar.a(p, this);
        this.h = a2;
        this.Q = new n00(context, p, this);
        a2.c(35, new zjc() {
            @Override
            public final void b(long j2, long j3, jq4 jq4Var, MediaFormat mediaFormat) {
                zjcVar.b(j2, j3, jq4Var, mediaFormat);
                i84.this.b(j2, j3, jq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new b84(this)).b();
    }

    public static Pair S(exb exbVar, h84 h84Var, boolean z, int i, boolean z2, dxb dxbVar, bxb bxbVar) {
        exb exbVar2;
        int T;
        exb exbVar3 = h84Var.a;
        if (!exbVar.p()) {
            if (exbVar3.p()) {
                exbVar2 = exbVar;
            } else {
                exbVar2 = exbVar3;
            }
            try {
                Pair i2 = exbVar2.i(dxbVar, bxbVar, h84Var.b, h84Var.c);
                if (!exbVar.equals(exbVar2)) {
                    if (exbVar.b(i2.first) != -1) {
                        if (exbVar2.g(i2.first, bxbVar).f && exbVar2.m(bxbVar.c, dxbVar, 0L).m == exbVar2.b(i2.first)) {
                            return exbVar.i(dxbVar, bxbVar, exbVar.g(i2.first, bxbVar).c, h84Var.c);
                        }
                    } else if (z && (T = T(dxbVar, bxbVar, i, z2, i2.first, exbVar2, exbVar)) != -1) {
                        return exbVar.i(dxbVar, bxbVar, T, -9223372036854775807L);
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

    public static int T(dxb dxbVar, bxb bxbVar, int i, boolean z, Object obj, exb exbVar, exb exbVar2) {
        dxb dxbVar2 = dxbVar;
        exb exbVar3 = exbVar;
        Object obj2 = exbVar3.m(exbVar3.g(obj, bxbVar).c, dxbVar, 0L).a;
        for (int i2 = 0; i2 < exbVar2.o(); i2++) {
            if (exbVar2.m(i2, dxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = exbVar3.b(obj);
        int h = exbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            exb exbVar4 = exbVar3;
            int d = exbVar4.d(b, bxbVar, dxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = exbVar2.b(exbVar4.l(d));
            i4++;
            exbVar3 = exbVar4;
            b = d;
            dxbVar2 = dxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return exbVar2.f(i3, bxbVar, false).c;
    }

    public static boolean x(cx6 cx6Var) {
        ux9[] ux9VarArr;
        long e;
        if (cx6Var != null) {
            try {
                oo6 oo6Var = cx6Var.a;
                if (!cx6Var.e) {
                    oo6Var.j();
                } else {
                    for (ux9 ux9Var : cx6Var.c) {
                        if (ux9Var != null) {
                            ux9Var.g();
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
        dk8 dk8Var = this.Y;
        if (dk8Var.l != z2 || dk8Var.n != i2 || dk8Var.m != i3) {
            this.Y = dk8Var.e(i3, i2, z2);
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
                dk8 dk8Var2 = this.Y;
                if (dk8Var2.p) {
                    this.Y = dk8Var2.i(false);
                }
                ex6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            amb ambVar = this.h;
            if (i4 == 3) {
                ld3 ld3Var = this.y;
                ld3Var.b = true;
                ((cg2) ld3Var.c).b();
                u0();
                ambVar.h(2);
            } else if (i4 == 2) {
                ambVar.h(2);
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
                    dk8 dk8Var = this.Y;
                    this.Y = w(dk8Var.b, j, dk8Var.c, j, true, 5);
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
                    ek8 i = mp6Var.i();
                    if (!i.equals((ek8) cg2Var.e)) {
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
                    dk8 dk8Var2 = this.Y;
                    dk8Var2.a.b(dk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        nic.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        nic.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z = !this.Z.d;
                    dk8 dk8Var3 = this.Y;
                    this.Y = w(dk8Var3.b, j7, dk8Var3.c, j7, z, 6);
                } else {
                    dk8 dk8Var4 = this.Y;
                    dk8Var4.s = j7;
                    dk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            dk8 dk8Var5 = this.Y;
            dk8Var5.r = n(dk8Var5.q);
            dk8 dk8Var6 = this.Y;
            if (dk8Var6.l && dk8Var6.e == 3 && t0(dk8Var6.a, dk8Var6.b)) {
                dk8 dk8Var7 = this.Y;
                float f2 = 1.0f;
                if (dk8Var7.o.a == 1.0f) {
                    id3 id3Var = this.J;
                    long k = k(dk8Var7.a, dk8Var7.b.a, dk8Var7.s);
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
                            float T = (float) mhc.T(j3);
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
                            j4 = mhc.j(k - (Math.max(0.0f, id3Var.k - 1.0f) / 1.0E-7f), id3Var.h, j11);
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
                            f2 = mhc.h((f * ((float) j14)) + 1.0f, id3Var.j, id3Var.i);
                            id3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        ek8 ek8Var = new ek8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(ek8Var);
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
            yk8 yk8Var = this.L;
            exb exbVar = this.Y.a;
            y27 y27Var = cx6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            kd6 kd6Var = new kd6(yk8Var, exbVar, y27Var, n, f, this.d0, j);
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
            y1f.f(z);
            be6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            y1f.f(z2);
            be6Var.c = j2;
            ce6 ce6Var = new ce6(be6Var);
            if (cx6Var4.m == null) {
                z3 = true;
            }
            y1f.p(z3);
            cx6Var4.a.r(ce6Var);
        }
        x0();
    }

    public final void C0(exb exbVar, y27 y27Var, exb exbVar2, y27 y27Var2, long j, boolean z) {
        Object obj;
        ek8 ek8Var;
        boolean t0 = t0(exbVar, y27Var);
        Object obj2 = y27Var.a;
        if (!t0) {
            if (y27Var.c()) {
                ek8Var = ek8.d;
            } else {
                ek8Var = this.Y.o;
            }
            ld3 ld3Var = this.y;
            if (!ld3Var.i().equals(ek8Var)) {
                this.h.g(16);
                ld3Var.c(ek8Var);
                v(this.Y.o, ek8Var.a, false, false);
                return;
            }
            return;
        }
        bxb bxbVar = this.w;
        int i = exbVar.g(obj2, bxbVar).c;
        dxb dxbVar = this.s;
        exbVar.n(i, dxbVar);
        cw6 cw6Var = dxbVar.i;
        String str = mhc.a;
        id3 id3Var = this.J;
        id3Var.getClass();
        id3Var.c = mhc.T(cw6Var.a);
        id3Var.f = mhc.T(cw6Var.b);
        id3Var.g = mhc.T(cw6Var.c);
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
            id3Var.d = k(exbVar, obj2, j);
            id3Var.a();
            return;
        }
        Object obj3 = dxbVar.a;
        if (!exbVar2.p()) {
            obj = exbVar2.m(exbVar2.g(y27Var2.a, bxbVar).c, dxbVar, 0L).a;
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
                exb exbVar = this.Y.a;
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
                y1f.f(z);
                be6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                y1f.f(z2);
                be6Var.c = j2;
                ce6 ce6Var = new ce6(be6Var);
                if (cx6Var.m != null) {
                    z3 = false;
                }
                y1f.p(z3);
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
        dk8 dk8Var = this.Y;
        boolean z3 = f84Var.a;
        if (f84Var.b != dk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        f84Var.a = z4;
        f84Var.b = dk8Var;
        if (z4) {
            if (!dk8Var.a.p()) {
                dk8 dk8Var2 = this.Y;
                if (dk8Var2.a.b(dk8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                dk8 dk8Var3 = this.Y;
                y1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", dk8Var3.b.a, dk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            f84 f84Var2 = this.Z;
            y74 y74Var = this.G.b;
            y74Var.j.e(new h14(y74Var, f84Var2, (byte) 8));
            this.Z = new f84(this.Y);
        }
    }

    public final void F(int i) {
        lf9 lf9Var = this.a[i];
        try {
            cx6 cx6Var = this.H.i;
            cx6Var.getClass();
            fh0 d = lf9Var.d(cx6Var);
            d.getClass();
            ux9 ux9Var = d.r;
            ux9Var.getClass();
            ux9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = lf9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            i7c i7cVar = this.H.i.o;
            bld.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(jq4.c(((k84[]) i7cVar.d)[i].n())), e);
            i7c i7cVar2 = new i7c((kf9[]) ((kf9[]) i7cVar.c).clone(), (k84[]) ((k84[]) i7cVar.d).clone(), (k7c) i7cVar.e, (ow4) i7cVar.f);
            ((kf9[]) i7cVar2.c)[i] = null;
            ((k84[]) i7cVar2.d)[i] = null;
            g(i);
            cx6 cx6Var2 = this.H.i;
            cx6Var2.a(i7cVar2, this.Y.s, false, new boolean[cx6Var2.j.length]);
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
        exb b;
        this.Z.a(1);
        int i = e84Var.a;
        int i2 = e84Var.b;
        int i3 = e84Var.c;
        qpa qpaVar = e84Var.d;
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        l37Var.k = qpaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((k37) arrayList.get(min)).d;
            mhc.S(i, i2, i3, arrayList);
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
        y1f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        kd3Var.p = id;
        yk8 yk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
        if (jd3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(yk8Var, obj);
        } else {
            jd3Var.a++;
        }
        jd3 jd3Var2 = (jd3) concurrentHashMap.get(yk8Var);
        jd3Var2.getClass();
        Integer num = (Integer) kd3Var.n.get(yk8Var.a);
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
        dk8 dk8Var = this.Y;
        boolean z2 = dk8Var.l;
        A0(this.Q.c(dk8Var.e, z2), dk8Var.n, dk8Var.m, z2);
        l37 l37Var = this.I;
        ArrayList arrayList = l37Var.c;
        y1f.p(!l37Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            k37 k37Var = (k37) arrayList.get(i3);
            l37Var.e(k37Var);
            l37Var.h.add(k37Var);
        }
        l37Var.l = true;
        this.h.h(2);
    }

    public final void K(rs2 rs2Var) {
        mta mtaVar;
        try {
            O(true, false, true, false);
            L();
            kd3 kd3Var = this.f;
            yk8 yk8Var = this.L;
            ConcurrentHashMap concurrentHashMap = kd3Var.o;
            jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
            if (jd3Var != null) {
                int i = jd3Var.a - 1;
                jd3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(yk8Var);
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
                y1f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(se3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (mtaVar = se3Var.i) != null) {
                mtaVar.e();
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
            lf9 lf9Var = this.a[i];
            fh0 fh0Var2 = lf9Var.a;
            boolean z2 = true;
            if (fh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            y1f.p(z);
            fh0Var2.t();
            lf9Var.e = false;
            fh0 fh0Var3 = lf9Var.c;
            if (fh0Var3 != null) {
                if (fh0Var3.n != 0) {
                    z2 = false;
                }
                y1f.p(z2);
                fh0Var3.t();
                lf9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, qpa qpaVar) {
        boolean z = true;
        this.Z.a(1);
        l37 l37Var = this.I;
        l37Var.getClass();
        if (i < 0 || i > i2 || i2 > l37Var.c.size()) {
            z = false;
        }
        y1f.f(z);
        l37Var.k = qpaVar;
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
        lf9[] lf9VarArr;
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
        for (lf9 lf9Var : this.a) {
            long j4 = this.n0;
            fh0 d = lf9Var.d(cx6Var);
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

    public final void R(exb exbVar, exb exbVar2) {
        if (exbVar.p() && exbVar2.p()) {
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
        lf9[] lf9VarArr;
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
        for (lf9 lf9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            fh0 fh0Var = lf9Var.c;
            fh0 fh0Var2 = lf9Var.a;
            if (lf9.k(fh0Var2)) {
                j2 = fh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (fh0Var != null && fh0Var.n != 0) {
                j2 = Math.min(j2, fh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, mhc.i0(j2));
        }
        if (this.Y.m()) {
            cx6 cx6Var2 = this.H.i;
            if (cx6Var2 != null) {
                cx6Var = cx6Var2.m;
            } else {
                cx6Var = null;
            }
            if (cx6Var != null) {
                if ((((float) mhc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) cx6Var.e())) {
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
            dk8 dk8Var = this.Y;
            this.Y = w(y27Var, X, dk8Var.c, dk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.h84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.W(h84):void");
    }

    public final long X(y27 y27Var, long j, boolean z, boolean z2) {
        ex6 ex6Var;
        lf9[] lf9VarArr;
        boolean z3;
        lf9[] lf9VarArr2;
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
                y1f.p(!y());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(cx6Var2);
            }
        }
        f();
        if (this.U) {
            for (lf9 lf9Var : this.a) {
                if (lf9Var.j() && ((b = lf9Var.a.b) == 2 || b == 4)) {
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
                        for (lf9 lf9Var2 : this.a) {
                            if (lf9Var2.j()) {
                                fh0 d = lf9Var2.d(cx6Var2);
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
                            v3a v3aVar = v3a.e;
                            if (oo6Var.h(j3, v3aVar) == cx6Var2.a.h(j, v3aVar)) {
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

    public final void Y(cl8 cl8Var) {
        cl8Var.getClass();
        amb ambVar = this.h;
        if (cl8Var.e == this.r) {
            synchronized (cl8Var) {
            }
            try {
                cl8Var.a.d(cl8Var.c, cl8Var.d);
                cl8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                ambVar.h(2);
                return;
            } catch (Throwable th) {
                cl8Var.a(true);
                throw th;
            }
        }
        ambVar.c(15, cl8Var).b();
    }

    public final void Z(cl8 cl8Var) {
        Looper looper = cl8Var.e;
        if (!looper.getThread().isAlive()) {
            bld.f("TAG", "Trying to send message on a dead thread.");
            cl8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new zw3(this, cl8Var));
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
        lf9[] lf9VarArr;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            byte b = fh0Var.b;
            if (b == 1 || b == 2) {
                fh0Var.d(10, Integer.valueOf(i));
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        lf9[] lf9VarArr;
        zz9 zz9Var;
        for (lf9 lf9Var : this.a) {
            if (this.U) {
                zz9Var = this.T;
            } else {
                zz9Var = null;
            }
            lf9Var.a.d(18, zz9Var);
            fh0 fh0Var = lf9Var.c;
            if (fh0Var != null) {
                fh0Var.d(18, zz9Var);
            }
        }
    }

    public final void d0(boolean z, rs2 rs2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (lf9 lf9Var : this.a) {
                    lf9Var.n();
                }
            }
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (lf9 lf9Var : this.a) {
                if (lf9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(b84 b84Var) {
        lf9[] lf9VarArr;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 4) {
                fh0Var.d(23, b84Var);
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(23, b84Var);
                }
            }
        }
    }

    public final void f() {
        lf9[] lf9VarArr;
        boolean z;
        fh0 fh0Var;
        if (this.P && e()) {
            for (lf9 lf9Var : this.a) {
                int c = lf9Var.c();
                ld3 ld3Var = this.y;
                if (lf9Var.g()) {
                    byte b = lf9Var.d;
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
                            fh0Var = lf9Var.a;
                        } catch (RuntimeException e) {
                            bld.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        fh0Var = lf9Var.c;
                        fh0Var.getClass();
                    }
                    lf9Var.a(fh0Var, ld3Var);
                    try {
                        lf9Var.l(z);
                    } catch (RuntimeException e2) {
                        bld.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    lf9Var.d = b2;
                }
                this.l0 -= c - lf9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(d84 d84Var) {
        this.Z.a(1);
        int i = d84Var.c;
        qpa qpaVar = d84Var.b;
        ArrayList arrayList = d84Var.a;
        if (i != -1) {
            this.m0 = new h84(new hl8(arrayList, qpaVar), d84Var.c, d84Var.d);
        }
        l37 l37Var = this.I;
        ArrayList arrayList2 = l37Var.c;
        l37Var.f(0, arrayList2.size());
        t(l37Var.a(arrayList2.size(), arrayList, qpaVar), false);
    }

    public final void g(int i) {
        lf9[] lf9VarArr = this.a;
        int c = lf9VarArr[i].c();
        lf9 lf9Var = lf9VarArr[i];
        fh0 fh0Var = lf9Var.a;
        ld3 ld3Var = this.y;
        lf9Var.a(fh0Var, ld3Var);
        fh0 fh0Var2 = lf9Var.c;
        if (fh0Var2 != null) {
            byte b = lf9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            lf9Var.a(fh0Var2, ld3Var);
            lf9Var.l(false);
            if (z) {
                fh0 fh0Var3 = lf9Var.a;
                fh0Var2.getClass();
                fh0Var2.d(17, fh0Var3);
            }
        }
        lf9Var.d = (byte) 0;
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

    public final void h0(ek8 ek8Var) {
        this.h.g(16);
        ld3 ld3Var = this.y;
        ld3Var.c(ek8Var);
        ek8 i = ld3Var.i();
        v(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        amb ambVar;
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
                    h0((ek8) message.obj);
                    break;
                case 5:
                    this.S = (v3a) message.obj;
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
                    this.d.i((h7c) message.obj);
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
                    Y((cl8) message.obj);
                    break;
                case 15:
                    Z((cl8) message.obj);
                    break;
                case 16:
                    ek8 ek8Var = (ek8) message.obj;
                    v(ek8Var, ek8Var.a, true, false);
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
                    M(message.arg1, message.arg2, (qpa) message.obj);
                    break;
                case 21:
                    n0((qpa) message.obj);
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
                    p0((zjc) message.obj);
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
                    l0((zz9) message.obj);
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
            bld.d("ExoPlayerImplInternal", "Playback error", k74Var);
            v0(true, false);
            this.Y = this.Y.f(k74Var);
        } catch (k74 e2) {
            e = e2;
            byte b = e.d;
            ex6 ex6Var = this.H;
            if (b == 1 && e.r == null) {
                lf9 lf9Var = this.a[e.f];
                cx6 cx6Var2 = ex6Var.i;
                while (true) {
                    if (cx6Var2 != null) {
                        if (lf9Var.i(cx6Var2)) {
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
            amb ambVar2 = this.h;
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
                    ambVar2.h(2);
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
                    y1f.k(cx6Var);
                    E(message.what);
                    dx6 dx6Var = cx6Var.g;
                    y27 y27Var2 = dx6Var.a;
                    long j = dx6Var.b;
                    ambVar = ambVar2;
                    this.Y = w(y27Var2, j, dx6Var.d, j, true, 0);
                } else {
                    ambVar = ambVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    bld.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    zlb c = ambVar.c(25, e);
                    Handler handler = ambVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bld.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (ps3 e3) {
            r(e3, e3.a);
        } catch (q28 e4) {
            boolean z7 = e4.a;
            byte b3 = e4.b;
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
                r(e4, i3);
            }
            i3 = i;
            r(e4, i3);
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
        lf9 lf9Var = this.a[i];
        boolean j2 = lf9Var.j();
        fh0 fh0Var = lf9Var.a;
        if (!j2) {
            if (cx6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            i7c i7cVar = cx6Var.o;
            kf9 kf9Var = ((kf9[]) i7cVar.c)[i];
            k84 k84Var = ((k84[]) i7cVar.d)[i];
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
            ux9 ux9Var = cx6Var.c[i];
            long j3 = cx6Var.p;
            y27 y27Var = cx6Var.g.a;
            fh0 fh0Var2 = lf9Var.c;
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
            byte b = lf9Var.d;
            ld3 ld3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                lf9Var.f = true;
                fh0Var2.getClass();
                if (fh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                y1f.p(z6);
                fh0Var2.d = kf9Var;
                fh0Var2.H = y27Var;
                fh0Var2.n = (byte) 1;
                fh0Var2.r(z4, z2);
                fh0Var2.C(jq4VarArr, ux9Var, j, j3, y27Var);
                fh0Var2.D(j, z4, true);
                ld3Var.f(fh0Var2);
            } else {
                lf9Var.e = true;
                if (fh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                y1f.p(z5);
                fh0Var.d = kf9Var;
                fh0Var.H = y27Var;
                fh0Var.n = (byte) 1;
                fh0Var.r(z4, z2);
                fh0Var.C(jq4VarArr, ux9Var, j, j3, y27Var);
                fh0Var.D(j, z4, true);
                ld3Var.f(fh0Var);
            }
            c84 c84Var = new c84(this);
            fh0 d = lf9Var.d(cx6Var);
            d.getClass();
            d.d(11, c84Var);
            if (z3 && z2) {
                lf9Var.p();
            }
        }
    }

    public final void i0(m74 m74Var) {
        this.t0 = m74Var;
        exb exbVar = this.Y.a;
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
        lf9[] lf9VarArr;
        i84 i84Var;
        long j2;
        y1f.p(!y());
        cx6 d = this.H.d();
        i7c i7cVar = d.o;
        int i = 0;
        while (true) {
            lf9VarArr = this.a;
            if (i >= lf9VarArr.length) {
                break;
            }
            if (!i7cVar.q(i)) {
                lf9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < lf9VarArr.length) {
            if (i7cVar.q(i2) && !lf9VarArr[i2].i(d)) {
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
        exb exbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.g = i;
        int w = ex6Var.w(exbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(exb exbVar, Object obj, long j) {
        bxb bxbVar = this.w;
        int i = exbVar.g(obj, bxbVar).c;
        dxb dxbVar = this.s;
        exbVar.n(i, dxbVar);
        if (dxbVar.e == -9223372036854775807L || !dxbVar.a() || !dxbVar.h) {
            return -9223372036854775807L;
        }
        return mhc.T(mhc.E(dxbVar.f) - dxbVar.e) - (j + bxbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            h84 h84Var = this.W;
            amb ambVar = this.h;
            if (h84Var != null && this.V && !ambVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new lm3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            ambVar.g(37);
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

    public final Pair l(exb exbVar) {
        long j = 0;
        if (exbVar.p()) {
            return Pair.create(dk8.u, 0L);
        }
        int a = exbVar.a(this.h0);
        Pair i = exbVar.i(this.s, this.w, a, -9223372036854775807L);
        y27 u = this.H.u(this.Y, exbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            bxb bxbVar = this.w;
            exbVar.g(obj, bxbVar);
            if (u.c == bxbVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(zz9 zz9Var) {
        this.T = zz9Var;
        d();
    }

    public final long m(cx6 cx6Var, int i) {
        if (cx6Var == null) {
            return 0L;
        }
        if (cx6Var.e) {
            lf9[] lf9VarArr = this.a;
            if (lf9VarArr[i].i(cx6Var)) {
                fh0 d = lf9VarArr[i].d(cx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return cx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        exb exbVar = this.Y.a;
        ex6 ex6Var = this.H;
        ex6Var.h = z;
        int w = ex6Var.w(exbVar);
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

    public final void n0(qpa qpaVar) {
        this.Z.a(1);
        l37 l37Var = this.I;
        int size = l37Var.c.size();
        if (qpaVar.c() != size) {
            qpaVar = qpaVar.a().b(0, size);
        }
        l37Var.k = qpaVar;
        t(l37Var.b(), false);
    }

    public final void o(int i) {
        dk8 dk8Var = this.Y;
        A0(i, dk8Var.n, dk8Var.m, dk8Var.l);
    }

    public final void o0(int i) {
        dk8 dk8Var = this.Y;
        if (dk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && dk8Var.p) {
                dk8Var = dk8Var.i(false);
                this.Y = dk8Var;
            }
            this.Y = dk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(zjc zjcVar) {
        lf9[] lf9VarArr;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            byte b = fh0Var.b;
            if (b == 2 || b == 4) {
                fh0Var.d(7, zjcVar);
                fh0 fh0Var2 = lf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(7, zjcVar);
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
        lf9[] lf9VarArr;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 2) {
                byte b = lf9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    fh0Var.d(1, obj);
                } else {
                    fh0 fh0Var2 = lf9Var.c;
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
        bld.d("ExoPlayerImplInternal", "Playback error", k74Var);
        v0(false, false);
        this.Y = this.Y.f(k74Var);
    }

    public final void r0(float f) {
        lf9[] lf9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.a;
            if (fh0Var.b == 1) {
                fh0Var.d(2, Float.valueOf(f2));
                fh0 fh0Var2 = lf9Var.c;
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
        dk8 dk8Var = this.Y;
        if (cx6Var == null) {
            d = dk8Var.s;
        } else {
            d = cx6Var.d();
        }
        dk8Var.q = d;
        dk8 dk8Var2 = this.Y;
        dk8Var2.r = n(dk8Var2.q);
        if ((!equals || z) && cx6Var != null && cx6Var.e) {
            y0(cx6Var.g.a, cx6Var.o);
        }
    }

    public final boolean s0() {
        dk8 dk8Var = this.Y;
        if (dk8Var.l && dk8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.exb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.t(exb, boolean):void");
    }

    public final boolean t0(exb exbVar, y27 y27Var) {
        if (!y27Var.c() && !exbVar.p()) {
            int i = exbVar.g(y27Var.a, this.w).c;
            dxb dxbVar = this.s;
            exbVar.n(i, dxbVar);
            if (dxbVar.a() && dxbVar.h && dxbVar.e != -9223372036854775807L) {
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
                dk8 dk8Var = this.Y;
                cx6Var2.f(f, dk8Var.a, dk8Var.l);
            }
            y0(cx6Var2.g.a, cx6Var2.o);
            if (cx6Var2 == ex6Var.i) {
                Q(cx6Var2.g.b, true);
                y1f.p(!y());
                j(ex6Var.d().e(), new boolean[this.a.length]);
                a0(cx6Var2);
                dk8 dk8Var2 = this.Y;
                y27 y27Var = dk8Var2.b;
                long j = cx6Var2.g.b;
                i84Var = this;
                i84Var.Y = w(y27Var, j, dk8Var2.c, j, false, 5);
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
            y1f.p(!cx6Var.e);
            float f2 = ld3Var.i().a;
            dk8 dk8Var3 = this.Y;
            cx6Var.f(f2, dk8Var3.a, dk8Var3.l);
            cx6 cx6Var3 = ex6Var.m;
            if (cx6Var3 != null && cx6Var3.a == bx6Var) {
                D();
            }
        }
    }

    public final void u0() {
        cx6 cx6Var = this.H.i;
        if (cx6Var != null) {
            i7c i7cVar = cx6Var.o;
            int i = 0;
            while (true) {
                lf9[] lf9VarArr = this.a;
                if (i < lf9VarArr.length) {
                    if (i7cVar.q(i)) {
                        lf9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ek8 ek8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(ek8Var);
        }
        float f2 = ek8Var.a;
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
        lf9[] lf9VarArr = this.a;
        int length2 = lf9VarArr.length;
        while (i < length2) {
            lf9 lf9Var = lf9VarArr[i];
            float f3 = ek8Var.a;
            lf9Var.a.E(f, f3);
            fh0 fh0Var = lf9Var.c;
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
        yk8 yk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(yk8Var);
        if (jd3Var != null) {
            int i = jd3Var.a - 1;
            jd3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(yk8Var);
                kd3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final dk8 w(y27 y27Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        de9 de9Var;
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
        dk8 dk8Var = this.Y;
        z6c z6cVar = dk8Var.h;
        i7c i7cVar = dk8Var.i;
        List list = dk8Var.j;
        if (this.I.l) {
            cx6 cx6Var2 = this.H.i;
            if (cx6Var2 == null) {
                z6cVar = z6c.d;
                i7cVar = this.e;
            } else {
                z6cVar = cx6Var2.n;
                i7cVar = cx6Var2.o;
            }
            k84[] k84VarArr = (k84[]) i7cVar.d;
            ?? gr5Var = new gr5(4);
            boolean z6 = false;
            for (k84 k84Var : k84VarArr) {
                if (k84Var != null) {
                    gj7 gj7Var = k84Var.i(0).m;
                    if (gj7Var == null) {
                        gr5Var.c(new gj7(new ej7[0]));
                    } else {
                        gr5Var.c(gj7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                de9Var = gr5Var.f();
            } else {
                mr5 mr5Var = or5.b;
                de9Var = de9.e;
            }
            list = de9Var;
            if (cx6Var2 != null) {
                dx6 dx6Var = cx6Var2.g;
                if (dx6Var.d != j2) {
                    cx6Var2.g = dx6Var.a(j2);
                }
            }
            lf9[] lf9VarArr = this.a;
            if (!y() && (cx6Var = this.H.i) != null) {
                i7c i7cVar2 = cx6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < lf9VarArr.length) {
                        if (i7cVar2.q(i2)) {
                            if (lf9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((kf9[]) i7cVar2.c)[i2].a != 0) {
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
        } else if (!y27Var.equals(dk8Var.b)) {
            z6cVar = z6c.d;
            i7cVar = this.e;
            mr5 mr5Var2 = or5.b;
            list = de9.e;
        }
        i7c i7cVar3 = i7cVar;
        List list2 = list;
        z6c z6cVar2 = z6cVar;
        if (z) {
            f84 f84Var = this.Z;
            if (f84Var.d && f84Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                y1f.f(z3);
            } else {
                f84Var.a = true;
                f84Var.d = true;
                f84Var.e = i;
            }
        }
        dk8 dk8Var2 = this.Y;
        return dk8Var2.d(y27Var, j, j2, j3, n(dk8Var2.q), z6cVar2, i7cVar3, list2);
    }

    public final void w0() {
        lf9[] lf9VarArr;
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        for (lf9 lf9Var : this.a) {
            fh0 fh0Var = lf9Var.c;
            fh0 fh0Var2 = lf9Var.a;
            if (lf9.k(fh0Var2)) {
                lf9.b(fh0Var2);
            }
            if (fh0Var != null && fh0Var.n != 0) {
                lf9.b(fh0Var);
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
        dk8 dk8Var = this.Y;
        if (z != dk8Var.g) {
            this.Y = dk8Var.b(z);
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

    public final void y0(defpackage.y27 r9, defpackage.i7c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i84.y0(y27, i7c):void");
    }

    @Override
    public final void z(gda gdaVar) {
        this.h.c(9, (bx6) gdaVar).b();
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
        y1f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        y1f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((k37) arrayList.get(i3)).a.t((iw6) list.get(i3 - i));
        }
        t(l37Var.b(), false);
    }
}
