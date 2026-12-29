package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.effect.SingleInputVideoGraph$Factory;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
public final class fa4 implements hq8 {
    public final bw5 A;
    public final short B;
    public final tz4 C;
    public final sb0 D;
    public final ea4 E;
    public final c57 F;
    public final c57 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final e5a M;
    public c9a N;
    public xta O;
    public dq8 P;
    public c17 Q;
    public c17 R;
    public et4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public pwa Z;
    public final cqe a;
    public n10 a0;
    public final fs6 b;
    public float b0;
    public final dq8 c;
    public float c0;
    public final rt2 d;
    public boolean d0;
    public final Context e;
    public l63 e0;
    public final fa4 f;
    public final boolean f0;
    public final ui0[] g;
    public boolean g0;
    public final ui0[] h;
    public final int h0;
    public final hg3 i;
    public boolean i0;
    public final krb j;
    public final ii3 j0;
    public final v94 k;
    public ahf k0;
    public final pa4 l;
    public final short l0;
    public final df6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final aqe o;
    public c17 o0;
    public final ArrayList p;
    public qp8 p0;
    public final boolean q;
    public int q0;
    public final g77 r;
    public long r0;
    public final jc3 s;
    public jg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final uc3 u;
    public final irb v;
    public final z94 w;
    public final aa4 x;
    public final tm4 y;
    public final qpf z;

    static {
        v07.a("media3.exoplayer");
    }

    public fa4(p94 p94Var) {
        boolean z;
        int i;
        fa4 fa4Var;
        boolean z2;
        ea4 ea4Var;
        fa4 obj = new Object();
        obj.a = new cqe();
        obj.t0 = new ArrayList();
        obj.d = new rt2();
        try {
            tgg.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "]");
            Context context = p94Var.a;
            obj.e = context.getApplicationContext();
            h51 h51Var = p94Var.h;
            irb irbVar = p94Var.b;
            h51Var.getClass();
            obj.s = new jc3(irbVar);
            obj.h0 = p94Var.j;
            obj.a0 = p94Var.k;
            obj.Y = p94Var.l;
            obj.d0 = false;
            obj.B = p94Var.u;
            z94 z94Var = new z94(obj);
            obj.w = z94Var;
            obj.x = new Object();
            Handler handler = new Handler(p94Var.i);
            pk9 pk9Var = (pk9) p94Var.c.get();
            ui0[] b = pk9Var.b(handler, z94Var, z94Var, z94Var, z94Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
            obj.h = new ui0[b.length];
            int i2 = 0;
            while (true) {
                ui0[] ui0VarArr = obj.h;
                if (i2 >= ui0VarArr.length) {
                    break;
                }
                pk9Var.a(obj.g[i2]);
                ui0VarArr[i2] = null;
                i2++;
            }
            hg3 hg3Var = (hg3) p94Var.e.get();
            obj.i = hg3Var;
            obj.r = (g77) p94Var.d.get();
            uc3 d = uc3.d(p94Var.g.b);
            obj.u = d;
            obj.q = p94Var.m;
            obj.N = p94Var.n;
            obj.l0 = p94Var.p;
            obj.m0 = p94Var.q;
            obj.n0 = p94Var.r;
            obj.M = p94Var.o;
            Looper looper = p94Var.i;
            obj.t = looper;
            irb irbVar2 = p94Var.b;
            obj.v = irbVar2;
            obj.f = obj;
            obj.m = new df6(new CopyOnWriteArraySet(), looper, looper.getThread(), irbVar2, new bs3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new xta();
            ui0[] ui0VarArr2 = obj.g;
            fs6 fs6Var = new fs6(new nk9[ui0VarArr2.length], new sa4[ui0VarArr2.length], l0f.b, null);
            obj.b = fs6Var;
            obj.o = new aqe();
            cq8 cq8Var = new cq8();
            cq8Var.a.g(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            hg3Var.getClass();
            cq8Var.a(29, true);
            dq8 b2 = cq8Var.b();
            obj.c = b2;
            cq8 cq8Var2 = new cq8();
            f51 f51Var = cq8Var2.a;
            f51Var.e(b2.a);
            f51Var.c(4);
            f51Var.c(10);
            obj.P = cq8Var2.b();
            obj.j = irbVar2.a(looper, null);
            v94 v94Var = new v94(obj, (byte) 0);
            obj.k = v94Var;
            obj.p0 = qp8.k(fs6Var);
            obj.s.W(obj, looper);
            mq8 mq8Var = new mq8(p94Var.B);
            pa4 pa4Var = new pa4(obj.e, obj.g, obj.h, hg3Var, fs6Var, (we3) p94Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, p94Var.s, p94Var.t, p94Var.C, looper, irbVar2, v94Var, mq8Var, obj.x, p94Var.D);
            krb krbVar = pa4Var.h;
            obj.l = pa4Var;
            Looper looper2 = pa4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            c17 c17Var = c17.M;
            obj.Q = c17Var;
            obj.R = c17Var;
            obj.o0 = c17Var;
            obj.q0 = -1;
            obj.e0 = l63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = p94Var.z;
                    krb a = irbVar2.a(pa4Var.r, null);
                    i = i3;
                    di diVar = new di(context2, z3, (Object) obj, mq8Var, (byte) 17);
                    fa4Var = obj;
                    a.f(diVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                fa4Var = obj;
            }
            fa4 fa4Var2 = fa4Var;
            try {
                tz4 tz4Var = new tz4((Object) 0, looper2, looper, irbVar2, new v94(fa4Var, (byte) 1));
                fa4Var2.C = tz4Var;
                tz4Var.m(new xy3(fa4Var2, (byte) 14));
                tm4 tm4Var = new tm4(p94Var.a, looper2, p94Var.i, fa4Var2.w, irbVar2);
                fa4Var2.y = tm4Var;
                tm4Var.M();
                if (p94Var.v != Integer.MAX_VALUE && p94Var.w != Integer.MAX_VALUE && p94Var.x != Integer.MAX_VALUE && p94Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qpf qpfVar = new qpf(context, looper2, irbVar2);
                fa4Var2.z = qpfVar;
                if (qpfVar.a != z2) {
                    qpfVar.a = z2;
                    qpfVar.a(z2, qpfVar.b);
                }
                fa4Var2.A = new bw5(context, looper2, irbVar2);
                fa4Var2.j0 = ii3.c;
                fa4Var2.k0 = ahf.d;
                fa4Var2.Z = pwa.c;
                if (i >= 34) {
                    ea4Var = new ea4(fa4Var2, context);
                } else {
                    ea4Var = null;
                }
                fa4Var2.E = ea4Var;
                fa4Var2.F = new c57((byte) 29);
                fa4Var2.G = new c57((byte) 29);
                obj = fa4Var2;
                obj.D = new sb0(obj, fa4Var2.w, fa4Var2.v, p94Var.v, p94Var.w, p94Var.x, p94Var.y);
                krbVar.c(38, obj.M).b();
                krbVar.d(obj.a0, 31, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = fa4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(qp8 qp8Var) {
        cqe cqeVar = new cqe();
        aqe aqeVar = new aqe();
        qp8Var.a.g(qp8Var.b.a, aqeVar);
        long j = qp8Var.c;
        if (j == -9223372036854775807L) {
            return qp8Var.a.m(aqeVar.c, cqeVar, 0L).k;
        }
        return aqeVar.e + j;
    }

    public static qp8 d1(qp8 qp8Var, int i) {
        qp8 h = qp8Var.h(i);
        if (i != 1 && i != 4) {
            return h;
        }
        return h.b(false);
    }

    @Override
    public final int A() {
        B1();
        if (this.p0.a.p()) {
            int i = this.q0;
            if (i == -1) {
                return 0;
            }
            return i;
        }
        qp8 qp8Var = this.p0;
        return qp8Var.a.b(qp8Var.b.a);
    }

    @Override
    public final void A0(int i, u07 u07Var) {
        r0(fv5.u(u07Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        bw5 bw5Var = this.A;
        qpf qpfVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    rfe.a();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                qpfVar.b(z);
                bw5Var.a(s());
                return;
            }
        }
        qpfVar.b(false);
        bw5Var.a(false);
    }

    @Override
    public final ahf B() {
        B1();
        return this.k0;
    }

    @Override
    public final Looper B0() {
        return this.t;
    }

    public final void B1() {
        IllegalStateException illegalStateException;
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = lbf.a;
            Locale locale = Locale.US;
            String j = h50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                tgg.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            rfe.b(j);
        }
    }

    @Override
    public final void C() {
        m1();
    }

    @Override
    public final void C0() {
        B1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override
    public final float D() {
        B1();
        return this.b0;
    }

    @Override
    public final void D0(u07 u07Var) {
        N0(fv5.u(u07Var));
    }

    @Override
    public final void E() {
        k1(l0(), -9223372036854775807L, false);
    }

    @Override
    public final void E0() {
        B1();
    }

    @Override
    public final n10 F() {
        B1();
        return this.a0;
    }

    @Override
    public final boolean F0() {
        B1();
        return this.I;
    }

    @Override
    public final void G(int i, boolean z) {
        B1();
    }

    @Override
    public final j0f G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final ii3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        qp8 qp8Var = this.p0;
        long j = 0;
        if (qp8Var.k.d != qp8Var.b.d) {
            return lbf.n0(qp8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = qp8Var.q;
        if (this.p0.k.c()) {
            qp8 qp8Var2 = this.p0;
            qp8Var2.a.g(qp8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        qp8 qp8Var3 = this.p0;
        dqe dqeVar = qp8Var3.a;
        Object obj = qp8Var3.k.a;
        aqe aqeVar = this.o;
        dqeVar.g(obj, aqeVar);
        return lbf.n0(j + aqeVar.e);
    }

    @Override
    public final void I() {
        B1();
    }

    @Override
    public final void I0(int i) {
        B1();
    }

    @Override
    public final void J(int i, int i2) {
        B1();
    }

    @Override
    public final void J0() {
        int e;
        if (!y0().p() && !m()) {
            if (b1()) {
                dqe y0 = y0();
                if (y0.p()) {
                    e = -1;
                } else {
                    int l0 = l0();
                    B1();
                    int i = this.H;
                    if (i == 1) {
                        i = 0;
                    }
                    B1();
                    e = y0.e(l0, i, this.I);
                }
                if (e == -1) {
                    B1();
                    return;
                } else if (e == l0()) {
                    k1(l0(), -9223372036854775807L, true);
                    return;
                } else {
                    k1(e, -9223372036854775807L, false);
                    return;
                }
            } else if (P0() && u0()) {
                k1(l0(), -9223372036854775807L, false);
                return;
            } else {
                B1();
                return;
            }
        }
        B1();
    }

    @Override
    public final void K(int i) {
        B1();
    }

    @Override
    public final void K0() {
        B1();
        long k = k() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        l1(Math.max(k, 0L));
    }

    @Override
    public final int L() {
        B1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override
    public final void L0() {
        B1();
        long k = k() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        l1(Math.max(k, 0L));
    }

    @Override
    public final void M(j0f j0fVar) {
        B1();
        hg3 hg3Var = this.i;
        hg3Var.getClass();
        j0f G0 = G0();
        if (!j0fVar.equals(hg3Var.f)) {
            hg3Var.m(j0fVar);
        }
        if (!G0.equals(j0fVar)) {
            this.m.e(19, new uu3(j0fVar, (byte) 12));
        }
    }

    @Override
    public final c17 M0() {
        B1();
        return this.Q;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void N0(List list) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(-1, -9223372036854775807L, U0, true);
    }

    @Override
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override
    public final long O0() {
        B1();
        return this.l0;
    }

    @Override
    public final void P(int i, int i2) {
        boolean z;
        B1();
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            qp8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        dqe y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).a()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(SurfaceHolder surfaceHolder) {
        B1();
        if (surfaceHolder == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            t1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            g1(surfaceFrame.width(), surfaceFrame.height());
            return;
        }
        t1(null);
        g1(0, 0);
    }

    public final void Q0(int i, List list) {
        boolean z;
        boolean z2;
        B1();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        int min = Math.min(i, this.p.size());
        if (this.p0.a.p()) {
            if (this.q0 == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            B1();
            p1(-1, -9223372036854775807L, list, z2);
            return;
        }
        z1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void R(float f) {
        B1();
        float i = lbf.i(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == i) {
            return;
        }
        if (i != 0.0f) {
            f2 = i;
        }
        this.c0 = f2;
        this.b0 = i;
        this.l.h.c(32, Float.valueOf(i)).b();
        this.m.e(22, new qc(i, (byte) 2));
    }

    public final qp8 R0(qp8 qp8Var, int i, List list) {
        dqe dqeVar = qp8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                t77 t77Var = new t77((ri0) list.get(i2), this.q);
                arrayList.add(t77Var);
                arrayList2.add(i2 + i, new ba4(t77Var.b, t77Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                vq8 vq8Var = new vq8(arrayList2, this.O);
                qp8 e1 = e1(qp8Var, vq8Var, Z0(dqeVar, vq8Var, Y0(qp8Var), W0(qp8Var)));
                this.l.h.d(new ka4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
                return e1;
            }
        }
    }

    @Override
    public final void S() {
        if (!y0().p() && !m()) {
            boolean c1 = c1();
            if (P0() && !c0()) {
                if (c1) {
                    m1();
                    return;
                } else {
                    B1();
                    return;
                }
            }
            if (c1) {
                long k = k();
                B1();
                if (k <= this.n0) {
                    m1();
                    return;
                }
            }
            l1(0L);
            return;
        }
        B1();
    }

    public final c17 S0() {
        boolean z;
        dqe y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        u07 u07Var = y0.m(l0(), this.a, 0L).b;
        a17 a = this.o0.a();
        c17 c17Var = u07Var.d;
        if (c17Var != null) {
            fv5 fv5Var = c17Var.L;
            byte[] bArr = c17Var.k;
            CharSequence charSequence = c17Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = c17Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = c17Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = c17Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = c17Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = c17Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = c17Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = c17Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.f(z);
                a.h = l;
            }
            ad9 ad9Var = c17Var.i;
            if (ad9Var != null) {
                a.i = ad9Var;
            }
            ad9 ad9Var2 = c17Var.j;
            if (ad9Var2 != null) {
                a.j = ad9Var2;
            }
            Uri uri = c17Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, c17Var.m);
                a.l = c17Var.l;
            }
            Integer num = c17Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = c17Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = c17Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = c17Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = c17Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = c17Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = c17Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = c17Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = c17Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = c17Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = c17Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = c17Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = c17Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = c17Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = c17Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = c17Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = c17Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = c17Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = c17Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = c17Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = c17Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = c17Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = c17Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!fv5Var.isEmpty()) {
                a.K = fv5.q(fv5Var);
            }
        }
        return new c17(a);
    }

    @Override
    public final void T(List list, int i, long j) {
        B1();
        ArrayList U0 = U0(list);
        B1();
        p1(i, j, U0, false);
    }

    public final void T0(TextureView textureView) {
        B1();
        if (textureView != null && textureView == this.X) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
        }
    }

    @Override
    public final o94 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((u07) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final qq8 V0(pq8 pq8Var) {
        int Y0 = Y0(this.p0);
        dqe dqeVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        pa4 pa4Var = this.l;
        return new qq8(pa4Var, pq8Var, dqeVar, Y0, pa4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(qp8 qp8Var) {
        h77 h77Var = qp8Var.b;
        long j = qp8Var.c;
        dqe dqeVar = qp8Var.a;
        if (h77Var.c()) {
            Object obj = qp8Var.b.a;
            aqe aqeVar = this.o;
            dqeVar.g(obj, aqeVar);
            if (j == -9223372036854775807L) {
                return lbf.n0(dqeVar.m(Y0(qp8Var), this.a, 0L).k);
            }
            return lbf.n0(j) + lbf.n0(aqeVar.e);
        }
        return lbf.n0(X0(qp8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(qp8 qp8Var) {
        long j;
        if (qp8Var.a.p()) {
            return lbf.X(this.r0);
        }
        if (qp8Var.p) {
            j = qp8Var.l();
        } else {
            j = qp8Var.s;
        }
        if (qp8Var.b.c()) {
            return j;
        }
        dqe dqeVar = qp8Var.a;
        Object obj = qp8Var.b.a;
        aqe aqeVar = this.o;
        dqeVar.g(obj, aqeVar);
        return j + aqeVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(qp8 qp8Var) {
        if (qp8Var.a.p()) {
            return this.q0;
        }
        return qp8Var.a.g(qp8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(dqe dqeVar, vq8 vq8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!dqeVar.p() && !vq8Var.p()) {
            Pair i3 = dqeVar.i(this.a, this.o, i, lbf.X(j));
            Object obj = i3.first;
            if (vq8Var.b(obj) != -1) {
                return i3;
            }
            int T = pa4.T(this.a, this.o, this.H, this.I, obj, dqeVar, vq8Var);
            if (T != -1) {
                cqe cqeVar = this.a;
                vq8Var.m(T, cqeVar, 0L);
                return f1(vq8Var, T, lbf.n0(cqeVar.k));
            }
            return f1(vq8Var, -1, -9223372036854775807L);
        }
        if (dqeVar.p() || !vq8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(vq8Var, i2, j2);
    }

    @Override
    public final void a() {
        int i;
        B1();
        qp8 qp8Var = this.p0;
        if (qp8Var.e != 1) {
            return;
        }
        qp8 f = qp8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        qp8 d1 = d1(f, i);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void a0() {
        B1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    @Override
    public final void b() {
        V(false);
    }

    @Override
    public final long b0() {
        B1();
        if (m()) {
            qp8 qp8Var = this.p0;
            if (qp8Var.k.equals(qp8Var.b)) {
                return lbf.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        dqe y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(rp8 rp8Var) {
        B1();
        if (this.p0.o.equals(rp8Var)) {
            return;
        }
        qp8 g = this.p0.g(rp8Var);
        this.J++;
        this.l.h.c(4, rp8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        dqe y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        dqe y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j) {
        l1(j);
    }

    @Override
    public final void d0() {
        int e;
        dqe y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            B1();
        } else if (e == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(e, -9223372036854775807L, false);
        }
    }

    @Override
    public final void e(float f) {
        c(new rp8(f, j().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final qp8 e1(qp8 qp8Var, dqe dqeVar, Pair pair) {
        boolean z;
        h77 h77Var;
        b0f b0fVar;
        fs6 fs6Var;
        List list;
        int i;
        long j;
        if (!dqeVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        dqe dqeVar2 = qp8Var.a;
        long W0 = W0(qp8Var);
        qp8 j2 = qp8Var.j(dqeVar);
        if (dqeVar.p()) {
            h77 h77Var2 = qp8.u;
            long X = lbf.X(this.r0);
            b0f b0fVar2 = b0f.d;
            fs6 fs6Var2 = this.b;
            yr4 yr4Var = fv5.b;
            qp8 c = j2.d(h77Var2, X, X, X, 0L, b0fVar2, fs6Var2, gj9.e).c(h77Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = lbf.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            h77Var = new h77(pair.first);
        } else {
            h77Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = lbf.X(W0);
        if (!dqeVar2.p()) {
            X2 -= dqeVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == dqeVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = dqeVar.b(j2.k.a);
                if (b != -1 && dqeVar.f(b, this.o, false).c == dqeVar.g(h77Var.a, this.o).c) {
                    return j2;
                }
                dqeVar.g(h77Var.a, this.o);
                boolean c2 = h77Var.c();
                aqe aqeVar = this.o;
                if (c2) {
                    j = aqeVar.a(h77Var.b, h77Var.c);
                } else {
                    j = aqeVar.d;
                }
                h77 h77Var3 = h77Var;
                qp8 c3 = j2.d(h77Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(h77Var3);
                c3.q = j;
                return c3;
            }
            h77 h77Var4 = h77Var;
            wyh.q(!h77Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            qp8 d = j2.d(h77Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        h77 h77Var5 = h77Var;
        wyh.q(!h77Var5.c());
        if (!equals) {
            b0fVar = b0f.d;
            fs6Var = this.b;
            yr4 yr4Var2 = fv5.b;
            list = gj9.e;
        } else {
            b0fVar = j2.h;
            fs6Var = j2.i;
            list = j2.j;
        }
        qp8 c4 = j2.d(h77Var5, longValue, longValue, longValue, 0L, b0fVar, fs6Var, list).c(h77Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final l0f f0() {
        B1();
        return (l0f) this.p0.i.e;
    }

    public final Pair f1(dqe dqeVar, int i, long j) {
        if (dqeVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= dqeVar.o()) {
            i = dqeVar.a(this.I);
            j = lbf.n0(dqeVar.m(i, this.a, 0L).k);
        }
        return dqeVar.i(this.a, this.o, i, lbf.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final c17 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        pwa pwaVar = this.Z;
        if (i == pwaVar.a && i2 == pwaVar.b) {
            return;
        }
        this.Z = new pwa(i, i2);
        jg2 jg2Var = this.s0;
        if (jg2Var != null) {
            jg2Var.execute(new mu(this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new ln0(i, i2, (byte) 1));
        n1(2, 14, new pwa(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            qp8 qp8Var = this.p0;
            h77 h77Var = qp8Var.b;
            dqe dqeVar = qp8Var.a;
            Object obj = h77Var.a;
            aqe aqeVar = this.o;
            dqeVar.g(obj, aqeVar);
            return lbf.n0(aqeVar.a(h77Var.b, h77Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final l63 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        tgg.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "] [" + v07.b() + "]");
        B1();
        this.y.M();
        this.z.b(false);
        this.A.a(false);
        ea4 ea4Var = this.E;
        if (ea4Var != null && Build.VERSION.SDK_INT >= 34) {
            ea4Var.a();
        }
        sb0 sb0Var = this.D;
        ((krb) sb0Var.f).h();
        ((fa4) sb0Var.a).p0((c50) sb0Var.b);
        pa4 pa4Var = this.l;
        if (!pa4Var.d0 && pa4Var.r.getThread().isAlive()) {
            pa4Var.d0 = true;
            rt2 rt2Var = new rt2(pa4Var.I);
            pa4Var.h.c(7, rt2Var).b();
            z = rt2Var.c(pa4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new bs3((byte) 21));
        }
        this.m.d();
        this.j.h();
        uc3 uc3Var = this.u;
        jc3 jc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) uc3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ig0 ig0Var = (ig0) it.next();
            if (ig0Var.b == jc3Var) {
                ig0Var.c = true;
                copyOnWriteArrayList.remove(ig0Var);
            }
        }
        qp8 qp8Var = this.p0;
        if (qp8Var.p) {
            qp8Var = qp8Var.a();
            this.p0 = qp8Var;
        }
        qp8 d1 = d1(qp8Var, 1);
        this.p0 = d1;
        qp8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        jc3 jc3Var2 = this.s;
        krb krbVar = jc3Var2.n;
        krbVar.getClass();
        krbVar.f(new wa2(jc3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = l63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            qp8 qp8Var2 = this.p0;
            if (qp8Var2.a.b(qp8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            qp8 qp8Var3 = this.p0;
            wyh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", qp8Var3.b.a, qp8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(n10 n10Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, n10Var);
        df6 df6Var = this.m;
        if (!equals) {
            this.a0 = n10Var;
            n1(1, 3, n10Var);
            df6Var.c(20, new uu3(n10Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        df6Var.b();
    }

    public final qp8 i1(qp8 qp8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(qp8Var);
        long W0 = W0(qp8Var);
        dqe dqeVar = qp8Var.a;
        this.J++;
        int i3 = i2 - 1;
        while (true) {
            arrayList = this.p;
            if (i3 < i) {
                break;
            }
            arrayList.remove(i3);
            i3--;
        }
        xta xtaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = xtaVar.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 >= i && i7 < i2) {
                i5++;
            } else {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            }
        }
        this.O = new xta(iArr2, new Random(xtaVar.a.nextLong()));
        vq8 vq8Var = new vq8(arrayList, this.O);
        qp8 e1 = e1(qp8Var, vq8Var, Z0(dqeVar, vq8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (pa4.T(this.a, this.o, this.H, this.I, qp8Var.b.a, dqeVar, vq8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final rp8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(c17 c17Var) {
        B1();
        c17Var.getClass();
        if (c17Var.equals(this.R)) {
            return;
        }
        this.R = c17Var;
        this.m.e(15, new v94(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        z94 z94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != z94Var) {
                tgg.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(z94Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return lbf.n0(X0(this.p0));
    }

    @Override
    public final int k0() {
        B1();
        if (m()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(int i, long j, boolean z) {
        boolean z2;
        B1();
        if (i != -1) {
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wyh.f(z2);
            dqe dqeVar = this.p0.a;
            if (!dqeVar.p() && i >= dqeVar.o()) {
                return;
            }
            jc3 jc3Var = this.s;
            if (!jc3Var.r) {
                al Q = jc3Var.Q();
                jc3Var.r = true;
                jc3Var.V(Q, -1, new ao2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                tgg.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ma4 ma4Var = new ma4(this.p0);
                ma4Var.a(1);
                fa4 fa4Var = this.k.b;
                fa4Var.j.f(new c04(fa4Var, ma4Var, (byte) 10));
                return;
            }
            qp8 qp8Var = this.p0;
            int i2 = qp8Var.e;
            if (i2 == 3 || (i2 == 4 && !dqeVar.p())) {
                qp8Var = this.p0.h(2);
            }
            int l0 = l0();
            qp8 e1 = e1(qp8Var, dqeVar, f1(dqeVar, i, j));
            this.l.h.c(3, new oa4(dqeVar, i, lbf.X(j))).b();
            z1(e1, 0, true, 1, X0(e1), l0, z);
        }
    }

    @Override
    public final int l() {
        B1();
        return 0;
    }

    @Override
    public final int l0() {
        B1();
        int Y0 = Y0(this.p0);
        if (Y0 == -1) {
            return 0;
        }
        return Y0;
    }

    public final void l1(long j) {
        k1(l0(), j, false);
    }

    @Override
    public final boolean m() {
        B1();
        return this.p0.b.c();
    }

    @Override
    public final boolean m0(int i) {
        B1();
        return this.P.a(i);
    }

    public final void m1() {
        int k;
        dqe y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            B1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            B1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            B1();
        } else if (k == l0()) {
            k1(l0(), -9223372036854775807L, true);
        } else {
            k1(k, -9223372036854775807L, false);
        }
    }

    @Override
    public final long n() {
        dqe y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        cqe cqeVar = this.a;
        if (y0.m(l0, cqeVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (lbf.G(cqeVar.f) - cqeVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            xf xfVar = new xf(i, (byte) 4);
            df6 df6Var = this.m;
            df6Var.c(8, xfVar);
            x1();
            df6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        ui0[] ui0VarArr;
        ui0[] ui0VarArr2;
        for (ui0 ui0Var : this.g) {
            if (i == -1 || ui0Var.b == i) {
                qq8 V0 = V0(ui0Var);
                wyh.q(!V0.f);
                V0.c = i2;
                wyh.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (ui0 ui0Var2 : this.h) {
            if (ui0Var2 != null && (i == -1 || ui0Var2.b == i)) {
                qq8 V02 = V0(ui0Var2);
                wyh.q(!V02.f);
                V02.c = i2;
                wyh.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return lbf.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(ri0 ri0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(ri0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(fq8 fq8Var) {
        boolean z;
        B1();
        fq8Var.getClass();
        df6 df6Var = this.m;
        if (df6Var.j) {
            if (Thread.currentThread() == df6Var.b) {
                z = true;
            } else {
                z = false;
            }
            wyh.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = df6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            cf6 cf6Var = (cf6) it.next();
            if (cf6Var.a.equals(fq8Var)) {
                bf6 bf6Var = df6Var.d;
                cf6Var.d = true;
                if (bf6Var != null && cf6Var.c) {
                    cf6Var.c = false;
                    bf6Var.h(cf6Var.a, cf6Var.b.h());
                }
                copyOnWriteArraySet.remove(cf6Var);
            }
        }
    }

    public final void p1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        boolean z2;
        int Y0 = Y0(this.p0);
        long k = k();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            t77 t77Var = new t77((ri0) list.get(i3), this.q);
            arrayList2.add(t77Var);
            arrayList.add(i3, new ba4(t77Var.b, t77Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        vq8 vq8Var = new vq8(arrayList, this.O);
        boolean p = vq8Var.p();
        int i4 = vq8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = vq8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        qp8 e1 = e1(this.p0, vq8Var, f1(vq8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!vq8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        qp8 d1 = d1(e1, i5);
        this.l.h.c(17, new ka4(arrayList2, this.O, i2, lbf.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final dq8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(u07 u07Var) {
        N0(fv5.u(u07Var));
    }

    public final void q1(c9a c9aVar) {
        B1();
        if (c9aVar == null) {
            c9aVar = c9a.f;
        }
        if (!this.N.equals(c9aVar)) {
            this.N = c9aVar;
            this.l.h.c(5, c9aVar).b();
        }
    }

    @Override
    public final void r(u07 u07Var, long j) {
        T(fv5.u(u07Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        sqe sqeVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((ba4) arrayList.get(i3)).b.k.a((u07) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                ba4 ba4Var = (ba4) arrayList.get(i4);
                dqe dqeVar = ba4Var.c;
                u07 u07Var = (u07) list.get(i4 - i);
                if (dqeVar instanceof sqe) {
                    sqeVar = new sqe(((sqe) dqeVar).e, u07Var);
                } else {
                    sqeVar = new sqe(dqeVar, u07Var);
                }
                ba4Var.c = sqeVar;
            }
            z1(this.p0.j(new vq8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList U0 = U0(list);
        if (this.p0.a.p()) {
            if (this.q0 != -1) {
                z2 = false;
            }
            B1();
            p1(-1, -9223372036854775807L, U0, z2);
            return;
        }
        qp8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(oef.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            bs3.e("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override
    public final boolean s() {
        B1();
        return this.p0.l;
    }

    @Override
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(gef gefVar) {
        B1();
        qq8 V0 = V0(this.x);
        wyh.q(!V0.f);
        V0.c = (byte) 7;
        wyh.q(!V0.f);
        V0.d = gefVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        yr4 yr4Var = fv5.b;
        this.e0 = new l63(this.p0.s, gj9.e);
    }

    @Override
    public final void t() {
        P(0, Integer.MAX_VALUE);
    }

    @Override
    public final void t0(int i, int i2, int i3) {
        boolean z;
        B1();
        if (i >= 0 && i <= i2 && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            dqe y0 = y0();
            this.J++;
            lbf.W(i, min, min2, arrayList);
            xta xtaVar = this.O;
            xtaVar.getClass();
            this.O = xtaVar;
            vq8 vq8Var = new vq8(arrayList, this.O);
            qp8 qp8Var = this.p0;
            qp8 e1 = e1(qp8Var, vq8Var, Z0(y0, vq8Var, Y0(qp8Var), W0(this.p0)));
            xta xtaVar2 = this.O;
            pa4 pa4Var = this.l;
            pa4Var.getClass();
            pa4Var.h.c(19, new la4(i, min, min2, xtaVar2)).b();
            z1(e1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(Surface surface) {
        boolean z;
        long j;
        Surface surface2 = this.T;
        boolean z2 = true;
        if (surface2 != null && surface2 != surface) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j = this.B;
        } else {
            j = -9223372036854775807L;
        }
        pa4 pa4Var = this.l;
        if (!pa4Var.d0 && pa4Var.r.getThread().isAlive()) {
            rt2 rt2Var = new rt2(pa4Var.I);
            pa4Var.h.c(30, new Pair(surface, rt2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = rt2Var.c(j);
            }
        }
        if (z) {
            Surface surface3 = this.T;
            Surface surface4 = this.U;
            if (surface3 == surface4) {
                try {
                    surface4.release();
                } catch (Throwable unused) {
                }
                this.U = null;
            }
        }
        this.T = surface;
        if (!z2) {
            w1(new o94(2, new qa4(3), 1003));
        }
    }

    @Override
    public final u07 u() {
        dqe y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        dqe y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).h) {
            return true;
        }
        return false;
    }

    public final void u1(Surface surface) {
        int i;
        B1();
        j1();
        t1(surface);
        if (surface == null) {
            i = 0;
        } else {
            i = -1;
        }
        g1(i, i);
    }

    @Override
    public final void v(boolean z) {
        B1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            w94 w94Var = new w94((byte) 0, z);
            df6 df6Var = this.m;
            df6Var.c(9, w94Var);
            x1();
            df6Var.b();
        }
    }

    @Override
    public final int v0() {
        B1();
        return this.p0.n;
    }

    public final void v1(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        B1();
        if (textureView == null) {
            B1();
            j1();
            t1(null);
            g1(0, 0);
            return;
        }
        j1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            tgg.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            t1(null);
            g1(0, 0);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        t1(surface);
        this.U = surface;
        g1(textureView.getWidth(), textureView.getHeight());
    }

    @Override
    public final int w() {
        if (!m0(16)) {
            return 0;
        }
        long b0 = b0();
        long duration = getDuration();
        if (b0 == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return lbf.j(lbf.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(o94 o94Var) {
        qp8 qp8Var = this.p0;
        qp8 c = qp8Var.c(qp8Var.b);
        c.q = c.s;
        c.r = 0L;
        qp8 d1 = d1(c, 1);
        if (o94Var != null) {
            d1 = d1.f(o94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        z1(d1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long x() {
        B1();
        return this.n0;
    }

    @Override
    public final int x0() {
        B1();
        return this.H;
    }

    public final void x1() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        dq8 dq8Var = this.P;
        String str = lbf.a;
        fa4 fa4Var = this.f;
        boolean m = fa4Var.m();
        boolean c0 = fa4Var.c0();
        boolean c1 = fa4Var.c1();
        boolean b1 = fa4Var.b1();
        boolean P0 = fa4Var.P0();
        boolean u0 = fa4Var.u0();
        boolean p = fa4Var.y0().p();
        cq8 cq8Var = new cq8();
        cq8Var.a.e(this.c.a);
        boolean z7 = !m;
        cq8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        cq8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        cq8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        cq8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        cq8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        cq8Var.a(9, z5);
        cq8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        cq8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        cq8Var.a(12, z8);
        dq8 b = cq8Var.b();
        this.P = b;
        if (!b.equals(dq8Var)) {
            this.m.c(13, new v94(this, (byte) 2));
        }
    }

    @Override
    public final void y(fq8 fq8Var) {
        fq8Var.getClass();
        this.m.a(fq8Var);
    }

    @Override
    public final dqe y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        qp8 qp8Var = this.p0;
        int i3 = qp8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (qp8Var.l == z && i3 == i2 && qp8Var.m == i) {
            return;
        }
        this.J++;
        if (qp8Var.p) {
            qp8Var = qp8Var.a();
        }
        qp8 e = qp8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        dqe y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return lbf.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final qp8 qp8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        u07 u07Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        u07 u07Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        u07 u07Var3;
        Object obj4;
        long j5;
        boolean z5;
        qp8 qp8Var2 = this.p0;
        this.p0 = qp8Var;
        if (!qp8Var.a.p()) {
            if (qp8Var.a.b(qp8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            wyh.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", qp8Var.b.a, qp8Var.a.getClass().getName(), Integer.valueOf(qp8Var.a.o())), z5);
        }
        boolean equals = qp8Var2.a.equals(qp8Var.a);
        cqe cqeVar = this.a;
        aqe aqeVar = this.o;
        dqe dqeVar = qp8Var2.a;
        h77 h77Var = qp8Var2.b;
        dqe dqeVar2 = qp8Var.a;
        h77 h77Var2 = qp8Var.b;
        if (dqeVar2.p() && dqeVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (dqeVar2.p() != dqeVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!dqeVar.m(dqeVar.g(h77Var.a, aqeVar).c, cqeVar, 0L).a.equals(dqeVar2.m(dqeVar2.g(h77Var2.a, aqeVar).c, cqeVar, 0L).a)) {
                if (z) {
                    i5 = 1;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i5 = 2;
                        }
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
                if (!equals) {
                    i5 = 3;
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                } else {
                    rfe.a();
                    return;
                }
            } else if (z && i2 == 0 && h77Var.d < h77Var2.d) {
                pair = new Pair(Boolean.TRUE, 0);
            } else if (z && i2 == 1 && z2) {
                pair = new Pair(Boolean.TRUE, 2);
            } else {
                pair = new Pair(Boolean.FALSE, -1);
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue = ((Integer) pair.second).intValue();
        if (booleanValue) {
            if (!qp8Var.a.p()) {
                u07Var = qp8Var.a.m(qp8Var.a.g(qp8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                u07Var = null;
            }
            this.o0 = c17.M;
        } else {
            u07Var = null;
        }
        if (booleanValue || !qp8Var2.j.equals(qp8Var.j)) {
            a17 a = this.o0.a();
            List list = qp8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                on7 on7Var = (on7) list.get(i12);
                int i13 = i4;
                while (true) {
                    mn7[] mn7VarArr = on7Var.a;
                    if (i13 < mn7VarArr.length) {
                        mn7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new c17(a);
        }
        c17 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (qp8Var2.l != qp8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (qp8Var2.e != qp8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (qp8Var2.g != qp8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new k61(qp8Var, i));
        }
        if (z) {
            aqe aqeVar2 = new aqe();
            if (!qp8Var2.a.p()) {
                Object obj5 = qp8Var2.b.a;
                qp8Var2.a.g(obj5, aqeVar2);
                int i14 = aqeVar2.c;
                int b = qp8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = qp8Var2.a.m(i14, this.a, 0L).a;
                u07Var2 = this.a.b;
                obj2 = obj5;
                i10 = i14;
                i11 = b;
            } else {
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                i10 = i3;
                i11 = i10;
                obj = null;
                u07Var2 = null;
                obj2 = null;
            }
            h77 h77Var3 = qp8Var2.b;
            if (i2 == 0) {
                boolean c = h77Var3.c();
                h77 h77Var4 = qp8Var2.b;
                if (c) {
                    j4 = aqeVar2.a(h77Var4.b, h77Var4.c);
                    a1 = a1(qp8Var2);
                } else if (h77Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = aqeVar2.e;
                    j3 = aqeVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (h77Var3.c()) {
                j4 = qp8Var2.s;
                a1 = a1(qp8Var2);
            } else {
                j2 = aqeVar2.e;
                j3 = qp8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = lbf.n0(j4);
            long n02 = lbf.n0(a1);
            h77 h77Var5 = qp8Var2.b;
            gq8 gq8Var = new gq8(obj, i10, u07Var2, obj2, i11, n0, n02, h77Var5.b, h77Var5.c);
            cqe cqeVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                qp8 qp8Var3 = this.p0;
                Object obj6 = qp8Var3.b.a;
                qp8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, cqeVar2, 0L).a;
                u07Var3 = cqeVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                u07Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = lbf.n0(j);
            if (this.p0.b.c()) {
                j5 = lbf.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            h77 h77Var6 = this.p0.b;
            this.m.c(11, new x94(i2, gq8Var, new gq8(obj3, l0, u07Var3, obj4, i15, n03, j5, h77Var6.b, h77Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new oi(u07Var, intValue, (byte) 8));
        }
        if (qp8Var2.f != qp8Var.f) {
            this.m.c(10, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
            if (qp8Var.f != null) {
                this.m.c(10, new af6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        qp8 qp8Var4 = qp8Var;
                        fq8 fq8Var = (fq8) obj8;
                        switch (b2) {
                            case 0:
                                fq8Var.j(qp8Var4.g);
                                fq8Var.o(qp8Var4.g);
                                return;
                            case 1:
                                fq8Var.I(qp8Var4.e, qp8Var4.l);
                                return;
                            case 2:
                                fq8Var.t(qp8Var4.e);
                                return;
                            case 3:
                                fq8Var.p(qp8Var4.m, qp8Var4.l);
                                return;
                            case 4:
                                fq8Var.f(qp8Var4.n);
                                return;
                            case 5:
                                fq8Var.P(qp8Var4.m());
                                return;
                            case 6:
                                fq8Var.K(qp8Var4.o);
                                return;
                            case 7:
                                fq8Var.F(qp8Var4.f);
                                return;
                            case 8:
                                fq8Var.G(qp8Var4.f);
                                return;
                            default:
                                fq8Var.A((l0f) qp8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        fs6 fs6Var = qp8Var2.i;
        fs6 fs6Var2 = qp8Var.i;
        if (fs6Var != fs6Var2) {
            hg3 hg3Var = this.i;
            hg3Var.getClass();
            hg3Var.c = (tz4) fs6Var2.f;
            this.m.c(2, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new uu3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || qp8Var2.m != qp8Var.m) {
            this.m.c(5, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (qp8Var2.n != qp8Var.n) {
            this.m.c(6, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (qp8Var2.m() != qp8Var.m()) {
            this.m.c(7, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!qp8Var2.o.equals(qp8Var.o)) {
            this.m.c(12, new af6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    qp8 qp8Var4 = qp8Var;
                    fq8 fq8Var = (fq8) obj8;
                    switch (b2) {
                        case 0:
                            fq8Var.j(qp8Var4.g);
                            fq8Var.o(qp8Var4.g);
                            return;
                        case 1:
                            fq8Var.I(qp8Var4.e, qp8Var4.l);
                            return;
                        case 2:
                            fq8Var.t(qp8Var4.e);
                            return;
                        case 3:
                            fq8Var.p(qp8Var4.m, qp8Var4.l);
                            return;
                        case 4:
                            fq8Var.f(qp8Var4.n);
                            return;
                        case 5:
                            fq8Var.P(qp8Var4.m());
                            return;
                        case 6:
                            fq8Var.K(qp8Var4.o);
                            return;
                        case 7:
                            fq8Var.F(qp8Var4.f);
                            return;
                        case 8:
                            fq8Var.G(qp8Var4.f);
                            return;
                        default:
                            fq8Var.A((l0f) qp8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (qp8Var2.p != qp8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((z94) it.next()).a.A1();
            }
        }
    }
}
