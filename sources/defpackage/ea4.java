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
public final class ea4 implements po8 {
    public final zv5 A;
    public final short B;
    public final sz4 C;
    public final sb0 D;
    public final da4 E;
    public final v37 F;
    public final v37 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final j3a M;
    public g7a N;
    public esa O;
    public lo8 P;
    public vz6 Q;
    public vz6 R;
    public dt4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public vua Z;
    public final bne a;
    public n10 a0;
    public final gxe b;
    public float b0;
    public final lo8 c;
    public float c0;
    public final qt2 d;
    public boolean d0;
    public final Context e;
    public k63 e0;
    public final ea4 f;
    public final boolean f0;
    public final ui0[] g;
    public boolean g0;
    public final ui0[] h;
    public final int h0;
    public final gg3 i;
    public boolean i0;
    public final cpb j;
    public final hi3 j0;
    public final u94 k;
    public edf k0;
    public final oa4 l;
    public final short l0;
    public final ze6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final zme o;
    public vz6 o0;
    public final ArrayList p;
    public yn8 p0;
    public final boolean q;
    public int q0;
    public final z57 r;
    public long r0;
    public final ic3 s;
    public ig2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final tc3 u;
    public final apb v;
    public final y94 w;
    public final z94 x;
    public final sm4 y;
    public final wlf z;

    static {
        oz6.a("media3.exoplayer");
    }

    public ea4(o94 o94Var) {
        boolean z;
        int i;
        ea4 ea4Var;
        boolean z2;
        da4 da4Var;
        ea4 obj = new Object();
        obj.a = new bne();
        obj.t0 = new ArrayList();
        obj.d = new qt2();
        try {
            cdg.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "]");
            Context context = o94Var.a;
            obj.e = context.getApplicationContext();
            g51 g51Var = o94Var.h;
            apb apbVar = o94Var.b;
            g51Var.getClass();
            obj.s = new ic3(apbVar);
            obj.h0 = o94Var.j;
            obj.a0 = o94Var.k;
            obj.Y = o94Var.l;
            obj.d0 = false;
            obj.B = o94Var.u;
            y94 y94Var = new y94(obj);
            obj.w = y94Var;
            obj.x = new Object();
            Handler handler = new Handler(o94Var.i);
            xi9 xi9Var = (xi9) o94Var.c.get();
            ui0[] b = xi9Var.b(handler, y94Var, y94Var, y94Var, y94Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            obj.h = new ui0[b.length];
            int i2 = 0;
            while (true) {
                ui0[] ui0VarArr = obj.h;
                if (i2 >= ui0VarArr.length) {
                    break;
                }
                xi9Var.a(obj.g[i2]);
                ui0VarArr[i2] = null;
                i2++;
            }
            gg3 gg3Var = (gg3) o94Var.e.get();
            obj.i = gg3Var;
            obj.r = (z57) o94Var.d.get();
            tc3 d = tc3.d(o94Var.g.b);
            obj.u = d;
            obj.q = o94Var.m;
            obj.N = o94Var.n;
            obj.l0 = o94Var.p;
            obj.m0 = o94Var.q;
            obj.n0 = o94Var.r;
            obj.M = o94Var.o;
            Looper looper = o94Var.i;
            obj.t = looper;
            apb apbVar2 = o94Var.b;
            obj.v = apbVar2;
            obj.f = obj;
            obj.m = new ze6(new CopyOnWriteArraySet(), looper, looper.getThread(), apbVar2, new as3(obj, (byte) 23), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new esa();
            ui0[] ui0VarArr2 = obj.g;
            gxe gxeVar = new gxe(new vi9[ui0VarArr2.length], new ra4[ui0VarArr2.length], ixe.b, null);
            obj.b = gxeVar;
            obj.o = new zme();
            ko8 ko8Var = new ko8();
            ko8Var.a.g(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            gg3Var.getClass();
            ko8Var.a(29, true);
            lo8 b2 = ko8Var.b();
            obj.c = b2;
            ko8 ko8Var2 = new ko8();
            e51 e51Var = ko8Var2.a;
            e51Var.e(b2.a);
            e51Var.c(4);
            e51Var.c(10);
            obj.P = ko8Var2.b();
            obj.j = apbVar2.a(looper, null);
            u94 u94Var = new u94(obj, (byte) 0);
            obj.k = u94Var;
            obj.p0 = yn8.k(gxeVar);
            obj.s.W(obj, looper);
            uo8 uo8Var = new uo8(o94Var.B);
            oa4 oa4Var = new oa4(obj.e, obj.g, obj.h, gg3Var, gxeVar, (ve3) o94Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, o94Var.s, o94Var.t, o94Var.C, looper, apbVar2, u94Var, uo8Var, obj.x, o94Var.D);
            cpb cpbVar = oa4Var.h;
            obj.l = oa4Var;
            Looper looper2 = oa4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            vz6 vz6Var = vz6.M;
            obj.Q = vz6Var;
            obj.R = vz6Var;
            obj.o0 = vz6Var;
            obj.q0 = -1;
            obj.e0 = k63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = o94Var.z;
                    cpb a = apbVar2.a(oa4Var.r, null);
                    i = i3;
                    di diVar = new di(context2, z3, (Object) obj, uo8Var, (byte) 17);
                    ea4Var = obj;
                    a.f(diVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                ea4Var = obj;
            }
            ea4 ea4Var2 = ea4Var;
            try {
                sz4 sz4Var = new sz4((Object) 0, looper2, looper, apbVar2, new u94(ea4Var, (byte) 1));
                ea4Var2.C = sz4Var;
                sz4Var.m(new wy3(ea4Var2, (byte) 14));
                sm4 sm4Var = new sm4(o94Var.a, looper2, o94Var.i, ea4Var2.w, apbVar2);
                ea4Var2.y = sm4Var;
                sm4Var.M();
                if (o94Var.v != Integer.MAX_VALUE && o94Var.w != Integer.MAX_VALUE && o94Var.x != Integer.MAX_VALUE && o94Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wlf wlfVar = new wlf(context, looper2, apbVar2);
                ea4Var2.z = wlfVar;
                if (wlfVar.a != z2) {
                    wlfVar.a = z2;
                    wlfVar.a(z2, wlfVar.b);
                }
                ea4Var2.A = new zv5(context, looper2, apbVar2);
                ea4Var2.j0 = hi3.c;
                ea4Var2.k0 = edf.d;
                ea4Var2.Z = vua.c;
                if (i >= 34) {
                    da4Var = new da4(ea4Var2, context);
                } else {
                    da4Var = null;
                }
                ea4Var2.E = da4Var;
                ea4Var2.F = new v37((byte) 29);
                ea4Var2.G = new v37((byte) 29);
                obj = ea4Var2;
                obj.D = new sb0(obj, ea4Var2.w, ea4Var2.v, o94Var.v, o94Var.w, o94Var.x, o94Var.y);
                cpbVar.c(38, obj.M).b();
                cpbVar.d(obj.a0, 31, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = ea4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(yn8 yn8Var) {
        bne bneVar = new bne();
        zme zmeVar = new zme();
        yn8Var.a.g(yn8Var.b.a, zmeVar);
        long j = yn8Var.c;
        if (j == -9223372036854775807L) {
            return yn8Var.a.m(zmeVar.c, bneVar, 0L).k;
        }
        return zmeVar.e + j;
    }

    public static yn8 d1(yn8 yn8Var, int i) {
        yn8 h = yn8Var.h(i);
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
        yn8 yn8Var = this.p0;
        return yn8Var.a.b(yn8Var.b.a);
    }

    @Override
    public final void A0(int i, nz6 nz6Var) {
        r0(dv5.u(nz6Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        zv5 zv5Var = this.A;
        wlf wlfVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    vce.a();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                wlfVar.b(z);
                zv5Var.a(s());
                return;
            }
        }
        wlfVar.b(false);
        zv5Var.a(false);
    }

    @Override
    public final edf B() {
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
            String str = t7f.a;
            Locale locale = Locale.US;
            String j = h50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                cdg.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            vce.b(j);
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
    public final void D0(nz6 nz6Var) {
        N0(dv5.u(nz6Var));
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
    public final fxe G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final hi3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        yn8 yn8Var = this.p0;
        long j = 0;
        if (yn8Var.k.d != yn8Var.b.d) {
            return t7f.n0(yn8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = yn8Var.q;
        if (this.p0.k.c()) {
            yn8 yn8Var2 = this.p0;
            yn8Var2.a.g(yn8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        yn8 yn8Var3 = this.p0;
        cne cneVar = yn8Var3.a;
        Object obj = yn8Var3.k.a;
        zme zmeVar = this.o;
        cneVar.g(obj, zmeVar);
        return t7f.n0(j + zmeVar.e);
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
                cne y0 = y0();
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
    public final void M(fxe fxeVar) {
        B1();
        gg3 gg3Var = this.i;
        gg3Var.getClass();
        fxe G0 = G0();
        if (!fxeVar.equals(gg3Var.f)) {
            gg3Var.m(fxeVar);
        }
        if (!G0.equals(fxeVar)) {
            this.m.e(19, new tu3(fxeVar, (byte) 12));
        }
    }

    @Override
    public final vz6 M0() {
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
        evh.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            yn8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        cne y0 = y0();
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
        evh.f(z);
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
        float i = t7f.i(f, 0.0f, 1.0f);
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

    public final yn8 R0(yn8 yn8Var, int i, List list) {
        cne cneVar = yn8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                m67 m67Var = new m67((ri0) list.get(i2), this.q);
                arrayList.add(m67Var);
                arrayList2.add(i2 + i, new aa4(m67Var.b, m67Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                dp8 dp8Var = new dp8(arrayList2, this.O);
                yn8 e1 = e1(yn8Var, dp8Var, Z0(cneVar, dp8Var, Y0(yn8Var), W0(yn8Var)));
                this.l.h.d(new ja4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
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

    public final vz6 S0() {
        boolean z;
        cne y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        nz6 nz6Var = y0.m(l0(), this.a, 0L).b;
        tz6 a = this.o0.a();
        vz6 vz6Var = nz6Var.d;
        if (vz6Var != null) {
            dv5 dv5Var = vz6Var.L;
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
                evh.f(z);
                a.h = l;
            }
            hb9 hb9Var = vz6Var.i;
            if (hb9Var != null) {
                a.i = hb9Var;
            }
            hb9 hb9Var2 = vz6Var.j;
            if (hb9Var2 != null) {
                a.j = hb9Var2;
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
            if (!dv5Var.isEmpty()) {
                a.K = dv5.q(dv5Var);
            }
        }
        return new vz6(a);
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
    public final n94 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((nz6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final yo8 V0(xo8 xo8Var) {
        int Y0 = Y0(this.p0);
        cne cneVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        oa4 oa4Var = this.l;
        return new yo8(oa4Var, xo8Var, cneVar, Y0, oa4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(yn8 yn8Var) {
        a67 a67Var = yn8Var.b;
        long j = yn8Var.c;
        cne cneVar = yn8Var.a;
        if (a67Var.c()) {
            Object obj = yn8Var.b.a;
            zme zmeVar = this.o;
            cneVar.g(obj, zmeVar);
            if (j == -9223372036854775807L) {
                return t7f.n0(cneVar.m(Y0(yn8Var), this.a, 0L).k);
            }
            return t7f.n0(j) + t7f.n0(zmeVar.e);
        }
        return t7f.n0(X0(yn8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(yn8 yn8Var) {
        long j;
        if (yn8Var.a.p()) {
            return t7f.X(this.r0);
        }
        if (yn8Var.p) {
            j = yn8Var.l();
        } else {
            j = yn8Var.s;
        }
        if (yn8Var.b.c()) {
            return j;
        }
        cne cneVar = yn8Var.a;
        Object obj = yn8Var.b.a;
        zme zmeVar = this.o;
        cneVar.g(obj, zmeVar);
        return j + zmeVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(yn8 yn8Var) {
        if (yn8Var.a.p()) {
            return this.q0;
        }
        return yn8Var.a.g(yn8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(cne cneVar, dp8 dp8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!cneVar.p() && !dp8Var.p()) {
            Pair i3 = cneVar.i(this.a, this.o, i, t7f.X(j));
            Object obj = i3.first;
            if (dp8Var.b(obj) != -1) {
                return i3;
            }
            int T = oa4.T(this.a, this.o, this.H, this.I, obj, cneVar, dp8Var);
            if (T != -1) {
                bne bneVar = this.a;
                dp8Var.m(T, bneVar, 0L);
                return f1(dp8Var, T, t7f.n0(bneVar.k));
            }
            return f1(dp8Var, -1, -9223372036854775807L);
        }
        if (cneVar.p() || !dp8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(dp8Var, i2, j2);
    }

    @Override
    public final void a() {
        int i;
        B1();
        yn8 yn8Var = this.p0;
        if (yn8Var.e != 1) {
            return;
        }
        yn8 f = yn8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        yn8 d1 = d1(f, i);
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
            yn8 yn8Var = this.p0;
            if (yn8Var.k.equals(yn8Var.b)) {
                return t7f.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        cne y0 = y0();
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
    public final void c(zn8 zn8Var) {
        B1();
        if (this.p0.o.equals(zn8Var)) {
            return;
        }
        yn8 g = this.p0.g(zn8Var);
        this.J++;
        this.l.h.c(4, zn8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        cne y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        cne y0 = y0();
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
        cne y0 = y0();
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
        c(new zn8(f, j().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final yn8 e1(yn8 yn8Var, cne cneVar, Pair pair) {
        boolean z;
        a67 a67Var;
        xwe xweVar;
        gxe gxeVar;
        List list;
        int i;
        long j;
        if (!cneVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        cne cneVar2 = yn8Var.a;
        long W0 = W0(yn8Var);
        yn8 j2 = yn8Var.j(cneVar);
        if (cneVar.p()) {
            a67 a67Var2 = yn8.u;
            long X = t7f.X(this.r0);
            xwe xweVar2 = xwe.d;
            gxe gxeVar2 = this.b;
            xr4 xr4Var = dv5.b;
            yn8 c = j2.d(a67Var2, X, X, X, 0L, xweVar2, gxeVar2, oh9.e).c(a67Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = t7f.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            a67Var = new a67(pair.first);
        } else {
            a67Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = t7f.X(W0);
        if (!cneVar2.p()) {
            X2 -= cneVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == cneVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = cneVar.b(j2.k.a);
                if (b != -1 && cneVar.f(b, this.o, false).c == cneVar.g(a67Var.a, this.o).c) {
                    return j2;
                }
                cneVar.g(a67Var.a, this.o);
                boolean c2 = a67Var.c();
                zme zmeVar = this.o;
                if (c2) {
                    j = zmeVar.a(a67Var.b, a67Var.c);
                } else {
                    j = zmeVar.d;
                }
                a67 a67Var3 = a67Var;
                yn8 c3 = j2.d(a67Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(a67Var3);
                c3.q = j;
                return c3;
            }
            a67 a67Var4 = a67Var;
            evh.q(!a67Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            yn8 d = j2.d(a67Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        a67 a67Var5 = a67Var;
        evh.q(!a67Var5.c());
        if (!equals) {
            xweVar = xwe.d;
            gxeVar = this.b;
            xr4 xr4Var2 = dv5.b;
            list = oh9.e;
        } else {
            xweVar = j2.h;
            gxeVar = j2.i;
            list = j2.j;
        }
        yn8 c4 = j2.d(a67Var5, longValue, longValue, longValue, 0L, xweVar, gxeVar, list).c(a67Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final ixe f0() {
        B1();
        return (ixe) this.p0.i.e;
    }

    public final Pair f1(cne cneVar, int i, long j) {
        if (cneVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= cneVar.o()) {
            i = cneVar.a(this.I);
            j = t7f.n0(cneVar.m(i, this.a, 0L).k);
        }
        return cneVar.i(this.a, this.o, i, t7f.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final vz6 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        vua vuaVar = this.Z;
        if (i == vuaVar.a && i2 == vuaVar.b) {
            return;
        }
        this.Z = new vua(i, i2);
        ig2 ig2Var = this.s0;
        if (ig2Var != null) {
            ig2Var.execute(new mu(this, i, i2, (byte) 6));
            return;
        }
        this.m.e(24, new ln0(i, i2, (byte) 1));
        n1(2, 14, new vua(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            yn8 yn8Var = this.p0;
            a67 a67Var = yn8Var.b;
            cne cneVar = yn8Var.a;
            Object obj = a67Var.a;
            zme zmeVar = this.o;
            cneVar.g(obj, zmeVar);
            return t7f.n0(zmeVar.a(a67Var.b, a67Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final k63 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        cdg.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + t7f.a + "] [" + oz6.b() + "]");
        B1();
        this.y.M();
        this.z.b(false);
        this.A.a(false);
        da4 da4Var = this.E;
        if (da4Var != null && Build.VERSION.SDK_INT >= 34) {
            da4Var.a();
        }
        sb0 sb0Var = this.D;
        ((cpb) sb0Var.f).h();
        ((ea4) sb0Var.a).p0((c50) sb0Var.b);
        oa4 oa4Var = this.l;
        if (!oa4Var.d0 && oa4Var.r.getThread().isAlive()) {
            oa4Var.d0 = true;
            qt2 qt2Var = new qt2(oa4Var.I);
            oa4Var.h.c(7, qt2Var).b();
            z = qt2Var.c(oa4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new as3((byte) 22));
        }
        this.m.d();
        this.j.h();
        tc3 tc3Var = this.u;
        ic3 ic3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) tc3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ig0 ig0Var = (ig0) it.next();
            if (ig0Var.b == ic3Var) {
                ig0Var.c = true;
                copyOnWriteArrayList.remove(ig0Var);
            }
        }
        yn8 yn8Var = this.p0;
        if (yn8Var.p) {
            yn8Var = yn8Var.a();
            this.p0 = yn8Var;
        }
        yn8 d1 = d1(yn8Var, 1);
        this.p0 = d1;
        yn8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        ic3 ic3Var2 = this.s;
        cpb cpbVar = ic3Var2.n;
        cpbVar.getClass();
        cpbVar.f(new va2(ic3Var2, (byte) 28));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = k63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            yn8 yn8Var2 = this.p0;
            if (yn8Var2.a.b(yn8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            yn8 yn8Var3 = this.p0;
            evh.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", yn8Var3.b.a, yn8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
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
        ze6 ze6Var = this.m;
        if (!equals) {
            this.a0 = n10Var;
            n1(1, 3, n10Var);
            ze6Var.c(20, new tu3(n10Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        ze6Var.b();
    }

    public final yn8 i1(yn8 yn8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(yn8Var);
        long W0 = W0(yn8Var);
        cne cneVar = yn8Var.a;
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
        esa esaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = esaVar.b;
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
        this.O = new esa(iArr2, new Random(esaVar.a.nextLong()));
        dp8 dp8Var = new dp8(arrayList, this.O);
        yn8 e1 = e1(yn8Var, dp8Var, Z0(cneVar, dp8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (oa4.T(this.a, this.o, this.H, this.I, yn8Var.b.a, cneVar, dp8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final zn8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(vz6 vz6Var) {
        B1();
        vz6Var.getClass();
        if (vz6Var.equals(this.R)) {
            return;
        }
        this.R = vz6Var;
        this.m.e(15, new u94(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        y94 y94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != y94Var) {
                cdg.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(y94Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return t7f.n0(X0(this.p0));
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
            evh.f(z2);
            cne cneVar = this.p0.a;
            if (!cneVar.p() && i >= cneVar.o()) {
                return;
            }
            ic3 ic3Var = this.s;
            if (!ic3Var.r) {
                al Q = ic3Var.Q();
                ic3Var.r = true;
                ic3Var.V(Q, -1, new zn2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                cdg.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                la4 la4Var = new la4(this.p0);
                la4Var.a(1);
                ea4 ea4Var = this.k.b;
                ea4Var.j.f(new b04(ea4Var, la4Var, (byte) 10));
                return;
            }
            yn8 yn8Var = this.p0;
            int i2 = yn8Var.e;
            if (i2 == 3 || (i2 == 4 && !cneVar.p())) {
                yn8Var = this.p0.h(2);
            }
            int l0 = l0();
            yn8 e1 = e1(yn8Var, cneVar, f1(cneVar, i, j));
            this.l.h.c(3, new na4(cneVar, i, t7f.X(j))).b();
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
        cne y0 = y0();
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
        cne y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        bne bneVar = this.a;
        if (y0.m(l0, bneVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (t7f.G(bneVar.f) - bneVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            xf xfVar = new xf(i, (byte) 4);
            ze6 ze6Var = this.m;
            ze6Var.c(8, xfVar);
            x1();
            ze6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        ui0[] ui0VarArr;
        ui0[] ui0VarArr2;
        for (ui0 ui0Var : this.g) {
            if (i == -1 || ui0Var.b == i) {
                yo8 V0 = V0(ui0Var);
                evh.q(!V0.f);
                V0.c = i2;
                evh.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (ui0 ui0Var2 : this.h) {
            if (ui0Var2 != null && (i == -1 || ui0Var2.b == i)) {
                yo8 V02 = V0(ui0Var2);
                evh.q(!V02.f);
                V02.c = i2;
                evh.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return t7f.n0(this.p0.r);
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
    public final void p0(no8 no8Var) {
        boolean z;
        B1();
        no8Var.getClass();
        ze6 ze6Var = this.m;
        if (ze6Var.j) {
            if (Thread.currentThread() == ze6Var.b) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = ze6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ye6 ye6Var = (ye6) it.next();
            if (ye6Var.a.equals(no8Var)) {
                xe6 xe6Var = ze6Var.d;
                ye6Var.d = true;
                if (xe6Var != null && ye6Var.c) {
                    ye6Var.c = false;
                    xe6Var.h(ye6Var.a, ye6Var.b.h());
                }
                copyOnWriteArraySet.remove(ye6Var);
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
            m67 m67Var = new m67((ri0) list.get(i3), this.q);
            arrayList2.add(m67Var);
            arrayList.add(i3, new aa4(m67Var.b, m67Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        dp8 dp8Var = new dp8(arrayList, this.O);
        boolean p = dp8Var.p();
        int i4 = dp8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = dp8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        yn8 e1 = e1(this.p0, dp8Var, f1(dp8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!dp8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        yn8 d1 = d1(e1, i5);
        this.l.h.c(17, new ja4(arrayList2, this.O, i2, t7f.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final lo8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(nz6 nz6Var) {
        N0(dv5.u(nz6Var));
    }

    public final void q1(g7a g7aVar) {
        B1();
        if (g7aVar == null) {
            g7aVar = g7a.f;
        }
        if (!this.N.equals(g7aVar)) {
            this.N = g7aVar;
            this.l.h.c(5, g7aVar).b();
        }
    }

    @Override
    public final void r(nz6 nz6Var, long j) {
        T(dv5.u(nz6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        rne rneVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((aa4) arrayList.get(i3)).b.k.a((nz6) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                aa4 aa4Var = (aa4) arrayList.get(i4);
                cne cneVar = aa4Var.c;
                nz6 nz6Var = (nz6) list.get(i4 - i);
                if (cneVar instanceof rne) {
                    rneVar = new rne(((rne) cneVar).e, nz6Var);
                } else {
                    rneVar = new rne(cneVar, nz6Var);
                }
                aa4Var.c = rneVar;
            }
            z1(this.p0.j(new dp8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        yn8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(saf.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            as3.e("Could not find required lib-effect dependencies.", e);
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

    public final void s1(kaf kafVar) {
        B1();
        yo8 V0 = V0(this.x);
        evh.q(!V0.f);
        V0.c = (byte) 7;
        evh.q(!V0.f);
        V0.d = kafVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        xr4 xr4Var = dv5.b;
        this.e0 = new k63(this.p0.s, oh9.e);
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
        evh.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            cne y0 = y0();
            this.J++;
            t7f.W(i, min, min2, arrayList);
            esa esaVar = this.O;
            esaVar.getClass();
            this.O = esaVar;
            dp8 dp8Var = new dp8(arrayList, this.O);
            yn8 yn8Var = this.p0;
            yn8 e1 = e1(yn8Var, dp8Var, Z0(y0, dp8Var, Y0(yn8Var), W0(this.p0)));
            esa esaVar2 = this.O;
            oa4 oa4Var = this.l;
            oa4Var.getClass();
            oa4Var.h.c(19, new ka4(i, min, min2, esaVar2)).b();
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
        oa4 oa4Var = this.l;
        if (!oa4Var.d0 && oa4Var.r.getThread().isAlive()) {
            qt2 qt2Var = new qt2(oa4Var.I);
            oa4Var.h.c(30, new Pair(surface, qt2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = qt2Var.c(j);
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
            w1(new n94(2, new pa4(3), 1003));
        }
    }

    @Override
    public final nz6 u() {
        cne y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        cne y0 = y0();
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
            v94 v94Var = new v94((byte) 0, z);
            ze6 ze6Var = this.m;
            ze6Var.c(9, v94Var);
            x1();
            ze6Var.b();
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
            cdg.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        return t7f.j(t7f.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(n94 n94Var) {
        yn8 yn8Var = this.p0;
        yn8 c = yn8Var.c(yn8Var.b);
        c.q = c.s;
        c.r = 0L;
        yn8 d1 = d1(c, 1);
        if (n94Var != null) {
            d1 = d1.f(n94Var);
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
        lo8 lo8Var = this.P;
        String str = t7f.a;
        ea4 ea4Var = this.f;
        boolean m = ea4Var.m();
        boolean c0 = ea4Var.c0();
        boolean c1 = ea4Var.c1();
        boolean b1 = ea4Var.b1();
        boolean P0 = ea4Var.P0();
        boolean u0 = ea4Var.u0();
        boolean p = ea4Var.y0().p();
        ko8 ko8Var = new ko8();
        ko8Var.a.e(this.c.a);
        boolean z7 = !m;
        ko8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        ko8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        ko8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ko8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        ko8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ko8Var.a(9, z5);
        ko8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        ko8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        ko8Var.a(12, z8);
        lo8 b = ko8Var.b();
        this.P = b;
        if (!b.equals(lo8Var)) {
            this.m.c(13, new u94(this, (byte) 2));
        }
    }

    @Override
    public final void y(no8 no8Var) {
        no8Var.getClass();
        this.m.a(no8Var);
    }

    @Override
    public final cne y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        yn8 yn8Var = this.p0;
        int i3 = yn8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (yn8Var.l == z && i3 == i2 && yn8Var.m == i) {
            return;
        }
        this.J++;
        if (yn8Var.p) {
            yn8Var = yn8Var.a();
        }
        yn8 e = yn8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        cne y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return t7f.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final yn8 yn8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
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
        long a1;
        Object obj3;
        nz6 nz6Var3;
        Object obj4;
        long j5;
        boolean z5;
        yn8 yn8Var2 = this.p0;
        this.p0 = yn8Var;
        if (!yn8Var.a.p()) {
            if (yn8Var.a.b(yn8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            evh.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", yn8Var.b.a, yn8Var.a.getClass().getName(), Integer.valueOf(yn8Var.a.o())), z5);
        }
        boolean equals = yn8Var2.a.equals(yn8Var.a);
        bne bneVar = this.a;
        zme zmeVar = this.o;
        cne cneVar = yn8Var2.a;
        a67 a67Var = yn8Var2.b;
        cne cneVar2 = yn8Var.a;
        a67 a67Var2 = yn8Var.b;
        if (cneVar2.p() && cneVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (cneVar2.p() != cneVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!cneVar.m(cneVar.g(a67Var.a, zmeVar).c, bneVar, 0L).a.equals(cneVar2.m(cneVar2.g(a67Var2.a, zmeVar).c, bneVar, 0L).a)) {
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
                    vce.a();
                    return;
                }
            } else if (z && i2 == 0 && a67Var.d < a67Var2.d) {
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
            if (!yn8Var.a.p()) {
                nz6Var = yn8Var.a.m(yn8Var.a.g(yn8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                nz6Var = null;
            }
            this.o0 = vz6.M;
        } else {
            nz6Var = null;
        }
        if (booleanValue || !yn8Var2.j.equals(yn8Var.j)) {
            tz6 a = this.o0.a();
            List list = yn8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                jm7 jm7Var = (jm7) list.get(i12);
                int i13 = i4;
                while (true) {
                    hm7[] hm7VarArr = jm7Var.a;
                    if (i13 < hm7VarArr.length) {
                        hm7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new vz6(a);
        }
        vz6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (yn8Var2.l != yn8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (yn8Var2.e != yn8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (yn8Var2.g != yn8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new j61(yn8Var, i));
        }
        if (z) {
            zme zmeVar2 = new zme();
            if (!yn8Var2.a.p()) {
                Object obj5 = yn8Var2.b.a;
                yn8Var2.a.g(obj5, zmeVar2);
                int i14 = zmeVar2.c;
                int b = yn8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = yn8Var2.a.m(i14, this.a, 0L).a;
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
            a67 a67Var3 = yn8Var2.b;
            if (i2 == 0) {
                boolean c = a67Var3.c();
                a67 a67Var4 = yn8Var2.b;
                if (c) {
                    j4 = zmeVar2.a(a67Var4.b, a67Var4.c);
                    a1 = a1(yn8Var2);
                } else if (a67Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = zmeVar2.e;
                    j3 = zmeVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (a67Var3.c()) {
                j4 = yn8Var2.s;
                a1 = a1(yn8Var2);
            } else {
                j2 = zmeVar2.e;
                j3 = yn8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = t7f.n0(j4);
            long n02 = t7f.n0(a1);
            a67 a67Var5 = yn8Var2.b;
            oo8 oo8Var = new oo8(obj, i10, nz6Var2, obj2, i11, n0, n02, a67Var5.b, a67Var5.c);
            bne bneVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                yn8 yn8Var3 = this.p0;
                Object obj6 = yn8Var3.b.a;
                yn8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, bneVar2, 0L).a;
                nz6Var3 = bneVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                nz6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = t7f.n0(j);
            if (this.p0.b.c()) {
                j5 = t7f.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            a67 a67Var6 = this.p0.b;
            this.m.c(11, new w94(i2, oo8Var, new oo8(obj3, l0, nz6Var3, obj4, i15, n03, j5, a67Var6.b, a67Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new oi(nz6Var, intValue, (byte) 8));
        }
        if (yn8Var2.f != yn8Var.f) {
            this.m.c(10, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
            if (yn8Var.f != null) {
                this.m.c(10, new we6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        yn8 yn8Var4 = yn8Var;
                        no8 no8Var = (no8) obj8;
                        switch (b2) {
                            case 0:
                                no8Var.j(yn8Var4.g);
                                no8Var.o(yn8Var4.g);
                                return;
                            case 1:
                                no8Var.I(yn8Var4.e, yn8Var4.l);
                                return;
                            case 2:
                                no8Var.t(yn8Var4.e);
                                return;
                            case 3:
                                no8Var.p(yn8Var4.m, yn8Var4.l);
                                return;
                            case 4:
                                no8Var.f(yn8Var4.n);
                                return;
                            case 5:
                                no8Var.P(yn8Var4.m());
                                return;
                            case 6:
                                no8Var.K(yn8Var4.o);
                                return;
                            case 7:
                                no8Var.F(yn8Var4.f);
                                return;
                            case 8:
                                no8Var.G(yn8Var4.f);
                                return;
                            default:
                                no8Var.A((ixe) yn8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        gxe gxeVar = yn8Var2.i;
        gxe gxeVar2 = yn8Var.i;
        if (gxeVar != gxeVar2) {
            gg3 gg3Var = this.i;
            gg3Var.getClass();
            gg3Var.c = (sz4) gxeVar2.f;
            this.m.c(2, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new tu3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || yn8Var2.m != yn8Var.m) {
            this.m.c(5, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (yn8Var2.n != yn8Var.n) {
            this.m.c(6, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (yn8Var2.m() != yn8Var.m()) {
            this.m.c(7, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!yn8Var2.o.equals(yn8Var.o)) {
            this.m.c(12, new we6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    yn8 yn8Var4 = yn8Var;
                    no8 no8Var = (no8) obj8;
                    switch (b2) {
                        case 0:
                            no8Var.j(yn8Var4.g);
                            no8Var.o(yn8Var4.g);
                            return;
                        case 1:
                            no8Var.I(yn8Var4.e, yn8Var4.l);
                            return;
                        case 2:
                            no8Var.t(yn8Var4.e);
                            return;
                        case 3:
                            no8Var.p(yn8Var4.m, yn8Var4.l);
                            return;
                        case 4:
                            no8Var.f(yn8Var4.n);
                            return;
                        case 5:
                            no8Var.P(yn8Var4.m());
                            return;
                        case 6:
                            no8Var.K(yn8Var4.o);
                            return;
                        case 7:
                            no8Var.F(yn8Var4.f);
                            return;
                        case 8:
                            no8Var.G(yn8Var4.f);
                            return;
                        default:
                            no8Var.A((ixe) yn8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (yn8Var2.p != yn8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((y94) it.next()).a.A1();
            }
        }
    }
}
