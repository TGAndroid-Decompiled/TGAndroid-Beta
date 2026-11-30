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
public final class d74 implements nj8 {
    public final mr5 A;
    public final short B;
    public final sv4 C;
    public final q90 D;
    public final c74 E;
    public final uh2 F;
    public final uh2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final wy9 M;
    public s2a N;
    public ioa O;
    public jj8 P;
    public tv6 Q;
    public tv6 R;
    public np4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public kqa Z;
    public final wvb a;
    public nz a0;
    public final b6c b;
    public float b0;
    public final jj8 c;
    public float c0;
    public final yr2 d;
    public boolean d0;
    public final Context e;
    public y43 e0;
    public final d74 f;
    public final boolean f0;
    public final vg0[] g;
    public boolean g0;
    public final vg0[] h;
    public final int h0;
    public final xd3 i;
    public boolean i0;
    public final ukb j;
    public final jf3 j0;
    public final u64 k;
    public fkc k0;
    public final n74 l;
    public final short l0;
    public final ka6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final uvb o;
    public tv6 o0;
    public final ArrayList p;
    public xi8 p0;
    public final boolean q;
    public int q0;
    public final z17 r;
    public long r0;
    public final qa3 s;
    public ze2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final xa3 u;
    public final skb v;
    public final y64 w;
    public final z64 x;
    public final zi4 y;
    public final usc z;

    static {
        mv6.a("media3.exoplayer");
    }

    public d74(q64 q64Var) {
        Context context;
        skb skbVar;
        boolean z;
        Looper looper;
        ukb ukbVar;
        Looper looper2;
        int i;
        byte b;
        d74 d74Var;
        d74 d74Var2;
        boolean z2;
        c74 c74Var;
        d74 obj = new Object();
        obj.a = new wvb();
        obj.t0 = new ArrayList();
        obj.d = new yr2();
        try {
            xjd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + egc.a + "]");
            context = q64Var.a;
            skbVar = q64Var.b;
            obj.e = context.getApplicationContext();
            q64Var.h.getClass();
            obj.s = new qa3(skbVar);
            obj.h0 = q64Var.j;
            obj.a0 = q64Var.k;
            obj.Y = q64Var.l;
            obj.d0 = false;
            obj.B = q64Var.u;
            y64 y64Var = new y64(obj);
            obj.w = y64Var;
            obj.x = new Object();
            vg0[] d = ((ad3) q64Var.c.get()).d(new Handler(q64Var.i), y64Var, y64Var, y64Var, y64Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            obj.h = new vg0[d.length];
            int i2 = 0;
            while (true) {
                vg0[] vg0VarArr = obj.h;
                if (i2 >= vg0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                vg0VarArr[i2] = null;
                i2++;
            }
            xd3 xd3Var = (xd3) q64Var.e.get();
            obj.i = xd3Var;
            obj.r = (z17) q64Var.d.get();
            xa3 d2 = xa3.d(q64Var.g.b);
            obj.u = d2;
            obj.q = q64Var.m;
            obj.N = q64Var.n;
            obj.l0 = q64Var.p;
            obj.m0 = q64Var.q;
            obj.n0 = q64Var.r;
            obj.M = q64Var.o;
            looper = q64Var.i;
            obj.t = looper;
            obj.v = skbVar;
            obj.f = obj;
            obj.m = new ka6(new CopyOnWriteArraySet(), looper, looper.getThread(), skbVar, new js3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new ioa();
            vg0[] vg0VarArr2 = obj.g;
            b6c b6cVar = new b6c(new fe9[vg0VarArr2.length], new p74[vg0VarArr2.length], d6c.b, null);
            obj.b = b6cVar;
            obj.o = new uvb();
            ij8 ij8Var = new ij8();
            ij8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            xd3Var.getClass();
            ij8Var.a(29, true);
            jj8 b3 = ij8Var.b();
            obj.c = b3;
            ij8 ij8Var2 = new ij8();
            o31 o31Var = ij8Var2.a;
            o31Var.c(b3.a);
            o31Var.b(4);
            o31Var.b(10);
            obj.P = ij8Var2.b();
            obj.j = skbVar.a(looper, null);
            u64 u64Var = new u64(obj, (byte) 0);
            obj.k = u64Var;
            obj.p0 = xi8.k(b6cVar);
            obj.s.W(obj, looper);
            sj8 sj8Var = new sj8(q64Var.B);
            n74 n74Var = new n74(obj.e, obj.g, obj.h, xd3Var, b6cVar, (qc3) q64Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, q64Var.s, q64Var.t, q64Var.C, looper, skbVar, u64Var, sj8Var, obj.x, q64Var.D);
            ukbVar = n74Var.h;
            obj.l = n74Var;
            looper2 = n74Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            tv6 tv6Var = tv6.M;
            obj.Q = tv6Var;
            obj.R = tv6Var;
            obj.o0 = tv6Var;
            obj.q0 = -1;
            obj.e0 = y43.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = q64Var.z;
                    ukb a = skbVar.a(n74Var.r, null);
                    i = i3;
                    b = 1;
                    lg lgVar = new lg(context2, z3, (Object) obj, sj8Var, (byte) 17);
                    d74Var = obj;
                    a.e(lgVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                d74Var = obj;
            }
            d74Var2 = d74Var;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            sv4 sv4Var = new sv4((Object) 0, looper2, looper, skbVar, new u64(d74Var, b));
            d74Var2.C = sv4Var;
            sv4Var.m(new xw3(d74Var2, (byte) 8));
            Context context3 = q64Var.a;
            Looper looper3 = q64Var.i;
            y64 y64Var2 = d74Var2.w;
            ?? obj2 = new Object();
            obj2.b = context3.getApplicationContext();
            obj2.d = skbVar.a(looper2, null);
            obj2.c = new pz(obj2, skbVar.a(looper3, null), y64Var2);
            d74Var2.y = obj2;
            obj2.G();
            if (q64Var.v != Integer.MAX_VALUE && q64Var.w != Integer.MAX_VALUE && q64Var.x != Integer.MAX_VALUE && q64Var.y != Integer.MAX_VALUE) {
                z2 = b;
            } else {
                z2 = false;
            }
            usc uscVar = new usc(context, looper2, skbVar);
            d74Var2.z = uscVar;
            if (uscVar.a != z2) {
                uscVar.a = z2;
                uscVar.b(z2, uscVar.b);
            }
            d74Var2.A = new mr5(context, looper2, skbVar);
            d74Var2.j0 = jf3.c;
            d74Var2.k0 = fkc.d;
            d74Var2.Z = kqa.c;
            if (i >= 34) {
                c74Var = new c74(d74Var2, context);
            } else {
                c74Var = null;
            }
            d74Var2.E = c74Var;
            d74Var2.F = new uh2((byte) 26);
            d74Var2.G = new uh2((byte) 26);
            obj = d74Var2;
            obj.D = new q90(obj, d74Var2.w, d74Var2.v, q64Var.v, q64Var.w, q64Var.x, q64Var.y);
            ukbVar.c(38, obj.M).b();
            nz nzVar = obj.a0;
            ukbVar.getClass();
            tkb d3 = ukb.d();
            d3.a = ukbVar.a.obtainMessage(31, 0, 0, nzVar);
            d3.b();
            obj.m1(b, 3, obj.a0);
            obj.m1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
            obj.m1(2, 5, 0);
            obj.m1(b, 9, Boolean.valueOf(obj.d0));
            obj.m1(6, 8, obj.x);
            obj.m1(-1, 16, Integer.valueOf(obj.h0));
            obj.d.e();
        } catch (Throwable th3) {
            th = th3;
            obj = d74Var2;
            obj.d.e();
            throw th;
        }
    }

    public static long Z0(xi8 xi8Var) {
        wvb wvbVar = new wvb();
        uvb uvbVar = new uvb();
        xi8Var.a.g(xi8Var.b.a, uvbVar);
        long j = xi8Var.c;
        if (j == -9223372036854775807L) {
            return xi8Var.a.m(uvbVar.c, wvbVar, 0L).k;
        }
        return uvbVar.e + j;
    }

    public static xi8 c1(xi8 xi8Var, int i) {
        xi8 h = xi8Var.h(i);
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
        xi8 xi8Var = this.p0;
        return xi8Var.a.b(xi8Var.b.a);
    }

    @Override
    public final void A0(int i, lv6 lv6Var) {
        r0(sq5.u(lv6Var), i, i + 1);
    }

    @Override
    public final fkc B() {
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
    public final void D0(lv6 lv6Var) {
        N0(sq5.u(lv6Var));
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
    public final nz F() {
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
    public final a6c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final jf3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        xi8 xi8Var = this.p0;
        long j = 0;
        if (xi8Var.k.d != xi8Var.b.d) {
            return egc.i0(xi8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = xi8Var.q;
        if (this.p0.k.c()) {
            xi8 xi8Var2 = this.p0;
            xi8Var2.a.g(xi8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        xi8 xi8Var3 = this.p0;
        xvb xvbVar = xi8Var3.a;
        Object obj = xi8Var3.k.a;
        uvb uvbVar = this.o;
        xvbVar.g(obj, uvbVar);
        return egc.i0(j + uvbVar.e);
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
                xvb y0 = y0();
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
    public final void M(a6c a6cVar) {
        y1();
        xd3 xd3Var = this.i;
        xd3Var.getClass();
        a6c G0 = G0();
        if (!a6cVar.equals(xd3Var.f)) {
            xd3Var.m(a6cVar);
        }
        if (!G0.equals(a6cVar)) {
            this.m.e(19, new yu3(a6cVar, (byte) 9));
        }
    }

    @Override
    public final tv6 M0() {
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
        u0f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            xi8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        xvb y0 = y0();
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
        u0f.f(z);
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
        float h = egc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new t64(h, (byte) 0));
    }

    public final xi8 R0(xi8 xi8Var, int i, List list) {
        xvb xvbVar = xi8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                m27 m27Var = new m27((rg0) list.get(i2), this.q);
                arrayList.add(m27Var);
                arrayList2.add(i2 + i, new a74(m27Var.b, m27Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                bk8 bk8Var = new bk8(arrayList2, this.O);
                xi8 d1 = d1(xi8Var, bk8Var, Y0(xvbVar, bk8Var, X0(xi8Var), V0(xi8Var)));
                ioa ioaVar = this.O;
                ukb ukbVar = this.l.h;
                i74 i74Var = new i74(arrayList, ioaVar, -1, -9223372036854775807L);
                ukbVar.getClass();
                tkb d = ukb.d();
                d.a = ukbVar.a.obtainMessage(18, i, 0, i74Var);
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

    public final tv6 S0() {
        boolean z;
        xvb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        lv6 lv6Var = y0.m(l0(), this.a, 0L).b;
        rv6 a = this.o0.a();
        tv6 tv6Var = lv6Var.d;
        if (tv6Var != null) {
            sq5 sq5Var = tv6Var.L;
            byte[] bArr = tv6Var.k;
            CharSequence charSequence = tv6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = tv6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = tv6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = tv6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = tv6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = tv6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = tv6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = tv6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.f(z);
                a.h = l;
            }
            g69 g69Var = tv6Var.i;
            if (g69Var != null) {
                a.i = g69Var;
            }
            g69 g69Var2 = tv6Var.j;
            if (g69Var2 != null) {
                a.j = g69Var2;
            }
            Uri uri = tv6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, tv6Var.m);
                a.l = tv6Var.l;
            }
            Integer num = tv6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = tv6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = tv6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = tv6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = tv6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = tv6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = tv6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = tv6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = tv6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = tv6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = tv6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = tv6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = tv6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = tv6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = tv6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = tv6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = tv6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = tv6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = tv6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = tv6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = tv6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = tv6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = tv6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!sq5Var.isEmpty()) {
                a.K = sq5.q(sq5Var);
            }
        }
        return new tv6(a);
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
            arrayList.add(this.r.d((lv6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final p64 U() {
        y1();
        return this.p0.f;
    }

    public final wj8 U0(vj8 vj8Var) {
        int X0 = X0(this.p0);
        xvb xvbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        n74 n74Var = this.l;
        return new wj8(n74Var, vj8Var, xvbVar, X0, n74Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(xi8 xi8Var) {
        a27 a27Var = xi8Var.b;
        long j = xi8Var.c;
        xvb xvbVar = xi8Var.a;
        if (a27Var.c()) {
            Object obj = xi8Var.b.a;
            uvb uvbVar = this.o;
            xvbVar.g(obj, uvbVar);
            if (j == -9223372036854775807L) {
                return egc.i0(xvbVar.m(X0(xi8Var), this.a, 0L).k);
            }
            return egc.i0(j) + egc.i0(uvbVar.e);
        }
        return egc.i0(W0(xi8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(xi8 xi8Var) {
        long j;
        if (xi8Var.a.p()) {
            return egc.T(this.r0);
        }
        if (xi8Var.p) {
            j = xi8Var.l();
        } else {
            j = xi8Var.s;
        }
        if (xi8Var.b.c()) {
            return j;
        }
        xvb xvbVar = xi8Var.a;
        Object obj = xi8Var.b.a;
        uvb uvbVar = this.o;
        xvbVar.g(obj, uvbVar);
        return j + uvbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(xi8 xi8Var) {
        if (xi8Var.a.p()) {
            return this.q0;
        }
        return xi8Var.a.g(xi8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(xvb xvbVar, bk8 bk8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!xvbVar.p() && !bk8Var.p()) {
            Pair i3 = xvbVar.i(this.a, this.o, i, egc.T(j));
            Object obj = i3.first;
            if (bk8Var.b(obj) != -1) {
                return i3;
            }
            int T = n74.T(this.a, this.o, this.H, this.I, obj, xvbVar, bk8Var);
            if (T != -1) {
                wvb wvbVar = this.a;
                bk8Var.m(T, wvbVar, 0L);
                return e1(bk8Var, T, egc.i0(wvbVar.k));
            }
            return e1(bk8Var, -1, -9223372036854775807L);
        }
        if (xvbVar.p() || !bk8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(bk8Var, i2, j2);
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
        xi8 xi8Var = this.p0;
        if (xi8Var.e != 1) {
            return;
        }
        xi8 f = xi8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        xi8 c1 = c1(f, i);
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
        xvb y0 = y0();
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
            xi8 xi8Var = this.p0;
            if (xi8Var.k.equals(xi8Var.b)) {
                return egc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        xvb y0 = y0();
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
    public final void c(yi8 yi8Var) {
        y1();
        if (this.p0.o.equals(yi8Var)) {
            return;
        }
        xi8 g = this.p0.g(yi8Var);
        this.J++;
        this.l.h.c(4, yi8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        xvb y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new yi8(f, f().b));
    }

    @Override
    public final void d0() {
        int e;
        xvb y0 = y0();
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

    public final xi8 d1(xi8 xi8Var, xvb xvbVar, Pair pair) {
        boolean z;
        a27 a27Var;
        s5c s5cVar;
        b6c b6cVar;
        List list;
        int i;
        long j;
        if (!xvbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        u0f.f(z);
        xvb xvbVar2 = xi8Var.a;
        long V0 = V0(xi8Var);
        xi8 j2 = xi8Var.j(xvbVar);
        if (xvbVar.p()) {
            a27 a27Var2 = xi8.u;
            long T = egc.T(this.r0);
            s5c s5cVar2 = s5c.d;
            b6c b6cVar2 = this.b;
            qq5 qq5Var = sq5.b;
            xi8 c = j2.d(a27Var2, T, T, T, 0L, s5cVar2, b6cVar2, yc9.e).c(a27Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = egc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            a27Var = new a27(pair.first);
        } else {
            a27Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = egc.T(V0);
        if (!xvbVar2.p()) {
            T2 -= xvbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == xvbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = xvbVar.b(j2.k.a);
                if (b != -1 && xvbVar.f(b, this.o, false).c == xvbVar.g(a27Var.a, this.o).c) {
                    return j2;
                }
                xvbVar.g(a27Var.a, this.o);
                boolean c2 = a27Var.c();
                uvb uvbVar = this.o;
                if (c2) {
                    j = uvbVar.a(a27Var.b, a27Var.c);
                } else {
                    j = uvbVar.d;
                }
                a27 a27Var3 = a27Var;
                xi8 c3 = j2.d(a27Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(a27Var3);
                c3.q = j;
                return c3;
            }
            a27 a27Var4 = a27Var;
            u0f.p(!a27Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            xi8 d = j2.d(a27Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        a27 a27Var5 = a27Var;
        u0f.p(!a27Var5.c());
        if (!equals) {
            s5cVar = s5c.d;
            b6cVar = this.b;
            qq5 qq5Var2 = sq5.b;
            list = yc9.e;
        } else {
            s5cVar = j2.h;
            b6cVar = j2.i;
            list = j2.j;
        }
        xi8 c4 = j2.d(a27Var5, longValue, longValue, longValue, 0L, s5cVar, b6cVar, list).c(a27Var5);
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

    public final Pair e1(xvb xvbVar, int i, long j) {
        if (xvbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= xvbVar.o()) {
            i = xvbVar.a(this.I);
            j = egc.i0(xvbVar.m(i, this.a, 0L).k);
        }
        return xvbVar.i(this.a, this.o, i, egc.T(j));
    }

    @Override
    public final yi8 f() {
        y1();
        return this.p0.o;
    }

    @Override
    public final d6c f0() {
        y1();
        return (d6c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        kqa kqaVar = this.Z;
        if (i == kqaVar.a && i2 == kqaVar.b) {
            return;
        }
        this.Z = new kqa(i, i2);
        ze2 ze2Var = this.s0;
        if (ze2Var != null) {
            ze2Var.execute(new at(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new ml0(i, i2, (byte) 1));
        m1(2, 14, new kqa(i, i2));
    }

    @Override
    public final void g(long j) {
        k1(j);
    }

    @Override
    public final tv6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        xjd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + egc.a + "] [" + mv6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.a(false);
        c74 c74Var = this.E;
        if (c74Var != null && Build.VERSION.SDK_INT >= 34) {
            c74Var.a();
        }
        q90 q90Var = this.D;
        ((ukb) q90Var.f).f();
        ((d74) q90Var.a).p0((b30) q90Var.b);
        n74 n74Var = this.l;
        if (!n74Var.a0 && n74Var.r.getThread().isAlive()) {
            n74Var.a0 = true;
            yr2 yr2Var = new yr2(n74Var.F);
            n74Var.h.c(7, yr2Var).b();
            z = yr2Var.c(n74Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new js3((byte) 17));
        }
        this.m.d();
        this.j.f();
        xa3 xa3Var = this.u;
        qa3 qa3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) xa3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            je0 je0Var = (je0) it.next();
            if (je0Var.b == qa3Var) {
                je0Var.c = true;
                copyOnWriteArrayList.remove(je0Var);
            }
        }
        xi8 xi8Var = this.p0;
        if (xi8Var.p) {
            xi8Var = xi8Var.a();
            this.p0 = xi8Var;
        }
        xi8 c1 = c1(xi8Var, 1);
        this.p0 = c1;
        xi8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        qa3 qa3Var2 = this.s;
        ukb ukbVar = qa3Var2.n;
        ukbVar.getClass();
        ukbVar.e(new fe2(qa3Var2, (byte) 24));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = y43.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            xi8 xi8Var2 = this.p0;
            if (xi8Var2.a.b(xi8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            xi8 xi8Var3 = this.p0;
            u0f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", xi8Var3.b.a, xi8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            xi8 xi8Var = this.p0;
            a27 a27Var = xi8Var.b;
            xvb xvbVar = xi8Var.a;
            Object obj = a27Var.a;
            uvb uvbVar = this.o;
            xvbVar.g(obj, uvbVar);
            return egc.i0(uvbVar.a(a27Var.b, a27Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final y43 h0() {
        y1();
        return this.e0;
    }

    public final xi8 h1(xi8 xi8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(xi8Var);
        long V0 = V0(xi8Var);
        xvb xvbVar = xi8Var.a;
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
        ioa ioaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = ioaVar.b;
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
        this.O = new ioa(iArr2, new Random(ioaVar.a.nextLong()));
        bk8 bk8Var = new bk8(arrayList, this.O);
        xi8 d1 = d1(xi8Var, bk8Var, Y0(xvbVar, bk8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (n74.T(this.a, this.o, this.H, this.I, xi8Var.b.a, xvbVar, bk8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        ioa ioaVar2 = this.O;
        ukb ukbVar = this.l.h;
        ukbVar.getClass();
        tkb d = ukb.d();
        d.a = ukbVar.a.obtainMessage(20, i, i2, ioaVar2);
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
    public final void i0(nz nzVar, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, nzVar);
        ka6 ka6Var = this.m;
        if (!equals) {
            this.a0 = nzVar;
            m1(1, 3, nzVar);
            ka6Var.c(20, new yu3(nzVar, (byte) 8));
        }
        nz nzVar2 = this.a0;
        ukb ukbVar = this.l.h;
        ukbVar.getClass();
        tkb d = ukb.d();
        d.a = ukbVar.a.obtainMessage(31, z ? 1 : 0, 0, nzVar2);
        d.b();
        ka6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        y64 y64Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != y64Var) {
                xjd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(y64Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(tv6 tv6Var) {
        y1();
        tv6Var.getClass();
        if (tv6Var.equals(this.R)) {
            return;
        }
        this.R = tv6Var;
        this.m.e(15, new u64(this, (byte) 3));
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
            u0f.f(z2);
            xvb xvbVar = this.p0.a;
            if (!xvbVar.p() && i >= xvbVar.o()) {
                return;
            }
            qa3 qa3Var = this.s;
            if (!qa3Var.r) {
                uj Q = qa3Var.Q();
                qa3Var.r = true;
                qa3Var.V(Q, -1, new hu2(Q, (byte) 15));
            }
            this.J++;
            if (m()) {
                xjd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                k74 k74Var = new k74(this.p0);
                k74Var.a(1);
                d74 d74Var = this.k.b;
                d74Var.j.e(new hy3(d74Var, k74Var, (byte) 9));
                return;
            }
            xi8 xi8Var = this.p0;
            int i2 = xi8Var.e;
            if (i2 == 3 || (i2 == 4 && !xvbVar.p())) {
                xi8Var = this.p0.h(2);
            }
            int l0 = l0();
            xi8 d1 = d1(xi8Var, xvbVar, e1(xvbVar, i, j));
            this.l.h.c(3, new m74(xvbVar, i, egc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return egc.i0(W0(this.p0));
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
        xvb y0 = y0();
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
        vg0[] vg0VarArr;
        vg0[] vg0VarArr2;
        for (vg0 vg0Var : this.g) {
            if (i == -1 || vg0Var.b == i) {
                wj8 U0 = U0(vg0Var);
                u0f.p(!U0.f);
                U0.c = i2;
                u0f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (vg0 vg0Var2 : this.h) {
            if (vg0Var2 != null && (i == -1 || vg0Var2.b == i)) {
                wj8 U02 = U0(vg0Var2);
                u0f.p(!U02.f);
                U02.c = i2;
                u0f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        xvb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        wvb wvbVar = this.a;
        if (y0.m(l0, wvbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (egc.E(wvbVar.f) - wvbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            yd ydVar = new yd(i, (byte) 3);
            ka6 ka6Var = this.m;
            ka6Var.c(8, ydVar);
            u1();
            ka6Var.b();
        }
    }

    public final void n1(rg0 rg0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(rg0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return egc.i0(this.p0.r);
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
            m27 m27Var = new m27((rg0) list.get(i3), this.q);
            arrayList2.add(m27Var);
            arrayList.add(i3, new a74(m27Var.b, m27Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        bk8 bk8Var = new bk8(arrayList, this.O);
        boolean p = bk8Var.p();
        int i4 = bk8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = bk8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        xi8 d1 = d1(this.p0, bk8Var, e1(bk8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!bk8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        xi8 c1 = c1(d1, i5);
        this.l.h.c(17, new i74(arrayList2, this.O, i2, egc.T(j2))).b();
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
    public final void p0(lj8 lj8Var) {
        boolean z;
        y1();
        lj8Var.getClass();
        ka6 ka6Var = this.m;
        if (ka6Var.i) {
            if (Thread.currentThread() == ka6Var.a) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ka6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            if (ja6Var.a.equals(lj8Var)) {
                ia6 ia6Var = ka6Var.c;
                ja6Var.d = true;
                if (ia6Var != null && ja6Var.c) {
                    ja6Var.c = false;
                    ia6Var.a(ja6Var.a, ja6Var.b.g());
                }
                copyOnWriteArraySet.remove(ja6Var);
            }
        }
    }

    public final void p1(s2a s2aVar) {
        y1();
        if (s2aVar == null) {
            s2aVar = s2a.f;
        }
        if (!this.N.equals(s2aVar)) {
            this.N = s2aVar;
            this.l.h.c(5, s2aVar).b();
        }
    }

    @Override
    public final jj8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(lv6 lv6Var) {
        N0(sq5.u(lv6Var));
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
        n74 n74Var = this.l;
        if (!n74Var.a0 && n74Var.r.getThread().isAlive()) {
            yr2 yr2Var = new yr2(n74Var.F);
            n74Var.h.c(30, new Pair(surface, yr2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = yr2Var.c(j);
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
            t1(new p64(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(lv6 lv6Var, long j) {
        T(sq5.u(lv6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        iwb iwbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((a74) arrayList.get(i3)).b.k.a((lv6) list.get(i3 - i))) {
                }
            }
            this.J++;
            ukb ukbVar = this.l.h;
            ukbVar.getClass();
            tkb d = ukb.d();
            d.a = ukbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                a74 a74Var = (a74) arrayList.get(i4);
                xvb xvbVar = a74Var.c;
                lv6 lv6Var = (lv6) list.get(i4 - i);
                if (xvbVar instanceof iwb) {
                    iwbVar = new iwb(((iwb) xvbVar).e, lv6Var);
                } else {
                    iwbVar = new iwb(xvbVar, lv6Var);
                }
                a74Var.c = iwbVar;
            }
            w1(this.p0.j(new bk8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        xi8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            xjd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        qq5 qq5Var = sq5.b;
        this.e0 = new y43(this.p0.s, yc9.e);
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
        u0f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            xvb y0 = y0();
            this.J++;
            egc.S(i, min, min2, arrayList);
            ioa ioaVar = this.O;
            ioaVar.getClass();
            this.O = ioaVar;
            bk8 bk8Var = new bk8(arrayList, this.O);
            xi8 xi8Var = this.p0;
            xi8 d1 = d1(xi8Var, bk8Var, Y0(y0, bk8Var, X0(xi8Var), V0(this.p0)));
            ioa ioaVar2 = this.O;
            n74 n74Var = this.l;
            n74Var.getClass();
            n74Var.h.c(19, new j74(i, min, min2, ioaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(p64 p64Var) {
        xi8 xi8Var = this.p0;
        xi8 c = xi8Var.c(xi8Var.b);
        c.q = c.s;
        c.r = 0L;
        xi8 c1 = c1(c, 1);
        if (p64Var != null) {
            c1 = c1.f(p64Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final lv6 u() {
        xvb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        xvb y0 = y0();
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
        jj8 jj8Var = this.P;
        String str = egc.a;
        d74 d74Var = this.f;
        boolean m = d74Var.m();
        boolean c0 = d74Var.c0();
        boolean b1 = d74Var.b1();
        boolean a1 = d74Var.a1();
        boolean P0 = d74Var.P0();
        boolean u0 = d74Var.u0();
        boolean p = d74Var.y0().p();
        ij8 ij8Var = new ij8();
        ij8Var.a.c(this.c.a);
        boolean z7 = !m;
        ij8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        ij8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        ij8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ij8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        ij8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ij8Var.a(9, z5);
        ij8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        ij8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        ij8Var.a(12, z8);
        jj8 b = ij8Var.b();
        this.P = b;
        if (!b.equals(jj8Var)) {
            this.m.c(13, new u64(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            v64 v64Var = new v64((byte) 0, z);
            ka6 ka6Var = this.m;
            ka6Var.c(9, v64Var);
            u1();
            ka6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        xi8 xi8Var = this.p0;
        int i3 = xi8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (xi8Var.l == z && i3 == i2 && xi8Var.m == i) {
            return;
        }
        this.J++;
        if (xi8Var.p) {
            xi8Var = xi8Var.a();
        }
        xi8 e = xi8Var.e(i, i2, z);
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
        String str = egc.a;
        long d = kxe.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return egc.i(que.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final xi8 xi8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        lv6 lv6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        lv6 lv6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        lv6 lv6Var3;
        Object obj4;
        long j5;
        boolean z5;
        xi8 xi8Var2 = this.p0;
        this.p0 = xi8Var;
        if (!xi8Var.a.p()) {
            if (xi8Var.a.b(xi8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            u0f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", xi8Var.b.a, xi8Var.a.getClass().getName(), Integer.valueOf(xi8Var.a.o())), z5);
        }
        boolean equals = xi8Var2.a.equals(xi8Var.a);
        wvb wvbVar = this.a;
        uvb uvbVar = this.o;
        xvb xvbVar = xi8Var2.a;
        a27 a27Var = xi8Var2.b;
        xvb xvbVar2 = xi8Var.a;
        a27 a27Var2 = xi8Var.b;
        if (xvbVar2.p() && xvbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (xvbVar2.p() != xvbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!xvbVar.m(xvbVar.g(a27Var.a, uvbVar).c, wvbVar, 0L).a.equals(xvbVar2.m(xvbVar2.g(a27Var2.a, uvbVar).c, wvbVar, 0L).a)) {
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
                    llb.c();
                    return;
                }
            } else if (z && i2 == 0 && a27Var.d < a27Var2.d) {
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
            if (!xi8Var.a.p()) {
                lv6Var = xi8Var.a.m(xi8Var.a.g(xi8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                lv6Var = null;
            }
            this.o0 = tv6.M;
        } else {
            lv6Var = null;
        }
        if (booleanValue || !xi8Var2.j.equals(xi8Var.j)) {
            rv6 a = this.o0.a();
            List list = xi8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                fi7 fi7Var = (fi7) list.get(i12);
                int i13 = i4;
                while (true) {
                    di7[] di7VarArr = fi7Var.a;
                    if (i13 < di7VarArr.length) {
                        di7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new tv6(a);
        }
        tv6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (xi8Var2.l != xi8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (xi8Var2.e != xi8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (xi8Var2.g != xi8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new u41(xi8Var, i));
        }
        if (z) {
            uvb uvbVar2 = new uvb();
            if (!xi8Var2.a.p()) {
                Object obj5 = xi8Var2.b.a;
                xi8Var2.a.g(obj5, uvbVar2);
                int i14 = uvbVar2.c;
                int b = xi8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = xi8Var2.a.m(i14, this.a, 0L).a;
                lv6Var2 = this.a.b;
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
                lv6Var2 = null;
                obj2 = null;
            }
            a27 a27Var3 = xi8Var2.b;
            if (i2 == 0) {
                boolean c = a27Var3.c();
                a27 a27Var4 = xi8Var2.b;
                if (c) {
                    j4 = uvbVar2.a(a27Var4.b, a27Var4.c);
                    Z0 = Z0(xi8Var2);
                } else if (a27Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = uvbVar2.e;
                    j3 = uvbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (a27Var3.c()) {
                j4 = xi8Var2.s;
                Z0 = Z0(xi8Var2);
            } else {
                j2 = uvbVar2.e;
                j3 = xi8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = egc.i0(j4);
            long i02 = egc.i0(Z0);
            a27 a27Var5 = xi8Var2.b;
            mj8 mj8Var = new mj8(obj, i10, lv6Var2, obj2, i11, i0, i02, a27Var5.b, a27Var5.c);
            wvb wvbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                xi8 xi8Var3 = this.p0;
                Object obj6 = xi8Var3.b.a;
                xi8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, wvbVar2, 0L).a;
                lv6Var3 = wvbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                lv6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = egc.i0(j);
            if (this.p0.b.c()) {
                j5 = egc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            a27 a27Var6 = this.p0.b;
            this.m.c(11, new w64(i2, mj8Var, new mj8(obj3, l0, lv6Var3, obj4, i15, i03, j5, a27Var6.b, a27Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new wg(lv6Var, intValue, (byte) 8));
        }
        if (xi8Var2.f != xi8Var.f) {
            this.m.c(10, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
            if (xi8Var.f != null) {
                this.m.c(10, new ha6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        xi8 xi8Var4 = xi8Var;
                        lj8 lj8Var = (lj8) obj8;
                        switch (b2) {
                            case 0:
                                lj8Var.e(xi8Var4.g);
                                lj8Var.o(xi8Var4.g);
                                return;
                            case 1:
                                lj8Var.H(xi8Var4.e, xi8Var4.l);
                                return;
                            case 2:
                                lj8Var.t(xi8Var4.e);
                                return;
                            case 3:
                                lj8Var.p(xi8Var4.m, xi8Var4.l);
                                return;
                            case 4:
                                lj8Var.b(xi8Var4.n);
                                return;
                            case 5:
                                lj8Var.P(xi8Var4.m());
                                return;
                            case 6:
                                lj8Var.J(xi8Var4.o);
                                return;
                            case 7:
                                lj8Var.E(xi8Var4.f);
                                return;
                            case 8:
                                lj8Var.F(xi8Var4.f);
                                return;
                            default:
                                lj8Var.z((d6c) xi8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        b6c b6cVar = xi8Var2.i;
        b6c b6cVar2 = xi8Var.i;
        if (b6cVar != b6cVar2) {
            xd3 xd3Var = this.i;
            xd3Var.getClass();
            xd3Var.c = (sv4) b6cVar2.f;
            this.m.c(2, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new yu3(this.Q, (byte) 7));
        }
        if (i8 != 0) {
            this.m.c(3, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || xi8Var2.m != xi8Var.m) {
            this.m.c(5, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (xi8Var2.n != xi8Var.n) {
            this.m.c(6, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (xi8Var2.m() != xi8Var.m()) {
            this.m.c(7, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!xi8Var2.o.equals(xi8Var.o)) {
            this.m.c(12, new ha6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    xi8 xi8Var4 = xi8Var;
                    lj8 lj8Var = (lj8) obj8;
                    switch (b2) {
                        case 0:
                            lj8Var.e(xi8Var4.g);
                            lj8Var.o(xi8Var4.g);
                            return;
                        case 1:
                            lj8Var.H(xi8Var4.e, xi8Var4.l);
                            return;
                        case 2:
                            lj8Var.t(xi8Var4.e);
                            return;
                        case 3:
                            lj8Var.p(xi8Var4.m, xi8Var4.l);
                            return;
                        case 4:
                            lj8Var.b(xi8Var4.n);
                            return;
                        case 5:
                            lj8Var.P(xi8Var4.m());
                            return;
                        case 6:
                            lj8Var.J(xi8Var4.o);
                            return;
                        case 7:
                            lj8Var.E(xi8Var4.f);
                            return;
                        case 8:
                            lj8Var.F(xi8Var4.f);
                            return;
                        default:
                            lj8Var.z((d6c) xi8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (xi8Var2.p != xi8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((y64) it.next()).a.x1();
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
        mr5 mr5Var = this.A;
        usc uscVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    llb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                uscVar.c(z);
                mr5Var.a(s());
                return;
            }
        }
        uscVar.c(false);
        mr5Var.a(false);
    }

    @Override
    public final void y(lj8 lj8Var) {
        lj8Var.getClass();
        this.m.a(lj8Var);
    }

    @Override
    public final xvb y0() {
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
            String str = egc.a;
            Locale locale = Locale.US;
            String j = b00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                xjd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            llb.g(j);
        }
    }

    @Override
    public final long z() {
        xvb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return egc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
