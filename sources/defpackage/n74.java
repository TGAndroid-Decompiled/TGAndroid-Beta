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
public final class n74 implements Handler.Callback, dw6, ric {
    public static final long x0 = egc.i0(10000);
    public final ArrayList E;
    public final skb F;
    public final u64 G;
    public final hw6 H;
    public final n27 I;
    public final oc3 J;
    public final short K;
    public final sj8 L;
    public final boolean M;
    public final qa3 N;
    public final ukb O;
    public final boolean P;
    public final c00 Q;
    public boolean R;
    public s2a S;
    public wy9 T;
    public boolean U;
    public boolean V;
    public m74 W;
    public int X;
    public xi8 Y;
    public k74 Z;
    public final ge9[] a;
    public boolean a0;
    public final vg0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final xd3 d;
    public boolean d0;
    public final b6c e;
    public long e0;
    public final qc3 f;
    public boolean f0;
    public int g0;
    public final ukb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public m74 m0;
    public final npf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public p64 r0;
    public final wvb s;
    public long s0;
    public r64 t0;
    public long u0;
    public boolean v0;
    public final uvb w;
    public float w0;
    public final long x;
    public final rc3 y;

    public n74(Context context, vg0[] vg0VarArr, vg0[] vg0VarArr2, xd3 xd3Var, b6c b6cVar, qc3 qc3Var, xa3 xa3Var, int i, boolean z, qa3 qa3Var, s2a s2aVar, oc3 oc3Var, long j, boolean z2, Looper looper, skb skbVar, u64 u64Var, sj8 sj8Var, final ric ricVar, boolean z3) {
        r64 r64Var = r64.a;
        this.u0 = -9223372036854775807L;
        this.G = u64Var;
        this.d = xd3Var;
        this.e = b6cVar;
        this.f = qc3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = s2aVar;
        this.J = oc3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = skbVar;
        this.L = sj8Var;
        this.t0 = r64Var;
        this.N = qa3Var;
        this.w0 = 1.0f;
        this.T = wy9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = qc3Var.m;
        tvb tvbVar = xvb.a;
        xi8 k = xi8.k(b6cVar);
        this.Y = k;
        this.Z = new k74(k);
        this.b = new vg0[vg0VarArr.length];
        this.c = new boolean[vg0VarArr.length];
        xd3Var.getClass();
        this.a = new ge9[vg0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vg0VarArr.length; i2++) {
            vg0 vg0Var = vg0VarArr[i2];
            vg0Var.e = i2;
            vg0Var.f = sj8Var;
            vg0Var.h = skbVar;
            this.b[i2] = vg0Var;
            vg0 vg0Var2 = this.b[i2];
            synchronized (vg0Var2.a) {
                vg0Var2.J = xd3Var;
            }
            vg0 vg0Var3 = vg0VarArr2[i2];
            if (vg0Var3 != null) {
                vg0Var3.e = i2;
                vg0Var3.f = sj8Var;
                vg0Var3.h = skbVar;
                z4 = true;
            }
            this.a[i2] = new ge9(vg0VarArr[i2], vg0Var3, i2);
        }
        this.P = z4;
        this.y = new rc3(this, skbVar);
        this.E = new ArrayList();
        this.s = new wvb();
        this.w = new uvb();
        u0f.p(xd3Var.a == null);
        xd3Var.a = this;
        xd3Var.b = xa3Var;
        xd3Var.g = xd3Var.f;
        this.q0 = true;
        ukb a = skbVar.a(looper, null);
        this.O = a;
        this.H = new hw6(qa3Var, a, new yu3(this, (byte) 14), vg0VarArr.length);
        this.I = new n27(this, qa3Var, a, sj8Var, xa3Var);
        npf npfVar = new npf((byte) 2);
        this.n = npfVar;
        Looper p = npfVar.p();
        this.r = p;
        ukb a2 = skbVar.a(p, this);
        this.h = a2;
        this.Q = new c00(context, p, this);
        a2.c(35, new ric() {
            @Override
            public final void b(long j2, long j3, np4 np4Var, MediaFormat mediaFormat) {
                ricVar.b(j2, j3, np4Var, mediaFormat);
                n74.this.b(j2, j3, np4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new g74(this)).b();
    }

    public static Pair S(xvb xvbVar, m74 m74Var, boolean z, int i, boolean z2, wvb wvbVar, uvb uvbVar) {
        xvb xvbVar2;
        int T;
        xvb xvbVar3 = m74Var.a;
        if (!xvbVar.p()) {
            if (xvbVar3.p()) {
                xvbVar2 = xvbVar;
            } else {
                xvbVar2 = xvbVar3;
            }
            try {
                Pair i2 = xvbVar2.i(wvbVar, uvbVar, m74Var.b, m74Var.c);
                if (!xvbVar.equals(xvbVar2)) {
                    if (xvbVar.b(i2.first) != -1) {
                        if (xvbVar2.g(i2.first, uvbVar).f && xvbVar2.m(uvbVar.c, wvbVar, 0L).m == xvbVar2.b(i2.first)) {
                            return xvbVar.i(wvbVar, uvbVar, xvbVar.g(i2.first, uvbVar).c, m74Var.c);
                        }
                    } else if (z && (T = T(wvbVar, uvbVar, i, z2, i2.first, xvbVar2, xvbVar)) != -1) {
                        return xvbVar.i(wvbVar, uvbVar, T, -9223372036854775807L);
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

    public static int T(wvb wvbVar, uvb uvbVar, int i, boolean z, Object obj, xvb xvbVar, xvb xvbVar2) {
        wvb wvbVar2 = wvbVar;
        xvb xvbVar3 = xvbVar;
        Object obj2 = xvbVar3.m(xvbVar3.g(obj, uvbVar).c, wvbVar, 0L).a;
        for (int i2 = 0; i2 < xvbVar2.o(); i2++) {
            if (xvbVar2.m(i2, wvbVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = xvbVar3.b(obj);
        int h = xvbVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            xvb xvbVar4 = xvbVar3;
            int d = xvbVar4.d(b, uvbVar, wvbVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = xvbVar2.b(xvbVar4.l(d));
            i4++;
            xvbVar3 = xvbVar4;
            b = d;
            wvbVar2 = wvbVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return xvbVar2.f(i3, uvbVar, false).c;
    }

    public static boolean y(fw6 fw6Var) {
        rw9[] rw9VarArr;
        long f;
        if (fw6Var != null) {
            try {
                rn6 rn6Var = fw6Var.a;
                if (!fw6Var.e) {
                    rn6Var.k();
                } else {
                    for (rw9 rw9Var : fw6Var.c) {
                        if (rw9Var != null) {
                            rw9Var.g();
                        }
                    }
                }
                if (!fw6Var.e) {
                    f = 0;
                } else {
                    f = rn6Var.f();
                }
                if (f != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, a27 a27Var) {
        hw6 hw6Var = this.H;
        fw6 fw6Var = hw6Var.k[i];
        if (fw6Var != null && fw6Var.g.a.equals(a27Var)) {
            return this.a[i].h(hw6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        p74[] p74VarArr;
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
        xi8 xi8Var = this.Y;
        if (xi8Var.l != z2 || xi8Var.n != i2 || xi8Var.m != i3) {
            this.Y = xi8Var.e(i3, i2, z2);
            D0(false, false);
            hw6 hw6Var = this.H;
            for (fw6 fw6Var = hw6Var.i; fw6Var != null; fw6Var = fw6Var.m) {
                for (p74 p74Var : (p74[]) fw6Var.o.d) {
                    if (p74Var != null) {
                        p74Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                xi8 xi8Var2 = this.Y;
                if (xi8Var2.p) {
                    this.Y = xi8Var2.i(false);
                }
                hw6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            ukb ukbVar = this.h;
            if (i4 == 3) {
                rc3 rc3Var = this.y;
                rc3Var.b = true;
                ((jf2) rc3Var.c).b();
                u0();
                ukbVar.h(2);
            } else if (i4 == 2) {
                ukbVar.h(2);
            }
        }
    }

    public final boolean B() {
        fw6 fw6Var = this.H.i;
        long j = fw6Var.g.e;
        if (fw6Var.e) {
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
        fw6 fw6Var = this.H.i;
        if (fw6Var != null) {
            if (fw6Var.e) {
                j = fw6Var.a.o();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!fw6Var.g()) {
                    this.H.s(fw6Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    xi8 xi8Var = this.Y;
                    this.Y = x(xi8Var.b, j, xi8Var.c, j, true, 5);
                }
            } else {
                rc3 rc3Var = this.y;
                boolean z = z();
                jf2 jf2Var = (jf2) rc3Var.c;
                vg0 vg0Var = (vg0) rc3Var.e;
                if (vg0Var != null && !vg0Var.n() && ((!z || ((vg0) rc3Var.e).n == 2) && (((vg0) rc3Var.e).o() || (!z && !((vg0) rc3Var.e).m())))) {
                    oo6 oo6Var = (oo6) rc3Var.f;
                    oo6Var.getClass();
                    long g = oo6Var.g();
                    if (rc3Var.a) {
                        if (g < jf2Var.g()) {
                            if (jf2Var.c) {
                                jf2Var.a(jf2Var.g());
                                jf2Var.c = false;
                            }
                        } else {
                            rc3Var.a = false;
                            if (rc3Var.b) {
                                jf2Var.b();
                            }
                        }
                    }
                    jf2Var.a(g);
                    yi8 f2 = oo6Var.f();
                    if (!f2.equals((yi8) jf2Var.e)) {
                        jf2Var.c(f2);
                        ((n74) rc3Var.d).h.c(16, f2).b();
                    }
                } else {
                    rc3Var.a = true;
                    if (rc3Var.b) {
                        jf2Var.b();
                    }
                }
                long g2 = rc3Var.g();
                this.n0 = g2;
                long j5 = g2 - fw6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    xi8 xi8Var2 = this.Y;
                    xi8Var2.a.b(xi8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        fhc.d();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        fhc.d();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    xi8 xi8Var3 = this.Y;
                    this.Y = x(xi8Var3.b, j5, xi8Var3.c, j5, z2, 6);
                } else {
                    xi8 xi8Var4 = this.Y;
                    xi8Var4.s = j5;
                    xi8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            xi8 xi8Var5 = this.Y;
            xi8Var5.r = o(xi8Var5.q);
            xi8 xi8Var6 = this.Y;
            if (xi8Var6.l && xi8Var6.e == 3 && t0(xi8Var6.a, xi8Var6.b)) {
                xi8 xi8Var7 = this.Y;
                float f3 = 1.0f;
                if (xi8Var7.o.a == 1.0f) {
                    oc3 oc3Var = this.J;
                    long l = l(xi8Var7.a, xi8Var7.b.a, xi8Var7.s);
                    long j7 = this.Y.r;
                    if (oc3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
                        if (oc3Var.m == -9223372036854775807L) {
                            oc3Var.m = j8;
                            oc3Var.n = 0L;
                        } else {
                            oc3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            oc3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) oc3Var.n) * 0.999f);
                        }
                        if (oc3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - oc3Var.l < 1000) {
                                f3 = oc3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        oc3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (oc3Var.n * 3) + oc3Var.m;
                        if (oc3Var.h > j9) {
                            float T = (float) egc.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, oc3Var.e, oc3Var.h - (((oc3Var.k - 1.0f) * T) + ((oc3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            oc3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = egc.j(l - (Math.max(0.0f, oc3Var.k - 1.0f) / 1.0E-7f), oc3Var.h, j9);
                            oc3Var.h = j4;
                            long j11 = oc3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                oc3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = l - j4;
                        if (Math.abs(j12) < oc3Var.a) {
                            oc3Var.k = 1.0f;
                        } else {
                            f3 = egc.h((f * ((float) j12)) + 1.0f, oc3Var.j, oc3Var.i);
                            oc3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        yi8 yi8Var = new yi8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(yi8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long f;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            fw6 fw6Var = this.H.l;
            if (!fw6Var.e) {
                f = 0;
            } else {
                f = fw6Var.a.f();
            }
            long o = o(f);
            fw6 fw6Var2 = this.H.i;
            if (t0(this.Y.a, fw6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            sj8 sj8Var = this.L;
            xvb xvbVar = this.Y.a;
            a27 a27Var = fw6Var.g.a;
            float f2 = this.y.f().a;
            boolean z4 = this.Y.l;
            nc6 nc6Var = new nc6(sj8Var, xvbVar, a27Var, o, f2, this.d0, j);
            c = this.f.c(nc6Var);
            fw6 fw6Var3 = this.H.i;
            if (!c && fw6Var3.e && o < 500000 && this.x > 0) {
                fw6Var3.a.m(this.Y.s);
                c = this.f.c(nc6Var);
            }
        }
        this.f0 = c;
        if (c) {
            fw6 fw6Var4 = this.H.l;
            fw6Var4.getClass();
            ed6 ed6Var = new ed6();
            ed6Var.a = this.n0 - fw6Var4.p;
            float f3 = this.y.f().a;
            if (f3 <= 0.0f && f3 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            u0f.f(z);
            ed6Var.b = f3;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            u0f.f(z2);
            ed6Var.c = j2;
            fd6 fd6Var = new fd6(ed6Var);
            if (fw6Var4.m == null) {
                z3 = true;
            }
            u0f.p(z3);
            fw6Var4.a.r(fd6Var);
        }
        x0();
    }

    public final void C0(xvb xvbVar, a27 a27Var, xvb xvbVar2, a27 a27Var2, long j, boolean z) {
        Object obj;
        yi8 yi8Var;
        boolean t0 = t0(xvbVar, a27Var);
        Object obj2 = a27Var.a;
        if (!t0) {
            if (a27Var.c()) {
                yi8Var = yi8.d;
            } else {
                yi8Var = this.Y.o;
            }
            rc3 rc3Var = this.y;
            if (!rc3Var.f().equals(yi8Var)) {
                this.h.g(16);
                rc3Var.c(yi8Var);
                w(this.Y.o, yi8Var.a, false, false);
                return;
            }
            return;
        }
        uvb uvbVar = this.w;
        int i = xvbVar.g(obj2, uvbVar).c;
        wvb wvbVar = this.s;
        xvbVar.n(i, wvbVar);
        fv6 fv6Var = wvbVar.i;
        String str = egc.a;
        oc3 oc3Var = this.J;
        oc3Var.getClass();
        oc3Var.c = egc.T(fv6Var.a);
        oc3Var.f = egc.T(fv6Var.b);
        oc3Var.g = egc.T(fv6Var.c);
        float f = fv6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        oc3Var.j = f;
        float f2 = fv6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        oc3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            oc3Var.c = -9223372036854775807L;
        }
        oc3Var.a();
        if (j != -9223372036854775807L) {
            oc3Var.d = l(xvbVar, obj2, j);
            oc3Var.a();
            return;
        }
        Object obj3 = wvbVar.a;
        if (!xvbVar2.p()) {
            obj = xvbVar2.m(xvbVar2.g(a27Var2.a, uvbVar).c, wvbVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        oc3Var.d = -9223372036854775807L;
        oc3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        hw6 hw6Var = this.H;
        hw6Var.p();
        fw6 fw6Var = hw6Var.m;
        if (fw6Var != null) {
            rn6 rn6Var = fw6Var.a;
            if ((!fw6Var.d || fw6Var.e) && !rn6Var.e()) {
                xvb xvbVar = this.Y.a;
                if (fw6Var.e) {
                    rn6Var.s();
                }
                for (pc3 pc3Var : this.f.o.values()) {
                    if (pc3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!fw6Var.d) {
                    long j = fw6Var.g.b;
                    fw6Var.d = true;
                    rn6Var.p(this, j);
                    return;
                }
                ed6 ed6Var = new ed6();
                ed6Var.a = this.n0 - fw6Var.p;
                float f = this.y.f().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                u0f.f(z);
                ed6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                u0f.f(z2);
                ed6Var.c = j2;
                fd6 fd6Var = new fd6(ed6Var);
                if (fw6Var.m != null) {
                    z3 = false;
                }
                u0f.p(z3);
                rn6Var.r(fd6Var);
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
        k74 k74Var = this.Z;
        xi8 xi8Var = this.Y;
        boolean z3 = k74Var.a;
        if (k74Var.b != xi8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        k74Var.a = z4;
        k74Var.b = xi8Var;
        if (z4) {
            if (!xi8Var.a.p()) {
                xi8 xi8Var2 = this.Y;
                if (xi8Var2.a.b(xi8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                xi8 xi8Var3 = this.Y;
                u0f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", xi8Var3.b.a, xi8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            k74 k74Var2 = this.Z;
            d74 d74Var = this.G.b;
            d74Var.j.e(new hy3(d74Var, k74Var2, (byte) 9));
            this.Z = new k74(this.Y);
        }
    }

    public final void F(int i) {
        ge9 ge9Var = this.a[i];
        try {
            fw6 fw6Var = this.H.i;
            fw6Var.getClass();
            vg0 d = ge9Var.d(fw6Var);
            d.getClass();
            rw9 rw9Var = d.r;
            rw9Var.getClass();
            rw9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = ge9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            b6c b6cVar = this.H.i.o;
            xjd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(np4.c(((p74[]) b6cVar.d)[i].n())), e);
            b6c b6cVar2 = new b6c((fe9[]) ((fe9[]) b6cVar.c).clone(), (p74[]) ((p74[]) b6cVar.d).clone(), (d6c) b6cVar.e, (sv4) b6cVar.f);
            ((fe9[]) b6cVar2.c)[i] = null;
            ((p74[]) b6cVar2.d)[i] = null;
            g(i);
            fw6 fw6Var2 = this.H.i;
            fw6Var2.a(b6cVar2, this.Y.s, false, new boolean[fw6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new e74(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(j74 j74Var) {
        boolean z;
        xvb b;
        this.Z.a(1);
        int i = j74Var.a;
        int i2 = j74Var.b;
        int i3 = j74Var.c;
        ioa ioaVar = j74Var.d;
        n27 n27Var = this.I;
        ArrayList arrayList = n27Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        n27Var.k = ioaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((m27) arrayList.get(min)).d;
            egc.S(i, i2, i3, arrayList);
            while (min <= max) {
                m27 m27Var = (m27) arrayList.get(min);
                m27Var.d = i4;
                i4 += m27Var.a.o.e.o();
                min++;
            }
            b = n27Var.b();
        } else {
            b = n27Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        qc3 qc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qc3Var.o;
        long id = Thread.currentThread().getId();
        long j = qc3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        u0f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        qc3Var.p = id;
        sj8 sj8Var = this.L;
        pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
        if (pc3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(sj8Var, obj);
        } else {
            pc3Var.a++;
        }
        pc3 pc3Var2 = (pc3) concurrentHashMap.get(sj8Var);
        pc3Var2.getClass();
        Integer num = (Integer) qc3Var.n.get(sj8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        pc3Var2.c = i;
        pc3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        xi8 xi8Var = this.Y;
        boolean z2 = xi8Var.l;
        A0(this.Q.c(xi8Var.e, z2), xi8Var.n, xi8Var.m, z2);
        n27 n27Var = this.I;
        ArrayList arrayList = n27Var.c;
        u0f.p(!n27Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m27 m27Var = (m27) arrayList.get(i3);
            n27Var.e(m27Var);
            n27Var.h.add(m27Var);
        }
        n27Var.l = true;
        this.h.h(2);
    }

    public final void K(yr2 yr2Var) {
        hsa hsaVar;
        try {
            O(true, false, true, false);
            L();
            qc3 qc3Var = this.f;
            sj8 sj8Var = this.L;
            ConcurrentHashMap concurrentHashMap = qc3Var.o;
            pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
            if (pc3Var != null) {
                int i = pc3Var.a - 1;
                pc3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(sj8Var);
                    qc3Var.d();
                }
            }
            if (qc3Var.o.isEmpty()) {
                qc3Var.p = -1L;
            }
            c00 c00Var = this.Q;
            c00Var.c = null;
            c00Var.a();
            c00Var.b(0);
            xd3 xd3Var = this.d;
            if (xd3Var.h != null) {
                u0f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(xd3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (hsaVar = xd3Var.i) != null) {
                hsaVar.e();
                xd3Var.i = null;
            }
            xd3Var.a = null;
            xd3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            yr2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            vg0 vg0Var = this.b[i];
            synchronized (vg0Var.a) {
                vg0Var.J = null;
            }
            ge9 ge9Var = this.a[i];
            vg0 vg0Var2 = ge9Var.a;
            boolean z2 = true;
            if (vg0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            vg0Var2.t();
            ge9Var.e = false;
            vg0 vg0Var3 = ge9Var.c;
            if (vg0Var3 != null) {
                if (vg0Var3.n != 0) {
                    z2 = false;
                }
                u0f.p(z2);
                vg0Var3.t();
                ge9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, ioa ioaVar) {
        boolean z = true;
        this.Z.a(1);
        n27 n27Var = this.I;
        n27Var.getClass();
        if (i < 0 || i > i2 || i2 > n27Var.c.size()) {
            z = false;
        }
        u0f.f(z);
        n27Var.k = ioaVar;
        n27Var.f(i, i2);
        u(n27Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        fw6 fw6Var = this.H.i;
        if (fw6Var != null && fw6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        hw6 hw6Var;
        long j2;
        ge9[] ge9VarArr;
        p74[] p74VarArr;
        fw6 fw6Var = this.H.i;
        if (fw6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = fw6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((jf2) this.y.c).a(j3);
        for (ge9 ge9Var : this.a) {
            long j4 = this.n0;
            vg0 d = ge9Var.d(fw6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (fw6 fw6Var2 = hw6Var.i; fw6Var2 != null; fw6Var2 = fw6Var2.m) {
            for (p74 p74Var : (p74[]) fw6Var2.o.d) {
                if (p74Var != null) {
                    p74Var.s();
                }
            }
        }
    }

    public final void R(xvb xvbVar, xvb xvbVar2) {
        if (xvbVar.p() && xvbVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ls2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ge9[] ge9VarArr;
        fw6 fw6Var;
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
        for (ge9 ge9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            vg0 vg0Var = ge9Var.c;
            vg0 vg0Var2 = ge9Var.a;
            if (ge9.k(vg0Var2)) {
                j2 = vg0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (vg0Var != null && vg0Var.n != 0) {
                j2 = Math.min(j2, vg0Var.j(j5, j6));
            }
            j3 = Math.min(j3, egc.i0(j2));
        }
        if (this.Y.m()) {
            fw6 fw6Var2 = this.H.i;
            if (fw6Var2 != null) {
                fw6Var = fw6Var2.m;
            } else {
                fw6Var = null;
            }
            if (fw6Var != null) {
                if ((((float) egc.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) fw6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        a27 a27Var = this.H.i.g.a;
        long X = X(a27Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            xi8 xi8Var = this.Y;
            this.Y = x(a27Var, X, xi8Var.c, xi8Var.d, z, 5);
        }
    }

    public final void W(defpackage.m74 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.W(m74):void");
    }

    public final long X(a27 a27Var, long j, boolean z, boolean z2) {
        hw6 hw6Var;
        ge9[] ge9VarArr;
        boolean z3;
        ge9[] ge9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        fw6 fw6Var = this.H.i;
        fw6 fw6Var2 = fw6Var;
        while (fw6Var2 != null && !a27Var.equals(fw6Var2.g.a)) {
            fw6Var2 = fw6Var2.m;
        }
        if (z || fw6Var != fw6Var2 || (fw6Var2 != null && fw6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.u0 = -9223372036854775807L;
            if (fw6Var2 != null) {
                while (true) {
                    hw6Var = this.H;
                    if (hw6Var.i == fw6Var2) {
                        break;
                    }
                    hw6Var.a();
                }
                hw6Var.s(fw6Var2);
                fw6Var2.p = 1000000000000L;
                u0f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(fw6Var2);
            }
        }
        f();
        if (this.U) {
            for (ge9 ge9Var : this.a) {
                if (ge9Var.j() && ((b = ge9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        hw6 hw6Var2 = this.H;
        if (fw6Var2 != null) {
            hw6Var2.s(fw6Var2);
            if (!fw6Var2.e) {
                fw6Var2.g = fw6Var2.g.b(j, -9223372036854775807L);
            } else if (fw6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && fw6Var2.g.a.equals(this.Y.b)) {
                        long j2 = fw6Var2.p + j;
                        boolean z5 = true;
                        for (ge9 ge9Var2 : this.a) {
                            if (ge9Var2.j()) {
                                vg0 d = ge9Var2.d(fw6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            rn6 rn6Var = fw6Var2.a;
                            long j3 = this.Y.s;
                            s2a s2aVar = s2a.e;
                            if (rn6Var.i(j3, s2aVar) == fw6Var2.a.i(j, s2aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = fw6Var2.a.l(j);
                fw6Var2.a.m(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            hw6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(wj8 wj8Var) {
        wj8Var.getClass();
        ukb ukbVar = this.h;
        if (wj8Var.e == this.r) {
            synchronized (wj8Var) {
            }
            try {
                wj8Var.a.d(wj8Var.c, wj8Var.d);
                wj8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                ukbVar.h(2);
                return;
            } catch (Throwable th) {
                wj8Var.a(true);
                throw th;
            }
        }
        ukbVar.c(15, wj8Var).b();
    }

    public final void Z(wj8 wj8Var) {
        Looper looper = wj8Var.e;
        if (!looper.getThread().isAlive()) {
            xjd.f("TAG", "Trying to send message on a dead thread.");
            wj8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new xw3(this, wj8Var));
    }

    @Override
    public final void a(ew6 ew6Var) {
        this.h.c(8, ew6Var).b();
    }

    public final void a0(fw6 fw6Var) {
        for (int i = 0; i < this.a.length; i++) {
            fw6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.nz r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.b0(nz, boolean):void");
    }

    public final void c(i74 i74Var, int i) {
        this.Z.a(1);
        n27 n27Var = this.I;
        if (i == -1) {
            i = n27Var.c.size();
        }
        u(n27Var.a(i, i74Var.a, i74Var.b), false);
    }

    public final void c0(int i) {
        ge9[] ge9VarArr;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            byte b = vg0Var.b;
            if (b == 1 || b == 2) {
                vg0Var.d(10, Integer.valueOf(i));
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        ge9[] ge9VarArr;
        wy9 wy9Var;
        for (ge9 ge9Var : this.a) {
            if (this.U) {
                wy9Var = this.T;
            } else {
                wy9Var = null;
            }
            ge9Var.a.d(18, wy9Var);
            vg0 vg0Var = ge9Var.c;
            if (vg0Var != null) {
                vg0Var.d(18, wy9Var);
            }
        }
    }

    public final void d0(boolean z, yr2 yr2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ge9 ge9Var : this.a) {
                    ge9Var.n();
                }
            }
        }
        if (yr2Var != null) {
            yr2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ge9 ge9Var : this.a) {
                if (ge9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(g74 g74Var) {
        ge9[] ge9VarArr;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 4) {
                vg0Var.d(23, g74Var);
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(23, g74Var);
                }
            }
        }
    }

    public final void f() {
        ge9[] ge9VarArr;
        boolean z;
        vg0 vg0Var;
        if (this.P && e()) {
            for (ge9 ge9Var : this.a) {
                int c = ge9Var.c();
                rc3 rc3Var = this.y;
                if (ge9Var.g()) {
                    byte b = ge9Var.d;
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
                            vg0Var = ge9Var.a;
                        } catch (RuntimeException e) {
                            xjd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vg0Var = ge9Var.c;
                        vg0Var.getClass();
                    }
                    ge9Var.a(vg0Var, rc3Var);
                    try {
                        ge9Var.l(z);
                    } catch (RuntimeException e2) {
                        xjd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ge9Var.d = b2;
                }
                this.l0 -= c - ge9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void f0(i74 i74Var) {
        this.Z.a(1);
        int i = i74Var.c;
        ioa ioaVar = i74Var.b;
        ArrayList arrayList = i74Var.a;
        if (i != -1) {
            this.m0 = new m74(new bk8(arrayList, ioaVar), i74Var.c, i74Var.d);
        }
        n27 n27Var = this.I;
        ArrayList arrayList2 = n27Var.c;
        n27Var.f(0, arrayList2.size());
        u(n27Var.a(arrayList2.size(), arrayList, ioaVar), false);
    }

    public final void g(int i) {
        ge9[] ge9VarArr = this.a;
        int c = ge9VarArr[i].c();
        ge9 ge9Var = ge9VarArr[i];
        vg0 vg0Var = ge9Var.a;
        rc3 rc3Var = this.y;
        ge9Var.a(vg0Var, rc3Var);
        vg0 vg0Var2 = ge9Var.c;
        if (vg0Var2 != null) {
            byte b = ge9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ge9Var.a(vg0Var2, rc3Var);
            ge9Var.l(false);
            if (z) {
                vg0 vg0Var3 = ge9Var.a;
                vg0Var2.getClass();
                vg0Var2.d(17, vg0Var3);
            }
        }
        ge9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    @Override
    public final void h(bca bcaVar) {
        this.h.c(9, (ew6) bcaVar).b();
    }

    public final void h0(yi8 yi8Var) {
        this.h.g(16);
        rc3 rc3Var = this.y;
        rc3Var.c(yi8Var);
        yi8 f = rc3Var.f();
        w(f, f.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        ukb ukbVar;
        int i;
        fw6 fw6Var;
        a27 a27Var;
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
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((m74) message.obj);
                    break;
                case 4:
                    h0((yi8) message.obj);
                    break;
                case 5:
                    this.S = (s2a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((yr2) message.obj);
                    return true;
                case 8:
                    v((ew6) message.obj);
                    break;
                case 9:
                    r((ew6) message.obj);
                    break;
                case 10:
                    this.d.i((a6c) message.obj);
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
                    d0(z3, (yr2) message.obj);
                    break;
                case 14:
                    Y((wj8) message.obj);
                    break;
                case 15:
                    Z((wj8) message.obj);
                    break;
                case 16:
                    yi8 yi8Var = (yi8) message.obj;
                    w(yi8Var, yi8Var.a, true, false);
                    break;
                case 17:
                    f0((i74) message.obj);
                    break;
                case 18:
                    c((i74) message.obj, message.arg1);
                    break;
                case 19:
                    I((j74) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (ioa) message.obj);
                    break;
                case 21:
                    n0((ioa) message.obj);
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
                    i0((r64) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (yr2) pair.second);
                    break;
                case 31:
                    nz nzVar = (nz) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(nzVar, z6);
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
                    p0((ric) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    m74 m74Var = this.W;
                    if (m74Var != null) {
                        W(m74Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((wy9) message.obj);
                    break;
                case 39:
                    e0((g74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (kh0 e) {
            s(e, 1002);
        } catch (l18 e2) {
            boolean z7 = e2.a;
            byte b = e2.b;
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
                s(e2, i3);
            }
            i3 = i2;
            s(e2, i3);
        } catch (w73 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (RuntimeException e5) {
            p64 p64Var = new p64(2, e5, ((e5 instanceof IllegalStateException) || (e5 instanceof IllegalArgumentException)) ? 1004 : 1004);
            xjd.d("ExoPlayerImplInternal", "Playback error", p64Var);
            v0(true, false);
            this.Y = this.Y.f(p64Var);
        } catch (p64 e6) {
            e = e6;
            byte b2 = e.d;
            hw6 hw6Var = this.H;
            if (b2 == 1 && e.r == null) {
                ge9 ge9Var = this.a[e.f];
                fw6 fw6Var2 = hw6Var.i;
                while (true) {
                    if (fw6Var2 != null) {
                        if (ge9Var.i(fw6Var2)) {
                            break;
                        }
                        fw6Var2 = fw6Var2.m;
                    } else {
                        fw6Var2 = hw6Var.d();
                        break;
                    }
                }
                if (fw6Var2 != null) {
                    e = e.a(fw6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            ukb ukbVar2 = this.h;
            if (b3 == 1 && (a27Var = e.r) != null && A(i5, a27Var)) {
                this.v0 = true;
                f();
                fw6 k = hw6Var.k(i5);
                fw6 fw6Var3 = hw6Var.i;
                if (fw6Var3 != k) {
                    while (fw6Var3 != null) {
                        fw6 fw6Var4 = fw6Var3.m;
                        if (fw6Var4 == k) {
                            break;
                        }
                        fw6Var3 = fw6Var4;
                    }
                }
                hw6Var.s(fw6Var3);
                if (this.Y.e != 4) {
                    C();
                    ukbVar2.h(2);
                }
            } else {
                p64 p64Var2 = this.r0;
                if (p64Var2 != null) {
                    p64Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && hw6Var.i != hw6Var.f()) {
                    fw6 fw6Var5 = hw6Var.i;
                    while (true) {
                        if (fw6Var5 != null) {
                            if (fw6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            fw6Var5 = fw6Var5.m;
                        } else {
                            fw6Var5 = hw6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        fw6Var = hw6Var.i;
                        if (fw6Var == fw6Var5) {
                            break;
                        }
                        hw6Var.a();
                    }
                    u0f.k(fw6Var);
                    E(message.what);
                    gw6 gw6Var = fw6Var.g;
                    a27 a27Var2 = gw6Var.a;
                    long j = gw6Var.b;
                    ukbVar = ukbVar2;
                    this.Y = x(a27Var2, j, gw6Var.d, j, true, 0);
                } else {
                    ukbVar = ukbVar2;
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    xjd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    tkb c = ukbVar.c(25, e);
                    Handler handler = ukbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    xjd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (vr3 e7) {
            s(e7, e7.a);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.i():void");
    }

    public final void i0(r64 r64Var) {
        this.t0 = r64Var;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.getClass();
        r64Var.getClass();
        if (!hw6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < hw6Var.q.size(); i++) {
                ((fw6) hw6Var.q.get(i)).i();
            }
            hw6Var.q = arrayList;
            hw6Var.m = null;
            hw6Var.p();
        }
    }

    public final void j(fw6 fw6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ge9 ge9Var = this.a[i];
        boolean j2 = ge9Var.j();
        vg0 vg0Var = ge9Var.a;
        if (!j2) {
            if (fw6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            b6c b6cVar = fw6Var.o;
            fe9 fe9Var = ((fe9[]) b6cVar.c)[i];
            p74 p74Var = ((p74[]) b6cVar.d)[i];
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
            rw9 rw9Var = fw6Var.c[i];
            long j3 = fw6Var.p;
            a27 a27Var = fw6Var.g.a;
            vg0 vg0Var2 = ge9Var.c;
            if (p74Var != null) {
                i2 = p74Var.length();
            } else {
                i2 = 0;
            }
            np4[] np4VarArr = new np4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                p74Var.getClass();
                np4VarArr[i3] = p74Var.i(i3);
            }
            byte b = ge9Var.d;
            rc3 rc3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ge9Var.f = true;
                vg0Var2.getClass();
                if (vg0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                u0f.p(z6);
                vg0Var2.d = fe9Var;
                vg0Var2.H = a27Var;
                vg0Var2.n = (byte) 1;
                vg0Var2.r(z4, z2);
                vg0Var2.C(np4VarArr, rw9Var, j, j3, a27Var);
                vg0Var2.D(j, z4, true);
                rc3Var.i(vg0Var2);
            } else {
                ge9Var.e = true;
                if (vg0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                u0f.p(z5);
                vg0Var.d = fe9Var;
                vg0Var.H = a27Var;
                vg0Var.n = (byte) 1;
                vg0Var.r(z4, z2);
                vg0Var.C(np4VarArr, rw9Var, j, j3, a27Var);
                vg0Var.D(j, z4, true);
                rc3Var.i(vg0Var);
            }
            h74 h74Var = new h74(this);
            vg0 d = ge9Var.d(fw6Var);
            d.getClass();
            d.d(11, h74Var);
            if (z3 && z2) {
                ge9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.g = i;
        int w = hw6Var.w(xvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        ge9[] ge9VarArr;
        n74 n74Var;
        long j2;
        u0f.p(!z());
        fw6 d = this.H.d();
        b6c b6cVar = d.o;
        int i = 0;
        while (true) {
            ge9VarArr = this.a;
            if (i >= ge9VarArr.length) {
                break;
            }
            if (!b6cVar.q(i)) {
                ge9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ge9VarArr.length) {
            if (b6cVar.q(i2) && !ge9VarArr[i2].i(d)) {
                n74Var = this;
                j2 = j;
                n74Var.j(d, i2, zArr[i2], j2);
            } else {
                n74Var = this;
                j2 = j;
            }
            i2++;
            this = n74Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            m74 m74Var = this.W;
            ukb ukbVar = this.h;
            if (m74Var != null && this.V && !ukbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new tl3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            ukbVar.g(37);
            m74 m74Var2 = this.W;
            if (m74Var2 != null) {
                W(m74Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(xvb xvbVar, Object obj, long j) {
        uvb uvbVar = this.w;
        int i = xvbVar.g(obj, uvbVar).c;
        wvb wvbVar = this.s;
        xvbVar.n(i, wvbVar);
        if (wvbVar.e == -9223372036854775807L || !wvbVar.a() || !wvbVar.h) {
            return -9223372036854775807L;
        }
        return egc.T(egc.E(wvbVar.f) - wvbVar.e) - (j + uvbVar.e);
    }

    public final void l0(wy9 wy9Var) {
        this.T = wy9Var;
        d();
    }

    public final Pair m(xvb xvbVar) {
        long j = 0;
        if (xvbVar.p()) {
            return Pair.create(xi8.u, 0L);
        }
        int a = xvbVar.a(this.h0);
        Pair i = xvbVar.i(this.s, this.w, a, -9223372036854775807L);
        a27 u = this.H.u(this.Y, xvbVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            uvb uvbVar = this.w;
            xvbVar.g(obj, uvbVar);
            if (u.c == uvbVar.e(u.b)) {
                ea eaVar = ea.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        xvb xvbVar = this.Y.a;
        hw6 hw6Var = this.H;
        hw6Var.h = z;
        int w = hw6Var.w(xvbVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(fw6 fw6Var, int i) {
        if (fw6Var == null) {
            return 0L;
        }
        if (fw6Var.e) {
            ge9[] ge9VarArr = this.a;
            if (ge9VarArr[i].i(fw6Var)) {
                vg0 d = ge9VarArr[i].d(fw6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return fw6Var.p;
    }

    public final void n0(ioa ioaVar) {
        this.Z.a(1);
        n27 n27Var = this.I;
        int size = n27Var.c.size();
        if (ioaVar.c() != size) {
            ioaVar = ioaVar.a().b(0, size);
        }
        n27Var.k = ioaVar;
        u(n27Var.b(), false);
    }

    public final long o(long j) {
        fw6 fw6Var = this.H.l;
        if (fw6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - fw6Var.p));
    }

    public final void o0(int i) {
        xi8 xi8Var = this.Y;
        if (xi8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && xi8Var.p) {
                xi8Var = xi8Var.i(false);
                this.Y = xi8Var;
            }
            this.Y = xi8Var.h(i);
        }
    }

    public final void p(int i) {
        xi8 xi8Var = this.Y;
        A0(i, xi8Var.n, xi8Var.m, xi8Var.l);
    }

    public final void p0(ric ricVar) {
        ge9[] ge9VarArr;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            byte b = vg0Var.b;
            if (b == 2 || b == 4) {
                vg0Var.d(7, ricVar);
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(7, ricVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, yr2 yr2Var) {
        ge9[] ge9VarArr;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 2) {
                byte b = ge9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    vg0Var.d(1, obj);
                } else {
                    vg0 vg0Var2 = ge9Var.c;
                    vg0Var2.getClass();
                    vg0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (yr2Var != null) {
            yr2Var.e();
        }
    }

    public final void r(ew6 ew6Var) {
        hw6 hw6Var = this.H;
        fw6 fw6Var = hw6Var.l;
        if (fw6Var != null && fw6Var.a == ew6Var) {
            hw6Var.r(this.n0);
            C();
            return;
        }
        fw6 fw6Var2 = hw6Var.m;
        if (fw6Var2 != null && fw6Var2.a == ew6Var) {
            D();
        }
    }

    public final void r0(float f) {
        ge9[] ge9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.a;
            if (vg0Var.b == 1) {
                vg0Var.d(2, Float.valueOf(f2));
                vg0 vg0Var2 = ge9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        p64 p64Var = new p64(0, iOException, i);
        fw6 fw6Var = this.H.i;
        if (fw6Var != null) {
            p64Var = p64Var.a(fw6Var.g.a);
        }
        xjd.d("ExoPlayerImplInternal", "Playback error", p64Var);
        v0(false, false);
        this.Y = this.Y.f(p64Var);
    }

    public final boolean s0() {
        xi8 xi8Var = this.Y;
        if (xi8Var.l && xi8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        a27 a27Var;
        long d;
        fw6 fw6Var = this.H.l;
        if (fw6Var == null) {
            a27Var = this.Y.b;
        } else {
            a27Var = fw6Var.g.a;
        }
        boolean equals = this.Y.k.equals(a27Var);
        if (!equals) {
            this.Y = this.Y.c(a27Var);
        }
        xi8 xi8Var = this.Y;
        if (fw6Var == null) {
            d = xi8Var.s;
        } else {
            d = fw6Var.d();
        }
        xi8Var.q = d;
        xi8 xi8Var2 = this.Y;
        xi8Var2.r = o(xi8Var2.q);
        if ((!equals || z) && fw6Var != null && fw6Var.e) {
            y0(fw6Var.g.a, fw6Var.o);
        }
    }

    public final boolean t0(xvb xvbVar, a27 a27Var) {
        if (!a27Var.c() && !xvbVar.p()) {
            int i = xvbVar.g(a27Var.a, this.w).c;
            wvb wvbVar = this.s;
            xvbVar.n(i, wvbVar);
            if (wvbVar.a() && wvbVar.h && wvbVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.xvb r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.u(xvb, boolean):void");
    }

    public final void u0() {
        fw6 fw6Var = this.H.i;
        if (fw6Var != null) {
            b6c b6cVar = fw6Var.o;
            int i = 0;
            while (true) {
                ge9[] ge9VarArr = this.a;
                if (i < ge9VarArr.length) {
                    if (b6cVar.q(i)) {
                        ge9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(ew6 ew6Var) {
        fw6 fw6Var;
        n74 n74Var;
        hw6 hw6Var = this.H;
        fw6 fw6Var2 = hw6Var.l;
        rc3 rc3Var = this.y;
        if (fw6Var2 != null && fw6Var2.a == ew6Var) {
            fw6Var2.getClass();
            if (!fw6Var2.e) {
                float f = rc3Var.f().a;
                xi8 xi8Var = this.Y;
                fw6Var2.f(f, xi8Var.a, xi8Var.l);
            }
            y0(fw6Var2.g.a, fw6Var2.o);
            if (fw6Var2 == hw6Var.i) {
                Q(fw6Var2.g.b, true);
                u0f.p(!z());
                k(hw6Var.d().e(), new boolean[this.a.length]);
                a0(fw6Var2);
                xi8 xi8Var2 = this.Y;
                a27 a27Var = xi8Var2.b;
                long j = fw6Var2.g.b;
                n74Var = this;
                n74Var.Y = x(a27Var, j, xi8Var2.c, j, false, 5);
            } else {
                n74Var = this;
            }
            n74Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < hw6Var.q.size()) {
                fw6Var = (fw6) hw6Var.q.get(i);
                if (fw6Var.a == ew6Var) {
                    break;
                }
                i++;
            } else {
                fw6Var = null;
                break;
            }
        }
        if (fw6Var != null) {
            u0f.p(!fw6Var.e);
            float f2 = rc3Var.f().a;
            xi8 xi8Var3 = this.Y;
            fw6Var.f(f2, xi8Var3.a, xi8Var3.l);
            fw6 fw6Var3 = hw6Var.m;
            if (fw6Var3 != null && fw6Var3.a == ew6Var) {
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
        qc3 qc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = qc3Var.o;
        sj8 sj8Var = this.L;
        pc3 pc3Var = (pc3) concurrentHashMap.get(sj8Var);
        if (pc3Var != null) {
            int i = pc3Var.a - 1;
            pc3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(sj8Var);
                qc3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(yi8 yi8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(yi8Var);
        }
        float f2 = yi8Var.a;
        fw6 fw6Var = this.H.i;
        while (true) {
            i = 0;
            if (fw6Var == null) {
                break;
            }
            p74[] p74VarArr = (p74[]) fw6Var.o.d;
            int length = p74VarArr.length;
            while (i < length) {
                p74 p74Var = p74VarArr[i];
                if (p74Var != null) {
                    p74Var.q(f2);
                }
                i++;
            }
            fw6Var = fw6Var.m;
        }
        ge9[] ge9VarArr = this.a;
        int length2 = ge9VarArr.length;
        while (i < length2) {
            ge9 ge9Var = ge9VarArr[i];
            float f3 = yi8Var.a;
            ge9Var.a.E(f, f3);
            vg0 vg0Var = ge9Var.c;
            if (vg0Var != null) {
                vg0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ge9[] ge9VarArr;
        rc3 rc3Var = this.y;
        rc3Var.b = false;
        jf2 jf2Var = (jf2) rc3Var.c;
        if (jf2Var.c) {
            jf2Var.a(jf2Var.g());
            jf2Var.c = false;
        }
        for (ge9 ge9Var : this.a) {
            vg0 vg0Var = ge9Var.c;
            vg0 vg0Var2 = ge9Var.a;
            if (ge9.k(vg0Var2)) {
                ge9.b(vg0Var2);
            }
            if (vg0Var != null && vg0Var.n != 0) {
                ge9.b(vg0Var);
            }
        }
    }

    public final xi8 x(a27 a27Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        yc9 yc9Var;
        fw6 fw6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && a27Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        xi8 xi8Var = this.Y;
        s5c s5cVar = xi8Var.h;
        b6c b6cVar = xi8Var.i;
        List list = xi8Var.j;
        if (this.I.l) {
            fw6 fw6Var2 = this.H.i;
            if (fw6Var2 == null) {
                s5cVar = s5c.d;
                b6cVar = this.e;
            } else {
                s5cVar = fw6Var2.n;
                b6cVar = fw6Var2.o;
            }
            p74[] p74VarArr = (p74[]) b6cVar.d;
            ?? kq5Var = new kq5(4);
            boolean z6 = false;
            for (p74 p74Var : p74VarArr) {
                if (p74Var != null) {
                    fi7 fi7Var = p74Var.i(0).m;
                    if (fi7Var == null) {
                        kq5Var.c(new fi7(new di7[0]));
                    } else {
                        kq5Var.c(fi7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                yc9Var = kq5Var.f();
            } else {
                qq5 qq5Var = sq5.b;
                yc9Var = yc9.e;
            }
            list = yc9Var;
            if (fw6Var2 != null) {
                gw6 gw6Var = fw6Var2.g;
                if (gw6Var.d != j2) {
                    fw6Var2.g = gw6Var.a(j2);
                }
            }
            ge9[] ge9VarArr = this.a;
            if (!z() && (fw6Var = this.H.i) != null) {
                b6c b6cVar2 = fw6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ge9VarArr.length) {
                        if (b6cVar2.q(i2)) {
                            if (ge9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((fe9[]) b6cVar2.c)[i2].a != 0) {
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
        } else if (!a27Var.equals(xi8Var.b)) {
            s5cVar = s5c.d;
            b6cVar = this.e;
            qq5 qq5Var2 = sq5.b;
            list = yc9.e;
        }
        b6c b6cVar3 = b6cVar;
        List list2 = list;
        s5c s5cVar2 = s5cVar;
        if (z) {
            k74 k74Var = this.Z;
            if (k74Var.d && k74Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u0f.f(z3);
            } else {
                k74Var.a = true;
                k74Var.d = true;
                k74Var.e = i;
            }
        }
        xi8 xi8Var2 = this.Y;
        return xi8Var2.d(a27Var, j, j2, j3, o(xi8Var2.q), s5cVar2, b6cVar3, list2);
    }

    public final void x0() {
        boolean z;
        fw6 fw6Var = this.H.l;
        if (!this.f0 && (fw6Var == null || !fw6Var.a.e())) {
            z = false;
        } else {
            z = true;
        }
        xi8 xi8Var = this.Y;
        if (z != xi8Var.g) {
            this.Y = xi8Var.b(z);
        }
    }

    public final void y0(defpackage.a27 r9, defpackage.b6c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.y0(a27, b6c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            hw6 hw6Var = this.H;
            if (hw6Var.i != hw6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        n27 n27Var = this.I;
        n27Var.getClass();
        ArrayList arrayList = n27Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        u0f.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((m27) arrayList.get(i3)).a.t((lv6) list.get(i3 - i));
        }
        u(n27Var.b(), false);
    }
}
