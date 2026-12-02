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
public final class t84 implements jl8 {
    public final dt5 A;
    public final short B;
    public final jx4 C;
    public final na0 D;
    public final s84 E;
    public final n17 F;
    public final n17 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final p0a M;
    public l4a N;
    public gqa O;
    public fl8 P;
    public kx6 Q;
    public kx6 R;
    public dr4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public hsa Z;
    public final wxb a;
    public n00 a0;
    public final b8c b;
    public float b0;
    public final fl8 c;
    public float c0;
    public final jt2 d;
    public boolean d0;
    public final Context e;
    public m63 e0;
    public final t84 f;
    public final boolean f0;
    public final sh0[] g;
    public boolean g0;
    public final sh0[] h;
    public final int h0;
    public final lf3 i;
    public boolean i0;
    public final tmb j;
    public final vg3 j0;
    public final k84 k;
    public imc k0;
    public final d94 l;
    public final short l0;
    public final cc6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final uxb o;
    public kx6 o0;
    public final ArrayList p;
    public tk8 p0;
    public final boolean q;
    public int q0;
    public final r37 r;
    public long r0;
    public final dc3 s;
    public fg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final kc3 u;
    public final rmb v;
    public final o84 w;
    public final p84 x;
    public final qk4 y;
    public final uuc z;

    static {
        dx6.a("media3.exoplayer");
    }

    public t84(g84 g84Var) {
        boolean z;
        int i;
        byte b;
        t84 t84Var;
        boolean z2;
        s84 s84Var;
        t84 obj = new Object();
        obj.a = new wxb();
        obj.t0 = new ArrayList();
        obj.d = new jt2();
        try {
            bmd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "]");
            Context context = g84Var.a;
            rmb rmbVar = g84Var.b;
            obj.e = context.getApplicationContext();
            g84Var.h.getClass();
            obj.s = new dc3(rmbVar);
            obj.h0 = g84Var.j;
            obj.a0 = g84Var.k;
            obj.Y = g84Var.l;
            obj.d0 = false;
            obj.B = g84Var.u;
            o84 o84Var = new o84(obj);
            obj.w = o84Var;
            obj.x = new Object();
            sh0[] d = ((ne3) g84Var.c.get()).d(new Handler(g84Var.i), o84Var, o84Var, o84Var, o84Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            obj.h = new sh0[d.length];
            int i2 = 0;
            while (true) {
                sh0[] sh0VarArr = obj.h;
                if (i2 >= sh0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                sh0VarArr[i2] = null;
                i2++;
            }
            lf3 lf3Var = (lf3) g84Var.e.get();
            obj.i = lf3Var;
            obj.r = (r37) g84Var.d.get();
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
            obj.v = rmbVar;
            obj.f = obj;
            obj.m = new cc6(new CopyOnWriteArraySet(), looper, looper.getThread(), rmbVar, new xt3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new gqa();
            sh0[] sh0VarArr2 = obj.g;
            b8c b8cVar = new b8c(new ag9[sh0VarArr2.length], new f94[sh0VarArr2.length], d8c.b, null);
            obj.b = b8cVar;
            obj.o = new uxb();
            el8 el8Var = new el8();
            el8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            lf3Var.getClass();
            el8Var.a(29, true);
            fl8 b3 = el8Var.b();
            obj.c = b3;
            el8 el8Var2 = new el8();
            l41 l41Var = el8Var2.a;
            l41Var.c(b3.a);
            l41Var.b(4);
            l41Var.b(10);
            obj.P = el8Var2.b();
            obj.j = rmbVar.a(looper, null);
            k84 k84Var = new k84(obj, (byte) 0);
            obj.k = k84Var;
            obj.p0 = tk8.k(b8cVar);
            obj.s.W(obj, looper);
            ol8 ol8Var = new ol8(g84Var.B);
            d94 d94Var = new d94(obj.e, obj.g, obj.h, lf3Var, b8cVar, (de3) g84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, g84Var.s, g84Var.t, g84Var.C, looper, rmbVar, k84Var, ol8Var, obj.x, g84Var.D);
            tmb tmbVar = d94Var.h;
            obj.l = d94Var;
            Looper looper2 = d94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            kx6 kx6Var = kx6.M;
            obj.Q = kx6Var;
            obj.R = kx6Var;
            obj.o0 = kx6Var;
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
                    tmb a = rmbVar.a(d94Var.r, null);
                    i = i3;
                    b = 1;
                    sg sgVar = new sg(context2, z3, (Object) obj, ol8Var, (byte) 17);
                    t84Var = obj;
                    a.e(sgVar);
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
                jx4 jx4Var = new jx4((Object) 0, looper2, looper, rmbVar, new k84(t84Var, b));
                t84Var2.C = jx4Var;
                jx4Var.m(new xx3(t84Var2, (byte) 10));
                Context context3 = g84Var.a;
                Looper looper3 = g84Var.i;
                o84 o84Var2 = t84Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = rmbVar.a(looper2, null);
                obj2.c = new o00(obj2, rmbVar.a(looper3, null), o84Var2);
                t84Var2.y = obj2;
                obj2.G();
                if (g84Var.v != Integer.MAX_VALUE && g84Var.w != Integer.MAX_VALUE && g84Var.x != Integer.MAX_VALUE && g84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                uuc uucVar = new uuc(context, looper2, rmbVar);
                t84Var2.z = uucVar;
                if (uucVar.a != z2) {
                    uucVar.a = z2;
                    uucVar.b(z2, uucVar.b);
                }
                t84Var2.A = new dt5(context, looper2, rmbVar);
                t84Var2.j0 = vg3.c;
                t84Var2.k0 = imc.d;
                t84Var2.Z = hsa.c;
                if (i >= 34) {
                    s84Var = new s84(t84Var2, context);
                } else {
                    s84Var = null;
                }
                t84Var2.E = s84Var;
                t84Var2.F = new n17((byte) 25);
                t84Var2.G = new n17((byte) 25);
                obj = t84Var2;
                obj.D = new na0(obj, t84Var2.w, t84Var2.v, g84Var.v, g84Var.w, g84Var.x, g84Var.y);
                tmbVar.c(38, obj.M).b();
                n00 n00Var = obj.a0;
                tmbVar.getClass();
                smb d3 = tmb.d();
                d3.a = tmbVar.a.obtainMessage(31, 0, 0, n00Var);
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

    public static long Z0(tk8 tk8Var) {
        wxb wxbVar = new wxb();
        uxb uxbVar = new uxb();
        tk8Var.a.g(tk8Var.b.a, uxbVar);
        long j = tk8Var.c;
        if (j == -9223372036854775807L) {
            return tk8Var.a.m(uxbVar.c, wxbVar, 0L).k;
        }
        return uxbVar.e + j;
    }

    public static tk8 c1(tk8 tk8Var, int i) {
        tk8 h = tk8Var.h(i);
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
        tk8 tk8Var = this.p0;
        return tk8Var.a.b(tk8Var.b.a);
    }

    @Override
    public final void A0(int i, cx6 cx6Var) {
        r0(js5.u(cx6Var), i, i + 1);
    }

    @Override
    public final imc B() {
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
    public final void D0(cx6 cx6Var) {
        N0(js5.u(cx6Var));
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
    public final n00 F() {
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
    public final a8c G0() {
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
        tk8 tk8Var = this.p0;
        long j = 0;
        if (tk8Var.k.d != tk8Var.b.d) {
            return hic.i0(tk8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = tk8Var.q;
        if (this.p0.k.c()) {
            tk8 tk8Var2 = this.p0;
            tk8Var2.a.g(tk8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        tk8 tk8Var3 = this.p0;
        xxb xxbVar = tk8Var3.a;
        Object obj = tk8Var3.k.a;
        uxb uxbVar = this.o;
        xxbVar.g(obj, uxbVar);
        return hic.i0(j + uxbVar.e);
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
                xxb y0 = y0();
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
    public final void M(a8c a8cVar) {
        y1();
        lf3 lf3Var = this.i;
        lf3Var.getClass();
        a8c G0 = G0();
        if (!a8cVar.equals(lf3Var.f)) {
            lf3Var.m(a8cVar);
        }
        if (!G0.equals(a8cVar)) {
            this.m.e(19, new iw3(a8cVar, (byte) 10));
        }
    }

    @Override
    public final kx6 M0() {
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
        w2f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            tk8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        xxb y0 = y0();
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
        w2f.f(z);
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
        float h = hic.h(f, 0.0f, 1.0f);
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

    public final tk8 R0(tk8 tk8Var, int i, List list) {
        xxb xxbVar = tk8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                e47 e47Var = new e47((ph0) list.get(i2), this.q);
                arrayList.add(e47Var);
                arrayList2.add(i2 + i, new q84(e47Var.b, e47Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                xl8 xl8Var = new xl8(arrayList2, this.O);
                tk8 d1 = d1(tk8Var, xl8Var, Y0(xxbVar, xl8Var, X0(tk8Var), V0(tk8Var)));
                gqa gqaVar = this.O;
                tmb tmbVar = this.l.h;
                y84 y84Var = new y84(arrayList, gqaVar, -1, -9223372036854775807L);
                tmbVar.getClass();
                smb d = tmb.d();
                d.a = tmbVar.a.obtainMessage(18, i, 0, y84Var);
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

    public final kx6 S0() {
        boolean z;
        xxb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        cx6 cx6Var = y0.m(l0(), this.a, 0L).b;
        ix6 a = this.o0.a();
        kx6 kx6Var = cx6Var.d;
        if (kx6Var != null) {
            js5 js5Var = kx6Var.L;
            byte[] bArr = kx6Var.k;
            CharSequence charSequence = kx6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = kx6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = kx6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = kx6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = kx6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = kx6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = kx6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = kx6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.f(z);
                a.h = l;
            }
            c89 c89Var = kx6Var.i;
            if (c89Var != null) {
                a.i = c89Var;
            }
            c89 c89Var2 = kx6Var.j;
            if (c89Var2 != null) {
                a.j = c89Var2;
            }
            Uri uri = kx6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, kx6Var.m);
                a.l = kx6Var.l;
            }
            Integer num = kx6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = kx6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = kx6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = kx6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = kx6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = kx6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = kx6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = kx6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = kx6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = kx6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = kx6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = kx6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = kx6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = kx6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = kx6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = kx6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = kx6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = kx6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = kx6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = kx6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = kx6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = kx6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = kx6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!js5Var.isEmpty()) {
                a.K = js5.q(js5Var);
            }
        }
        return new kx6(a);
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
            arrayList.add(this.r.d((cx6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final f84 U() {
        y1();
        return this.p0.f;
    }

    public final sl8 U0(rl8 rl8Var) {
        int X0 = X0(this.p0);
        xxb xxbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        d94 d94Var = this.l;
        return new sl8(d94Var, rl8Var, xxbVar, X0, d94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(tk8 tk8Var) {
        s37 s37Var = tk8Var.b;
        long j = tk8Var.c;
        xxb xxbVar = tk8Var.a;
        if (s37Var.c()) {
            Object obj = tk8Var.b.a;
            uxb uxbVar = this.o;
            xxbVar.g(obj, uxbVar);
            if (j == -9223372036854775807L) {
                return hic.i0(xxbVar.m(X0(tk8Var), this.a, 0L).k);
            }
            return hic.i0(j) + hic.i0(uxbVar.e);
        }
        return hic.i0(W0(tk8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(tk8 tk8Var) {
        long j;
        if (tk8Var.a.p()) {
            return hic.T(this.r0);
        }
        if (tk8Var.p) {
            j = tk8Var.l();
        } else {
            j = tk8Var.s;
        }
        if (tk8Var.b.c()) {
            return j;
        }
        xxb xxbVar = tk8Var.a;
        Object obj = tk8Var.b.a;
        uxb uxbVar = this.o;
        xxbVar.g(obj, uxbVar);
        return j + uxbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(tk8 tk8Var) {
        if (tk8Var.a.p()) {
            return this.q0;
        }
        return tk8Var.a.g(tk8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(xxb xxbVar, xl8 xl8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!xxbVar.p() && !xl8Var.p()) {
            Pair i3 = xxbVar.i(this.a, this.o, i, hic.T(j));
            Object obj = i3.first;
            if (xl8Var.b(obj) != -1) {
                return i3;
            }
            int T = d94.T(this.a, this.o, this.H, this.I, obj, xxbVar, xl8Var);
            if (T != -1) {
                wxb wxbVar = this.a;
                xl8Var.m(T, wxbVar, 0L);
                return e1(xl8Var, T, hic.i0(wxbVar.k));
            }
            return e1(xl8Var, -1, -9223372036854775807L);
        }
        if (xxbVar.p() || !xl8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(xl8Var, i2, j2);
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
        tk8 tk8Var = this.p0;
        if (tk8Var.e != 1) {
            return;
        }
        tk8 f = tk8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        tk8 c1 = c1(f, i);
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
        xxb y0 = y0();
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
            tk8 tk8Var = this.p0;
            if (tk8Var.k.equals(tk8Var.b)) {
                return hic.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        xxb y0 = y0();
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
    public final void c(uk8 uk8Var) {
        y1();
        if (this.p0.o.equals(uk8Var)) {
            return;
        }
        tk8 g = this.p0.g(uk8Var);
        this.J++;
        this.l.h.c(4, uk8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        xxb y0 = y0();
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
        xxb y0 = y0();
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

    public final tk8 d1(tk8 tk8Var, xxb xxbVar, Pair pair) {
        boolean z;
        s37 s37Var;
        s7c s7cVar;
        b8c b8cVar;
        List list;
        int i;
        long j;
        if (!xxbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        w2f.f(z);
        xxb xxbVar2 = tk8Var.a;
        long V0 = V0(tk8Var);
        tk8 j2 = tk8Var.j(xxbVar);
        if (xxbVar.p()) {
            s37 s37Var2 = tk8.u;
            long T = hic.T(this.r0);
            s7c s7cVar2 = s7c.d;
            b8c b8cVar2 = this.b;
            hs5 hs5Var = js5.b;
            tk8 c = j2.d(s37Var2, T, T, T, 0L, s7cVar2, b8cVar2, te9.e).c(s37Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = hic.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            s37Var = new s37(pair.first);
        } else {
            s37Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = hic.T(V0);
        if (!xxbVar2.p()) {
            T2 -= xxbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == xxbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = xxbVar.b(j2.k.a);
                if (b != -1 && xxbVar.f(b, this.o, false).c == xxbVar.g(s37Var.a, this.o).c) {
                    return j2;
                }
                xxbVar.g(s37Var.a, this.o);
                boolean c2 = s37Var.c();
                uxb uxbVar = this.o;
                if (c2) {
                    j = uxbVar.a(s37Var.b, s37Var.c);
                } else {
                    j = uxbVar.d;
                }
                s37 s37Var3 = s37Var;
                tk8 c3 = j2.d(s37Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(s37Var3);
                c3.q = j;
                return c3;
            }
            s37 s37Var4 = s37Var;
            w2f.p(!s37Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            tk8 d = j2.d(s37Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        s37 s37Var5 = s37Var;
        w2f.p(!s37Var5.c());
        if (!equals) {
            s7cVar = s7c.d;
            b8cVar = this.b;
            hs5 hs5Var2 = js5.b;
            list = te9.e;
        } else {
            s7cVar = j2.h;
            b8cVar = j2.i;
            list = j2.j;
        }
        tk8 c4 = j2.d(s37Var5, longValue, longValue, longValue, 0L, s7cVar, b8cVar, list).c(s37Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        c(new uk8(f, i().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(xxb xxbVar, int i, long j) {
        if (xxbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= xxbVar.o()) {
            i = xxbVar.a(this.I);
            j = hic.i0(xxbVar.m(i, this.a, 0L).k);
        }
        return xxbVar.i(this.a, this.o, i, hic.T(j));
    }

    @Override
    public final boolean f() {
        y1();
        return this.p0.g;
    }

    @Override
    public final d8c f0() {
        y1();
        return (d8c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        hsa hsaVar = this.Z;
        if (i == hsaVar.a && i2 == hsaVar.b) {
            return;
        }
        this.Z = new hsa(i, i2);
        fg2 fg2Var = this.s0;
        if (fg2Var != null) {
            fg2Var.execute(new nt(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new jm0(i, i2, (byte) 1));
        m1(2, 14, new hsa(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final kx6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        bmd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + hic.a + "] [" + dx6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.e(false);
        s84 s84Var = this.E;
        if (s84Var != null && Build.VERSION.SDK_INT >= 34) {
            s84Var.a();
        }
        na0 na0Var = this.D;
        ((tmb) na0Var.f).f();
        ((t84) na0Var.a).p0((y30) na0Var.b);
        d94 d94Var = this.l;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.a0 = true;
            jt2 jt2Var = new jt2(d94Var.F);
            d94Var.h.c(7, jt2Var).b();
            z = jt2Var.c(d94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new xt3((byte) 17));
        }
        this.m.d();
        this.j.f();
        kc3 kc3Var = this.u;
        dc3 dc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) kc3Var.c.a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            gf0 gf0Var = (gf0) it.next();
            if (gf0Var.b == dc3Var) {
                gf0Var.c = true;
                copyOnWriteArrayList.remove(gf0Var);
            }
        }
        tk8 tk8Var = this.p0;
        if (tk8Var.p) {
            tk8Var = tk8Var.a();
            this.p0 = tk8Var;
        }
        tk8 c1 = c1(tk8Var, 1);
        this.p0 = c1;
        tk8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        dc3 dc3Var2 = this.s;
        tmb tmbVar = dc3Var2.n;
        tmbVar.getClass();
        tmbVar.e(new be2(dc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = m63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            tk8 tk8Var2 = this.p0;
            if (tk8Var2.a.b(tk8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            tk8 tk8Var3 = this.p0;
            w2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", tk8Var3.b.a, tk8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            tk8 tk8Var = this.p0;
            s37 s37Var = tk8Var.b;
            xxb xxbVar = tk8Var.a;
            Object obj = s37Var.a;
            uxb uxbVar = this.o;
            xxbVar.g(obj, uxbVar);
            return hic.i0(uxbVar.a(s37Var.b, s37Var.c));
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

    public final tk8 h1(tk8 tk8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(tk8Var);
        long V0 = V0(tk8Var);
        xxb xxbVar = tk8Var.a;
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
        gqa gqaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = gqaVar.b;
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
        this.O = new gqa(iArr2, new Random(gqaVar.a.nextLong()));
        xl8 xl8Var = new xl8(arrayList, this.O);
        tk8 d1 = d1(tk8Var, xl8Var, Y0(xxbVar, xl8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (d94.T(this.a, this.o, this.H, this.I, tk8Var.b.a, xxbVar, xl8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        gqa gqaVar2 = this.O;
        tmb tmbVar = this.l.h;
        tmbVar.getClass();
        smb d = tmb.d();
        d.a = tmbVar.a.obtainMessage(20, i, i2, gqaVar2);
        d.b();
        return d1;
    }

    @Override
    public final uk8 i() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void i0(n00 n00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, n00Var);
        cc6 cc6Var = this.m;
        if (!equals) {
            this.a0 = n00Var;
            m1(1, 3, n00Var);
            cc6Var.c(20, new iw3(n00Var, (byte) 9));
        }
        n00 n00Var2 = this.a0;
        tmb tmbVar = this.l.h;
        tmbVar.getClass();
        smb d = tmb.d();
        d.a = tmbVar.a.obtainMessage(31, z ? 1 : 0, 0, n00Var2);
        d.b();
        cc6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        o84 o84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != o84Var) {
                bmd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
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
    public final void j0(kx6 kx6Var) {
        y1();
        kx6Var.getClass();
        if (kx6Var.equals(this.R)) {
            return;
        }
        this.R = kx6Var;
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
            w2f.f(z2);
            xxb xxbVar = this.p0.a;
            if (!xxbVar.p() && i >= xxbVar.o()) {
                return;
            }
            dc3 dc3Var = this.s;
            if (!dc3Var.r) {
                bk Q = dc3Var.Q();
                dc3Var.r = true;
                dc3Var.V(Q, -1, new dv2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                bmd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                a94 a94Var = new a94(this.p0);
                a94Var.a(1);
                t84 t84Var = this.k.b;
                t84Var.j.e(new c24(t84Var, a94Var, (byte) 8));
                return;
            }
            tk8 tk8Var = this.p0;
            int i2 = tk8Var.e;
            if (i2 == 3 || (i2 == 4 && !xxbVar.p())) {
                tk8Var = this.p0.h(2);
            }
            int l0 = l0();
            tk8 d1 = d1(tk8Var, xxbVar, e1(xxbVar, i, j));
            this.l.h.c(3, new c94(xxbVar, i, hic.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return hic.i0(W0(this.p0));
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
        xxb y0 = y0();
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
        sh0[] sh0VarArr;
        sh0[] sh0VarArr2;
        for (sh0 sh0Var : this.g) {
            if (i == -1 || sh0Var.b == i) {
                sl8 U0 = U0(sh0Var);
                w2f.p(!U0.f);
                U0.c = i2;
                w2f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (sh0 sh0Var2 : this.h) {
            if (sh0Var2 != null && (i == -1 || sh0Var2.b == i)) {
                sl8 U02 = U0(sh0Var2);
                w2f.p(!U02.f);
                U02.c = i2;
                w2f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        xxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        wxb wxbVar = this.a;
        if (y0.m(l0, wxbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (hic.E(wxbVar.f) - wxbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            fe feVar = new fe(i, (byte) 3);
            cc6 cc6Var = this.m;
            cc6Var.c(8, feVar);
            u1();
            cc6Var.b();
        }
    }

    public final void n1(ph0 ph0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(ph0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return hic.i0(this.p0.r);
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
            e47 e47Var = new e47((ph0) list.get(i3), this.q);
            arrayList2.add(e47Var);
            arrayList.add(i3, new q84(e47Var.b, e47Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        xl8 xl8Var = new xl8(arrayList, this.O);
        boolean p = xl8Var.p();
        int i4 = xl8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = xl8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        tk8 d1 = d1(this.p0, xl8Var, e1(xl8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!xl8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        tk8 c1 = c1(d1, i5);
        this.l.h.c(17, new y84(arrayList2, this.O, i2, hic.T(j2))).b();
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
    public final void p0(hl8 hl8Var) {
        boolean z;
        y1();
        hl8Var.getClass();
        cc6 cc6Var = this.m;
        if (cc6Var.i) {
            if (Thread.currentThread() == cc6Var.a) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = cc6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            bc6 bc6Var = (bc6) it.next();
            if (bc6Var.a.equals(hl8Var)) {
                ac6 ac6Var = cc6Var.c;
                bc6Var.d = true;
                if (ac6Var != null && bc6Var.c) {
                    bc6Var.c = false;
                    ac6Var.b(bc6Var.a, bc6Var.b.f());
                }
                copyOnWriteArraySet.remove(bc6Var);
            }
        }
    }

    public final void p1(l4a l4aVar) {
        y1();
        if (l4aVar == null) {
            l4aVar = l4a.f;
        }
        if (!this.N.equals(l4aVar)) {
            this.N = l4aVar;
            this.l.h.c(5, l4aVar).b();
        }
    }

    @Override
    public final fl8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(cx6 cx6Var) {
        N0(js5.u(cx6Var));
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
            jt2 jt2Var = new jt2(d94Var.F);
            d94Var.h.c(30, new Pair(surface, jt2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = jt2Var.c(j);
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
    public final void r(cx6 cx6Var, long j) {
        T(js5.u(cx6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        jyb jybVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((q84) arrayList.get(i3)).b.k.a((cx6) list.get(i3 - i))) {
                }
            }
            this.J++;
            tmb tmbVar = this.l.h;
            tmbVar.getClass();
            smb d = tmb.d();
            d.a = tmbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                q84 q84Var = (q84) arrayList.get(i4);
                xxb xxbVar = q84Var.c;
                cx6 cx6Var = (cx6) list.get(i4 - i);
                if (xxbVar instanceof jyb) {
                    jybVar = new jyb(((jyb) xxbVar).e, cx6Var);
                } else {
                    jybVar = new jyb(xxbVar, cx6Var);
                }
                q84Var.c = jybVar;
            }
            w1(this.p0.j(new xl8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        tk8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            bmd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        hs5 hs5Var = js5.b;
        this.e0 = new m63(this.p0.s, te9.e);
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
        w2f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            xxb y0 = y0();
            this.J++;
            hic.S(i, min, min2, arrayList);
            gqa gqaVar = this.O;
            gqaVar.getClass();
            this.O = gqaVar;
            xl8 xl8Var = new xl8(arrayList, this.O);
            tk8 tk8Var = this.p0;
            tk8 d1 = d1(tk8Var, xl8Var, Y0(y0, xl8Var, X0(tk8Var), V0(this.p0)));
            gqa gqaVar2 = this.O;
            d94 d94Var = this.l;
            d94Var.getClass();
            d94Var.h.c(19, new z84(i, min, min2, gqaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(f84 f84Var) {
        tk8 tk8Var = this.p0;
        tk8 c = tk8Var.c(tk8Var.b);
        c.q = c.s;
        c.r = 0L;
        tk8 c1 = c1(c, 1);
        if (f84Var != null) {
            c1 = c1.f(f84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final cx6 u() {
        xxb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        xxb y0 = y0();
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
        fl8 fl8Var = this.P;
        String str = hic.a;
        t84 t84Var = this.f;
        boolean m = t84Var.m();
        boolean c0 = t84Var.c0();
        boolean b1 = t84Var.b1();
        boolean a1 = t84Var.a1();
        boolean P0 = t84Var.P0();
        boolean u0 = t84Var.u0();
        boolean p = t84Var.y0().p();
        el8 el8Var = new el8();
        el8Var.a.c(this.c.a);
        boolean z7 = !m;
        el8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        el8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        el8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        el8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        el8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        el8Var.a(9, z5);
        el8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        el8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        el8Var.a(12, z8);
        fl8 b = el8Var.b();
        this.P = b;
        if (!b.equals(fl8Var)) {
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
            cc6 cc6Var = this.m;
            cc6Var.c(9, l84Var);
            u1();
            cc6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        tk8 tk8Var = this.p0;
        int i3 = tk8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (tk8Var.l == z && i3 == i2 && tk8Var.m == i) {
            return;
        }
        this.J++;
        if (tk8Var.p) {
            tk8Var = tk8Var.a();
        }
        tk8 e = tk8Var.e(i, i2, z);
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
        String str = hic.a;
        long d = qze.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return hic.i(uwe.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final tk8 tk8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        cx6 cx6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        cx6 cx6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        cx6 cx6Var3;
        Object obj4;
        long j5;
        boolean z5;
        tk8 tk8Var2 = this.p0;
        this.p0 = tk8Var;
        if (!tk8Var.a.p()) {
            if (tk8Var.a.b(tk8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            w2f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", tk8Var.b.a, tk8Var.a.getClass().getName(), Integer.valueOf(tk8Var.a.o())), z5);
        }
        boolean equals = tk8Var2.a.equals(tk8Var.a);
        wxb wxbVar = this.a;
        uxb uxbVar = this.o;
        xxb xxbVar = tk8Var2.a;
        s37 s37Var = tk8Var2.b;
        xxb xxbVar2 = tk8Var.a;
        s37 s37Var2 = tk8Var.b;
        if (xxbVar2.p() && xxbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (xxbVar2.p() != xxbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!xxbVar.m(xxbVar.g(s37Var.a, uxbVar).c, wxbVar, 0L).a.equals(xxbVar2.m(xxbVar2.g(s37Var2.a, uxbVar).c, wxbVar, 0L).a)) {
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
                    knb.c();
                    return;
                }
            } else if (z && i2 == 0 && s37Var.d < s37Var2.d) {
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
            if (!tk8Var.a.p()) {
                cx6Var = tk8Var.a.m(tk8Var.a.g(tk8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                cx6Var = null;
            }
            this.o0 = kx6.M;
        } else {
            cx6Var = null;
        }
        if (booleanValue || !tk8Var2.j.equals(tk8Var.j)) {
            ix6 a = this.o0.a();
            List list = tk8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                ak7 ak7Var = (ak7) list.get(i12);
                int i13 = i4;
                while (true) {
                    yj7[] yj7VarArr = ak7Var.a;
                    if (i13 < yj7VarArr.length) {
                        yj7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new kx6(a);
        }
        kx6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (tk8Var2.l != tk8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (tk8Var2.e != tk8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (tk8Var2.g != tk8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new r51(tk8Var, i));
        }
        if (z) {
            uxb uxbVar2 = new uxb();
            if (!tk8Var2.a.p()) {
                Object obj5 = tk8Var2.b.a;
                tk8Var2.a.g(obj5, uxbVar2);
                int i14 = uxbVar2.c;
                int b = tk8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = tk8Var2.a.m(i14, this.a, 0L).a;
                cx6Var2 = this.a.b;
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
                cx6Var2 = null;
                obj2 = null;
            }
            s37 s37Var3 = tk8Var2.b;
            if (i2 == 0) {
                boolean c = s37Var3.c();
                s37 s37Var4 = tk8Var2.b;
                if (c) {
                    j4 = uxbVar2.a(s37Var4.b, s37Var4.c);
                    Z0 = Z0(tk8Var2);
                } else if (s37Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = uxbVar2.e;
                    j3 = uxbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (s37Var3.c()) {
                j4 = tk8Var2.s;
                Z0 = Z0(tk8Var2);
            } else {
                j2 = uxbVar2.e;
                j3 = tk8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = hic.i0(j4);
            long i02 = hic.i0(Z0);
            s37 s37Var5 = tk8Var2.b;
            il8 il8Var = new il8(obj, i10, cx6Var2, obj2, i11, i0, i02, s37Var5.b, s37Var5.c);
            wxb wxbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                tk8 tk8Var3 = this.p0;
                Object obj6 = tk8Var3.b.a;
                tk8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, wxbVar2, 0L).a;
                cx6Var3 = wxbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                cx6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = hic.i0(j);
            if (this.p0.b.c()) {
                j5 = hic.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            s37 s37Var6 = this.p0.b;
            this.m.c(11, new m84(i2, il8Var, new il8(obj3, l0, cx6Var3, obj4, i15, i03, j5, s37Var6.b, s37Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new dh(cx6Var, intValue, (byte) 8));
        }
        if (tk8Var2.f != tk8Var.f) {
            this.m.c(10, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
            if (tk8Var.f != null) {
                this.m.c(10, new zb6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        tk8 tk8Var4 = tk8Var;
                        hl8 hl8Var = (hl8) obj8;
                        switch (b2) {
                            case 0:
                                hl8Var.d(tk8Var4.g);
                                hl8Var.o(tk8Var4.g);
                                return;
                            case 1:
                                hl8Var.H(tk8Var4.e, tk8Var4.l);
                                return;
                            case 2:
                                hl8Var.t(tk8Var4.e);
                                return;
                            case 3:
                                hl8Var.p(tk8Var4.m, tk8Var4.l);
                                return;
                            case 4:
                                hl8Var.b(tk8Var4.n);
                                return;
                            case 5:
                                hl8Var.P(tk8Var4.m());
                                return;
                            case 6:
                                hl8Var.J(tk8Var4.o);
                                return;
                            case 7:
                                hl8Var.E(tk8Var4.f);
                                return;
                            case 8:
                                hl8Var.F(tk8Var4.f);
                                return;
                            default:
                                hl8Var.z((d8c) tk8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        b8c b8cVar = tk8Var2.i;
        b8c b8cVar2 = tk8Var.i;
        if (b8cVar != b8cVar2) {
            lf3 lf3Var = this.i;
            lf3Var.getClass();
            lf3Var.c = (jx4) b8cVar2.f;
            this.m.c(2, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new iw3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || tk8Var2.m != tk8Var.m) {
            this.m.c(5, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (tk8Var2.n != tk8Var.n) {
            this.m.c(6, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (tk8Var2.m() != tk8Var.m()) {
            this.m.c(7, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!tk8Var2.o.equals(tk8Var.o)) {
            this.m.c(12, new zb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    tk8 tk8Var4 = tk8Var;
                    hl8 hl8Var = (hl8) obj8;
                    switch (b2) {
                        case 0:
                            hl8Var.d(tk8Var4.g);
                            hl8Var.o(tk8Var4.g);
                            return;
                        case 1:
                            hl8Var.H(tk8Var4.e, tk8Var4.l);
                            return;
                        case 2:
                            hl8Var.t(tk8Var4.e);
                            return;
                        case 3:
                            hl8Var.p(tk8Var4.m, tk8Var4.l);
                            return;
                        case 4:
                            hl8Var.b(tk8Var4.n);
                            return;
                        case 5:
                            hl8Var.P(tk8Var4.m());
                            return;
                        case 6:
                            hl8Var.J(tk8Var4.o);
                            return;
                        case 7:
                            hl8Var.E(tk8Var4.f);
                            return;
                        case 8:
                            hl8Var.F(tk8Var4.f);
                            return;
                        default:
                            hl8Var.z((d8c) tk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (tk8Var2.p != tk8Var.p) {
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
        dt5 dt5Var = this.A;
        uuc uucVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    knb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                uucVar.c(z);
                dt5Var.e(s());
                return;
            }
        }
        uucVar.c(false);
        dt5Var.e(false);
    }

    @Override
    public final void y(hl8 hl8Var) {
        hl8Var.getClass();
        this.m.a(hl8Var);
    }

    @Override
    public final xxb y0() {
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
            String str = hic.a;
            Locale locale = Locale.US;
            String j = z00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                bmd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            knb.g(j);
        }
    }

    @Override
    public final long z() {
        xxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return hic.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
