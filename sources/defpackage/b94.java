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
public final class b94 implements eo8 {
    public final wu5 A;
    public final short B;
    public final cy4 C;
    public final ya0 D;
    public final a94 E;
    public final i37 F;
    public final i37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final c3a M;
    public x6a N;
    public vsa O;
    public ao8 P;
    public gz6 Q;
    public gz6 R;
    public ur4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public dva Z;
    public final n0c a;
    public y00 a0;
    public final pac b;
    public float b0;
    public final ao8 c;
    public float c0;
    public final tt2 d;
    public boolean d0;
    public final Context e;
    public w63 e0;
    public final b94 f;
    public final boolean f0;
    public final di0[] g;
    public boolean g0;
    public final di0[] h;
    public final int h0;
    public final vf3 i;
    public boolean i0;
    public final kpb j;
    public final gh3 j0;
    public final s84 k;
    public zoc k0;
    public final l94 l;
    public final short l0;
    public final xd6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final l0c o;
    public gz6 o0;
    public final ArrayList p;
    public on8 p0;
    public final boolean q;
    public int q0;
    public final m57 r;
    public long r0;
    public final nc3 s;
    public og2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final uc3 u;
    public final ipb v;
    public final w84 w;
    public final x84 x;
    public final hl4 y;
    public final kxc z;

    static {
        zy6.a("media3.exoplayer");
    }

    public b94(o84 o84Var) {
        boolean z;
        int i;
        byte b;
        b94 b94Var;
        boolean z2;
        a94 a94Var;
        b94 obj = new Object();
        obj.a = new n0c();
        obj.t0 = new ArrayList();
        obj.d = new tt2();
        try {
            ood.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + wkc.a + "]");
            Context context = o84Var.a;
            ipb ipbVar = o84Var.b;
            obj.e = context.getApplicationContext();
            o84Var.h.getClass();
            obj.s = new nc3(ipbVar);
            obj.h0 = o84Var.j;
            obj.a0 = o84Var.k;
            obj.Y = o84Var.l;
            obj.d0 = false;
            obj.B = o84Var.u;
            w84 w84Var = new w84(obj);
            obj.w = w84Var;
            obj.x = new Object();
            di0[] d = ((ye3) o84Var.c.get()).d(new Handler(o84Var.i), w84Var, w84Var, w84Var, w84Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            obj.h = new di0[d.length];
            int i2 = 0;
            while (true) {
                di0[] di0VarArr = obj.h;
                if (i2 >= di0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i2].b;
                di0VarArr[i2] = null;
                i2++;
            }
            vf3 vf3Var = (vf3) o84Var.e.get();
            obj.i = vf3Var;
            obj.r = (m57) o84Var.d.get();
            uc3 d2 = uc3.d(o84Var.g.b);
            obj.u = d2;
            obj.q = o84Var.m;
            obj.N = o84Var.n;
            obj.l0 = o84Var.p;
            obj.m0 = o84Var.q;
            obj.n0 = o84Var.r;
            obj.M = o84Var.o;
            Looper looper = o84Var.i;
            obj.t = looper;
            obj.v = ipbVar;
            obj.f = obj;
            obj.m = new xd6(new CopyOnWriteArraySet(), looper, looper.getThread(), ipbVar, new hu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new vsa();
            di0[] di0VarArr2 = obj.g;
            pac pacVar = new pac(new ti9[di0VarArr2.length], new n94[di0VarArr2.length], rac.b, null);
            obj.b = pacVar;
            obj.o = new l0c();
            zn8 zn8Var = new zn8();
            zn8Var.a.f(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            vf3Var.getClass();
            zn8Var.a(29, true);
            ao8 b3 = zn8Var.b();
            obj.c = b3;
            zn8 zn8Var2 = new zn8();
            w41 w41Var = zn8Var2.a;
            w41Var.e(b3.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = zn8Var2.b();
            obj.j = ipbVar.a(looper, null);
            s84 s84Var = new s84(obj, (byte) 0);
            obj.k = s84Var;
            obj.p0 = on8.k(pacVar);
            obj.s.W(obj, looper);
            jo8 jo8Var = new jo8(o84Var.B);
            l94 l94Var = new l94(obj.e, obj.g, obj.h, vf3Var, pacVar, (oe3) o84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, o84Var.s, o84Var.t, o84Var.C, looper, ipbVar, s84Var, jo8Var, obj.x, o84Var.D);
            kpb kpbVar = l94Var.h;
            obj.l = l94Var;
            Looper looper2 = l94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            gz6 gz6Var = gz6.M;
            obj.Q = gz6Var;
            obj.R = gz6Var;
            obj.o0 = gz6Var;
            obj.q0 = -1;
            obj.e0 = w63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = o84Var.z;
                    kpb a = ipbVar.a(l94Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh(context2, z3, (Object) obj, jo8Var, (byte) 17);
                    b94Var = obj;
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
                b94Var = obj;
            }
            b94 b94Var2 = b94Var;
            try {
                cy4 cy4Var = new cy4((Object) 0, looper2, looper, ipbVar, new s84(b94Var, b));
                b94Var2.C = cy4Var;
                cy4Var.m(new ux3(b94Var2, (byte) 12));
                Context context3 = o84Var.a;
                Looper looper3 = o84Var.i;
                w84 w84Var2 = b94Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = ipbVar.a(looper2, null);
                obj2.c = new z00(obj2, ipbVar.a(looper3, null), w84Var2);
                b94Var2.y = obj2;
                obj2.G();
                if (o84Var.v != Integer.MAX_VALUE && o84Var.w != Integer.MAX_VALUE && o84Var.x != Integer.MAX_VALUE && o84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                kxc kxcVar = new kxc(context, looper2, ipbVar);
                b94Var2.z = kxcVar;
                if (kxcVar.a != z2) {
                    kxcVar.a = z2;
                    kxcVar.a(z2, kxcVar.b);
                }
                b94Var2.A = new wu5(context, looper2, ipbVar);
                b94Var2.j0 = gh3.c;
                b94Var2.k0 = zoc.d;
                b94Var2.Z = dva.c;
                if (i >= 34) {
                    a94Var = new a94(b94Var2, context);
                } else {
                    a94Var = null;
                }
                b94Var2.E = a94Var;
                b94Var2.F = new i37((byte) 24);
                b94Var2.G = new i37((byte) 24);
                obj = b94Var2;
                obj.D = new ya0(obj, b94Var2.w, b94Var2.v, o84Var.v, o84Var.w, o84Var.x, o84Var.y);
                kpbVar.c(38, obj.M).b();
                y00 y00Var = obj.a0;
                kpbVar.getClass();
                jpb d3 = kpb.d();
                d3.a = kpbVar.a.obtainMessage(31, 0, 0, y00Var);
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
                obj = b94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(on8 on8Var) {
        n0c n0cVar = new n0c();
        l0c l0cVar = new l0c();
        on8Var.a.g(on8Var.b.a, l0cVar);
        long j = on8Var.c;
        if (j == -9223372036854775807L) {
            return on8Var.a.m(l0cVar.c, n0cVar, 0L).k;
        }
        return l0cVar.e + j;
    }

    public static on8 c1(on8 on8Var, int i) {
        on8 h = on8Var.h(i);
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
        on8 on8Var = this.p0;
        return on8Var.a.b(on8Var.b.a);
    }

    @Override
    public final void A0(int i, yy6 yy6Var) {
        r0(cu5.u(yy6Var), i, i + 1);
    }

    @Override
    public final zoc B() {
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
    public final void D0(yy6 yy6Var) {
        N0(cu5.u(yy6Var));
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
    public final oac G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final gh3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        on8 on8Var = this.p0;
        long j = 0;
        if (on8Var.k.d != on8Var.b.d) {
            return wkc.i0(on8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = on8Var.q;
        if (this.p0.k.c()) {
            on8 on8Var2 = this.p0;
            on8Var2.a.g(on8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        on8 on8Var3 = this.p0;
        o0c o0cVar = on8Var3.a;
        Object obj = on8Var3.k.a;
        l0c l0cVar = this.o;
        o0cVar.g(obj, l0cVar);
        return wkc.i0(j + l0cVar.e);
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
                o0c y0 = y0();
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
    public final void M(oac oacVar) {
        y1();
        vf3 vf3Var = this.i;
        vf3Var.getClass();
        oac G0 = G0();
        if (!oacVar.equals(vf3Var.f)) {
            vf3Var.m(oacVar);
        }
        if (!G0.equals(oacVar)) {
            this.m.e(19, new nw3(oacVar, (byte) 11));
        }
    }

    @Override
    public final gz6 M0() {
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
        p5f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            on8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        o0c y0 = y0();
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
        p5f.f(z);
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
        float h = wkc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new r84(h, (byte) 0));
    }

    public final on8 R0(on8 on8Var, int i, List list) {
        o0c o0cVar = on8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                z57 z57Var = new z57((ai0) list.get(i2), this.q);
                arrayList.add(z57Var);
                arrayList2.add(i2 + i, new y84(z57Var.b, z57Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                so8 so8Var = new so8(arrayList2, this.O);
                on8 d1 = d1(on8Var, so8Var, Y0(o0cVar, so8Var, X0(on8Var), V0(on8Var)));
                vsa vsaVar = this.O;
                kpb kpbVar = this.l.h;
                g94 g94Var = new g94(arrayList, vsaVar, -1, -9223372036854775807L);
                kpbVar.getClass();
                jpb d = kpb.d();
                d.a = kpbVar.a.obtainMessage(18, i, 0, g94Var);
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

    public final gz6 S0() {
        boolean z;
        o0c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        yy6 yy6Var = y0.m(l0(), this.a, 0L).b;
        ez6 a = this.o0.a();
        gz6 gz6Var = yy6Var.d;
        if (gz6Var != null) {
            cu5 cu5Var = gz6Var.L;
            byte[] bArr = gz6Var.k;
            CharSequence charSequence = gz6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = gz6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = gz6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = gz6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = gz6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = gz6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = gz6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = gz6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.f(z);
                a.h = l;
            }
            za9 za9Var = gz6Var.i;
            if (za9Var != null) {
                a.i = za9Var;
            }
            za9 za9Var2 = gz6Var.j;
            if (za9Var2 != null) {
                a.j = za9Var2;
            }
            Uri uri = gz6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, gz6Var.m);
                a.l = gz6Var.l;
            }
            Integer num = gz6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = gz6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = gz6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = gz6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = gz6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = gz6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = gz6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = gz6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = gz6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = gz6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = gz6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = gz6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = gz6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = gz6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = gz6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = gz6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = gz6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = gz6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = gz6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = gz6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = gz6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = gz6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = gz6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!cu5Var.isEmpty()) {
                a.K = cu5.q(cu5Var);
            }
        }
        return new gz6(a);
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
            arrayList.add(this.r.d((yy6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final n84 U() {
        y1();
        return this.p0.f;
    }

    public final no8 U0(mo8 mo8Var) {
        int X0 = X0(this.p0);
        o0c o0cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        l94 l94Var = this.l;
        return new no8(l94Var, mo8Var, o0cVar, X0, l94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(on8 on8Var) {
        n57 n57Var = on8Var.b;
        long j = on8Var.c;
        o0c o0cVar = on8Var.a;
        if (n57Var.c()) {
            Object obj = on8Var.b.a;
            l0c l0cVar = this.o;
            o0cVar.g(obj, l0cVar);
            if (j == -9223372036854775807L) {
                return wkc.i0(o0cVar.m(X0(on8Var), this.a, 0L).k);
            }
            return wkc.i0(j) + wkc.i0(l0cVar.e);
        }
        return wkc.i0(W0(on8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(on8 on8Var) {
        long j;
        if (on8Var.a.p()) {
            return wkc.T(this.r0);
        }
        if (on8Var.p) {
            j = on8Var.l();
        } else {
            j = on8Var.s;
        }
        if (on8Var.b.c()) {
            return j;
        }
        o0c o0cVar = on8Var.a;
        Object obj = on8Var.b.a;
        l0c l0cVar = this.o;
        o0cVar.g(obj, l0cVar);
        return j + l0cVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(on8 on8Var) {
        if (on8Var.a.p()) {
            return this.q0;
        }
        return on8Var.a.g(on8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(o0c o0cVar, so8 so8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!o0cVar.p() && !so8Var.p()) {
            Pair i3 = o0cVar.i(this.a, this.o, i, wkc.T(j));
            Object obj = i3.first;
            if (so8Var.b(obj) != -1) {
                return i3;
            }
            int T = l94.T(this.a, this.o, this.H, this.I, obj, o0cVar, so8Var);
            if (T != -1) {
                n0c n0cVar = this.a;
                so8Var.m(T, n0cVar, 0L);
                return e1(so8Var, T, wkc.i0(n0cVar.k));
            }
            return e1(so8Var, -1, -9223372036854775807L);
        }
        if (o0cVar.p() || !so8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(so8Var, i2, j2);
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
        on8 on8Var = this.p0;
        if (on8Var.e != 1) {
            return;
        }
        on8 f = on8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        on8 c1 = c1(f, i);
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
        o0c y0 = y0();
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
            on8 on8Var = this.p0;
            if (on8Var.k.equals(on8Var.b)) {
                return wkc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        o0c y0 = y0();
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
    public final void c(pn8 pn8Var) {
        y1();
        if (this.p0.o.equals(pn8Var)) {
            return;
        }
        on8 g = this.p0.g(pn8Var);
        this.J++;
        this.l.h.c(4, pn8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        o0c y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new pn8(f, j().b));
    }

    @Override
    public final void d0() {
        int e;
        o0c y0 = y0();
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

    public final on8 d1(on8 on8Var, o0c o0cVar, Pair pair) {
        boolean z;
        n57 n57Var;
        gac gacVar;
        pac pacVar;
        List list;
        int i;
        long j;
        if (!o0cVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
        o0c o0cVar2 = on8Var.a;
        long V0 = V0(on8Var);
        on8 j2 = on8Var.j(o0cVar);
        if (o0cVar.p()) {
            n57 n57Var2 = on8.u;
            long T = wkc.T(this.r0);
            gac gacVar2 = gac.d;
            pac pacVar2 = this.b;
            au5 au5Var = cu5.b;
            on8 c = j2.d(n57Var2, T, T, T, 0L, gacVar2, pacVar2, mh9.e).c(n57Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = wkc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            n57Var = new n57(pair.first);
        } else {
            n57Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = wkc.T(V0);
        if (!o0cVar2.p()) {
            T2 -= o0cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == o0cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = o0cVar.b(j2.k.a);
                if (b != -1 && o0cVar.f(b, this.o, false).c == o0cVar.g(n57Var.a, this.o).c) {
                    return j2;
                }
                o0cVar.g(n57Var.a, this.o);
                boolean c2 = n57Var.c();
                l0c l0cVar = this.o;
                if (c2) {
                    j = l0cVar.a(n57Var.b, n57Var.c);
                } else {
                    j = l0cVar.d;
                }
                n57 n57Var3 = n57Var;
                on8 c3 = j2.d(n57Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(n57Var3);
                c3.q = j;
                return c3;
            }
            n57 n57Var4 = n57Var;
            p5f.p(!n57Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            on8 d = j2.d(n57Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        n57 n57Var5 = n57Var;
        p5f.p(!n57Var5.c());
        if (!equals) {
            gacVar = gac.d;
            pacVar = this.b;
            au5 au5Var2 = cu5.b;
            list = mh9.e;
        } else {
            gacVar = j2.h;
            pacVar = j2.i;
            list = j2.j;
        }
        on8 c4 = j2.d(n57Var5, longValue, longValue, longValue, 0L, gacVar, pacVar, list).c(n57Var5);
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

    public final Pair e1(o0c o0cVar, int i, long j) {
        if (o0cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= o0cVar.o()) {
            i = o0cVar.a(this.I);
            j = wkc.i0(o0cVar.m(i, this.a, 0L).k);
        }
        return o0cVar.i(this.a, this.o, i, wkc.T(j));
    }

    @Override
    public final void f(long j) {
        k1(j);
    }

    @Override
    public final rac f0() {
        y1();
        return (rac) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        dva dvaVar = this.Z;
        if (i == dvaVar.a && i2 == dvaVar.b) {
            return;
        }
        this.Z = new dva(i, i2);
        og2 og2Var = this.s0;
        if (og2Var != null) {
            og2Var.execute(new zt(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new um0(i, i2, (byte) 1));
        m1(2, 14, new dva(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final gz6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        ood.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wkc.a + "] [" + zy6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.a(false);
        a94 a94Var = this.E;
        if (a94Var != null && Build.VERSION.SDK_INT >= 34) {
            a94Var.a();
        }
        ya0 ya0Var = this.D;
        ((kpb) ya0Var.f).f();
        ((b94) ya0Var.a).p0((j40) ya0Var.b);
        l94 l94Var = this.l;
        if (!l94Var.a0 && l94Var.r.getThread().isAlive()) {
            l94Var.a0 = true;
            tt2 tt2Var = new tt2(l94Var.F);
            l94Var.h.c(7, tt2Var).b();
            z = tt2Var.c(l94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new hu3((byte) 17));
        }
        this.m.d();
        this.j.f();
        uc3 uc3Var = this.u;
        nc3 nc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) uc3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            rf0 rf0Var = (rf0) it.next();
            if (rf0Var.b == nc3Var) {
                rf0Var.c = true;
                copyOnWriteArrayList.remove(rf0Var);
            }
        }
        on8 on8Var = this.p0;
        if (on8Var.p) {
            on8Var = on8Var.a();
            this.p0 = on8Var;
        }
        on8 c1 = c1(on8Var, 1);
        this.p0 = c1;
        on8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        nc3 nc3Var2 = this.s;
        kpb kpbVar = nc3Var2.n;
        kpbVar.getClass();
        kpbVar.e(new ab2(nc3Var2, (byte) 28));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = w63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            on8 on8Var2 = this.p0;
            if (on8Var2.a.b(on8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            on8 on8Var3 = this.p0;
            p5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", on8Var3.b.a, on8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            on8 on8Var = this.p0;
            n57 n57Var = on8Var.b;
            o0c o0cVar = on8Var.a;
            Object obj = n57Var.a;
            l0c l0cVar = this.o;
            o0cVar.g(obj, l0cVar);
            return wkc.i0(l0cVar.a(n57Var.b, n57Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final w63 h0() {
        y1();
        return this.e0;
    }

    public final on8 h1(on8 on8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(on8Var);
        long V0 = V0(on8Var);
        o0c o0cVar = on8Var.a;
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
        vsa vsaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = vsaVar.b;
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
        this.O = new vsa(iArr2, new Random(vsaVar.a.nextLong()));
        so8 so8Var = new so8(arrayList, this.O);
        on8 d1 = d1(on8Var, so8Var, Y0(o0cVar, so8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (l94.T(this.a, this.o, this.H, this.I, on8Var.b.a, o0cVar, so8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        vsa vsaVar2 = this.O;
        kpb kpbVar = this.l.h;
        kpbVar.getClass();
        jpb d = kpb.d();
        d.a = kpbVar.a.obtainMessage(20, i, i2, vsaVar2);
        d.b();
        return d1;
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(y00 y00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, y00Var);
        xd6 xd6Var = this.m;
        if (!equals) {
            this.a0 = y00Var;
            m1(1, 3, y00Var);
            xd6Var.c(20, new nw3(y00Var, (byte) 10));
        }
        y00 y00Var2 = this.a0;
        kpb kpbVar = this.l.h;
        kpbVar.getClass();
        jpb d = kpb.d();
        d.a = kpbVar.a.obtainMessage(31, z ? 1 : 0, 0, y00Var2);
        d.b();
        xd6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        w84 w84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != w84Var) {
                ood.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(w84Var);
            this.V = null;
        }
    }

    @Override
    public final pn8 j() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void j0(gz6 gz6Var) {
        y1();
        gz6Var.getClass();
        if (gz6Var.equals(this.R)) {
            return;
        }
        this.R = gz6Var;
        this.m.e(15, new s84(this, (byte) 3));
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
            p5f.f(z2);
            o0c o0cVar = this.p0.a;
            if (!o0cVar.p() && i >= o0cVar.o()) {
                return;
            }
            nc3 nc3Var = this.s;
            if (!nc3Var.r) {
                ok Q = nc3Var.Q();
                nc3Var.r = true;
                nc3Var.V(Q, -1, new nv2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                ood.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                i94 i94Var = new i94(this.p0);
                i94Var.a(1);
                b94 b94Var = this.k.b;
                b94Var.j.e(new i04(b94Var, i94Var, (byte) 9));
                return;
            }
            on8 on8Var = this.p0;
            int i2 = on8Var.e;
            if (i2 == 3 || (i2 == 4 && !o0cVar.p())) {
                on8Var = this.p0.h(2);
            }
            int l0 = l0();
            on8 d1 = d1(on8Var, o0cVar, e1(o0cVar, i, j));
            this.l.h.c(3, new k94(o0cVar, i, wkc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return wkc.i0(W0(this.p0));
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
        o0c y0 = y0();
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
        di0[] di0VarArr;
        di0[] di0VarArr2;
        for (di0 di0Var : this.g) {
            if (i == -1 || di0Var.b == i) {
                no8 U0 = U0(di0Var);
                p5f.p(!U0.f);
                U0.c = i2;
                p5f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (di0 di0Var2 : this.h) {
            if (di0Var2 != null && (i == -1 || di0Var2.b == i)) {
                no8 U02 = U0(di0Var2);
                p5f.p(!U02.f);
                U02.c = i2;
                p5f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        o0c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        n0c n0cVar = this.a;
        if (y0.m(l0, n0cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (wkc.E(n0cVar.f) - n0cVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 3);
            xd6 xd6Var = this.m;
            xd6Var.c(8, teVar);
            u1();
            xd6Var.b();
        }
    }

    public final void n1(ai0 ai0Var, boolean z) {
        y1();
        List singletonList = Collections.singletonList(ai0Var);
        y1();
        o1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final long o() {
        y1();
        return wkc.i0(this.p0.r);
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
            z57 z57Var = new z57((ai0) list.get(i3), this.q);
            arrayList2.add(z57Var);
            arrayList.add(i3, new y84(z57Var.b, z57Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        so8 so8Var = new so8(arrayList, this.O);
        boolean p = so8Var.p();
        int i4 = so8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = so8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        on8 d1 = d1(this.p0, so8Var, e1(so8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!so8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        on8 c1 = c1(d1, i5);
        this.l.h.c(17, new g94(arrayList2, this.O, i2, wkc.T(j2))).b();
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
    public final void p0(co8 co8Var) {
        boolean z;
        y1();
        co8Var.getClass();
        xd6 xd6Var = this.m;
        if (xd6Var.i) {
            if (Thread.currentThread() == xd6Var.a) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = xd6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            wd6 wd6Var = (wd6) it.next();
            if (wd6Var.a.equals(co8Var)) {
                vd6 vd6Var = xd6Var.c;
                wd6Var.d = true;
                if (vd6Var != null && wd6Var.c) {
                    wd6Var.c = false;
                    vd6Var.f(wd6Var.a, wd6Var.b.g());
                }
                copyOnWriteArraySet.remove(wd6Var);
            }
        }
    }

    public final void p1(x6a x6aVar) {
        y1();
        if (x6aVar == null) {
            x6aVar = x6a.f;
        }
        if (!this.N.equals(x6aVar)) {
            this.N = x6aVar;
            this.l.h.c(5, x6aVar).b();
        }
    }

    @Override
    public final ao8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(yy6 yy6Var) {
        N0(cu5.u(yy6Var));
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
        l94 l94Var = this.l;
        if (!l94Var.a0 && l94Var.r.getThread().isAlive()) {
            tt2 tt2Var = new tt2(l94Var.F);
            l94Var.h.c(30, new Pair(surface, tt2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = tt2Var.c(j);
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
            t1(new n84(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(yy6 yy6Var, long j) {
        T(cu5.u(yy6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        z0c z0cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((y84) arrayList.get(i3)).b.k.a((yy6) list.get(i3 - i))) {
                }
            }
            this.J++;
            kpb kpbVar = this.l.h;
            kpbVar.getClass();
            jpb d = kpb.d();
            d.a = kpbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                y84 y84Var = (y84) arrayList.get(i4);
                o0c o0cVar = y84Var.c;
                yy6 yy6Var = (yy6) list.get(i4 - i);
                if (o0cVar instanceof z0c) {
                    z0cVar = new z0c(((z0c) o0cVar).e, yy6Var);
                } else {
                    z0cVar = new z0c(o0cVar, yy6Var);
                }
                y84Var.c = z0cVar;
            }
            w1(this.p0.j(new so8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        on8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            ood.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        au5 au5Var = cu5.b;
        this.e0 = new w63(this.p0.s, mh9.e);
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
        p5f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            o0c y0 = y0();
            this.J++;
            wkc.S(i, min, min2, arrayList);
            vsa vsaVar = this.O;
            vsaVar.getClass();
            this.O = vsaVar;
            so8 so8Var = new so8(arrayList, this.O);
            on8 on8Var = this.p0;
            on8 d1 = d1(on8Var, so8Var, Y0(y0, so8Var, X0(on8Var), V0(this.p0)));
            vsa vsaVar2 = this.O;
            l94 l94Var = this.l;
            l94Var.getClass();
            l94Var.h.c(19, new h94(i, min, min2, vsaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(n84 n84Var) {
        on8 on8Var = this.p0;
        on8 c = on8Var.c(on8Var.b);
        c.q = c.s;
        c.r = 0L;
        on8 c1 = c1(c, 1);
        if (n84Var != null) {
            c1 = c1.f(n84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final yy6 u() {
        o0c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        o0c y0 = y0();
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
        ao8 ao8Var = this.P;
        String str = wkc.a;
        b94 b94Var = this.f;
        boolean m = b94Var.m();
        boolean c0 = b94Var.c0();
        boolean b1 = b94Var.b1();
        boolean a1 = b94Var.a1();
        boolean P0 = b94Var.P0();
        boolean u0 = b94Var.u0();
        boolean p = b94Var.y0().p();
        zn8 zn8Var = new zn8();
        zn8Var.a.e(this.c.a);
        boolean z7 = !m;
        zn8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        zn8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        zn8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        zn8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        zn8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        zn8Var.a(9, z5);
        zn8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        zn8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        zn8Var.a(12, z8);
        ao8 b = zn8Var.b();
        this.P = b;
        if (!b.equals(ao8Var)) {
            this.m.c(13, new s84(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            t84 t84Var = new t84((byte) 0, z);
            xd6 xd6Var = this.m;
            xd6Var.c(9, t84Var);
            u1();
            xd6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        on8 on8Var = this.p0;
        int i3 = on8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (on8Var.l == z && i3 == i2 && on8Var.m == i) {
            return;
        }
        this.J++;
        if (on8Var.p) {
            on8Var = on8Var.a();
        }
        on8 e = on8Var.e(i, i2, z);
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
        String str = wkc.a;
        long d = f2f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return wkc.i(jze.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final on8 on8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        yy6 yy6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        yy6 yy6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        yy6 yy6Var3;
        Object obj4;
        long j5;
        boolean z5;
        on8 on8Var2 = this.p0;
        this.p0 = on8Var;
        if (!on8Var.a.p()) {
            if (on8Var.a.b(on8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            p5f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", on8Var.b.a, on8Var.a.getClass().getName(), Integer.valueOf(on8Var.a.o())), z5);
        }
        boolean equals = on8Var2.a.equals(on8Var.a);
        n0c n0cVar = this.a;
        l0c l0cVar = this.o;
        o0c o0cVar = on8Var2.a;
        n57 n57Var = on8Var2.b;
        o0c o0cVar2 = on8Var.a;
        n57 n57Var2 = on8Var.b;
        if (o0cVar2.p() && o0cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (o0cVar2.p() != o0cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!o0cVar.m(o0cVar.g(n57Var.a, l0cVar).c, n0cVar, 0L).a.equals(o0cVar2.m(o0cVar2.g(n57Var2.a, l0cVar).c, n0cVar, 0L).a)) {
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
                    bqb.b();
                    return;
                }
            } else if (z && i2 == 0 && n57Var.d < n57Var2.d) {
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
            if (!on8Var.a.p()) {
                yy6Var = on8Var.a.m(on8Var.a.g(on8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                yy6Var = null;
            }
            this.o0 = gz6.M;
        } else {
            yy6Var = null;
        }
        if (booleanValue || !on8Var2.j.equals(on8Var.j)) {
            ez6 a = this.o0.a();
            List list = on8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                xl7 xl7Var = (xl7) list.get(i12);
                int i13 = i4;
                while (true) {
                    vl7[] vl7VarArr = xl7Var.a;
                    if (i13 < vl7VarArr.length) {
                        vl7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new gz6(a);
        }
        gz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (on8Var2.l != on8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (on8Var2.e != on8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (on8Var2.g != on8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new c61(on8Var, i));
        }
        if (z) {
            l0c l0cVar2 = new l0c();
            if (!on8Var2.a.p()) {
                Object obj5 = on8Var2.b.a;
                on8Var2.a.g(obj5, l0cVar2);
                int i14 = l0cVar2.c;
                int b = on8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = on8Var2.a.m(i14, this.a, 0L).a;
                yy6Var2 = this.a.b;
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
                yy6Var2 = null;
                obj2 = null;
            }
            n57 n57Var3 = on8Var2.b;
            if (i2 == 0) {
                boolean c = n57Var3.c();
                n57 n57Var4 = on8Var2.b;
                if (c) {
                    j4 = l0cVar2.a(n57Var4.b, n57Var4.c);
                    Z0 = Z0(on8Var2);
                } else if (n57Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = l0cVar2.e;
                    j3 = l0cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (n57Var3.c()) {
                j4 = on8Var2.s;
                Z0 = Z0(on8Var2);
            } else {
                j2 = l0cVar2.e;
                j3 = on8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = wkc.i0(j4);
            long i02 = wkc.i0(Z0);
            n57 n57Var5 = on8Var2.b;
            do8 do8Var = new do8(obj, i10, yy6Var2, obj2, i11, i0, i02, n57Var5.b, n57Var5.c);
            n0c n0cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                on8 on8Var3 = this.p0;
                Object obj6 = on8Var3.b.a;
                on8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, n0cVar2, 0L).a;
                yy6Var3 = n0cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                yy6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = wkc.i0(j);
            if (this.p0.b.c()) {
                j5 = wkc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            n57 n57Var6 = this.p0.b;
            this.m.c(11, new u84(i2, do8Var, new do8(obj3, l0, yy6Var3, obj4, i15, i03, j5, n57Var6.b, n57Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qh(yy6Var, intValue, (byte) 8));
        }
        if (on8Var2.f != on8Var.f) {
            this.m.c(10, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
            if (on8Var.f != null) {
                this.m.c(10, new ud6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        on8 on8Var4 = on8Var;
                        co8 co8Var = (co8) obj8;
                        switch (b2) {
                            case 0:
                                co8Var.f(on8Var4.g);
                                co8Var.o(on8Var4.g);
                                return;
                            case 1:
                                co8Var.H(on8Var4.e, on8Var4.l);
                                return;
                            case 2:
                                co8Var.t(on8Var4.e);
                                return;
                            case 3:
                                co8Var.p(on8Var4.m, on8Var4.l);
                                return;
                            case 4:
                                co8Var.c(on8Var4.n);
                                return;
                            case 5:
                                co8Var.P(on8Var4.m());
                                return;
                            case 6:
                                co8Var.J(on8Var4.o);
                                return;
                            case 7:
                                co8Var.E(on8Var4.f);
                                return;
                            case 8:
                                co8Var.F(on8Var4.f);
                                return;
                            default:
                                co8Var.z((rac) on8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        pac pacVar = on8Var2.i;
        pac pacVar2 = on8Var.i;
        if (pacVar != pacVar2) {
            vf3 vf3Var = this.i;
            vf3Var.getClass();
            vf3Var.c = (cy4) pacVar2.f;
            this.m.c(2, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new nw3(this.Q, (byte) 9));
        }
        if (i8 != 0) {
            this.m.c(3, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || on8Var2.m != on8Var.m) {
            this.m.c(5, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (on8Var2.n != on8Var.n) {
            this.m.c(6, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (on8Var2.m() != on8Var.m()) {
            this.m.c(7, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!on8Var2.o.equals(on8Var.o)) {
            this.m.c(12, new ud6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    on8 on8Var4 = on8Var;
                    co8 co8Var = (co8) obj8;
                    switch (b2) {
                        case 0:
                            co8Var.f(on8Var4.g);
                            co8Var.o(on8Var4.g);
                            return;
                        case 1:
                            co8Var.H(on8Var4.e, on8Var4.l);
                            return;
                        case 2:
                            co8Var.t(on8Var4.e);
                            return;
                        case 3:
                            co8Var.p(on8Var4.m, on8Var4.l);
                            return;
                        case 4:
                            co8Var.c(on8Var4.n);
                            return;
                        case 5:
                            co8Var.P(on8Var4.m());
                            return;
                        case 6:
                            co8Var.J(on8Var4.o);
                            return;
                        case 7:
                            co8Var.E(on8Var4.f);
                            return;
                        case 8:
                            co8Var.F(on8Var4.f);
                            return;
                        default:
                            co8Var.z((rac) on8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (on8Var2.p != on8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((w84) it.next()).a.x1();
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
        wu5 wu5Var = this.A;
        kxc kxcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    bqb.b();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                kxcVar.b(z);
                wu5Var.a(s());
                return;
            }
        }
        kxcVar.b(false);
        wu5Var.a(false);
    }

    @Override
    public final void y(co8 co8Var) {
        co8Var.getClass();
        this.m.a(co8Var);
    }

    @Override
    public final o0c y0() {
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
            String str = wkc.a;
            Locale locale = Locale.US;
            String j = k10.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                ood.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            bqb.d(j);
        }
    }

    @Override
    public final long z() {
        o0c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return wkc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
