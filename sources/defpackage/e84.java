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
public final class e84 implements nl8 {
    public final rs5 A;
    public final short B;
    public final dx4 C;
    public final nb0 D;
    public final d84 E;
    public final nw3 F;
    public final nw3 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final gz9 M;
    public b3a N;
    public fna O;
    public jl8 P;
    public ex6 Q;
    public ex6 R;
    public qq4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public ypa Z;
    public final yye a;
    public i10 a0;
    public final mo6 b;
    public float b0;
    public final jl8 c;
    public float c0;
    public final bs2 d;
    public boolean d0;
    public final Context e;
    public w43 e0;
    public final e84 f;
    public final boolean f0;
    public final oi0[] g;
    public boolean g0;
    public final oi0[] h;
    public final int h0;
    public final qe3 i;
    public boolean i0;
    public final zjb j;
    public final qg3 j0;
    public final u74 k;
    public dpf k0;
    public final o84 l;
    public final short l0;
    public final pb6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final wye o;
    public ex6 o0;
    public final ArrayList p;
    public wk8 p0;
    public final boolean q;
    public int q0;
    public final j37 r;
    public long r0;
    public final ua3 s;
    public xe2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final fb3 u;
    public final xjb v;
    public final y74 w;
    public final z74 x;
    public final gk4 y;
    public final txf z;

    static {
        xw6.a("media3.exoplayer");
    }

    public e84(o74 o74Var) {
        boolean z;
        int i;
        e84 e84Var;
        boolean z2;
        d84 d84Var;
        e84 obj = new Object();
        obj.a = new yye();
        obj.t0 = new ArrayList();
        obj.d = new bs2();
        try {
            log.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "]");
            Context context = o74Var.a;
            obj.e = context.getApplicationContext();
            v41 v41Var = o74Var.h;
            xjb xjbVar = o74Var.b;
            v41Var.getClass();
            obj.s = new ua3(xjbVar);
            obj.h0 = o74Var.j;
            obj.a0 = o74Var.k;
            obj.Y = o74Var.l;
            obj.d0 = false;
            obj.B = o74Var.u;
            y74 y74Var = new y74(obj);
            obj.w = y74Var;
            obj.x = new Object();
            Handler handler = new Handler(o74Var.i);
            ff9 ff9Var = (ff9) o74Var.c.get();
            oi0[] b = ff9Var.b(handler, y74Var, y74Var, y74Var, y74Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            obj.h = new oi0[b.length];
            int i2 = 0;
            while (true) {
                oi0[] oi0VarArr = obj.h;
                if (i2 >= oi0VarArr.length) {
                    break;
                }
                ff9Var.a(obj.g[i2]);
                oi0VarArr[i2] = null;
                i2++;
            }
            qe3 qe3Var = (qe3) o74Var.e.get();
            obj.i = qe3Var;
            obj.r = (j37) o74Var.d.get();
            fb3 d = fb3.d(o74Var.g.b);
            obj.u = d;
            obj.q = o74Var.m;
            obj.N = o74Var.n;
            obj.l0 = o74Var.p;
            obj.m0 = o74Var.q;
            obj.n0 = o74Var.r;
            obj.M = o74Var.o;
            Looper looper = o74Var.i;
            obj.t = looper;
            xjb xjbVar2 = o74Var.b;
            obj.v = xjbVar2;
            obj.f = obj;
            obj.m = new pb6(new CopyOnWriteArraySet(), looper, looper.getThread(), xjbVar2, new lq3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new fna();
            oi0[] oi0VarArr2 = obj.g;
            mo6 mo6Var = new mo6(new df9[oi0VarArr2.length], new r84[oi0VarArr2.length], t8f.b, null);
            obj.b = mo6Var;
            obj.o = new wye();
            il8 il8Var = new il8();
            il8Var.a.f(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            qe3Var.getClass();
            il8Var.a(29, true);
            jl8 b2 = il8Var.b();
            obj.c = b2;
            il8 il8Var2 = new il8();
            t41 t41Var = il8Var2.a;
            t41Var.e(b2.a);
            t41Var.c(4);
            t41Var.c(10);
            obj.P = il8Var2.b();
            obj.j = xjbVar2.a(looper, null);
            u74 u74Var = new u74(obj, (byte) 0);
            obj.k = u74Var;
            obj.p0 = wk8.k(mo6Var);
            obj.s.W(obj, looper);
            sl8 sl8Var = new sl8(o74Var.B);
            o84 o84Var = new o84(obj.e, obj.g, obj.h, qe3Var, mo6Var, (fd3) o74Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, o74Var.s, o74Var.t, o74Var.C, looper, xjbVar2, u74Var, sl8Var, obj.x, o74Var.D);
            zjb zjbVar = o84Var.h;
            obj.l = o84Var;
            Looper looper2 = o84Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            ex6 ex6Var = ex6.M;
            obj.Q = ex6Var;
            obj.R = ex6Var;
            obj.o0 = ex6Var;
            obj.q0 = -1;
            obj.e0 = w43.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = o74Var.z;
                    zjb a = xjbVar2.a(o84Var.r, null);
                    i = 31;
                    gi giVar = new gi(context2, z3, (Object) obj, sl8Var, (byte) 17);
                    e84Var = obj;
                    a.f(giVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                e84Var = obj;
            }
            e84 e84Var2 = e84Var;
            try {
                dx4 dx4Var = new dx4((Object) 0, looper2, looper, xjbVar2, new u74(e84Var, (byte) 1));
                e84Var2.C = dx4Var;
                dx4Var.m(new xx3(e84Var2, (byte) 11));
                gk4 gk4Var = new gk4(o74Var.a, looper2, o74Var.i, e84Var2.w, xjbVar2);
                e84Var2.y = gk4Var;
                gk4Var.U();
                if (o74Var.v != Integer.MAX_VALUE && o74Var.w != Integer.MAX_VALUE && o74Var.x != Integer.MAX_VALUE && o74Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                txf txfVar = new txf(context, looper2, xjbVar2);
                e84Var2.z = txfVar;
                if (txfVar.a != z2) {
                    txfVar.a = z2;
                    txfVar.a(z2, txfVar.b);
                }
                e84Var2.A = new rs5(context, looper2, xjbVar2);
                e84Var2.j0 = qg3.c;
                e84Var2.k0 = dpf.d;
                e84Var2.Z = ypa.c;
                if (i3 >= 34) {
                    d84Var = new d84(e84Var2, context);
                } else {
                    d84Var = null;
                }
                e84Var2.E = d84Var;
                e84Var2.F = new nw3((byte) 3);
                e84Var2.G = new nw3((byte) 3);
                obj = e84Var2;
                obj.D = new nb0(obj, e84Var2.w, e84Var2.v, o74Var.v, o74Var.w, o74Var.x, o74Var.y);
                zjbVar.c(38, obj.M).b();
                zjbVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = e84Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(wk8 wk8Var) {
        yye yyeVar = new yye();
        wye wyeVar = new wye();
        wk8Var.a.g(wk8Var.b.a, wyeVar);
        long j = wk8Var.c;
        if (j == -9223372036854775807L) {
            return wk8Var.a.m(wyeVar.c, yyeVar, 0L).k;
        }
        return wyeVar.e + j;
    }

    public static wk8 d1(wk8 wk8Var, int i) {
        wk8 h = wk8Var.h(i);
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
        wk8 wk8Var = this.p0;
        return wk8Var.a.b(wk8Var.b.a);
    }

    @Override
    public final void A0(int i, ww6 ww6Var) {
        r0(vr5.u(ww6Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        rs5 rs5Var = this.A;
        txf txfVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    une.a();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                txfVar.b(z);
                rs5Var.a(s());
                return;
            }
        }
        txfVar.b(false);
        rs5Var.a(false);
    }

    @Override
    public final dpf B() {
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
            String str = pjf.a;
            Locale locale = Locale.US;
            String j = c50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                log.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            une.b(j);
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
    public final void D0(ww6 ww6Var) {
        N0(vr5.u(ww6Var));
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
    public final i10 F() {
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
    public final r8f G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final qg3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        wk8 wk8Var = this.p0;
        long j = 0;
        if (wk8Var.k.d != wk8Var.b.d) {
            return pjf.n0(wk8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = wk8Var.q;
        if (this.p0.k.c()) {
            wk8 wk8Var2 = this.p0;
            wk8Var2.a.g(wk8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        wk8 wk8Var3 = this.p0;
        zye zyeVar = wk8Var3.a;
        Object obj = wk8Var3.k.a;
        wye wyeVar = this.o;
        zyeVar.g(obj, wyeVar);
        return pjf.n0(j + wyeVar.e);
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
                zye y0 = y0();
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
    public final void M(r8f r8fVar) {
        B1();
        qe3 qe3Var = this.i;
        qe3Var.getClass();
        r8f G0 = G0();
        if (!r8fVar.equals(qe3Var.f)) {
            qe3Var.m(r8fVar);
        }
        if (!G0.equals(r8fVar)) {
            this.m.e(19, new et3(r8fVar, (byte) 12));
        }
    }

    @Override
    public final ex6 M0() {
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
        a7i.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            wk8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        zye y0 = y0();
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
        a7i.f(z);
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
        float i = pjf.i(f, 0.0f, 1.0f);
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
        this.m.e(22, new rc(i, (byte) 2));
    }

    public final wk8 R0(wk8 wk8Var, int i, List list) {
        zye zyeVar = wk8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                w37 w37Var = new w37((li0) list.get(i2), this.q);
                arrayList.add(w37Var);
                arrayList2.add(i2 + i, new a84(w37Var.b, w37Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                bm8 bm8Var = new bm8(arrayList2, this.O);
                wk8 e1 = e1(wk8Var, bm8Var, Z0(zyeVar, bm8Var, Y0(wk8Var), W0(wk8Var)));
                this.l.h.d(new j84(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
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

    public final ex6 S0() {
        boolean z;
        zye y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        ww6 ww6Var = y0.m(l0(), this.a, 0L).b;
        cx6 a = this.o0.a();
        ex6 ex6Var = ww6Var.d;
        if (ex6Var != null) {
            vr5 vr5Var = ex6Var.L;
            byte[] bArr = ex6Var.k;
            CharSequence charSequence = ex6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = ex6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = ex6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = ex6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = ex6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = ex6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = ex6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = ex6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.f(z);
                a.h = l;
            }
            s79 s79Var = ex6Var.i;
            if (s79Var != null) {
                a.i = s79Var;
            }
            s79 s79Var2 = ex6Var.j;
            if (s79Var2 != null) {
                a.j = s79Var2;
            }
            Uri uri = ex6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, ex6Var.m);
                a.l = ex6Var.l;
            }
            Integer num = ex6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = ex6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = ex6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = ex6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = ex6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = ex6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = ex6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = ex6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = ex6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = ex6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = ex6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = ex6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = ex6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = ex6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = ex6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = ex6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = ex6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = ex6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = ex6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = ex6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = ex6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = ex6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = ex6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!vr5Var.isEmpty()) {
                a.K = vr5.q(vr5Var);
            }
        }
        return new ex6(a);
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
    public final n74 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((ww6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final wl8 V0(vl8 vl8Var) {
        int Y0 = Y0(this.p0);
        zye zyeVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        o84 o84Var = this.l;
        return new wl8(o84Var, vl8Var, zyeVar, Y0, o84Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(wk8 wk8Var) {
        k37 k37Var = wk8Var.b;
        long j = wk8Var.c;
        zye zyeVar = wk8Var.a;
        if (k37Var.c()) {
            Object obj = wk8Var.b.a;
            wye wyeVar = this.o;
            zyeVar.g(obj, wyeVar);
            if (j == -9223372036854775807L) {
                return pjf.n0(zyeVar.m(Y0(wk8Var), this.a, 0L).k);
            }
            return pjf.n0(j) + pjf.n0(wyeVar.e);
        }
        return pjf.n0(X0(wk8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(wk8 wk8Var) {
        long j;
        if (wk8Var.a.p()) {
            return pjf.X(this.r0);
        }
        if (wk8Var.p) {
            j = wk8Var.l();
        } else {
            j = wk8Var.s;
        }
        if (wk8Var.b.c()) {
            return j;
        }
        zye zyeVar = wk8Var.a;
        Object obj = wk8Var.b.a;
        wye wyeVar = this.o;
        zyeVar.g(obj, wyeVar);
        return j + wyeVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(wk8 wk8Var) {
        if (wk8Var.a.p()) {
            return this.q0;
        }
        return wk8Var.a.g(wk8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(zye zyeVar, bm8 bm8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!zyeVar.p() && !bm8Var.p()) {
            Pair i3 = zyeVar.i(this.a, this.o, i, pjf.X(j));
            Object obj = i3.first;
            if (bm8Var.b(obj) != -1) {
                return i3;
            }
            int T = o84.T(this.a, this.o, this.H, this.I, obj, zyeVar, bm8Var);
            if (T != -1) {
                yye yyeVar = this.a;
                bm8Var.m(T, yyeVar, 0L);
                return f1(bm8Var, T, pjf.n0(yyeVar.k));
            }
            return f1(bm8Var, -1, -9223372036854775807L);
        }
        if (zyeVar.p() || !bm8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(bm8Var, i2, j2);
    }

    @Override
    public final void a() {
        int i;
        B1();
        wk8 wk8Var = this.p0;
        if (wk8Var.e != 1) {
            return;
        }
        wk8 f = wk8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        wk8 d1 = d1(f, i);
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
    public final void b(xk8 xk8Var) {
        B1();
        if (this.p0.o.equals(xk8Var)) {
            return;
        }
        wk8 g = this.p0.g(xk8Var);
        this.J++;
        this.l.h.c(4, xk8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        B1();
        if (m()) {
            wk8 wk8Var = this.p0;
            if (wk8Var.k.equals(wk8Var.b)) {
                return pjf.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        zye y0 = y0();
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
    public final void c(float f) {
        b(new xk8(f, j().b));
    }

    @Override
    public final boolean c0() {
        zye y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        zye y0 = y0();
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
    public final boolean d() {
        B1();
        return this.p0.g;
    }

    @Override
    public final void d0() {
        int e;
        zye y0 = y0();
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
    public final void e() {
        V(false);
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final wk8 e1(wk8 wk8Var, zye zyeVar, Pair pair) {
        boolean z;
        k37 k37Var;
        j8f j8fVar;
        mo6 mo6Var;
        List list;
        int i;
        long j;
        if (!zyeVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        zye zyeVar2 = wk8Var.a;
        long W0 = W0(wk8Var);
        wk8 j2 = wk8Var.j(zyeVar);
        if (zyeVar.p()) {
            k37 k37Var2 = wk8.u;
            long X = pjf.X(this.r0);
            j8f j8fVar2 = j8f.d;
            mo6 mo6Var2 = this.b;
            mp4 mp4Var = vr5.b;
            wk8 c = j2.d(k37Var2, X, X, X, 0L, j8fVar2, mo6Var2, wd9.e).c(k37Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = pjf.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            k37Var = new k37(pair.first);
        } else {
            k37Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = pjf.X(W0);
        if (!zyeVar2.p()) {
            X2 -= zyeVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == zyeVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = zyeVar.b(j2.k.a);
                if (b != -1 && zyeVar.f(b, this.o, false).c == zyeVar.g(k37Var.a, this.o).c) {
                    return j2;
                }
                zyeVar.g(k37Var.a, this.o);
                boolean c2 = k37Var.c();
                wye wyeVar = this.o;
                if (c2) {
                    j = wyeVar.a(k37Var.b, k37Var.c);
                } else {
                    j = wyeVar.d;
                }
                k37 k37Var3 = k37Var;
                wk8 c3 = j2.d(k37Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(k37Var3);
                c3.q = j;
                return c3;
            }
            k37 k37Var4 = k37Var;
            a7i.q(!k37Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            wk8 d = j2.d(k37Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        k37 k37Var5 = k37Var;
        a7i.q(!k37Var5.c());
        if (!equals) {
            j8fVar = j8f.d;
            mo6Var = this.b;
            mp4 mp4Var2 = vr5.b;
            list = wd9.e;
        } else {
            j8fVar = j2.h;
            mo6Var = j2.i;
            list = j2.j;
        }
        wk8 c4 = j2.d(k37Var5, longValue, longValue, longValue, 0L, j8fVar, mo6Var, list).c(k37Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void f(long j) {
        l1(j);
    }

    @Override
    public final t8f f0() {
        B1();
        return (t8f) this.p0.i.e;
    }

    public final Pair f1(zye zyeVar, int i, long j) {
        if (zyeVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= zyeVar.o()) {
            i = zyeVar.a(this.I);
            j = pjf.n0(zyeVar.m(i, this.a, 0L).k);
        }
        return zyeVar.i(this.a, this.o, i, pjf.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final ex6 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        ypa ypaVar = this.Z;
        if (i == ypaVar.a && i2 == ypaVar.b) {
            return;
        }
        this.Z = new ypa(i, i2);
        xe2 xe2Var = this.s0;
        if (xe2Var != null) {
            xe2Var.execute(new nu(this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new fn0(i, i2, (byte) 1));
        n1(2, 14, new ypa(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            wk8 wk8Var = this.p0;
            k37 k37Var = wk8Var.b;
            zye zyeVar = wk8Var.a;
            Object obj = k37Var.a;
            wye wyeVar = this.o;
            zyeVar.g(obj, wyeVar);
            return pjf.n0(wyeVar.a(k37Var.b, k37Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final w43 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        log.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + pjf.a + "] [" + xw6.b() + "]");
        B1();
        this.y.U();
        this.z.b(false);
        this.A.a(false);
        d84 d84Var = this.E;
        if (d84Var != null && Build.VERSION.SDK_INT >= 34) {
            d84Var.a();
        }
        nb0 nb0Var = this.D;
        ((zjb) nb0Var.f).h();
        ((e84) nb0Var.a).p0((x40) nb0Var.b);
        o84 o84Var = this.l;
        if (!o84Var.d0 && o84Var.r.getThread().isAlive()) {
            o84Var.d0 = true;
            bs2 bs2Var = new bs2(o84Var.I);
            o84Var.h.c(7, bs2Var).b();
            z = bs2Var.c(o84Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new lq3((byte) 21));
        }
        this.m.d();
        this.j.h();
        fb3 fb3Var = this.u;
        ua3 ua3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) fb3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cg0 cg0Var = (cg0) it.next();
            if (cg0Var.b == ua3Var) {
                cg0Var.c = true;
                copyOnWriteArrayList.remove(cg0Var);
            }
        }
        wk8 wk8Var = this.p0;
        if (wk8Var.p) {
            wk8Var = wk8Var.a();
            this.p0 = wk8Var;
        }
        wk8 d1 = d1(wk8Var, 1);
        this.p0 = d1;
        wk8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        ua3 ua3Var2 = this.s;
        zjb zjbVar = ua3Var2.n;
        zjbVar.getClass();
        zjbVar.f(new p92(ua3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = w43.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            wk8 wk8Var2 = this.p0;
            if (wk8Var2.a.b(wk8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            wk8 wk8Var3 = this.p0;
            a7i.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", wk8Var3.b.a, wk8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(i10 i10Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, i10Var);
        pb6 pb6Var = this.m;
        if (!equals) {
            this.a0 = i10Var;
            n1(1, 3, i10Var);
            pb6Var.c(20, new et3(i10Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        pb6Var.b();
    }

    public final wk8 i1(wk8 wk8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(wk8Var);
        long W0 = W0(wk8Var);
        zye zyeVar = wk8Var.a;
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
        fna fnaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = fnaVar.b;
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
        this.O = new fna(iArr2, new Random(fnaVar.a.nextLong()));
        bm8 bm8Var = new bm8(arrayList, this.O);
        wk8 e1 = e1(wk8Var, bm8Var, Z0(zyeVar, bm8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (o84.T(this.a, this.o, this.H, this.I, wk8Var.b.a, zyeVar, bm8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final xk8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(ex6 ex6Var) {
        B1();
        ex6Var.getClass();
        if (ex6Var.equals(this.R)) {
            return;
        }
        this.R = ex6Var;
        this.m.e(15, new u74(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        y74 y74Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != y74Var) {
                log.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(y74Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return pjf.n0(X0(this.p0));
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
            a7i.f(z2);
            zye zyeVar = this.p0.a;
            if (!zyeVar.p() && i >= zyeVar.o()) {
                return;
            }
            ua3 ua3Var = this.s;
            if (!ua3Var.r) {
                cl Q = ua3Var.Q();
                ua3Var.r = true;
                ua3Var.V(Q, -1, new mm2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                log.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                l84 l84Var = new l84(this.p0);
                l84Var.a(1);
                e84 e84Var = this.k.b;
                e84Var.j.f(new ly3(e84Var, l84Var, (byte) 10));
                return;
            }
            wk8 wk8Var = this.p0;
            int i2 = wk8Var.e;
            if (i2 == 3 || (i2 == 4 && !zyeVar.p())) {
                wk8Var = this.p0.h(2);
            }
            int l0 = l0();
            wk8 e1 = e1(wk8Var, zyeVar, f1(zyeVar, i, j));
            this.l.h.c(3, new n84(zyeVar, i, pjf.X(j))).b();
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
        zye y0 = y0();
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
        zye y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        yye yyeVar = this.a;
        if (y0.m(l0, yyeVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (pjf.G(yyeVar.f) - yyeVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            zf zfVar = new zf(i, (byte) 4);
            pb6 pb6Var = this.m;
            pb6Var.c(8, zfVar);
            x1();
            pb6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        oi0[] oi0VarArr;
        oi0[] oi0VarArr2;
        for (oi0 oi0Var : this.g) {
            if (i == -1 || oi0Var.b == i) {
                wl8 V0 = V0(oi0Var);
                a7i.q(!V0.f);
                V0.c = i2;
                a7i.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (oi0 oi0Var2 : this.h) {
            if (oi0Var2 != null && (i == -1 || oi0Var2.b == i)) {
                wl8 V02 = V0(oi0Var2);
                a7i.q(!V02.f);
                V02.c = i2;
                a7i.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return pjf.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(li0 li0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(li0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(ll8 ll8Var) {
        boolean z;
        B1();
        ll8Var.getClass();
        pb6 pb6Var = this.m;
        if (pb6Var.j) {
            if (Thread.currentThread() == pb6Var.b) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = pb6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ob6 ob6Var = (ob6) it.next();
            if (ob6Var.a.equals(ll8Var)) {
                nb6 nb6Var = pb6Var.d;
                ob6Var.d = true;
                if (nb6Var != null && ob6Var.c) {
                    ob6Var.c = false;
                    nb6Var.h(ob6Var.a, ob6Var.b.g());
                }
                copyOnWriteArraySet.remove(ob6Var);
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
            w37 w37Var = new w37((li0) list.get(i3), this.q);
            arrayList2.add(w37Var);
            arrayList.add(i3, new a84(w37Var.b, w37Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        bm8 bm8Var = new bm8(arrayList, this.O);
        boolean p = bm8Var.p();
        int i4 = bm8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = bm8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        wk8 e1 = e1(this.p0, bm8Var, f1(bm8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!bm8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        wk8 d1 = d1(e1, i5);
        this.l.h.c(17, new j84(arrayList2, this.O, i2, pjf.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final jl8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(ww6 ww6Var) {
        N0(vr5.u(ww6Var));
    }

    public final void q1(b3a b3aVar) {
        B1();
        if (b3aVar == null) {
            b3aVar = b3a.f;
        }
        if (!this.N.equals(b3aVar)) {
            this.N = b3aVar;
            this.l.h.c(5, b3aVar).b();
        }
    }

    @Override
    public final void r(ww6 ww6Var, long j) {
        T(vr5.u(ww6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        pze pzeVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((a84) arrayList.get(i3)).b.k.a((ww6) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                a84 a84Var = (a84) arrayList.get(i4);
                zye zyeVar = a84Var.c;
                ww6 ww6Var = (ww6) list.get(i4 - i);
                if (zyeVar instanceof pze) {
                    pzeVar = new pze(((pze) zyeVar).e, ww6Var);
                } else {
                    pzeVar = new pze(zyeVar, ww6Var);
                }
                a84Var.c = pzeVar;
            }
            z1(this.p0.j(new bm8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        wk8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(rmf.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            lq3.e("Could not find required lib-effect dependencies.", e);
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

    public final void s1(jmf jmfVar) {
        B1();
        wl8 V0 = V0(this.x);
        a7i.q(!V0.f);
        V0.c = (byte) 7;
        a7i.q(!V0.f);
        V0.d = jmfVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        mp4 mp4Var = vr5.b;
        this.e0 = new w43(this.p0.s, wd9.e);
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
        a7i.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            zye y0 = y0();
            this.J++;
            pjf.W(i, min, min2, arrayList);
            fna fnaVar = this.O;
            fnaVar.getClass();
            this.O = fnaVar;
            bm8 bm8Var = new bm8(arrayList, this.O);
            wk8 wk8Var = this.p0;
            wk8 e1 = e1(wk8Var, bm8Var, Z0(y0, bm8Var, Y0(wk8Var), W0(this.p0)));
            fna fnaVar2 = this.O;
            o84 o84Var = this.l;
            o84Var.getClass();
            o84Var.h.c(19, new k84(i, min, min2, fnaVar2)).b();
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
        o84 o84Var = this.l;
        if (!o84Var.d0 && o84Var.r.getThread().isAlive()) {
            bs2 bs2Var = new bs2(o84Var.I);
            o84Var.h.c(30, new Pair(surface, bs2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = bs2Var.c(j);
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
            w1(new n74(2, new p84(3), 1003));
        }
    }

    @Override
    public final ww6 u() {
        zye y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        zye y0 = y0();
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
            v74 v74Var = new v74((byte) 0, z);
            pb6 pb6Var = this.m;
            pb6Var.c(9, v74Var);
            x1();
            pb6Var.b();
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
            log.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        return pjf.j(pjf.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(n74 n74Var) {
        wk8 wk8Var = this.p0;
        wk8 c = wk8Var.c(wk8Var.b);
        c.q = c.s;
        c.r = 0L;
        wk8 d1 = d1(c, 1);
        if (n74Var != null) {
            d1 = d1.f(n74Var);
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
        jl8 jl8Var = this.P;
        String str = pjf.a;
        e84 e84Var = this.f;
        boolean m = e84Var.m();
        boolean c0 = e84Var.c0();
        boolean c1 = e84Var.c1();
        boolean b1 = e84Var.b1();
        boolean P0 = e84Var.P0();
        boolean u0 = e84Var.u0();
        boolean p = e84Var.y0().p();
        il8 il8Var = new il8();
        il8Var.a.e(this.c.a);
        boolean z7 = !m;
        il8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        il8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        il8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        il8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        il8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        il8Var.a(9, z5);
        il8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        il8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        il8Var.a(12, z8);
        jl8 b = il8Var.b();
        this.P = b;
        if (!b.equals(jl8Var)) {
            this.m.c(13, new u74(this, (byte) 2));
        }
    }

    @Override
    public final void y(ll8 ll8Var) {
        ll8Var.getClass();
        this.m.a(ll8Var);
    }

    @Override
    public final zye y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        wk8 wk8Var = this.p0;
        int i3 = wk8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (wk8Var.l == z && i3 == i2 && wk8Var.m == i) {
            return;
        }
        this.J++;
        if (wk8Var.p) {
            wk8Var = wk8Var.a();
        }
        wk8 e = wk8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        zye y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return pjf.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final wk8 wk8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        ww6 ww6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        ww6 ww6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        ww6 ww6Var3;
        Object obj4;
        long j5;
        boolean z5;
        wk8 wk8Var2 = this.p0;
        this.p0 = wk8Var;
        if (!wk8Var.a.p()) {
            if (wk8Var.a.b(wk8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            a7i.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", wk8Var.b.a, wk8Var.a.getClass().getName(), Integer.valueOf(wk8Var.a.o())), z5);
        }
        boolean equals = wk8Var2.a.equals(wk8Var.a);
        yye yyeVar = this.a;
        wye wyeVar = this.o;
        zye zyeVar = wk8Var2.a;
        k37 k37Var = wk8Var2.b;
        zye zyeVar2 = wk8Var.a;
        k37 k37Var2 = wk8Var.b;
        if (zyeVar2.p() && zyeVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (zyeVar2.p() != zyeVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!zyeVar.m(zyeVar.g(k37Var.a, wyeVar).c, yyeVar, 0L).a.equals(zyeVar2.m(zyeVar2.g(k37Var2.a, wyeVar).c, yyeVar, 0L).a)) {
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
                    une.a();
                    return;
                }
            } else if (z && i2 == 0 && k37Var.d < k37Var2.d) {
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
            if (!wk8Var.a.p()) {
                ww6Var = wk8Var.a.m(wk8Var.a.g(wk8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                ww6Var = null;
            }
            this.o0 = ex6.M;
        } else {
            ww6Var = null;
        }
        if (booleanValue || !wk8Var2.j.equals(wk8Var.j)) {
            cx6 a = this.o0.a();
            List list = wk8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                ij7 ij7Var = (ij7) list.get(i12);
                int i13 = i4;
                while (true) {
                    gj7[] gj7VarArr = ij7Var.a;
                    if (i13 < gj7VarArr.length) {
                        gj7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new ex6(a);
        }
        ex6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (wk8Var2.l != wk8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (wk8Var2.e != wk8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (wk8Var2.g != wk8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new y51(wk8Var, i));
        }
        if (z) {
            wye wyeVar2 = new wye();
            if (!wk8Var2.a.p()) {
                Object obj5 = wk8Var2.b.a;
                wk8Var2.a.g(obj5, wyeVar2);
                int i14 = wyeVar2.c;
                int b = wk8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = wk8Var2.a.m(i14, this.a, 0L).a;
                ww6Var2 = this.a.b;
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
                ww6Var2 = null;
                obj2 = null;
            }
            k37 k37Var3 = wk8Var2.b;
            if (i2 == 0) {
                boolean c = k37Var3.c();
                k37 k37Var4 = wk8Var2.b;
                if (c) {
                    j4 = wyeVar2.a(k37Var4.b, k37Var4.c);
                    a1 = a1(wk8Var2);
                } else if (k37Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = wyeVar2.e;
                    j3 = wyeVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (k37Var3.c()) {
                j4 = wk8Var2.s;
                a1 = a1(wk8Var2);
            } else {
                j2 = wyeVar2.e;
                j3 = wk8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = pjf.n0(j4);
            long n02 = pjf.n0(a1);
            k37 k37Var5 = wk8Var2.b;
            ml8 ml8Var = new ml8(obj, i10, ww6Var2, obj2, i11, n0, n02, k37Var5.b, k37Var5.c);
            yye yyeVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                wk8 wk8Var3 = this.p0;
                Object obj6 = wk8Var3.b.a;
                wk8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, yyeVar2, 0L).a;
                ww6Var3 = yyeVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                ww6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = pjf.n0(j);
            if (this.p0.b.c()) {
                j5 = pjf.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            k37 k37Var6 = this.p0.b;
            this.m.c(11, new w74(i2, ml8Var, new ml8(obj3, l0, ww6Var3, obj4, i15, n03, j5, k37Var6.b, k37Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qi(ww6Var, intValue, (byte) 8));
        }
        if (wk8Var2.f != wk8Var.f) {
            this.m.c(10, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
            if (wk8Var.f != null) {
                this.m.c(10, new mb6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        wk8 wk8Var4 = wk8Var;
                        ll8 ll8Var = (ll8) obj8;
                        switch (b2) {
                            case 0:
                                ll8Var.j(wk8Var4.g);
                                ll8Var.o(wk8Var4.g);
                                return;
                            case 1:
                                ll8Var.I(wk8Var4.e, wk8Var4.l);
                                return;
                            case 2:
                                ll8Var.t(wk8Var4.e);
                                return;
                            case 3:
                                ll8Var.p(wk8Var4.m, wk8Var4.l);
                                return;
                            case 4:
                                ll8Var.f(wk8Var4.n);
                                return;
                            case 5:
                                ll8Var.P(wk8Var4.m());
                                return;
                            case 6:
                                ll8Var.K(wk8Var4.o);
                                return;
                            case 7:
                                ll8Var.E(wk8Var4.f);
                                return;
                            case 8:
                                ll8Var.F(wk8Var4.f);
                                return;
                            default:
                                ll8Var.z((t8f) wk8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        mo6 mo6Var = wk8Var2.i;
        mo6 mo6Var2 = wk8Var.i;
        if (mo6Var != mo6Var2) {
            qe3 qe3Var = this.i;
            qe3Var.getClass();
            qe3Var.c = (dx4) mo6Var2.f;
            this.m.c(2, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new et3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || wk8Var2.m != wk8Var.m) {
            this.m.c(5, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (wk8Var2.n != wk8Var.n) {
            this.m.c(6, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (wk8Var2.m() != wk8Var.m()) {
            this.m.c(7, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!wk8Var2.o.equals(wk8Var.o)) {
            this.m.c(12, new mb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    wk8 wk8Var4 = wk8Var;
                    ll8 ll8Var = (ll8) obj8;
                    switch (b2) {
                        case 0:
                            ll8Var.j(wk8Var4.g);
                            ll8Var.o(wk8Var4.g);
                            return;
                        case 1:
                            ll8Var.I(wk8Var4.e, wk8Var4.l);
                            return;
                        case 2:
                            ll8Var.t(wk8Var4.e);
                            return;
                        case 3:
                            ll8Var.p(wk8Var4.m, wk8Var4.l);
                            return;
                        case 4:
                            ll8Var.f(wk8Var4.n);
                            return;
                        case 5:
                            ll8Var.P(wk8Var4.m());
                            return;
                        case 6:
                            ll8Var.K(wk8Var4.o);
                            return;
                        case 7:
                            ll8Var.E(wk8Var4.f);
                            return;
                        case 8:
                            ll8Var.F(wk8Var4.f);
                            return;
                        default:
                            ll8Var.z((t8f) wk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (wk8Var2.p != wk8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((y74) it.next()).a.A1();
            }
        }
    }
}
