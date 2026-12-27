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
public final class td4 implements zw8 {
    public final p16 A;
    public final short B;
    public final t35 C;
    public final ic0 D;
    public final sd4 E;
    public final sl2 F;
    public final sl2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final bda M;
    public bha N;
    public c3b O;
    public vw8 P;
    public t67 Q;
    public t67 R;
    public cx4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public w5b Z;
    public final zvd a;
    public c20 a0;
    public final wx6 b;
    public float b0;
    public final vw8 c;
    public float c0;
    public final fw2 d;
    public boolean d0;
    public final Context e;
    public g93 e0;
    public final td4 f;
    public final boolean f0;
    public final nj0[] g;
    public boolean g0;
    public final nj0[] h;
    public final int h0;
    public final bj3 i;
    public boolean i0;
    public final a1c j;
    public final el3 j0;
    public final jd4 k;
    public rme k0;
    public final de4 l;
    public final short l0;
    public final el6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final xvd o;
    public t67 o0;
    public final ArrayList p;
    public iw8 p0;
    public final boolean q;
    public int q0;
    public final wc7 r;
    public long r0;
    public final ff3 s;
    public ui2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final qf3 u;
    public final y0c v;
    public final nd4 w;
    public final od4 x;
    public final mq4 y;
    public final jve z;

    static {
        m67.a("media3.exoplayer");
    }

    public td4(dd4 dd4Var) {
        boolean z;
        int i;
        td4 td4Var;
        boolean z2;
        sd4 sd4Var;
        td4 obj = new Object();
        obj.a = new zvd();
        obj.t0 = new ArrayList();
        obj.d = new fw2();
        try {
            rmf.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "]");
            Context context = dd4Var.a;
            obj.e = context.getApplicationContext();
            j61 j61Var = dd4Var.h;
            y0c y0cVar = dd4Var.b;
            j61Var.getClass();
            obj.s = new ff3(y0cVar);
            obj.h0 = dd4Var.j;
            obj.a0 = dd4Var.k;
            obj.Y = dd4Var.l;
            obj.d0 = false;
            obj.B = dd4Var.u;
            nd4 nd4Var = new nd4(obj);
            obj.w = nd4Var;
            obj.x = new Object();
            Handler handler = new Handler(dd4Var.i);
            cs9 cs9Var = (cs9) dd4Var.c.get();
            nj0[] b = cs9Var.b(handler, nd4Var, nd4Var, nd4Var, nd4Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            obj.h = new nj0[b.length];
            int i2 = 0;
            while (true) {
                nj0[] nj0VarArr = obj.h;
                if (i2 >= nj0VarArr.length) {
                    break;
                }
                cs9Var.a(obj.g[i2]);
                nj0VarArr[i2] = null;
                i2++;
            }
            bj3 bj3Var = (bj3) dd4Var.e.get();
            obj.i = bj3Var;
            obj.r = (wc7) dd4Var.d.get();
            qf3 d = qf3.d(dd4Var.g.b);
            obj.u = d;
            obj.q = dd4Var.m;
            obj.N = dd4Var.n;
            obj.l0 = dd4Var.p;
            obj.m0 = dd4Var.q;
            obj.n0 = dd4Var.r;
            obj.M = dd4Var.o;
            Looper looper = dd4Var.i;
            obj.t = looper;
            y0c y0cVar2 = dd4Var.b;
            obj.v = y0cVar2;
            obj.f = obj;
            obj.m = new el6(new CopyOnWriteArraySet(), looper, looper.getThread(), y0cVar2, new bv3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new c3b();
            nj0[] nj0VarArr2 = obj.g;
            wx6 wx6Var = new wx6(new as9[nj0VarArr2.length], new ge4[nj0VarArr2.length], g6e.b, null);
            obj.b = wx6Var;
            obj.o = new xvd();
            uw8 uw8Var = new uw8();
            uw8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            bj3Var.getClass();
            uw8Var.a(29, true);
            vw8 b2 = uw8Var.b();
            obj.c = b2;
            uw8 uw8Var2 = new uw8();
            h61 h61Var = uw8Var2.a;
            h61Var.c(b2.a);
            h61Var.b(4);
            h61Var.b(10);
            obj.P = uw8Var2.b();
            obj.j = y0cVar2.a(looper, null);
            jd4 jd4Var = new jd4(obj, (byte) 0);
            obj.k = jd4Var;
            obj.p0 = iw8.k(wx6Var);
            obj.s.W(obj, looper);
            ex8 ex8Var = new ex8(dd4Var.B);
            de4 de4Var = new de4(obj.e, obj.g, obj.h, bj3Var, wx6Var, (qh3) dd4Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, dd4Var.s, dd4Var.t, dd4Var.C, looper, y0cVar2, jd4Var, ex8Var, obj.x, dd4Var.D);
            a1c a1cVar = de4Var.h;
            obj.l = de4Var;
            Looper looper2 = de4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            t67 t67Var = t67.M;
            obj.Q = t67Var;
            obj.R = t67Var;
            obj.o0 = t67Var;
            obj.q0 = -1;
            obj.e0 = g93.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = dd4Var.z;
                    a1c a = y0cVar2.a(de4Var.r, null);
                    i = 31;
                    fi fiVar = new fi(context2, z3, (Object) obj, ex8Var, (byte) 17);
                    td4Var = obj;
                    a.f(fiVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                td4Var = obj;
            }
            td4 td4Var2 = td4Var;
            try {
                t35 t35Var = new t35((Object) 0, looper2, looper, y0cVar2, new jd4(td4Var, (byte) 1));
                td4Var2.C = t35Var;
                t35Var.m(new g24(td4Var2, (byte) 12));
                Context context3 = dd4Var.a;
                Looper looper3 = dd4Var.i;
                nd4 nd4Var2 = td4Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = y0cVar2.a(looper2, null);
                obj2.c = new d20(obj2, y0cVar2.a(looper3, null), nd4Var2);
                td4Var2.y = obj2;
                obj2.E();
                if (dd4Var.v != Integer.MAX_VALUE && dd4Var.w != Integer.MAX_VALUE && dd4Var.x != Integer.MAX_VALUE && dd4Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jve jveVar = new jve(context, looper2, y0cVar2);
                td4Var2.z = jveVar;
                if (jveVar.a != z2) {
                    jveVar.a = z2;
                    jveVar.a(z2, jveVar.b);
                }
                td4Var2.A = new p16(context, looper2, y0cVar2);
                td4Var2.j0 = el3.c;
                td4Var2.k0 = rme.d;
                td4Var2.Z = w5b.c;
                if (i3 >= 34) {
                    sd4Var = new sd4(td4Var2, context);
                } else {
                    sd4Var = null;
                }
                td4Var2.E = sd4Var;
                td4Var2.F = new sl2((byte) 27);
                td4Var2.G = new sl2((byte) 27);
                obj = td4Var2;
                obj.D = new ic0(obj, td4Var2.w, td4Var2.v, dd4Var.v, dd4Var.w, dd4Var.x, dd4Var.y);
                a1cVar.c(38, obj.M).b();
                a1cVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = td4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(iw8 iw8Var) {
        zvd zvdVar = new zvd();
        xvd xvdVar = new xvd();
        iw8Var.a.g(iw8Var.b.a, xvdVar);
        long j = iw8Var.c;
        if (j == -9223372036854775807L) {
            return iw8Var.a.m(xvdVar.c, zvdVar, 0L).k;
        }
        return xvdVar.e + j;
    }

    public static iw8 d1(iw8 iw8Var, int i) {
        iw8 h = iw8Var.h(i);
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
        iw8 iw8Var = this.p0;
        return iw8Var.a.b(iw8Var.b.a);
    }

    @Override
    public final void A0(int i, l67 l67Var) {
        r0(t06.u(l67Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        p16 p16Var = this.A;
        jve jveVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    dld.a();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                jveVar.b(z);
                p16Var.a(s());
                return;
            }
        }
        jveVar.b(false);
        p16Var.a(false);
    }

    @Override
    public final rme B() {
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
            String str = ghe.a;
            Locale locale = Locale.US;
            String j = w50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                rmf.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            dld.b(j);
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
    public final void D0(l67 l67Var) {
        N0(t06.u(l67Var));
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
    public final c20 F() {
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
    public final e6e G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final el3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        iw8 iw8Var = this.p0;
        long j = 0;
        if (iw8Var.k.d != iw8Var.b.d) {
            return ghe.n0(iw8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = iw8Var.q;
        if (this.p0.k.c()) {
            iw8 iw8Var2 = this.p0;
            iw8Var2.a.g(iw8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        iw8 iw8Var3 = this.p0;
        awd awdVar = iw8Var3.a;
        Object obj = iw8Var3.k.a;
        xvd xvdVar = this.o;
        awdVar.g(obj, xvdVar);
        return ghe.n0(j + xvdVar.e);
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
                awd y0 = y0();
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
        long j = j() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            j = Math.min(j, duration);
        }
        l1(Math.max(j, 0L));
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
        long j = j() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            j = Math.min(j, duration);
        }
        l1(Math.max(j, 0L));
    }

    @Override
    public final void M(e6e e6eVar) {
        B1();
        bj3 bj3Var = this.i;
        bj3Var.getClass();
        e6e G0 = G0();
        if (!e6eVar.equals(bj3Var.f)) {
            bj3Var.m(e6eVar);
        }
        if (!G0.equals(e6eVar)) {
            this.m.e(19, new ux3(e6eVar, (byte) 12));
        }
    }

    @Override
    public final t67 M0() {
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
        i4h.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            iw8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        awd y0 = y0();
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
        i4h.f(z);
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
        float i = ghe.i(f, 0.0f, 1.0f);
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
        this.m.e(22, new tc(i, (byte) 2));
    }

    public final iw8 R0(iw8 iw8Var, int i, List list) {
        awd awdVar = iw8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                jd7 jd7Var = new jd7((kj0) list.get(i2), this.q);
                arrayList.add(jd7Var);
                arrayList2.add(i2 + i, new pd4(jd7Var.b, jd7Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                nx8 nx8Var = new nx8(arrayList2, this.O);
                iw8 e1 = e1(iw8Var, nx8Var, Z0(awdVar, nx8Var, Y0(iw8Var), W0(iw8Var)));
                this.l.h.d(new yd4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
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
                long j = j();
                B1();
                if (j <= this.n0) {
                    m1();
                    return;
                }
            }
            l1(0L);
            return;
        }
        B1();
    }

    public final t67 S0() {
        boolean z;
        awd y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        l67 l67Var = y0.m(l0(), this.a, 0L).b;
        r67 a = this.o0.a();
        t67 t67Var = l67Var.d;
        if (t67Var != null) {
            t06 t06Var = t67Var.L;
            byte[] bArr = t67Var.k;
            CharSequence charSequence = t67Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = t67Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = t67Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = t67Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = t67Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = t67Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = t67Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = t67Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.f(z);
                a.h = l;
            }
            ik9 ik9Var = t67Var.i;
            if (ik9Var != null) {
                a.i = ik9Var;
            }
            ik9 ik9Var2 = t67Var.j;
            if (ik9Var2 != null) {
                a.j = ik9Var2;
            }
            Uri uri = t67Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, t67Var.m);
                a.l = t67Var.l;
            }
            Integer num = t67Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = t67Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = t67Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = t67Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = t67Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = t67Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = t67Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = t67Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = t67Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = t67Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = t67Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = t67Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = t67Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = t67Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = t67Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = t67Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = t67Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = t67Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = t67Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = t67Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = t67Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = t67Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = t67Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!t06Var.isEmpty()) {
                a.K = t06.q(t06Var);
            }
        }
        return new t67(a);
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
    public final cd4 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((l67) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final ix8 V0(hx8 hx8Var) {
        int Y0 = Y0(this.p0);
        awd awdVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        de4 de4Var = this.l;
        return new ix8(de4Var, hx8Var, awdVar, Y0, de4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(iw8 iw8Var) {
        xc7 xc7Var = iw8Var.b;
        long j = iw8Var.c;
        awd awdVar = iw8Var.a;
        if (xc7Var.c()) {
            Object obj = iw8Var.b.a;
            xvd xvdVar = this.o;
            awdVar.g(obj, xvdVar);
            if (j == -9223372036854775807L) {
                return ghe.n0(awdVar.m(Y0(iw8Var), this.a, 0L).k);
            }
            return ghe.n0(j) + ghe.n0(xvdVar.e);
        }
        return ghe.n0(X0(iw8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(iw8 iw8Var) {
        long j;
        if (iw8Var.a.p()) {
            return ghe.X(this.r0);
        }
        if (iw8Var.p) {
            j = iw8Var.l();
        } else {
            j = iw8Var.s;
        }
        if (iw8Var.b.c()) {
            return j;
        }
        awd awdVar = iw8Var.a;
        Object obj = iw8Var.b.a;
        xvd xvdVar = this.o;
        awdVar.g(obj, xvdVar);
        return j + xvdVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(iw8 iw8Var) {
        if (iw8Var.a.p()) {
            return this.q0;
        }
        return iw8Var.a.g(iw8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(awd awdVar, nx8 nx8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!awdVar.p() && !nx8Var.p()) {
            Pair i3 = awdVar.i(this.a, this.o, i, ghe.X(j));
            Object obj = i3.first;
            if (nx8Var.b(obj) != -1) {
                return i3;
            }
            int S = de4.S(this.a, this.o, this.H, this.I, obj, awdVar, nx8Var);
            if (S != -1) {
                zvd zvdVar = this.a;
                nx8Var.m(S, zvdVar, 0L);
                return f1(nx8Var, S, ghe.n0(zvdVar.k));
            }
            return f1(nx8Var, -1, -9223372036854775807L);
        }
        if (awdVar.p() || !nx8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(nx8Var, i2, j2);
    }

    @Override
    public final void a(jw8 jw8Var) {
        B1();
        if (this.p0.o.equals(jw8Var)) {
            return;
        }
        iw8 g = this.p0.g(jw8Var);
        this.J++;
        this.l.h.c(4, jw8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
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
            iw8 iw8Var = this.p0;
            if (iw8Var.k.equals(iw8Var.b)) {
                return ghe.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        awd y0 = y0();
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
    public final void c(long j) {
        l1(j);
    }

    @Override
    public final boolean c0() {
        awd y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        awd y0 = y0();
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
    public final void d() {
        int i;
        B1();
        iw8 iw8Var = this.p0;
        if (iw8Var.e != 1) {
            return;
        }
        iw8 f = iw8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        iw8 d1 = d1(f, i);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void d0() {
        int e;
        awd y0 = y0();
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
        a(new jw8(f, k().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final iw8 e1(iw8 iw8Var, awd awdVar, Pair pair) {
        boolean z;
        xc7 xc7Var;
        w5e w5eVar;
        wx6 wx6Var;
        List list;
        int i;
        long j;
        if (!awdVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        awd awdVar2 = iw8Var.a;
        long W0 = W0(iw8Var);
        iw8 j2 = iw8Var.j(awdVar);
        if (awdVar.p()) {
            xc7 xc7Var2 = iw8.u;
            long X = ghe.X(this.r0);
            w5e w5eVar2 = w5e.d;
            wx6 wx6Var2 = this.b;
            vv4 vv4Var = t06.b;
            iw8 c = j2.d(xc7Var2, X, X, X, 0L, w5eVar2, wx6Var2, tq9.e).c(xc7Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = ghe.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            xc7Var = new xc7(pair.first);
        } else {
            xc7Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = ghe.X(W0);
        if (!awdVar2.p()) {
            X2 -= awdVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == awdVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = awdVar.b(j2.k.a);
                if (b != -1 && awdVar.f(b, this.o, false).c == awdVar.g(xc7Var.a, this.o).c) {
                    return j2;
                }
                awdVar.g(xc7Var.a, this.o);
                boolean c2 = xc7Var.c();
                xvd xvdVar = this.o;
                if (c2) {
                    j = xvdVar.a(xc7Var.b, xc7Var.c);
                } else {
                    j = xvdVar.d;
                }
                xc7 xc7Var3 = xc7Var;
                iw8 c3 = j2.d(xc7Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(xc7Var3);
                c3.q = j;
                return c3;
            }
            xc7 xc7Var4 = xc7Var;
            i4h.q(!xc7Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            iw8 d = j2.d(xc7Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        xc7 xc7Var5 = xc7Var;
        i4h.q(!xc7Var5.c());
        if (!equals) {
            w5eVar = w5e.d;
            wx6Var = this.b;
            vv4 vv4Var2 = t06.b;
            list = tq9.e;
        } else {
            w5eVar = j2.h;
            wx6Var = j2.i;
            list = j2.j;
        }
        iw8 c4 = j2.d(xc7Var5, longValue, longValue, longValue, 0L, w5eVar, wx6Var, list).c(xc7Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final g6e f0() {
        B1();
        return (g6e) this.p0.i.e;
    }

    public final Pair f1(awd awdVar, int i, long j) {
        if (awdVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= awdVar.o()) {
            i = awdVar.a(this.I);
            j = ghe.n0(awdVar.m(i, this.a, 0L).k);
        }
        return awdVar.i(this.a, this.o, i, ghe.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final t67 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        w5b w5bVar = this.Z;
        if (i == w5bVar.a && i2 == w5bVar.b) {
            return;
        }
        this.Z = new w5b(i, i2);
        ui2 ui2Var = this.s0;
        if (ui2Var != null) {
            ui2Var.execute(new av(this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new ho0(i, i2, (byte) 1));
        n1(2, 14, new w5b(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            iw8 iw8Var = this.p0;
            xc7 xc7Var = iw8Var.b;
            awd awdVar = iw8Var.a;
            Object obj = xc7Var.a;
            xvd xvdVar = this.o;
            awdVar.g(obj, xvdVar);
            return ghe.n0(xvdVar.a(xc7Var.b, xc7Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final g93 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        rmf.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ghe.a + "] [" + m67.b() + "]");
        B1();
        this.y.E();
        this.z.b(false);
        this.A.a(false);
        sd4 sd4Var = this.E;
        if (sd4Var != null && Build.VERSION.SDK_INT >= 34) {
            sd4Var.a();
        }
        ic0 ic0Var = this.D;
        ((a1c) ic0Var.f).h();
        ((td4) ic0Var.a).p0((r50) ic0Var.b);
        de4 de4Var = this.l;
        if (!de4Var.d0 && de4Var.r.getThread().isAlive()) {
            de4Var.d0 = true;
            fw2 fw2Var = new fw2(de4Var.I);
            de4Var.h.c(7, fw2Var).b();
            z = fw2Var.c(de4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new bv3((byte) 21));
        }
        this.m.d();
        this.j.h();
        qf3 qf3Var = this.u;
        ff3 ff3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) qf3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            bh0 bh0Var = (bh0) it.next();
            if (bh0Var.b == ff3Var) {
                bh0Var.c = true;
                copyOnWriteArrayList.remove(bh0Var);
            }
        }
        iw8 iw8Var = this.p0;
        if (iw8Var.p) {
            iw8Var = iw8Var.a();
            this.p0 = iw8Var;
        }
        iw8 d1 = d1(iw8Var, 1);
        this.p0 = d1;
        iw8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        ff3 ff3Var2 = this.s;
        a1c a1cVar = ff3Var2.n;
        a1cVar.getClass();
        a1cVar.f(new xc2(ff3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = g93.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            iw8 iw8Var2 = this.p0;
            if (iw8Var2.a.b(iw8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            iw8 iw8Var3 = this.p0;
            i4h.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", iw8Var3.b.a, iw8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(c20 c20Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, c20Var);
        el6 el6Var = this.m;
        if (!equals) {
            this.a0 = c20Var;
            n1(1, 3, c20Var);
            el6Var.c(20, new ux3(c20Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        el6Var.b();
    }

    public final iw8 i1(iw8 iw8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(iw8Var);
        long W0 = W0(iw8Var);
        awd awdVar = iw8Var.a;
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
        c3b c3bVar = this.O;
        int i4 = i2 - i;
        int[] iArr = c3bVar.b;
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
        this.O = new c3b(iArr2, new Random(c3bVar.a.nextLong()));
        nx8 nx8Var = new nx8(arrayList, this.O);
        iw8 e1 = e1(iw8Var, nx8Var, Z0(awdVar, nx8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (de4.S(this.a, this.o, this.H, this.I, iw8Var.b.a, awdVar, nx8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final long j() {
        B1();
        return ghe.n0(X0(this.p0));
    }

    @Override
    public final void j0(t67 t67Var) {
        B1();
        t67Var.getClass();
        if (t67Var.equals(this.R)) {
            return;
        }
        this.R = t67Var;
        this.m.e(15, new jd4(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        nd4 nd4Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != nd4Var) {
                rmf.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(nd4Var);
            this.V = null;
        }
    }

    @Override
    public final jw8 k() {
        B1();
        return this.p0.o;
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
            i4h.f(z2);
            awd awdVar = this.p0.a;
            if (!awdVar.p() && i >= awdVar.o()) {
                return;
            }
            ff3 ff3Var = this.s;
            if (!ff3Var.r) {
                nl Q = ff3Var.Q();
                ff3Var.r = true;
                ff3Var.V(Q, -1, new oq2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                rmf.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ae4 ae4Var = new ae4(this.p0);
                ae4Var.a(1);
                td4 td4Var = this.k.b;
                td4Var.j.f(new e34(td4Var, ae4Var, (byte) 10));
                return;
            }
            iw8 iw8Var = this.p0;
            int i2 = iw8Var.e;
            if (i2 == 3 || (i2 == 4 && !awdVar.p())) {
                iw8Var = this.p0.h(2);
            }
            int l0 = l0();
            iw8 e1 = e1(iw8Var, awdVar, f1(awdVar, i, j));
            this.l.h.c(3, new ce4(awdVar, i, ghe.X(j))).b();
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
        awd y0 = y0();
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
        awd y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        zvd zvdVar = this.a;
        if (y0.m(l0, zvdVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ghe.G(zvdVar.f) - zvdVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            uf ufVar = new uf(i, (byte) 4);
            el6 el6Var = this.m;
            el6Var.c(8, ufVar);
            x1();
            el6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        nj0[] nj0VarArr;
        nj0[] nj0VarArr2;
        for (nj0 nj0Var : this.g) {
            if (i == -1 || nj0Var.b == i) {
                ix8 V0 = V0(nj0Var);
                i4h.q(!V0.f);
                V0.c = i2;
                i4h.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (nj0 nj0Var2 : this.h) {
            if (nj0Var2 != null && (i == -1 || nj0Var2.b == i)) {
                ix8 V02 = V0(nj0Var2);
                i4h.q(!V02.f);
                V02.c = i2;
                i4h.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return ghe.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(kj0 kj0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(kj0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(xw8 xw8Var) {
        boolean z;
        B1();
        xw8Var.getClass();
        el6 el6Var = this.m;
        if (el6Var.j) {
            if (Thread.currentThread() == el6Var.b) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = el6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            dl6 dl6Var = (dl6) it.next();
            if (dl6Var.a.equals(xw8Var)) {
                cl6 cl6Var = el6Var.d;
                dl6Var.d = true;
                if (cl6Var != null && dl6Var.c) {
                    dl6Var.c = false;
                    cl6Var.g(dl6Var.a, dl6Var.b.f());
                }
                copyOnWriteArraySet.remove(dl6Var);
            }
        }
    }

    public final void p1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        boolean z2;
        int Y0 = Y0(this.p0);
        long j3 = j();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            jd7 jd7Var = new jd7((kj0) list.get(i3), this.q);
            arrayList2.add(jd7Var);
            arrayList.add(i3, new pd4(jd7Var.b, jd7Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        nx8 nx8Var = new nx8(arrayList, this.O);
        boolean p = nx8Var.p();
        int i4 = nx8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = nx8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = j3;
        } else {
            i2 = i;
            j2 = j;
        }
        iw8 e1 = e1(this.p0, nx8Var, f1(nx8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!nx8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        iw8 d1 = d1(e1, i5);
        this.l.h.c(17, new yd4(arrayList2, this.O, i2, ghe.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final vw8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(l67 l67Var) {
        N0(t06.u(l67Var));
    }

    public final void q1(bha bhaVar) {
        B1();
        if (bhaVar == null) {
            bhaVar = bha.f;
        }
        if (!this.N.equals(bhaVar)) {
            this.N = bhaVar;
            this.l.h.c(5, bhaVar).b();
        }
    }

    @Override
    public final void r(l67 l67Var, long j) {
        T(t06.u(l67Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        pwd pwdVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((pd4) arrayList.get(i3)).b.k.a((l67) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                pd4 pd4Var = (pd4) arrayList.get(i4);
                awd awdVar = pd4Var.c;
                l67 l67Var = (l67) list.get(i4 - i);
                if (awdVar instanceof pwd) {
                    pwdVar = new pwd(((pwd) awdVar).e, l67Var);
                } else {
                    pwdVar = new pwd(awdVar, l67Var);
                }
                pd4Var.c = pwdVar;
            }
            z1(this.p0.j(new nx8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        iw8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(hke.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            bv3.e("Could not find required lib-effect dependencies.", e);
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

    public final void s1(zje zjeVar) {
        B1();
        ix8 V0 = V0(this.x);
        i4h.q(!V0.f);
        V0.c = (byte) 7;
        i4h.q(!V0.f);
        V0.d = zjeVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        vv4 vv4Var = t06.b;
        this.e0 = new g93(this.p0.s, tq9.e);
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
        i4h.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            awd y0 = y0();
            this.J++;
            ghe.W(i, min, min2, arrayList);
            c3b c3bVar = this.O;
            c3bVar.getClass();
            this.O = c3bVar;
            nx8 nx8Var = new nx8(arrayList, this.O);
            iw8 iw8Var = this.p0;
            iw8 e1 = e1(iw8Var, nx8Var, Z0(y0, nx8Var, Y0(iw8Var), W0(this.p0)));
            c3b c3bVar2 = this.O;
            de4 de4Var = this.l;
            de4Var.getClass();
            de4Var.h.c(19, new zd4(i, min, min2, c3bVar2)).b();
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
        de4 de4Var = this.l;
        if (!de4Var.d0 && de4Var.r.getThread().isAlive()) {
            fw2 fw2Var = new fw2(de4Var.I);
            de4Var.h.c(30, new Pair(surface, fw2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = fw2Var.c(j);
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
            w1(new cd4(2, new ee4(3), 1003));
        }
    }

    @Override
    public final l67 u() {
        awd y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        awd y0 = y0();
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
            kd4 kd4Var = new kd4((byte) 0, z);
            el6 el6Var = this.m;
            el6Var.c(9, kd4Var);
            x1();
            el6Var.b();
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
            rmf.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        return ghe.j(ghe.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(cd4 cd4Var) {
        iw8 iw8Var = this.p0;
        iw8 c = iw8Var.c(iw8Var.b);
        c.q = c.s;
        c.r = 0L;
        iw8 d1 = d1(c, 1);
        if (cd4Var != null) {
            d1 = d1.f(cd4Var);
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
        vw8 vw8Var = this.P;
        String str = ghe.a;
        td4 td4Var = this.f;
        boolean m = td4Var.m();
        boolean c0 = td4Var.c0();
        boolean c1 = td4Var.c1();
        boolean b1 = td4Var.b1();
        boolean P0 = td4Var.P0();
        boolean u0 = td4Var.u0();
        boolean p = td4Var.y0().p();
        uw8 uw8Var = new uw8();
        uw8Var.a.c(this.c.a);
        boolean z7 = !m;
        uw8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        uw8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        uw8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        uw8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        uw8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        uw8Var.a(9, z5);
        uw8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        uw8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        uw8Var.a(12, z8);
        vw8 b = uw8Var.b();
        this.P = b;
        if (!b.equals(vw8Var)) {
            this.m.c(13, new jd4(this, (byte) 2));
        }
    }

    @Override
    public final void y(xw8 xw8Var) {
        xw8Var.getClass();
        this.m.a(xw8Var);
    }

    @Override
    public final awd y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        iw8 iw8Var = this.p0;
        int i3 = iw8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (iw8Var.l == z && i3 == i2 && iw8Var.m == i) {
            return;
        }
        this.J++;
        if (iw8Var.p) {
            iw8Var = iw8Var.a();
        }
        iw8 e = iw8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        awd y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ghe.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final iw8 iw8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        l67 l67Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        l67 l67Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        l67 l67Var3;
        Object obj4;
        long j5;
        boolean z5;
        iw8 iw8Var2 = this.p0;
        this.p0 = iw8Var;
        if (!iw8Var.a.p()) {
            if (iw8Var.a.b(iw8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            i4h.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", iw8Var.b.a, iw8Var.a.getClass().getName(), Integer.valueOf(iw8Var.a.o())), z5);
        }
        boolean equals = iw8Var2.a.equals(iw8Var.a);
        zvd zvdVar = this.a;
        xvd xvdVar = this.o;
        awd awdVar = iw8Var2.a;
        xc7 xc7Var = iw8Var2.b;
        awd awdVar2 = iw8Var.a;
        xc7 xc7Var2 = iw8Var.b;
        if (awdVar2.p() && awdVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (awdVar2.p() != awdVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!awdVar.m(awdVar.g(xc7Var.a, xvdVar).c, zvdVar, 0L).a.equals(awdVar2.m(awdVar2.g(xc7Var2.a, xvdVar).c, zvdVar, 0L).a)) {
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
                    dld.a();
                    return;
                }
            } else if (z && i2 == 0 && xc7Var.d < xc7Var2.d) {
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
            if (!iw8Var.a.p()) {
                l67Var = iw8Var.a.m(iw8Var.a.g(iw8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                l67Var = null;
            }
            this.o0 = t67.M;
        } else {
            l67Var = null;
        }
        if (booleanValue || !iw8Var2.j.equals(iw8Var.j)) {
            r67 a = this.o0.a();
            List list = iw8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                mt7 mt7Var = (mt7) list.get(i12);
                int i13 = i4;
                while (true) {
                    kt7[] kt7VarArr = mt7Var.a;
                    if (i13 < kt7VarArr.length) {
                        kt7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new t67(a);
        }
        t67 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (iw8Var2.l != iw8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (iw8Var2.e != iw8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (iw8Var2.g != iw8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new n71(iw8Var, i));
        }
        if (z) {
            xvd xvdVar2 = new xvd();
            if (!iw8Var2.a.p()) {
                Object obj5 = iw8Var2.b.a;
                iw8Var2.a.g(obj5, xvdVar2);
                int i14 = xvdVar2.c;
                int b = iw8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = iw8Var2.a.m(i14, this.a, 0L).a;
                l67Var2 = this.a.b;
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
                l67Var2 = null;
                obj2 = null;
            }
            xc7 xc7Var3 = iw8Var2.b;
            if (i2 == 0) {
                boolean c = xc7Var3.c();
                xc7 xc7Var4 = iw8Var2.b;
                if (c) {
                    j4 = xvdVar2.a(xc7Var4.b, xc7Var4.c);
                    a1 = a1(iw8Var2);
                } else if (xc7Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = xvdVar2.e;
                    j3 = xvdVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (xc7Var3.c()) {
                j4 = iw8Var2.s;
                a1 = a1(iw8Var2);
            } else {
                j2 = xvdVar2.e;
                j3 = iw8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = ghe.n0(j4);
            long n02 = ghe.n0(a1);
            xc7 xc7Var5 = iw8Var2.b;
            yw8 yw8Var = new yw8(obj, i10, l67Var2, obj2, i11, n0, n02, xc7Var5.b, xc7Var5.c);
            zvd zvdVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                iw8 iw8Var3 = this.p0;
                Object obj6 = iw8Var3.b.a;
                iw8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, zvdVar2, 0L).a;
                l67Var3 = zvdVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                l67Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = ghe.n0(j);
            if (this.p0.b.c()) {
                j5 = ghe.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            xc7 xc7Var6 = this.p0.b;
            this.m.c(11, new ld4(i2, yw8Var, new yw8(obj3, l0, l67Var3, obj4, i15, n03, j5, xc7Var6.b, xc7Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qi(l67Var, intValue, (byte) 8));
        }
        if (iw8Var2.f != iw8Var.f) {
            this.m.c(10, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
            if (iw8Var.f != null) {
                this.m.c(10, new bl6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        iw8 iw8Var4 = iw8Var;
                        xw8 xw8Var = (xw8) obj8;
                        switch (b2) {
                            case 0:
                                xw8Var.e(iw8Var4.g);
                                xw8Var.p(iw8Var4.g);
                                return;
                            case 1:
                                xw8Var.I(iw8Var4.e, iw8Var4.l);
                                return;
                            case 2:
                                xw8Var.u(iw8Var4.e);
                                return;
                            case 3:
                                xw8Var.q(iw8Var4.m, iw8Var4.l);
                                return;
                            case 4:
                                xw8Var.c(iw8Var4.n);
                                return;
                            case 5:
                                xw8Var.P(iw8Var4.m());
                                return;
                            case 6:
                                xw8Var.K(iw8Var4.o);
                                return;
                            case 7:
                                xw8Var.F(iw8Var4.f);
                                return;
                            case 8:
                                xw8Var.G(iw8Var4.f);
                                return;
                            default:
                                xw8Var.A((g6e) iw8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        wx6 wx6Var = iw8Var2.i;
        wx6 wx6Var2 = iw8Var.i;
        if (wx6Var != wx6Var2) {
            bj3 bj3Var = this.i;
            bj3Var.getClass();
            bj3Var.c = (t35) wx6Var2.f;
            this.m.c(2, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ux3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || iw8Var2.m != iw8Var.m) {
            this.m.c(5, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (iw8Var2.n != iw8Var.n) {
            this.m.c(6, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (iw8Var2.m() != iw8Var.m()) {
            this.m.c(7, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!iw8Var2.o.equals(iw8Var.o)) {
            this.m.c(12, new bl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    iw8 iw8Var4 = iw8Var;
                    xw8 xw8Var = (xw8) obj8;
                    switch (b2) {
                        case 0:
                            xw8Var.e(iw8Var4.g);
                            xw8Var.p(iw8Var4.g);
                            return;
                        case 1:
                            xw8Var.I(iw8Var4.e, iw8Var4.l);
                            return;
                        case 2:
                            xw8Var.u(iw8Var4.e);
                            return;
                        case 3:
                            xw8Var.q(iw8Var4.m, iw8Var4.l);
                            return;
                        case 4:
                            xw8Var.c(iw8Var4.n);
                            return;
                        case 5:
                            xw8Var.P(iw8Var4.m());
                            return;
                        case 6:
                            xw8Var.K(iw8Var4.o);
                            return;
                        case 7:
                            xw8Var.F(iw8Var4.f);
                            return;
                        case 8:
                            xw8Var.G(iw8Var4.f);
                            return;
                        default:
                            xw8Var.A((g6e) iw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (iw8Var2.p != iw8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((nd4) it.next()).a.A1();
            }
        }
    }
}
