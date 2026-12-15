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
public final class r94 implements ap8 {
    public final vv5 A;
    public final short B;
    public final ty4 C;
    public final za0 D;
    public final q94 E;
    public final x37 F;
    public final x37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final f4a M;
    public b8a N;
    public cua O;
    public wo8 P;
    public vz6 Q;
    public vz6 R;
    public is4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public lwa Z;
    public final k2c a;
    public y00 a0;
    public final ncc b;
    public float b0;
    public final wo8 c;
    public float c0;
    public final eu2 d;
    public boolean d0;
    public final Context e;
    public i73 e0;
    public final r94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final hg3 i;
    public boolean i0;
    public final erb j;
    public final rh3 j0;
    public final i94 k;
    public uqc k0;
    public final ba4 l;
    public final short l0;
    public final xe6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final i2c o;
    public vz6 o0;
    public final ArrayList p;
    public ko8 p0;
    public final boolean q;
    public int q0;
    public final b67 r;
    public long r0;
    public final zc3 s;
    public wg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final gd3 u;
    public final crb v;
    public final m94 w;
    public final n94 x;
    public final wl4 y;
    public final hzc z;

    static {
        oz6.a("media3.exoplayer");
    }

    public r94(e94 e94Var) {
        boolean z;
        int i;
        byte b;
        r94 r94Var;
        boolean z2;
        q94 q94Var;
        r94 obj = new Object();
        obj.a = new k2c();
        obj.t0 = new ArrayList();
        obj.d = new eu2();
        try {
            nqd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + smc.a + "]");
            Context context = e94Var.a;
            crb crbVar = e94Var.b;
            obj.e = context.getApplicationContext();
            e94Var.h.getClass();
            obj.s = new zc3(crbVar);
            obj.h0 = e94Var.j;
            obj.a0 = e94Var.k;
            obj.Y = e94Var.l;
            obj.d0 = false;
            obj.B = e94Var.u;
            m94 m94Var = new m94(obj);
            obj.w = m94Var;
            obj.x = new Object();
            ei0[] d = ((kf3) e94Var.c.get()).d(new Handler(e94Var.i), m94Var, m94Var, m94Var, m94Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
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
            hg3 hg3Var = (hg3) e94Var.e.get();
            obj.i = hg3Var;
            obj.r = (b67) e94Var.d.get();
            gd3 d2 = gd3.d(e94Var.g.b);
            obj.u = d2;
            obj.q = e94Var.m;
            obj.N = e94Var.n;
            obj.l0 = e94Var.p;
            obj.m0 = e94Var.q;
            obj.n0 = e94Var.r;
            obj.M = e94Var.o;
            Looper looper = e94Var.i;
            obj.t = looper;
            obj.v = crbVar;
            obj.f = obj;
            obj.m = new xe6(new CopyOnWriteArraySet(), looper, looper.getThread(), crbVar, new wu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new cua();
            ei0[] ei0VarArr2 = obj.g;
            ncc nccVar = new ncc(new sj9[ei0VarArr2.length], new da4[ei0VarArr2.length], pcc.b, null);
            obj.b = nccVar;
            obj.o = new i2c();
            vo8 vo8Var = new vo8();
            vo8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            hg3Var.getClass();
            vo8Var.a(29, true);
            wo8 b3 = vo8Var.b();
            obj.c = b3;
            vo8 vo8Var2 = new vo8();
            w41 w41Var = vo8Var2.a;
            w41Var.c(b3.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = vo8Var2.b();
            obj.j = crbVar.a(looper, null);
            i94 i94Var = new i94(obj, (byte) 0);
            obj.k = i94Var;
            obj.p0 = ko8.k(nccVar);
            obj.s.W(obj, looper);
            fp8 fp8Var = new fp8(e94Var.B);
            ba4 ba4Var = new ba4(obj.e, obj.g, obj.h, hg3Var, nccVar, (af3) e94Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, e94Var.s, e94Var.t, e94Var.C, looper, crbVar, i94Var, fp8Var, obj.x, e94Var.D);
            erb erbVar = ba4Var.h;
            obj.l = ba4Var;
            Looper looper2 = ba4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            vz6 vz6Var = vz6.M;
            obj.Q = vz6Var;
            obj.R = vz6Var;
            obj.o0 = vz6Var;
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
                    boolean z3 = e94Var.z;
                    erb a = crbVar.a(ba4Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh(context2, z3, (Object) obj, fp8Var, (byte) 17);
                    r94Var = obj;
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
                r94Var = obj;
            }
            r94 r94Var2 = r94Var;
            try {
                ty4 ty4Var = new ty4((Object) 0, looper2, looper, crbVar, new i94(r94Var, b));
                r94Var2.C = ty4Var;
                ty4Var.m(new wy3(r94Var2, (byte) 10));
                Context context3 = e94Var.a;
                Looper looper3 = e94Var.i;
                m94 m94Var2 = r94Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = crbVar.a(looper2, null);
                obj2.c = new z00(obj2, crbVar.a(looper3, null), m94Var2);
                r94Var2.y = obj2;
                obj2.G();
                if (e94Var.v != Integer.MAX_VALUE && e94Var.w != Integer.MAX_VALUE && e94Var.x != Integer.MAX_VALUE && e94Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                hzc hzcVar = new hzc(context, looper2, crbVar);
                r94Var2.z = hzcVar;
                if (hzcVar.a != z2) {
                    hzcVar.a = z2;
                    hzcVar.a(z2, hzcVar.b);
                }
                r94Var2.A = new vv5(context, looper2, crbVar);
                r94Var2.j0 = rh3.c;
                r94Var2.k0 = uqc.d;
                r94Var2.Z = lwa.c;
                if (i >= 34) {
                    q94Var = new q94(r94Var2, context);
                } else {
                    q94Var = null;
                }
                r94Var2.E = q94Var;
                r94Var2.F = new x37((byte) 24);
                r94Var2.G = new x37((byte) 24);
                obj = r94Var2;
                obj.D = new za0(obj, r94Var2.w, r94Var2.v, e94Var.v, e94Var.w, e94Var.x, e94Var.y);
                erbVar.c(38, obj.M).b();
                y00 y00Var = obj.a0;
                erbVar.getClass();
                drb d3 = erb.d();
                d3.a = erbVar.a.obtainMessage(31, 0, 0, y00Var);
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
                obj = r94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(ko8 ko8Var) {
        k2c k2cVar = new k2c();
        i2c i2cVar = new i2c();
        ko8Var.a.g(ko8Var.b.a, i2cVar);
        long j = ko8Var.c;
        if (j == -9223372036854775807L) {
            return ko8Var.a.m(i2cVar.c, k2cVar, 0L).k;
        }
        return i2cVar.e + j;
    }

    public static ko8 c1(ko8 ko8Var, int i) {
        ko8 h = ko8Var.h(i);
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
        ko8 ko8Var = this.p0;
        return ko8Var.a.b(ko8Var.b.a);
    }

    @Override
    public final void A0(int i, nz6 nz6Var) {
        r0(bv5.u(nz6Var), i, i + 1);
    }

    @Override
    public final uqc B() {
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
    public final void D0(nz6 nz6Var) {
        N0(bv5.u(nz6Var));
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
    public final mcc G0() {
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
        ko8 ko8Var = this.p0;
        long j = 0;
        if (ko8Var.k.d != ko8Var.b.d) {
            return smc.i0(ko8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = ko8Var.q;
        if (this.p0.k.c()) {
            ko8 ko8Var2 = this.p0;
            ko8Var2.a.g(ko8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        ko8 ko8Var3 = this.p0;
        l2c l2cVar = ko8Var3.a;
        Object obj = ko8Var3.k.a;
        i2c i2cVar = this.o;
        l2cVar.g(obj, i2cVar);
        return smc.i0(j + i2cVar.e);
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
                l2c y0 = y0();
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
    public final void M(mcc mccVar) {
        y1();
        hg3 hg3Var = this.i;
        hg3Var.getClass();
        mcc G0 = G0();
        if (!mccVar.equals(hg3Var.f)) {
            hg3Var.m(mccVar);
        }
        if (!G0.equals(mccVar)) {
            this.m.e(19, new hx3(mccVar, (byte) 10));
        }
    }

    @Override
    public final vz6 M0() {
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
        o7f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            ko8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        l2c y0 = y0();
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
        o7f.f(z);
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
        float h = smc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new h94(h, (byte) 0));
    }

    public final ko8 R0(ko8 ko8Var, int i, List list) {
        l2c l2cVar = ko8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                o67 o67Var = new o67((bi0) list.get(i2), this.q);
                arrayList.add(o67Var);
                arrayList2.add(i2 + i, new o94(o67Var.b, o67Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                op8 op8Var = new op8(arrayList2, this.O);
                ko8 d1 = d1(ko8Var, op8Var, Y0(l2cVar, op8Var, X0(ko8Var), V0(ko8Var)));
                cua cuaVar = this.O;
                erb erbVar = this.l.h;
                w94 w94Var = new w94(arrayList, cuaVar, -1, -9223372036854775807L);
                erbVar.getClass();
                drb d = erb.d();
                d.a = erbVar.a.obtainMessage(18, i, 0, w94Var);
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

    public final vz6 S0() {
        boolean z;
        l2c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        nz6 nz6Var = y0.m(l0(), this.a, 0L).b;
        tz6 a = this.o0.a();
        vz6 vz6Var = nz6Var.d;
        if (vz6Var != null) {
            bv5 bv5Var = vz6Var.L;
            byte[] bArr = vz6Var.k;
            CharSequence charSequence = vz6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = vz6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = vz6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = vz6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = vz6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = vz6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = vz6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = vz6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                o7f.f(z);
                a.h = l;
            }
            xb9 xb9Var = vz6Var.i;
            if (xb9Var != null) {
                a.i = xb9Var;
            }
            xb9 xb9Var2 = vz6Var.j;
            if (xb9Var2 != null) {
                a.j = xb9Var2;
            }
            Uri uri = vz6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, vz6Var.m);
                a.l = vz6Var.l;
            }
            Integer num = vz6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = vz6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = vz6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = vz6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = vz6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = vz6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = vz6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = vz6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = vz6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = vz6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = vz6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = vz6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = vz6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = vz6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = vz6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = vz6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = vz6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = vz6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = vz6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = vz6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = vz6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = vz6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = vz6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!bv5Var.isEmpty()) {
                a.K = bv5.q(bv5Var);
            }
        }
        return new vz6(a);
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
            arrayList.add(this.r.d((nz6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final d94 U() {
        y1();
        return this.p0.f;
    }

    public final jp8 U0(ip8 ip8Var) {
        int X0 = X0(this.p0);
        l2c l2cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        ba4 ba4Var = this.l;
        return new jp8(ba4Var, ip8Var, l2cVar, X0, ba4Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(ko8 ko8Var) {
        c67 c67Var = ko8Var.b;
        long j = ko8Var.c;
        l2c l2cVar = ko8Var.a;
        if (c67Var.c()) {
            Object obj = ko8Var.b.a;
            i2c i2cVar = this.o;
            l2cVar.g(obj, i2cVar);
            if (j == -9223372036854775807L) {
                return smc.i0(l2cVar.m(X0(ko8Var), this.a, 0L).k);
            }
            return smc.i0(j) + smc.i0(i2cVar.e);
        }
        return smc.i0(W0(ko8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(ko8 ko8Var) {
        long j;
        if (ko8Var.a.p()) {
            return smc.T(this.r0);
        }
        if (ko8Var.p) {
            j = ko8Var.l();
        } else {
            j = ko8Var.s;
        }
        if (ko8Var.b.c()) {
            return j;
        }
        l2c l2cVar = ko8Var.a;
        Object obj = ko8Var.b.a;
        i2c i2cVar = this.o;
        l2cVar.g(obj, i2cVar);
        return j + i2cVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(ko8 ko8Var) {
        if (ko8Var.a.p()) {
            return this.q0;
        }
        return ko8Var.a.g(ko8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(l2c l2cVar, op8 op8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!l2cVar.p() && !op8Var.p()) {
            Pair i3 = l2cVar.i(this.a, this.o, i, smc.T(j));
            Object obj = i3.first;
            if (op8Var.b(obj) != -1) {
                return i3;
            }
            int T = ba4.T(this.a, this.o, this.H, this.I, obj, l2cVar, op8Var);
            if (T != -1) {
                k2c k2cVar = this.a;
                op8Var.m(T, k2cVar, 0L);
                return e1(op8Var, T, smc.i0(k2cVar.k));
            }
            return e1(op8Var, -1, -9223372036854775807L);
        }
        if (l2cVar.p() || !op8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(op8Var, i2, j2);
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
        ko8 ko8Var = this.p0;
        if (ko8Var.e != 1) {
            return;
        }
        ko8 f = ko8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        ko8 c1 = c1(f, i);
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
        l2c y0 = y0();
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
    public final void b(lo8 lo8Var) {
        y1();
        if (this.p0.o.equals(lo8Var)) {
            return;
        }
        ko8 g = this.p0.g(lo8Var);
        this.J++;
        this.l.h.c(4, lo8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        y1();
        if (j()) {
            ko8 ko8Var = this.p0;
            if (ko8Var.k.equals(ko8Var.b)) {
                return smc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        l2c y0 = y0();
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
        b(new lo8(f, e().b));
    }

    @Override
    public final boolean c0() {
        l2c y0 = y0();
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
        l2c y0 = y0();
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

    public final ko8 d1(ko8 ko8Var, l2c l2cVar, Pair pair) {
        boolean z;
        c67 c67Var;
        ecc eccVar;
        ncc nccVar;
        List list;
        int i;
        long j;
        if (!l2cVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        o7f.f(z);
        l2c l2cVar2 = ko8Var.a;
        long V0 = V0(ko8Var);
        ko8 j2 = ko8Var.j(l2cVar);
        if (l2cVar.p()) {
            c67 c67Var2 = ko8.u;
            long T = smc.T(this.r0);
            ecc eccVar2 = ecc.d;
            ncc nccVar2 = this.b;
            zu5 zu5Var = bv5.b;
            ko8 c = j2.d(c67Var2, T, T, T, 0L, eccVar2, nccVar2, li9.e).c(c67Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = smc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            c67Var = new c67(pair.first);
        } else {
            c67Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = smc.T(V0);
        if (!l2cVar2.p()) {
            T2 -= l2cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == l2cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = l2cVar.b(j2.k.a);
                if (b != -1 && l2cVar.f(b, this.o, false).c == l2cVar.g(c67Var.a, this.o).c) {
                    return j2;
                }
                l2cVar.g(c67Var.a, this.o);
                boolean c2 = c67Var.c();
                i2c i2cVar = this.o;
                if (c2) {
                    j = i2cVar.a(c67Var.b, c67Var.c);
                } else {
                    j = i2cVar.d;
                }
                c67 c67Var3 = c67Var;
                ko8 c3 = j2.d(c67Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(c67Var3);
                c3.q = j;
                return c3;
            }
            c67 c67Var4 = c67Var;
            o7f.p(!c67Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            ko8 d = j2.d(c67Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        c67 c67Var5 = c67Var;
        o7f.p(!c67Var5.c());
        if (!equals) {
            eccVar = ecc.d;
            nccVar = this.b;
            zu5 zu5Var2 = bv5.b;
            list = li9.e;
        } else {
            eccVar = j2.h;
            nccVar = j2.i;
            list = j2.j;
        }
        ko8 c4 = j2.d(c67Var5, longValue, longValue, longValue, 0L, eccVar, nccVar, list).c(c67Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final lo8 e() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(l2c l2cVar, int i, long j) {
        if (l2cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= l2cVar.o()) {
            i = l2cVar.a(this.I);
            j = smc.i0(l2cVar.m(i, this.a, 0L).k);
        }
        return l2cVar.i(this.a, this.o, i, smc.T(j));
    }

    @Override
    public final void f() {
        V(false);
    }

    @Override
    public final pcc f0() {
        y1();
        return (pcc) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        lwa lwaVar = this.Z;
        if (i == lwaVar.a && i2 == lwaVar.b) {
            return;
        }
        this.Z = new lwa(i, i2);
        wg2 wg2Var = this.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new vm0(i, i2, (byte) 1));
        m1(2, 14, new lwa(i, i2));
    }

    @Override
    public final void g(long j) {
        k1(j);
    }

    @Override
    public final vz6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        nqd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + smc.a + "] [" + oz6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.a(false);
        q94 q94Var = this.E;
        if (q94Var != null && Build.VERSION.SDK_INT >= 34) {
            q94Var.a();
        }
        za0 za0Var = this.D;
        ((erb) za0Var.f).f();
        ((r94) za0Var.a).p0((j40) za0Var.b);
        ba4 ba4Var = this.l;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            ba4Var.a0 = true;
            eu2 eu2Var = new eu2(ba4Var.F);
            ba4Var.h.c(7, eu2Var).b();
            z = eu2Var.c(ba4Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new wu3((byte) 17));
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
        ko8 ko8Var = this.p0;
        if (ko8Var.p) {
            ko8Var = ko8Var.a();
            this.p0 = ko8Var;
        }
        ko8 c1 = c1(ko8Var, 1);
        this.p0 = c1;
        ko8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        zc3 zc3Var2 = this.s;
        erb erbVar = zc3Var2.n;
        erbVar.getClass();
        erbVar.e(new pe2(zc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = i73.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            ko8 ko8Var2 = this.p0;
            if (ko8Var2.a.b(ko8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            ko8 ko8Var3 = this.p0;
            o7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", ko8Var3.b.a, ko8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (j()) {
            ko8 ko8Var = this.p0;
            c67 c67Var = ko8Var.b;
            l2c l2cVar = ko8Var.a;
            Object obj = c67Var.a;
            i2c i2cVar = this.o;
            l2cVar.g(obj, i2cVar);
            return smc.i0(i2cVar.a(c67Var.b, c67Var.c));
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

    public final ko8 h1(ko8 ko8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(ko8Var);
        long V0 = V0(ko8Var);
        l2c l2cVar = ko8Var.a;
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
        cua cuaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = cuaVar.b;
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
        this.O = new cua(iArr2, new Random(cuaVar.a.nextLong()));
        op8 op8Var = new op8(arrayList, this.O);
        ko8 d1 = d1(ko8Var, op8Var, Y0(l2cVar, op8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (ba4.T(this.a, this.o, this.H, this.I, ko8Var.b.a, l2cVar, op8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        cua cuaVar2 = this.O;
        erb erbVar = this.l.h;
        erbVar.getClass();
        drb d = erb.d();
        d.a = erbVar.a.obtainMessage(20, i, i2, cuaVar2);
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
        xe6 xe6Var = this.m;
        if (!equals) {
            this.a0 = y00Var;
            m1(1, 3, y00Var);
            xe6Var.c(20, new hx3(y00Var, (byte) 9));
        }
        y00 y00Var2 = this.a0;
        erb erbVar = this.l.h;
        erbVar.getClass();
        drb d = erb.d();
        d.a = erbVar.a.obtainMessage(31, z ? 1 : 0, 0, y00Var2);
        d.b();
        xe6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        m94 m94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != m94Var) {
                nqd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(m94Var);
            this.V = null;
        }
    }

    @Override
    public final boolean j() {
        y1();
        return this.p0.b.c();
    }

    @Override
    public final void j0(vz6 vz6Var) {
        y1();
        vz6Var.getClass();
        if (vz6Var.equals(this.R)) {
            return;
        }
        this.R = vz6Var;
        this.m.e(15, new i94(this, (byte) 3));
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
            o7f.f(z2);
            l2c l2cVar = this.p0.a;
            if (!l2cVar.p() && i >= l2cVar.o()) {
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
                nqd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                y94 y94Var = new y94(this.p0);
                y94Var.a(1);
                r94 r94Var = this.k.b;
                r94Var.j.e(new a34(r94Var, y94Var, (byte) 7));
                return;
            }
            ko8 ko8Var = this.p0;
            int i2 = ko8Var.e;
            if (i2 == 3 || (i2 == 4 && !l2cVar.p())) {
                ko8Var = this.p0.h(2);
            }
            int l0 = l0();
            ko8 d1 = d1(ko8Var, l2cVar, e1(l2cVar, i, j));
            this.l.h.c(3, new aa4(l2cVar, i, smc.T(j))).b();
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
        l2c y0 = y0();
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
        l2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        k2c k2cVar = this.a;
        if (y0.m(l0, k2cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (smc.E(k2cVar.f) - k2cVar.e) - Y();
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
                jp8 U0 = U0(ei0Var);
                o7f.p(!U0.f);
                U0.c = i2;
                o7f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                jp8 U02 = U0(ei0Var2);
                o7f.p(!U02.f);
                U02.c = i2;
                o7f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        y1();
        return smc.i0(W0(this.p0));
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 3);
            xe6 xe6Var = this.m;
            xe6Var.c(8, teVar);
            u1();
            xe6Var.b();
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
        return smc.i0(this.p0.r);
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
            o67 o67Var = new o67((bi0) list.get(i3), this.q);
            arrayList2.add(o67Var);
            arrayList.add(i3, new o94(o67Var.b, o67Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        op8 op8Var = new op8(arrayList, this.O);
        boolean p = op8Var.p();
        int i4 = op8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = op8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = n;
        } else {
            i2 = i;
            j2 = j;
        }
        ko8 d1 = d1(this.p0, op8Var, e1(op8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!op8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        ko8 c1 = c1(d1, i5);
        this.l.h.c(17, new w94(arrayList2, this.O, i2, smc.T(j2))).b();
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
    public final void p0(yo8 yo8Var) {
        boolean z;
        y1();
        yo8Var.getClass();
        xe6 xe6Var = this.m;
        if (xe6Var.i) {
            if (Thread.currentThread() == xe6Var.a) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = xe6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            we6 we6Var = (we6) it.next();
            if (we6Var.a.equals(yo8Var)) {
                ve6 ve6Var = xe6Var.c;
                we6Var.d = true;
                if (ve6Var != null && we6Var.c) {
                    we6Var.c = false;
                    ve6Var.e(we6Var.a, we6Var.b.f());
                }
                copyOnWriteArraySet.remove(we6Var);
            }
        }
    }

    public final void p1(b8a b8aVar) {
        y1();
        if (b8aVar == null) {
            b8aVar = b8a.f;
        }
        if (!this.N.equals(b8aVar)) {
            this.N = b8aVar;
            this.l.h.c(5, b8aVar).b();
        }
    }

    @Override
    public final wo8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(nz6 nz6Var) {
        N0(bv5.u(nz6Var));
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
        ba4 ba4Var = this.l;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            eu2 eu2Var = new eu2(ba4Var.F);
            ba4Var.h.c(30, new Pair(surface, eu2Var)).b();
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
            t1(new d94(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(nz6 nz6Var, long j) {
        T(bv5.u(nz6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        x2c x2cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((o94) arrayList.get(i3)).b.k.a((nz6) list.get(i3 - i))) {
                }
            }
            this.J++;
            erb erbVar = this.l.h;
            erbVar.getClass();
            drb d = erb.d();
            d.a = erbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                o94 o94Var = (o94) arrayList.get(i4);
                l2c l2cVar = o94Var.c;
                nz6 nz6Var = (nz6) list.get(i4 - i);
                if (l2cVar instanceof x2c) {
                    x2cVar = new x2c(((x2c) l2cVar).e, nz6Var);
                } else {
                    x2cVar = new x2c(l2cVar, nz6Var);
                }
                o94Var.c = x2cVar;
            }
            w1(this.p0.j(new op8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        ko8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            nqd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        zu5 zu5Var = bv5.b;
        this.e0 = new i73(this.p0.s, li9.e);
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
        o7f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            l2c y0 = y0();
            this.J++;
            smc.S(i, min, min2, arrayList);
            cua cuaVar = this.O;
            cuaVar.getClass();
            this.O = cuaVar;
            op8 op8Var = new op8(arrayList, this.O);
            ko8 ko8Var = this.p0;
            ko8 d1 = d1(ko8Var, op8Var, Y0(y0, op8Var, X0(ko8Var), V0(this.p0)));
            cua cuaVar2 = this.O;
            ba4 ba4Var = this.l;
            ba4Var.getClass();
            ba4Var.h.c(19, new x94(i, min, min2, cuaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(d94 d94Var) {
        ko8 ko8Var = this.p0;
        ko8 c = ko8Var.c(ko8Var.b);
        c.q = c.s;
        c.r = 0L;
        ko8 c1 = c1(c, 1);
        if (d94Var != null) {
            c1 = c1.f(d94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final nz6 u() {
        l2c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        l2c y0 = y0();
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
        wo8 wo8Var = this.P;
        String str = smc.a;
        r94 r94Var = this.f;
        boolean j = r94Var.j();
        boolean c0 = r94Var.c0();
        boolean b1 = r94Var.b1();
        boolean a1 = r94Var.a1();
        boolean P0 = r94Var.P0();
        boolean u0 = r94Var.u0();
        boolean p = r94Var.y0().p();
        vo8 vo8Var = new vo8();
        vo8Var.a.c(this.c.a);
        boolean z7 = !j;
        vo8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !j) {
            z = true;
        } else {
            z = false;
        }
        vo8Var.a(5, z);
        if (b1 && !j) {
            z2 = true;
        } else {
            z2 = false;
        }
        vo8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !j)) {
            z3 = true;
        } else {
            z3 = false;
        }
        vo8Var.a(7, z3);
        if (a1 && !j) {
            z4 = true;
        } else {
            z4 = false;
        }
        vo8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !j)) {
            z5 = true;
        } else {
            z5 = false;
        }
        vo8Var.a(9, z5);
        vo8Var.a(10, z7);
        if (c0 && !j) {
            z6 = true;
        } else {
            z6 = false;
        }
        vo8Var.a(11, z6);
        if (c0 && !j) {
            z8 = true;
        }
        vo8Var.a(12, z8);
        wo8 b = vo8Var.b();
        this.P = b;
        if (!b.equals(wo8Var)) {
            this.m.c(13, new i94(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            j94 j94Var = new j94((byte) 0, z);
            xe6 xe6Var = this.m;
            xe6Var.c(9, j94Var);
            u1();
            xe6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        ko8 ko8Var = this.p0;
        int i3 = ko8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (ko8Var.l == z && i3 == i2 && ko8Var.m == i) {
            return;
        }
        this.J++;
        if (ko8Var.p) {
            ko8Var = ko8Var.a();
        }
        ko8 e = ko8Var.e(i, i2, z);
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
        String str = smc.a;
        long d = g4f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return smc.i(j1f.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final ko8 ko8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        nz6 nz6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        nz6 nz6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        nz6 nz6Var3;
        Object obj4;
        long j5;
        boolean z5;
        ko8 ko8Var2 = this.p0;
        this.p0 = ko8Var;
        if (!ko8Var.a.p()) {
            if (ko8Var.a.b(ko8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            o7f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ko8Var.b.a, ko8Var.a.getClass().getName(), Integer.valueOf(ko8Var.a.o())), z5);
        }
        boolean equals = ko8Var2.a.equals(ko8Var.a);
        k2c k2cVar = this.a;
        i2c i2cVar = this.o;
        l2c l2cVar = ko8Var2.a;
        c67 c67Var = ko8Var2.b;
        l2c l2cVar2 = ko8Var.a;
        c67 c67Var2 = ko8Var.b;
        if (l2cVar2.p() && l2cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (l2cVar2.p() != l2cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!l2cVar.m(l2cVar.g(c67Var.a, i2cVar).c, k2cVar, 0L).a.equals(l2cVar2.m(l2cVar2.g(c67Var2.a, i2cVar).c, k2cVar, 0L).a)) {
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
                    vrb.a();
                    return;
                }
            } else if (z && i2 == 0 && c67Var.d < c67Var2.d) {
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
            if (!ko8Var.a.p()) {
                nz6Var = ko8Var.a.m(ko8Var.a.g(ko8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                nz6Var = null;
            }
            this.o0 = vz6.M;
        } else {
            nz6Var = null;
        }
        if (booleanValue || !ko8Var2.j.equals(ko8Var.j)) {
            tz6 a = this.o0.a();
            List list = ko8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                nm7 nm7Var = (nm7) list.get(i12);
                int i13 = i4;
                while (true) {
                    lm7[] lm7VarArr = nm7Var.a;
                    if (i13 < lm7VarArr.length) {
                        lm7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new vz6(a);
        }
        vz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (ko8Var2.l != ko8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (ko8Var2.e != ko8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (ko8Var2.g != ko8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new c61(ko8Var, i));
        }
        if (z) {
            i2c i2cVar2 = new i2c();
            if (!ko8Var2.a.p()) {
                Object obj5 = ko8Var2.b.a;
                ko8Var2.a.g(obj5, i2cVar2);
                int i14 = i2cVar2.c;
                int b = ko8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = ko8Var2.a.m(i14, this.a, 0L).a;
                nz6Var2 = this.a.b;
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
                nz6Var2 = null;
                obj2 = null;
            }
            c67 c67Var3 = ko8Var2.b;
            if (i2 == 0) {
                boolean c = c67Var3.c();
                c67 c67Var4 = ko8Var2.b;
                if (c) {
                    j4 = i2cVar2.a(c67Var4.b, c67Var4.c);
                    Z0 = Z0(ko8Var2);
                } else if (c67Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = i2cVar2.e;
                    j3 = i2cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (c67Var3.c()) {
                j4 = ko8Var2.s;
                Z0 = Z0(ko8Var2);
            } else {
                j2 = i2cVar2.e;
                j3 = ko8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = smc.i0(j4);
            long i02 = smc.i0(Z0);
            c67 c67Var5 = ko8Var2.b;
            zo8 zo8Var = new zo8(obj, i10, nz6Var2, obj2, i11, i0, i02, c67Var5.b, c67Var5.c);
            k2c k2cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                ko8 ko8Var3 = this.p0;
                Object obj6 = ko8Var3.b.a;
                ko8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, k2cVar2, 0L).a;
                nz6Var3 = k2cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                nz6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = smc.i0(j);
            if (this.p0.b.c()) {
                j5 = smc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            c67 c67Var6 = this.p0.b;
            this.m.c(11, new k94(i2, zo8Var, new zo8(obj3, l0, nz6Var3, obj4, i15, i03, j5, c67Var6.b, c67Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qh(nz6Var, intValue, (byte) 7));
        }
        if (ko8Var2.f != ko8Var.f) {
            this.m.c(10, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
            if (ko8Var.f != null) {
                this.m.c(10, new ue6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        ko8 ko8Var4 = ko8Var;
                        yo8 yo8Var = (yo8) obj8;
                        switch (b2) {
                            case 0:
                                yo8Var.f(ko8Var4.g);
                                yo8Var.o(ko8Var4.g);
                                return;
                            case 1:
                                yo8Var.H(ko8Var4.e, ko8Var4.l);
                                return;
                            case 2:
                                yo8Var.t(ko8Var4.e);
                                return;
                            case 3:
                                yo8Var.p(ko8Var4.m, ko8Var4.l);
                                return;
                            case 4:
                                yo8Var.c(ko8Var4.n);
                                return;
                            case 5:
                                yo8Var.P(ko8Var4.m());
                                return;
                            case 6:
                                yo8Var.J(ko8Var4.o);
                                return;
                            case 7:
                                yo8Var.E(ko8Var4.f);
                                return;
                            case 8:
                                yo8Var.F(ko8Var4.f);
                                return;
                            default:
                                yo8Var.z((pcc) ko8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        ncc nccVar = ko8Var2.i;
        ncc nccVar2 = ko8Var.i;
        if (nccVar != nccVar2) {
            hg3 hg3Var = this.i;
            hg3Var.getClass();
            hg3Var.c = (ty4) nccVar2.f;
            this.m.c(2, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new hx3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || ko8Var2.m != ko8Var.m) {
            this.m.c(5, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ko8Var2.n != ko8Var.n) {
            this.m.c(6, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ko8Var2.m() != ko8Var.m()) {
            this.m.c(7, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!ko8Var2.o.equals(ko8Var.o)) {
            this.m.c(12, new ue6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ko8 ko8Var4 = ko8Var;
                    yo8 yo8Var = (yo8) obj8;
                    switch (b2) {
                        case 0:
                            yo8Var.f(ko8Var4.g);
                            yo8Var.o(ko8Var4.g);
                            return;
                        case 1:
                            yo8Var.H(ko8Var4.e, ko8Var4.l);
                            return;
                        case 2:
                            yo8Var.t(ko8Var4.e);
                            return;
                        case 3:
                            yo8Var.p(ko8Var4.m, ko8Var4.l);
                            return;
                        case 4:
                            yo8Var.c(ko8Var4.n);
                            return;
                        case 5:
                            yo8Var.P(ko8Var4.m());
                            return;
                        case 6:
                            yo8Var.J(ko8Var4.o);
                            return;
                        case 7:
                            yo8Var.E(ko8Var4.f);
                            return;
                        case 8:
                            yo8Var.F(ko8Var4.f);
                            return;
                        default:
                            yo8Var.z((pcc) ko8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (ko8Var2.p != ko8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((m94) it.next()).a.x1();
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
        vv5 vv5Var = this.A;
        hzc hzcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    vrb.a();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                hzcVar.b(z);
                vv5Var.a(s());
                return;
            }
        }
        hzcVar.b(false);
        vv5Var.a(false);
    }

    @Override
    public final void y(yo8 yo8Var) {
        yo8Var.getClass();
        this.m.a(yo8Var);
    }

    @Override
    public final l2c y0() {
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
            String str = smc.a;
            Locale locale = Locale.US;
            String k = o40.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                nqd.g("ExoPlayerImpl", k, illegalStateException);
                this.g0 = true;
                return;
            }
            vrb.b(k);
        }
    }

    @Override
    public final long z() {
        l2c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return smc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
