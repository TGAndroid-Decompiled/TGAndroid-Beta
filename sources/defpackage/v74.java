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
public final class v74 implements oi8 {
    public final er5 A;
    public final short B;
    public final sv4 C;
    public final qa0 D;
    public final u74 E;
    public final nz6 F;
    public final nz6 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final xx9 M;
    public t1a N;
    public kna O;
    public ki8 P;
    public lv6 Q;
    public lv6 R;
    public np4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public lpa Z;
    public final bvb a;
    public o00 a0;
    public final e5c b;
    public float b0;
    public final ki8 c;
    public float c0;
    public final us2 d;
    public boolean d0;
    public final Context e;
    public u53 e0;
    public final v74 f;
    public final boolean f0;
    public final vh0[] g;
    public boolean g0;
    public final vh0[] h;
    public final int h0;
    public final ue3 i;
    public boolean i0;
    public final xjb j;
    public final fg3 j0;
    public final m74 k;
    public ijc k0;
    public final f84 l;
    public final short l0;
    public final ca6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final zub o;
    public lv6 o0;
    public final ArrayList p;
    public yh8 p0;
    public final boolean q;
    public int q0;
    public final r17 r;
    public long r0;
    public final mb3 s;
    public vf2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final tb3 u;
    public final vjb v;
    public final q74 w;
    public final r74 x;
    public final bj4 y;
    public final urc z;

    static {
        ev6.a("media3.exoplayer");
    }

    public v74(j74 j74Var) {
        boolean z;
        int i;
        byte b;
        v74 v74Var;
        boolean z2;
        u74 u74Var;
        v74 obj = new Object();
        obj.a = new bvb();
        obj.t0 = new ArrayList();
        obj.d = new us2();
        try {
            rid.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ifc.a + "]");
            Context context = j74Var.a;
            vjb vjbVar = j74Var.b;
            obj.e = context.getApplicationContext();
            j74Var.h.getClass();
            obj.s = new mb3(vjbVar);
            obj.h0 = j74Var.j;
            obj.a0 = j74Var.k;
            obj.Y = j74Var.l;
            obj.d0 = false;
            obj.B = j74Var.u;
            q74 q74Var = new q74(obj);
            obj.w = q74Var;
            obj.x = new Object();
            vh0[] d = ((wd3) j74Var.c.get()).d(new Handler(j74Var.i), q74Var, q74Var, q74Var, q74Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            obj.h = new vh0[d.length];
            int i2 = 0;
            while (true) {
                vh0[] vh0VarArr = obj.h;
                if (i2 >= vh0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                vh0VarArr[i2] = null;
                i2++;
            }
            ue3 ue3Var = (ue3) j74Var.e.get();
            obj.i = ue3Var;
            obj.r = (r17) j74Var.d.get();
            tb3 d2 = tb3.d(j74Var.g.b);
            obj.u = d2;
            obj.q = j74Var.m;
            obj.N = j74Var.n;
            obj.l0 = j74Var.p;
            obj.m0 = j74Var.q;
            obj.n0 = j74Var.r;
            obj.M = j74Var.o;
            Looper looper = j74Var.i;
            obj.t = looper;
            obj.v = vjbVar;
            obj.f = obj;
            obj.m = new ca6(new CopyOnWriteArraySet(), looper, looper.getThread(), vjbVar, new et3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new kna();
            vh0[] vh0VarArr2 = obj.g;
            e5c e5cVar = new e5c(new id9[vh0VarArr2.length], new h84[vh0VarArr2.length], g5c.b, null);
            obj.b = e5cVar;
            obj.o = new zub();
            ji8 ji8Var = new ji8();
            ji8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            ue3Var.getClass();
            ji8Var.a(29, true);
            ki8 b3 = ji8Var.b();
            obj.c = b3;
            ji8 ji8Var2 = new ji8();
            n41 n41Var = ji8Var2.a;
            n41Var.c(b3.a);
            n41Var.b(4);
            n41Var.b(10);
            obj.P = ji8Var2.b();
            obj.j = vjbVar.a(looper, null);
            m74 m74Var = new m74(obj, (byte) 0);
            obj.k = m74Var;
            obj.p0 = yh8.k(e5cVar);
            obj.s.W(obj, looper);
            ti8 ti8Var = new ti8(j74Var.B);
            f84 f84Var = new f84(obj.e, obj.g, obj.h, ue3Var, e5cVar, (md3) j74Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, j74Var.s, j74Var.t, j74Var.C, looper, vjbVar, m74Var, ti8Var, obj.x, j74Var.D);
            xjb xjbVar = f84Var.h;
            obj.l = f84Var;
            Looper looper2 = f84Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            lv6 lv6Var = lv6.M;
            obj.Q = lv6Var;
            obj.R = lv6Var;
            obj.o0 = lv6Var;
            obj.q0 = -1;
            obj.e0 = u53.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = j74Var.z;
                    xjb a = vjbVar.a(f84Var.r, null);
                    i = i3;
                    b = 1;
                    lh lhVar = new lh(context2, z3, (Object) obj, ti8Var, (byte) 17);
                    v74Var = obj;
                    a.e(lhVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                v74Var = obj;
            }
            v74 v74Var2 = v74Var;
            try {
                sv4 sv4Var = new sv4((Object) 0, looper2, looper, vjbVar, new m74(v74Var, b));
                v74Var2.C = sv4Var;
                sv4Var.m(new zw3(v74Var2, (byte) 10));
                Context context3 = j74Var.a;
                Looper looper3 = j74Var.i;
                q74 q74Var2 = v74Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = vjbVar.a(looper2, null);
                obj2.c = new p00(obj2, vjbVar.a(looper3, null), q74Var2);
                v74Var2.y = obj2;
                obj2.G();
                if (j74Var.v != Integer.MAX_VALUE && j74Var.w != Integer.MAX_VALUE && j74Var.x != Integer.MAX_VALUE && j74Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                urc urcVar = new urc(context, looper2, vjbVar);
                v74Var2.z = urcVar;
                if (urcVar.a != z2) {
                    urcVar.a = z2;
                    urcVar.b(z2, urcVar.b);
                }
                v74Var2.A = new er5(context, looper2, vjbVar);
                v74Var2.j0 = fg3.c;
                v74Var2.k0 = ijc.d;
                v74Var2.Z = lpa.c;
                if (i >= 34) {
                    u74Var = new u74(v74Var2, context);
                } else {
                    u74Var = null;
                }
                v74Var2.E = u74Var;
                v74Var2.F = new nz6((byte) 25);
                v74Var2.G = new nz6((byte) 25);
                obj = v74Var2;
                obj.D = new qa0(obj, v74Var2.w, v74Var2.v, j74Var.v, j74Var.w, j74Var.x, j74Var.y);
                xjbVar.c(38, obj.M).b();
                o00 o00Var = obj.a0;
                xjbVar.getClass();
                wjb d3 = xjb.d();
                d3.a = xjbVar.a.obtainMessage(31, 0, 0, o00Var);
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
                obj = v74Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(yh8 yh8Var) {
        bvb bvbVar = new bvb();
        zub zubVar = new zub();
        yh8Var.a.g(yh8Var.b.a, zubVar);
        long j = yh8Var.c;
        if (j == -9223372036854775807L) {
            return yh8Var.a.m(zubVar.c, bvbVar, 0L).k;
        }
        return zubVar.e + j;
    }

    public static yh8 c1(yh8 yh8Var, int i) {
        yh8 h = yh8Var.h(i);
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
        yh8 yh8Var = this.p0;
        return yh8Var.a.b(yh8Var.b.a);
    }

    @Override
    public final void A0(int i, dv6 dv6Var) {
        r0(kq5.u(dv6Var), i, i + 1);
    }

    @Override
    public final ijc B() {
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
    public final void D0(dv6 dv6Var) {
        N0(kq5.u(dv6Var));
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
    public final d5c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final fg3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        yh8 yh8Var = this.p0;
        long j = 0;
        if (yh8Var.k.d != yh8Var.b.d) {
            return ifc.i0(yh8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = yh8Var.q;
        if (this.p0.k.c()) {
            yh8 yh8Var2 = this.p0;
            yh8Var2.a.g(yh8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        yh8 yh8Var3 = this.p0;
        cvb cvbVar = yh8Var3.a;
        Object obj = yh8Var3.k.a;
        zub zubVar = this.o;
        cvbVar.g(obj, zubVar);
        return ifc.i0(j + zubVar.e);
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
                cvb y0 = y0();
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
    public final void M(d5c d5cVar) {
        y1();
        ue3 ue3Var = this.i;
        ue3Var.getClass();
        d5c G0 = G0();
        if (!d5cVar.equals(ue3Var.f)) {
            ue3Var.m(d5cVar);
        }
        if (!G0.equals(d5cVar)) {
            this.m.e(19, new ks3(d5cVar, (byte) 12));
        }
    }

    @Override
    public final lv6 M0() {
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
        kze.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            yh8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        cvb y0 = y0();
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
        kze.f(z);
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
        float h = ifc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new qc(h, (byte) 2));
    }

    public final yh8 R0(yh8 yh8Var, int i, List list) {
        cvb cvbVar = yh8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                e27 e27Var = new e27((sh0) list.get(i2), this.q);
                arrayList.add(e27Var);
                arrayList2.add(i2 + i, new s74(e27Var.b, e27Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                dj8 dj8Var = new dj8(arrayList2, this.O);
                yh8 d1 = d1(yh8Var, dj8Var, Y0(cvbVar, dj8Var, X0(yh8Var), V0(yh8Var)));
                kna knaVar = this.O;
                xjb xjbVar = this.l.h;
                a84 a84Var = new a84(arrayList, knaVar, -1, -9223372036854775807L);
                xjbVar.getClass();
                wjb d = xjb.d();
                d.a = xjbVar.a.obtainMessage(18, i, 0, a84Var);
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

    public final lv6 S0() {
        boolean z;
        cvb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        dv6 dv6Var = y0.m(l0(), this.a, 0L).b;
        jv6 a = this.o0.a();
        lv6 lv6Var = dv6Var.d;
        if (lv6Var != null) {
            kq5 kq5Var = lv6Var.L;
            byte[] bArr = lv6Var.k;
            CharSequence charSequence = lv6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = lv6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = lv6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = lv6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = lv6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = lv6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = lv6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = lv6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                kze.f(z);
                a.h = l;
            }
            h59 h59Var = lv6Var.i;
            if (h59Var != null) {
                a.i = h59Var;
            }
            h59 h59Var2 = lv6Var.j;
            if (h59Var2 != null) {
                a.j = h59Var2;
            }
            Uri uri = lv6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, lv6Var.m);
                a.l = lv6Var.l;
            }
            Integer num = lv6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = lv6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = lv6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = lv6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = lv6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = lv6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = lv6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = lv6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = lv6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = lv6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = lv6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = lv6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = lv6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = lv6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = lv6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = lv6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = lv6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = lv6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = lv6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = lv6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = lv6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = lv6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = lv6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!kq5Var.isEmpty()) {
                a.K = kq5.q(kq5Var);
            }
        }
        return new lv6(a);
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
            arrayList.add(this.r.d((dv6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final i74 U() {
        y1();
        return this.p0.f;
    }

    public final xi8 U0(wi8 wi8Var) {
        int X0 = X0(this.p0);
        cvb cvbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        f84 f84Var = this.l;
        return new xi8(f84Var, wi8Var, cvbVar, X0, f84Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(yh8 yh8Var) {
        s17 s17Var = yh8Var.b;
        long j = yh8Var.c;
        cvb cvbVar = yh8Var.a;
        if (s17Var.c()) {
            Object obj = yh8Var.b.a;
            zub zubVar = this.o;
            cvbVar.g(obj, zubVar);
            if (j == -9223372036854775807L) {
                return ifc.i0(cvbVar.m(X0(yh8Var), this.a, 0L).k);
            }
            return ifc.i0(j) + ifc.i0(zubVar.e);
        }
        return ifc.i0(W0(yh8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(yh8 yh8Var) {
        long j;
        if (yh8Var.a.p()) {
            return ifc.T(this.r0);
        }
        if (yh8Var.p) {
            j = yh8Var.l();
        } else {
            j = yh8Var.s;
        }
        if (yh8Var.b.c()) {
            return j;
        }
        cvb cvbVar = yh8Var.a;
        Object obj = yh8Var.b.a;
        zub zubVar = this.o;
        cvbVar.g(obj, zubVar);
        return j + zubVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(yh8 yh8Var) {
        if (yh8Var.a.p()) {
            return this.q0;
        }
        return yh8Var.a.g(yh8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(cvb cvbVar, dj8 dj8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!cvbVar.p() && !dj8Var.p()) {
            Pair i3 = cvbVar.i(this.a, this.o, i, ifc.T(j));
            Object obj = i3.first;
            if (dj8Var.b(obj) != -1) {
                return i3;
            }
            int T = f84.T(this.a, this.o, this.H, this.I, obj, cvbVar, dj8Var);
            if (T != -1) {
                bvb bvbVar = this.a;
                dj8Var.m(T, bvbVar, 0L);
                return e1(dj8Var, T, ifc.i0(bvbVar.k));
            }
            return e1(dj8Var, -1, -9223372036854775807L);
        }
        if (cvbVar.p() || !dj8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(dj8Var, i2, j2);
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
        yh8 yh8Var = this.p0;
        if (yh8Var.e != 1) {
            return;
        }
        yh8 f = yh8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        yh8 c1 = c1(f, i);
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
        cvb y0 = y0();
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
            yh8 yh8Var = this.p0;
            if (yh8Var.k.equals(yh8Var.b)) {
                return ifc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        cvb y0 = y0();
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
    public final void c(zh8 zh8Var) {
        y1();
        if (this.p0.o.equals(zh8Var)) {
            return;
        }
        yh8 g = this.p0.g(zh8Var);
        this.J++;
        this.l.h.c(4, zh8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        cvb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new zh8(f, f().b));
    }

    @Override
    public final void d0() {
        int e;
        cvb y0 = y0();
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

    public final yh8 d1(yh8 yh8Var, cvb cvbVar, Pair pair) {
        boolean z;
        s17 s17Var;
        v4c v4cVar;
        e5c e5cVar;
        List list;
        int i;
        long j;
        if (!cvbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        kze.f(z);
        cvb cvbVar2 = yh8Var.a;
        long V0 = V0(yh8Var);
        yh8 j2 = yh8Var.j(cvbVar);
        if (cvbVar.p()) {
            s17 s17Var2 = yh8.u;
            long T = ifc.T(this.r0);
            v4c v4cVar2 = v4c.d;
            e5c e5cVar2 = this.b;
            iq5 iq5Var = kq5.b;
            yh8 c = j2.d(s17Var2, T, T, T, 0L, v4cVar2, e5cVar2, bc9.e).c(s17Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = ifc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            s17Var = new s17(pair.first);
        } else {
            s17Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = ifc.T(V0);
        if (!cvbVar2.p()) {
            T2 -= cvbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == cvbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = cvbVar.b(j2.k.a);
                if (b != -1 && cvbVar.f(b, this.o, false).c == cvbVar.g(s17Var.a, this.o).c) {
                    return j2;
                }
                cvbVar.g(s17Var.a, this.o);
                boolean c2 = s17Var.c();
                zub zubVar = this.o;
                if (c2) {
                    j = zubVar.a(s17Var.b, s17Var.c);
                } else {
                    j = zubVar.d;
                }
                s17 s17Var3 = s17Var;
                yh8 c3 = j2.d(s17Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(s17Var3);
                c3.q = j;
                return c3;
            }
            s17 s17Var4 = s17Var;
            kze.p(!s17Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            yh8 d = j2.d(s17Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        s17 s17Var5 = s17Var;
        kze.p(!s17Var5.c());
        if (!equals) {
            v4cVar = v4c.d;
            e5cVar = this.b;
            iq5 iq5Var2 = kq5.b;
            list = bc9.e;
        } else {
            v4cVar = j2.h;
            e5cVar = j2.i;
            list = j2.j;
        }
        yh8 c4 = j2.d(s17Var5, longValue, longValue, longValue, 0L, v4cVar, e5cVar, list).c(s17Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean e() {
        y1();
        return this.p0.g;
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(cvb cvbVar, int i, long j) {
        if (cvbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= cvbVar.o()) {
            i = cvbVar.a(this.I);
            j = ifc.i0(cvbVar.m(i, this.a, 0L).k);
        }
        return cvbVar.i(this.a, this.o, i, ifc.T(j));
    }

    @Override
    public final zh8 f() {
        y1();
        return this.p0.o;
    }

    @Override
    public final g5c f0() {
        y1();
        return (g5c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        lpa lpaVar = this.Z;
        if (i == lpaVar.a && i2 == lpaVar.b) {
            return;
        }
        this.Z = new lpa(i, i2);
        vf2 vf2Var = this.s0;
        if (vf2Var != null) {
            vf2Var.execute(new bu(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new mm0(i, i2, (byte) 1));
        m1(2, 14, new lpa(i, i2));
    }

    @Override
    public final void g(long j) {
        k1(j);
    }

    @Override
    public final lv6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        rid.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ifc.a + "] [" + ev6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.c(false);
        u74 u74Var = this.E;
        if (u74Var != null && Build.VERSION.SDK_INT >= 34) {
            u74Var.a();
        }
        qa0 qa0Var = this.D;
        ((xjb) qa0Var.f).f();
        ((v74) qa0Var.a).p0((b40) qa0Var.b);
        f84 f84Var = this.l;
        if (!f84Var.a0 && f84Var.r.getThread().isAlive()) {
            f84Var.a0 = true;
            us2 us2Var = new us2(f84Var.F);
            f84Var.h.c(7, us2Var).b();
            z = us2Var.c(f84Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new et3((byte) 17));
        }
        this.m.d();
        this.j.f();
        tb3 tb3Var = this.u;
        mb3 mb3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) tb3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            jf0 jf0Var = (jf0) it.next();
            if (jf0Var.b == mb3Var) {
                jf0Var.c = true;
                copyOnWriteArrayList.remove(jf0Var);
            }
        }
        yh8 yh8Var = this.p0;
        if (yh8Var.p) {
            yh8Var = yh8Var.a();
            this.p0 = yh8Var;
        }
        yh8 c1 = c1(yh8Var, 1);
        this.p0 = c1;
        yh8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        mb3 mb3Var2 = this.s;
        xjb xjbVar = mb3Var2.n;
        xjbVar.getClass();
        xjbVar.e(new rd2(mb3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = u53.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            yh8 yh8Var2 = this.p0;
            if (yh8Var2.a.b(yh8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            yh8 yh8Var3 = this.p0;
            kze.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", yh8Var3.b.a, yh8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            yh8 yh8Var = this.p0;
            s17 s17Var = yh8Var.b;
            cvb cvbVar = yh8Var.a;
            Object obj = s17Var.a;
            zub zubVar = this.o;
            cvbVar.g(obj, zubVar);
            return ifc.i0(zubVar.a(s17Var.b, s17Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final u53 h0() {
        y1();
        return this.e0;
    }

    public final yh8 h1(yh8 yh8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(yh8Var);
        long V0 = V0(yh8Var);
        cvb cvbVar = yh8Var.a;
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
        kna knaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = knaVar.b;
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
        this.O = new kna(iArr2, new Random(knaVar.a.nextLong()));
        dj8 dj8Var = new dj8(arrayList, this.O);
        yh8 d1 = d1(yh8Var, dj8Var, Y0(cvbVar, dj8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (f84.T(this.a, this.o, this.H, this.I, yh8Var.b.a, cvbVar, dj8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        kna knaVar2 = this.O;
        xjb xjbVar = this.l.h;
        xjbVar.getClass();
        wjb d = xjb.d();
        d.a = xjbVar.a.obtainMessage(20, i, i2, knaVar2);
        d.b();
        return d1;
    }

    @Override
    public final boolean i() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void i0(o00 o00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, o00Var);
        ca6 ca6Var = this.m;
        if (!equals) {
            this.a0 = o00Var;
            m1(1, 3, o00Var);
            ca6Var.c(20, new ks3(o00Var, (byte) 11));
        }
        o00 o00Var2 = this.a0;
        xjb xjbVar = this.l.h;
        xjbVar.getClass();
        wjb d = xjb.d();
        d.a = xjbVar.a.obtainMessage(31, z ? 1 : 0, 0, o00Var2);
        d.b();
        ca6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        q74 q74Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != q74Var) {
                rid.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(q74Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(lv6 lv6Var) {
        y1();
        lv6Var.getClass();
        if (lv6Var.equals(this.R)) {
            return;
        }
        this.R = lv6Var;
        this.m.e(15, new m74(this, (byte) 3));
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
            kze.f(z2);
            cvb cvbVar = this.p0.a;
            if (!cvbVar.p() && i >= cvbVar.o()) {
                return;
            }
            mb3 mb3Var = this.s;
            if (!mb3Var.r) {
                uk Q = mb3Var.Q();
                mb3Var.r = true;
                mb3Var.V(Q, -1, new uh2(Q, (byte) 18));
            }
            this.J++;
            if (m()) {
                rid.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                c84 c84Var = new c84(this.p0);
                c84Var.a(1);
                v74 v74Var = this.k.b;
                v74Var.j.e(new lx3(v74Var, c84Var, (byte) 10));
                return;
            }
            yh8 yh8Var = this.p0;
            int i2 = yh8Var.e;
            if (i2 == 3 || (i2 == 4 && !cvbVar.p())) {
                yh8Var = this.p0.h(2);
            }
            int l0 = l0();
            yh8 d1 = d1(yh8Var, cvbVar, e1(cvbVar, i, j));
            this.l.h.c(3, new e84(cvbVar, i, ifc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return ifc.i0(W0(this.p0));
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
        cvb y0 = y0();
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
        vh0[] vh0VarArr;
        vh0[] vh0VarArr2;
        for (vh0 vh0Var : this.g) {
            if (i == -1 || vh0Var.b == i) {
                xi8 U0 = U0(vh0Var);
                kze.p(!U0.f);
                U0.c = i2;
                kze.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (vh0 vh0Var2 : this.h) {
            if (vh0Var2 != null && (i == -1 || vh0Var2.b == i)) {
                xi8 U02 = U0(vh0Var2);
                kze.p(!U02.f);
                U02.c = i2;
                kze.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        cvb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        bvb bvbVar = this.a;
        if (y0.m(l0, bvbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ifc.E(bvbVar.f) - bvbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            ye yeVar = new ye(i, (byte) 3);
            ca6 ca6Var = this.m;
            ca6Var.c(8, yeVar);
            u1();
            ca6Var.b();
        }
    }

    public final void n1(sh0 sh0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(sh0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return ifc.i0(this.p0.r);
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
            e27 e27Var = new e27((sh0) list.get(i3), this.q);
            arrayList2.add(e27Var);
            arrayList.add(i3, new s74(e27Var.b, e27Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        dj8 dj8Var = new dj8(arrayList, this.O);
        boolean p = dj8Var.p();
        int i4 = dj8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = dj8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        yh8 d1 = d1(this.p0, dj8Var, e1(dj8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!dj8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        yh8 c1 = c1(d1, i5);
        this.l.h.c(17, new a84(arrayList2, this.O, i2, ifc.T(j2))).b();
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
    public final void p0(mi8 mi8Var) {
        boolean z;
        y1();
        mi8Var.getClass();
        ca6 ca6Var = this.m;
        if (ca6Var.i) {
            if (Thread.currentThread() == ca6Var.a) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ca6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ba6 ba6Var = (ba6) it.next();
            if (ba6Var.a.equals(mi8Var)) {
                aa6 aa6Var = ca6Var.c;
                ba6Var.d = true;
                if (aa6Var != null && ba6Var.c) {
                    ba6Var.c = false;
                    aa6Var.e(ba6Var.a, ba6Var.b.g());
                }
                copyOnWriteArraySet.remove(ba6Var);
            }
        }
    }

    public final void p1(t1a t1aVar) {
        y1();
        if (t1aVar == null) {
            t1aVar = t1a.f;
        }
        if (!this.N.equals(t1aVar)) {
            this.N = t1aVar;
            this.l.h.c(5, t1aVar).b();
        }
    }

    @Override
    public final ki8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(dv6 dv6Var) {
        N0(kq5.u(dv6Var));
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
        f84 f84Var = this.l;
        if (!f84Var.a0 && f84Var.r.getThread().isAlive()) {
            us2 us2Var = new us2(f84Var.F);
            f84Var.h.c(30, new Pair(surface, us2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = us2Var.c(j);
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
            t1(new i74(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(dv6 dv6Var, long j) {
        T(kq5.u(dv6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        nvb nvbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((s74) arrayList.get(i3)).b.k.a((dv6) list.get(i3 - i))) {
                }
            }
            this.J++;
            xjb xjbVar = this.l.h;
            xjbVar.getClass();
            wjb d = xjb.d();
            d.a = xjbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                s74 s74Var = (s74) arrayList.get(i4);
                cvb cvbVar = s74Var.c;
                dv6 dv6Var = (dv6) list.get(i4 - i);
                if (cvbVar instanceof nvb) {
                    nvbVar = new nvb(((nvb) cvbVar).e, dv6Var);
                } else {
                    nvbVar = new nvb(cvbVar, dv6Var);
                }
                s74Var.c = nvbVar;
            }
            w1(this.p0.j(new dj8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        yh8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            rid.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        iq5 iq5Var = kq5.b;
        this.e0 = new u53(this.p0.s, bc9.e);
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
        kze.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            cvb y0 = y0();
            this.J++;
            ifc.S(i, min, min2, arrayList);
            kna knaVar = this.O;
            knaVar.getClass();
            this.O = knaVar;
            dj8 dj8Var = new dj8(arrayList, this.O);
            yh8 yh8Var = this.p0;
            yh8 d1 = d1(yh8Var, dj8Var, Y0(y0, dj8Var, X0(yh8Var), V0(this.p0)));
            kna knaVar2 = this.O;
            f84 f84Var = this.l;
            f84Var.getClass();
            f84Var.h.c(19, new b84(i, min, min2, knaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(i74 i74Var) {
        yh8 yh8Var = this.p0;
        yh8 c = yh8Var.c(yh8Var.b);
        c.q = c.s;
        c.r = 0L;
        yh8 c1 = c1(c, 1);
        if (i74Var != null) {
            c1 = c1.f(i74Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final dv6 u() {
        cvb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        cvb y0 = y0();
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
        ki8 ki8Var = this.P;
        String str = ifc.a;
        v74 v74Var = this.f;
        boolean m = v74Var.m();
        boolean c0 = v74Var.c0();
        boolean b1 = v74Var.b1();
        boolean a1 = v74Var.a1();
        boolean P0 = v74Var.P0();
        boolean u0 = v74Var.u0();
        boolean p = v74Var.y0().p();
        ji8 ji8Var = new ji8();
        ji8Var.a.c(this.c.a);
        boolean z7 = !m;
        ji8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        ji8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        ji8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ji8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        ji8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ji8Var.a(9, z5);
        ji8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        ji8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        ji8Var.a(12, z8);
        ki8 b = ji8Var.b();
        this.P = b;
        if (!b.equals(ki8Var)) {
            this.m.c(13, new m74(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            n74 n74Var = new n74((byte) 0, z);
            ca6 ca6Var = this.m;
            ca6Var.c(9, n74Var);
            u1();
            ca6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        yh8 yh8Var = this.p0;
        int i3 = yh8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (yh8Var.l == z && i3 == i2 && yh8Var.m == i) {
            return;
        }
        this.J++;
        if (yh8Var.p) {
            yh8Var = yh8Var.a();
        }
        yh8 e = yh8Var.e(i, i2, z);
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
        String str = ifc.a;
        long d = cwe.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return ifc.i(ite.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final yh8 yh8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        dv6 dv6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        dv6 dv6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        dv6 dv6Var3;
        Object obj4;
        long j5;
        boolean z5;
        yh8 yh8Var2 = this.p0;
        this.p0 = yh8Var;
        if (!yh8Var.a.p()) {
            if (yh8Var.a.b(yh8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            kze.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", yh8Var.b.a, yh8Var.a.getClass().getName(), Integer.valueOf(yh8Var.a.o())), z5);
        }
        boolean equals = yh8Var2.a.equals(yh8Var.a);
        bvb bvbVar = this.a;
        zub zubVar = this.o;
        cvb cvbVar = yh8Var2.a;
        s17 s17Var = yh8Var2.b;
        cvb cvbVar2 = yh8Var.a;
        s17 s17Var2 = yh8Var.b;
        if (cvbVar2.p() && cvbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (cvbVar2.p() != cvbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!cvbVar.m(cvbVar.g(s17Var.a, zubVar).c, bvbVar, 0L).a.equals(cvbVar2.m(cvbVar2.g(s17Var2.a, zubVar).c, bvbVar, 0L).a)) {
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
                    okb.c();
                    return;
                }
            } else if (z && i2 == 0 && s17Var.d < s17Var2.d) {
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
            if (!yh8Var.a.p()) {
                dv6Var = yh8Var.a.m(yh8Var.a.g(yh8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                dv6Var = null;
            }
            this.o0 = lv6.M;
        } else {
            dv6Var = null;
        }
        if (booleanValue || !yh8Var2.j.equals(yh8Var.j)) {
            jv6 a = this.o0.a();
            List list = yh8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                yh7 yh7Var = (yh7) list.get(i12);
                int i13 = i4;
                while (true) {
                    wh7[] wh7VarArr = yh7Var.a;
                    if (i13 < wh7VarArr.length) {
                        wh7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new lv6(a);
        }
        lv6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (yh8Var2.l != yh8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (yh8Var2.e != yh8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (yh8Var2.g != yh8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new t51(yh8Var, i));
        }
        if (z) {
            zub zubVar2 = new zub();
            if (!yh8Var2.a.p()) {
                Object obj5 = yh8Var2.b.a;
                yh8Var2.a.g(obj5, zubVar2);
                int i14 = zubVar2.c;
                int b = yh8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = yh8Var2.a.m(i14, this.a, 0L).a;
                dv6Var2 = this.a.b;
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
                dv6Var2 = null;
                obj2 = null;
            }
            s17 s17Var3 = yh8Var2.b;
            if (i2 == 0) {
                boolean c = s17Var3.c();
                s17 s17Var4 = yh8Var2.b;
                if (c) {
                    j4 = zubVar2.a(s17Var4.b, s17Var4.c);
                    Z0 = Z0(yh8Var2);
                } else if (s17Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = zubVar2.e;
                    j3 = zubVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (s17Var3.c()) {
                j4 = yh8Var2.s;
                Z0 = Z0(yh8Var2);
            } else {
                j2 = zubVar2.e;
                j3 = yh8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = ifc.i0(j4);
            long i02 = ifc.i0(Z0);
            s17 s17Var5 = yh8Var2.b;
            ni8 ni8Var = new ni8(obj, i10, dv6Var2, obj2, i11, i0, i02, s17Var5.b, s17Var5.c);
            bvb bvbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                yh8 yh8Var3 = this.p0;
                Object obj6 = yh8Var3.b.a;
                yh8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, bvbVar2, 0L).a;
                dv6Var3 = bvbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                dv6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = ifc.i0(j);
            if (this.p0.b.c()) {
                j5 = ifc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            s17 s17Var6 = this.p0.b;
            this.m.c(11, new o74(i2, ni8Var, new ni8(obj3, l0, dv6Var3, obj4, i15, i03, j5, s17Var6.b, s17Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new wh(dv6Var, intValue, (byte) 8));
        }
        if (yh8Var2.f != yh8Var.f) {
            this.m.c(10, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
            if (yh8Var.f != null) {
                this.m.c(10, new z96() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        yh8 yh8Var4 = yh8Var;
                        mi8 mi8Var = (mi8) obj8;
                        switch (b2) {
                            case 0:
                                mi8Var.e(yh8Var4.g);
                                mi8Var.o(yh8Var4.g);
                                return;
                            case 1:
                                mi8Var.H(yh8Var4.e, yh8Var4.l);
                                return;
                            case 2:
                                mi8Var.t(yh8Var4.e);
                                return;
                            case 3:
                                mi8Var.p(yh8Var4.m, yh8Var4.l);
                                return;
                            case 4:
                                mi8Var.b(yh8Var4.n);
                                return;
                            case 5:
                                mi8Var.P(yh8Var4.m());
                                return;
                            case 6:
                                mi8Var.J(yh8Var4.o);
                                return;
                            case 7:
                                mi8Var.E(yh8Var4.f);
                                return;
                            case 8:
                                mi8Var.F(yh8Var4.f);
                                return;
                            default:
                                mi8Var.z((g5c) yh8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        e5c e5cVar = yh8Var2.i;
        e5c e5cVar2 = yh8Var.i;
        if (e5cVar != e5cVar2) {
            ue3 ue3Var = this.i;
            ue3Var.getClass();
            ue3Var.c = (sv4) e5cVar2.f;
            this.m.c(2, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ks3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || yh8Var2.m != yh8Var.m) {
            this.m.c(5, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (yh8Var2.n != yh8Var.n) {
            this.m.c(6, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (yh8Var2.m() != yh8Var.m()) {
            this.m.c(7, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!yh8Var2.o.equals(yh8Var.o)) {
            this.m.c(12, new z96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yh8 yh8Var4 = yh8Var;
                    mi8 mi8Var = (mi8) obj8;
                    switch (b2) {
                        case 0:
                            mi8Var.e(yh8Var4.g);
                            mi8Var.o(yh8Var4.g);
                            return;
                        case 1:
                            mi8Var.H(yh8Var4.e, yh8Var4.l);
                            return;
                        case 2:
                            mi8Var.t(yh8Var4.e);
                            return;
                        case 3:
                            mi8Var.p(yh8Var4.m, yh8Var4.l);
                            return;
                        case 4:
                            mi8Var.b(yh8Var4.n);
                            return;
                        case 5:
                            mi8Var.P(yh8Var4.m());
                            return;
                        case 6:
                            mi8Var.J(yh8Var4.o);
                            return;
                        case 7:
                            mi8Var.E(yh8Var4.f);
                            return;
                        case 8:
                            mi8Var.F(yh8Var4.f);
                            return;
                        default:
                            mi8Var.z((g5c) yh8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (yh8Var2.p != yh8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((q74) it.next()).a.x1();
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
        er5 er5Var = this.A;
        urc urcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    okb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                urcVar.c(z);
                er5Var.c(s());
                return;
            }
        }
        urcVar.c(false);
        er5Var.c(false);
    }

    @Override
    public final void y(mi8 mi8Var) {
        mi8Var.getClass();
        this.m.a(mi8Var);
    }

    @Override
    public final cvb y0() {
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
            String str = ifc.a;
            Locale locale = Locale.US;
            String j = b10.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                rid.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            okb.g(j);
        }
    }

    @Override
    public final long z() {
        cvb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ifc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
