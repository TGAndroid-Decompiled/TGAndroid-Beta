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
public final class de4 implements Handler.Callback, b77, zje {
    public static final long A0 = ghe.n0(10000);
    public final ArrayList H;
    public final y0c I;
    public final jd4 J;
    public final f77 K;
    public final kd7 L;
    public final oh3 M;
    public final short N;
    public final ex8 O;
    public final boolean P;
    public final ff3 Q;
    public final a1c R;
    public final boolean S;
    public final n20 T;
    public boolean U;
    public bha V;
    public bda W;
    public boolean X;
    public boolean Y;
    public ce4 Z;
    public final bs9[] a;
    public int a0;
    public final nj0[] b;
    public iw8 b0;
    public final boolean[] c;
    public ae4 c0;
    public final bj3 d;
    public boolean d0;
    public final wx6 e;
    public boolean e0;
    public final qh3 f;
    public boolean f0;
    public boolean g0;
    public final a1c h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final bsh n;
    public boolean n0;
    public int o0;
    public ce4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final zvd s;
    public int s0;
    public boolean t0;
    public cd4 u0;
    public long v0;
    public final xvd w;
    public ed4 w0;
    public final long x;
    public long x0;
    public final rh3 y;
    public boolean y0;
    public float z0;

    public de4(Context context, nj0[] nj0VarArr, nj0[] nj0VarArr2, bj3 bj3Var, wx6 wx6Var, qh3 qh3Var, qf3 qf3Var, int i, boolean z, ff3 ff3Var, bha bhaVar, oh3 oh3Var, long j, boolean z2, Looper looper, y0c y0cVar, jd4 jd4Var, ex8 ex8Var, final zje zjeVar, boolean z3) {
        ed4 ed4Var = ed4.a;
        this.x0 = -9223372036854775807L;
        this.J = jd4Var;
        this.d = bj3Var;
        this.e = wx6Var;
        this.f = qh3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = bhaVar;
        this.M = oh3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = y0cVar;
        this.O = ex8Var;
        this.w0 = ed4Var;
        this.Q = ff3Var;
        this.z0 = 1.0f;
        this.W = bda.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = qh3Var.n;
        wvd wvdVar = awd.a;
        iw8 k = iw8.k(wx6Var);
        this.b0 = k;
        this.c0 = new ae4(k);
        this.b = new nj0[nj0VarArr.length];
        this.c = new boolean[nj0VarArr.length];
        bj3Var.getClass();
        this.a = new bs9[nj0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < nj0VarArr.length; i2++) {
            nj0 nj0Var = nj0VarArr[i2];
            nj0Var.e = i2;
            nj0Var.f = ex8Var;
            nj0Var.h = y0cVar;
            this.b[i2] = nj0Var;
            nj0 nj0Var2 = this.b[i2];
            synchronized (nj0Var2.a) {
                nj0Var2.M = bj3Var;
            }
            nj0 nj0Var3 = nj0VarArr2[i2];
            if (nj0Var3 != null) {
                nj0Var3.e = i2;
                nj0Var3.f = ex8Var;
                nj0Var3.h = y0cVar;
                z4 = true;
            }
            this.a[i2] = new bs9(nj0VarArr[i2], nj0Var3, i2);
        }
        this.S = z4;
        this.y = new rh3(this, y0cVar);
        this.H = new ArrayList();
        this.s = new zvd();
        this.w = new xvd();
        i4h.q(bj3Var.a == null);
        bj3Var.a = this;
        bj3Var.b = qf3Var;
        bj3Var.g = bj3Var.f;
        this.t0 = true;
        a1c a = y0cVar.a(looper, null);
        this.R = a;
        this.K = new f77(ff3Var, a, new ux3(this, (byte) 17), nj0VarArr.length);
        this.L = new kd7(this, ff3Var, a, ex8Var, qf3Var);
        bsh bshVar = new bsh((byte) 3);
        this.n = bshVar;
        Looper p = bshVar.p();
        this.r = p;
        a1c a2 = y0cVar.a(p, this);
        this.h = a2;
        this.T = new n20(context, p, this);
        a2.c(35, new zje() {
            @Override
            public final void a(long j2, long j3, cx4 cx4Var, MediaFormat mediaFormat) {
                zjeVar.a(j2, j3, cx4Var, mediaFormat);
                de4.this.a(j2, j3, cx4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new wd4(this)).b();
    }

    public static Pair R(awd awdVar, ce4 ce4Var, boolean z, int i, boolean z2, zvd zvdVar, xvd xvdVar) {
        awd awdVar2;
        int S;
        awd awdVar3 = ce4Var.a;
        if (!awdVar.p()) {
            if (awdVar3.p()) {
                awdVar2 = awdVar;
            } else {
                awdVar2 = awdVar3;
            }
            try {
                Pair i2 = awdVar2.i(zvdVar, xvdVar, ce4Var.b, ce4Var.c);
                if (!awdVar.equals(awdVar2)) {
                    if (awdVar.b(i2.first) != -1) {
                        if (awdVar2.g(i2.first, xvdVar).f && awdVar2.m(xvdVar.c, zvdVar, 0L).m == awdVar2.b(i2.first)) {
                            return awdVar.i(zvdVar, xvdVar, awdVar.g(i2.first, xvdVar).c, ce4Var.c);
                        }
                    } else if (z && (S = S(zvdVar, xvdVar, i, z2, i2.first, awdVar2, awdVar)) != -1) {
                        return awdVar.i(zvdVar, xvdVar, S, -9223372036854775807L);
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

    public static int S(zvd zvdVar, xvd xvdVar, int i, boolean z, Object obj, awd awdVar, awd awdVar2) {
        zvd zvdVar2 = zvdVar;
        awd awdVar3 = awdVar;
        Object obj2 = awdVar3.m(awdVar3.g(obj, xvdVar).c, zvdVar, 0L).a;
        for (int i2 = 0; i2 < awdVar2.o(); i2++) {
            if (awdVar2.m(i2, zvdVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = awdVar3.b(obj);
        int h = awdVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            awd awdVar4 = awdVar3;
            int d = awdVar4.d(b, xvdVar, zvdVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = awdVar2.b(awdVar4.l(d));
            i4++;
            awdVar3 = awdVar4;
            b = d;
            zvdVar2 = zvdVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return awdVar2.f(i3, xvdVar, false).c;
    }

    public static boolean x(d77 d77Var) {
        uaa[] uaaVarArr;
        long h;
        if (d77Var != null) {
            try {
                bz6 bz6Var = d77Var.a;
                if (!d77Var.e) {
                    bz6Var.k();
                } else {
                    for (uaa uaaVar : d77Var.c) {
                        if (uaaVar != null) {
                            uaaVar.b();
                        }
                    }
                }
                if (!d77Var.e) {
                    h = 0;
                } else {
                    h = bz6Var.h();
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
        d77 d77Var = this.K.i;
        long j = d77Var.g.e;
        if (d77Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        ge4[] ge4VarArr;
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
        iw8 iw8Var = this.b0;
        if (iw8Var.l != z2 || iw8Var.n != i2 || iw8Var.m != i3) {
            this.b0 = iw8Var.e(i3, i2, z2);
            D0(false, false);
            f77 f77Var = this.K;
            for (d77 d77Var = f77Var.i; d77Var != null; d77Var = d77Var.m) {
                for (ge4 ge4Var : (ge4[]) d77Var.o.d) {
                    if (ge4Var != null) {
                        ge4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                iw8 iw8Var2 = this.b0;
                if (iw8Var2.p) {
                    this.b0 = iw8Var2.i(false);
                }
                f77Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            a1c a1cVar = this.h;
            if (i4 == 3) {
                rh3 rh3Var = this.y;
                rh3Var.b = true;
                ((ej2) rh3Var.c).c();
                u0();
                a1cVar.j(2);
            } else if (i4 == 2) {
                a1cVar.j(2);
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
            d77 d77Var = this.K.l;
            if (!d77Var.e) {
                h = 0;
            } else {
                h = d77Var.a.h();
            }
            long m = m(h);
            d77 d77Var2 = this.K.i;
            if (t0(this.b0.a, d77Var.g.a)) {
                j = this.M.h;
            } else {
                j = -9223372036854775807L;
            }
            ex8 ex8Var = this.O;
            awd awdVar = this.b0.a;
            xc7 xc7Var = d77Var.g.a;
            float f = this.y.k().a;
            boolean z4 = this.b0.l;
            gn6 gn6Var = new gn6(ex8Var, awdVar, xc7Var, m, f, this.g0, j);
            c = this.f.c(gn6Var);
            d77 d77Var3 = this.K.i;
            if (!c && d77Var3.e && m < 500000 && this.x > 0) {
                d77Var3.a.m(this.b0.s);
                c = this.f.c(gn6Var);
            }
        }
        this.i0 = c;
        if (c) {
            d77 d77Var4 = this.K.l;
            d77Var4.getClass();
            xn6 xn6Var = new xn6();
            xn6Var.a = this.q0 - d77Var4.p;
            float f2 = this.y.k().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            i4h.f(z);
            xn6Var.b = f2;
            long j2 = this.h0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            i4h.f(z2);
            xn6Var.c = j2;
            yn6 yn6Var = new yn6(xn6Var);
            if (d77Var4.m == null) {
                z3 = true;
            }
            i4h.q(z3);
            d77Var4.a.s(yn6Var);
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
        d77 d77Var = this.K.i;
        if (d77Var != null) {
            if (d77Var.e) {
                j = d77Var.a.o();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!d77Var.g()) {
                    this.K.s(d77Var);
                    e();
                    r(false);
                    B();
                }
                P(j, true);
                if (j != this.b0.s) {
                    iw8 iw8Var = this.b0;
                    this.b0 = v(iw8Var.b, j, iw8Var.c, j, true, 5);
                }
            } else {
                rh3 rh3Var = this.y;
                boolean y = y();
                ej2 ej2Var = (ej2) rh3Var.c;
                nj0 nj0Var = (nj0) rh3Var.e;
                if (nj0Var != null && !nj0Var.l() && ((!y || ((nj0) rh3Var.e).n == 2) && (((nj0) rh3Var.e).m() || (!y && !((nj0) rh3Var.e).j())))) {
                    a07 a07Var = (a07) rh3Var.f;
                    a07Var.getClass();
                    long o = a07Var.o();
                    if (rh3Var.a) {
                        if (o < ej2Var.o()) {
                            if (ej2Var.c) {
                                ej2Var.b(ej2Var.o());
                                ej2Var.c = false;
                            }
                        } else {
                            rh3Var.a = false;
                            if (rh3Var.b) {
                                ej2Var.c();
                            }
                        }
                    }
                    ej2Var.b(o);
                    jw8 k2 = a07Var.k();
                    if (!k2.equals((jw8) ej2Var.e)) {
                        ej2Var.a(k2);
                        ((de4) rh3Var.d).h.c(16, k2).b();
                    }
                } else {
                    rh3Var.a = true;
                    if (rh3Var.b) {
                        ej2Var.c();
                    }
                }
                long o2 = rh3Var.o();
                this.q0 = o2;
                long j4 = o2 - d77Var.p;
                long j5 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    iw8 iw8Var2 = this.b0;
                    iw8Var2.a.b(iw8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        zwd.f();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        zwd.f();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.q()) {
                    boolean z = !this.c0.d;
                    iw8 iw8Var3 = this.b0;
                    this.b0 = v(iw8Var3.b, j4, iw8Var3.c, j4, z, 6);
                } else {
                    iw8 iw8Var4 = this.b0;
                    iw8Var4.s = j4;
                    iw8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            iw8 iw8Var5 = this.b0;
            iw8Var5.r = m(iw8Var5.q);
            iw8 iw8Var6 = this.b0;
            if (iw8Var6.l && iw8Var6.e == 3 && t0(iw8Var6.a, iw8Var6.b)) {
                iw8 iw8Var7 = this.b0;
                float f2 = 1.0f;
                if (iw8Var7.o.a == 1.0f) {
                    oh3 oh3Var = this.M;
                    long j6 = j(iw8Var7.a, iw8Var7.b.a, iw8Var7.s);
                    long j7 = this.b0.r;
                    if (oh3Var.c != -9223372036854775807L) {
                        long j8 = j6 - j7;
                        if (oh3Var.m == -9223372036854775807L) {
                            oh3Var.m = j8;
                            oh3Var.n = 0L;
                        } else {
                            oh3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            oh3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) oh3Var.n) * 0.999f);
                        }
                        if (oh3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - oh3Var.l < 1000) {
                                f2 = oh3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        oh3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (oh3Var.n * 3) + oh3Var.m;
                        if (oh3Var.h > j9) {
                            float X = (float) ghe.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, oh3Var.e, oh3Var.h - (((oh3Var.k - 1.0f) * X) + ((oh3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            oh3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ghe.k(j6 - (Math.max(0.0f, oh3Var.k - 1.0f) / 1.0E-7f), oh3Var.h, j9);
                            oh3Var.h = k;
                            long j11 = oh3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                oh3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = j6 - k;
                        if (Math.abs(j12) < oh3Var.a) {
                            oh3Var.k = 1.0f;
                        } else {
                            f2 = ghe.i((f * ((float) j12)) + 1.0f, oh3Var.j, oh3Var.i);
                            oh3Var.k = f2;
                        }
                    }
                    if (this.y.k().a != f2) {
                        jw8 jw8Var = new jw8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.a(jw8Var);
                        u(this.b0.o, this.y.k().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean z;
        boolean z2;
        f77 f77Var = this.K;
        f77Var.p();
        d77 d77Var = f77Var.m;
        if (d77Var != null) {
            bz6 bz6Var = d77Var.a;
            if ((!d77Var.d || d77Var.e) && !bz6Var.f()) {
                awd awdVar = this.b0.a;
                if (d77Var.e) {
                    bz6Var.t();
                }
                for (ph3 ph3Var : this.f.p.values()) {
                    if (ph3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!d77Var.d) {
                    long j = d77Var.g.b;
                    d77Var.d = true;
                    bz6Var.q(this, j);
                    return;
                }
                xn6 xn6Var = new xn6();
                xn6Var.a = this.q0 - d77Var.p;
                float f = this.y.k().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                i4h.f(z);
                xn6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                i4h.f(z2);
                xn6Var.c = j2;
                yn6 yn6Var = new yn6(xn6Var);
                if (d77Var.m != null) {
                    z3 = false;
                }
                i4h.q(z3);
                bz6Var.s(yn6Var);
            }
        }
    }

    public final void C0(awd awdVar, xc7 xc7Var, awd awdVar2, xc7 xc7Var2, long j, boolean z) {
        Object obj;
        jw8 jw8Var;
        boolean t0 = t0(awdVar, xc7Var);
        Object obj2 = xc7Var.a;
        if (!t0) {
            if (xc7Var.c()) {
                jw8Var = jw8.d;
            } else {
                jw8Var = this.b0.o;
            }
            rh3 rh3Var = this.y;
            if (!rh3Var.k().equals(jw8Var)) {
                this.h.i(16);
                rh3Var.a(jw8Var);
                u(this.b0.o, jw8Var.a, false, false);
                return;
            }
            return;
        }
        xvd xvdVar = this.w;
        int i = awdVar.g(obj2, xvdVar).c;
        zvd zvdVar = this.s;
        awdVar.n(i, zvdVar);
        f67 f67Var = zvdVar.i;
        String str = ghe.a;
        oh3 oh3Var = this.M;
        oh3Var.getClass();
        oh3Var.c = ghe.X(f67Var.a);
        oh3Var.f = ghe.X(f67Var.b);
        oh3Var.g = ghe.X(f67Var.c);
        float f = f67Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        oh3Var.j = f;
        float f2 = f67Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        oh3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            oh3Var.c = -9223372036854775807L;
        }
        oh3Var.a();
        if (j != -9223372036854775807L) {
            oh3Var.d = j(awdVar, obj2, j);
            oh3Var.a();
            return;
        }
        Object obj3 = zvdVar.a;
        if (!awdVar2.p()) {
            obj = awdVar2.m(awdVar2.g(xc7Var2.a, xvdVar).c, zvdVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        oh3Var.d = -9223372036854775807L;
        oh3Var.a();
    }

    public final void D(int i) {
        boolean z;
        boolean z2;
        ae4 ae4Var = this.c0;
        iw8 iw8Var = this.b0;
        boolean z3 = ae4Var.a;
        if (ae4Var.b != iw8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        ae4Var.a = z4;
        ae4Var.b = iw8Var;
        if (z4) {
            if (!iw8Var.a.p()) {
                iw8 iw8Var2 = this.b0;
                if (iw8Var2.a.b(iw8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                iw8 iw8Var3 = this.b0;
                i4h.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", iw8Var3.b.a, iw8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            ae4 ae4Var2 = this.c0;
            td4 td4Var = this.J.b;
            td4Var.j.f(new e34(td4Var, ae4Var2, (byte) 10));
            this.c0 = new ae4(this.b0);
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
        bs9 bs9Var = this.a[i];
        try {
            d77 d77Var = this.K.i;
            d77Var.getClass();
            nj0 d = bs9Var.d(d77Var);
            d.getClass();
            uaa uaaVar = d.r;
            uaaVar.getClass();
            uaaVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = bs9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            wx6 wx6Var = this.K.i.o;
            rmf.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(cx4.d(((ge4[]) wx6Var.d)[i].n())), e);
            wx6 wx6Var2 = new wx6((as9[]) ((as9[]) wx6Var.c).clone(), (ge4[]) ((ge4[]) wx6Var.d).clone(), (g6e) wx6Var.e, (t35) wx6Var.f);
            ((as9[]) wx6Var2.c)[i] = null;
            ((ge4[]) wx6Var2.d)[i] = null;
            f(i);
            d77 d77Var2 = this.K.i;
            d77Var2.a(wx6Var2, this.b0.s, false, new boolean[d77Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new ud4(this, i, z, (byte) 0));
        }
    }

    public final void G() {
        s(this.L.b(), true);
    }

    public final void H(zd4 zd4Var) {
        boolean z;
        awd b;
        this.c0.a(1);
        int i = zd4Var.a;
        int i2 = zd4Var.b;
        int i3 = zd4Var.c;
        c3b c3bVar = zd4Var.d;
        kd7 kd7Var = this.L;
        ArrayList arrayList = kd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        kd7Var.k = c3bVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((jd7) arrayList.get(min)).d;
            ghe.W(i, i2, i3, arrayList);
            while (min <= max) {
                jd7 jd7Var = (jd7) arrayList.get(min);
                jd7Var.d = i4;
                i4 += jd7Var.a.o.e.o();
                min++;
            }
            b = kd7Var.b();
        } else {
            b = kd7Var.b();
        }
        s(b, false);
    }

    public final void I() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        N(false, false, false, true);
        qh3 qh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qh3Var.p;
        long id = Thread.currentThread().getId();
        long j = qh3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        i4h.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        qh3Var.q = id;
        ex8 ex8Var = this.O;
        ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
        if (ph3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(ex8Var, obj);
        } else {
            ph3Var.a++;
        }
        ph3 ph3Var2 = (ph3) concurrentHashMap.get(ex8Var);
        ph3Var2.getClass();
        Integer num = (Integer) qh3Var.o.get(ex8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = qh3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        ph3Var2.c = i;
        ph3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        iw8 iw8Var = this.b0;
        boolean z2 = iw8Var.l;
        A0(this.T.c(iw8Var.e, z2), iw8Var.n, iw8Var.m, z2);
        kd7 kd7Var = this.L;
        ArrayList arrayList = kd7Var.c;
        i4h.q(!kd7Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            jd7 jd7Var = (jd7) arrayList.get(i3);
            kd7Var.e(jd7Var);
            kd7Var.h.add(jd7Var);
        }
        kd7Var.l = true;
        this.h.j(2);
    }

    public final void J(fw2 fw2Var) {
        q7b q7bVar;
        try {
            N(true, false, true, false);
            K();
            qh3 qh3Var = this.f;
            ex8 ex8Var = this.O;
            ConcurrentHashMap concurrentHashMap = qh3Var.p;
            ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
            if (ph3Var != null) {
                int i = ph3Var.a - 1;
                ph3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ex8Var);
                    qh3Var.d();
                }
            }
            if (qh3Var.p.isEmpty()) {
                qh3Var.q = -1L;
            }
            n20 n20Var = this.T;
            n20Var.c = null;
            n20Var.a();
            n20Var.b(0);
            bj3 bj3Var = this.d;
            if (bj3Var.h != null) {
                i4h.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(bj3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (q7bVar = bj3Var.i) != null) {
                q7bVar.e();
                bj3Var.i = null;
            }
            bj3Var.a = null;
            bj3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            fw2Var.e();
        }
    }

    public final void K() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            nj0 nj0Var = this.b[i];
            synchronized (nj0Var.a) {
                nj0Var.M = null;
            }
            bs9 bs9Var = this.a[i];
            nj0 nj0Var2 = bs9Var.a;
            boolean z2 = true;
            if (nj0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            nj0Var2.t();
            bs9Var.e = false;
            nj0 nj0Var3 = bs9Var.c;
            if (nj0Var3 != null) {
                if (nj0Var3.n != 0) {
                    z2 = false;
                }
                i4h.q(z2);
                nj0Var3.t();
                bs9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, c3b c3bVar) {
        boolean z = true;
        this.c0.a(1);
        kd7 kd7Var = this.L;
        kd7Var.getClass();
        if (i < 0 || i > i2 || i2 > kd7Var.c.size()) {
            z = false;
        }
        i4h.f(z);
        kd7Var.k = c3bVar;
        kd7Var.f(i, i2);
        s(kd7Var.b(), false);
    }

    public final void M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.M():void");
    }

    public final void N(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.N(boolean, boolean, boolean, boolean):void");
    }

    public final void O() {
        boolean z;
        d77 d77Var = this.K.i;
        if (d77Var != null && d77Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void P(long j, boolean z) {
        f77 f77Var;
        long j2;
        bs9[] bs9VarArr;
        ge4[] ge4VarArr;
        d77 d77Var = this.K.i;
        if (d77Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = d77Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((ej2) this.y.c).b(j3);
        for (bs9 bs9Var : this.a) {
            long j4 = this.q0;
            nj0 d = bs9Var.d(d77Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (d77 d77Var2 = f77Var.i; d77Var2 != null; d77Var2 = d77Var2.m) {
            for (ge4 ge4Var : (ge4[]) d77Var2.o.d) {
                if (ge4Var != null) {
                    ge4Var.s();
                }
            }
        }
    }

    public final void Q(awd awdVar, awd awdVar2) {
        if (awdVar.p() && awdVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            sw2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void T(long j) {
        bs9[] bs9VarArr;
        d77 d77Var;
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
        for (bs9 bs9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            nj0 nj0Var = bs9Var.c;
            nj0 nj0Var2 = bs9Var.a;
            if (bs9.k(nj0Var2)) {
                j2 = nj0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (nj0Var != null && nj0Var.n != 0) {
                j2 = Math.min(j2, nj0Var.g(j5, j6));
            }
            j3 = Math.min(j3, ghe.n0(j2));
        }
        if (this.b0.m()) {
            d77 d77Var2 = this.K.i;
            if (d77Var2 != null) {
                d77Var = d77Var2.m;
            } else {
                d77Var = null;
            }
            if (d77Var != null) {
                if ((((float) ghe.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) d77Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void U(boolean z) {
        xc7 xc7Var = this.K.i.g.a;
        long W = W(xc7Var, this.b0.s, true, false);
        if (W != this.b0.s) {
            iw8 iw8Var = this.b0;
            this.b0 = v(xc7Var, W, iw8Var.c, iw8Var.d, z, 5);
        }
    }

    public final void V(defpackage.ce4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.V(ce4):void");
    }

    public final long W(xc7 xc7Var, long j, boolean z, boolean z2) {
        f77 f77Var;
        bs9[] bs9VarArr;
        boolean z3;
        bs9[] bs9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        d77 d77Var = this.K.i;
        d77 d77Var2 = d77Var;
        while (d77Var2 != null && !xc7Var.equals(d77Var2.g.a)) {
            d77Var2 = d77Var2.m;
        }
        if (z || d77Var != d77Var2 || (d77Var2 != null && d77Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (d77Var2 != null) {
                while (true) {
                    f77Var = this.K;
                    if (f77Var.i == d77Var2) {
                        break;
                    }
                    f77Var.a();
                }
                f77Var.s(d77Var2);
                d77Var2.p = 1000000000000L;
                i4h.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                Z(d77Var2);
            }
        }
        e();
        if (this.X) {
            for (bs9 bs9Var : this.a) {
                if (bs9Var.j() && ((b = bs9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        f77 f77Var2 = this.K;
        if (d77Var2 != null) {
            f77Var2.s(d77Var2);
            if (!d77Var2.e) {
                d77Var2.g = d77Var2.g.b(j, -9223372036854775807L);
            } else if (d77Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && d77Var2.g.a.equals(this.b0.b)) {
                        long j2 = d77Var2.p + j;
                        boolean z5 = true;
                        for (bs9 bs9Var2 : this.a) {
                            if (bs9Var2.j()) {
                                nj0 d = bs9Var2.d(d77Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            bz6 bz6Var = d77Var2.a;
                            long j3 = this.b0.s;
                            bha bhaVar = bha.e;
                            if (bz6Var.i(j3, bhaVar) == d77Var2.a.i(j, bhaVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = d77Var2.a.l(j);
                d77Var2.a.m(j - this.x);
            }
            P(j, z4);
            B();
        } else {
            f77Var2.b();
            P(j, true);
        }
        r(false);
        this.h.j(2);
        return j;
    }

    public final void X(ix8 ix8Var) {
        ix8Var.getClass();
        a1c a1cVar = this.h;
        if (ix8Var.e == this.r) {
            synchronized (ix8Var) {
            }
            try {
                ix8Var.a.d(ix8Var.c, ix8Var.d);
                ix8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                a1cVar.j(2);
                return;
            } catch (Throwable th) {
                ix8Var.a(true);
                throw th;
            }
        }
        a1cVar.c(15, ix8Var).b();
    }

    public final void Y(ix8 ix8Var) {
        Looper looper = ix8Var.e;
        if (!looper.getThread().isAlive()) {
            rmf.g("TAG", "Trying to send message on a dead thread.");
            ix8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new g24(this, ix8Var));
    }

    public final void Z(d77 d77Var) {
        for (int i = 0; i < this.a.length; i++) {
            d77Var.h[i] = true;
        }
    }

    @Override
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(defpackage.c20 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.a0(c20, boolean):void");
    }

    public final void b(yd4 yd4Var, int i) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        if (i == -1) {
            i = kd7Var.c.size();
        }
        s(kd7Var.a(i, yd4Var.a, yd4Var.b), false);
    }

    @Override
    public final void b0(rqa rqaVar) {
        this.h.c(9, (c77) rqaVar).b();
    }

    public final void c() {
        bs9[] bs9VarArr;
        bda bdaVar;
        for (bs9 bs9Var : this.a) {
            if (this.X) {
                bdaVar = this.W;
            } else {
                bdaVar = null;
            }
            bs9Var.a.d(18, bdaVar);
            nj0 nj0Var = bs9Var.c;
            if (nj0Var != null) {
                nj0Var.d(18, bdaVar);
            }
        }
    }

    public final void c0(int i) {
        bs9[] bs9VarArr;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            byte b = nj0Var.b;
            if (b == 1 || b == 2) {
                nj0Var.d(10, Integer.valueOf(i));
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (bs9 bs9Var : this.a) {
                if (bs9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, fw2 fw2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (bs9 bs9Var : this.a) {
                    bs9Var.n();
                }
            }
        }
        if (fw2Var != null) {
            fw2Var.e();
        }
    }

    public final void e() {
        bs9[] bs9VarArr;
        boolean z;
        nj0 nj0Var;
        if (this.S && d()) {
            for (bs9 bs9Var : this.a) {
                int c = bs9Var.c();
                rh3 rh3Var = this.y;
                if (bs9Var.g()) {
                    byte b = bs9Var.d;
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
                            nj0Var = bs9Var.a;
                        } catch (RuntimeException e) {
                            rmf.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        nj0Var = bs9Var.c;
                        nj0Var.getClass();
                    }
                    bs9Var.a(nj0Var, rh3Var);
                    try {
                        bs9Var.l(z);
                    } catch (RuntimeException e2) {
                        rmf.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    bs9Var.d = b2;
                }
                this.o0 -= c - bs9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(wd4 wd4Var) {
        bs9[] bs9VarArr;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 4) {
                nj0Var.d(23, wd4Var);
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(23, wd4Var);
                }
            }
        }
    }

    public final void f(int i) {
        bs9[] bs9VarArr = this.a;
        int c = bs9VarArr[i].c();
        bs9 bs9Var = bs9VarArr[i];
        nj0 nj0Var = bs9Var.a;
        rh3 rh3Var = this.y;
        bs9Var.a(nj0Var, rh3Var);
        nj0 nj0Var2 = bs9Var.c;
        if (nj0Var2 != null) {
            byte b = bs9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            bs9Var.a(nj0Var2, rh3Var);
            bs9Var.l(false);
            if (z) {
                nj0 nj0Var3 = bs9Var.a;
                nj0Var2.getClass();
                nj0Var2.d(17, nj0Var3);
            }
        }
        bs9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(yd4 yd4Var) {
        this.c0.a(1);
        int i = yd4Var.c;
        c3b c3bVar = yd4Var.b;
        ArrayList arrayList = yd4Var.a;
        if (i != -1) {
            this.p0 = new ce4(new nx8(arrayList, c3bVar), yd4Var.c, yd4Var.d);
        }
        kd7 kd7Var = this.L;
        ArrayList arrayList2 = kd7Var.c;
        kd7Var.f(0, arrayList2.size());
        s(kd7Var.a(arrayList2.size(), arrayList, c3bVar), false);
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.g():void");
    }

    public final void g0(boolean z) {
        this.e0 = z;
        O();
        if (this.f0 && y()) {
            U(true);
            r(false);
        }
    }

    public final void h(d77 d77Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        bs9 bs9Var = this.a[i];
        boolean j2 = bs9Var.j();
        nj0 nj0Var = bs9Var.a;
        if (!j2) {
            if (d77Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            wx6 wx6Var = d77Var.o;
            as9 as9Var = ((as9[]) wx6Var.c)[i];
            ge4 ge4Var = ((ge4[]) wx6Var.d)[i];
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
            uaa uaaVar = d77Var.c[i];
            long j3 = d77Var.p;
            xc7 xc7Var = d77Var.g.a;
            nj0 nj0Var2 = bs9Var.c;
            if (ge4Var != null) {
                i2 = ge4Var.length();
            } else {
                i2 = 0;
            }
            cx4[] cx4VarArr = new cx4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                ge4Var.getClass();
                cx4VarArr[i3] = ge4Var.i(i3);
            }
            byte b = bs9Var.d;
            rh3 rh3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                bs9Var.f = true;
                nj0Var2.getClass();
                if (nj0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i4h.q(z6);
                nj0Var2.d = as9Var;
                nj0Var2.K = xc7Var;
                nj0Var2.n = (byte) 1;
                nj0Var2.r(z4, z2);
                nj0Var2.C(cx4VarArr, uaaVar, j, j3, xc7Var);
                nj0Var2.D(j, z4, true);
                rh3Var.f(nj0Var2);
            } else {
                bs9Var.e = true;
                if (nj0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                i4h.q(z5);
                nj0Var.d = as9Var;
                nj0Var.K = xc7Var;
                nj0Var.n = (byte) 1;
                nj0Var.r(z4, z2);
                nj0Var.C(cx4VarArr, uaaVar, j, j3, xc7Var);
                nj0Var.D(j, z4, true);
                rh3Var.f(nj0Var);
            }
            xd4 xd4Var = new xd4(this);
            nj0 d = bs9Var.d(d77Var);
            d.getClass();
            d.d(11, xd4Var);
            if (z3 && z2) {
                bs9Var.p();
            }
        }
    }

    public final void h0(jw8 jw8Var) {
        this.h.i(16);
        rh3 rh3Var = this.y;
        rh3Var.a(jw8Var);
        jw8 k = rh3Var.k();
        u(k, k.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        a1c a1cVar;
        int i2;
        d77 d77Var;
        xc7 xc7Var;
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
                    V((ce4) message.obj);
                    break;
                case 4:
                    h0((jw8) message.obj);
                    break;
                case 5:
                    this.V = (bha) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((fw2) message.obj);
                    return true;
                case 8:
                    t((c77) message.obj);
                    break;
                case 9:
                    p((c77) message.obj);
                    break;
                case 10:
                    this.d.i((e6e) message.obj);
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
                    d0(z3, (fw2) message.obj);
                    break;
                case 14:
                    X((ix8) message.obj);
                    break;
                case 15:
                    Y((ix8) message.obj);
                    break;
                case 16:
                    jw8 jw8Var = (jw8) message.obj;
                    u(jw8Var, jw8Var.a, true, false);
                    break;
                case 17:
                    f0((yd4) message.obj);
                    break;
                case 18:
                    b((yd4) message.obj, message.arg1);
                    break;
                case 19:
                    H((zd4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (c3b) message.obj);
                    break;
                case 21:
                    n0((c3b) message.obj);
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
                    U(true);
                    break;
                case 26:
                    M();
                    U(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((ed4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (fw2) pair.second);
                    break;
                case 31:
                    c20 c20Var = (c20) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    a0(c20Var, z6);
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
                    p0((zje) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    ce4 ce4Var = this.Z;
                    if (ce4Var != null) {
                        V(ce4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((bda) message.obj);
                    break;
                case 39:
                    e0((wd4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (cd4 e) {
            e = e;
            byte b = e.d;
            f77 f77Var = this.K;
            if (b == 1 && e.r == null) {
                bs9 bs9Var = this.a[e.f];
                d77 d77Var2 = f77Var.i;
                while (true) {
                    if (d77Var2 != null) {
                        if (bs9Var.i(d77Var2)) {
                            break;
                        }
                        d77Var2 = d77Var2.m;
                    } else {
                        d77Var2 = f77Var.d();
                        break;
                    }
                }
                if (d77Var2 != null) {
                    e = e.a(d77Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            a1c a1cVar2 = this.h;
            if (b2 == 1 && (xc7Var = e.r) != null && z(i5, xc7Var)) {
                this.y0 = true;
                e();
                d77 k = f77Var.k(i5);
                d77 d77Var3 = f77Var.i;
                if (d77Var3 != k) {
                    while (d77Var3 != null) {
                        d77 d77Var4 = d77Var3.m;
                        if (d77Var4 == k) {
                            break;
                        }
                        d77Var3 = d77Var4;
                    }
                }
                f77Var.s(d77Var3);
                if (this.b0.e != 4) {
                    B();
                    a1cVar2.j(2);
                }
            } else {
                cd4 cd4Var = this.u0;
                if (cd4Var != null) {
                    cd4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && f77Var.i != f77Var.f()) {
                    d77 d77Var5 = f77Var.i;
                    while (true) {
                        if (d77Var5 != null) {
                            if (d77Var5.g.a.equals(e.r)) {
                                break;
                            }
                            d77Var5 = d77Var5.m;
                        } else {
                            d77Var5 = f77Var.d();
                            break;
                        }
                    }
                    while (true) {
                        d77Var = f77Var.i;
                        if (d77Var == d77Var5) {
                            break;
                        }
                        f77Var.a();
                    }
                    i4h.k(d77Var);
                    D(message.what);
                    e77 e77Var = d77Var.g;
                    xc7 xc7Var2 = e77Var.a;
                    long j = e77Var.b;
                    a1cVar = a1cVar2;
                    this.b0 = v(xc7Var2, j, e77Var.d, j, true, 0);
                } else {
                    a1cVar = a1cVar2;
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rmf.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    z0c c = a1cVar.c(25, e);
                    Handler handler = a1cVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rmf.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (ck0 e2) {
            q(e2, 1002);
        } catch (hc3 e3) {
            q(e3, e3.a);
        } catch (IOException e4) {
            q(e4, 2000);
        } catch (RuntimeException e5) {
            cd4 cd4Var2 = new cd4(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            rmf.e("ExoPlayerImplInternal", "Playback error", cd4Var2);
            v0(true, false);
            this.b0 = this.b0.f(cd4Var2);
        } catch (we8 e6) {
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
                q(e6, i3);
            }
            i3 = i;
            q(e6, i3);
        } catch (yx3 e7) {
            q(e7, e7.a);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        bs9[] bs9VarArr;
        de4 de4Var;
        long j2;
        i4h.q(!y());
        d77 d = this.K.d();
        wx6 wx6Var = d.o;
        int i = 0;
        while (true) {
            bs9VarArr = this.a;
            if (i >= bs9VarArr.length) {
                break;
            }
            if (!wx6Var.r(i)) {
                bs9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < bs9VarArr.length) {
            if (wx6Var.r(i2) && !bs9VarArr[i2].i(d)) {
                de4Var = this;
                j2 = j;
                de4Var.h(d, i2, zArr[i2], j2);
            } else {
                de4Var = this;
                j2 = j;
            }
            i2++;
            this = de4Var;
            j = j2;
        }
    }

    public final void i0(ed4 ed4Var) {
        this.w0 = ed4Var;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.getClass();
        ed4Var.getClass();
        if (!f77Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < f77Var.q.size(); i++) {
                ((d77) f77Var.q.get(i)).i();
            }
            f77Var.q = arrayList;
            f77Var.m = null;
            f77Var.p();
        }
    }

    public final long j(awd awdVar, Object obj, long j) {
        xvd xvdVar = this.w;
        int i = awdVar.g(obj, xvdVar).c;
        zvd zvdVar = this.s;
        awdVar.n(i, zvdVar);
        if (zvdVar.e == -9223372036854775807L || !zvdVar.a() || !zvdVar.h) {
            return -9223372036854775807L;
        }
        return ghe.X(ghe.G(zvdVar.f) - zvdVar.e) - (j + xvdVar.e);
    }

    public final void j0(int i) {
        this.j0 = i;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.g = i;
        int w = f77Var.w(awdVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final Pair k(awd awdVar) {
        long j = 0;
        if (awdVar.p()) {
            return Pair.create(iw8.u, 0L);
        }
        int a = awdVar.a(this.k0);
        Pair i = awdVar.i(this.s, this.w, a, -9223372036854775807L);
        xc7 u = this.K.u(this.b0, awdVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            xvd xvdVar = this.w;
            awdVar.g(obj, xvdVar);
            if (u.c == xvdVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            ce4 ce4Var = this.Z;
            a1c a1cVar = this.h;
            if (ce4Var != null && this.Y && !a1cVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new f53(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            a1cVar.i(37);
            ce4 ce4Var2 = this.Z;
            if (ce4Var2 != null) {
                V(ce4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(d77 d77Var, int i) {
        if (d77Var == null) {
            return 0L;
        }
        if (d77Var.e) {
            bs9[] bs9VarArr = this.a;
            if (bs9VarArr[i].i(d77Var)) {
                nj0 d = bs9VarArr[i].d(d77Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return d77Var.p;
    }

    public final void l0(bda bdaVar) {
        this.W = bdaVar;
        c();
    }

    public final long m(long j) {
        d77 d77Var = this.K.l;
        if (d77Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - d77Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        awd awdVar = this.b0.a;
        f77 f77Var = this.K;
        f77Var.h = z;
        int w = f77Var.w(awdVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        r(false);
    }

    public final void n(int i) {
        iw8 iw8Var = this.b0;
        A0(i, iw8Var.n, iw8Var.m, iw8Var.l);
    }

    public final void n0(c3b c3bVar) {
        this.c0.a(1);
        kd7 kd7Var = this.L;
        int size = kd7Var.c.size();
        if (c3bVar.c() != size) {
            c3bVar = c3bVar.a().b(0, size);
        }
        kd7Var.k = c3bVar;
        s(kd7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        iw8 iw8Var = this.b0;
        if (iw8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && iw8Var.p) {
                iw8Var = iw8Var.i(false);
                this.b0 = iw8Var;
            }
            this.b0 = iw8Var.h(i);
        }
    }

    public final void p(c77 c77Var) {
        f77 f77Var = this.K;
        d77 d77Var = f77Var.l;
        if (d77Var != null && d77Var.a == c77Var) {
            f77Var.r(this.q0);
            B();
            return;
        }
        d77 d77Var2 = f77Var.m;
        if (d77Var2 != null && d77Var2.a == c77Var) {
            C();
        }
    }

    public final void p0(zje zjeVar) {
        bs9[] bs9VarArr;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            byte b = nj0Var.b;
            if (b == 2 || b == 4) {
                nj0Var.d(7, zjeVar);
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(7, zjeVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        cd4 cd4Var = new cd4(0, iOException, i);
        d77 d77Var = this.K.i;
        if (d77Var != null) {
            cd4Var = cd4Var.a(d77Var.g.a);
        }
        rmf.e("ExoPlayerImplInternal", "Playback error", cd4Var);
        v0(false, false);
        this.b0 = this.b0.f(cd4Var);
    }

    public final void q0(Object obj, fw2 fw2Var) {
        bs9[] bs9VarArr;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 2) {
                byte b = bs9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    nj0Var.d(1, obj);
                } else {
                    nj0 nj0Var2 = bs9Var.c;
                    nj0Var2.getClass();
                    nj0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (fw2Var != null) {
            fw2Var.e();
        }
    }

    public final void r(boolean z) {
        xc7 xc7Var;
        long d;
        d77 d77Var = this.K.l;
        if (d77Var == null) {
            xc7Var = this.b0.b;
        } else {
            xc7Var = d77Var.g.a;
        }
        boolean equals = this.b0.k.equals(xc7Var);
        if (!equals) {
            this.b0 = this.b0.c(xc7Var);
        }
        iw8 iw8Var = this.b0;
        if (d77Var == null) {
            d = iw8Var.s;
        } else {
            d = d77Var.d();
        }
        iw8Var.q = d;
        iw8 iw8Var2 = this.b0;
        iw8Var2.r = m(iw8Var2.q);
        if ((!equals || z) && d77Var != null && d77Var.e) {
            y0(d77Var.g.a, d77Var.o);
        }
    }

    public final void r0(float f) {
        bs9[] bs9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.a;
            if (nj0Var.b == 1) {
                nj0Var.d(2, Float.valueOf(f2));
                nj0 nj0Var2 = bs9Var.c;
                if (nj0Var2 != null) {
                    nj0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(defpackage.awd r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.s(awd, boolean):void");
    }

    public final boolean s0() {
        iw8 iw8Var = this.b0;
        if (iw8Var.l && iw8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(c77 c77Var) {
        d77 d77Var;
        de4 de4Var;
        f77 f77Var = this.K;
        d77 d77Var2 = f77Var.l;
        rh3 rh3Var = this.y;
        if (d77Var2 != null && d77Var2.a == c77Var) {
            d77Var2.getClass();
            if (!d77Var2.e) {
                float f = rh3Var.k().a;
                iw8 iw8Var = this.b0;
                d77Var2.f(f, iw8Var.a, iw8Var.l);
            }
            y0(d77Var2.g.a, d77Var2.o);
            if (d77Var2 == f77Var.i) {
                P(d77Var2.g.b, true);
                i4h.q(!y());
                i(f77Var.d().e(), new boolean[this.a.length]);
                Z(d77Var2);
                iw8 iw8Var2 = this.b0;
                xc7 xc7Var = iw8Var2.b;
                long j = d77Var2.g.b;
                de4Var = this;
                de4Var.b0 = v(xc7Var, j, iw8Var2.c, j, false, 5);
            } else {
                de4Var = this;
            }
            de4Var.B();
            return;
        }
        int i = 0;
        while (true) {
            if (i < f77Var.q.size()) {
                d77Var = (d77) f77Var.q.get(i);
                if (d77Var.a == c77Var) {
                    break;
                }
                i++;
            } else {
                d77Var = null;
                break;
            }
        }
        if (d77Var != null) {
            i4h.q(!d77Var.e);
            float f2 = rh3Var.k().a;
            iw8 iw8Var3 = this.b0;
            d77Var.f(f2, iw8Var3.a, iw8Var3.l);
            d77 d77Var3 = f77Var.m;
            if (d77Var3 != null && d77Var3.a == c77Var) {
                C();
            }
        }
    }

    public final boolean t0(awd awdVar, xc7 xc7Var) {
        if (!xc7Var.c() && !awdVar.p()) {
            int i = awdVar.g(xc7Var.a, this.w).c;
            zvd zvdVar = this.s;
            awdVar.n(i, zvdVar);
            if (zvdVar.a() && zvdVar.h && zvdVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(jw8 jw8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(jw8Var);
        }
        float f2 = jw8Var.a;
        d77 d77Var = this.K.i;
        while (true) {
            i = 0;
            if (d77Var == null) {
                break;
            }
            ge4[] ge4VarArr = (ge4[]) d77Var.o.d;
            int length = ge4VarArr.length;
            while (i < length) {
                ge4 ge4Var = ge4VarArr[i];
                if (ge4Var != null) {
                    ge4Var.q(f2);
                }
                i++;
            }
            d77Var = d77Var.m;
        }
        bs9[] bs9VarArr = this.a;
        int length2 = bs9VarArr.length;
        while (i < length2) {
            bs9 bs9Var = bs9VarArr[i];
            float f3 = jw8Var.a;
            bs9Var.a.E(f, f3);
            nj0 nj0Var = bs9Var.c;
            if (nj0Var != null) {
                nj0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void u0() {
        d77 d77Var = this.K.i;
        if (d77Var != null) {
            wx6 wx6Var = d77Var.o;
            int i = 0;
            while (true) {
                bs9[] bs9VarArr = this.a;
                if (i < bs9VarArr.length) {
                    if (wx6Var.r(i)) {
                        bs9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final iw8 v(xc7 xc7Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        tq9 tq9Var;
        d77 d77Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && xc7Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        O();
        iw8 iw8Var = this.b0;
        w5e w5eVar = iw8Var.h;
        wx6 wx6Var = iw8Var.i;
        List list = iw8Var.j;
        if (this.L.l) {
            d77 d77Var2 = this.K.i;
            if (d77Var2 == null) {
                w5eVar = w5e.d;
                wx6Var = this.e;
            } else {
                w5eVar = d77Var2.n;
                wx6Var = d77Var2.o;
            }
            ge4[] ge4VarArr = (ge4[]) wx6Var.d;
            ?? m06Var = new m06(4);
            boolean z6 = false;
            for (ge4 ge4Var : ge4VarArr) {
                if (ge4Var != null) {
                    mt7 mt7Var = ge4Var.i(0).m;
                    if (mt7Var == null) {
                        m06Var.c(new mt7(new kt7[0]));
                    } else {
                        m06Var.c(mt7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                tq9Var = m06Var.g();
            } else {
                vv4 vv4Var = t06.b;
                tq9Var = tq9.e;
            }
            list = tq9Var;
            if (d77Var2 != null) {
                e77 e77Var = d77Var2.g;
                if (e77Var.d != j2) {
                    d77Var2.g = e77Var.a(j2);
                }
            }
            bs9[] bs9VarArr = this.a;
            if (!y() && (d77Var = this.K.i) != null) {
                wx6 wx6Var2 = d77Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < bs9VarArr.length) {
                        if (wx6Var2.r(i2)) {
                            if (bs9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((as9[]) wx6Var2.c)[i2].a != 0) {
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
        } else if (!xc7Var.equals(iw8Var.b)) {
            w5eVar = w5e.d;
            wx6Var = this.e;
            vv4 vv4Var2 = t06.b;
            list = tq9.e;
        }
        wx6 wx6Var3 = wx6Var;
        List list2 = list;
        w5e w5eVar2 = w5eVar;
        if (z) {
            ae4 ae4Var = this.c0;
            if (ae4Var.d && ae4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i4h.f(z3);
            } else {
                ae4Var.a = true;
                ae4Var.d = true;
                ae4Var.e = i;
            }
        }
        iw8 iw8Var2 = this.b0;
        return iw8Var2.d(xc7Var, j, j2, j3, m(iw8Var2.q), w5eVar2, wx6Var3, list2);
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
        qh3 qh3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qh3Var.p;
        ex8 ex8Var = this.O;
        ph3 ph3Var = (ph3) concurrentHashMap.get(ex8Var);
        if (ph3Var != null) {
            int i = ph3Var.a - 1;
            ph3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ex8Var);
                qh3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    @Override
    public final void w(c77 c77Var) {
        this.h.c(8, c77Var).b();
    }

    public final void w0() {
        bs9[] bs9VarArr;
        rh3 rh3Var = this.y;
        rh3Var.b = false;
        ej2 ej2Var = (ej2) rh3Var.c;
        if (ej2Var.c) {
            ej2Var.b(ej2Var.o());
            ej2Var.c = false;
        }
        for (bs9 bs9Var : this.a) {
            nj0 nj0Var = bs9Var.c;
            nj0 nj0Var2 = bs9Var.a;
            if (bs9.k(nj0Var2)) {
                bs9.b(nj0Var2);
            }
            if (nj0Var != null && nj0Var.n != 0) {
                bs9.b(nj0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        d77 d77Var = this.K.l;
        if (!this.i0 && (d77Var == null || !d77Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        iw8 iw8Var = this.b0;
        if (z != iw8Var.g) {
            this.b0 = iw8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            f77 f77Var = this.K;
            if (f77Var.i != f77Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.xc7 r9, defpackage.wx6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de4.y0(xc7, wx6):void");
    }

    public final boolean z(int i, xc7 xc7Var) {
        f77 f77Var = this.K;
        d77 d77Var = f77Var.k[i];
        if (d77Var != null && d77Var.g.a.equals(xc7Var)) {
            return this.a[i].h(f77Var.k[i]);
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        kd7 kd7Var = this.L;
        kd7Var.getClass();
        ArrayList arrayList = kd7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        i4h.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((jd7) arrayList.get(i3)).a.t((l67) list.get(i3 - i));
        }
        s(kd7Var.b(), false);
    }
}
