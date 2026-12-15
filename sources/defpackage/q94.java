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
public final class q94 implements xo8 {
    public final sv5 A;
    public final short B;
    public final qy4 C;
    public final za0 D;
    public final p94 E;
    public final u37 F;
    public final u37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final c4a M;
    public y7a N;
    public zta O;
    public to8 P;
    public sz6 Q;
    public sz6 R;
    public hs4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public iwa Z;
    public final g2c a;
    public y00 a0;
    public final jcc b;
    public float b0;
    public final to8 c;
    public float c0;
    public final eu2 d;
    public boolean d0;
    public final Context e;
    public i73 e0;
    public final q94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final hg3 i;
    public boolean i0;
    public final yqb j;
    public final rh3 j0;
    public final h94 k;
    public qqc k0;
    public final aa4 l;
    public final short l0;
    public final ue6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final e2c o;
    public sz6 o0;
    public final ArrayList p;
    public ho8 p0;
    public final boolean q;
    public int q0;
    public final y57 r;
    public long r0;
    public final zc3 s;
    public wg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final gd3 u;
    public final wqb v;
    public final l94 w;
    public final m94 x;
    public final vl4 y;
    public final dzc z;

    static {
        lz6.a("media3.exoplayer");
    }

    public q94(d94 d94Var) {
        boolean z;
        int i;
        byte b;
        q94 q94Var;
        boolean z2;
        p94 p94Var;
        q94 obj = new Object();
        obj.a = new g2c();
        obj.t0 = new ArrayList();
        obj.d = new eu2();
        try {
            jqd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + nmc.a + "]");
            Context context = d94Var.a;
            wqb wqbVar = d94Var.b;
            obj.e = context.getApplicationContext();
            d94Var.h.getClass();
            obj.s = new zc3(wqbVar);
            obj.h0 = d94Var.j;
            obj.a0 = d94Var.k;
            obj.Y = d94Var.l;
            obj.d0 = false;
            obj.B = d94Var.u;
            l94 l94Var = new l94(obj);
            obj.w = l94Var;
            obj.x = new Object();
            ei0[] d = ((kf3) d94Var.c.get()).d(new Handler(d94Var.i), l94Var, l94Var, l94Var, l94Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            obj.h = new ei0[d.length];
            int i2 = 0;
            while (true) {
                ei0[] ei0VarArr = obj.h;
                if (i2 >= ei0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                ei0VarArr[i2] = null;
                i2++;
            }
            hg3 hg3Var = (hg3) d94Var.e.get();
            obj.i = hg3Var;
            obj.r = (y57) d94Var.d.get();
            gd3 d2 = gd3.d(d94Var.g.b);
            obj.u = d2;
            obj.q = d94Var.m;
            obj.N = d94Var.n;
            obj.l0 = d94Var.p;
            obj.m0 = d94Var.q;
            obj.n0 = d94Var.r;
            obj.M = d94Var.o;
            Looper looper = d94Var.i;
            obj.t = looper;
            obj.v = wqbVar;
            obj.f = obj;
            obj.m = new ue6(new CopyOnWriteArraySet(), looper, looper.getThread(), wqbVar, new vu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new zta();
            ei0[] ei0VarArr2 = obj.g;
            jcc jccVar = new jcc(new pj9[ei0VarArr2.length], new ca4[ei0VarArr2.length], lcc.b, null);
            obj.b = jccVar;
            obj.o = new e2c();
            so8 so8Var = new so8();
            so8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            hg3Var.getClass();
            so8Var.a(29, true);
            to8 b3 = so8Var.b();
            obj.c = b3;
            so8 so8Var2 = new so8();
            w41 w41Var = so8Var2.a;
            w41Var.c(b3.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = so8Var2.b();
            obj.j = wqbVar.a(looper, null);
            h94 h94Var = new h94(obj, (byte) 0);
            obj.k = h94Var;
            obj.p0 = ho8.k(jccVar);
            obj.s.W(obj, looper);
            cp8 cp8Var = new cp8(d94Var.B);
            aa4 aa4Var = new aa4(obj.e, obj.g, obj.h, hg3Var, jccVar, (af3) d94Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, d94Var.s, d94Var.t, d94Var.C, looper, wqbVar, h94Var, cp8Var, obj.x, d94Var.D);
            yqb yqbVar = aa4Var.h;
            obj.l = aa4Var;
            Looper looper2 = aa4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            sz6 sz6Var = sz6.M;
            obj.Q = sz6Var;
            obj.R = sz6Var;
            obj.o0 = sz6Var;
            obj.q0 = -1;
            obj.e0 = i73.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = d94Var.z;
                    yqb a = wqbVar.a(aa4Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh(context2, z3, (Object) obj, cp8Var, (byte) 17);
                    q94Var = obj;
                    a.e(fhVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                q94Var = obj;
            }
            q94 q94Var2 = q94Var;
            try {
                qy4 qy4Var = new qy4((Object) 0, looper2, looper, wqbVar, new h94(q94Var, b));
                q94Var2.C = qy4Var;
                qy4Var.m(new vy3(q94Var2, (byte) 10));
                Context context3 = d94Var.a;
                Looper looper3 = d94Var.i;
                l94 l94Var2 = q94Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = wqbVar.a(looper2, null);
                obj2.c = new z00(obj2, wqbVar.a(looper3, null), l94Var2);
                q94Var2.y = obj2;
                obj2.G();
                if (d94Var.v != Integer.MAX_VALUE && d94Var.w != Integer.MAX_VALUE && d94Var.x != Integer.MAX_VALUE && d94Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                dzc dzcVar = new dzc(context, looper2, wqbVar);
                q94Var2.z = dzcVar;
                if (dzcVar.a != z2) {
                    dzcVar.a = z2;
                    dzcVar.a(z2, dzcVar.b);
                }
                q94Var2.A = new sv5(context, looper2, wqbVar);
                q94Var2.j0 = rh3.c;
                q94Var2.k0 = qqc.d;
                q94Var2.Z = iwa.c;
                if (i >= 34) {
                    p94Var = new p94(q94Var2, context);
                } else {
                    p94Var = null;
                }
                q94Var2.E = p94Var;
                q94Var2.F = new u37((byte) 24);
                q94Var2.G = new u37((byte) 24);
                obj = q94Var2;
                obj.D = new za0(obj, q94Var2.w, q94Var2.v, d94Var.v, d94Var.w, d94Var.x, d94Var.y);
                yqbVar.c(38, obj.M).b();
                y00 y00Var = obj.a0;
                yqbVar.getClass();
                xqb d3 = yqb.d();
                d3.a = yqbVar.a.obtainMessage(31, 0, 0, y00Var);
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
                obj = q94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(ho8 ho8Var) {
        g2c g2cVar = new g2c();
        e2c e2cVar = new e2c();
        ho8Var.a.g(ho8Var.b.a, e2cVar);
        long j = ho8Var.c;
        if (j == -9223372036854775807L) {
            return ho8Var.a.m(e2cVar.c, g2cVar, 0L).k;
        }
        return e2cVar.e + j;
    }

    public static ho8 c1(ho8 ho8Var, int i) {
        ho8 h = ho8Var.h(i);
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
        ho8 ho8Var = this.p0;
        return ho8Var.a.b(ho8Var.b.a);
    }

    @Override
    public final void A0(int i, kz6 kz6Var) {
        r0(yu5.u(kz6Var), i, i + 1);
    }

    @Override
    public final qqc B() {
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
    public final void D0(kz6 kz6Var) {
        N0(yu5.u(kz6Var));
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
    public final y00 F() {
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
    public final icc G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final rh3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        ho8 ho8Var = this.p0;
        long j = 0;
        if (ho8Var.k.d != ho8Var.b.d) {
            return nmc.i0(ho8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = ho8Var.q;
        if (this.p0.k.c()) {
            ho8 ho8Var2 = this.p0;
            ho8Var2.a.g(ho8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        ho8 ho8Var3 = this.p0;
        h2c h2cVar = ho8Var3.a;
        Object obj = ho8Var3.k.a;
        e2c e2cVar = this.o;
        h2cVar.g(obj, e2cVar);
        return nmc.i0(j + e2cVar.e);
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
        if (!y0().p() && !j()) {
            if (a1()) {
                h2c y0 = y0();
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
        long n = n() + this.m0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override
    public final int L() {
        y1();
        if (j()) {
            return this.p0.b.c;
        }
        return -1;
    }

    @Override
    public final void L0() {
        y1();
        long n = n() + (-this.l0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            n = Math.min(n, duration);
        }
        k1(Math.max(n, 0L));
    }

    @Override
    public final void M(icc iccVar) {
        y1();
        hg3 hg3Var = this.i;
        hg3Var.getClass();
        icc G0 = G0();
        if (!iccVar.equals(hg3Var.f)) {
            hg3Var.m(iccVar);
        }
        if (!G0.equals(iccVar)) {
            this.m.e(19, new gx3(iccVar, (byte) 10));
        }
    }

    @Override
    public final sz6 M0() {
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
        k7f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            ho8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        h2c y0 = y0();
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
        k7f.f(z);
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
        float h = nmc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new g94(h, (byte) 0));
    }

    public final ho8 R0(ho8 ho8Var, int i, List list) {
        h2c h2cVar = ho8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                l67 l67Var = new l67((bi0) list.get(i2), this.q);
                arrayList.add(l67Var);
                arrayList2.add(i2 + i, new n94(l67Var.b, l67Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                lp8 lp8Var = new lp8(arrayList2, this.O);
                ho8 d1 = d1(ho8Var, lp8Var, Y0(h2cVar, lp8Var, X0(ho8Var), V0(ho8Var)));
                zta ztaVar = this.O;
                yqb yqbVar = this.l.h;
                v94 v94Var = new v94(arrayList, ztaVar, -1, -9223372036854775807L);
                yqbVar.getClass();
                xqb d = yqb.d();
                d.a = yqbVar.a.obtainMessage(18, i, 0, v94Var);
                d.b();
                return d1;
            }
        }
    }

    @Override
    public final void S() {
        if (!y0().p() && !j()) {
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
                long n = n();
                y1();
                if (n <= this.n0) {
                    l1();
                    return;
                }
            }
            k1(0L);
            return;
        }
        y1();
    }

    public final sz6 S0() {
        boolean z;
        h2c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        kz6 kz6Var = y0.m(l0(), this.a, 0L).b;
        qz6 a = this.o0.a();
        sz6 sz6Var = kz6Var.d;
        if (sz6Var != null) {
            yu5 yu5Var = sz6Var.L;
            byte[] bArr = sz6Var.k;
            CharSequence charSequence = sz6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = sz6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = sz6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = sz6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = sz6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = sz6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = sz6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = sz6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                k7f.f(z);
                a.h = l;
            }
            ub9 ub9Var = sz6Var.i;
            if (ub9Var != null) {
                a.i = ub9Var;
            }
            ub9 ub9Var2 = sz6Var.j;
            if (ub9Var2 != null) {
                a.j = ub9Var2;
            }
            Uri uri = sz6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, sz6Var.m);
                a.l = sz6Var.l;
            }
            Integer num = sz6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = sz6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = sz6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = sz6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = sz6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = sz6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = sz6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = sz6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = sz6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = sz6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = sz6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = sz6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = sz6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = sz6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = sz6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = sz6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = sz6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = sz6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = sz6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = sz6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = sz6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = sz6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = sz6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!yu5Var.isEmpty()) {
                a.K = yu5.q(yu5Var);
            }
        }
        return new sz6(a);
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
            arrayList.add(this.r.d((kz6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final c94 U() {
        y1();
        return this.p0.f;
    }

    public final gp8 U0(fp8 fp8Var) {
        int X0 = X0(this.p0);
        h2c h2cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        aa4 aa4Var = this.l;
        return new gp8(aa4Var, fp8Var, h2cVar, X0, aa4Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(ho8 ho8Var) {
        z57 z57Var = ho8Var.b;
        long j = ho8Var.c;
        h2c h2cVar = ho8Var.a;
        if (z57Var.c()) {
            Object obj = ho8Var.b.a;
            e2c e2cVar = this.o;
            h2cVar.g(obj, e2cVar);
            if (j == -9223372036854775807L) {
                return nmc.i0(h2cVar.m(X0(ho8Var), this.a, 0L).k);
            }
            return nmc.i0(j) + nmc.i0(e2cVar.e);
        }
        return nmc.i0(W0(ho8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(ho8 ho8Var) {
        long j;
        if (ho8Var.a.p()) {
            return nmc.T(this.r0);
        }
        if (ho8Var.p) {
            j = ho8Var.l();
        } else {
            j = ho8Var.s;
        }
        if (ho8Var.b.c()) {
            return j;
        }
        h2c h2cVar = ho8Var.a;
        Object obj = ho8Var.b.a;
        e2c e2cVar = this.o;
        h2cVar.g(obj, e2cVar);
        return j + e2cVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(ho8 ho8Var) {
        if (ho8Var.a.p()) {
            return this.q0;
        }
        return ho8Var.a.g(ho8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(h2c h2cVar, lp8 lp8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!h2cVar.p() && !lp8Var.p()) {
            Pair i3 = h2cVar.i(this.a, this.o, i, nmc.T(j));
            Object obj = i3.first;
            if (lp8Var.b(obj) != -1) {
                return i3;
            }
            int T = aa4.T(this.a, this.o, this.H, this.I, obj, h2cVar, lp8Var);
            if (T != -1) {
                g2c g2cVar = this.a;
                lp8Var.m(T, g2cVar, 0L);
                return e1(lp8Var, T, nmc.i0(g2cVar.k));
            }
            return e1(lp8Var, -1, -9223372036854775807L);
        }
        if (h2cVar.p() || !lp8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(lp8Var, i2, j2);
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
        ho8 ho8Var = this.p0;
        if (ho8Var.e != 1) {
            return;
        }
        ho8 f = ho8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        ho8 c1 = c1(f, i);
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
        h2c y0 = y0();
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
    public final void b(io8 io8Var) {
        y1();
        if (this.p0.o.equals(io8Var)) {
            return;
        }
        ho8 g = this.p0.g(io8Var);
        this.J++;
        this.l.h.c(4, io8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        y1();
        if (j()) {
            ho8 ho8Var = this.p0;
            if (ho8Var.k.equals(ho8Var.b)) {
                return nmc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        h2c y0 = y0();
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
    public final void c(float f) {
        b(new io8(f, e().b));
    }

    @Override
    public final boolean c0() {
        h2c y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d() {
        y1();
        return this.p0.g;
    }

    @Override
    public final void d0() {
        int e;
        h2c y0 = y0();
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

    public final ho8 d1(ho8 ho8Var, h2c h2cVar, Pair pair) {
        boolean z;
        z57 z57Var;
        acc accVar;
        jcc jccVar;
        List list;
        int i;
        long j;
        if (!h2cVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        k7f.f(z);
        h2c h2cVar2 = ho8Var.a;
        long V0 = V0(ho8Var);
        ho8 j2 = ho8Var.j(h2cVar);
        if (h2cVar.p()) {
            z57 z57Var2 = ho8.u;
            long T = nmc.T(this.r0);
            acc accVar2 = acc.d;
            jcc jccVar2 = this.b;
            wu5 wu5Var = yu5.b;
            ho8 c = j2.d(z57Var2, T, T, T, 0L, accVar2, jccVar2, ii9.e).c(z57Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = nmc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            z57Var = new z57(pair.first);
        } else {
            z57Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = nmc.T(V0);
        if (!h2cVar2.p()) {
            T2 -= h2cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == h2cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = h2cVar.b(j2.k.a);
                if (b != -1 && h2cVar.f(b, this.o, false).c == h2cVar.g(z57Var.a, this.o).c) {
                    return j2;
                }
                h2cVar.g(z57Var.a, this.o);
                boolean c2 = z57Var.c();
                e2c e2cVar = this.o;
                if (c2) {
                    j = e2cVar.a(z57Var.b, z57Var.c);
                } else {
                    j = e2cVar.d;
                }
                z57 z57Var3 = z57Var;
                ho8 c3 = j2.d(z57Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(z57Var3);
                c3.q = j;
                return c3;
            }
            z57 z57Var4 = z57Var;
            k7f.p(!z57Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            ho8 d = j2.d(z57Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        z57 z57Var5 = z57Var;
        k7f.p(!z57Var5.c());
        if (!equals) {
            accVar = acc.d;
            jccVar = this.b;
            wu5 wu5Var2 = yu5.b;
            list = ii9.e;
        } else {
            accVar = j2.h;
            jccVar = j2.i;
            list = j2.j;
        }
        ho8 c4 = j2.d(z57Var5, longValue, longValue, longValue, 0L, accVar, jccVar, list).c(z57Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final io8 e() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(h2c h2cVar, int i, long j) {
        if (h2cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= h2cVar.o()) {
            i = h2cVar.a(this.I);
            j = nmc.i0(h2cVar.m(i, this.a, 0L).k);
        }
        return h2cVar.i(this.a, this.o, i, nmc.T(j));
    }

    @Override
    public final void f() {
        V(false);
    }

    @Override
    public final lcc f0() {
        y1();
        return (lcc) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        iwa iwaVar = this.Z;
        if (i == iwaVar.a && i2 == iwaVar.b) {
            return;
        }
        this.Z = new iwa(i, i2);
        wg2 wg2Var = this.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new vm0(i, i2, (byte) 1));
        m1(2, 14, new iwa(i, i2));
    }

    @Override
    public final void g(long j) {
        k1(j);
    }

    @Override
    public final sz6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        jqd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nmc.a + "] [" + lz6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.a(false);
        p94 p94Var = this.E;
        if (p94Var != null && Build.VERSION.SDK_INT >= 34) {
            p94Var.a();
        }
        za0 za0Var = this.D;
        ((yqb) za0Var.f).f();
        ((q94) za0Var.a).p0((j40) za0Var.b);
        aa4 aa4Var = this.l;
        if (!aa4Var.a0 && aa4Var.r.getThread().isAlive()) {
            aa4Var.a0 = true;
            eu2 eu2Var = new eu2(aa4Var.F);
            aa4Var.h.c(7, eu2Var).b();
            z = eu2Var.c(aa4Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new vu3((byte) 17));
        }
        this.m.d();
        this.j.f();
        gd3 gd3Var = this.u;
        zc3 zc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) gd3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            sf0 sf0Var = (sf0) it.next();
            if (sf0Var.b == zc3Var) {
                sf0Var.c = true;
                copyOnWriteArrayList.remove(sf0Var);
            }
        }
        ho8 ho8Var = this.p0;
        if (ho8Var.p) {
            ho8Var = ho8Var.a();
            this.p0 = ho8Var;
        }
        ho8 c1 = c1(ho8Var, 1);
        this.p0 = c1;
        ho8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        zc3 zc3Var2 = this.s;
        yqb yqbVar = zc3Var2.n;
        yqbVar.getClass();
        yqbVar.e(new pe2(zc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = i73.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            ho8 ho8Var2 = this.p0;
            if (ho8Var2.a.b(ho8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            ho8 ho8Var3 = this.p0;
            k7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", ho8Var3.b.a, ho8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (j()) {
            ho8 ho8Var = this.p0;
            z57 z57Var = ho8Var.b;
            h2c h2cVar = ho8Var.a;
            Object obj = z57Var.a;
            e2c e2cVar = this.o;
            h2cVar.g(obj, e2cVar);
            return nmc.i0(e2cVar.a(z57Var.b, z57Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final i73 h0() {
        y1();
        return this.e0;
    }

    public final ho8 h1(ho8 ho8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(ho8Var);
        long V0 = V0(ho8Var);
        h2c h2cVar = ho8Var.a;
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
        zta ztaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = ztaVar.b;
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
        this.O = new zta(iArr2, new Random(ztaVar.a.nextLong()));
        lp8 lp8Var = new lp8(arrayList, this.O);
        ho8 d1 = d1(ho8Var, lp8Var, Y0(h2cVar, lp8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (aa4.T(this.a, this.o, this.H, this.I, ho8Var.b.a, h2cVar, lp8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        zta ztaVar2 = this.O;
        yqb yqbVar = this.l.h;
        yqbVar.getClass();
        xqb d = yqb.d();
        d.a = yqbVar.a.obtainMessage(20, i, i2, ztaVar2);
        d.b();
        return d1;
    }

    @Override
    public final int i() {
        y1();
        return 0;
    }

    @Override
    public final void i0(y00 y00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, y00Var);
        ue6 ue6Var = this.m;
        if (!equals) {
            this.a0 = y00Var;
            m1(1, 3, y00Var);
            ue6Var.c(20, new gx3(y00Var, (byte) 9));
        }
        y00 y00Var2 = this.a0;
        yqb yqbVar = this.l.h;
        yqbVar.getClass();
        xqb d = yqb.d();
        d.a = yqbVar.a.obtainMessage(31, z ? 1 : 0, 0, y00Var2);
        d.b();
        ue6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        l94 l94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != l94Var) {
                jqd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(l94Var);
            this.V = null;
        }
    }

    @Override
    public final boolean j() {
        y1();
        return this.p0.b.c();
    }

    @Override
    public final void j0(sz6 sz6Var) {
        y1();
        sz6Var.getClass();
        if (sz6Var.equals(this.R)) {
            return;
        }
        this.R = sz6Var;
        this.m.e(15, new h94(this, (byte) 3));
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
            k7f.f(z2);
            h2c h2cVar = this.p0.a;
            if (!h2cVar.p() && i >= h2cVar.o()) {
                return;
            }
            zc3 zc3Var = this.s;
            if (!zc3Var.r) {
                ok Q = zc3Var.Q();
                zc3Var.r = true;
                zc3Var.V(Q, -1, new ow2(Q, (byte) 15));
            }
            this.J++;
            if (j()) {
                jqd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                x94 x94Var = new x94(this.p0);
                x94Var.a(1);
                q94 q94Var = this.k.b;
                q94Var.j.e(new z24(q94Var, x94Var, (byte) 7));
                return;
            }
            ho8 ho8Var = this.p0;
            int i2 = ho8Var.e;
            if (i2 == 3 || (i2 == 4 && !h2cVar.p())) {
                ho8Var = this.p0.h(2);
            }
            int l0 = l0();
            ho8 d1 = d1(ho8Var, h2cVar, e1(h2cVar, i, j));
            this.l.h.c(3, new z94(h2cVar, i, nmc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final boolean k() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int k0() {
        y1();
        if (j()) {
            return this.p0.b.b;
        }
        return -1;
    }

    public final void k1(long j) {
        j1(l0(), j, false);
    }

    @Override
    public final void l() {
        V(true);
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
        h2c y0 = y0();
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
    public final long m() {
        h2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        g2c g2cVar = this.a;
        if (y0.m(l0, g2cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (nmc.E(g2cVar.f) - g2cVar.e) - Y();
    }

    @Override
    public final boolean m0(int i) {
        y1();
        return this.P.a(i);
    }

    public final void m1(int i, int i2, Object obj) {
        ei0[] ei0VarArr;
        ei0[] ei0VarArr2;
        for (ei0 ei0Var : this.g) {
            if (i == -1 || ei0Var.b == i) {
                gp8 U0 = U0(ei0Var);
                k7f.p(!U0.f);
                U0.c = i2;
                k7f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                gp8 U02 = U0(ei0Var2);
                k7f.p(!U02.f);
                U02.c = i2;
                k7f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        y1();
        return nmc.i0(W0(this.p0));
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 3);
            ue6 ue6Var = this.m;
            ue6Var.c(8, teVar);
            u1();
            ue6Var.b();
        }
    }

    public final void n1(bi0 bi0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(bi0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return nmc.i0(this.p0.r);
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
        long n = n();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            l67 l67Var = new l67((bi0) list.get(i3), this.q);
            arrayList2.add(l67Var);
            arrayList.add(i3, new n94(l67Var.b, l67Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        lp8 lp8Var = new lp8(arrayList, this.O);
        boolean p = lp8Var.p();
        int i4 = lp8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = lp8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = n;
        } else {
            i2 = i;
            j2 = j;
        }
        ho8 d1 = d1(this.p0, lp8Var, e1(lp8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!lp8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        ho8 c1 = c1(d1, i5);
        this.l.h.c(17, new v94(arrayList2, this.O, i2, nmc.T(j2))).b();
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
    public final void p0(vo8 vo8Var) {
        boolean z;
        y1();
        vo8Var.getClass();
        ue6 ue6Var = this.m;
        if (ue6Var.i) {
            if (Thread.currentThread() == ue6Var.a) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ue6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            te6 te6Var = (te6) it.next();
            if (te6Var.a.equals(vo8Var)) {
                se6 se6Var = ue6Var.c;
                te6Var.d = true;
                if (se6Var != null && te6Var.c) {
                    te6Var.c = false;
                    se6Var.e(te6Var.a, te6Var.b.f());
                }
                copyOnWriteArraySet.remove(te6Var);
            }
        }
    }

    public final void p1(y7a y7aVar) {
        y1();
        if (y7aVar == null) {
            y7aVar = y7a.f;
        }
        if (!this.N.equals(y7aVar)) {
            this.N = y7aVar;
            this.l.h.c(5, y7aVar).b();
        }
    }

    @Override
    public final to8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(kz6 kz6Var) {
        N0(yu5.u(kz6Var));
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
        aa4 aa4Var = this.l;
        if (!aa4Var.a0 && aa4Var.r.getThread().isAlive()) {
            eu2 eu2Var = new eu2(aa4Var.F);
            aa4Var.h.c(30, new Pair(surface, eu2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = eu2Var.c(j);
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
            t1(new c94(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(kz6 kz6Var, long j) {
        T(yu5.u(kz6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        t2c t2cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((n94) arrayList.get(i3)).b.k.a((kz6) list.get(i3 - i))) {
                }
            }
            this.J++;
            yqb yqbVar = this.l.h;
            yqbVar.getClass();
            xqb d = yqb.d();
            d.a = yqbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                n94 n94Var = (n94) arrayList.get(i4);
                h2c h2cVar = n94Var.c;
                kz6 kz6Var = (kz6) list.get(i4 - i);
                if (h2cVar instanceof t2c) {
                    t2cVar = new t2c(((t2c) h2cVar).e, kz6Var);
                } else {
                    t2cVar = new t2c(h2cVar, kz6Var);
                }
                n94Var.c = t2cVar;
            }
            w1(this.p0.j(new lp8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        ho8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            jqd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        wu5 wu5Var = yu5.b;
        this.e0 = new i73(this.p0.s, ii9.e);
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
        k7f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            h2c y0 = y0();
            this.J++;
            nmc.S(i, min, min2, arrayList);
            zta ztaVar = this.O;
            ztaVar.getClass();
            this.O = ztaVar;
            lp8 lp8Var = new lp8(arrayList, this.O);
            ho8 ho8Var = this.p0;
            ho8 d1 = d1(ho8Var, lp8Var, Y0(y0, lp8Var, X0(ho8Var), V0(this.p0)));
            zta ztaVar2 = this.O;
            aa4 aa4Var = this.l;
            aa4Var.getClass();
            aa4Var.h.c(19, new w94(i, min, min2, ztaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(c94 c94Var) {
        ho8 ho8Var = this.p0;
        ho8 c = ho8Var.c(ho8Var.b);
        c.q = c.s;
        c.r = 0L;
        ho8 c1 = c1(c, 1);
        if (c94Var != null) {
            c1 = c1.f(c94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final kz6 u() {
        h2c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        h2c y0 = y0();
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
        to8 to8Var = this.P;
        String str = nmc.a;
        q94 q94Var = this.f;
        boolean j = q94Var.j();
        boolean c0 = q94Var.c0();
        boolean b1 = q94Var.b1();
        boolean a1 = q94Var.a1();
        boolean P0 = q94Var.P0();
        boolean u0 = q94Var.u0();
        boolean p = q94Var.y0().p();
        so8 so8Var = new so8();
        so8Var.a.c(this.c.a);
        boolean z7 = !j;
        so8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !j) {
            z = true;
        } else {
            z = false;
        }
        so8Var.a(5, z);
        if (b1 && !j) {
            z2 = true;
        } else {
            z2 = false;
        }
        so8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !j)) {
            z3 = true;
        } else {
            z3 = false;
        }
        so8Var.a(7, z3);
        if (a1 && !j) {
            z4 = true;
        } else {
            z4 = false;
        }
        so8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !j)) {
            z5 = true;
        } else {
            z5 = false;
        }
        so8Var.a(9, z5);
        so8Var.a(10, z7);
        if (c0 && !j) {
            z6 = true;
        } else {
            z6 = false;
        }
        so8Var.a(11, z6);
        if (c0 && !j) {
            z8 = true;
        }
        so8Var.a(12, z8);
        to8 b = so8Var.b();
        this.P = b;
        if (!b.equals(to8Var)) {
            this.m.c(13, new h94(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            i94 i94Var = new i94((byte) 0, z);
            ue6 ue6Var = this.m;
            ue6Var.c(9, i94Var);
            u1();
            ue6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        ho8 ho8Var = this.p0;
        int i3 = ho8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (ho8Var.l == z && i3 == i2 && ho8Var.m == i) {
            return;
        }
        this.J++;
        if (ho8Var.p) {
            ho8Var = ho8Var.a();
        }
        ho8 e = ho8Var.e(i, i2, z);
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
        String str = nmc.a;
        long d = c4f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return nmc.i(f1f.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final ho8 ho8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        kz6 kz6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        kz6 kz6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        kz6 kz6Var3;
        Object obj4;
        long j5;
        boolean z5;
        ho8 ho8Var2 = this.p0;
        this.p0 = ho8Var;
        if (!ho8Var.a.p()) {
            if (ho8Var.a.b(ho8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            k7f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ho8Var.b.a, ho8Var.a.getClass().getName(), Integer.valueOf(ho8Var.a.o())), z5);
        }
        boolean equals = ho8Var2.a.equals(ho8Var.a);
        g2c g2cVar = this.a;
        e2c e2cVar = this.o;
        h2c h2cVar = ho8Var2.a;
        z57 z57Var = ho8Var2.b;
        h2c h2cVar2 = ho8Var.a;
        z57 z57Var2 = ho8Var.b;
        if (h2cVar2.p() && h2cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (h2cVar2.p() != h2cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!h2cVar.m(h2cVar.g(z57Var.a, e2cVar).c, g2cVar, 0L).a.equals(h2cVar2.m(h2cVar2.g(z57Var2.a, e2cVar).c, g2cVar, 0L).a)) {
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
                    prb.a();
                    return;
                }
            } else if (z && i2 == 0 && z57Var.d < z57Var2.d) {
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
            if (!ho8Var.a.p()) {
                kz6Var = ho8Var.a.m(ho8Var.a.g(ho8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                kz6Var = null;
            }
            this.o0 = sz6.M;
        } else {
            kz6Var = null;
        }
        if (booleanValue || !ho8Var2.j.equals(ho8Var.j)) {
            qz6 a = this.o0.a();
            List list = ho8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                km7 km7Var = (km7) list.get(i12);
                int i13 = i4;
                while (true) {
                    im7[] im7VarArr = km7Var.a;
                    if (i13 < im7VarArr.length) {
                        im7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new sz6(a);
        }
        sz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (ho8Var2.l != ho8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (ho8Var2.e != ho8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (ho8Var2.g != ho8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new c61(ho8Var, i));
        }
        if (z) {
            e2c e2cVar2 = new e2c();
            if (!ho8Var2.a.p()) {
                Object obj5 = ho8Var2.b.a;
                ho8Var2.a.g(obj5, e2cVar2);
                int i14 = e2cVar2.c;
                int b = ho8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = ho8Var2.a.m(i14, this.a, 0L).a;
                kz6Var2 = this.a.b;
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
                kz6Var2 = null;
                obj2 = null;
            }
            z57 z57Var3 = ho8Var2.b;
            if (i2 == 0) {
                boolean c = z57Var3.c();
                z57 z57Var4 = ho8Var2.b;
                if (c) {
                    j4 = e2cVar2.a(z57Var4.b, z57Var4.c);
                    Z0 = Z0(ho8Var2);
                } else if (z57Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = e2cVar2.e;
                    j3 = e2cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (z57Var3.c()) {
                j4 = ho8Var2.s;
                Z0 = Z0(ho8Var2);
            } else {
                j2 = e2cVar2.e;
                j3 = ho8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = nmc.i0(j4);
            long i02 = nmc.i0(Z0);
            z57 z57Var5 = ho8Var2.b;
            wo8 wo8Var = new wo8(obj, i10, kz6Var2, obj2, i11, i0, i02, z57Var5.b, z57Var5.c);
            g2c g2cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                ho8 ho8Var3 = this.p0;
                Object obj6 = ho8Var3.b.a;
                ho8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, g2cVar2, 0L).a;
                kz6Var3 = g2cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                kz6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = nmc.i0(j);
            if (this.p0.b.c()) {
                j5 = nmc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            z57 z57Var6 = this.p0.b;
            this.m.c(11, new j94(i2, wo8Var, new wo8(obj3, l0, kz6Var3, obj4, i15, i03, j5, z57Var6.b, z57Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qh(kz6Var, intValue, (byte) 7));
        }
        if (ho8Var2.f != ho8Var.f) {
            this.m.c(10, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
            if (ho8Var.f != null) {
                this.m.c(10, new re6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        ho8 ho8Var4 = ho8Var;
                        vo8 vo8Var = (vo8) obj8;
                        switch (b2) {
                            case 0:
                                vo8Var.f(ho8Var4.g);
                                vo8Var.o(ho8Var4.g);
                                return;
                            case 1:
                                vo8Var.H(ho8Var4.e, ho8Var4.l);
                                return;
                            case 2:
                                vo8Var.t(ho8Var4.e);
                                return;
                            case 3:
                                vo8Var.p(ho8Var4.m, ho8Var4.l);
                                return;
                            case 4:
                                vo8Var.c(ho8Var4.n);
                                return;
                            case 5:
                                vo8Var.P(ho8Var4.m());
                                return;
                            case 6:
                                vo8Var.J(ho8Var4.o);
                                return;
                            case 7:
                                vo8Var.E(ho8Var4.f);
                                return;
                            case 8:
                                vo8Var.F(ho8Var4.f);
                                return;
                            default:
                                vo8Var.z((lcc) ho8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        jcc jccVar = ho8Var2.i;
        jcc jccVar2 = ho8Var.i;
        if (jccVar != jccVar2) {
            hg3 hg3Var = this.i;
            hg3Var.getClass();
            hg3Var.c = (qy4) jccVar2.f;
            this.m.c(2, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new gx3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || ho8Var2.m != ho8Var.m) {
            this.m.c(5, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ho8Var2.n != ho8Var.n) {
            this.m.c(6, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ho8Var2.m() != ho8Var.m()) {
            this.m.c(7, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!ho8Var2.o.equals(ho8Var.o)) {
            this.m.c(12, new re6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ho8 ho8Var4 = ho8Var;
                    vo8 vo8Var = (vo8) obj8;
                    switch (b2) {
                        case 0:
                            vo8Var.f(ho8Var4.g);
                            vo8Var.o(ho8Var4.g);
                            return;
                        case 1:
                            vo8Var.H(ho8Var4.e, ho8Var4.l);
                            return;
                        case 2:
                            vo8Var.t(ho8Var4.e);
                            return;
                        case 3:
                            vo8Var.p(ho8Var4.m, ho8Var4.l);
                            return;
                        case 4:
                            vo8Var.c(ho8Var4.n);
                            return;
                        case 5:
                            vo8Var.P(ho8Var4.m());
                            return;
                        case 6:
                            vo8Var.J(ho8Var4.o);
                            return;
                        case 7:
                            vo8Var.E(ho8Var4.f);
                            return;
                        case 8:
                            vo8Var.F(ho8Var4.f);
                            return;
                        default:
                            vo8Var.z((lcc) ho8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (ho8Var2.p != ho8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((l94) it.next()).a.x1();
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
        sv5 sv5Var = this.A;
        dzc dzcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    prb.a();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                dzcVar.b(z);
                sv5Var.a(s());
                return;
            }
        }
        dzcVar.b(false);
        sv5Var.a(false);
    }

    @Override
    public final void y(vo8 vo8Var) {
        vo8Var.getClass();
        this.m.a(vo8Var);
    }

    @Override
    public final h2c y0() {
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
            String str = nmc.a;
            Locale locale = Locale.US;
            String k = o40.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                jqd.g("ExoPlayerImpl", k, illegalStateException);
                this.g0 = true;
                return;
            }
            prb.b(k);
        }
    }

    @Override
    public final long z() {
        h2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return nmc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
