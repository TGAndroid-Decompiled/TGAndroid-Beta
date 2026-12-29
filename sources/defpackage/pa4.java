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
public final class pa4 implements Handler.Callback, l17, gef {
    public static final long A0 = lbf.n0(10000);
    public final ArrayList H;
    public final irb I;
    public final v94 J;
    public final p17 K;
    public final u77 L;
    public final ue3 M;
    public final short N;
    public final mq8 O;
    public final boolean P;
    public final jc3 Q;
    public final krb R;
    public final boolean S;
    public final y10 T;
    public boolean U;
    public c9a V;
    public e5a W;
    public boolean X;
    public boolean Y;
    public oa4 Z;
    public final ok9[] a;
    public int a0;
    public final ui0[] b;
    public qp8 b0;
    public final boolean[] c;
    public ma4 c0;
    public final hg3 d;
    public boolean d0;
    public final fs6 e;
    public boolean e0;
    public final we3 f;
    public boolean f0;
    public boolean g0;
    public final krb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final cmi n;
    public boolean n0;
    public int o0;
    public oa4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final cqe s;
    public int s0;
    public boolean t0;
    public o94 u0;
    public long v0;
    public final aqe w;
    public q94 w0;
    public final long x;
    public long x0;
    public final xe3 y;
    public boolean y0;
    public float z0;

    public pa4(Context context, ui0[] ui0VarArr, ui0[] ui0VarArr2, hg3 hg3Var, fs6 fs6Var, we3 we3Var, uc3 uc3Var, int i, boolean z, jc3 jc3Var, c9a c9aVar, ue3 ue3Var, long j, boolean z2, Looper looper, irb irbVar, v94 v94Var, mq8 mq8Var, final gef gefVar, boolean z3) {
        q94 q94Var = q94.a;
        this.x0 = -9223372036854775807L;
        this.J = v94Var;
        this.d = hg3Var;
        this.e = fs6Var;
        this.f = we3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = c9aVar;
        this.M = ue3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = irbVar;
        this.O = mq8Var;
        this.w0 = q94Var;
        this.Q = jc3Var;
        this.z0 = 1.0f;
        this.W = e5a.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = we3Var.n;
        zpe zpeVar = dqe.a;
        qp8 k = qp8.k(fs6Var);
        this.b0 = k;
        this.c0 = new ma4(k);
        this.b = new ui0[ui0VarArr.length];
        this.c = new boolean[ui0VarArr.length];
        hg3Var.getClass();
        this.a = new ok9[ui0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ui0VarArr.length; i2++) {
            ui0 ui0Var = ui0VarArr[i2];
            ui0Var.e = i2;
            ui0Var.f = mq8Var;
            ui0Var.h = irbVar;
            this.b[i2] = ui0Var;
            ui0 ui0Var2 = this.b[i2];
            synchronized (ui0Var2.a) {
                ui0Var2.M = hg3Var;
            }
            ui0 ui0Var3 = ui0VarArr2[i2];
            if (ui0Var3 != null) {
                ui0Var3.e = i2;
                ui0Var3.f = mq8Var;
                ui0Var3.h = irbVar;
                z4 = true;
            }
            this.a[i2] = new ok9(ui0VarArr[i2], ui0Var3, i2);
        }
        this.S = z4;
        this.y = new xe3(this, irbVar);
        this.H = new ArrayList();
        this.s = new cqe();
        this.w = new aqe();
        wyh.q(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = uc3Var;
        hg3Var.g = hg3Var.f;
        this.t0 = true;
        krb a = irbVar.a(looper, null);
        this.R = a;
        this.K = new p17(jc3Var, a, new uu3(this, (byte) 17), ui0VarArr.length);
        this.L = new u77(this, jc3Var, a, mq8Var, uc3Var);
        cmi cmiVar = new cmi((byte) 3);
        this.n = cmiVar;
        Looper p = cmiVar.p();
        this.r = p;
        krb a2 = irbVar.a(p, this);
        this.h = a2;
        this.T = new y10(context, p, this);
        a2.c(35, new gef() {
            @Override
            public final void a(long j2, long j3, et4 et4Var, MediaFormat mediaFormat) {
                gefVar.a(j2, j3, et4Var, mediaFormat);
                pa4.this.a(j2, j3, et4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new ia4(this)).b();
    }

    public static Pair S(dqe dqeVar, oa4 oa4Var, boolean z, int i, boolean z2, cqe cqeVar, aqe aqeVar) {
        dqe dqeVar2;
        int T;
        dqe dqeVar3 = oa4Var.a;
        if (!dqeVar.p()) {
            if (dqeVar3.p()) {
                dqeVar2 = dqeVar;
            } else {
                dqeVar2 = dqeVar3;
            }
            try {
                Pair i2 = dqeVar2.i(cqeVar, aqeVar, oa4Var.b, oa4Var.c);
                if (!dqeVar.equals(dqeVar2)) {
                    if (dqeVar.b(i2.first) != -1) {
                        if (dqeVar2.g(i2.first, aqeVar).f && dqeVar2.m(aqeVar.c, cqeVar, 0L).m == dqeVar2.b(i2.first)) {
                            return dqeVar.i(cqeVar, aqeVar, dqeVar.g(i2.first, aqeVar).c, oa4Var.c);
                        }
                    } else if (z && (T = T(cqeVar, aqeVar, i, z2, i2.first, dqeVar2, dqeVar)) != -1) {
                        return dqeVar.i(cqeVar, aqeVar, T, -9223372036854775807L);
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

    public static int T(cqe cqeVar, aqe aqeVar, int i, boolean z, Object obj, dqe dqeVar, dqe dqeVar2) {
        cqe cqeVar2 = cqeVar;
        dqe dqeVar3 = dqeVar;
        Object obj2 = dqeVar3.m(dqeVar3.g(obj, aqeVar).c, cqeVar, 0L).a;
        for (int i2 = 0; i2 < dqeVar2.o(); i2++) {
            if (dqeVar2.m(i2, cqeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = dqeVar3.b(obj);
        int h = dqeVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            dqe dqeVar4 = dqeVar3;
            int d = dqeVar4.d(b, aqeVar, cqeVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = dqeVar2.b(dqeVar4.l(d));
            i4++;
            dqeVar3 = dqeVar4;
            b = d;
            cqeVar2 = cqeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return dqeVar2.f(i3, aqeVar, false).c;
    }

    public static boolean y(n17 n17Var) {
        y2a[] y2aVarArr;
        long j;
        if (n17Var != null) {
            try {
                kt6 kt6Var = n17Var.a;
                if (!n17Var.e) {
                    kt6Var.l();
                } else {
                    for (y2a y2aVar : n17Var.c) {
                        if (y2aVar != null) {
                            y2aVar.e();
                        }
                    }
                }
                if (!n17Var.e) {
                    j = 0;
                } else {
                    j = kt6Var.j();
                }
                if (j != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, h77 h77Var) {
        p17 p17Var = this.K;
        n17 n17Var = p17Var.k[i];
        if (n17Var != null && n17Var.g.a.equals(h77Var)) {
            return this.a[i].h(p17Var.k[i]);
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        sa4[] sa4VarArr;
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
        qp8 qp8Var = this.b0;
        if (qp8Var.l != z2 || qp8Var.n != i2 || qp8Var.m != i3) {
            this.b0 = qp8Var.e(i3, i2, z2);
            D0(false, false);
            p17 p17Var = this.K;
            for (n17 n17Var = p17Var.i; n17Var != null; n17Var = n17Var.m) {
                for (sa4 sa4Var : (sa4[]) n17Var.o.d) {
                    if (sa4Var != null) {
                        sa4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                qp8 qp8Var2 = this.b0;
                if (qp8Var2.p) {
                    this.b0 = qp8Var2.i(false);
                }
                p17Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            krb krbVar = this.h;
            if (i4 == 3) {
                xe3 xe3Var = this.y;
                xe3Var.b = true;
                ((sg2) xe3Var.c).b();
                u0();
                krbVar.j(2);
            } else if (i4 == 2) {
                krbVar.j(2);
            }
        }
    }

    public final boolean B() {
        n17 n17Var = this.K.i;
        long j = n17Var.g.e;
        if (n17Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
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
        long k;
        n17 n17Var = this.K.i;
        if (n17Var != null) {
            if (n17Var.e) {
                j = n17Var.a.q();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!n17Var.g()) {
                    this.K.s(n17Var);
                    f();
                    t(false);
                    C();
                }
                Q(j, true);
                if (j != this.b0.s) {
                    qp8 qp8Var = this.b0;
                    this.b0 = x(qp8Var.b, j, qp8Var.c, j, true, 5);
                }
            } else {
                xe3 xe3Var = this.y;
                boolean z = z();
                sg2 sg2Var = (sg2) xe3Var.c;
                ui0 ui0Var = (ui0) xe3Var.e;
                if (ui0Var != null && !ui0Var.l() && ((!z || ((ui0) xe3Var.e).n == 2) && (((ui0) xe3Var.e).m() || (!z && !((ui0) xe3Var.e).k())))) {
                    ju6 ju6Var = (ju6) xe3Var.f;
                    ju6Var.getClass();
                    long o = ju6Var.o();
                    if (xe3Var.a) {
                        if (o < sg2Var.o()) {
                            if (sg2Var.c) {
                                sg2Var.a(sg2Var.o());
                                sg2Var.c = false;
                            }
                        } else {
                            xe3Var.a = false;
                            if (xe3Var.b) {
                                sg2Var.b();
                            }
                        }
                    }
                    sg2Var.a(o);
                    rp8 j4 = ju6Var.j();
                    if (!j4.equals((rp8) sg2Var.e)) {
                        sg2Var.c(j4);
                        ((pa4) xe3Var.d).h.c(16, j4).b();
                    }
                } else {
                    xe3Var.a = true;
                    if (xe3Var.b) {
                        sg2Var.b();
                    }
                }
                long o2 = xe3Var.o();
                this.q0 = o2;
                long j5 = o2 - n17Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    qp8 qp8Var2 = this.b0;
                    qp8Var2.a.b(qp8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        cze.e();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        cze.e();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.s()) {
                    boolean z2 = !this.c0.d;
                    qp8 qp8Var3 = this.b0;
                    this.b0 = x(qp8Var3.b, j5, qp8Var3.c, j5, z2, 6);
                } else {
                    qp8 qp8Var4 = this.b0;
                    qp8Var4.s = j5;
                    qp8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            qp8 qp8Var5 = this.b0;
            qp8Var5.r = n(qp8Var5.q);
            qp8 qp8Var6 = this.b0;
            if (qp8Var6.l && qp8Var6.e == 3 && t0(qp8Var6.a, qp8Var6.b)) {
                qp8 qp8Var7 = this.b0;
                float f2 = 1.0f;
                if (qp8Var7.o.a == 1.0f) {
                    ue3 ue3Var = this.M;
                    long k2 = k(qp8Var7.a, qp8Var7.b.a, qp8Var7.s);
                    long j7 = this.b0.r;
                    if (ue3Var.c != -9223372036854775807L) {
                        long j8 = k2 - j7;
                        if (ue3Var.m == -9223372036854775807L) {
                            ue3Var.m = j8;
                            ue3Var.n = 0L;
                        } else {
                            ue3Var.m = Math.max(j8, (((float) j8) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            ue3Var.n = (9.999871E-4f * ((float) Math.abs(j8 - max))) + (((float) ue3Var.n) * 0.999f);
                        }
                        if (ue3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - ue3Var.l < 1000) {
                                f2 = ue3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        ue3Var.l = SystemClock.elapsedRealtime();
                        long j9 = (ue3Var.n * 3) + ue3Var.m;
                        if (ue3Var.h > j9) {
                            float X = (float) lbf.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j9, ue3Var.e, ue3Var.h - (((ue3Var.k - 1.0f) * X) + ((ue3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j10 = jArr[i];
                                if (j10 > k) {
                                    k = j10;
                                }
                            }
                            ue3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = lbf.k(k2 - (Math.max(0.0f, ue3Var.k - 1.0f) / 1.0E-7f), ue3Var.h, j9);
                            ue3Var.h = k;
                            long j11 = ue3Var.g;
                            if (j11 != -9223372036854775807L && k > j11) {
                                ue3Var.h = j11;
                                k = j11;
                            }
                        }
                        long j12 = k2 - k;
                        if (Math.abs(j12) < ue3Var.a) {
                            ue3Var.k = 1.0f;
                        } else {
                            f2 = lbf.i((f * ((float) j12)) + 1.0f, ue3Var.j, ue3Var.i);
                            ue3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        rp8 rp8Var = new rp8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.c(rp8Var);
                        w(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        long j;
        long j2;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!y(this.K.l)) {
            c = false;
        } else {
            n17 n17Var = this.K.l;
            if (!n17Var.e) {
                j = 0;
            } else {
                j = n17Var.a.j();
            }
            long n = n(j);
            n17 n17Var2 = this.K.i;
            if (t0(this.b0.a, n17Var.g.a)) {
                j2 = this.M.h;
            } else {
                j2 = -9223372036854775807L;
            }
            mq8 mq8Var = this.O;
            dqe dqeVar = this.b0.a;
            h77 h77Var = n17Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            eh6 eh6Var = new eh6(mq8Var, dqeVar, h77Var, n, f, this.g0, j2);
            c = this.f.c(eh6Var);
            n17 n17Var3 = this.K.i;
            if (!c && n17Var3.e && n < 500000 && this.x > 0) {
                n17Var3.a.n(this.b0.s);
                c = this.f.c(eh6Var);
            }
        }
        this.i0 = c;
        if (c) {
            n17 n17Var4 = this.K.l;
            n17Var4.getClass();
            vh6 vh6Var = new vh6();
            vh6Var.a = this.q0 - n17Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            wyh.f(z);
            vh6Var.b = f2;
            long j3 = this.h0;
            if (j3 < 0 && j3 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            wyh.f(z2);
            vh6Var.c = j3;
            wh6 wh6Var = new wh6(vh6Var);
            if (n17Var4.m == null) {
                z3 = true;
            }
            wyh.q(z3);
            n17Var4.a.t(wh6Var);
        }
        x0();
    }

    public final void C0(dqe dqeVar, h77 h77Var, dqe dqeVar2, h77 h77Var2, long j, boolean z) {
        Object obj;
        rp8 rp8Var;
        boolean t0 = t0(dqeVar, h77Var);
        Object obj2 = h77Var.a;
        if (!t0) {
            if (h77Var.c()) {
                rp8Var = rp8.d;
            } else {
                rp8Var = this.b0.o;
            }
            xe3 xe3Var = this.y;
            if (!xe3Var.j().equals(rp8Var)) {
                this.h.i(16);
                xe3Var.c(rp8Var);
                w(this.b0.o, rp8Var.a, false, false);
                return;
            }
            return;
        }
        aqe aqeVar = this.w;
        int i = dqeVar.g(obj2, aqeVar).c;
        cqe cqeVar = this.s;
        dqeVar.n(i, cqeVar);
        o07 o07Var = cqeVar.i;
        String str = lbf.a;
        ue3 ue3Var = this.M;
        ue3Var.getClass();
        ue3Var.c = lbf.X(o07Var.a);
        ue3Var.f = lbf.X(o07Var.b);
        ue3Var.g = lbf.X(o07Var.c);
        float f = o07Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ue3Var.j = f;
        float f2 = o07Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ue3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ue3Var.c = -9223372036854775807L;
        }
        ue3Var.a();
        if (j != -9223372036854775807L) {
            ue3Var.d = k(dqeVar, obj2, j);
            ue3Var.a();
            return;
        }
        Object obj3 = cqeVar.a;
        if (!dqeVar2.p()) {
            obj = dqeVar2.m(dqeVar2.g(h77Var2.a, aqeVar).c, cqeVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        ue3Var.d = -9223372036854775807L;
        ue3Var.a();
    }

    public final void D() {
        boolean z;
        boolean z2;
        p17 p17Var = this.K;
        p17Var.p();
        n17 n17Var = p17Var.m;
        if (n17Var != null) {
            kt6 kt6Var = n17Var.a;
            if ((!n17Var.d || n17Var.e) && !kt6Var.f()) {
                dqe dqeVar = this.b0.a;
                if (n17Var.e) {
                    kt6Var.u();
                }
                for (ve3 ve3Var : this.f.p.values()) {
                    if (ve3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!n17Var.d) {
                    long j = n17Var.g.b;
                    n17Var.d = true;
                    kt6Var.r(this, j);
                    return;
                }
                vh6 vh6Var = new vh6();
                vh6Var.a = this.q0 - n17Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                wyh.f(z);
                vh6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                wyh.f(z2);
                vh6Var.c = j2;
                wh6 wh6Var = new wh6(vh6Var);
                if (n17Var.m != null) {
                    z3 = false;
                }
                wyh.q(z3);
                kt6Var.t(wh6Var);
            }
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
        boolean z;
        boolean z2;
        ma4 ma4Var = this.c0;
        qp8 qp8Var = this.b0;
        boolean z3 = ma4Var.a;
        if (ma4Var.b != qp8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        ma4Var.a = z4;
        ma4Var.b = qp8Var;
        if (z4) {
            if (!qp8Var.a.p()) {
                qp8 qp8Var2 = this.b0;
                if (qp8Var2.a.b(qp8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                qp8 qp8Var3 = this.b0;
                wyh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", qp8Var3.b.a, qp8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            ma4 ma4Var2 = this.c0;
            fa4 fa4Var = this.J.b;
            fa4Var.j.f(new c04(fa4Var, ma4Var2, (byte) 10));
            this.c0 = new ma4(this.b0);
        }
    }

    public final void F(int i) {
        ok9 ok9Var = this.a[i];
        try {
            n17 n17Var = this.K.i;
            n17Var.getClass();
            ui0 d = ok9Var.d(n17Var);
            d.getClass();
            y2a y2aVar = d.r;
            y2aVar.getClass();
            y2aVar.e();
        } catch (IOException | RuntimeException e) {
            byte b = ok9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            fs6 fs6Var = this.K.i.o;
            tgg.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(et4.d(((sa4[]) fs6Var.d)[i].n())), e);
            fs6 fs6Var2 = new fs6((nk9[]) ((nk9[]) fs6Var.c).clone(), (sa4[]) ((sa4[]) fs6Var.d).clone(), (l0f) fs6Var.e, (tz4) fs6Var.f);
            ((nk9[]) fs6Var2.c)[i] = null;
            ((sa4[]) fs6Var2.d)[i] = null;
            g(i);
            n17 n17Var2 = this.K.i;
            n17Var2.a(fs6Var2, this.b0.s, false, new boolean[n17Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new ga4(this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(la4 la4Var) {
        boolean z;
        dqe b;
        this.c0.a(1);
        int i = la4Var.a;
        int i2 = la4Var.b;
        int i3 = la4Var.c;
        xta xtaVar = la4Var.d;
        u77 u77Var = this.L;
        ArrayList arrayList = u77Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        u77Var.k = xtaVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((t77) arrayList.get(min)).d;
            lbf.W(i, i2, i3, arrayList);
            while (min <= max) {
                t77 t77Var = (t77) arrayList.get(min);
                t77Var.d = i4;
                i4 += t77Var.a.o.e.o();
                min++;
            }
            b = u77Var.b();
        } else {
            b = u77Var.b();
        }
        u(b, false);
    }

    public final void J() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        O(false, false, false, true);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.p;
        long id = Thread.currentThread().getId();
        long j = we3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        wyh.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        we3Var.q = id;
        mq8 mq8Var = this.O;
        ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
        if (ve3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(mq8Var, obj);
        } else {
            ve3Var.a++;
        }
        ve3 ve3Var2 = (ve3) concurrentHashMap.get(mq8Var);
        ve3Var2.getClass();
        Integer num = (Integer) we3Var.o.get(mq8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = we3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        ve3Var2.c = i;
        ve3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        qp8 qp8Var = this.b0;
        boolean z2 = qp8Var.l;
        A0(this.T.c(qp8Var.e, z2), qp8Var.n, qp8Var.m, z2);
        u77 u77Var = this.L;
        ArrayList arrayList = u77Var.c;
        wyh.q(!u77Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            t77 t77Var = (t77) arrayList.get(i3);
            u77Var.e(t77Var);
            u77Var.h.add(t77Var);
        }
        u77Var.l = true;
        this.h.j(2);
    }

    public final void K(rt2 rt2Var) {
        jya jyaVar;
        try {
            O(true, false, true, false);
            L();
            we3 we3Var = this.f;
            mq8 mq8Var = this.O;
            ConcurrentHashMap concurrentHashMap = we3Var.p;
            ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
            if (ve3Var != null) {
                int i = ve3Var.a - 1;
                ve3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(mq8Var);
                    we3Var.d();
                }
            }
            if (we3Var.p.isEmpty()) {
                we3Var.q = -1L;
            }
            y10 y10Var = this.T;
            y10Var.c = null;
            y10Var.a();
            y10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                wyh.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (jyaVar = hg3Var.i) != null) {
                jyaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            rt2Var.e();
        }
    }

    public final void L() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            ui0 ui0Var = this.b[i];
            synchronized (ui0Var.a) {
                ui0Var.M = null;
            }
            ok9 ok9Var = this.a[i];
            ui0 ui0Var2 = ok9Var.a;
            boolean z2 = true;
            if (ui0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            ui0Var2.t();
            ok9Var.e = false;
            ui0 ui0Var3 = ok9Var.c;
            if (ui0Var3 != null) {
                if (ui0Var3.n != 0) {
                    z2 = false;
                }
                wyh.q(z2);
                ui0Var3.t();
                ok9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, xta xtaVar) {
        boolean z = true;
        this.c0.a(1);
        u77 u77Var = this.L;
        u77Var.getClass();
        if (i < 0 || i > i2 || i2 > u77Var.c.size()) {
            z = false;
        }
        wyh.f(z);
        u77Var.k = xtaVar;
        u77Var.f(i, i2);
        u(u77Var.b(), false);
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.N():void");
    }

    public final void O(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.O(boolean, boolean, boolean, boolean):void");
    }

    public final void P() {
        boolean z;
        n17 n17Var = this.K.i;
        if (n17Var != null && n17Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void Q(long j, boolean z) {
        p17 p17Var;
        long j2;
        ok9[] ok9VarArr;
        sa4[] sa4VarArr;
        n17 n17Var = this.K.i;
        if (n17Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = n17Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((sg2) this.y.c).a(j3);
        for (ok9 ok9Var : this.a) {
            long j4 = this.q0;
            ui0 d = ok9Var.d(n17Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (n17 n17Var2 = p17Var.i; n17Var2 != null; n17Var2 = n17Var2.m) {
            for (sa4 sa4Var : (sa4[]) n17Var2.o.d) {
                if (sa4Var != null) {
                    sa4Var.s();
                }
            }
        }
    }

    public final void R(dqe dqeVar, dqe dqeVar2) {
        if (dqeVar.p() && dqeVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            eu2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        ok9[] ok9VarArr;
        n17 n17Var;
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
        for (ok9 ok9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            ui0 ui0Var = ok9Var.c;
            ui0 ui0Var2 = ok9Var.a;
            if (ok9.k(ui0Var2)) {
                j2 = ui0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (ui0Var != null && ui0Var.n != 0) {
                j2 = Math.min(j2, ui0Var.g(j5, j6));
            }
            j3 = Math.min(j3, lbf.n0(j2));
        }
        if (this.b0.m()) {
            n17 n17Var2 = this.K.i;
            if (n17Var2 != null) {
                n17Var = n17Var2.m;
            } else {
                n17Var = null;
            }
            if (n17Var != null) {
                if ((((float) lbf.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) n17Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void V(boolean z) {
        h77 h77Var = this.K.i.g.a;
        long X = X(h77Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            qp8 qp8Var = this.b0;
            this.b0 = x(h77Var, X, qp8Var.c, qp8Var.d, z, 5);
        }
    }

    public final void W(defpackage.oa4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.W(oa4):void");
    }

    public final long X(h77 h77Var, long j, boolean z, boolean z2) {
        p17 p17Var;
        ok9[] ok9VarArr;
        boolean z3;
        ok9[] ok9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        n17 n17Var = this.K.i;
        n17 n17Var2 = n17Var;
        while (n17Var2 != null && !h77Var.equals(n17Var2.g.a)) {
            n17Var2 = n17Var2.m;
        }
        if (z || n17Var != n17Var2 || (n17Var2 != null && n17Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.x0 = -9223372036854775807L;
            if (n17Var2 != null) {
                while (true) {
                    p17Var = this.K;
                    if (p17Var.i == n17Var2) {
                        break;
                    }
                    p17Var.a();
                }
                p17Var.s(n17Var2);
                n17Var2.p = 1000000000000L;
                wyh.q(!z());
                j(this.K.d().e(), new boolean[this.a.length]);
                a0(n17Var2);
            }
        }
        f();
        if (this.X) {
            for (ok9 ok9Var : this.a) {
                if (ok9Var.j() && ((b = ok9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        p17 p17Var2 = this.K;
        if (n17Var2 != null) {
            p17Var2.s(n17Var2);
            if (!n17Var2.e) {
                n17Var2.g = n17Var2.g.b(j, -9223372036854775807L);
            } else if (n17Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && n17Var2.g.a.equals(this.b0.b)) {
                        long j2 = n17Var2.p + j;
                        boolean z5 = true;
                        for (ok9 ok9Var2 : this.a) {
                            if (ok9Var2.j()) {
                                ui0 d = ok9Var2.d(n17Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            kt6 kt6Var = n17Var2.a;
                            long j3 = this.b0.s;
                            c9a c9aVar = c9a.e;
                            if (kt6Var.k(j3, c9aVar) == n17Var2.a.k(j, c9aVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = n17Var2.a.m(j);
                n17Var2.a.n(j - this.x);
            }
            Q(j, z4);
            C();
        } else {
            p17Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(qq8 qq8Var) {
        qq8Var.getClass();
        krb krbVar = this.h;
        if (qq8Var.e == this.r) {
            synchronized (qq8Var) {
            }
            try {
                qq8Var.a.d(qq8Var.c, qq8Var.d);
                qq8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                krbVar.j(2);
                return;
            } catch (Throwable th) {
                qq8Var.a(true);
                throw th;
            }
        }
        krbVar.c(15, qq8Var).b();
    }

    public final void Z(qq8 qq8Var) {
        Looper looper = qq8Var.e;
        if (!looper.getThread().isAlive()) {
            tgg.g("TAG", "Trying to send message on a dead thread.");
            qq8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new xy3(this, qq8Var));
    }

    @Override
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(n17 n17Var) {
        for (int i = 0; i < this.a.length; i++) {
            n17Var.h[i] = true;
        }
    }

    public final void b(ka4 ka4Var, int i) {
        this.c0.a(1);
        u77 u77Var = this.L;
        if (i == -1) {
            i = u77Var.c.size();
        }
        u(u77Var.a(i, ka4Var.a, ka4Var.b), false);
    }

    public final void b0(defpackage.n10 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.b0(n10, boolean):void");
    }

    public final void c() {
        ok9[] ok9VarArr;
        e5a e5aVar;
        for (ok9 ok9Var : this.a) {
            if (this.X) {
                e5aVar = this.W;
            } else {
                e5aVar = null;
            }
            ok9Var.a.d(18, e5aVar);
            ui0 ui0Var = ok9Var.c;
            if (ui0Var != null) {
                ui0Var.d(18, e5aVar);
            }
        }
    }

    public final void c0(int i) {
        ok9[] ok9VarArr;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            byte b = ui0Var.b;
            if (b == 1 || b == 2) {
                ui0Var.d(10, Integer.valueOf(i));
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override
    public final void d(m17 m17Var) {
        this.h.c(8, m17Var).b();
    }

    public final void d0(boolean z, rt2 rt2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (ok9 ok9Var : this.a) {
                    ok9Var.n();
                }
            }
        }
        if (rt2Var != null) {
            rt2Var.e();
        }
    }

    public final boolean e() {
        if (this.S) {
            for (ok9 ok9Var : this.a) {
                if (ok9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(ia4 ia4Var) {
        ok9[] ok9VarArr;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 4) {
                ui0Var.d(23, ia4Var);
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(23, ia4Var);
                }
            }
        }
    }

    public final void f() {
        ok9[] ok9VarArr;
        boolean z;
        ui0 ui0Var;
        if (this.S && e()) {
            for (ok9 ok9Var : this.a) {
                int c = ok9Var.c();
                xe3 xe3Var = this.y;
                if (ok9Var.g()) {
                    byte b = ok9Var.d;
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
                            ui0Var = ok9Var.a;
                        } catch (RuntimeException e) {
                            tgg.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ui0Var = ok9Var.c;
                        ui0Var.getClass();
                    }
                    ok9Var.a(ui0Var, xe3Var);
                    try {
                        ok9Var.l(z);
                    } catch (RuntimeException e2) {
                        tgg.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ok9Var.d = b2;
                }
                this.o0 -= c - ok9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void f0(ka4 ka4Var) {
        this.c0.a(1);
        int i = ka4Var.c;
        xta xtaVar = ka4Var.b;
        ArrayList arrayList = ka4Var.a;
        if (i != -1) {
            this.p0 = new oa4(new vq8(arrayList, xtaVar), ka4Var.c, ka4Var.d);
        }
        u77 u77Var = this.L;
        ArrayList arrayList2 = u77Var.c;
        u77Var.f(0, arrayList2.size());
        u(u77Var.a(arrayList2.size(), arrayList, xtaVar), false);
    }

    public final void g(int i) {
        ok9[] ok9VarArr = this.a;
        int c = ok9VarArr[i].c();
        ok9 ok9Var = ok9VarArr[i];
        ui0 ui0Var = ok9Var.a;
        xe3 xe3Var = this.y;
        ok9Var.a(ui0Var, xe3Var);
        ui0 ui0Var2 = ok9Var.c;
        if (ui0Var2 != null) {
            byte b = ok9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ok9Var.a(ui0Var2, xe3Var);
            ok9Var.l(false);
            if (z) {
                ui0 ui0Var3 = ok9Var.a;
                ui0Var2.getClass();
                ui0Var2.d(17, ui0Var3);
            }
        }
        ok9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.h():void");
    }

    public final void h0(rp8 rp8Var) {
        this.h.i(16);
        xe3 xe3Var = this.y;
        xe3Var.c(rp8Var);
        rp8 j = xe3Var.j();
        w(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        krb krbVar;
        int i2;
        n17 n17Var;
        h77 h77Var;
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
                    h();
                    break;
                case 3:
                    W((oa4) message.obj);
                    break;
                case 4:
                    h0((rp8) message.obj);
                    break;
                case 5:
                    this.V = (c9a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((rt2) message.obj);
                    return true;
                case 8:
                    v((m17) message.obj);
                    break;
                case 9:
                    r((m17) message.obj);
                    break;
                case 10:
                    this.d.i((j0f) message.obj);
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
                    d0(z3, (rt2) message.obj);
                    break;
                case 14:
                    Y((qq8) message.obj);
                    break;
                case 15:
                    Z((qq8) message.obj);
                    break;
                case 16:
                    rp8 rp8Var = (rp8) message.obj;
                    w(rp8Var, rp8Var.a, true, false);
                    break;
                case 17:
                    f0((ka4) message.obj);
                    break;
                case 18:
                    b((ka4) message.obj, message.arg1);
                    break;
                case 19:
                    I((la4) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (xta) message.obj);
                    break;
                case 21:
                    n0((xta) message.obj);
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
                    this.U = z5;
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
                    i0((q94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (rt2) pair.second);
                    break;
                case 31:
                    n10 n10Var = (n10) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(n10Var, z6);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    o(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((gef) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    oa4 oa4Var = this.Z;
                    if (oa4Var != null) {
                        W(oa4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((e5a) message.obj);
                    break;
                case 39:
                    e0((ia4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (RuntimeException e) {
            o94 o94Var = new o94(2, e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1004);
            tgg.e("ExoPlayerImplInternal", "Playback error", o94Var);
            v0(true, false);
            this.b0 = this.b0.f(o94Var);
        } catch (jj0 e2) {
            s(e2, 1002);
        } catch (l93 e3) {
            s(e3, e3.a);
        } catch (IOException e4) {
            s(e4, 2000);
        } catch (o94 e5) {
            e = e5;
            byte b = e.d;
            p17 p17Var = this.K;
            if (b == 1 && e.r == null) {
                ok9 ok9Var = this.a[e.f];
                n17 n17Var2 = p17Var.i;
                while (true) {
                    if (n17Var2 != null) {
                        if (ok9Var.i(n17Var2)) {
                            break;
                        }
                        n17Var2 = n17Var2.m;
                    } else {
                        n17Var2 = p17Var.d();
                        break;
                    }
                }
                if (n17Var2 != null) {
                    e = e.a(n17Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            krb krbVar2 = this.h;
            if (b2 == 1 && (h77Var = e.r) != null && A(i5, h77Var)) {
                this.y0 = true;
                f();
                n17 k = p17Var.k(i5);
                n17 n17Var3 = p17Var.i;
                if (n17Var3 != k) {
                    while (n17Var3 != null) {
                        n17 n17Var4 = n17Var3.m;
                        if (n17Var4 == k) {
                            break;
                        }
                        n17Var3 = n17Var4;
                    }
                }
                p17Var.s(n17Var3);
                if (this.b0.e != 4) {
                    C();
                    krbVar2.j(2);
                }
            } else {
                o94 o94Var2 = this.u0;
                if (o94Var2 != null) {
                    o94Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && p17Var.i != p17Var.f()) {
                    n17 n17Var5 = p17Var.i;
                    while (true) {
                        if (n17Var5 != null) {
                            if (n17Var5.g.a.equals(e.r)) {
                                break;
                            }
                            n17Var5 = n17Var5.m;
                        } else {
                            n17Var5 = p17Var.d();
                            break;
                        }
                    }
                    while (true) {
                        n17Var = p17Var.i;
                        if (n17Var == n17Var5) {
                            break;
                        }
                        p17Var.a();
                    }
                    wyh.k(n17Var);
                    E(message.what);
                    o17 o17Var = n17Var.g;
                    h77 h77Var2 = o17Var.a;
                    long j = o17Var.b;
                    krbVar = krbVar2;
                    this.b0 = x(h77Var2, j, o17Var.d, j, true, 0);
                } else {
                    krbVar = krbVar2;
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    tgg.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    jrb c = krbVar.c(25, e);
                    Handler handler = krbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    tgg.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (u88 e6) {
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
        } catch (yu3 e7) {
            s(e7, e7.a);
        }
        E(message.what);
        return true;
    }

    public final void i(n17 n17Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        ok9 ok9Var = this.a[i];
        boolean j2 = ok9Var.j();
        ui0 ui0Var = ok9Var.a;
        if (!j2) {
            if (n17Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            fs6 fs6Var = n17Var.o;
            nk9 nk9Var = ((nk9[]) fs6Var.c)[i];
            sa4 sa4Var = ((sa4[]) fs6Var.d)[i];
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
            y2a y2aVar = n17Var.c[i];
            long j3 = n17Var.p;
            h77 h77Var = n17Var.g.a;
            ui0 ui0Var2 = ok9Var.c;
            if (sa4Var != null) {
                i2 = sa4Var.length();
            } else {
                i2 = 0;
            }
            et4[] et4VarArr = new et4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                sa4Var.getClass();
                et4VarArr[i3] = sa4Var.i(i3);
            }
            byte b = ok9Var.d;
            xe3 xe3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                ok9Var.f = true;
                ui0Var2.getClass();
                if (ui0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                wyh.q(z6);
                ui0Var2.d = nk9Var;
                ui0Var2.K = h77Var;
                ui0Var2.n = (byte) 1;
                ui0Var2.q(z4, z2);
                ui0Var2.C(et4VarArr, y2aVar, j, j3, h77Var);
                ui0Var2.D(j, z4, true);
                xe3Var.f(ui0Var2);
            } else {
                ok9Var.e = true;
                if (ui0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                wyh.q(z5);
                ui0Var.d = nk9Var;
                ui0Var.K = h77Var;
                ui0Var.n = (byte) 1;
                ui0Var.q(z4, z2);
                ui0Var.C(et4VarArr, y2aVar, j, j3, h77Var);
                ui0Var.D(j, z4, true);
                xe3Var.f(ui0Var);
            }
            ja4 ja4Var = new ja4(this);
            ui0 d = ok9Var.d(n17Var);
            d.getClass();
            d.d(11, ja4Var);
            if (z3 && z2) {
                ok9Var.p();
            }
        }
    }

    public final void i0(q94 q94Var) {
        this.w0 = q94Var;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.getClass();
        q94Var.getClass();
        if (!p17Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < p17Var.q.size(); i++) {
                ((n17) p17Var.q.get(i)).i();
            }
            p17Var.q = arrayList;
            p17Var.m = null;
            p17Var.p();
        }
    }

    public final void j(long j, boolean[] zArr) {
        ok9[] ok9VarArr;
        pa4 pa4Var;
        long j2;
        wyh.q(!z());
        n17 d = this.K.d();
        fs6 fs6Var = d.o;
        int i = 0;
        while (true) {
            ok9VarArr = this.a;
            if (i >= ok9VarArr.length) {
                break;
            }
            if (!fs6Var.s(i)) {
                ok9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ok9VarArr.length) {
            if (fs6Var.s(i2) && !ok9VarArr[i2].i(d)) {
                pa4Var = this;
                j2 = j;
                pa4Var.i(d, i2, zArr[i2], j2);
            } else {
                pa4Var = this;
                j2 = j;
            }
            i2++;
            this = pa4Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.j0 = i;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.g = i;
        int w = p17Var.w(dqeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(dqe dqeVar, Object obj, long j) {
        aqe aqeVar = this.w;
        int i = dqeVar.g(obj, aqeVar).c;
        cqe cqeVar = this.s;
        dqeVar.n(i, cqeVar);
        if (cqeVar.e == -9223372036854775807L || !cqeVar.a() || !cqeVar.h) {
            return -9223372036854775807L;
        }
        return lbf.X(lbf.G(cqeVar.f) - cqeVar.e) - (j + aqeVar.e);
    }

    public final void k0(boolean z) {
        if (!z) {
            oa4 oa4Var = this.Z;
            krb krbVar = this.h;
            if (oa4Var != null && this.Y && !krbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new l23(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            krbVar.i(37);
            oa4 oa4Var2 = this.Z;
            if (oa4Var2 != null) {
                W(oa4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final Pair l(dqe dqeVar) {
        long j = 0;
        if (dqeVar.p()) {
            return Pair.create(qp8.u, 0L);
        }
        int a = dqeVar.a(this.k0);
        Pair i = dqeVar.i(this.s, this.w, a, -9223372036854775807L);
        h77 u = this.K.u(this.b0, dqeVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            aqe aqeVar = this.w;
            dqeVar.g(obj, aqeVar);
            if (u.c == aqeVar.e(u.b)) {
                fa faVar = fa.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(e5a e5aVar) {
        this.W = e5aVar;
        c();
    }

    public final long m(n17 n17Var, int i) {
        if (n17Var == null) {
            return 0L;
        }
        if (n17Var.e) {
            ok9[] ok9VarArr = this.a;
            if (ok9VarArr[i].i(n17Var)) {
                ui0 d = ok9VarArr[i].d(n17Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return n17Var.p;
    }

    public final void m0(boolean z) {
        this.k0 = z;
        dqe dqeVar = this.b0.a;
        p17 p17Var = this.K;
        p17Var.h = z;
        int w = p17Var.w(dqeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(long j) {
        n17 n17Var = this.K.l;
        if (n17Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - n17Var.p));
    }

    public final void n0(xta xtaVar) {
        this.c0.a(1);
        u77 u77Var = this.L;
        int size = u77Var.c.size();
        if (xtaVar.c() != size) {
            xtaVar = xtaVar.a().b(0, size);
        }
        u77Var.k = xtaVar;
        u(u77Var.b(), false);
    }

    public final void o(int i) {
        qp8 qp8Var = this.b0;
        A0(i, qp8Var.n, qp8Var.m, qp8Var.l);
    }

    public final void o0(int i) {
        qp8 qp8Var = this.b0;
        if (qp8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && qp8Var.p) {
                qp8Var = qp8Var.i(false);
                this.b0 = qp8Var;
            }
            this.b0 = qp8Var.h(i);
        }
    }

    @Override
    public final void p(iia iiaVar) {
        this.h.c(9, (m17) iiaVar).b();
    }

    public final void p0(gef gefVar) {
        ok9[] ok9VarArr;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            byte b = ui0Var.b;
            if (b == 2 || b == 4) {
                ui0Var.d(7, gefVar);
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(7, gefVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.z0);
    }

    public final void q0(Object obj, rt2 rt2Var) {
        ok9[] ok9VarArr;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 2) {
                byte b = ok9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    ui0Var.d(1, obj);
                } else {
                    ui0 ui0Var2 = ok9Var.c;
                    ui0Var2.getClass();
                    ui0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (rt2Var != null) {
            rt2Var.e();
        }
    }

    public final void r(m17 m17Var) {
        p17 p17Var = this.K;
        n17 n17Var = p17Var.l;
        if (n17Var != null && n17Var.a == m17Var) {
            p17Var.r(this.q0);
            C();
            return;
        }
        n17 n17Var2 = p17Var.m;
        if (n17Var2 != null && n17Var2.a == m17Var) {
            D();
        }
    }

    public final void r0(float f) {
        ok9[] ok9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.a;
            if (ui0Var.b == 1) {
                ui0Var.d(2, Float.valueOf(f2));
                ui0 ui0Var2 = ok9Var.c;
                if (ui0Var2 != null) {
                    ui0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        o94 o94Var = new o94(0, iOException, i);
        n17 n17Var = this.K.i;
        if (n17Var != null) {
            o94Var = o94Var.a(n17Var.g.a);
        }
        tgg.e("ExoPlayerImplInternal", "Playback error", o94Var);
        v0(false, false);
        this.b0 = this.b0.f(o94Var);
    }

    public final boolean s0() {
        qp8 qp8Var = this.b0;
        if (qp8Var.l && qp8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(boolean z) {
        h77 h77Var;
        long d;
        n17 n17Var = this.K.l;
        if (n17Var == null) {
            h77Var = this.b0.b;
        } else {
            h77Var = n17Var.g.a;
        }
        boolean equals = this.b0.k.equals(h77Var);
        if (!equals) {
            this.b0 = this.b0.c(h77Var);
        }
        qp8 qp8Var = this.b0;
        if (n17Var == null) {
            d = qp8Var.s;
        } else {
            d = n17Var.d();
        }
        qp8Var.q = d;
        qp8 qp8Var2 = this.b0;
        qp8Var2.r = n(qp8Var2.q);
        if ((!equals || z) && n17Var != null && n17Var.e) {
            y0(n17Var.g.a, n17Var.o);
        }
    }

    public final boolean t0(dqe dqeVar, h77 h77Var) {
        if (!h77Var.c() && !dqeVar.p()) {
            int i = dqeVar.g(h77Var.a, this.w).c;
            cqe cqeVar = this.s;
            dqeVar.n(i, cqeVar);
            if (cqeVar.a() && cqeVar.h && cqeVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(defpackage.dqe r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.u(dqe, boolean):void");
    }

    public final void u0() {
        n17 n17Var = this.K.i;
        if (n17Var != null) {
            fs6 fs6Var = n17Var.o;
            int i = 0;
            while (true) {
                ok9[] ok9VarArr = this.a;
                if (i < ok9VarArr.length) {
                    if (fs6Var.s(i)) {
                        ok9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(m17 m17Var) {
        n17 n17Var;
        pa4 pa4Var;
        p17 p17Var = this.K;
        n17 n17Var2 = p17Var.l;
        xe3 xe3Var = this.y;
        if (n17Var2 != null && n17Var2.a == m17Var) {
            n17Var2.getClass();
            if (!n17Var2.e) {
                float f = xe3Var.j().a;
                qp8 qp8Var = this.b0;
                n17Var2.f(f, qp8Var.a, qp8Var.l);
            }
            y0(n17Var2.g.a, n17Var2.o);
            if (n17Var2 == p17Var.i) {
                Q(n17Var2.g.b, true);
                wyh.q(!z());
                j(p17Var.d().e(), new boolean[this.a.length]);
                a0(n17Var2);
                qp8 qp8Var2 = this.b0;
                h77 h77Var = qp8Var2.b;
                long j = n17Var2.g.b;
                pa4Var = this;
                pa4Var.b0 = x(h77Var, j, qp8Var2.c, j, false, 5);
            } else {
                pa4Var = this;
            }
            pa4Var.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i < p17Var.q.size()) {
                n17Var = (n17) p17Var.q.get(i);
                if (n17Var.a == m17Var) {
                    break;
                }
                i++;
            } else {
                n17Var = null;
                break;
            }
        }
        if (n17Var != null) {
            wyh.q(!n17Var.e);
            float f2 = xe3Var.j().a;
            qp8 qp8Var3 = this.b0;
            n17Var.f(f2, qp8Var3.a, qp8Var3.l);
            n17 n17Var3 = p17Var.m;
            if (n17Var3 != null && n17Var3.a == m17Var) {
                D();
            }
        }
    }

    public final void v0(boolean z, boolean z2) {
        boolean z3;
        if (!z && this.l0) {
            z3 = false;
        } else {
            z3 = true;
        }
        O(z3, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.p;
        mq8 mq8Var = this.O;
        ve3 ve3Var = (ve3) concurrentHashMap.get(mq8Var);
        if (ve3Var != null) {
            int i = ve3Var.a - 1;
            ve3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(mq8Var);
                we3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(rp8 rp8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(rp8Var);
        }
        float f2 = rp8Var.a;
        n17 n17Var = this.K.i;
        while (true) {
            i = 0;
            if (n17Var == null) {
                break;
            }
            sa4[] sa4VarArr = (sa4[]) n17Var.o.d;
            int length = sa4VarArr.length;
            while (i < length) {
                sa4 sa4Var = sa4VarArr[i];
                if (sa4Var != null) {
                    sa4Var.q(f2);
                }
                i++;
            }
            n17Var = n17Var.m;
        }
        ok9[] ok9VarArr = this.a;
        int length2 = ok9VarArr.length;
        while (i < length2) {
            ok9 ok9Var = ok9VarArr[i];
            float f3 = rp8Var.a;
            ok9Var.a.E(f, f3);
            ui0 ui0Var = ok9Var.c;
            if (ui0Var != null) {
                ui0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        ok9[] ok9VarArr;
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        sg2 sg2Var = (sg2) xe3Var.c;
        if (sg2Var.c) {
            sg2Var.a(sg2Var.o());
            sg2Var.c = false;
        }
        for (ok9 ok9Var : this.a) {
            ui0 ui0Var = ok9Var.c;
            ui0 ui0Var2 = ok9Var.a;
            if (ok9.k(ui0Var2)) {
                ok9.b(ui0Var2);
            }
            if (ui0Var != null && ui0Var.n != 0) {
                ok9.b(ui0Var);
            }
        }
    }

    public final qp8 x(h77 h77Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        gj9 gj9Var;
        n17 n17Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && h77Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        P();
        qp8 qp8Var = this.b0;
        b0f b0fVar = qp8Var.h;
        fs6 fs6Var = qp8Var.i;
        List list = qp8Var.j;
        if (this.L.l) {
            n17 n17Var2 = this.K.i;
            if (n17Var2 == null) {
                b0fVar = b0f.d;
                fs6Var = this.e;
            } else {
                b0fVar = n17Var2.n;
                fs6Var = n17Var2.o;
            }
            sa4[] sa4VarArr = (sa4[]) fs6Var.d;
            ?? yu5Var = new yu5(4);
            boolean z6 = false;
            for (sa4 sa4Var : sa4VarArr) {
                if (sa4Var != null) {
                    on7 on7Var = sa4Var.i(0).m;
                    if (on7Var == null) {
                        yu5Var.c(new on7(new mn7[0]));
                    } else {
                        yu5Var.c(on7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                gj9Var = yu5Var.g();
            } else {
                yr4 yr4Var = fv5.b;
                gj9Var = gj9.e;
            }
            list = gj9Var;
            if (n17Var2 != null) {
                o17 o17Var = n17Var2.g;
                if (o17Var.d != j2) {
                    n17Var2.g = o17Var.a(j2);
                }
            }
            ok9[] ok9VarArr = this.a;
            if (!z() && (n17Var = this.K.i) != null) {
                fs6 fs6Var2 = n17Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < ok9VarArr.length) {
                        if (fs6Var2.s(i2)) {
                            if (ok9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((nk9[]) fs6Var2.c)[i2].a != 0) {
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
        } else if (!h77Var.equals(qp8Var.b)) {
            b0fVar = b0f.d;
            fs6Var = this.e;
            yr4 yr4Var2 = fv5.b;
            list = gj9.e;
        }
        fs6 fs6Var3 = fs6Var;
        List list2 = list;
        b0f b0fVar2 = b0fVar;
        if (z) {
            ma4 ma4Var = this.c0;
            if (ma4Var.d && ma4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wyh.f(z3);
            } else {
                ma4Var.a = true;
                ma4Var.d = true;
                ma4Var.e = i;
            }
        }
        qp8 qp8Var2 = this.b0;
        return qp8Var2.d(h77Var, j, j2, j3, n(qp8Var2.q), b0fVar2, fs6Var3, list2);
    }

    public final void x0() {
        boolean z;
        n17 n17Var = this.K.l;
        if (!this.i0 && (n17Var == null || !n17Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        qp8 qp8Var = this.b0;
        if (z != qp8Var.g) {
            this.b0 = qp8Var.b(z);
        }
    }

    public final void y0(defpackage.h77 r9, defpackage.fs6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pa4.y0(h77, fs6):void");
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            p17 p17Var = this.K;
            if (p17Var.i != p17Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        u77 u77Var = this.L;
        u77Var.getClass();
        ArrayList arrayList = u77Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        wyh.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((t77) arrayList.get(i3)).a.t((u07) list.get(i3 - i));
        }
        u(u77Var.b(), false);
    }
}
