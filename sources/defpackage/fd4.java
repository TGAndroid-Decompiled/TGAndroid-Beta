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
public final class fd4 implements Handler.Callback, w57, jyc {
    public static final long A0 = ovc.n0(10000);
    public final ArrayList H;
    public final dzb I;
    public final lc4 J;
    public final a67 K;
    public final fc7 L;
    public final sg3 M;
    public final short N;
    public final wv8 O;
    public final boolean P;
    public final je3 Q;
    public final fzb R;
    public final boolean S;
    public final p10 T;
    public boolean U;
    public tfa V;
    public vba W;
    public boolean X;
    public boolean Y;
    public ed4 Z;
    public final pq9[] a;
    public int a0;
    public final qi0[] b;
    public av8 b0;
    public final boolean[] c;
    public cd4 c0;
    public final fi3 d;
    public boolean d0;
    public final sw6 e;
    public boolean e0;
    public final ug3 f;
    public boolean f0;
    public boolean g0;
    public final fzb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final i6g n;
    public boolean n0;
    public int o0;
    public ed4 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final tac s;
    public int s0;
    public boolean t0;
    public dc4 u0;
    public long v0;
    public final rac w;
    public fc4 w0;
    public final long x;
    public long x0;
    public final vg3 y;
    public boolean y0;
    public float z0;

    public fd4(Context context, qi0[] qi0VarArr, qi0[] qi0VarArr2, fi3 fi3Var, sw6 sw6Var, ug3 ug3Var, ve3 ve3Var, int i, boolean z, je3 je3Var, tfa tfaVar, sg3 sg3Var, long j, boolean z2, Looper looper, dzb dzbVar, lc4 lc4Var, wv8 wv8Var, final jyc jycVar, boolean z3) {
        fc4 fc4Var = fc4.a;
        this.x0 = -9223372036854775807L;
        this.J = lc4Var;
        this.d = fi3Var;
        this.e = sw6Var;
        this.f = ug3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = tfaVar;
        this.M = sg3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = dzbVar;
        this.O = wv8Var;
        this.w0 = fc4Var;
        this.Q = je3Var;
        this.z0 = 1.0f;
        this.W = vba.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = ug3Var.n;
        qac qacVar = uac.a;
        av8 k = av8.k(sw6Var);
        this.b0 = k;
        this.c0 = new cd4(k);
        this.b = new qi0[qi0VarArr.length];
        this.c = new boolean[qi0VarArr.length];
        fi3Var.getClass();
        this.a = new pq9[qi0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < qi0VarArr.length; i2++) {
            qi0 qi0Var = qi0VarArr[i2];
            qi0Var.e = i2;
            qi0Var.f = wv8Var;
            qi0Var.h = dzbVar;
            this.b[i2] = qi0Var;
            qi0 qi0Var2 = this.b[i2];
            synchronized (qi0Var2.a) {
                qi0Var2.M = fi3Var;
            }
            qi0 qi0Var3 = qi0VarArr2[i2];
            if (qi0Var3 != null) {
                qi0Var3.e = i2;
                qi0Var3.f = wv8Var;
                qi0Var3.h = dzbVar;
                z4 = true;
            }
            this.a[i2] = new pq9(qi0VarArr[i2], qi0Var3, i2);
        }
        this.S = z4;
        this.y = new vg3(this, dzbVar);
        this.H = new ArrayList();
        this.s = new tac();
        this.w = new rac();
        nif.q(fi3Var.a == null);
        fi3Var.a = this;
        fi3Var.b = ve3Var;
        fi3Var.g = fi3Var.f;
        this.t0 = true;
        fzb a = dzbVar.a(looper, null);
        this.R = a;
        this.K = new a67(je3Var, a, new b04(this, (byte) 14), qi0VarArr.length);
        this.L = new fc7(this, je3Var, a, wv8Var, ve3Var);
        i6g i6gVar = new i6g((byte) 3);
        this.n = i6gVar;
        Looper p = i6gVar.p();
        this.r = p;
        fzb a2 = dzbVar.a(p, this);
        this.h = a2;
        this.T = new p10(context, p, this);
        a2.c(35, new jyc() {
            @Override
            public final void a(long j2, long j3, ew4 ew4Var, MediaFormat mediaFormat) {
                jycVar.a(j2, j3, ew4Var, mediaFormat);
                fd4.this.a(j2, j3, ew4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new yc4(this)).b();
    }

    public static Pair R(uac uacVar, ed4 ed4Var, boolean z, int i, boolean z2, tac tacVar, rac racVar) {
        uac uacVar2;
        int S;
        uac uacVar3 = ed4Var.a;
        if (!uacVar.p()) {
            if (uacVar3.p()) {
                uacVar2 = uacVar;
            } else {
                uacVar2 = uacVar3;
            }
            try {
                Pair i2 = uacVar2.i(tacVar, racVar, ed4Var.b, ed4Var.c);
                if (!uacVar.equals(uacVar2)) {
                    if (uacVar.b(i2.first) != -1) {
                        if (uacVar2.g(i2.first, racVar).f && uacVar2.m(racVar.c, tacVar, 0L).m == uacVar2.b(i2.first)) {
                            return uacVar.i(tacVar, racVar, uacVar.g(i2.first, racVar).c, ed4Var.c);
                        }
                    } else if (z && (S = S(tacVar, racVar, i, z2, i2.first, uacVar2, uacVar)) != -1) {
                        return uacVar.i(tacVar, racVar, S, -9223372036854775807L);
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

    public static int S(tac tacVar, rac racVar, int i, boolean z, Object obj, uac uacVar, uac uacVar2) {
        tac tacVar2 = tacVar;
        uac uacVar3 = uacVar;
        Object obj2 = uacVar3.m(uacVar3.g(obj, racVar).c, tacVar, 0L).a;
        for (int i2 = 0; i2 < uacVar2.o(); i2++) {
            if (uacVar2.m(i2, tacVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = uacVar3.b(obj);
        int h = uacVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            uac uacVar4 = uacVar3;
            int d = uacVar4.d(b, racVar, tacVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = uacVar2.b(uacVar4.l(d));
            i4++;
            uacVar3 = uacVar4;
            b = d;
            tacVar2 = tacVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return uacVar2.f(i3, racVar, false).c;
    }

    public static boolean x(y57 y57Var) {
        o9a[] o9aVarArr;
        long i;
        if (y57Var != null) {
            try {
                yx6 yx6Var = y57Var.a;
                if (!y57Var.e) {
                    yx6Var.l();
                } else {
                    for (o9a o9aVar : y57Var.c) {
                        if (o9aVar != null) {
                            o9aVar.g();
                        }
                    }
                }
                if (!y57Var.e) {
                    i = 0;
                } else {
                    i = yx6Var.i();
                }
                if (i != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A() {
        y57 y57Var = this.K.i;
        long j = y57Var.g.e;
        if (y57Var.e) {
            if (j == -9223372036854775807L || this.b0.s < j || !s0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2;
        id4[] id4VarArr;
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
        av8 av8Var = this.b0;
        if (av8Var.l != z2 || av8Var.n != i2 || av8Var.m != i3) {
            this.b0 = av8Var.e(i3, i2, z2);
            D0(false, false);
            a67 a67Var = this.K;
            for (y57 y57Var = a67Var.i; y57Var != null; y57Var = y57Var.m) {
                for (id4 id4Var : (id4[]) y57Var.o.d) {
                    if (id4Var != null) {
                        id4Var.h(z2);
                    }
                }
            }
            if (!s0()) {
                w0();
                B0();
                av8 av8Var2 = this.b0;
                if (av8Var2.p) {
                    this.b0 = av8Var2.i(false);
                }
                a67Var.r(this.q0);
                return;
            }
            int i4 = this.b0.e;
            fzb fzbVar = this.h;
            if (i4 == 3) {
                vg3 vg3Var = this.y;
                vg3Var.b = true;
                ((ji2) vg3Var.c).c();
                u0();
                fzbVar.j(2);
            } else if (i4 == 2) {
                fzbVar.j(2);
            }
        }
    }

    public final void B() {
        long i;
        long j;
        boolean c;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (!x(this.K.l)) {
            c = false;
        } else {
            y57 y57Var = this.K.l;
            if (!y57Var.e) {
                i = 0;
            } else {
                i = y57Var.a.i();
            }
            long m = m(i);
            y57 y57Var2 = this.K.i;
            if (t0(this.b0.a, y57Var.g.a)) {
                j = this.M.h;
            } else {
                j = -9223372036854775807L;
            }
            wv8 wv8Var = this.O;
            uac uacVar = this.b0.a;
            sb7 sb7Var = y57Var.g.a;
            float f = this.y.j().a;
            boolean z4 = this.b0.l;
            em6 em6Var = new em6(wv8Var, uacVar, sb7Var, m, f, this.g0, j);
            c = this.f.c(em6Var);
            y57 y57Var3 = this.K.i;
            if (!c && y57Var3.e && m < 500000 && this.x > 0) {
                y57Var3.a.n(this.b0.s);
                c = this.f.c(em6Var);
            }
        }
        this.i0 = c;
        if (c) {
            y57 y57Var4 = this.K.l;
            y57Var4.getClass();
            vm6 vm6Var = new vm6();
            vm6Var.a = this.q0 - y57Var4.p;
            float f2 = this.y.j().a;
            if (f2 <= 0.0f && f2 != -3.4028235E38f) {
                z = false;
            } else {
                z = true;
            }
            nif.f(z);
            vm6Var.b = f2;
            long j2 = this.h0;
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            nif.f(z2);
            vm6Var.c = j2;
            wm6 wm6Var = new wm6(vm6Var);
            if (y57Var4.m == null) {
                z3 = true;
            }
            nif.q(z3);
            y57Var4.a.u(wm6Var);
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
        y57 y57Var = this.K.i;
        if (y57Var != null) {
            if (y57Var.e) {
                j = y57Var.a.q();
            } else {
                j = -9223372036854775807L;
            }
            if (j != -9223372036854775807L) {
                if (!y57Var.g()) {
                    this.K.s(y57Var);
                    e();
                    s(false);
                    B();
                }
                P(j, true);
                if (j != this.b0.s) {
                    av8 av8Var = this.b0;
                    this.b0 = w(av8Var.b, j, av8Var.c, j, true, 5);
                }
            } else {
                vg3 vg3Var = this.y;
                boolean y = y();
                ji2 ji2Var = (ji2) vg3Var.c;
                qi0 qi0Var = (qi0) vg3Var.e;
                if (qi0Var != null && !qi0Var.l() && ((!y || ((qi0) vg3Var.e).n == 2) && (((qi0) vg3Var.e).m() || (!y && !((qi0) vg3Var.e).k())))) {
                    xy6 xy6Var = (xy6) vg3Var.f;
                    xy6Var.getClass();
                    long p = xy6Var.p();
                    if (vg3Var.a) {
                        if (p < ji2Var.p()) {
                            if (ji2Var.c) {
                                ji2Var.a(ji2Var.p());
                                ji2Var.c = false;
                            }
                        } else {
                            vg3Var.a = false;
                            if (vg3Var.b) {
                                ji2Var.c();
                            }
                        }
                    }
                    ji2Var.a(p);
                    bv8 j4 = xy6Var.j();
                    if (!j4.equals((bv8) ji2Var.e)) {
                        ji2Var.b(j4);
                        ((fd4) vg3Var.d).h.c(16, j4).b();
                    }
                } else {
                    vg3Var.a = true;
                    if (vg3Var.b) {
                        ji2Var.c();
                    }
                }
                long p2 = vg3Var.p();
                this.q0 = p2;
                long j5 = p2 - y57Var.p;
                long j6 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    av8 av8Var2 = this.b0;
                    av8Var2.a.b(av8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        nhc.g();
                        return;
                    } else if (min < this.H.size() && this.H.get(min) != null) {
                        nhc.g();
                        return;
                    } else {
                        this.s0 = min;
                    }
                }
                if (this.y.r()) {
                    boolean z = !this.c0.d;
                    av8 av8Var3 = this.b0;
                    this.b0 = w(av8Var3.b, j5, av8Var3.c, j5, z, 6);
                } else {
                    av8 av8Var4 = this.b0;
                    av8Var4.s = j5;
                    av8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            av8 av8Var5 = this.b0;
            av8Var5.r = m(av8Var5.q);
            av8 av8Var6 = this.b0;
            if (av8Var6.l && av8Var6.e == 3 && t0(av8Var6.a, av8Var6.b)) {
                av8 av8Var7 = this.b0;
                float f2 = 1.0f;
                if (av8Var7.o.a == 1.0f) {
                    sg3 sg3Var = this.M;
                    long j7 = j(av8Var7.a, av8Var7.b.a, av8Var7.s);
                    long j8 = this.b0.r;
                    if (sg3Var.c != -9223372036854775807L) {
                        long j9 = j7 - j8;
                        if (sg3Var.m == -9223372036854775807L) {
                            sg3Var.m = j9;
                            sg3Var.n = 0L;
                        } else {
                            sg3Var.m = Math.max(j9, (((float) j9) * 9.999871E-4f) + (((float) j2) * 0.999f));
                            sg3Var.n = (9.999871E-4f * ((float) Math.abs(j9 - max))) + (((float) sg3Var.n) * 0.999f);
                        }
                        if (sg3Var.l != -9223372036854775807L) {
                            j3 = 1000;
                            if (SystemClock.elapsedRealtime() - sg3Var.l < 1000) {
                                f2 = sg3Var.k;
                            }
                        } else {
                            j3 = 1000;
                        }
                        sg3Var.l = SystemClock.elapsedRealtime();
                        long j10 = (sg3Var.n * 3) + sg3Var.m;
                        if (sg3Var.h > j10) {
                            float X = (float) ovc.X(j3);
                            f = 1.0E-7f;
                            long[] jArr = {j10, sg3Var.e, sg3Var.h - (((sg3Var.k - 1.0f) * X) + ((sg3Var.i - 1.0f) * X))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j11 = jArr[i];
                                if (j11 > k) {
                                    k = j11;
                                }
                            }
                            sg3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ovc.k(j7 - (Math.max(0.0f, sg3Var.k - 1.0f) / 1.0E-7f), sg3Var.h, j10);
                            sg3Var.h = k;
                            long j12 = sg3Var.g;
                            if (j12 != -9223372036854775807L && k > j12) {
                                sg3Var.h = j12;
                                k = j12;
                            }
                        }
                        long j13 = j7 - k;
                        if (Math.abs(j13) < sg3Var.a) {
                            sg3Var.k = 1.0f;
                        } else {
                            f2 = ovc.i((f * ((float) j13)) + 1.0f, sg3Var.j, sg3Var.i);
                            sg3Var.k = f2;
                        }
                    }
                    if (this.y.j().a != f2) {
                        bv8 bv8Var = new bv8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.b(bv8Var);
                        v(this.b0.o, this.y.j().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean z;
        boolean z2;
        a67 a67Var = this.K;
        a67Var.p();
        y57 y57Var = a67Var.m;
        if (y57Var != null) {
            yx6 yx6Var = y57Var.a;
            if ((!y57Var.d || y57Var.e) && !yx6Var.f()) {
                uac uacVar = this.b0.a;
                if (y57Var.e) {
                    yx6Var.v();
                }
                for (tg3 tg3Var : this.f.p.values()) {
                    if (tg3Var.b) {
                        return;
                    }
                }
                boolean z3 = true;
                if (!y57Var.d) {
                    long j = y57Var.g.b;
                    y57Var.d = true;
                    yx6Var.s(this, j);
                    return;
                }
                vm6 vm6Var = new vm6();
                vm6Var.a = this.q0 - y57Var.p;
                float f = this.y.j().a;
                if (f <= 0.0f && f != -3.4028235E38f) {
                    z = false;
                } else {
                    z = true;
                }
                nif.f(z);
                vm6Var.b = f;
                long j2 = this.h0;
                if (j2 < 0 && j2 != -9223372036854775807L) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                nif.f(z2);
                vm6Var.c = j2;
                wm6 wm6Var = new wm6(vm6Var);
                if (y57Var.m != null) {
                    z3 = false;
                }
                nif.q(z3);
                yx6Var.u(wm6Var);
            }
        }
    }

    public final void C0(uac uacVar, sb7 sb7Var, uac uacVar2, sb7 sb7Var2, long j, boolean z) {
        Object obj;
        bv8 bv8Var;
        boolean t0 = t0(uacVar, sb7Var);
        Object obj2 = sb7Var.a;
        if (!t0) {
            if (sb7Var.c()) {
                bv8Var = bv8.d;
            } else {
                bv8Var = this.b0.o;
            }
            vg3 vg3Var = this.y;
            if (!vg3Var.j().equals(bv8Var)) {
                this.h.i(16);
                vg3Var.b(bv8Var);
                v(this.b0.o, bv8Var.a, false, false);
                return;
            }
            return;
        }
        rac racVar = this.w;
        int i = uacVar.g(obj2, racVar).c;
        tac tacVar = this.s;
        uacVar.n(i, tacVar);
        a57 a57Var = tacVar.i;
        String str = ovc.a;
        sg3 sg3Var = this.M;
        sg3Var.getClass();
        sg3Var.c = ovc.X(a57Var.a);
        sg3Var.f = ovc.X(a57Var.b);
        sg3Var.g = ovc.X(a57Var.c);
        float f = a57Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        sg3Var.j = f;
        float f2 = a57Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        sg3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            sg3Var.c = -9223372036854775807L;
        }
        sg3Var.a();
        if (j != -9223372036854775807L) {
            sg3Var.d = j(uacVar, obj2, j);
            sg3Var.a();
            return;
        }
        Object obj3 = tacVar.a;
        if (!uacVar2.p()) {
            obj = uacVar2.m(uacVar2.g(sb7Var2.a, racVar).c, tacVar, 0L).a;
        } else {
            obj = null;
        }
        if (Objects.equals(obj, obj3) && !z) {
            return;
        }
        sg3Var.d = -9223372036854775807L;
        sg3Var.a();
    }

    public final void D(int i) {
        boolean z;
        boolean z2;
        cd4 cd4Var = this.c0;
        av8 av8Var = this.b0;
        boolean z3 = cd4Var.a;
        if (cd4Var.b != av8Var) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = z3 | z;
        cd4Var.a = z4;
        cd4Var.b = av8Var;
        if (z4) {
            if (!av8Var.a.p()) {
                av8 av8Var2 = this.b0;
                if (av8Var2.a.b(av8Var2.b.a) != -1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Locale locale = Locale.US;
                av8 av8Var3 = this.b0;
                nif.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", av8Var3.b.a, av8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            cd4 cd4Var2 = this.c0;
            vc4 vc4Var = this.J.b;
            vc4Var.j.f(new s34(vc4Var, cd4Var2, (byte) 9));
            this.c0 = new cd4(this.b0);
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
        pq9 pq9Var = this.a[i];
        try {
            y57 y57Var = this.K.i;
            y57Var.getClass();
            qi0 d = pq9Var.d(y57Var);
            d.getClass();
            o9a o9aVar = d.r;
            o9aVar.getClass();
            o9aVar.g();
        } catch (IOException | RuntimeException e) {
            byte b = pq9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            sw6 sw6Var = this.K.i.o;
            v0e.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(ew4.d(((id4[]) sw6Var.d)[i].n())), e);
            sw6 sw6Var2 = new sw6((oq9[]) ((oq9[]) sw6Var.c).clone(), (id4[]) ((id4[]) sw6Var.d).clone(), (ykc) sw6Var.e, (u25) sw6Var.f);
            ((oq9[]) sw6Var2.c)[i] = null;
            ((id4[]) sw6Var2.d)[i] = null;
            f(i);
            y57 y57Var2 = this.K.i;
            y57Var2.a(sw6Var2, this.b0.s, false, new boolean[y57Var2.j.length]);
        }
    }

    public final void F(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new wc4(this, i, z, (byte) 0));
        }
    }

    public final void G() {
        t(this.L.b(), true);
    }

    public final void H(bd4 bd4Var) {
        boolean z;
        uac b;
        this.c0.a(1);
        int i = bd4Var.a;
        int i2 = bd4Var.b;
        int i3 = bd4Var.c;
        w1b w1bVar = bd4Var.d;
        fc7 fc7Var = this.L;
        ArrayList arrayList = fc7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        fc7Var.k = w1bVar;
        if (i != i2 && i != i3) {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((ec7) arrayList.get(min)).d;
            ovc.W(i, i2, i3, arrayList);
            while (min <= max) {
                ec7 ec7Var = (ec7) arrayList.get(min);
                ec7Var.d = i4;
                i4 += ec7Var.a.o.e.o();
                min++;
            }
            b = fc7Var.b();
        } else {
            b = fc7Var.b();
        }
        t(b, false);
    }

    public final void I() {
        boolean z;
        int i;
        int i2;
        this.c0.a(1);
        N(false, false, false, true);
        ug3 ug3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ug3Var.p;
        long id = Thread.currentThread().getId();
        long j = ug3Var.q;
        if (j != -1 && j != id) {
            z = false;
        } else {
            z = true;
        }
        nif.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", z);
        ug3Var.q = id;
        wv8 wv8Var = this.O;
        tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
        if (tg3Var == null) {
            ?? obj = new Object();
            obj.a = 1;
            concurrentHashMap.put(wv8Var, obj);
        } else {
            tg3Var.a++;
        }
        tg3 tg3Var2 = (tg3) concurrentHashMap.get(wv8Var);
        tg3Var2.getClass();
        Integer num = (Integer) ug3Var.o.get(wv8Var.a);
        if (num != null && num.intValue() != -1) {
            i = num.intValue();
        } else {
            i = ug3Var.l;
        }
        if (i == -1) {
            i = 13107200;
        }
        tg3Var2.c = i;
        tg3Var2.b = false;
        if (this.b0.a.p()) {
            i2 = 4;
        } else {
            i2 = 2;
        }
        o0(i2);
        av8 av8Var = this.b0;
        boolean z2 = av8Var.l;
        A0(this.T.c(av8Var.e, z2), av8Var.n, av8Var.m, z2);
        fc7 fc7Var = this.L;
        ArrayList arrayList = fc7Var.c;
        nif.q(!fc7Var.l);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ec7 ec7Var = (ec7) arrayList.get(i3);
            fc7Var.e(ec7Var);
            fc7Var.h.add(ec7Var);
        }
        fc7Var.l = true;
        this.h.j(2);
    }

    public final void J(kv2 kv2Var) {
        b6b b6bVar;
        try {
            N(true, false, true, false);
            K();
            ug3 ug3Var = this.f;
            wv8 wv8Var = this.O;
            ConcurrentHashMap concurrentHashMap = ug3Var.p;
            tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
            if (tg3Var != null) {
                int i = tg3Var.a - 1;
                tg3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(wv8Var);
                    ug3Var.d();
                }
            }
            if (ug3Var.p.isEmpty()) {
                ug3Var.q = -1L;
            }
            p10 p10Var = this.T;
            p10Var.c = null;
            p10Var.a();
            p10Var.b(0);
            fi3 fi3Var = this.d;
            if (fi3Var.h != null) {
                nif.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(fi3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (b6bVar = fi3Var.i) != null) {
                b6bVar.e();
                fi3Var.i = null;
            }
            fi3Var.a = null;
            fi3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            kv2Var.e();
        }
    }

    public final void K() {
        boolean z;
        for (int i = 0; i < this.a.length; i++) {
            qi0 qi0Var = this.b[i];
            synchronized (qi0Var.a) {
                qi0Var.M = null;
            }
            pq9 pq9Var = this.a[i];
            qi0 qi0Var2 = pq9Var.a;
            boolean z2 = true;
            if (qi0Var2.n == 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            qi0Var2.t();
            pq9Var.e = false;
            qi0 qi0Var3 = pq9Var.c;
            if (qi0Var3 != null) {
                if (qi0Var3.n != 0) {
                    z2 = false;
                }
                nif.q(z2);
                qi0Var3.t();
                pq9Var.f = false;
            }
        }
    }

    public final void L(int i, int i2, w1b w1bVar) {
        boolean z = true;
        this.c0.a(1);
        fc7 fc7Var = this.L;
        fc7Var.getClass();
        if (i < 0 || i > i2 || i2 > fc7Var.c.size()) {
            z = false;
        }
        nif.f(z);
        fc7Var.k = w1bVar;
        fc7Var.f(i, i2);
        t(fc7Var.b(), false);
    }

    public final void M() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.M():void");
    }

    public final void N(boolean r36, boolean r37, boolean r38, boolean r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.N(boolean, boolean, boolean, boolean):void");
    }

    public final void O() {
        boolean z;
        y57 y57Var = this.K.i;
        if (y57Var != null && y57Var.g.h && this.e0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
    }

    public final void P(long j, boolean z) {
        a67 a67Var;
        long j2;
        pq9[] pq9VarArr;
        id4[] id4VarArr;
        y57 y57Var = this.K.i;
        if (y57Var == null) {
            j2 = 1000000000000L;
        } else {
            j2 = y57Var.p;
        }
        long j3 = j + j2;
        this.q0 = j3;
        ((ji2) this.y.c).a(j3);
        for (pq9 pq9Var : this.a) {
            long j4 = this.q0;
            qi0 d = pq9Var.d(y57Var);
            if (d != null) {
                d.D(j4, false, z);
            }
        }
        for (y57 y57Var2 = a67Var.i; y57Var2 != null; y57Var2 = y57Var2.m) {
            for (id4 id4Var : (id4[]) y57Var2.o.d) {
                if (id4Var != null) {
                    id4Var.s();
                }
            }
        }
    }

    public final void Q(uac uacVar, uac uacVar2) {
        if (uacVar.p() && uacVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            xv2.u(arrayList.get(size));
            throw null;
        }
    }

    public final void T(long j) {
        pq9[] pq9VarArr;
        y57 y57Var;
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
        for (pq9 pq9Var : this.a) {
            long j5 = this.q0;
            long j6 = this.r0;
            qi0 qi0Var = pq9Var.c;
            qi0 qi0Var2 = pq9Var.a;
            if (pq9.k(qi0Var2)) {
                j2 = qi0Var2.g(j5, j6);
            } else {
                j2 = Long.MAX_VALUE;
            }
            if (qi0Var != null && qi0Var.n != 0) {
                j2 = Math.min(j2, qi0Var.g(j5, j6));
            }
            j3 = Math.min(j3, ovc.n0(j2));
        }
        if (this.b0.m()) {
            y57 y57Var2 = this.K.i;
            if (y57Var2 != null) {
                y57Var = y57Var2.m;
            } else {
                y57Var = null;
            }
            if (y57Var != null) {
                if ((((float) ovc.X(j3)) * this.b0.o.a) + ((float) this.q0) >= ((float) y57Var.e())) {
                    j3 = Math.min(j3, j4);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + j3);
    }

    public final void U(boolean z) {
        sb7 sb7Var = this.K.i.g.a;
        long X = X(sb7Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            av8 av8Var = this.b0;
            this.b0 = w(sb7Var, X, av8Var.c, av8Var.d, z, 5);
        }
    }

    @Override
    public final void V(ipa ipaVar) {
        this.h.c(9, (x57) ipaVar).b();
    }

    public final void W(defpackage.ed4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.W(ed4):void");
    }

    public final long X(sb7 sb7Var, long j, boolean z, boolean z2) {
        a67 a67Var;
        pq9[] pq9VarArr;
        boolean z3;
        pq9[] pq9VarArr2;
        byte b;
        w0();
        boolean z4 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        y57 y57Var = this.K.i;
        y57 y57Var2 = y57Var;
        while (y57Var2 != null && !sb7Var.equals(y57Var2.g.a)) {
            y57Var2 = y57Var2.m;
        }
        if (z || y57Var != y57Var2 || (y57Var2 != null && y57Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                f(i);
            }
            this.x0 = -9223372036854775807L;
            if (y57Var2 != null) {
                while (true) {
                    a67Var = this.K;
                    if (a67Var.i == y57Var2) {
                        break;
                    }
                    a67Var.a();
                }
                a67Var.s(y57Var2);
                y57Var2.p = 1000000000000L;
                nif.q(!y());
                i(this.K.d().e(), new boolean[this.a.length]);
                a0(y57Var2);
            }
        }
        e();
        if (this.X) {
            for (pq9 pq9Var : this.a) {
                if (pq9Var.j() && ((b = pq9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        a67 a67Var2 = this.K;
        if (y57Var2 != null) {
            a67Var2.s(y57Var2);
            if (!y57Var2.e) {
                y57Var2.g = y57Var2.g.b(j, -9223372036854775807L);
            } else if (y57Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && y57Var2.g.a.equals(this.b0.b)) {
                        long j2 = y57Var2.p + j;
                        boolean z5 = true;
                        for (pq9 pq9Var2 : this.a) {
                            if (pq9Var2.j()) {
                                qi0 d = pq9Var2.d(y57Var2);
                                if (d != null && d.I(j2)) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z5 &= z3;
                            }
                        }
                        if (z5) {
                            yx6 yx6Var = y57Var2.a;
                            long j3 = this.b0.s;
                            tfa tfaVar = tfa.e;
                            if (yx6Var.j(j3, tfaVar) == y57Var2.a.j(j, tfaVar)) {
                                z4 = false;
                            }
                        }
                    }
                }
                j = y57Var2.a.m(j);
                y57Var2.a.n(j - this.x);
            }
            P(j, z4);
            B();
        } else {
            a67Var2.b();
            P(j, true);
        }
        s(false);
        this.h.j(2);
        return j;
    }

    public final void Y(aw8 aw8Var) {
        aw8Var.getClass();
        fzb fzbVar = this.h;
        if (aw8Var.e == this.r) {
            synchronized (aw8Var) {
            }
            try {
                aw8Var.a.d(aw8Var.c, aw8Var.d);
                aw8Var.a(true);
                int i = this.b0.e;
                if (i != 3 && i != 2) {
                    return;
                }
                fzbVar.j(2);
                return;
            } catch (Throwable th) {
                aw8Var.a(true);
                throw th;
            }
        }
        fzbVar.c(15, aw8Var).b();
    }

    public final void Z(aw8 aw8Var) {
        Looper looper = aw8Var.e;
        if (!looper.getThread().isAlive()) {
            v0e.g("TAG", "Trying to send message on a dead thread.");
            aw8Var.a(false);
            return;
        }
        this.I.a(looper, null).f(new b24(this, aw8Var));
    }

    @Override
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        if (this.Y) {
            this.h.a(37).b();
        }
    }

    public final void a0(y57 y57Var) {
        for (int i = 0; i < this.a.length; i++) {
            y57Var.h[i] = true;
        }
    }

    public final void b(ad4 ad4Var, int i) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        if (i == -1) {
            i = fc7Var.c.size();
        }
        t(fc7Var.a(i, ad4Var.a, ad4Var.b), false);
    }

    public final void b0(defpackage.e10 r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.b0(e10, boolean):void");
    }

    public final void c() {
        pq9[] pq9VarArr;
        vba vbaVar;
        for (pq9 pq9Var : this.a) {
            if (this.X) {
                vbaVar = this.W;
            } else {
                vbaVar = null;
            }
            pq9Var.a.d(18, vbaVar);
            qi0 qi0Var = pq9Var.c;
            if (qi0Var != null) {
                qi0Var.d(18, vbaVar);
            }
        }
    }

    public final void c0(int i) {
        pq9[] pq9VarArr;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            byte b = qi0Var.b;
            if (b == 1 || b == 2) {
                qi0Var.d(10, Integer.valueOf(i));
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final boolean d() {
        if (this.S) {
            for (pq9 pq9Var : this.a) {
                if (pq9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(boolean z, kv2 kv2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (pq9 pq9Var : this.a) {
                    pq9Var.n();
                }
            }
        }
        if (kv2Var != null) {
            kv2Var.e();
        }
    }

    public final void e() {
        pq9[] pq9VarArr;
        boolean z;
        qi0 qi0Var;
        if (this.S && d()) {
            for (pq9 pq9Var : this.a) {
                int c = pq9Var.c();
                vg3 vg3Var = this.y;
                if (pq9Var.g()) {
                    byte b = pq9Var.d;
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
                            qi0Var = pq9Var.a;
                        } catch (RuntimeException e) {
                            v0e.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        qi0Var = pq9Var.c;
                        qi0Var.getClass();
                    }
                    pq9Var.a(qi0Var, vg3Var);
                    try {
                        pq9Var.l(z);
                    } catch (RuntimeException e2) {
                        v0e.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    pq9Var.d = b2;
                }
                this.o0 -= c - pq9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void e0(yc4 yc4Var) {
        pq9[] pq9VarArr;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 4) {
                qi0Var.d(23, yc4Var);
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(23, yc4Var);
                }
            }
        }
    }

    public final void f(int i) {
        pq9[] pq9VarArr = this.a;
        int c = pq9VarArr[i].c();
        pq9 pq9Var = pq9VarArr[i];
        qi0 qi0Var = pq9Var.a;
        vg3 vg3Var = this.y;
        pq9Var.a(qi0Var, vg3Var);
        qi0 qi0Var2 = pq9Var.c;
        if (qi0Var2 != null) {
            byte b = pq9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            pq9Var.a(qi0Var2, vg3Var);
            pq9Var.l(false);
            if (z) {
                qi0 qi0Var3 = pq9Var.a;
                qi0Var2.getClass();
                qi0Var2.d(17, qi0Var3);
            }
        }
        pq9Var.d = (byte) 0;
        F(i, false);
        this.o0 -= c;
    }

    public final void f0(ad4 ad4Var) {
        this.c0.a(1);
        int i = ad4Var.c;
        w1b w1bVar = ad4Var.b;
        ArrayList arrayList = ad4Var.a;
        if (i != -1) {
            this.p0 = new ed4(new fw8(arrayList, w1bVar), ad4Var.c, ad4Var.d);
        }
        fc7 fc7Var = this.L;
        ArrayList arrayList2 = fc7Var.c;
        fc7Var.f(0, arrayList2.size());
        t(fc7Var.a(arrayList2.size(), arrayList, w1bVar), false);
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.g():void");
    }

    public final void g0(boolean z) {
        this.e0 = z;
        O();
        if (this.f0 && y()) {
            U(true);
            s(false);
        }
    }

    public final void h(y57 y57Var, int i, boolean z, long j) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        pq9 pq9Var = this.a[i];
        boolean j2 = pq9Var.j();
        qi0 qi0Var = pq9Var.a;
        if (!j2) {
            if (y57Var == this.K.i) {
                z2 = true;
            } else {
                z2 = false;
            }
            sw6 sw6Var = y57Var.o;
            oq9 oq9Var = ((oq9[]) sw6Var.c)[i];
            id4 id4Var = ((id4[]) sw6Var.d)[i];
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
            o9a o9aVar = y57Var.c[i];
            long j3 = y57Var.p;
            sb7 sb7Var = y57Var.g.a;
            qi0 qi0Var2 = pq9Var.c;
            if (id4Var != null) {
                i2 = id4Var.length();
            } else {
                i2 = 0;
            }
            ew4[] ew4VarArr = new ew4[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                id4Var.getClass();
                ew4VarArr[i3] = id4Var.i(i3);
            }
            byte b = pq9Var.d;
            vg3 vg3Var = this.y;
            if (b != 0 && b != 2 && b != 5) {
                pq9Var.f = true;
                qi0Var2.getClass();
                if (qi0Var2.n == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                nif.q(z6);
                qi0Var2.d = oq9Var;
                qi0Var2.K = sb7Var;
                qi0Var2.n = (byte) 1;
                qi0Var2.q(z4, z2);
                qi0Var2.C(ew4VarArr, o9aVar, j, j3, sb7Var);
                qi0Var2.D(j, z4, true);
                vg3Var.f(qi0Var2);
            } else {
                pq9Var.e = true;
                if (qi0Var.n == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                nif.q(z5);
                qi0Var.d = oq9Var;
                qi0Var.K = sb7Var;
                qi0Var.n = (byte) 1;
                qi0Var.q(z4, z2);
                qi0Var.C(ew4VarArr, o9aVar, j, j3, sb7Var);
                qi0Var.D(j, z4, true);
                vg3Var.f(qi0Var);
            }
            zc4 zc4Var = new zc4(this);
            qi0 d = pq9Var.d(y57Var);
            d.getClass();
            d.d(11, zc4Var);
            if (z3 && z2) {
                pq9Var.p();
            }
        }
    }

    public final void h0(bv8 bv8Var) {
        this.h.i(16);
        vg3 vg3Var = this.y;
        vg3Var.b(bv8Var);
        bv8 j = vg3Var.j();
        v(j, j.a, true, true);
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i;
        fzb fzbVar;
        int i2;
        y57 y57Var;
        sb7 sb7Var;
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
                    W((ed4) message.obj);
                    break;
                case 4:
                    h0((bv8) message.obj);
                    break;
                case 5:
                    this.V = (tfa) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    J((kv2) message.obj);
                    return true;
                case 8:
                    u((x57) message.obj);
                    break;
                case 9:
                    p((x57) message.obj);
                    break;
                case 10:
                    this.d.i((wkc) message.obj);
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
                    d0(z3, (kv2) message.obj);
                    break;
                case 14:
                    Y((aw8) message.obj);
                    break;
                case 15:
                    Z((aw8) message.obj);
                    break;
                case 16:
                    bv8 bv8Var = (bv8) message.obj;
                    v(bv8Var, bv8Var.a, true, false);
                    break;
                case 17:
                    f0((ad4) message.obj);
                    break;
                case 18:
                    b((ad4) message.obj, message.arg1);
                    break;
                case 19:
                    H((bd4) message.obj);
                    break;
                case 20:
                    L(message.arg1, message.arg2, (w1b) message.obj);
                    break;
                case 21:
                    n0((w1b) message.obj);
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
                    i0((fc4) message.obj);
                    break;
                case 29:
                    I();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (kv2) pair.second);
                    break;
                case 31:
                    e10 e10Var = (e10) message.obj;
                    if (message.arg1 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    b0(e10Var, z6);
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
                    p0((jyc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    ed4 ed4Var = this.Z;
                    if (ed4Var != null) {
                        W(ed4Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((vba) message.obj);
                    break;
                case 39:
                    e0((yc4) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (dc4 e) {
            e = e;
            byte b = e.d;
            a67 a67Var = this.K;
            if (b == 1 && e.r == null) {
                pq9 pq9Var = this.a[e.f];
                y57 y57Var2 = a67Var.i;
                while (true) {
                    if (y57Var2 != null) {
                        if (pq9Var.i(y57Var2)) {
                            break;
                        }
                        y57Var2 = y57Var2.m;
                    } else {
                        y57Var2 = a67Var.d();
                        break;
                    }
                }
                if (y57Var2 != null) {
                    e = e.a(y57Var2.g.a);
                }
            }
            int i5 = e.f;
            byte b2 = e.d;
            fzb fzbVar2 = this.h;
            if (b2 == 1 && (sb7Var = e.r) != null && z(i5, sb7Var)) {
                this.y0 = true;
                e();
                y57 k = a67Var.k(i5);
                y57 y57Var3 = a67Var.i;
                if (y57Var3 != k) {
                    while (y57Var3 != null) {
                        y57 y57Var4 = y57Var3.m;
                        if (y57Var4 == k) {
                            break;
                        }
                        y57Var3 = y57Var4;
                    }
                }
                a67Var.s(y57Var3);
                if (this.b0.e != 4) {
                    B();
                    fzbVar2.j(2);
                }
            } else {
                dc4 dc4Var = this.u0;
                if (dc4Var != null) {
                    dc4Var.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d == 1 && a67Var.i != a67Var.f()) {
                    y57 y57Var5 = a67Var.i;
                    while (true) {
                        if (y57Var5 != null) {
                            if (y57Var5.g.a.equals(e.r)) {
                                break;
                            }
                            y57Var5 = y57Var5.m;
                        } else {
                            y57Var5 = a67Var.d();
                            break;
                        }
                    }
                    while (true) {
                        y57Var = a67Var.i;
                        if (y57Var == y57Var5) {
                            break;
                        }
                        a67Var.a();
                    }
                    nif.k(y57Var);
                    D(message.what);
                    z57 z57Var = y57Var.g;
                    sb7 sb7Var2 = z57Var.a;
                    long j = z57Var.b;
                    fzbVar = fzbVar2;
                    this.b0 = w(sb7Var2, j, z57Var.d, j, true, 0);
                } else {
                    fzbVar = fzbVar2;
                }
                if (e.s && (this.u0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    v0e.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    ezb c = fzbVar.c(25, e);
                    Handler handler = fzbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    v0e.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (fj0 e2) {
            q(e2, 1002);
        } catch (RuntimeException e3) {
            dc4 dc4Var2 = new dc4(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1004);
            v0e.e("ExoPlayerImplInternal", "Playback error", dc4Var2);
            v0(true, false);
            this.b0 = this.b0.f(dc4Var2);
        } catch (lb3 e4) {
            q(e4, e4.a);
        } catch (md8 e5) {
            boolean z7 = e5.a;
            byte b3 = e5.b;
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
                q(e5, i3);
            }
            i3 = i;
            q(e5, i3);
        } catch (ww3 e6) {
            q(e6, e6.a);
        } catch (IOException e7) {
            q(e7, 2000);
        }
        D(message.what);
        return true;
    }

    public final void i(long j, boolean[] zArr) {
        pq9[] pq9VarArr;
        fd4 fd4Var;
        long j2;
        nif.q(!y());
        y57 d = this.K.d();
        sw6 sw6Var = d.o;
        int i = 0;
        while (true) {
            pq9VarArr = this.a;
            if (i >= pq9VarArr.length) {
                break;
            }
            if (!sw6Var.r(i)) {
                pq9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < pq9VarArr.length) {
            if (sw6Var.r(i2) && !pq9VarArr[i2].i(d)) {
                fd4Var = this;
                j2 = j;
                fd4Var.h(d, i2, zArr[i2], j2);
            } else {
                fd4Var = this;
                j2 = j;
            }
            i2++;
            this = fd4Var;
            j = j2;
        }
    }

    public final void i0(fc4 fc4Var) {
        this.w0 = fc4Var;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.getClass();
        fc4Var.getClass();
        if (!a67Var.q.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < a67Var.q.size(); i++) {
                ((y57) a67Var.q.get(i)).i();
            }
            a67Var.q = arrayList;
            a67Var.m = null;
            a67Var.p();
        }
    }

    public final long j(uac uacVar, Object obj, long j) {
        rac racVar = this.w;
        int i = uacVar.g(obj, racVar).c;
        tac tacVar = this.s;
        uacVar.n(i, tacVar);
        if (tacVar.e == -9223372036854775807L || !tacVar.a() || !tacVar.h) {
            return -9223372036854775807L;
        }
        return ovc.X(ovc.G(tacVar.f) - tacVar.e) - (j + racVar.e);
    }

    public final void j0(int i) {
        this.j0 = i;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.g = i;
        int w = a67Var.w(uacVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final Pair k(uac uacVar) {
        long j = 0;
        if (uacVar.p()) {
            return Pair.create(av8.u, 0L);
        }
        int a = uacVar.a(this.k0);
        Pair i = uacVar.i(this.s, this.w, a, -9223372036854775807L);
        sb7 u = this.K.u(this.b0, uacVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            rac racVar = this.w;
            uacVar.g(obj, racVar);
            if (u.c == racVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void k0(boolean z) {
        if (!z) {
            ed4 ed4Var = this.Z;
            fzb fzbVar = this.h;
            if (ed4Var != null && this.Y && !fzbVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new k43(this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            fzbVar.i(37);
            ed4 ed4Var2 = this.Z;
            if (ed4Var2 != null) {
                W(ed4Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        c();
    }

    public final long l(y57 y57Var, int i) {
        if (y57Var == null) {
            return 0L;
        }
        if (y57Var.e) {
            pq9[] pq9VarArr = this.a;
            if (pq9VarArr[i].i(y57Var)) {
                qi0 d = pq9VarArr[i].d(y57Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return y57Var.p;
    }

    public final void l0(vba vbaVar) {
        this.W = vbaVar;
        c();
    }

    public final long m(long j) {
        y57 y57Var = this.K.l;
        if (y57Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - y57Var.p));
    }

    public final void m0(boolean z) {
        this.k0 = z;
        uac uacVar = this.b0.a;
        a67 a67Var = this.K;
        a67Var.h = z;
        int w = a67Var.w(uacVar);
        if ((w & 1) != 0) {
            U(true);
        } else if ((w & 2) != 0) {
            e();
        }
        s(false);
    }

    public final void n(int i) {
        av8 av8Var = this.b0;
        A0(i, av8Var.n, av8Var.m, av8Var.l);
    }

    public final void n0(w1b w1bVar) {
        this.c0.a(1);
        fc7 fc7Var = this.L;
        int size = fc7Var.c.size();
        if (w1bVar.c() != size) {
            w1bVar = w1bVar.a().b(0, size);
        }
        fc7Var.k = w1bVar;
        t(fc7Var.b(), false);
    }

    public final void o() {
        r0(this.z0);
    }

    public final void o0(int i) {
        av8 av8Var = this.b0;
        if (av8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && av8Var.p) {
                av8Var = av8Var.i(false);
                this.b0 = av8Var;
            }
            this.b0 = av8Var.h(i);
        }
    }

    public final void p(x57 x57Var) {
        a67 a67Var = this.K;
        y57 y57Var = a67Var.l;
        if (y57Var != null && y57Var.a == x57Var) {
            a67Var.r(this.q0);
            B();
            return;
        }
        y57 y57Var2 = a67Var.m;
        if (y57Var2 != null && y57Var2.a == x57Var) {
            C();
        }
    }

    public final void p0(jyc jycVar) {
        pq9[] pq9VarArr;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            byte b = qi0Var.b;
            if (b == 2 || b == 4) {
                qi0Var.d(7, jycVar);
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(7, jycVar);
                }
            }
        }
    }

    public final void q(IOException iOException, int i) {
        dc4 dc4Var = new dc4(0, iOException, i);
        y57 y57Var = this.K.i;
        if (y57Var != null) {
            dc4Var = dc4Var.a(y57Var.g.a);
        }
        v0e.e("ExoPlayerImplInternal", "Playback error", dc4Var);
        v0(false, false);
        this.b0 = this.b0.f(dc4Var);
    }

    public final void q0(Object obj, kv2 kv2Var) {
        pq9[] pq9VarArr;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 2) {
                byte b = pq9Var.d;
                if (b != 5 && b != 3 && b != 1) {
                    qi0Var.d(1, obj);
                } else {
                    qi0 qi0Var2 = pq9Var.c;
                    qi0Var2.getClass();
                    qi0Var2.d(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (kv2Var != null) {
            kv2Var.e();
        }
    }

    @Override
    public final void r(x57 x57Var) {
        this.h.c(8, x57Var).b();
    }

    public final void r0(float f) {
        pq9[] pq9VarArr;
        this.z0 = f;
        float f2 = f * this.T.g;
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.a;
            if (qi0Var.b == 1) {
                qi0Var.d(2, Float.valueOf(f2));
                qi0 qi0Var2 = pq9Var.c;
                if (qi0Var2 != null) {
                    qi0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(boolean z) {
        sb7 sb7Var;
        long d;
        y57 y57Var = this.K.l;
        if (y57Var == null) {
            sb7Var = this.b0.b;
        } else {
            sb7Var = y57Var.g.a;
        }
        boolean equals = this.b0.k.equals(sb7Var);
        if (!equals) {
            this.b0 = this.b0.c(sb7Var);
        }
        av8 av8Var = this.b0;
        if (y57Var == null) {
            d = av8Var.s;
        } else {
            d = y57Var.d();
        }
        av8Var.q = d;
        av8 av8Var2 = this.b0;
        av8Var2.r = m(av8Var2.q);
        if ((!equals || z) && y57Var != null && y57Var.e) {
            y0(y57Var.g.a, y57Var.o);
        }
    }

    public final boolean s0() {
        av8 av8Var = this.b0;
        if (av8Var.l && av8Var.n == 0) {
            return true;
        }
        return false;
    }

    public final void t(defpackage.uac r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.t(uac, boolean):void");
    }

    public final boolean t0(uac uacVar, sb7 sb7Var) {
        if (!sb7Var.c() && !uacVar.p()) {
            int i = uacVar.g(sb7Var.a, this.w).c;
            tac tacVar = this.s;
            uacVar.n(i, tacVar);
            if (tacVar.a() && tacVar.h && tacVar.e != -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void u(x57 x57Var) {
        y57 y57Var;
        fd4 fd4Var;
        a67 a67Var = this.K;
        y57 y57Var2 = a67Var.l;
        vg3 vg3Var = this.y;
        if (y57Var2 != null && y57Var2.a == x57Var) {
            y57Var2.getClass();
            if (!y57Var2.e) {
                float f = vg3Var.j().a;
                av8 av8Var = this.b0;
                y57Var2.f(f, av8Var.a, av8Var.l);
            }
            y0(y57Var2.g.a, y57Var2.o);
            if (y57Var2 == a67Var.i) {
                P(y57Var2.g.b, true);
                nif.q(!y());
                i(a67Var.d().e(), new boolean[this.a.length]);
                a0(y57Var2);
                av8 av8Var2 = this.b0;
                sb7 sb7Var = av8Var2.b;
                long j = y57Var2.g.b;
                fd4Var = this;
                fd4Var.b0 = w(sb7Var, j, av8Var2.c, j, false, 5);
            } else {
                fd4Var = this;
            }
            fd4Var.B();
            return;
        }
        int i = 0;
        while (true) {
            if (i < a67Var.q.size()) {
                y57Var = (y57) a67Var.q.get(i);
                if (y57Var.a == x57Var) {
                    break;
                }
                i++;
            } else {
                y57Var = null;
                break;
            }
        }
        if (y57Var != null) {
            nif.q(!y57Var.e);
            float f2 = vg3Var.j().a;
            av8 av8Var3 = this.b0;
            y57Var.f(f2, av8Var3.a, av8Var3.l);
            y57 y57Var3 = a67Var.m;
            if (y57Var3 != null && y57Var3.a == x57Var) {
                C();
            }
        }
    }

    public final void u0() {
        y57 y57Var = this.K.i;
        if (y57Var != null) {
            sw6 sw6Var = y57Var.o;
            int i = 0;
            while (true) {
                pq9[] pq9VarArr = this.a;
                if (i < pq9VarArr.length) {
                    if (sw6Var.r(i)) {
                        pq9VarArr[i].p();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v(bv8 bv8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(bv8Var);
        }
        float f2 = bv8Var.a;
        y57 y57Var = this.K.i;
        while (true) {
            i = 0;
            if (y57Var == null) {
                break;
            }
            id4[] id4VarArr = (id4[]) y57Var.o.d;
            int length = id4VarArr.length;
            while (i < length) {
                id4 id4Var = id4VarArr[i];
                if (id4Var != null) {
                    id4Var.q(f2);
                }
                i++;
            }
            y57Var = y57Var.m;
        }
        pq9[] pq9VarArr = this.a;
        int length2 = pq9VarArr.length;
        while (i < length2) {
            pq9 pq9Var = pq9VarArr[i];
            float f3 = bv8Var.a;
            pq9Var.a.E(f, f3);
            qi0 qi0Var = pq9Var.c;
            if (qi0Var != null) {
                qi0Var.E(f, f3);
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
        ug3 ug3Var = this.f;
        ConcurrentHashMap concurrentHashMap = ug3Var.p;
        wv8 wv8Var = this.O;
        tg3 tg3Var = (tg3) concurrentHashMap.get(wv8Var);
        if (tg3Var != null) {
            int i = tg3Var.a - 1;
            tg3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wv8Var);
                ug3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final av8 w(sb7 sb7Var, long j, long j2, long j3, boolean z, int i) {
        boolean z2;
        boolean z3;
        hp9 hp9Var;
        y57 y57Var;
        boolean z4;
        boolean z5;
        if (!this.t0 && j == this.b0.s && sb7Var.equals(this.b0.b)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.t0 = z2;
        O();
        av8 av8Var = this.b0;
        okc okcVar = av8Var.h;
        sw6 sw6Var = av8Var.i;
        List list = av8Var.j;
        if (this.L.l) {
            y57 y57Var2 = this.K.i;
            if (y57Var2 == null) {
                okcVar = okc.d;
                sw6Var = this.e;
            } else {
                okcVar = y57Var2.n;
                sw6Var = y57Var2.o;
            }
            id4[] id4VarArr = (id4[]) sw6Var.d;
            ?? nz5Var = new nz5(4);
            boolean z6 = false;
            for (id4 id4Var : id4VarArr) {
                if (id4Var != null) {
                    es7 es7Var = id4Var.i(0).m;
                    if (es7Var == null) {
                        nz5Var.c(new es7(new cs7[0]));
                    } else {
                        nz5Var.c(es7Var);
                        z6 = true;
                    }
                }
            }
            if (z6) {
                hp9Var = nz5Var.g();
            } else {
                xu4 xu4Var = uz5.b;
                hp9Var = hp9.e;
            }
            list = hp9Var;
            if (y57Var2 != null) {
                z57 z57Var = y57Var2.g;
                if (z57Var.d != j2) {
                    y57Var2.g = z57Var.a(j2);
                }
            }
            pq9[] pq9VarArr = this.a;
            if (!y() && (y57Var = this.K.i) != null) {
                sw6 sw6Var2 = y57Var.o;
                int i2 = 0;
                boolean z7 = false;
                while (true) {
                    if (i2 < pq9VarArr.length) {
                        if (sw6Var2.r(i2)) {
                            if (pq9VarArr[i2].a.b != 1) {
                                z4 = false;
                                break;
                            } else if (((oq9[]) sw6Var2.c)[i2].a != 0) {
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
        } else if (!sb7Var.equals(av8Var.b)) {
            okcVar = okc.d;
            sw6Var = this.e;
            xu4 xu4Var2 = uz5.b;
            list = hp9.e;
        }
        sw6 sw6Var3 = sw6Var;
        List list2 = list;
        okc okcVar2 = okcVar;
        if (z) {
            cd4 cd4Var = this.c0;
            if (cd4Var.d && cd4Var.e != 5) {
                if (i == 5) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nif.f(z3);
            } else {
                cd4Var.a = true;
                cd4Var.d = true;
                cd4Var.e = i;
            }
        }
        av8 av8Var2 = this.b0;
        return av8Var2.d(sb7Var, j, j2, j3, m(av8Var2.q), okcVar2, sw6Var3, list2);
    }

    public final void w0() {
        pq9[] pq9VarArr;
        vg3 vg3Var = this.y;
        vg3Var.b = false;
        ji2 ji2Var = (ji2) vg3Var.c;
        if (ji2Var.c) {
            ji2Var.a(ji2Var.p());
            ji2Var.c = false;
        }
        for (pq9 pq9Var : this.a) {
            qi0 qi0Var = pq9Var.c;
            qi0 qi0Var2 = pq9Var.a;
            if (pq9.k(qi0Var2)) {
                pq9.b(qi0Var2);
            }
            if (qi0Var != null && qi0Var.n != 0) {
                pq9.b(qi0Var);
            }
        }
    }

    public final void x0() {
        boolean z;
        y57 y57Var = this.K.l;
        if (!this.i0 && (y57Var == null || !y57Var.a.f())) {
            z = false;
        } else {
            z = true;
        }
        av8 av8Var = this.b0;
        if (z != av8Var.g) {
            this.b0 = av8Var.b(z);
        }
    }

    public final boolean y() {
        for (int i = 0; i < this.a.length; i++) {
            a67 a67Var = this.K;
            if (a67Var.i != a67Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void y0(defpackage.sb7 r9, defpackage.sw6 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.y0(sb7, sw6):void");
    }

    public final boolean z(int i, sb7 sb7Var) {
        a67 a67Var = this.K;
        y57 y57Var = a67Var.k[i];
        if (y57Var != null && y57Var.g.a.equals(sb7Var)) {
            return this.a[i].h(a67Var.k[i]);
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        boolean z;
        boolean z2 = true;
        this.c0.a(1);
        fc7 fc7Var = this.L;
        fc7Var.getClass();
        ArrayList arrayList = fc7Var.c;
        if (i >= 0 && i <= i2 && i2 <= arrayList.size()) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        if (list.size() != i2 - i) {
            z2 = false;
        }
        nif.f(z2);
        for (int i3 = i; i3 < i2; i3++) {
            ((ec7) arrayList.get(i3)).a.t((g57) list.get(i3 - i));
        }
        t(fc7Var.b(), false);
    }
}
