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
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
public final class t84 implements qm8 {
    public final lt5 A;
    public final short B;
    public final sx4 C;
    public final oa0 D;
    public final s84 E;
    public final y17 F;
    public final y17 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final w1a M;
    public t5a N;
    public mra O;
    public mm8 P;
    public vx6 Q;
    public vx6 R;
    public mr4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public tta Z;
    public final mzb a;
    public o00 a0;
    public final p9c b;
    public float b0;
    public final mm8 c;
    public float c0;
    public final kt2 d;
    public boolean d0;
    public final Context e;
    public m63 e0;
    public final t84 f;
    public final boolean f0;
    public final th0[] g;
    public boolean g0;
    public final th0[] h;
    public final int h0;
    public final lf3 i;
    public boolean i0;
    public final gob j;
    public final vg3 j0;
    public final k84 k;
    public ync k0;
    public final d94 l;
    public final short l0;
    public final nc6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final kzb o;
    public vx6 o0;
    public final ArrayList p;
    public am8 p0;
    public final boolean q;
    public int q0;
    public final c47 r;
    public long r0;
    public final dc3 s;
    public fg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final kc3 u;
    public final eob v;
    public final o84 w;
    public final p84 x;
    public final bl4 y;
    public final jwc z;

    static {
        ox6.a("media3.exoplayer");
    }

    public t84(g84 g84Var) {
        boolean z;
        int i;
        byte b;
        t84 t84Var;
        boolean z2;
        s84 s84Var;
        t84 obj = new Object();
        obj.a = new mzb();
        obj.t0 = new ArrayList();
        obj.d = new kt2();
        try {
            qnd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + wjc.a + "]");
            Context context = g84Var.a;
            eob eobVar = g84Var.b;
            obj.e = context.getApplicationContext();
            g84Var.h.getClass();
            obj.s = new dc3(eobVar);
            obj.h0 = g84Var.j;
            obj.a0 = g84Var.k;
            obj.Y = g84Var.l;
            obj.d0 = false;
            obj.B = g84Var.u;
            o84 o84Var = new o84(obj);
            obj.w = o84Var;
            obj.x = new Object();
            th0[] d = ((ne3) g84Var.c.get()).d(new Handler(g84Var.i), o84Var, o84Var, o84Var, o84Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
            obj.h = new th0[d.length];
            int i2 = 0;
            while (true) {
                th0[] th0VarArr = obj.h;
                if (i2 >= th0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                th0VarArr[i2] = null;
                i2++;
            }
            lf3 lf3Var = (lf3) g84Var.e.get();
            obj.i = lf3Var;
            obj.r = (c47) g84Var.d.get();
            kc3 d2 = kc3.d(g84Var.g.b);
            obj.u = d2;
            obj.q = g84Var.m;
            obj.N = g84Var.n;
            obj.l0 = g84Var.p;
            obj.m0 = g84Var.q;
            obj.n0 = g84Var.r;
            obj.M = g84Var.o;
            Looper looper = g84Var.i;
            obj.t = looper;
            obj.v = eobVar;
            obj.f = obj;
            obj.m = new nc6(new CopyOnWriteArraySet(), looper, looper.getThread(), eobVar, new zt3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new mra();
            th0[] th0VarArr2 = obj.g;
            p9c p9cVar = new p9c(new fh9[th0VarArr2.length], new f94[th0VarArr2.length], r9c.b, null);
            obj.b = p9cVar;
            obj.o = new kzb();
            lm8 lm8Var = new lm8();
            lm8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            lf3Var.getClass();
            lm8Var.a(29, true);
            mm8 b3 = lm8Var.b();
            obj.c = b3;
            lm8 lm8Var2 = new lm8();
            m41 m41Var = lm8Var2.a;
            m41Var.c(b3.a);
            m41Var.b(4);
            m41Var.b(10);
            obj.P = lm8Var2.b();
            obj.j = eobVar.a(looper, null);
            k84 k84Var = new k84(obj, (byte) 0);
            obj.k = k84Var;
            obj.p0 = am8.k(p9cVar);
            obj.s.W(obj, looper);
            vm8 vm8Var = new vm8(g84Var.B);
            d94 d94Var = new d94(obj.e, obj.g, obj.h, lf3Var, p9cVar, (de3) g84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, g84Var.s, g84Var.t, g84Var.C, looper, eobVar, k84Var, vm8Var, obj.x, g84Var.D);
            gob gobVar = d94Var.h;
            obj.l = d94Var;
            Looper looper2 = d94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            vx6 vx6Var = vx6.M;
            obj.Q = vx6Var;
            obj.R = vx6Var;
            obj.o0 = vx6Var;
            obj.q0 = -1;
            obj.e0 = m63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = g84Var.z;
                    gob a = eobVar.a(d94Var.r, null);
                    i = i3;
                    b = 1;
                    tg tgVar = new tg(context2, z3, (Object) obj, vm8Var, (byte) 17);
                    t84Var = obj;
                    a.e(tgVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                t84Var = obj;
            }
            t84 t84Var2 = t84Var;
            try {
                sx4 sx4Var = new sx4((Object) 0, looper2, looper, eobVar, new k84(t84Var, b));
                t84Var2.C = sx4Var;
                sx4Var.m(new zx3(t84Var2, (byte) 10));
                Context context3 = g84Var.a;
                Looper looper3 = g84Var.i;
                o84 o84Var2 = t84Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = eobVar.a(looper2, null);
                obj2.c = new p00(obj2, eobVar.a(looper3, null), o84Var2);
                t84Var2.y = obj2;
                obj2.G();
                if (g84Var.v != Integer.MAX_VALUE && g84Var.w != Integer.MAX_VALUE && g84Var.x != Integer.MAX_VALUE && g84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                jwc jwcVar = new jwc(context, looper2, eobVar);
                t84Var2.z = jwcVar;
                if (jwcVar.a != z2) {
                    jwcVar.a = z2;
                    jwcVar.b(z2, jwcVar.b);
                }
                t84Var2.A = new lt5(context, looper2, eobVar);
                t84Var2.j0 = vg3.c;
                t84Var2.k0 = ync.d;
                t84Var2.Z = tta.c;
                if (i >= 34) {
                    s84Var = new s84(t84Var2, context);
                } else {
                    s84Var = null;
                }
                t84Var2.E = s84Var;
                t84Var2.F = new y17((byte) 25);
                t84Var2.G = new y17((byte) 25);
                obj = t84Var2;
                obj.D = new oa0(obj, t84Var2.w, t84Var2.v, g84Var.v, g84Var.w, g84Var.x, g84Var.y);
                gobVar.c(38, obj.M).b();
                o00 o00Var = obj.a0;
                gobVar.getClass();
                fob d3 = gob.d();
                d3.a = gobVar.a.obtainMessage(31, 0, 0, o00Var);
                d3.b();
                obj.m1(b, 3, obj.a0);
                obj.m1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.m1(2, 5, 0);
                obj.m1(b, 9, Boolean.valueOf(obj.d0));
                obj.m1(6, 8, obj.x);
                obj.m1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = t84Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(am8 am8Var) {
        mzb mzbVar = new mzb();
        kzb kzbVar = new kzb();
        am8Var.a.g(am8Var.b.a, kzbVar);
        long j = am8Var.c;
        if (j == -9223372036854775807L) {
            return am8Var.a.m(kzbVar.c, mzbVar, 0L).k;
        }
        return kzbVar.e + j;
    }

    public static am8 c1(am8 am8Var, int i) {
        am8 h = am8Var.h(i);
        if (i != 1 && i != 4) {
            return h;
        }
        return h.b(false);
    }

    @Override
    public final int A() {
        y1();
        if (this.p0.a.p()) {
            int i = this.q0;
            if (i == -1) {
                return 0;
            }
            return i;
        }
        am8 am8Var = this.p0;
        return am8Var.a.b(am8Var.b.a);
    }

    @Override
    public final void A0(int i, nx6 nx6Var) {
        r0(rs5.u(nx6Var), i, i + 1);
    }

    @Override
    public final ync B() {
        y1();
        return this.k0;
    }

    @Override
    public final Looper B0() {
        return this.t;
    }

    @Override
    public final void C() {
        l1();
    }

    @Override
    public final void C0() {
        y1();
        if (this.b0 != 0.0f) {
            R(0.0f);
        }
    }

    @Override
    public final float D() {
        y1();
        return this.b0;
    }

    @Override
    public final void D0(nx6 nx6Var) {
        N0(rs5.u(nx6Var));
    }

    @Override
    public final void E() {
        j1(l0(), -9223372036854775807L, false);
    }

    @Override
    public final void E0() {
        y1();
    }

    @Override
    public final o00 F() {
        y1();
        return this.a0;
    }

    @Override
    public final boolean F0() {
        y1();
        return this.I;
    }

    @Override
    public final void G(int i, boolean z) {
        y1();
    }

    @Override
    public final o9c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final vg3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        am8 am8Var = this.p0;
        long j = 0;
        if (am8Var.k.d != am8Var.b.d) {
            return wjc.i0(am8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = am8Var.q;
        if (this.p0.k.c()) {
            am8 am8Var2 = this.p0;
            am8Var2.a.g(am8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        am8 am8Var3 = this.p0;
        nzb nzbVar = am8Var3.a;
        Object obj = am8Var3.k.a;
        kzb kzbVar = this.o;
        nzbVar.g(obj, kzbVar);
        return wjc.i0(j + kzbVar.e);
    }

    @Override
    public final void I() {
        y1();
    }

    @Override
    public final void I0(int i) {
        y1();
    }

    @Override
    public final void J(int i, int i2) {
        y1();
    }

    @Override
    public final void J0() {
        int e;
        if (!y0().p() && !m()) {
            if (a1()) {
                nzb y0 = y0();
                if (y0.p()) {
                    e = -1;
                } else {
                    int l0 = l0();
                    y1();
                    int i = this.H;
                    if (i == 1) {
                        i = 0;
                    }
                    y1();
                    e = y0.e(l0, i, this.I);
                }
                if (e == -1) {
                    y1();
                    return;
                } else if (e == l0()) {
                    j1(l0(), -9223372036854775807L, true);
                    return;
                } else {
                    j1(e, -9223372036854775807L, false);
                    return;
                }
            } else if (P0() && u0()) {
                j1(l0(), -9223372036854775807L, false);
                return;
            } else {
                y1();
                return;
            }
        }
        y1();
    }

    @Override
    public final void K(int i) {
        y1();
    }

    @Override
    public final void K0() {
        y1();
        long k = k() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        k1(Math.max(k, 0L));
    }

    @Override
    public final int L() {
        y1();
        if (m()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override
    public final void L0() {
        y1();
        long k = k() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            k = Math.min(k, duration);
        }
        k1(Math.max(k, 0L));
    }

    @Override
    public final void M(o9c o9cVar) {
        y1();
        lf3 lf3Var = this.i;
        lf3Var.getClass();
        o9c G0 = G0();
        if (!o9cVar.equals(lf3Var.f)) {
            lf3Var.m(o9cVar);
        }
        if (!G0.equals(o9cVar)) {
            this.m.e(19, new kw3(o9cVar, (byte) 10));
        }
    }

    @Override
    public final vx6 M0() {
        y1();
        return this.Q;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final void N0(List list) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(-1, -9223372036854775807L, T0, true);
    }

    @Override
    public final void O(int i) {
        P(i, i + 1);
    }

    @Override
    public final long O0() {
        y1();
        return this.l0;
    }

    @Override
    public final void P(int i, int i2) {
        boolean z;
        y1();
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            am8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        nzb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).a()) {
            return true;
        }
        return false;
    }

    @Override
    public final void Q(SurfaceHolder surfaceHolder) {
        y1();
        if (surfaceHolder == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.W = true;
        this.V = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = surfaceHolder.getSurface();
        if (surface != null && surface.isValid()) {
            q1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            f1(surfaceFrame.width(), surfaceFrame.height());
            return;
        }
        q1(null);
        f1(0, 0);
    }

    public final void Q0(int i, List list) {
        boolean z;
        boolean z2;
        y1();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        int min = Math.min(i, this.p.size());
        if (this.p0.a.p()) {
            if (this.q0 == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            y1();
            o1(-1, -9223372036854775807L, list, z2);
            return;
        }
        w1(R0(this.p0, min, list), 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void R(float f) {
        y1();
        float h = wjc.h(f, 0.0f, 1.0f);
        float f2 = this.b0;
        if (f2 == h) {
            return;
        }
        if (h != 0.0f) {
            f2 = h;
        }
        this.c0 = f2;
        this.b0 = h;
        this.l.h.c(32, Float.valueOf(h)).b();
        this.m.e(22, new j84(h, (byte) 0));
    }

    public final am8 R0(am8 am8Var, int i, List list) {
        nzb nzbVar = am8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                p47 p47Var = new p47((qh0) list.get(i2), this.q);
                arrayList.add(p47Var);
                arrayList2.add(i2 + i, new q84(p47Var.b, p47Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                en8 en8Var = new en8(arrayList2, this.O);
                am8 d1 = d1(am8Var, en8Var, Y0(nzbVar, en8Var, X0(am8Var), V0(am8Var)));
                mra mraVar = this.O;
                gob gobVar = this.l.h;
                y84 y84Var = new y84(arrayList, mraVar, -1, -9223372036854775807L);
                gobVar.getClass();
                fob d = gob.d();
                d.a = gobVar.a.obtainMessage(18, i, 0, y84Var);
                d.b();
                return d1;
            }
        }
    }

    @Override
    public final void S() {
        if (!y0().p() && !m()) {
            boolean b1 = b1();
            if (P0() && !c0()) {
                if (b1) {
                    l1();
                    return;
                } else {
                    y1();
                    return;
                }
            }
            if (b1) {
                long k = k();
                y1();
                if (k <= this.n0) {
                    l1();
                    return;
                }
            }
            k1(0L);
            return;
        }
        y1();
    }

    public final vx6 S0() {
        boolean z;
        nzb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        nx6 nx6Var = y0.m(l0(), this.a, 0L).b;
        tx6 a = this.o0.a();
        vx6 vx6Var = nx6Var.d;
        if (vx6Var != null) {
            rs5 rs5Var = vx6Var.L;
            byte[] bArr = vx6Var.k;
            CharSequence charSequence = vx6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = vx6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = vx6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = vx6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = vx6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = vx6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = vx6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = vx6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.f(z);
                a.h = l;
            }
            l99 l99Var = vx6Var.i;
            if (l99Var != null) {
                a.i = l99Var;
            }
            l99 l99Var2 = vx6Var.j;
            if (l99Var2 != null) {
                a.j = l99Var2;
            }
            Uri uri = vx6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, vx6Var.m);
                a.l = vx6Var.l;
            }
            Integer num = vx6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = vx6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = vx6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = vx6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = vx6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = vx6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = vx6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = vx6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = vx6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = vx6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = vx6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = vx6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = vx6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = vx6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = vx6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = vx6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = vx6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = vx6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = vx6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = vx6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = vx6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = vx6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = vx6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!rs5Var.isEmpty()) {
                a.K = rs5.q(rs5Var);
            }
        }
        return new vx6(a);
    }

    @Override
    public final void T(List list, int i, long j) {
        y1();
        ArrayList T0 = T0(list);
        y1();
        o1(i, j, T0, false);
    }

    public final ArrayList T0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((nx6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final f84 U() {
        y1();
        return this.p0.f;
    }

    public final zm8 U0(ym8 ym8Var) {
        int X0 = X0(this.p0);
        nzb nzbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        d94 d94Var = this.l;
        return new zm8(d94Var, ym8Var, nzbVar, X0, d94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(am8 am8Var) {
        d47 d47Var = am8Var.b;
        long j = am8Var.c;
        nzb nzbVar = am8Var.a;
        if (d47Var.c()) {
            Object obj = am8Var.b.a;
            kzb kzbVar = this.o;
            nzbVar.g(obj, kzbVar);
            if (j == -9223372036854775807L) {
                return wjc.i0(nzbVar.m(X0(am8Var), this.a, 0L).k);
            }
            return wjc.i0(j) + wjc.i0(kzbVar.e);
        }
        return wjc.i0(W0(am8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(am8 am8Var) {
        long j;
        if (am8Var.a.p()) {
            return wjc.T(this.r0);
        }
        if (am8Var.p) {
            j = am8Var.l();
        } else {
            j = am8Var.s;
        }
        if (am8Var.b.c()) {
            return j;
        }
        nzb nzbVar = am8Var.a;
        Object obj = am8Var.b.a;
        kzb kzbVar = this.o;
        nzbVar.g(obj, kzbVar);
        return j + kzbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(am8 am8Var) {
        if (am8Var.a.p()) {
            return this.q0;
        }
        return am8Var.a.g(am8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(nzb nzbVar, en8 en8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!nzbVar.p() && !en8Var.p()) {
            Pair i3 = nzbVar.i(this.a, this.o, i, wjc.T(j));
            Object obj = i3.first;
            if (en8Var.b(obj) != -1) {
                return i3;
            }
            int T = d94.T(this.a, this.o, this.H, this.I, obj, nzbVar, en8Var);
            if (T != -1) {
                mzb mzbVar = this.a;
                en8Var.m(T, mzbVar, 0L);
                return e1(en8Var, T, wjc.i0(mzbVar.k));
            }
            return e1(en8Var, -1, -9223372036854775807L);
        }
        if (nzbVar.p() || !en8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(en8Var, i2, j2);
    }

    @Override
    public final void Z(int i, List list) {
        y1();
        Q0(i, T0(list));
    }

    @Override
    public final void a() {
        int i;
        y1();
        am8 am8Var = this.p0;
        if (am8Var.e != 1) {
            return;
        }
        am8 f = am8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        am8 c1 = c1(f, i);
        this.J++;
        this.l.h.a(29).b();
        w1(c1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void a0() {
        y1();
        if (this.b0 == 0.0f) {
            float f = this.c0;
            if (f != 0.0f) {
                R(f);
            }
        }
    }

    public final boolean a1() {
        int e;
        nzb y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void b() {
        V(false);
    }

    @Override
    public final long b0() {
        y1();
        if (m()) {
            am8 am8Var = this.p0;
            if (am8Var.k.equals(am8Var.b)) {
                return wjc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        nzb y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(bm8 bm8Var) {
        y1();
        if (this.p0.o.equals(bm8Var)) {
            return;
        }
        am8 g = this.p0.g(bm8Var);
        this.J++;
        this.l.h.c(4, bm8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        nzb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j) {
        k1(j);
    }

    @Override
    public final void d0() {
        int e;
        nzb y0 = y0();
        if (y0.p()) {
            e = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            e = y0.e(l0, i, this.I);
        }
        if (e == -1) {
            y1();
        } else if (e == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(e, -9223372036854775807L, false);
        }
    }

    public final am8 d1(am8 am8Var, nzb nzbVar, Pair pair) {
        boolean z;
        d47 d47Var;
        g9c g9cVar;
        p9c p9cVar;
        List list;
        int i;
        long j;
        if (!nzbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        q4f.f(z);
        nzb nzbVar2 = am8Var.a;
        long V0 = V0(am8Var);
        am8 j2 = am8Var.j(nzbVar);
        if (nzbVar.p()) {
            d47 d47Var2 = am8.u;
            long T = wjc.T(this.r0);
            g9c g9cVar2 = g9c.d;
            p9c p9cVar2 = this.b;
            ps5 ps5Var = rs5.b;
            am8 c = j2.d(d47Var2, T, T, T, 0L, g9cVar2, p9cVar2, yf9.e).c(d47Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = wjc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            d47Var = new d47(pair.first);
        } else {
            d47Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = wjc.T(V0);
        if (!nzbVar2.p()) {
            T2 -= nzbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == nzbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = nzbVar.b(j2.k.a);
                if (b != -1 && nzbVar.f(b, this.o, false).c == nzbVar.g(d47Var.a, this.o).c) {
                    return j2;
                }
                nzbVar.g(d47Var.a, this.o);
                boolean c2 = d47Var.c();
                kzb kzbVar = this.o;
                if (c2) {
                    j = kzbVar.a(d47Var.b, d47Var.c);
                } else {
                    j = kzbVar.d;
                }
                d47 d47Var3 = d47Var;
                am8 c3 = j2.d(d47Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(d47Var3);
                c3.q = j;
                return c3;
            }
            d47 d47Var4 = d47Var;
            q4f.p(!d47Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            am8 d = j2.d(d47Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        d47 d47Var5 = d47Var;
        q4f.p(!d47Var5.c());
        if (!equals) {
            g9cVar = g9c.d;
            p9cVar = this.b;
            ps5 ps5Var2 = rs5.b;
            list = yf9.e;
        } else {
            g9cVar = j2.h;
            p9cVar = j2.i;
            list = j2.j;
        }
        am8 c4 = j2.d(d47Var5, longValue, longValue, longValue, 0L, g9cVar, p9cVar, list).c(d47Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        c(new bm8(f, i().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(nzb nzbVar, int i, long j) {
        if (nzbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= nzbVar.o()) {
            i = nzbVar.a(this.I);
            j = wjc.i0(nzbVar.m(i, this.a, 0L).k);
        }
        return nzbVar.i(this.a, this.o, i, wjc.T(j));
    }

    @Override
    public final boolean f() {
        y1();
        return this.p0.g;
    }

    @Override
    public final r9c f0() {
        y1();
        return (r9c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        tta ttaVar = this.Z;
        if (i == ttaVar.a && i2 == ttaVar.b) {
            return;
        }
        this.Z = new tta(i, i2);
        fg2 fg2Var = this.s0;
        if (fg2Var != null) {
            fg2Var.execute(new ot(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new km0(i, i2, (byte) 1));
        m1(2, 14, new tta(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final vx6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        qnd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wjc.a + "] [" + ox6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.d(false);
        s84 s84Var = this.E;
        if (s84Var != null && Build.VERSION.SDK_INT >= 34) {
            s84Var.a();
        }
        oa0 oa0Var = this.D;
        ((gob) oa0Var.f).f();
        ((t84) oa0Var.a).p0((z30) oa0Var.b);
        d94 d94Var = this.l;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.a0 = true;
            kt2 kt2Var = new kt2(d94Var.F);
            d94Var.h.c(7, kt2Var).b();
            z = kt2Var.c(d94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new zt3((byte) 17));
        }
        this.m.d();
        this.j.f();
        kc3 kc3Var = this.u;
        dc3 dc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) kc3Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            hf0 hf0Var = (hf0) it.next();
            if (hf0Var.b == dc3Var) {
                hf0Var.c = true;
                copyOnWriteArrayList.remove(hf0Var);
            }
        }
        am8 am8Var = this.p0;
        if (am8Var.p) {
            am8Var = am8Var.a();
            this.p0 = am8Var;
        }
        am8 c1 = c1(am8Var, 1);
        this.p0 = c1;
        am8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        dc3 dc3Var2 = this.s;
        gob gobVar = dc3Var2.n;
        gobVar.getClass();
        gobVar.e(new be2(dc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = m63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            am8 am8Var2 = this.p0;
            if (am8Var2.a.b(am8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            am8 am8Var3 = this.p0;
            q4f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", am8Var3.b.a, am8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            am8 am8Var = this.p0;
            d47 d47Var = am8Var.b;
            nzb nzbVar = am8Var.a;
            Object obj = d47Var.a;
            kzb kzbVar = this.o;
            nzbVar.g(obj, kzbVar);
            return wjc.i0(kzbVar.a(d47Var.b, d47Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final m63 h0() {
        y1();
        return this.e0;
    }

    public final am8 h1(am8 am8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(am8Var);
        long V0 = V0(am8Var);
        nzb nzbVar = am8Var.a;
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
        mra mraVar = this.O;
        int i4 = i2 - i;
        int[] iArr = mraVar.b;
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
        this.O = new mra(iArr2, new Random(mraVar.a.nextLong()));
        en8 en8Var = new en8(arrayList, this.O);
        am8 d1 = d1(am8Var, en8Var, Y0(nzbVar, en8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (d94.T(this.a, this.o, this.H, this.I, am8Var.b.a, nzbVar, en8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        mra mraVar2 = this.O;
        gob gobVar = this.l.h;
        gobVar.getClass();
        fob d = gob.d();
        d.a = gobVar.a.obtainMessage(20, i, i2, mraVar2);
        d.b();
        return d1;
    }

    @Override
    public final bm8 i() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void i0(o00 o00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, o00Var);
        nc6 nc6Var = this.m;
        if (!equals) {
            this.a0 = o00Var;
            m1(1, 3, o00Var);
            nc6Var.c(20, new kw3(o00Var, (byte) 9));
        }
        o00 o00Var2 = this.a0;
        gob gobVar = this.l.h;
        gobVar.getClass();
        fob d = gob.d();
        d.a = gobVar.a.obtainMessage(31, z ? 1 : 0, 0, o00Var2);
        d.b();
        nc6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        o84 o84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != o84Var) {
                qnd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(o84Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(vx6 vx6Var) {
        y1();
        vx6Var.getClass();
        if (vx6Var.equals(this.R)) {
            return;
        }
        this.R = vx6Var;
        this.m.e(15, new k84(this, (byte) 3));
    }

    public final void j1(int i, long j, boolean z) {
        boolean z2;
        y1();
        if (i != -1) {
            if (i >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            q4f.f(z2);
            nzb nzbVar = this.p0.a;
            if (!nzbVar.p() && i >= nzbVar.o()) {
                return;
            }
            dc3 dc3Var = this.s;
            if (!dc3Var.r) {
                ck Q = dc3Var.Q();
                dc3Var.r = true;
                dc3Var.V(Q, -1, new dv2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                qnd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                a94 a94Var = new a94(this.p0);
                a94Var.a(1);
                t84 t84Var = this.k.b;
                t84Var.j.e(new d24(t84Var, a94Var, (byte) 8));
                return;
            }
            am8 am8Var = this.p0;
            int i2 = am8Var.e;
            if (i2 == 3 || (i2 == 4 && !nzbVar.p())) {
                am8Var = this.p0.h(2);
            }
            int l0 = l0();
            am8 d1 = d1(am8Var, nzbVar, e1(nzbVar, i, j));
            this.l.h.c(3, new c94(nzbVar, i, wjc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return wjc.i0(W0(this.p0));
    }

    @Override
    public final int k0() {
        y1();
        if (m()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(long j) {
        j1(l0(), j, false);
    }

    @Override
    public final int l() {
        y1();
        return 0;
    }

    @Override
    public final int l0() {
        y1();
        int X0 = X0(this.p0);
        if (X0 == -1) {
            return 0;
        }
        return X0;
    }

    public final void l1() {
        int k;
        nzb y0 = y0();
        if (y0.p()) {
            k = -1;
        } else {
            int l0 = l0();
            y1();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            y1();
            k = y0.k(l0, i, this.I);
        }
        if (k == -1) {
            y1();
        } else if (k == l0()) {
            j1(l0(), -9223372036854775807L, true);
        } else {
            j1(k, -9223372036854775807L, false);
        }
    }

    @Override
    public final boolean m() {
        y1();
        return this.p0.b.c();
    }

    @Override
    public final boolean m0(int i) {
        y1();
        return this.P.a(i);
    }

    public final void m1(int i, int i2, Object obj) {
        th0[] th0VarArr;
        th0[] th0VarArr2;
        for (th0 th0Var : this.g) {
            if (i == -1 || th0Var.b == i) {
                zm8 U0 = U0(th0Var);
                q4f.p(!U0.f);
                U0.c = i2;
                q4f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (th0 th0Var2 : this.h) {
            if (th0Var2 != null && (i == -1 || th0Var2.b == i)) {
                zm8 U02 = U0(th0Var2);
                q4f.p(!U02.f);
                U02.c = i2;
                q4f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        nzb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        mzb mzbVar = this.a;
        if (y0.m(l0, mzbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (wjc.E(mzbVar.f) - mzbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            ge geVar = new ge(i, (byte) 3);
            nc6 nc6Var = this.m;
            nc6Var.c(8, geVar);
            u1();
            nc6Var.b();
        }
    }

    public final void n1(qh0 qh0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(qh0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return wjc.i0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        y1();
    }

    public final void o1(int i, long j, List list, boolean z) {
        int i2;
        long j2;
        boolean z2;
        int X0 = X0(this.p0);
        long k = k();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            p47 p47Var = new p47((qh0) list.get(i3), this.q);
            arrayList2.add(p47Var);
            arrayList.add(i3, new q84(p47Var.b, p47Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        en8 en8Var = new en8(arrayList, this.O);
        boolean p = en8Var.p();
        int i4 = en8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = en8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        am8 d1 = d1(this.p0, en8Var, e1(en8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!en8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        am8 c1 = c1(d1, i5);
        this.l.h.c(17, new y84(arrayList2, this.O, i2, wjc.T(j2))).b();
        if (!this.p0.b.a.equals(c1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        w1(c1, 0, z2, 4, W0(c1), -1, false);
    }

    @Override
    public final void p(int i, long j) {
        j1(i, j, false);
    }

    @Override
    public final void p0(om8 om8Var) {
        boolean z;
        y1();
        om8Var.getClass();
        nc6 nc6Var = this.m;
        if (nc6Var.i) {
            if (Thread.currentThread() == nc6Var.a) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = nc6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            mc6 mc6Var = (mc6) it.next();
            if (mc6Var.a.equals(om8Var)) {
                lc6 lc6Var = nc6Var.c;
                mc6Var.d = true;
                if (lc6Var != null && mc6Var.c) {
                    mc6Var.c = false;
                    lc6Var.e(mc6Var.a, mc6Var.b.f());
                }
                copyOnWriteArraySet.remove(mc6Var);
            }
        }
    }

    public final void p1(t5a t5aVar) {
        y1();
        if (t5aVar == null) {
            t5aVar = t5a.f;
        }
        if (!this.N.equals(t5aVar)) {
            this.N = t5aVar;
            this.l.h.c(5, t5aVar).b();
        }
    }

    @Override
    public final mm8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(nx6 nx6Var) {
        N0(rs5.u(nx6Var));
    }

    public final void q1(Surface surface) {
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
        d94 d94Var = this.l;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            kt2 kt2Var = new kt2(d94Var.F);
            d94Var.h.c(30, new Pair(surface, kt2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = kt2Var.c(j);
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
            t1(new f84(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(nx6 nx6Var, long j) {
        T(rs5.u(nx6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        yzb yzbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((q84) arrayList.get(i3)).b.k.a((nx6) list.get(i3 - i))) {
                }
            }
            this.J++;
            gob gobVar = this.l.h;
            gobVar.getClass();
            fob d = gob.d();
            d.a = gobVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                q84 q84Var = (q84) arrayList.get(i4);
                nzb nzbVar = q84Var.c;
                nx6 nx6Var = (nx6) list.get(i4 - i);
                if (nzbVar instanceof yzb) {
                    yzbVar = new yzb(((yzb) nzbVar).e, nx6Var);
                } else {
                    yzbVar = new yzb(nzbVar, nx6Var);
                }
                q84Var.c = yzbVar;
            }
            w1(this.p0.j(new en8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
            return;
        }
        ArrayList T0 = T0(list);
        if (this.p0.a.p()) {
            if (this.q0 != -1) {
                z2 = false;
            }
            y1();
            o1(-1, -9223372036854775807L, T0, z2);
            return;
        }
        am8 h1 = h1(R0(this.p0, min, T0), i, min);
        w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
    }

    public final void r1(Surface surface) {
        int i;
        y1();
        i1();
        q1(surface);
        if (surface == null) {
            i = 0;
        } else {
            i = -1;
        }
        f1(i, i);
    }

    @Override
    public final boolean s() {
        y1();
        return this.p0.l;
    }

    @Override
    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        y1();
        if (textureView == null) {
            y1();
            i1();
            q1(null);
            f1(0, 0);
            return;
        }
        i1();
        this.X = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            qnd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.w);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            q1(null);
            f1(0, 0);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        q1(surface);
        this.U = surface;
        f1(textureView.getWidth(), textureView.getHeight());
    }

    @Override
    public final void stop() {
        y1();
        t1(null);
        ps5 ps5Var = rs5.b;
        this.e0 = new m63(this.p0.s, yf9.e);
    }

    @Override
    public final void t() {
        P(0, Integer.MAX_VALUE);
    }

    @Override
    public final void t0(int i, int i2, int i3) {
        boolean z;
        y1();
        if (i >= 0 && i <= i2 && i3 >= 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            nzb y0 = y0();
            this.J++;
            wjc.S(i, min, min2, arrayList);
            mra mraVar = this.O;
            mraVar.getClass();
            this.O = mraVar;
            en8 en8Var = new en8(arrayList, this.O);
            am8 am8Var = this.p0;
            am8 d1 = d1(am8Var, en8Var, Y0(y0, en8Var, X0(am8Var), V0(this.p0)));
            mra mraVar2 = this.O;
            d94 d94Var = this.l;
            d94Var.getClass();
            d94Var.h.c(19, new z84(i, min, min2, mraVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(f84 f84Var) {
        am8 am8Var = this.p0;
        am8 c = am8Var.c(am8Var.b);
        c.q = c.s;
        c.r = 0L;
        am8 c1 = c1(c, 1);
        if (f84Var != null) {
            c1 = c1.f(f84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final nx6 u() {
        nzb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        nzb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).h) {
            return true;
        }
        return false;
    }

    public final void u1() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        mm8 mm8Var = this.P;
        String str = wjc.a;
        t84 t84Var = this.f;
        boolean m = t84Var.m();
        boolean c0 = t84Var.c0();
        boolean b1 = t84Var.b1();
        boolean a1 = t84Var.a1();
        boolean P0 = t84Var.P0();
        boolean u0 = t84Var.u0();
        boolean p = t84Var.y0().p();
        lm8 lm8Var = new lm8();
        lm8Var.a.c(this.c.a);
        boolean z7 = !m;
        lm8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        lm8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        lm8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        lm8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        lm8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        lm8Var.a(9, z5);
        lm8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        lm8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        lm8Var.a(12, z8);
        mm8 b = lm8Var.b();
        this.P = b;
        if (!b.equals(mm8Var)) {
            this.m.c(13, new k84(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            l84 l84Var = new l84((byte) 0, z);
            nc6 nc6Var = this.m;
            nc6Var.c(9, l84Var);
            u1();
            nc6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        am8 am8Var = this.p0;
        int i3 = am8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (am8Var.l == z && i3 == i2 && am8Var.m == i) {
            return;
        }
        this.J++;
        if (am8Var.p) {
            am8Var = am8Var.a();
        }
        am8 e = am8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        w1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final int w() {
        long j;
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
        String str = wjc.a;
        long d = g1f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return wjc.i(kye.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final am8 am8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        nx6 nx6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        nx6 nx6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        nx6 nx6Var3;
        Object obj4;
        long j5;
        boolean z5;
        am8 am8Var2 = this.p0;
        this.p0 = am8Var;
        if (!am8Var.a.p()) {
            if (am8Var.a.b(am8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            q4f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", am8Var.b.a, am8Var.a.getClass().getName(), Integer.valueOf(am8Var.a.o())), z5);
        }
        boolean equals = am8Var2.a.equals(am8Var.a);
        mzb mzbVar = this.a;
        kzb kzbVar = this.o;
        nzb nzbVar = am8Var2.a;
        d47 d47Var = am8Var2.b;
        nzb nzbVar2 = am8Var.a;
        d47 d47Var2 = am8Var.b;
        if (nzbVar2.p() && nzbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (nzbVar2.p() != nzbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!nzbVar.m(nzbVar.g(d47Var.a, kzbVar).c, mzbVar, 0L).a.equals(nzbVar2.m(nzbVar2.g(d47Var2.a, kzbVar).c, mzbVar, 0L).a)) {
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
                    xob.b();
                    return;
                }
            } else if (z && i2 == 0 && d47Var.d < d47Var2.d) {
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
            if (!am8Var.a.p()) {
                nx6Var = am8Var.a.m(am8Var.a.g(am8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                nx6Var = null;
            }
            this.o0 = vx6.M;
        } else {
            nx6Var = null;
        }
        if (booleanValue || !am8Var2.j.equals(am8Var.j)) {
            tx6 a = this.o0.a();
            List list = am8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                lk7 lk7Var = (lk7) list.get(i12);
                int i13 = i4;
                while (true) {
                    jk7[] jk7VarArr = lk7Var.a;
                    if (i13 < jk7VarArr.length) {
                        jk7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new vx6(a);
        }
        vx6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (am8Var2.l != am8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (am8Var2.e != am8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (am8Var2.g != am8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new s51(am8Var, i));
        }
        if (z) {
            kzb kzbVar2 = new kzb();
            if (!am8Var2.a.p()) {
                Object obj5 = am8Var2.b.a;
                am8Var2.a.g(obj5, kzbVar2);
                int i14 = kzbVar2.c;
                int b = am8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = am8Var2.a.m(i14, this.a, 0L).a;
                nx6Var2 = this.a.b;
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
                nx6Var2 = null;
                obj2 = null;
            }
            d47 d47Var3 = am8Var2.b;
            if (i2 == 0) {
                boolean c = d47Var3.c();
                d47 d47Var4 = am8Var2.b;
                if (c) {
                    j4 = kzbVar2.a(d47Var4.b, d47Var4.c);
                    Z0 = Z0(am8Var2);
                } else if (d47Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = kzbVar2.e;
                    j3 = kzbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (d47Var3.c()) {
                j4 = am8Var2.s;
                Z0 = Z0(am8Var2);
            } else {
                j2 = kzbVar2.e;
                j3 = am8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = wjc.i0(j4);
            long i02 = wjc.i0(Z0);
            d47 d47Var5 = am8Var2.b;
            pm8 pm8Var = new pm8(obj, i10, nx6Var2, obj2, i11, i0, i02, d47Var5.b, d47Var5.c);
            mzb mzbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                am8 am8Var3 = this.p0;
                Object obj6 = am8Var3.b.a;
                am8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, mzbVar2, 0L).a;
                nx6Var3 = mzbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                nx6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = wjc.i0(j);
            if (this.p0.b.c()) {
                j5 = wjc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            d47 d47Var6 = this.p0.b;
            this.m.c(11, new m84(i2, pm8Var, new pm8(obj3, l0, nx6Var3, obj4, i15, i03, j5, d47Var6.b, d47Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new eh(nx6Var, intValue, (byte) 8));
        }
        if (am8Var2.f != am8Var.f) {
            this.m.c(10, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
            if (am8Var.f != null) {
                this.m.c(10, new kc6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        am8 am8Var4 = am8Var;
                        om8 om8Var = (om8) obj8;
                        switch (b2) {
                            case 0:
                                om8Var.f(am8Var4.g);
                                om8Var.o(am8Var4.g);
                                return;
                            case 1:
                                om8Var.H(am8Var4.e, am8Var4.l);
                                return;
                            case 2:
                                om8Var.t(am8Var4.e);
                                return;
                            case 3:
                                om8Var.p(am8Var4.m, am8Var4.l);
                                return;
                            case 4:
                                om8Var.c(am8Var4.n);
                                return;
                            case 5:
                                om8Var.P(am8Var4.m());
                                return;
                            case 6:
                                om8Var.J(am8Var4.o);
                                return;
                            case 7:
                                om8Var.E(am8Var4.f);
                                return;
                            case 8:
                                om8Var.F(am8Var4.f);
                                return;
                            default:
                                om8Var.z((r9c) am8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        p9c p9cVar = am8Var2.i;
        p9c p9cVar2 = am8Var.i;
        if (p9cVar != p9cVar2) {
            lf3 lf3Var = this.i;
            lf3Var.getClass();
            lf3Var.c = (sx4) p9cVar2.f;
            this.m.c(2, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new kw3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || am8Var2.m != am8Var.m) {
            this.m.c(5, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (am8Var2.n != am8Var.n) {
            this.m.c(6, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (am8Var2.m() != am8Var.m()) {
            this.m.c(7, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!am8Var2.o.equals(am8Var.o)) {
            this.m.c(12, new kc6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    am8 am8Var4 = am8Var;
                    om8 om8Var = (om8) obj8;
                    switch (b2) {
                        case 0:
                            om8Var.f(am8Var4.g);
                            om8Var.o(am8Var4.g);
                            return;
                        case 1:
                            om8Var.H(am8Var4.e, am8Var4.l);
                            return;
                        case 2:
                            om8Var.t(am8Var4.e);
                            return;
                        case 3:
                            om8Var.p(am8Var4.m, am8Var4.l);
                            return;
                        case 4:
                            om8Var.c(am8Var4.n);
                            return;
                        case 5:
                            om8Var.P(am8Var4.m());
                            return;
                        case 6:
                            om8Var.J(am8Var4.o);
                            return;
                        case 7:
                            om8Var.E(am8Var4.f);
                            return;
                        case 8:
                            om8Var.F(am8Var4.f);
                            return;
                        default:
                            om8Var.z((r9c) am8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (am8Var2.p != am8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((o84) it.next()).a.x1();
            }
        }
    }

    @Override
    public final long x() {
        y1();
        return this.n0;
    }

    @Override
    public final int x0() {
        y1();
        return this.H;
    }

    public final void x1() {
        int h = h();
        lt5 lt5Var = this.A;
        jwc jwcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    xob.b();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                jwcVar.c(z);
                lt5Var.d(s());
                return;
            }
        }
        jwcVar.c(false);
        lt5Var.d(false);
    }

    @Override
    public final void y(om8 om8Var) {
        om8Var.getClass();
        this.m.a(om8Var);
    }

    @Override
    public final nzb y0() {
        y1();
        return this.p0.a;
    }

    public final void y1() {
        IllegalStateException illegalStateException;
        this.d.b();
        Thread currentThread = Thread.currentThread();
        Looper looper = this.t;
        if (currentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = wjc.a;
            Locale locale = Locale.US;
            String j = a10.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                qnd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            xob.c(j);
        }
    }

    @Override
    public final long z() {
        nzb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return wjc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
