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
public final class l74 implements Handler.Callback, av6, jhc {
    public static final long x0 = xec.i0(10000);
    public final ArrayList E;
    public final ljb F;
    public final s64 G;
    public final ev6 H;
    public final m17 I;
    public final lc3 J;
    public final short K;
    public final ki8 L;
    public final boolean M;
    public final na3 N;
    public final njb O;
    public final boolean P;
    public final c00 Q;
    public boolean R;
    public l1a S;
    public px9 T;
    public boolean U;
    public boolean V;
    public k74 W;
    public int X;
    public ph8 Y;
    public i74 Z;
    public final zc9[] a;
    public boolean a0;
    public final vg0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final ud3 d;
    public boolean d0;
    public final u4c e;
    public long e0;
    public final nc3 f;
    public boolean f0;
    public int g0;
    public final njb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public k74 m0;
    public final vnf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public n64 r0;
    public final pub s;
    public long s0;
    public p64 t0;
    public long u0;
    public boolean v0;
    public final nub w;
    public float w0;
    public final long x;
    public final oc3 y;

    public l74(Context context, vg0[] vg0VarArr, vg0[] vg0VarArr2, ud3 ud3Var, u4c u4cVar, nc3 nc3Var, ua3 ua3Var, int i, boolean z, na3 na3Var, l1a l1aVar, lc3 lc3Var, long j, boolean z2, Looper looper, ljb ljbVar, s64 s64Var, ki8 ki8Var, final jhc jhcVar, boolean z3) {
        p64 p64Var = p64.a;
        this.u0 = -9223372036854775807L;
        this.G = s64Var;
        this.d = ud3Var;
        this.e = u4cVar;
        this.f = nc3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = l1aVar;
        this.J = lc3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = ljbVar;
        this.L = ki8Var;
        this.t0 = p64Var;
        this.N = na3Var;
        this.w0 = 1.0f;
        this.T = px9.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = nc3Var.m;
        mub mubVar = qub.a;
        ph8 k = ph8.k(u4cVar);
        this.Y = k;
        this.Z = new i74(k);
        this.b = new vg0[vg0VarArr.length];
        this.c = new boolean[vg0VarArr.length];
        ud3Var.getClass();
        this.a = new zc9[vg0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < vg0VarArr.length; i2++) {
            vg0 vg0Var = vg0VarArr[i2];
            vg0Var.e = i2;
            vg0Var.f = ki8Var;
            vg0Var.h = ljbVar;
            this.b[i2] = vg0Var;
            vg0 vg0Var2 = this.b[i2];
            synchronized (vg0Var2.a) {
                vg0Var2.J = ud3Var;
            }
            vg0 vg0Var3 = vg0VarArr2[i2];
            if (vg0Var3 != null) {
                vg0Var3.e = i2;
                vg0Var3.f = ki8Var;
                vg0Var3.h = ljbVar;
                z4 = true;
            }
            this.a[i2] = new zc9(vg0VarArr[i2], vg0Var3, i2);
        }
        this.P = z4;
        this.y = new oc3(this, ljbVar);
        this.E = new ArrayList();
        this.s = new pub();
        this.w = new nub();
        yye.p(ud3Var.a == null);
        ud3Var.a = this;
        ud3Var.b = ua3Var;
        ud3Var.g = ud3Var.f;
        this.q0 = true;
        njb a = ljbVar.a(looper, null);
        this.O = a;
        this.H = new ev6(na3Var, a, new ou3(this, (byte) 15), vg0VarArr.length);
        this.I = new m17(this, na3Var, a, ki8Var, ua3Var);
        vnf vnfVar = new vnf((byte) 2);
        this.n = vnfVar;
        Looper p = vnfVar.p();
        this.r = p;
        njb a2 = ljbVar.a(p, this);
        this.h = a2;
        this.Q = new c00(context, p, this);
        a2.c(35, new jhc() {
            @Override
            public final void b(long j2, long j3, ip4 ip4Var, MediaFormat mediaFormat) {
                jhcVar.b(j2, j3, ip4Var, mediaFormat);
                l74.this.b(j2, j3, ip4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new e74(this)).b();
    }

    public static Pair S(qub qubVar, k74 k74Var, boolean z, int i, boolean z2, pub pubVar, nub nubVar) {
        qub qubVar2;
        int T;
        qub qubVar3 = k74Var.a;
        if (!qubVar.p()) {
            if (qubVar3.p()) {
                qubVar2 = qubVar;
            } else {
                qubVar2 = qubVar3;
            }
            try {
                Pair i2 = qubVar2.i(pubVar, nubVar, k74Var.b, k74Var.c);
                if (!qubVar.equals(qubVar2)) {
                    if (qubVar.b(i2.first) != -1) {
                        if (qubVar2.g(i2.first, nubVar).f && qubVar2.m(nubVar.c, pubVar, 0L).m == qubVar2.b(i2.first)) {
                            return qubVar.i(pubVar, nubVar, qubVar.g(i2.first, nubVar).c, k74Var.c);
                        }
                    } else if (z && (T = T(pubVar, nubVar, i, z2, i2.first, qubVar2, qubVar)) != -1) {
                        return qubVar.i(pubVar, nubVar, T, -9223372036854775807L);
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

    public static int T(pub pubVar, nub nubVar, int i, boolean z, Object obj, qub qubVar, qub qubVar2) {
        pub pubVar2 = pubVar;
        qub qubVar3 = qubVar;
        Object obj2 = qubVar3.m(qubVar3.g(obj, nubVar).c, pubVar, 0L).a;
        for (int i2 = 0; i2 < qubVar2.o(); i2++) {
            if (qubVar2.m(i2, pubVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = qubVar3.b(obj);
        int h = qubVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            qub qubVar4 = qubVar3;
            int d = qubVar4.d(b, nubVar, pubVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = qubVar2.b(qubVar4.l(d));
            i4++;
            qubVar3 = qubVar4;
            b = d;
            pubVar2 = pubVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return qubVar2.f(i3, nubVar, false).c;
    }

    public static boolean y(cv6 cv6Var) {
        jv9[] jv9VarArr;
        long h;
        if (cv6Var != null) {
            try {
                om6 om6Var = cv6Var.a;
                if (!cv6Var.e) {
                    om6Var.l();
                } else {
                    for (jv9 jv9Var : cv6Var.c) {
                        if (jv9Var != null) {
                            jv9Var.g();
                        }
                    }
                }
                if (!cv6Var.e) {
                    h = 0;
                } else {
                    h = om6Var.h();
                }
                if (h != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, z07 z07Var) {
        ev6 ev6Var = this.H;
        cv6 cv6Var = ev6Var.k[i];
        if (cv6Var != null && cv6Var.g.a.equals(z07Var)) {
            return this.a[i].h(ev6Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        n74[] n74VarArr;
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
        ph8 ph8Var = this.Y;
        if (ph8Var.l != z2 || ph8Var.n != i2 || ph8Var.m != i3) {
            this.Y = ph8Var.e(i3, i2, z2);
            D0(false, false);
            ev6 ev6Var = this.H;
            for (cv6 cv6Var = ev6Var.i; cv6Var != null; cv6Var = cv6Var.m) {
                for (n74 n74Var : (n74[]) cv6Var.o.d) {
                    if (n74Var != null) {
                        n74Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                ph8 ph8Var2 = this.Y;
                if (ph8Var2.p) {
                    this.Y = ph8Var2.i(false);
                }
                ev6Var.r(this.n0);
                return;
            }
            int i4 = this.Y.e;
            njb njbVar = this.h;
            if (i4 == 3) {
                oc3 oc3Var = this.y;
                oc3Var.b = true;
                ((if2) oc3Var.c).b();
                u0();
                njbVar.h(2);
            } else if (i4 == 2) {
                njbVar.h(2);
            }
        }
    }

    public final boolean B() {
        cv6 cv6Var = this.H.i;
        long j = cv6Var.g.e;
        if (cv6Var.e) {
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
        cv6 cv6Var = this.H.i;
        if (cv6Var != null) {
            if (cv6Var.e) {
                j = cv6Var.a.p();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!cv6Var.g()) {
                    this.H.s(cv6Var);
                    g();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.Y.s) {
                    ph8 ph8Var = this.Y;
                    this.Y = x(ph8Var.b, j, ph8Var.c, j, true, 5);
                }
            } else {
                oc3 oc3Var = this.y;
                boolean z = z();
                if2 if2Var = (if2) oc3Var.c;
                vg0 vg0Var = (vg0) oc3Var.e;
                if (vg0Var != null && !vg0Var.n() && ((!z || ((vg0) oc3Var.e).n == 2) && (((vg0) oc3Var.e).o() || (!z && !((vg0) oc3Var.e).m())))) {
                    mn6 mn6Var = (mn6) oc3Var.f;
                    mn6Var.getClass();
                    long g = mn6Var.g();
                    if (oc3Var.a) {
                        if (g < if2Var.g()) {
                            if (if2Var.c) {
                                if2Var.a(if2Var.g());
                                if2Var.c = false;
                            }
                        } else {
                            oc3Var.a = false;
                            if (oc3Var.b) {
                                if2Var.b();
                            }
                        }
                    }
                    if2Var.a(g);
                    qh8 f2 = mn6Var.f();
                    if (!f2.equals((qh8) if2Var.e)) {
                        if2Var.c(f2);
                        ((l74) oc3Var.d).h.c(16, f2).b();
                    }
                } else {
                    oc3Var.a = true;
                    if (oc3Var.b) {
                        if2Var.b();
                    }
                }
                long g2 = oc3Var.g();
                this.n0 = g2;
                long j5 = g2 - cv6Var.p;
                long j6 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    ph8 ph8Var2 = this.Y;
                    ph8Var2.a.b(ph8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        wtb.o();
                        return;
                    } else if (min < this.E.size() && this.E.get(min) != null) {
                        wtb.o();
                        return;
                    } else {
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    ph8 ph8Var3 = this.Y;
                    this.Y = x(ph8Var3.b, j5, ph8Var3.c, j5, z2, 6);
                } else {
                    ph8 ph8Var4 = this.Y;
                    ph8Var4.s = j5;
                    ph8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            ph8 ph8Var5 = this.Y;
            ph8Var5.r = o(ph8Var5.q);
            ph8 ph8Var6 = this.Y;
            if (ph8Var6.l && ph8Var6.e == 3 && t0(ph8Var6.a, ph8Var6.b)) {
                ph8 ph8Var7 = this.Y;
                float f3 = 1.0f;
                if (ph8Var7.o.a == 1.0f) {
                    lc3 lc3Var = this.J;
                    long l = l(ph8Var7.a, ph8Var7.b.a, ph8Var7.s);
                    long j7 = this.Y.r;
                    if (lc3Var.c != -9223372036854775807L) {
                        long j8 = l - j7;
                        if (lc3Var.m == -9223372036854775807L) {
                            lc3Var.m = j8;
                            lc3Var.n = 0L;
                        } else {
                            lc3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            lc3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) lc3Var.n) * 0.999f);
                        }
                        if (lc3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - lc3Var.l < 1000) {
                                f3 = lc3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        lc3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (lc3Var.n * 3) + lc3Var.m;
                        if (lc3Var.h > j9) {
                            float T = (float) xec.T(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, lc3Var.e, lc3Var.h - (((lc3Var.k - 1.0f) * T) + ((lc3Var.i - 1.0f) * T))};
                            j4 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > j4) {
                                    j4 = j10;
                                }
                            }
                            lc3Var.h = j4;
                        } else {
                            f = 1.0E-7f;
                            j4 = xec.j(l - (Math.max(0.0f, lc3Var.k - 1.0f) / 1.0E-7f), lc3Var.h, j9);
                            lc3Var.h = j4;
                            long j11 = lc3Var.g;
                            if (j11 != -9223372036854775807L && j4 > j11) {
                                lc3Var.h = j11;
                                j4 = j11;
                            }
                        }
                        long j12 = l - j4;
                        if (Math.abs(j12) < lc3Var.a) {
                            lc3Var.k = 1.0f;
                        } else {
                            f3 = xec.h((f * ((float) j12)) + 1.0f, lc3Var.j, lc3Var.i);
                            lc3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        qh8 qh8Var = new qh8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.c(qh8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long h;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.H.l)) {
            c = false;
        } else {
            cv6 cv6Var = this.H.l;
            if (!cv6Var.e) {
                h = 0;
            } else {
                h = cv6Var.a.h();
            }
            long o = o(h);
            cv6 cv6Var2 = this.H.i;
            if (t0(this.Y.a, cv6Var.g.a)) {
                j = this.J.h;
            } else {
                j = -9223372036854775807L;
            }
            ki8 ki8Var = this.L;
            qub qubVar = this.Y.a;
            z07 z07Var = cv6Var.g.a;
            float f = this.y.f().a;
            boolean z4 = this.Y.l;
            jb6 jb6Var = new jb6(ki8Var, qubVar, z07Var, o, f, this.d0, j);
            c = this.f.c(jb6Var);
            cv6 cv6Var3 = this.H.i;
            if (!c && cv6Var3.e && o < 500000 && this.x > 0) {
                cv6Var3.a.n(this.Y.s);
                c = this.f.c(jb6Var);
            }
        }
        this.f0 = c;
        if (c) {
            cv6 cv6Var4 = this.H.l;
            cv6Var4.getClass();
            ac6 ac6Var = new ac6();
            ac6Var.a = this.n0 - cv6Var4.p;
            float f2 = this.y.f().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            yye.f(z);
            ac6Var.b = f2;
            long j2 = this.e0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            yye.f(z2);
            ac6Var.c = j2;
            bc6 bc6Var = new bc6(ac6Var);
            if (cv6Var4.m == null) {
                z3 = true;
            }
            yye.p(z3);
            cv6Var4.a.s(bc6Var);
        }
        x0();
    }

    public final void C0(qub qubVar, z07 z07Var, qub qubVar2, z07 z07Var2, long j, boolean z) {
        Object obj;
        qh8 qh8Var;
        boolean t0 = t0(qubVar, z07Var);
        Object obj2 = z07Var.a;
        if (!t0) {
            if (z07Var.c()) {
                qh8Var = qh8.d;
            } else {
                qh8Var = this.Y.o;
            }
            oc3 oc3Var = this.y;
            if (!oc3Var.f().equals(qh8Var)) {
                this.h.g(16);
                oc3Var.c(qh8Var);
                w(this.Y.o, qh8Var.a, false, false);
                return;
            }
            return;
        }
        nub nubVar = this.w;
        int i = qubVar.g(obj2, nubVar).c;
        pub pubVar = this.s;
        qubVar.n(i, pubVar);
        du6 du6Var = pubVar.i;
        String str = xec.a;
        lc3 lc3Var = this.J;
        lc3Var.getClass();
        lc3Var.c = xec.T(du6Var.a);
        lc3Var.f = xec.T(du6Var.b);
        lc3Var.g = xec.T(du6Var.c);
        float f = du6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        lc3Var.j = f;
        float f2 = du6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        lc3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            lc3Var.c = -9223372036854775807L;
        }
        lc3Var.a();
        if (j != -9223372036854775807L) {
            lc3Var.d = l(qubVar, obj2, j);
            lc3Var.a();
            return;
        }
        Object obj3 = pubVar.a;
        if (!qubVar2.p()) {
            obj = qubVar2.m(qubVar2.g(z07Var2.a, nubVar).c, pubVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        lc3Var.d = -9223372036854775807L;
        lc3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        ev6 ev6Var = this.H;
        ev6Var.p();
        cv6 cv6Var = ev6Var.m;
        if (cv6Var != null) {
            om6 om6Var = cv6Var.a;
            if ((!cv6Var.d || cv6Var.e) && !om6Var.e()) {
                qub qubVar = this.Y.a;
                if (cv6Var.e) {
                    om6Var.t();
                }
                for (mc3 mc3Var : this.f.o.values()) {
                    if (mc3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!cv6Var.d) {
                    long j = cv6Var.g.b;
                    cv6Var.d = true;
                    om6Var.q(this, j);
                    return;
                }
                ac6 ac6Var = new ac6();
                ac6Var.a = this.n0 - cv6Var.p;
                float f = this.y.f().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                yye.f(z);
                ac6Var.b = f;
                long j2 = this.e0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                yye.f(z2);
                ac6Var.c = j2;
                bc6 bc6Var = new bc6(ac6Var);
                if (cv6Var.m != null) {
                    z3 = false;
                }
                yye.p(z3);
                om6Var.s(bc6Var);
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
        i74 i74Var = this.Z;
        ph8 ph8Var = this.Y;
        boolean z3 = i74Var.a;
        if (i74Var.b != ph8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        i74Var.a = z4;
        i74Var.b = ph8Var;
        if (z4) {
            if (!ph8Var.a.p()) {
                ph8 ph8Var2 = this.Y;
                if (ph8Var2.a.b(ph8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                ph8 ph8Var3 = this.Y;
                yye.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ph8Var3.b.a, ph8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            i74 i74Var2 = this.Z;
            b74 b74Var = this.G.b;
            b74Var.j.e(new ey3(b74Var, i74Var2, (byte) 9));
            this.Z = new i74(this.Y);
        }
    }

    public final void F(int i) {
        zc9 zc9Var = this.a[i];
        try {
            cv6 cv6Var = this.H.i;
            cv6Var.getClass();
            vg0 d = zc9Var.d(cv6Var);
            d.getClass();
            jv9 jv9Var = d.r;
            jv9Var.getClass();
            jv9Var.g();
        } catch (IOException | RuntimeException e) {
            byte b = zc9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            u4c u4cVar = this.H.i.o;
            bid.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ip4.c(((n74[]) u4cVar.d)[i].n())), e);
            u4c u4cVar2 = new u4c((yc9[]) ((yc9[]) u4cVar.c).clone(), (n74[]) ((n74[]) u4cVar.d).clone(), (w4c) u4cVar.e, (ko) u4cVar.f);
            ((yc9[]) u4cVar2.c)[i] = null;
            ((n74[]) u4cVar2.d)[i] = null;
            h(i);
            cv6 cv6Var2 = this.H.i;
            cv6Var2.a(u4cVar2, this.Y.s, false, new boolean[cv6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new c74(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(h74 h74Var) {
        boolean z;
        qub b;
        this.Z.a(1);
        int i = h74Var.a;
        int i2 = h74Var.b;
        int i3 = h74Var.c;
        bna bnaVar = h74Var.d;
        m17 m17Var = this.I;
        ArrayList arrayList = m17Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        m17Var.k = bnaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((l17) arrayList.get(min)).d;
            xec.S(i, i2, i3, arrayList);
            while (min <= max) {
                l17 l17Var = (l17) arrayList.get(min);
                l17Var.d = i4;
                i4 += l17Var.a.o.e.o();
                min++;
            }
            b = m17Var.b();
        } else {
            b = m17Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.Z.a(1);
        O(false, false, false, true);
        nc3 nc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = nc3Var.o;
        long id = Thread.currentThread().getId();
        long j = nc3Var.p;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        yye.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        nc3Var.p = id;
        ki8 ki8Var = this.L;
        mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
        if (mc3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(ki8Var, obj);
        } else {
            mc3Var.a++;
        }
        mc3 mc3Var2 = (mc3) concurrentHashMap.get(ki8Var);
        mc3Var2.getClass();
        Integer num = (Integer) nc3Var.n.get(ki8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = -1;
        }
        if (i == -1) {
            i = 13107200;
        }
        mc3Var2.c = i;
        mc3Var2.b = false;
        if (this.Y.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        ph8 ph8Var = this.Y;
        boolean z2 = ph8Var.l;
        A0(this.Q.c(ph8Var.e, z2), ph8Var.n, ph8Var.m, z2);
        m17 m17Var = this.I;
        ArrayList arrayList = m17Var.c;
        yye.p(!m17Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            l17 l17Var = (l17) arrayList.get(i3);
            m17Var.e(l17Var);
            m17Var.h.add(l17Var);
        }
        m17Var.l = true;
        this.h.h(2);
    }

    public final void K(xr2 xr2Var) {
        zqa zqaVar;
        try {
            O(true, false, true, false);
            L();
            nc3 nc3Var = this.f;
            ki8 ki8Var = this.L;
            ConcurrentHashMap concurrentHashMap = nc3Var.o;
            mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
            if (mc3Var != null) {
                int i = mc3Var.a - 1;
                mc3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(ki8Var);
                    nc3Var.d();
                }
            }
            if (nc3Var.o.isEmpty()) {
                nc3Var.p = -1L;
            }
            c00 c00Var = this.Q;
            c00Var.c = null;
            c00Var.a();
            c00Var.b(0);
            ud3 ud3Var = this.d;
            if (ud3Var.h != null) {
                yye.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ud3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (zqaVar = ud3Var.i) != null) {
                zqaVar.e();
                ud3Var.i = null;
            }
            ud3Var.a = null;
            ud3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            xr2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            vg0 vg0Var = this.b[i];
            synchronized (vg0Var.a) {
                vg0Var.J = null;
            }
            zc9 zc9Var = this.a[i];
            vg0 vg0Var2 = zc9Var.a;
            boolean z2 = true;
            if (vg0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            vg0Var2.t();
            zc9Var.e = false;
            vg0 vg0Var3 = zc9Var.c;
            if (vg0Var3 != null) {
                if (vg0Var3.n != 0) {
                    z2 = false;
                }
                yye.p(z2);
                vg0Var3.t();
                zc9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, bna bnaVar) {
        boolean z = true;
        this.Z.a(1);
        m17 m17Var = this.I;
        m17Var.getClass();
        if (i < 0 || i > i2 || i2 > m17Var.c.size()) {
            z = false;
        }
        yye.f(z);
        m17Var.k = bnaVar;
        m17Var.f(i, i2);
        u(m17Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        cv6 cv6Var = this.H.i;
        if (cv6Var != null && cv6Var.g.h && this.b0) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public final void Q(long j, boolean z) {
        ev6 ev6Var;
        long j2;
        zc9[] zc9VarArr;
        n74[] n74VarArr;
        cv6 cv6Var = this.H.i;
        if (cv6Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = cv6Var.p;
        }
        long j3 = j + j2;
        this.n0 = j3;
        ((if2) this.y.c).a(j3);
        for (zc9 zc9Var : this.a) {
            long j4 = this.n0;
            vg0 d = zc9Var.d(cv6Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (cv6 cv6Var2 = ev6Var.i; cv6Var2 != null; cv6Var2 = cv6Var2.m) {
            for (n74 n74Var : (n74[]) cv6Var2.o.d) {
                if (n74Var != null) {
                    n74Var.s();
                }
            }
        }
    }

    public final void R(qub qubVar, qub qubVar2) {
        if (qubVar.p() && qubVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            ks2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        zc9[] zc9VarArr;
        cv6 cv6Var;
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
        for (zc9 zc9Var : this.a) {
            long j5 = this.n0;
            long j6 = this.o0;
            vg0 vg0Var = zc9Var.c;
            vg0 vg0Var2 = zc9Var.a;
            if (zc9.k(vg0Var2)) {
                j2 = vg0Var2.j(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (vg0Var != null && vg0Var.n != 0) {
                j2 = Math.min(j2, vg0Var.j(j5, j6));
            }
            j3 = Math.min(j3, xec.i0(j2));
        }
        if (this.Y.m()) {
            cv6 cv6Var2 = this.H.i;
            if (cv6Var2 != null) {
                cv6Var = cv6Var2.m;
            } else {
                cv6Var = null;
            }
            if (cv6Var != null) {
                if ((((float) xec.T(j3)) * this.Y.o.a) + ((float) this.n0) >= ((float) cv6Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        z07 z07Var = this.H.i.g.a;
        long X = X(z07Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            ph8 ph8Var = this.Y;
            this.Y = x(z07Var, X, ph8Var.c, ph8Var.d, z, 5);
        }
    }

    public final void W(defpackage.k74 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.W(k74):void");
    }

    public final long X(z07 z07Var, long j, boolean z, boolean z2) {
        ev6 ev6Var;
        zc9[] zc9VarArr;
        boolean z3;
        zc9[] zc9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        cv6 cv6Var = this.H.i;
        cv6 cv6Var2 = cv6Var;
        while (cv6Var2 != null && !z07Var.equals(cv6Var2.g.a)) {
            cv6Var2 = cv6Var2.m;
        }
        if (z || cv6Var != cv6Var2 || (cv6Var2 != null && cv6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (cv6Var2 != null) {
                while (true) {
                    ev6Var = this.H;
                    if (ev6Var.i == cv6Var2) {
                        break;
                    }
                    ev6Var.a();
                }
                ev6Var.s(cv6Var2);
                cv6Var2.p = 1000000000000L;
                yye.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(cv6Var2);
            }
        }
        g();
        if (this.U) {
            for (zc9 zc9Var : this.a) {
                if (zc9Var.j() && ((b = zc9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        ev6 ev6Var2 = this.H;
        if (cv6Var2 != null) {
            ev6Var2.s(cv6Var2);
            if (!cv6Var2.e) {
                cv6Var2.g = cv6Var2.g.b(j, -9223372036854775807L);
            } else if (cv6Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && cv6Var2.g.a.equals(this.Y.b)) {
                        long j2 = cv6Var2.p + j;
                        boolean z5 = true;
                        for (zc9 zc9Var2 : this.a) {
                            if (zc9Var2.j()) {
                                vg0 d = zc9Var2.d(cv6Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            om6 om6Var = cv6Var2.a;
                            long j3 = this.Y.s;
                            l1a l1aVar = l1a.e;
                            if (om6Var.j(j3, l1aVar) == cv6Var2.a.j(j, l1aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = cv6Var2.a.m(j);
                cv6Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            ev6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(oi8 oi8Var) {
        oi8Var.getClass();
        njb njbVar = this.h;
        if (oi8Var.e == this.r) {
            synchronized (oi8Var) {
            }
            try {
                oi8Var.a.d(oi8Var.c, oi8Var.d);
                oi8Var.a(true);
                int i = this.Y.e;
                if (i != 3 && i != 2) {
                    return;
                }
                njbVar.h(2);
                return;
            } catch (Throwable th) {
                oi8Var.a(true);
                throw th;
            }
        }
        njbVar.c(15, oi8Var).b();
    }

    public final void Z(oi8 oi8Var) {
        Looper looper = oi8Var.e;
        if (!looper.getThread().isAlive()) {
            bid.f("TAG", "Trying to send message on a dead thread.");
            oi8Var.a(false);
            return;
        }
        this.F.a(looper, null).e(new uw3(this, oi8Var));
    }

    @Override
    public final void a(bv6 bv6Var) {
        this.h.c(8, bv6Var).b();
    }

    public final void a0(cv6 cv6Var) {
        for (int i = 0; i < this.a.length; i++) {
            cv6Var.h[i] = true;
        }
    }

    @Override
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    public final void b0(defpackage.nz r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.b0(nz, boolean):void");
    }

    public final void c(g74 g74Var, int i) {
        this.Z.a(1);
        m17 m17Var = this.I;
        if (i == -1) {
            i = m17Var.c.size();
        }
        u(m17Var.a(i, g74Var.a, g74Var.b), false);
    }

    public final void c0(int i) {
        zc9[] zc9VarArr;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            byte b = vg0Var.b;
            if (b == 1 || b == 2) {
                vg0Var.d(10, Integer.valueOf(i));
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        zc9[] zc9VarArr;
        px9 px9Var;
        for (zc9 zc9Var : this.a) {
            if (this.U) {
                px9Var = this.T;
            } else {
                px9Var = null;
            }
            zc9Var.a.d(18, px9Var);
            vg0 vg0Var = zc9Var.c;
            if (vg0Var != null) {
                vg0Var.d(18, px9Var);
            }
        }
    }

    public final void d0(boolean z, xr2 xr2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (zc9 zc9Var : this.a) {
                    zc9Var.n();
                }
            }
        }
        if (xr2Var != null) {
            xr2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (zc9 zc9Var : this.a) {
                if (zc9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(e74 e74Var) {
        zc9[] zc9VarArr;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 4) {
                vg0Var.d(23, e74Var);
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(23, e74Var);
                }
            }
        }
    }

    @Override
    public final void f(vaa vaaVar) {
        this.h.c(9, (bv6) vaaVar).b();
    }

    public final void f0(g74 g74Var) {
        this.Z.a(1);
        int i = g74Var.c;
        bna bnaVar = g74Var.b;
        ArrayList arrayList = g74Var.a;
        if (i != -1) {
            this.m0 = new k74(new ti8(arrayList, bnaVar), g74Var.c, g74Var.d);
        }
        m17 m17Var = this.I;
        ArrayList arrayList2 = m17Var.c;
        m17Var.f(0, arrayList2.size());
        u(m17Var.a(arrayList2.size(), arrayList, bnaVar), false);
    }

    public final void g() {
        zc9[] zc9VarArr;
        boolean z;
        vg0 vg0Var;
        if (this.P && e()) {
            for (zc9 zc9Var : this.a) {
                int c = zc9Var.c();
                oc3 oc3Var = this.y;
                if (zc9Var.g()) {
                    byte b = zc9Var.d;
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
                            vg0Var = zc9Var.a;
                        } catch (RuntimeException e) {
                            bid.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        vg0Var = zc9Var.c;
                        vg0Var.getClass();
                    }
                    zc9Var.a(vg0Var, oc3Var);
                    try {
                        zc9Var.l(z);
                    } catch (RuntimeException e2) {
                        bid.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    zc9Var.d = b2;
                }
                this.l0 -= c - zc9Var.c();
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
        zc9[] zc9VarArr = this.a;
        int c = zc9VarArr[i].c();
        zc9 zc9Var = zc9VarArr[i];
        vg0 vg0Var = zc9Var.a;
        oc3 oc3Var = this.y;
        zc9Var.a(vg0Var, oc3Var);
        vg0 vg0Var2 = zc9Var.c;
        if (vg0Var2 != null) {
            byte b = zc9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            zc9Var.a(vg0Var2, oc3Var);
            zc9Var.l(false);
            if (z) {
                vg0 vg0Var3 = zc9Var.a;
                vg0Var2.getClass();
                vg0Var2.d(17, vg0Var3);
            }
        }
        zc9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(qh8 qh8Var) {
        this.h.g(16);
        oc3 oc3Var = this.y;
        oc3Var.c(qh8Var);
        qh8 f = oc3Var.f();
        w(f, f.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        njb njbVar;
        int i;
        cv6 cv6Var;
        z07 z07Var;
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
                    W((k74) message.obj);
                    break;
                case 4:
                    h0((qh8) message.obj);
                    break;
                case 5:
                    this.S = (l1a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((xr2) message.obj);
                    return true;
                case 8:
                    v((bv6) message.obj);
                    break;
                case 9:
                    r((bv6) message.obj);
                    break;
                case 10:
                    this.d.i((t4c) message.obj);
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
                    d0(z3, (xr2) message.obj);
                    break;
                case 14:
                    Y((oi8) message.obj);
                    break;
                case 15:
                    Z((oi8) message.obj);
                    break;
                case 16:
                    qh8 qh8Var = (qh8) message.obj;
                    w(qh8Var, qh8Var.a, true, false);
                    break;
                case 17:
                    f0((g74) message.obj);
                    break;
                case 18:
                    c((g74) message.obj, message.arg1);
                    break;
                case 19:
                    I((h74) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (bna) message.obj);
                    break;
                case 21:
                    n0((bna) message.obj);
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
                    i0((p64) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (xr2) pair.second);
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
                    p0((jhc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    k74 k74Var = this.W;
                    if (k74Var != null) {
                        W(k74Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((px9) message.obj);
                    break;
                case 39:
                    e0((e74) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (e08 e) {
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
            n64 n64Var = new n64(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1004);
            bid.d("ExoPlayerImplInternal", "Playback error", n64Var);
            v0(true, false);
            this.Y = this.Y.f(n64Var);
        } catch (kh0 e3) {
            s(e3, 1002);
        } catch (n64 e4) {
            e = e4;
            byte b2 = e.d;
            ev6 ev6Var = this.H;
            if (b2 == 1 && e.r == null) {
                zc9 zc9Var = this.a[e.f];
                cv6 cv6Var2 = ev6Var.i;
                while (true) {
                    if (cv6Var2 != null) {
                        if (zc9Var.i(cv6Var2)) {
                            break;
                        }
                        cv6Var2 = cv6Var2.m;
                    } else {
                        cv6Var2 = ev6Var.d();
                        break;
                    }
                }
                if (cv6Var2 != null) {
                    e = e.a(cv6Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            njb njbVar2 = this.h;
            if (b3 == 1 && (z07Var = e.r) != null && A(i5, z07Var)) {
                this.v0 = true;
                g();
                cv6 k = ev6Var.k(i5);
                cv6 cv6Var3 = ev6Var.i;
                if (cv6Var3 != k) {
                    while (cv6Var3 != null) {
                        cv6 cv6Var4 = cv6Var3.m;
                        if (cv6Var4 == k) {
                            break;
                        }
                        cv6Var3 = cv6Var4;
                    }
                }
                ev6Var.s(cv6Var3);
                if (this.Y.e != 4) {
                    C();
                    njbVar2.h(2);
                }
            } else {
                n64 n64Var2 = this.r0;
                if (n64Var2 != null) {
                    n64Var2.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d == 1 && ev6Var.i != ev6Var.f()) {
                    cv6 cv6Var5 = ev6Var.i;
                    while (true) {
                        if (cv6Var5 != null) {
                            if (cv6Var5.g.a.equals(e.r)) {
                                break;
                            }
                            cv6Var5 = cv6Var5.m;
                        } else {
                            cv6Var5 = ev6Var.d();
                            break;
                        }
                    }
                    while (true) {
                        cv6Var = ev6Var.i;
                        if (cv6Var == cv6Var5) {
                            break;
                        }
                        ev6Var.a();
                    }
                    yye.k(cv6Var);
                    E(message.what);
                    dv6 dv6Var = cv6Var.g;
                    z07 z07Var2 = dv6Var.a;
                    long j = dv6Var.b;
                    njbVar = njbVar2;
                    this.Y = x(z07Var2, j, dv6Var.d, j, true, 0);
                } else {
                    njbVar = njbVar2;
                }
                if (e.s && (this.r0 == null || (i = e.a) == 5004 || i == 5003)) {
                    bid.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    mjb c = njbVar.c(25, e);
                    Handler handler = njbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    bid.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (sr3 e5) {
            s(e5, e5.a);
        } catch (t73 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.i():void");
    }

    public final void i0(p64 p64Var) {
        this.t0 = p64Var;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.getClass();
        p64Var.getClass();
        if (!ev6Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < ev6Var.q.size(); i++) {
                ((cv6) ev6Var.q.get(i)).i();
            }
            ev6Var.q = arrayList;
            ev6Var.m = null;
            ev6Var.p();
        }
    }

    public final void j(cv6 cv6Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        zc9 zc9Var = this.a[i];
        boolean j2 = zc9Var.j();
        vg0 vg0Var = zc9Var.a;
        if (!j2) {
            if (cv6Var == this.H.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            u4c u4cVar = cv6Var.o;
            yc9 yc9Var = ((yc9[]) u4cVar.c)[i];
            n74 n74Var = ((n74[]) u4cVar.d)[i];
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
            jv9 jv9Var = cv6Var.c[i];
            long j3 = cv6Var.p;
            z07 z07Var = cv6Var.g.a;
            vg0 vg0Var2 = zc9Var.c;
            if (n74Var != null) {
                i2 = n74Var.length();
            } else {
                i2 = 0;
            }
            ip4[] ip4VarArr = new ip4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                n74Var.getClass();
                ip4VarArr[i3] = n74Var.i(i3);
            }
            byte b = zc9Var.d;
            oc3 oc3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                zc9Var.f = true;
                vg0Var2.getClass();
                if (vg0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                yye.p(z6);
                vg0Var2.d = yc9Var;
                vg0Var2.H = z07Var;
                vg0Var2.n = (byte) 1;
                vg0Var2.r(z4, z2);
                vg0Var2.C(ip4VarArr, jv9Var, j, j3, z07Var);
                vg0Var2.D(j, z4, true);
                oc3Var.i(vg0Var2);
            } else {
                zc9Var.e = true;
                if (vg0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                yye.p(z5);
                vg0Var.d = yc9Var;
                vg0Var.H = z07Var;
                vg0Var.n = (byte) 1;
                vg0Var.r(z4, z2);
                vg0Var.C(ip4VarArr, jv9Var, j, j3, z07Var);
                vg0Var.D(j, z4, true);
                oc3Var.i(vg0Var);
            }
            f74 f74Var = new f74(this);
            vg0 d = zc9Var.d(cv6Var);
            d.getClass();
            d.d(11, f74Var);
            if (z3 && z2) {
                zc9Var.p();
            }
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.g = i;
        int w = ev6Var.w(qubVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        zc9[] zc9VarArr;
        l74 l74Var;
        long j2;
        yye.p(!z());
        cv6 d = this.H.d();
        u4c u4cVar = d.o;
        int i = 0;
        while (true) {
            zc9VarArr = this.a;
            if (i >= zc9VarArr.length) {
                break;
            }
            if (!u4cVar.q(i)) {
                zc9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < zc9VarArr.length) {
            if (u4cVar.q(i2) && !zc9VarArr[i2].i(d)) {
                l74Var = this;
                j2 = j;
                l74Var.j(d, i2, zArr[i2], j2);
            } else {
                l74Var = this;
                j2 = j;
            }
            i2++;
            this = l74Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            k74 k74Var = this.W;
            njb njbVar = this.h;
            if (k74Var != null && this.V && !njbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new rl3(this, i, (byte) 6));
            }
            this.X = 0;
            this.V = false;
            njbVar.g(37);
            k74 k74Var2 = this.W;
            if (k74Var2 != null) {
                W(k74Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(qub qubVar, Object obj, long j) {
        nub nubVar = this.w;
        int i = qubVar.g(obj, nubVar).c;
        pub pubVar = this.s;
        qubVar.n(i, pubVar);
        if (pubVar.e == -9223372036854775807L || !pubVar.a() || !pubVar.h) {
            return -9223372036854775807L;
        }
        return xec.T(xec.E(pubVar.f) - pubVar.e) - (j + nubVar.e);
    }

    public final void l0(px9 px9Var) {
        this.T = px9Var;
        d();
    }

    public final Pair m(qub qubVar) {
        long j = 0;
        if (qubVar.p()) {
            return Pair.create(ph8.u, 0L);
        }
        int a = qubVar.a(this.h0);
        Pair i = qubVar.i(this.s, this.w, a, -9223372036854775807L);
        z07 u = this.H.u(this.Y, qubVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            nub nubVar = this.w;
            qubVar.g(obj, nubVar);
            if (u.c == nubVar.e(u.b)) {
                da daVar = da.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        qub qubVar = this.Y.a;
        ev6 ev6Var = this.H;
        ev6Var.h = z;
        int w = ev6Var.w(qubVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(cv6 cv6Var, int i) {
        if (cv6Var == null) {
            return 0L;
        }
        if (cv6Var.e) {
            zc9[] zc9VarArr = this.a;
            if (zc9VarArr[i].i(cv6Var)) {
                vg0 d = zc9VarArr[i].d(cv6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return cv6Var.p;
    }

    public final void n0(bna bnaVar) {
        this.Z.a(1);
        m17 m17Var = this.I;
        int size = m17Var.c.size();
        if (bnaVar.c() != size) {
            bnaVar = bnaVar.a().b(0, size);
        }
        m17Var.k = bnaVar;
        u(m17Var.b(), false);
    }

    public final long o(long j) {
        cv6 cv6Var = this.H.l;
        if (cv6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - cv6Var.p));
    }

    public final void o0(int i) {
        ph8 ph8Var = this.Y;
        if (ph8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && ph8Var.p) {
                ph8Var = ph8Var.i(false);
                this.Y = ph8Var;
            }
            this.Y = ph8Var.h(i);
        }
    }

    public final void p(int i) {
        ph8 ph8Var = this.Y;
        A0(i, ph8Var.n, ph8Var.m, ph8Var.l);
    }

    public final void p0(jhc jhcVar) {
        zc9[] zc9VarArr;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            byte b = vg0Var.b;
            if (b == 2 || b == 4) {
                vg0Var.d(7, jhcVar);
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(7, jhcVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, xr2 xr2Var) {
        zc9[] zc9VarArr;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 2) {
                byte b = zc9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    vg0Var.d(1, obj);
                } else {
                    vg0 vg0Var2 = zc9Var.c;
                    vg0Var2.getClass();
                    vg0Var2.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (xr2Var != null) {
            xr2Var.e();
        }
    }

    public final void r(bv6 bv6Var) {
        ev6 ev6Var = this.H;
        cv6 cv6Var = ev6Var.l;
        if (cv6Var != null && cv6Var.a == bv6Var) {
            ev6Var.r(this.n0);
            C();
            return;
        }
        cv6 cv6Var2 = ev6Var.m;
        if (cv6Var2 != null && cv6Var2.a == bv6Var) {
            D();
        }
    }

    public final void r0(float f) {
        zc9[] zc9VarArr;
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.a;
            if (vg0Var.b == 1) {
                vg0Var.d(2, Float.valueOf(f2));
                vg0 vg0Var2 = zc9Var.c;
                if (vg0Var2 != null) {
                    vg0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        n64 n64Var = new n64(0, iOException, i);
        cv6 cv6Var = this.H.i;
        if (cv6Var != null) {
            n64Var = n64Var.a(cv6Var.g.a);
        }
        bid.d("ExoPlayerImplInternal", "Playback error", n64Var);
        v0(false, false);
        this.Y = this.Y.f(n64Var);
    }

    public final boolean s0() {
        ph8 ph8Var = this.Y;
        if (ph8Var.l && ph8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        z07 z07Var;
        long d;
        cv6 cv6Var = this.H.l;
        if (cv6Var == null) {
            z07Var = this.Y.b;
        } else {
            z07Var = cv6Var.g.a;
        }
        boolean equals = this.Y.k.equals(z07Var);
        if (!equals) {
            this.Y = this.Y.c(z07Var);
        }
        ph8 ph8Var = this.Y;
        if (cv6Var == null) {
            d = ph8Var.s;
        } else {
            d = cv6Var.d();
        }
        ph8Var.q = d;
        ph8 ph8Var2 = this.Y;
        ph8Var2.r = o(ph8Var2.q);
        if ((!equals || z) && cv6Var != null && cv6Var.e) {
            y0(cv6Var.g.a, cv6Var.o);
        }
    }

    public final boolean t0(qub qubVar, z07 z07Var) {
        if (!z07Var.c() && !qubVar.p()) {
            int i = qubVar.g(z07Var.a, this.w).c;
            pub pubVar = this.s;
            qubVar.n(i, pubVar);
            if (pubVar.a() && pubVar.h && pubVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.qub r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.u(qub, boolean):void");
    }

    public final void u0() {
        cv6 cv6Var = this.H.i;
        if (cv6Var != null) {
            u4c u4cVar = cv6Var.o;
            int i = 0;
            while (true) {
                zc9[] zc9VarArr = this.a;
                if (i < zc9VarArr.length) {
                    if (u4cVar.q(i)) {
                        zc9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(bv6 bv6Var) {
        cv6 cv6Var;
        l74 l74Var;
        ev6 ev6Var = this.H;
        cv6 cv6Var2 = ev6Var.l;
        oc3 oc3Var = this.y;
        if (cv6Var2 != null && cv6Var2.a == bv6Var) {
            cv6Var2.getClass();
            if (!cv6Var2.e) {
                float f = oc3Var.f().a;
                ph8 ph8Var = this.Y;
                cv6Var2.f(f, ph8Var.a, ph8Var.l);
            }
            y0(cv6Var2.g.a, cv6Var2.o);
            if (cv6Var2 == ev6Var.i) {
                Q(cv6Var2.g.b, true);
                yye.p(!z());
                k(ev6Var.d().e(), new boolean[this.a.length]);
                a0(cv6Var2);
                ph8 ph8Var2 = this.Y;
                z07 z07Var = ph8Var2.b;
                long j = cv6Var2.g.b;
                l74Var = this;
                l74Var.Y = x(z07Var, j, ph8Var2.c, j, false, 5);
            } else {
                l74Var = this;
            }
            l74Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < ev6Var.q.size()) {
                cv6Var = (cv6) ev6Var.q.get(i);
                if (cv6Var.a == bv6Var) {
                    break;
                }
                i++;
            } else {
                cv6Var = null;
                break;
            }
        }
        if (cv6Var != null) {
            yye.p(!cv6Var.e);
            float f2 = oc3Var.f().a;
            ph8 ph8Var3 = this.Y;
            cv6Var.f(f2, ph8Var3.a, ph8Var3.l);
            cv6 cv6Var3 = ev6Var.m;
            if (cv6Var3 != null && cv6Var3.a == bv6Var) {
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
        nc3 nc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = nc3Var.o;
        ki8 ki8Var = this.L;
        mc3 mc3Var = (mc3) concurrentHashMap.get(ki8Var);
        if (mc3Var != null) {
            int i = mc3Var.a - 1;
            mc3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(ki8Var);
                nc3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(qh8 qh8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(qh8Var);
        }
        float f2 = qh8Var.a;
        cv6 cv6Var = this.H.i;
        while (true) {
            i = 0;
            if (cv6Var == null) {
                break;
            }
            n74[] n74VarArr = (n74[]) cv6Var.o.d;
            int length = n74VarArr.length;
            while (i < length) {
                n74 n74Var = n74VarArr[i];
                if (n74Var != null) {
                    n74Var.q(f2);
                }
                i++;
            }
            cv6Var = cv6Var.m;
        }
        zc9[] zc9VarArr = this.a;
        int length2 = zc9VarArr.length;
        while (i < length2) {
            zc9 zc9Var = zc9VarArr[i];
            float f3 = qh8Var.a;
            zc9Var.a.E(f, f3);
            vg0 vg0Var = zc9Var.c;
            if (vg0Var != null) {
                vg0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        zc9[] zc9VarArr;
        oc3 oc3Var = this.y;
        oc3Var.b = false;
        if2 if2Var = (if2) oc3Var.c;
        if (if2Var.c) {
            if2Var.a(if2Var.g());
            if2Var.c = false;
        }
        for (zc9 zc9Var : this.a) {
            vg0 vg0Var = zc9Var.c;
            vg0 vg0Var2 = zc9Var.a;
            if (zc9.k(vg0Var2)) {
                zc9.b(vg0Var2);
            }
            if (vg0Var != null && vg0Var.n != 0) {
                zc9.b(vg0Var);
            }
        }
    }

    public final ph8 x(z07 z07Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        rb9 rb9Var;
        cv6 cv6Var;
        boolean z4;
        boolean z5;
        if (!this.q0 && j == this.Y.s && z07Var.equals(this.Y.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.q0 = z2;
        P();
        ph8 ph8Var = this.Y;
        l4c l4cVar = ph8Var.h;
        u4c u4cVar = ph8Var.i;
        List list = ph8Var.j;
        if (this.I.l) {
            cv6 cv6Var2 = this.H.i;
            if (cv6Var2 == null) {
                l4cVar = l4c.d;
                u4cVar = this.e;
            } else {
                l4cVar = cv6Var2.n;
                u4cVar = cv6Var2.o;
            }
            n74[] n74VarArr = (n74[]) u4cVar.d;
            ?? gp5Var = new gp5(4);
            boolean z6 = false;
            for (n74 n74Var : n74VarArr) {
                if (n74Var != null) {
                    ch7 ch7Var = n74Var.i(0).m;
                    if (ch7Var == null) {
                        gp5Var.c(new ch7(new ah7[0]));
                    } else {
                        gp5Var.c(ch7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                rb9Var = gp5Var.f();
            } else {
                mp5 mp5Var = op5.b;
                rb9Var = rb9.e;
            }
            list = rb9Var;
            if (cv6Var2 != null) {
                dv6 dv6Var = cv6Var2.g;
                if (dv6Var.d != j2) {
                    cv6Var2.g = dv6Var.a(j2);
                }
            }
            zc9[] zc9VarArr = this.a;
            if (!z() && (cv6Var = this.H.i) != null) {
                u4c u4cVar2 = cv6Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < zc9VarArr.length) {
                        if (u4cVar2.q(i2)) {
                            if (zc9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((yc9[]) u4cVar2.c)[i2].a != 0) {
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
        } else if (!z07Var.equals(ph8Var.b)) {
            l4cVar = l4c.d;
            u4cVar = this.e;
            mp5 mp5Var2 = op5.b;
            list = rb9.e;
        }
        u4c u4cVar3 = u4cVar;
        List list2 = list;
        l4c l4cVar2 = l4cVar;
        if (z) {
            i74 i74Var = this.Z;
            if (i74Var.d && i74Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yye.f(z3);
            } else {
                i74Var.a = true;
                i74Var.d = true;
                i74Var.e = i;
            }
        }
        ph8 ph8Var2 = this.Y;
        return ph8Var2.d(z07Var, j, j2, j3, o(ph8Var2.q), l4cVar2, u4cVar3, list2);
    }

    public final void x0() {
        boolean z;
        cv6 cv6Var = this.H.l;
        if (!this.f0 && (cv6Var == null || !cv6Var.a.e())) {
            z = false;
        } else {
            z = true;
        }
        ph8 ph8Var = this.Y;
        if (z != ph8Var.g) {
            this.Y = ph8Var.b(z);
        }
    }

    public final void y0(defpackage.z07 r9, defpackage.u4c r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l74.y0(z07, u4c):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            ev6 ev6Var = this.H;
            if (ev6Var.i != ev6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.Z.a(1);
        m17 m17Var = this.I;
        m17Var.getClass();
        ArrayList arrayList = m17Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        yye.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((l17) arrayList.get(i3)).a.t((ju6) list.get(i3 - i));
        }
        u(m17Var.b(), false);
    }
}
