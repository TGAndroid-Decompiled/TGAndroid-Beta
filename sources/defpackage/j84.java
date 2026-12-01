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
public final class j84 implements Handler.Callback, bx6, wjc {
    public static final long x0 = jhc.i0(10000);
    public final ArrayList E;
    public final xlb F;
    public final q74 G;
    public final fx6 H;
    public final m37 I;
    public final id3 J;
    public final short K;
    public final wk8 L;
    public final boolean M;
    public final kb3 N;
    public final zlb O;
    public final boolean P;
    public final n00 Q;
    public boolean R;
    public u3a S;
    public yz9 T;
    public boolean U;
    public boolean V;
    public i84 W;
    public int X;
    public bk8 Y;
    public g84 Z;
    public final kf9[] a;
    public boolean a0;
    public final fh0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final se3 d;
    public boolean d0;
    public final g7c e;
    public long e0;
    public final kd3 f;
    public boolean f0;
    public int g0;
    public final zlb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public i84 m0;
    public final pqf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public l74 r0;
    public final bxb s;
    public long s0;
    public n74 t0;
    public long u0;
    public boolean v0;
    public final zwb w;
    public float w0;
    public final long x;
    public final ld3 y;

    public j84(Context context, fh0[] fh0VarArr, fh0[] fh0VarArr2, se3 se3Var, g7c g7cVar, kd3 kd3Var, rb3 rb3Var, int i, boolean z, kb3 kb3Var, u3a u3aVar, id3 id3Var, long j, boolean z2, Looper looper, xlb xlbVar, q74 q74Var, wk8 wk8Var, final wjc wjcVar, boolean z3) {
        n74 n74Var = n74.a;
        this.u0 = -9223372036854775807L;
        this.G = q74Var;
        this.d = se3Var;
        this.e = g7cVar;
        this.f = kd3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = u3aVar;
        this.J = id3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = xlbVar;
        this.L = wk8Var;
        this.t0 = n74Var;
        this.N = kb3Var;
        this.w0 = 1.0f;
        this.T = yz9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = kd3Var.m;
        ywb ywbVar = cxb.a;
        bk8 k = bk8.k(g7cVar);
        this.Y = k;
        this.Z = new g84(k);
        this.b = new fh0[fh0VarArr.length];
        this.c = new boolean[fh0VarArr.length];
        se3Var.getClass();
        this.a = new kf9[fh0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < fh0VarArr.length; i2++) {
            fh0 fh0Var = fh0VarArr[i2];
            fh0Var.e = i2;
            fh0Var.f = wk8Var;
            fh0Var.h = xlbVar;
            this.b[i2] = fh0Var;
            fh0 fh0Var2 = this.b[i2];
            synchronized (fh0Var2.a) {
                fh0Var2.J = se3Var;
            }
            fh0 fh0Var3 = fh0VarArr2[i2];
            if (fh0Var3 != null) {
                fh0Var3.e = i2;
                fh0Var3.f = wk8Var;
                fh0Var3.h = xlbVar;
                z4 = true;
            }
            this.a[i2] = new kf9(fh0VarArr[i2], fh0Var3, i2);
        }
        this.P = z4;
        this.y = new ld3(this, xlbVar);
        this.E = new ArrayList();
        this.s = new bxb();
        this.w = new zwb();
        x1f.p(se3Var.a == null);
        se3Var.a = this;
        se3Var.b = rb3Var;
        se3Var.g = se3Var.f;
        this.q0 = true;
        zlb a = xlbVar.a(looper, null);
        this.O = a;
        this.H = new fx6(kb3Var, a, new pv3(this, (byte) 15), fh0VarArr.length);
        this.I = new m37(this, kb3Var, a, wk8Var, rb3Var);
        pqf pqfVar = new pqf((byte) 2);
        this.n = pqfVar;
        Looper p = pqfVar.p();
        this.r = p;
        zlb a2 = xlbVar.a(p, this);
        this.h = a2;
        this.Q = new n00(context, p, this);
        a2.c(35, new wjc() {
            @Override
            public final void b(long j2, long j3, kq4 kq4Var, MediaFormat mediaFormat) {
                wjcVar.b(j2, j3, kq4Var, mediaFormat);
                j84.this.b(j2, j3, kq4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new c84(this)).b();
    }

    public static Pair S(cxb cxbVar, i84 i84Var, boolean z, int i, boolean z2, bxb bxbVar, zwb zwbVar) {
        cxb cxbVar2;
        int T;
        cxb cxbVar3 = i84Var.a;
        if (!cxbVar.p()) {
            if (cxbVar3.p()) {
                cxbVar2 = cxbVar;
            } else {
                cxbVar2 = cxbVar3;
            }
            try {
                Pair i2 = cxbVar2.i(bxbVar, zwbVar, i84Var.b, i84Var.c);
                if (!cxbVar.equals(cxbVar2)) {
                    if (cxbVar.b(i2.first) != -1) {
                        if (cxbVar2.g(i2.first, zwbVar).f && cxbVar2.m(zwbVar.c, bxbVar, 0L).m == cxbVar2.b(i2.first)) {
                            return cxbVar.i(bxbVar, zwbVar, cxbVar.g(i2.first, zwbVar).c, i84Var.c);
                        }
                    } else if (z && (T = T(bxbVar, zwbVar, i, z2, i2.first, cxbVar2, cxbVar)) != -1) {
                        return cxbVar.i(bxbVar, zwbVar, T, -9223372036854775807L);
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

    public static int T(bxb bxbVar, zwb zwbVar, int i, boolean z, Object obj, cxb cxbVar, cxb cxbVar2) {
        bxb bxbVar2 = bxbVar;
        cxb cxbVar3 = cxbVar;
        Object obj2 = cxbVar3.m(cxbVar3.g(obj, zwbVar).c, bxbVar, 0L).a;
        for (int i2 = 0; i2 < cxbVar2.o(); i2++) {
            if (cxbVar2.m(i2, bxbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = cxbVar3.b(obj);
        int h = cxbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            cxb cxbVar4 = cxbVar3;
            int d = cxbVar4.d(b, zwbVar, bxbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = cxbVar2.b(cxbVar4.l(d));
            i4++;
            cxbVar3 = cxbVar4;
            b = d;
            bxbVar2 = bxbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return cxbVar2.f(i3, zwbVar, false).c;
    }

    public static boolean x(dx6 dx6Var) {
        tx9[] tx9VarArr;
        long e;
        if (dx6Var != null) {
            try {
                po6 po6Var = dx6Var.a;
                if (!dx6Var.e) {
                    po6Var.j();
                } else {
                    for (tx9 tx9Var : dx6Var.c) {
                        if (tx9Var != null) {
                            tx9Var.g();
                        }
                    }
                }
                if (!dx6Var.e) {
                    e = 0;
                } else {
                    e = po6Var.e();
                }
                if (e != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z27 z27Var) {
        fx6 fx6Var = this.H;
        dx6 dx6Var = fx6Var.k[i];
        if (dx6Var != null && dx6Var.g.a.equals(z27Var)) {
            return this.a[i].h(fx6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        l84[] l84VarArr;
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
        bk8 bk8Var = this.Y;
        if (bk8Var.l != z2 || bk8Var.n != i2 || bk8Var.m != i3) {
            this.Y = bk8Var.e(i3, i2, z2);
            D0(false, false);
            fx6 fx6Var = this.H;
            for (dx6 dx6Var = fx6Var.i; dx6Var != null; dx6Var = dx6Var.m) {
                for (l84 l84Var : (l84[]) dx6Var.o.d) {
                    if (l84Var != null) {
                        l84Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                bk8 bk8Var2 = this.Y;
                if (bk8Var2.p) {
                    this.Y = bk8Var2.i(false);
                }
                fx6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            zlb zlbVar = this.h;
            if (i4 == 3) {
                ld3 ld3Var = this.y;
                ld3Var.b = true;
                ((cg2) ld3Var.c).b();
                u0();
                zlbVar.h(2);
            } else if (i4 == 2) {
                zlbVar.h(2);
            }
        }
    }

    public final boolean B() {
        dx6 dx6Var = this.H.i;
        long j = dx6Var.g.e;
        if (dx6Var.e) {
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
        dx6 dx6Var = this.H.i;
        if (dx6Var != null) {
            if (dx6Var.e) {
                j = dx6Var.a.n();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!dx6Var.g()) {
                    this.H.s(dx6Var);
                    f();
                    s(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    bk8 bk8Var = this.Y;
                    this.Y = w(bk8Var.b, j, bk8Var.c, j, true, 5);
                }
            } else {
                ld3 ld3Var = this.y;
                boolean y = y();
                cg2 cg2Var = (cg2) ld3Var.c;
                fh0 fh0Var = (fh0) ld3Var.e;
                if (fh0Var != null && !fh0Var.n() && ((!y || ((fh0) ld3Var.e).n == 2) && (((fh0) ld3Var.e).o() || (!y && !((fh0) ld3Var.e).m())))) {
                    np6 np6Var = (np6) ld3Var.f;
                    np6Var.getClass();
                    long j5 = np6Var.j();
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
                    ck8 i = np6Var.i();
                    if (!i.equals((ck8) cg2Var.e)) {
                        cg2Var.c(i);
                        ((j84) ld3Var.d).h.c(16, i).b();
                    }
                } else {
                    ld3Var.a = true;
                    if (ld3Var.b) {
                        cg2Var.b();
                    }
                }
                long j6 = ld3Var.j();
                this.n0 = j6;
                long j7 = j6 - dx6Var.p;
                long j8 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    bk8 bk8Var2 = this.Y;
                    bk8Var2.a.b(bk8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        kic.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        kic.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.k()) {
                    boolean z = !this.Z.d;
                    bk8 bk8Var3 = this.Y;
                    this.Y = w(bk8Var3.b, j7, bk8Var3.c, j7, z, 6);
                } else {
                    bk8 bk8Var4 = this.Y;
                    bk8Var4.s = j7;
                    bk8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            bk8 bk8Var5 = this.Y;
            bk8Var5.r = n(bk8Var5.q);
            bk8 bk8Var6 = this.Y;
            if (bk8Var6.l && bk8Var6.e == 3 && t0(bk8Var6.a, bk8Var6.b)) {
                bk8 bk8Var7 = this.Y;
                float f2 = 1.0f;
                if (bk8Var7.o.a == 1.0f) {
                    id3 id3Var = this.J;
                    long k = k(bk8Var7.a, bk8Var7.b.a, bk8Var7.s);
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
                            float T = (float) jhc.T(j3);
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
                            j4 = jhc.j(k - (Math.max(0.0f, id3Var.k - 1.0f) / 1.0E-7f), id3Var.h, j11);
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
                            f2 = jhc.h((f * ((float) j14)) + 1.0f, id3Var.j, id3Var.i);
                            id3Var.k = f2;
                        }
                    }
                    if (this.y.i().a != f2) {
                        ck8 ck8Var = new ck8(f2, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(ck8Var);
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
            dx6 dx6Var = this.H.l;
            if (!dx6Var.e) {
                e = 0;
            } else {
                e = dx6Var.a.e();
            }
            long n = n(e);
            dx6 dx6Var2 = this.H.i;
            if (t0(this.Y.a, dx6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            wk8 wk8Var = this.L;
            cxb cxbVar = this.Y.a;
            z27 z27Var = dx6Var.g.a;
            float f = this.y.i().a;
            boolean z4 = this.Y.l;
            ld6 ld6Var = new ld6(wk8Var, cxbVar, z27Var, n, f, this.d0, j);
            c = this.f.c(ld6Var);
            dx6 dx6Var3 = this.H.i;
            if (!c && dx6Var3.e && n < 500000 && this.x > 0) {
                dx6Var3.a.l(this.Y.s);
                c = this.f.c(ld6Var);
            }
        }
        this.f0 = c;
        if (c) {
            dx6 dx6Var4 = this.H.l;
            dx6Var4.getClass();
            ce6 ce6Var = new ce6();
            ce6Var.a = this.n0 - dx6Var4.p;
            float f2 = this.y.i().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            x1f.f(z);
            ce6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            x1f.f(z2);
            ce6Var.c = j2;
            de6 de6Var = new de6(ce6Var);
            if (dx6Var4.m == null) {
                z3 = true;
            }
            x1f.p(z3);
            dx6Var4.a.r(de6Var);
        }
        x0();
    }

    public final void C0(cxb cxbVar, z27 z27Var, cxb cxbVar2, z27 z27Var2, long j, boolean z) {
        Object obj;
        ck8 ck8Var;
        boolean t0 = t0(cxbVar, z27Var);
        Object obj2 = z27Var.a;
        if (!t0) {
            if (z27Var.c()) {
                ck8Var = ck8.d;
            } else {
                ck8Var = this.Y.o;
            }
            ld3 ld3Var = this.y;
            if (!ld3Var.i().equals(ck8Var)) {
                this.h.g(16);
                ld3Var.c(ck8Var);
                v(this.Y.o, ck8Var.a, false, false);
                return;
            }
            return;
        }
        zwb zwbVar = this.w;
        int i = cxbVar.g(obj2, zwbVar).c;
        bxb bxbVar = this.s;
        cxbVar.n(i, bxbVar);
        dw6 dw6Var = bxbVar.i;
        String str = jhc.a;
        id3 id3Var = this.J;
        id3Var.getClass();
        id3Var.c = jhc.T(dw6Var.a);
        id3Var.f = jhc.T(dw6Var.b);
        id3Var.g = jhc.T(dw6Var.c);
        float f = dw6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        id3Var.j = f;
        float f2 = dw6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        id3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            id3Var.c = -9223372036854775807L;
        }
        id3Var.a();
        if (j != -9223372036854775807L) {
            id3Var.d = k(cxbVar, obj2, j);
            id3Var.a();
            return;
        }
        Object obj3 = bxbVar.a;
        if (!cxbVar2.p()) {
            obj = cxbVar2.m(cxbVar2.g(z27Var2.a, zwbVar).c, bxbVar, 0L).a;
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
        fx6 fx6Var = this.H;
        fx6Var.p();
        dx6 dx6Var = fx6Var.m;
        if (dx6Var != null) {
            po6 po6Var = dx6Var.a;
            if ((!dx6Var.d || dx6Var.e) && !po6Var.f()) {
                cxb cxbVar = this.Y.a;
                if (dx6Var.e) {
                    po6Var.s();
                }
                for (jd3 jd3Var : this.f.o.values()) {
                    if (jd3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!dx6Var.d) {
                    long j = dx6Var.g.b;
                    dx6Var.d = true;
                    po6Var.o(this, j);
                    return;
                }
                ce6 ce6Var = new ce6();
                ce6Var.a = this.n0 - dx6Var.p;
                float f = this.y.i().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                x1f.f(z);
                ce6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                x1f.f(z2);
                ce6Var.c = j2;
                de6 de6Var = new de6(ce6Var);
                if (dx6Var.m != null) {
                    z3 = false;
                }
                x1f.p(z3);
                po6Var.r(de6Var);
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
        g84 g84Var = this.Z;
        bk8 bk8Var = this.Y;
        boolean z3 = g84Var.a;
        if (g84Var.b != bk8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        g84Var.a = z4;
        g84Var.b = bk8Var;
        if (z4) {
            if (!bk8Var.a.p()) {
                bk8 bk8Var2 = this.Y;
                if (bk8Var2.a.b(bk8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                bk8 bk8Var3 = this.Y;
                x1f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", bk8Var3.b.a, bk8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            g84 g84Var2 = this.Z;
            z74 z74Var = this.G.b;
            z74Var.j.e(new i14(z74Var, g84Var2, (byte) 8));
            this.Z = new g84(this.Y);
        }
    }

    public final void F(int i) {
        kf9 kf9Var = this.a[i];
        try {
            dx6 dx6Var = this.H.i;
            dx6Var.getClass();
            fh0 d = kf9Var.d(dx6Var);
            d.getClass();
            tx9 tx9Var = d.r;
            tx9Var.getClass();
            tx9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = kf9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            g7c g7cVar = this.H.i.o;
            ald.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(kq4.c(((l84[]) g7cVar.d)[i].n())), e);
            g7c g7cVar2 = new g7c((jf9[]) ((jf9[]) g7cVar.c).clone(), (l84[]) ((l84[]) g7cVar.d).clone(), (i7c) g7cVar.e, (pw4) g7cVar.f);
            ((jf9[]) g7cVar2.c)[i] = null;
            ((l84[]) g7cVar2.d)[i] = null;
            g(i);
            dx6 dx6Var2 = this.H.i;
            dx6Var2.a(g7cVar2, this.Y.s, false, new boolean[dx6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new a84(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        t(this.I.b(), true);
    }

    public final void I(f84 f84Var) {
        boolean z;
        cxb b;
        this.Z.a(1);
        int i = f84Var.a;
        int i2 = f84Var.b;
        int i3 = f84Var.c;
        ppa ppaVar = f84Var.d;
        m37 m37Var = this.I;
        ArrayList arrayList = m37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        m37Var.k = ppaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l37) arrayList.get(min)).d;
            jhc.S(i, i2, i3, arrayList);
            while (min <= max) {
                l37 l37Var = (l37) arrayList.get(min);
                l37Var.d = i4;
                i4 += l37Var.a.o.e.o();
                min++;
            }
            b = m37Var.b();
        } else {
            b = m37Var.b();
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
        x1f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        kd3Var.p = id;
        wk8 wk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
        if (jd3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(wk8Var, obj);
        } else {
            jd3Var.a++;
        }
        jd3 jd3Var2 = (jd3) concurrentHashMap.get(wk8Var);
        jd3Var2.getClass();
        Integer num = (Integer) kd3Var.n.get(wk8Var.a);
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
        bk8 bk8Var = this.Y;
        boolean z2 = bk8Var.l;
        A0(this.Q.c(bk8Var.e, z2), bk8Var.n, bk8Var.m, z2);
        m37 m37Var = this.I;
        ArrayList arrayList = m37Var.c;
        x1f.p(!m37Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            l37 l37Var = (l37) arrayList.get(i3);
            m37Var.e(l37Var);
            m37Var.h.add(l37Var);
        }
        m37Var.l = true;
        this.h.h(2);
    }

    public final void K(rs2 rs2Var) {
        lta ltaVar;
        try {
            O(true, false, true, false);
            L();
            kd3 kd3Var = this.f;
            wk8 wk8Var = this.L;
            ConcurrentHashMap concurrentHashMap = kd3Var.o;
            jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
            if (jd3Var != null) {
                int i = jd3Var.a - 1;
                jd3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(wk8Var);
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
                x1f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(se3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (ltaVar = se3Var.i) != null) {
                ltaVar.e();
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
            kf9 kf9Var = this.a[i];
            fh0 fh0Var2 = kf9Var.a;
            boolean z2 = true;
            if (fh0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
            fh0Var2.t();
            kf9Var.e = false;
            fh0 fh0Var3 = kf9Var.c;
            if (fh0Var3 != null) {
                if (fh0Var3.n != 0) {
                    z2 = false;
                }
                x1f.p(z2);
                fh0Var3.t();
                kf9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, ppa ppaVar) {
        boolean z = true;
        this.Z.a(1);
        m37 m37Var = this.I;
        m37Var.getClass();
        if (i < 0 || i > i2 || i2 > m37Var.c.size()) {
            z = false;
        }
        x1f.f(z);
        m37Var.k = ppaVar;
        m37Var.f(i, i2);
        t(m37Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        dx6 dx6Var = this.H.i;
        if (dx6Var != null && dx6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        fx6 fx6Var;
        long j2;
        kf9[] kf9VarArr;
        l84[] l84VarArr;
        dx6 dx6Var = this.H.i;
        if (dx6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = dx6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((cg2) this.y.c).a(j3);
        for (kf9 kf9Var : this.a) {
            long j4 = this.n0;
            fh0 d = kf9Var.d(dx6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (dx6 dx6Var2 = fx6Var.i; dx6Var2 != null; dx6Var2 = dx6Var2.m) {
            for (l84 l84Var : (l84[]) dx6Var2.o.d) {
                if (l84Var != null) {
                    l84Var.s();
                }
            }
        }
    }

    public final void R(cxb cxbVar, cxb cxbVar2) {
        if (cxbVar.p() && cxbVar2.p()) {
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
        kf9[] kf9VarArr;
        dx6 dx6Var;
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
        for (kf9 kf9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            fh0 fh0Var = kf9Var.c;
            fh0 fh0Var2 = kf9Var.a;
            if (kf9.k(fh0Var2)) {
                j2 = fh0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (fh0Var != null && fh0Var.n != 0) {
                j2 = Math.min(j2, fh0Var.g(j5, j6));
            }
            j3 = Math.min(j3, jhc.i0(j2));
        }
        if (this.Y.m()) {
            dx6 dx6Var2 = this.H.i;
            if (dx6Var2 != null) {
                dx6Var = dx6Var2.m;
            } else {
                dx6Var = null;
            }
            if (dx6Var != null) {
                if ((((float) jhc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) dx6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        z27 z27Var = this.H.i.g.a;
        long X = X(z27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            bk8 bk8Var = this.Y;
            this.Y = w(z27Var, X, bk8Var.c, bk8Var.d, z, 5);
        }
    }

    public final void W(defpackage.i84 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.W(i84):void");
    }

    public final long X(z27 z27Var, long j, boolean z, boolean z2) {
        fx6 fx6Var;
        kf9[] kf9VarArr;
        boolean z3;
        kf9[] kf9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        dx6 dx6Var = this.H.i;
        dx6 dx6Var2 = dx6Var;
        while (dx6Var2 != null && !z27Var.equals(dx6Var2.g.a)) {
            dx6Var2 = dx6Var2.m;
        }
        if (z || dx6Var != dx6Var2 || (dx6Var2 != null && dx6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (dx6Var2 != null) {
                while (true) {
                    fx6Var = this.H;
                    if (fx6Var.i == dx6Var2) {
                        break;
                    }
                    fx6Var.a();
                }
                fx6Var.s(dx6Var2);
                dx6Var2.p = 1000000000000L;
                x1f.p(!y());
                j(this.H.d().e(), new boolean[this.a.length]);
                a0(dx6Var2);
            }
        }
        f();
        if (this.U) {
            for (kf9 kf9Var : this.a) {
                if (kf9Var.j() && ((b = kf9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        fx6 fx6Var2 = this.H;
        if (dx6Var2 != null) {
            fx6Var2.s(dx6Var2);
            if (!dx6Var2.e) {
                dx6Var2.g = dx6Var2.g.b(j, -9223372036854775807L);
            } else if (dx6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && dx6Var2.g.a.equals(this.Y.b)) {
                        long j2 = dx6Var2.p + j;
                        boolean z5 = true;
                        for (kf9 kf9Var2 : this.a) {
                            if (kf9Var2.j()) {
                                fh0 d = kf9Var2.d(dx6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            po6 po6Var = dx6Var2.a;
                            long j3 = this.Y.s;
                            u3a u3aVar = u3a.e;
                            if (po6Var.h(j3, u3aVar) == dx6Var2.a.h(j, u3aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = dx6Var2.a.k(j);
                dx6Var2.a.l(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            fx6Var2.b();
            Q(j, true);
        }
        s(false);
        this.h.h(2);
        return j;
    }

    public final void Y(al8 al8Var) {
        al8Var.getClass();
        zlb zlbVar = this.h;
        if (al8Var.e == this.r) {
            synchronized (al8Var) {
            }
            try {
                al8Var.a.d(al8Var.c, al8Var.d);
                al8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                zlbVar.h(2);
                return;
            } catch (Throwable th) {
                al8Var.a(true);
                throw th;
            }
        }
        zlbVar.c(15, al8Var).b();
    }

    public final void Z(al8 al8Var) {
        Looper looper = al8Var.e;
        if (!looper.getThread().isAlive()) {
            ald.f("TAG", "Trying to send message on a dead thread.");
            al8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new px3(this, al8Var));
    }

    @Override
    public final void a(cx6 cx6Var) {
        this.h.c(8, cx6Var).b();
    }

    public final void a0(dx6 dx6Var) {
        for (int i = 0; i < this.a.length; i++) {
            dx6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.a00 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.b0(a00, boolean):void");
    }

    public final void c(e84 e84Var, int i) {
        this.Z.a(1);
        m37 m37Var = this.I;
        if (i == -1) {
            i = m37Var.c.size();
        }
        t(m37Var.a(i, e84Var.a, e84Var.b), false);
    }

    public final void c0(int i) {
        kf9[] kf9VarArr;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            byte b = fh0Var.b;
            if (b == 1 || b == 2) {
                fh0Var.d(10, Integer.valueOf(i));
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        kf9[] kf9VarArr;
        yz9 yz9Var;
        for (kf9 kf9Var : this.a) {
            if (this.U) {
                yz9Var = this.T;
            } else {
                yz9Var = null;
            }
            kf9Var.a.d(18, yz9Var);
            fh0 fh0Var = kf9Var.c;
            if (fh0Var != null) {
                fh0Var.d(18, yz9Var);
            }
        }
    }

    public final void d0(boolean z, rs2 rs2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (kf9 kf9Var : this.a) {
                    kf9Var.n();
                }
            }
        }
        if (rs2Var != null) {
            rs2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (kf9 kf9Var : this.a) {
                if (kf9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(c84 c84Var) {
        kf9[] kf9VarArr;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 4) {
                fh0Var.d(23, c84Var);
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(23, c84Var);
                }
            }
        }
    }

    public final void f() {
        kf9[] kf9VarArr;
        boolean z;
        fh0 fh0Var;
        if (this.P && e()) {
            for (kf9 kf9Var : this.a) {
                int c = kf9Var.c();
                ld3 ld3Var = this.y;
                if (kf9Var.g()) {
                    byte b = kf9Var.d;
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
                            fh0Var = kf9Var.a;
                        } catch (RuntimeException e) {
                            ald.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        fh0Var = kf9Var.c;
                        fh0Var.getClass();
                    }
                    kf9Var.a(fh0Var, ld3Var);
                    try {
                        kf9Var.l(z);
                    } catch (RuntimeException e2) {
                        ald.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    kf9Var.d = b2;
                }
                this.l0 -= c - kf9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(e84 e84Var) {
        this.Z.a(1);
        int i = e84Var.c;
        ppa ppaVar = e84Var.b;
        ArrayList arrayList = e84Var.a;
        if (i != -1) {
            this.m0 = new i84(new gl8(arrayList, ppaVar), e84Var.c, e84Var.d);
        }
        m37 m37Var = this.I;
        ArrayList arrayList2 = m37Var.c;
        m37Var.f(0, arrayList2.size());
        t(m37Var.a(arrayList2.size(), arrayList, ppaVar), false);
    }

    public final void g(int i) {
        kf9[] kf9VarArr = this.a;
        int c = kf9VarArr[i].c();
        kf9 kf9Var = kf9VarArr[i];
        fh0 fh0Var = kf9Var.a;
        ld3 ld3Var = this.y;
        kf9Var.a(fh0Var, ld3Var);
        fh0 fh0Var2 = kf9Var.c;
        if (fh0Var2 != null) {
            byte b = kf9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            kf9Var.a(fh0Var2, ld3Var);
            kf9Var.l(false);
            if (z) {
                fh0 fh0Var3 = kf9Var.a;
                fh0Var2.getClass();
                fh0Var2.d(17, fh0Var3);
            }
        }
        kf9Var.d = (byte) 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.h():void");
    }

    public final void h0(ck8 ck8Var) {
        this.h.g(16);
        ld3 ld3Var = this.y;
        ld3Var.c(ck8Var);
        ck8 i = ld3Var.i();
        v(i, i.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        zlb zlbVar;
        int i2;
        dx6 dx6Var;
        z27 z27Var;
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
                    W((i84) message.obj);
                    break;
                case 4:
                    h0((ck8) message.obj);
                    break;
                case 5:
                    this.S = (u3a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rs2) message.obj);
                    return true;
                case 8:
                    u((cx6) message.obj);
                    break;
                case 9:
                    q((cx6) message.obj);
                    break;
                case 10:
                    this.d.i((f7c) message.obj);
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
                    Y((al8) message.obj);
                    break;
                case 15:
                    Z((al8) message.obj);
                    break;
                case 16:
                    ck8 ck8Var = (ck8) message.obj;
                    v(ck8Var, ck8Var.a, true, false);
                    break;
                case 17:
                    f0((e84) message.obj);
                    break;
                case 18:
                    c((e84) message.obj, message.arg1);
                    break;
                case 19:
                    I((f84) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (ppa) message.obj);
                    break;
                case 21:
                    n0((ppa) message.obj);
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
                    i0((n74) message.obj);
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
                    p0((wjc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    i84 i84Var = this.W;
                    if (i84Var != null) {
                        W(i84Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((yz9) message.obj);
                    break;
                case 39:
                    e0((c84) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            l74 l74Var = new l74(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1004);
            ald.d("ExoPlayerImplInternal", "Playback error", l74Var);
            v0(true, false);
            this.Y = this.Y.f(l74Var);
        } catch (l74 e2) {
            e = e2;
            byte b = e.d;
            fx6 fx6Var = this.H;
            if (b == 1 && e.r == null) {
                kf9 kf9Var = this.a[e.f];
                dx6 dx6Var2 = fx6Var.i;
                while (true) {
                    if (dx6Var2 != null) {
                        if (kf9Var.i(dx6Var2)) {
                            break;
                        }
                        dx6Var2 = dx6Var2.m;
                    } else {
                        dx6Var2 = fx6Var.d();
                        break;
                    }
                }
                if (dx6Var2 != null) {
                    e = e.a(dx6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            zlb zlbVar2 = this.h;
            if (b2 == 1 && (z27Var = e.r) != null && A(i5, z27Var)) {
                this.v0 = true;
                f();
                dx6 k = fx6Var.k(i5);
                dx6 dx6Var3 = fx6Var.i;
                if (dx6Var3 != k) {
                    while (dx6Var3 != null) {
                        dx6 dx6Var4 = dx6Var3.m;
                        if (dx6Var4 == k) {
                            break;
                        }
                        dx6Var3 = dx6Var4;
                    }
                }
                fx6Var.s(dx6Var3);
                if (this.Y.e != 4) {
                    C();
                    zlbVar2.h(2);
                }
            } else {
                l74 l74Var2 = this.r0;
                if (l74Var2 != null) {
                    l74Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && fx6Var.i != fx6Var.f()) {
                    dx6 dx6Var5 = fx6Var.i;
                    while (true) {
                        if (dx6Var5 != null) {
                            if (dx6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            dx6Var5 = dx6Var5.m;
                        } else {
                            dx6Var5 = fx6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        dx6Var = fx6Var.i;
                        if (dx6Var == dx6Var5) {
                            break;
                        }
                        fx6Var.a();
                    }
                    x1f.k(dx6Var);
                    E(message.what);
                    ex6 ex6Var = dx6Var.g;
                    z27 z27Var2 = ex6Var.a;
                    long j = ex6Var.b;
                    zlbVar = zlbVar2;
                    this.Y = w(z27Var2, j, ex6Var.d, j, true, 0);
                } else {
                    zlbVar = zlbVar2;
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    ald.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    ylb c = zlbVar.c(25, e);
                    Handler handler = zlbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    ald.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (p28 e3) {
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
        } catch (q83 e4) {
            r(e4, e4.a);
        } catch (qs3 e5) {
            r(e5, e5.a);
        } catch (uh0 e6) {
            r(e6, 1002);
        } catch (IOException e7) {
            r(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(dx6 dx6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        kf9 kf9Var = this.a[i];
        boolean j2 = kf9Var.j();
        fh0 fh0Var = kf9Var.a;
        if (!j2) {
            if (dx6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            g7c g7cVar = dx6Var.o;
            jf9 jf9Var = ((jf9[]) g7cVar.c)[i];
            l84 l84Var = ((l84[]) g7cVar.d)[i];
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
            tx9 tx9Var = dx6Var.c[i];
            long j3 = dx6Var.p;
            z27 z27Var = dx6Var.g.a;
            fh0 fh0Var2 = kf9Var.c;
            if (l84Var != null) {
                i2 = l84Var.length();
            } else {
                i2 = 0;
            }
            kq4[] kq4VarArr = new kq4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                l84Var.getClass();
                kq4VarArr[i3] = l84Var.i(i3);
            }
            byte b = kf9Var.d;
            ld3 ld3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                kf9Var.f = true;
                fh0Var2.getClass();
                if (fh0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                x1f.p(z6);
                fh0Var2.d = jf9Var;
                fh0Var2.H = z27Var;
                fh0Var2.n = (byte) 1;
                fh0Var2.r(z4, z2);
                fh0Var2.C(kq4VarArr, tx9Var, j, j3, z27Var);
                fh0Var2.D(j, z4, true);
                ld3Var.f(fh0Var2);
            } else {
                kf9Var.e = true;
                if (fh0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                x1f.p(z5);
                fh0Var.d = jf9Var;
                fh0Var.H = z27Var;
                fh0Var.n = (byte) 1;
                fh0Var.r(z4, z2);
                fh0Var.C(kq4VarArr, tx9Var, j, j3, z27Var);
                fh0Var.D(j, z4, true);
                ld3Var.f(fh0Var);
            }
            d84 d84Var = new d84(this);
            fh0 d = kf9Var.d(dx6Var);
            d.getClass();
            d.d(11, d84Var);
            if (z3 && z2) {
                kf9Var.p();
            }
        }
    }

    public final void i0(n74 n74Var) {
        this.t0 = n74Var;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.getClass();
        n74Var.getClass();
        if (!fx6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < fx6Var.q.size(); i++) {
                ((dx6) fx6Var.q.get(i)).i();
            }
            fx6Var.q = arrayList;
            fx6Var.m = null;
            fx6Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        kf9[] kf9VarArr;
        j84 j84Var;
        long j2;
        x1f.p(!y());
        dx6 d = this.H.d();
        g7c g7cVar = d.o;
        int i = 0;
        while (true) {
            kf9VarArr = this.a;
            if (i >= kf9VarArr.length) {
                break;
            }
            if (!g7cVar.q(i)) {
                kf9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < kf9VarArr.length) {
            if (g7cVar.q(i2) && !kf9VarArr[i2].i(d)) {
                j84Var = this;
                j2 = j;
                j84Var.i(d, i2, zArr[i2], j2);
            } else {
                j84Var = this;
                j2 = j;
            }
            i2++;
            this = j84Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.g = i;
        int w = fx6Var.w(cxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long k(cxb cxbVar, Object obj, long j) {
        zwb zwbVar = this.w;
        int i = cxbVar.g(obj, zwbVar).c;
        bxb bxbVar = this.s;
        cxbVar.n(i, bxbVar);
        if (bxbVar.e == -9223372036854775807L || !bxbVar.a() || !bxbVar.h) {
            return -9223372036854775807L;
        }
        return jhc.T(jhc.E(bxbVar.f) - bxbVar.e) - (j + zwbVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            i84 i84Var = this.W;
            zlb zlbVar = this.h;
            if (i84Var != null && this.V && !zlbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new lm3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            zlbVar.g(37);
            i84 i84Var2 = this.W;
            if (i84Var2 != null) {
                W(i84Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final Pair l(cxb cxbVar) {
        long j = 0;
        if (cxbVar.p()) {
            return Pair.create(bk8.u, 0L);
        }
        int a = cxbVar.a(this.h0);
        Pair i = cxbVar.i(this.s, this.w, a, -9223372036854775807L);
        z27 u = this.H.u(this.Y, cxbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            zwb zwbVar = this.w;
            cxbVar.g(obj, zwbVar);
            if (u.c == zwbVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(yz9 yz9Var) {
        this.T = yz9Var;
        d();
    }

    public final long m(dx6 dx6Var, int i) {
        if (dx6Var == null) {
            return 0L;
        }
        if (dx6Var.e) {
            kf9[] kf9VarArr = this.a;
            if (kf9VarArr[i].i(dx6Var)) {
                fh0 d = kf9VarArr[i].d(dx6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return dx6Var.p;
    }

    public final void m0(boolean z) {
        this.h0 = z;
        cxb cxbVar = this.Y.a;
        fx6 fx6Var = this.H;
        fx6Var.h = z;
        int w = fx6Var.w(cxbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        s(false);
    }

    public final long n(long j) {
        dx6 dx6Var = this.H.l;
        if (dx6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - dx6Var.p));
    }

    public final void n0(ppa ppaVar) {
        this.Z.a(1);
        m37 m37Var = this.I;
        int size = m37Var.c.size();
        if (ppaVar.c() != size) {
            ppaVar = ppaVar.a().b(0, size);
        }
        m37Var.k = ppaVar;
        t(m37Var.b(), false);
    }

    public final void o(int i) {
        bk8 bk8Var = this.Y;
        A0(i, bk8Var.n, bk8Var.m, bk8Var.l);
    }

    public final void o0(int i) {
        bk8 bk8Var = this.Y;
        if (bk8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && bk8Var.p) {
                bk8Var = bk8Var.i(false);
                this.Y = bk8Var;
            }
            this.Y = bk8Var.h(i);
        }
    }

    public final void p() {
        r0(this.w0);
    }

    public final void p0(wjc wjcVar) {
        kf9[] kf9VarArr;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            byte b = fh0Var.b;
            if (b == 2 || b == 4) {
                fh0Var.d(7, wjcVar);
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(7, wjcVar);
                }
            }
        }
    }

    public final void q(cx6 cx6Var) {
        fx6 fx6Var = this.H;
        dx6 dx6Var = fx6Var.l;
        if (dx6Var != null && dx6Var.a == cx6Var) {
            fx6Var.r(this.n0);
            C();
            return;
        }
        dx6 dx6Var2 = fx6Var.m;
        if (dx6Var2 != null && dx6Var2.a == cx6Var) {
            D();
        }
    }

    public final void q0(Object obj, rs2 rs2Var) {
        kf9[] kf9VarArr;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 2) {
                byte b = kf9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    fh0Var.d(1, obj);
                } else {
                    fh0 fh0Var2 = kf9Var.c;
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
        l74 l74Var = new l74(0, iOException, i);
        dx6 dx6Var = this.H.i;
        if (dx6Var != null) {
            l74Var = l74Var.a(dx6Var.g.a);
        }
        ald.d("ExoPlayerImplInternal", "Playback error", l74Var);
        v0(false, false);
        this.Y = this.Y.f(l74Var);
    }

    public final void r0(float f) {
        kf9[] kf9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.a;
            if (fh0Var.b == 1) {
                fh0Var.d(2, Float.valueOf(f2));
                fh0 fh0Var2 = kf9Var.c;
                if (fh0Var2 != null) {
                    fh0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        z27 z27Var;
        long d;
        dx6 dx6Var = this.H.l;
        if (dx6Var == null) {
            z27Var = this.Y.b;
        } else {
            z27Var = dx6Var.g.a;
        }
        boolean equals = this.Y.k.equals(z27Var);
        if (!equals) {
            this.Y = this.Y.c(z27Var);
        }
        bk8 bk8Var = this.Y;
        if (dx6Var == null) {
            d = bk8Var.s;
        } else {
            d = dx6Var.d();
        }
        bk8Var.q = d;
        bk8 bk8Var2 = this.Y;
        bk8Var2.r = n(bk8Var2.q);
        if ((!equals || z) && dx6Var != null && dx6Var.e) {
            y0(dx6Var.g.a, dx6Var.o);
        }
    }

    public final boolean s0() {
        bk8 bk8Var = this.Y;
        if (bk8Var.l && bk8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.cxb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.t(cxb, boolean):void");
    }

    public final boolean t0(cxb cxbVar, z27 z27Var) {
        if (!z27Var.c() && !cxbVar.p()) {
            int i = cxbVar.g(z27Var.a, this.w).c;
            bxb bxbVar = this.s;
            cxbVar.n(i, bxbVar);
            if (bxbVar.a() && bxbVar.h && bxbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(cx6 cx6Var) {
        dx6 dx6Var;
        j84 j84Var;
        fx6 fx6Var = this.H;
        dx6 dx6Var2 = fx6Var.l;
        ld3 ld3Var = this.y;
        if (dx6Var2 != null && dx6Var2.a == cx6Var) {
            dx6Var2.getClass();
            if (!dx6Var2.e) {
                float f = ld3Var.i().a;
                bk8 bk8Var = this.Y;
                dx6Var2.f(f, bk8Var.a, bk8Var.l);
            }
            y0(dx6Var2.g.a, dx6Var2.o);
            if (dx6Var2 == fx6Var.i) {
                Q(dx6Var2.g.b, true);
                x1f.p(!y());
                j(fx6Var.d().e(), new boolean[this.a.length]);
                a0(dx6Var2);
                bk8 bk8Var2 = this.Y;
                z27 z27Var = bk8Var2.b;
                long j = dx6Var2.g.b;
                j84Var = this;
                j84Var.Y = w(z27Var, j, bk8Var2.c, j, false, 5);
            } else {
                j84Var = this;
            }
            j84Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < fx6Var.q.size()) {
                dx6Var = (dx6) fx6Var.q.get(i);
                if (dx6Var.a == cx6Var) {
                    break;
                }
                i++;
            } else {
                dx6Var = null;
                break;
            }
        }
        if (dx6Var != null) {
            x1f.p(!dx6Var.e);
            float f2 = ld3Var.i().a;
            bk8 bk8Var3 = this.Y;
            dx6Var.f(f2, bk8Var3.a, bk8Var3.l);
            dx6 dx6Var3 = fx6Var.m;
            if (dx6Var3 != null && dx6Var3.a == cx6Var) {
                D();
            }
        }
    }

    public final void u0() {
        dx6 dx6Var = this.H.i;
        if (dx6Var != null) {
            g7c g7cVar = dx6Var.o;
            int i = 0;
            while (true) {
                kf9[] kf9VarArr = this.a;
                if (i < kf9VarArr.length) {
                    if (g7cVar.q(i)) {
                        kf9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ck8 ck8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(ck8Var);
        }
        float f2 = ck8Var.a;
        dx6 dx6Var = this.H.i;
        while (true) {
            i = 0;
            if (dx6Var == null) {
                break;
            }
            l84[] l84VarArr = (l84[]) dx6Var.o.d;
            int length = l84VarArr.length;
            while (i < length) {
                l84 l84Var = l84VarArr[i];
                if (l84Var != null) {
                    l84Var.q(f2);
                }
                i++;
            }
            dx6Var = dx6Var.m;
        }
        kf9[] kf9VarArr = this.a;
        int length2 = kf9VarArr.length;
        while (i < length2) {
            kf9 kf9Var = kf9VarArr[i];
            float f3 = ck8Var.a;
            kf9Var.a.E(f, f3);
            fh0 fh0Var = kf9Var.c;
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
        wk8 wk8Var = this.L;
        jd3 jd3Var = (jd3) concurrentHashMap.get(wk8Var);
        if (jd3Var != null) {
            int i = jd3Var.a - 1;
            jd3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wk8Var);
                kd3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final bk8 w(z27 z27Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        ce9 ce9Var;
        dx6 dx6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && z27Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        bk8 bk8Var = this.Y;
        x6c x6cVar = bk8Var.h;
        g7c g7cVar = bk8Var.i;
        List list = bk8Var.j;
        if (this.I.l) {
            dx6 dx6Var2 = this.H.i;
            if (dx6Var2 == null) {
                x6cVar = x6c.d;
                g7cVar = this.e;
            } else {
                x6cVar = dx6Var2.n;
                g7cVar = dx6Var2.o;
            }
            l84[] l84VarArr = (l84[]) g7cVar.d;
            ?? hr5Var = new hr5(4);
            boolean z6 = false;
            for (l84 l84Var : l84VarArr) {
                if (l84Var != null) {
                    gj7 gj7Var = l84Var.i(0).m;
                    if (gj7Var == null) {
                        hr5Var.c(new gj7(new ej7[0]));
                    } else {
                        hr5Var.c(gj7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                ce9Var = hr5Var.f();
            } else {
                nr5 nr5Var = pr5.b;
                ce9Var = ce9.e;
            }
            list = ce9Var;
            if (dx6Var2 != null) {
                ex6 ex6Var = dx6Var2.g;
                if (ex6Var.d != j2) {
                    dx6Var2.g = ex6Var.a(j2);
                }
            }
            kf9[] kf9VarArr = this.a;
            if (!y() && (dx6Var = this.H.i) != null) {
                g7c g7cVar2 = dx6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < kf9VarArr.length) {
                        if (g7cVar2.q(i2)) {
                            if (kf9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((jf9[]) g7cVar2.c)[i2].a != 0) {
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
        } else if (!z27Var.equals(bk8Var.b)) {
            x6cVar = x6c.d;
            g7cVar = this.e;
            nr5 nr5Var2 = pr5.b;
            list = ce9.e;
        }
        g7c g7cVar3 = g7cVar;
        List list2 = list;
        x6c x6cVar2 = x6cVar;
        if (z) {
            g84 g84Var = this.Z;
            if (g84Var.d && g84Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                x1f.f(z3);
            } else {
                g84Var.a = true;
                g84Var.d = true;
                g84Var.e = i;
            }
        }
        bk8 bk8Var2 = this.Y;
        return bk8Var2.d(z27Var, j, j2, j3, n(bk8Var2.q), x6cVar2, g7cVar3, list2);
    }

    public final void w0() {
        kf9[] kf9VarArr;
        ld3 ld3Var = this.y;
        ld3Var.b = false;
        cg2 cg2Var = (cg2) ld3Var.c;
        if (cg2Var.c) {
            cg2Var.a(cg2Var.j());
            cg2Var.c = false;
        }
        for (kf9 kf9Var : this.a) {
            fh0 fh0Var = kf9Var.c;
            fh0 fh0Var2 = kf9Var.a;
            if (kf9.k(fh0Var2)) {
                kf9.b(fh0Var2);
            }
            if (fh0Var != null && fh0Var.n != 0) {
                kf9.b(fh0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        dx6 dx6Var = this.H.l;
        if (!this.f0 && (dx6Var == null || !dx6Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        bk8 bk8Var = this.Y;
        if (z != bk8Var.g) {
            this.Y = bk8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            fx6 fx6Var = this.H;
            if (fx6Var.i != fx6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.z27 r9, defpackage.g7c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j84.y0(z27, g7c):void");
    }

    @Override
    public final void z(fda fdaVar) {
        this.h.c(9, (cx6) fdaVar).b();
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        m37 m37Var = this.I;
        m37Var.getClass();
        ArrayList arrayList = m37Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        x1f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((l37) arrayList.get(i3)).a.t((jw6) list.get(i3 - i));
        }
        t(m37Var.b(), false);
    }
}
