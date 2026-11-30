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
public final class b74 implements fi8 {
    public final iq5 A;
    public final short B;
    public final ko C;
    public final q90 D;
    public final a74 E;
    public final th2 F;
    public final th2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final px9 M;
    public l1a N;
    public bna O;
    public bi8 P;
    public ru6 Q;
    public ru6 R;
    public ip4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public dpa Z;
    public final pub a;
    public nz a0;
    public final u4c b;
    public float b0;
    public final bi8 c;
    public float c0;
    public final xr2 d;
    public boolean d0;
    public final Context e;
    public w43 e0;
    public final b74 f;
    public final boolean f0;
    public final vg0[] g;
    public boolean g0;
    public final vg0[] h;
    public final int h0;
    public final ud3 i;
    public boolean i0;
    public final njb j;
    public final gf3 j0;
    public final s64 k;
    public xic k0;
    public final l74 l;
    public final short l0;
    public final h96 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final nub o;
    public ru6 o0;
    public final ArrayList p;
    public ph8 p0;
    public final boolean q;
    public int q0;
    public final y07 r;
    public long r0;
    public final na3 s;
    public ye2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final ua3 u;
    public final ljb v;
    public final w64 w;
    public final x64 x;
    public final si4 y;
    public final krc z;

    static {
        ku6.a("media3.exoplayer");
    }

    public b74(o64 o64Var) {
        boolean z;
        byte b;
        b74 b74Var;
        boolean z2;
        b74 obj = new Object();
        obj.a = new pub();
        obj.t0 = new ArrayList();
        obj.d = new xr2();
        try {
            bid.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + xec.a + "]");
            Context context = o64Var.a;
            ljb ljbVar = o64Var.b;
            obj.e = context.getApplicationContext();
            o64Var.h.getClass();
            obj.s = new na3(ljbVar);
            obj.h0 = o64Var.j;
            obj.a0 = o64Var.k;
            obj.Y = o64Var.l;
            obj.d0 = false;
            obj.B = o64Var.u;
            w64 w64Var = new w64(obj);
            obj.w = w64Var;
            obj.x = new Object();
            vg0[] d = ((xc3) o64Var.c.get()).d(new Handler(o64Var.i), w64Var, w64Var, w64Var, w64Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            obj.h = new vg0[d.length];
            int i = 0;
            while (true) {
                vg0[] vg0VarArr = obj.h;
                if (i >= vg0VarArr.length) {
                    break;
                }
                byte b2 = obj.g[i].b;
                vg0VarArr[i] = null;
                i++;
            }
            ud3 ud3Var = (ud3) o64Var.e.get();
            obj.i = ud3Var;
            obj.r = (y07) o64Var.d.get();
            ua3 d2 = ua3.d(o64Var.g.b);
            obj.u = d2;
            obj.q = o64Var.m;
            obj.N = o64Var.n;
            obj.l0 = o64Var.p;
            obj.m0 = o64Var.q;
            obj.n0 = o64Var.r;
            obj.M = o64Var.o;
            Looper looper = o64Var.i;
            obj.t = looper;
            obj.v = ljbVar;
            obj.f = obj;
            obj.m = new h96(new CopyOnWriteArraySet(), looper, looper.getThread(), ljbVar, new bv3(obj, (byte) 16), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new bna();
            vg0[] vg0VarArr2 = obj.g;
            u4c u4cVar = new u4c(new yc9[vg0VarArr2.length], new n74[vg0VarArr2.length], w4c.b, null);
            obj.b = u4cVar;
            obj.o = new nub();
            ai8 ai8Var = new ai8();
            ai8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            ud3Var.getClass();
            ai8Var.a(29, true);
            bi8 b3 = ai8Var.b();
            obj.c = b3;
            ai8 ai8Var2 = new ai8();
            o31 o31Var = ai8Var2.a;
            o31Var.c(b3.a);
            o31Var.b(4);
            o31Var.b(10);
            obj.P = ai8Var2.b();
            obj.j = ljbVar.a(looper, null);
            s64 s64Var = new s64(obj, (byte) 0);
            obj.k = s64Var;
            obj.p0 = ph8.k(u4cVar);
            obj.s.W(obj, looper);
            ki8 ki8Var = new ki8(o64Var.B);
            l74 l74Var = new l74(obj.e, obj.g, obj.h, ud3Var, u4cVar, (nc3) o64Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, o64Var.s, o64Var.t, o64Var.C, looper, ljbVar, s64Var, ki8Var, obj.x, o64Var.D);
            njb njbVar = l74Var.h;
            obj.l = l74Var;
            Looper looper2 = l74Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            ru6 ru6Var = ru6.M;
            obj.Q = ru6Var;
            obj.R = ru6Var;
            obj.o0 = ru6Var;
            obj.q0 = -1;
            obj.e0 = w43.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = o64Var.z;
                    njb a = ljbVar.a(l74Var.r, null);
                    b = 1;
                    kg kgVar = new kg(context2, z3, (Object) obj, ki8Var, (byte) 17);
                    b74Var = obj;
                    a.e(kgVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                b = 1;
                b74Var = obj;
            }
            b74 b74Var2 = b74Var;
            try {
                ko koVar = new ko((Object) 0, looper2, looper, ljbVar, new s64(b74Var, b));
                b74Var2.C = koVar;
                koVar.j(new uw3(b74Var2, (byte) 8));
                Context context3 = o64Var.a;
                Looper looper3 = o64Var.i;
                w64 w64Var2 = b74Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = ljbVar.a(looper2, null);
                obj2.c = new pz(obj2, ljbVar.a(looper3, null), w64Var2);
                b74Var2.y = obj2;
                obj2.G();
                if (o64Var.v != Integer.MAX_VALUE && o64Var.w != Integer.MAX_VALUE && o64Var.x != Integer.MAX_VALUE && o64Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                krc krcVar = new krc(context, looper2, ljbVar);
                b74Var2.z = krcVar;
                if (krcVar.a != z2) {
                    krcVar.a = z2;
                    krcVar.b(z2, krcVar.b);
                }
                b74Var2.A = new iq5(context, looper2, ljbVar);
                b74Var2.j0 = gf3.c;
                b74Var2.k0 = xic.d;
                b74Var2.Z = dpa.c;
                b74Var2.E = i2 >= 34 ? new a74(b74Var2, context) : null;
                b74Var2.F = new th2((byte) 26);
                b74Var2.G = new th2((byte) 26);
                obj = b74Var2;
                obj.D = new q90(obj, b74Var2.w, b74Var2.v, o64Var.v, o64Var.w, o64Var.x, o64Var.y);
                njbVar.c(38, obj.M).b();
                nz nzVar = obj.a0;
                njbVar.getClass();
                mjb d3 = njb.d();
                d3.a = njbVar.a.obtainMessage(31, 0, 0, nzVar);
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
                obj = b74Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(ph8 ph8Var) {
        pub pubVar = new pub();
        nub nubVar = new nub();
        ph8Var.a.g(ph8Var.b.a, nubVar);
        long j = ph8Var.c;
        if (j == -9223372036854775807L) {
            return ph8Var.a.m(nubVar.c, pubVar, 0L).k;
        }
        return nubVar.e + j;
    }

    public static ph8 c1(ph8 ph8Var, int i) {
        ph8 h = ph8Var.h(i);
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
        ph8 ph8Var = this.p0;
        return ph8Var.a.b(ph8Var.b.a);
    }

    @Override
    public final void A0(int i, ju6 ju6Var) {
        r0(op5.u(ju6Var), i, i + 1);
    }

    @Override
    public final xic B() {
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
    public final void D0(ju6 ju6Var) {
        N0(op5.u(ju6Var));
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
    public final t4c G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final gf3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        ph8 ph8Var = this.p0;
        long j = 0;
        if (ph8Var.k.d != ph8Var.b.d) {
            return xec.i0(ph8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = ph8Var.q;
        if (this.p0.k.c()) {
            ph8 ph8Var2 = this.p0;
            ph8Var2.a.g(ph8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        ph8 ph8Var3 = this.p0;
        qub qubVar = ph8Var3.a;
        Object obj = ph8Var3.k.a;
        nub nubVar = this.o;
        qubVar.g(obj, nubVar);
        return xec.i0(j + nubVar.e);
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
                qub y0 = y0();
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
    public final void M(t4c t4cVar) {
        y1();
        ud3 ud3Var = this.i;
        ud3Var.getClass();
        t4c G0 = G0();
        if (!t4cVar.equals(ud3Var.f)) {
            ud3Var.m(t4cVar);
        }
        if (!G0.equals(t4cVar)) {
            this.m.e(19, new ou3(t4cVar, (byte) 10));
        }
    }

    @Override
    public final ru6 M0() {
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
        yye.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            ph8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        qub y0 = y0();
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
        yye.f(z);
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
        float h = xec.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new r64(h, (byte) 0));
    }

    public final ph8 R0(ph8 ph8Var, int i, List list) {
        qub qubVar = ph8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                l17 l17Var = new l17((rg0) list.get(i2), this.q);
                arrayList.add(l17Var);
                arrayList2.add(i2 + i, new y64(l17Var.b, l17Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                ti8 ti8Var = new ti8(arrayList2, this.O);
                ph8 d1 = d1(ph8Var, ti8Var, Y0(qubVar, ti8Var, X0(ph8Var), V0(ph8Var)));
                bna bnaVar = this.O;
                njb njbVar = this.l.h;
                g74 g74Var = new g74(arrayList, bnaVar, -1, -9223372036854775807L);
                njbVar.getClass();
                mjb d = njb.d();
                d.a = njbVar.a.obtainMessage(18, i, 0, g74Var);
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

    public final ru6 S0() {
        boolean z;
        qub y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        ju6 ju6Var = y0.m(l0(), this.a, 0L).b;
        pu6 a = this.o0.a();
        ru6 ru6Var = ju6Var.d;
        if (ru6Var != null) {
            op5 op5Var = ru6Var.L;
            byte[] bArr = ru6Var.k;
            CharSequence charSequence = ru6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = ru6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = ru6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = ru6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = ru6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = ru6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = ru6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = ru6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yye.f(z);
                a.h = l;
            }
            a59 a59Var = ru6Var.i;
            if (a59Var != null) {
                a.i = a59Var;
            }
            a59 a59Var2 = ru6Var.j;
            if (a59Var2 != null) {
                a.j = a59Var2;
            }
            Uri uri = ru6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, ru6Var.m);
                a.l = ru6Var.l;
            }
            Integer num = ru6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = ru6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = ru6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = ru6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = ru6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = ru6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = ru6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = ru6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = ru6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = ru6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = ru6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = ru6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = ru6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = ru6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = ru6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = ru6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = ru6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = ru6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = ru6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = ru6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = ru6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = ru6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = ru6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!op5Var.isEmpty()) {
                a.K = op5.q(op5Var);
            }
        }
        return new ru6(a);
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
            arrayList.add(this.r.d((ju6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final n64 U() {
        y1();
        return this.p0.f;
    }

    public final oi8 U0(ni8 ni8Var) {
        int X0 = X0(this.p0);
        qub qubVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        l74 l74Var = this.l;
        return new oi8(l74Var, ni8Var, qubVar, X0, l74Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(ph8 ph8Var) {
        z07 z07Var = ph8Var.b;
        long j = ph8Var.c;
        qub qubVar = ph8Var.a;
        if (z07Var.c()) {
            Object obj = ph8Var.b.a;
            nub nubVar = this.o;
            qubVar.g(obj, nubVar);
            if (j == -9223372036854775807L) {
                return xec.i0(qubVar.m(X0(ph8Var), this.a, 0L).k);
            }
            return xec.i0(j) + xec.i0(nubVar.e);
        }
        return xec.i0(W0(ph8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(ph8 ph8Var) {
        long j;
        if (ph8Var.a.p()) {
            return xec.T(this.r0);
        }
        if (ph8Var.p) {
            j = ph8Var.l();
        } else {
            j = ph8Var.s;
        }
        if (ph8Var.b.c()) {
            return j;
        }
        qub qubVar = ph8Var.a;
        Object obj = ph8Var.b.a;
        nub nubVar = this.o;
        qubVar.g(obj, nubVar);
        return j + nubVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(ph8 ph8Var) {
        if (ph8Var.a.p()) {
            return this.q0;
        }
        return ph8Var.a.g(ph8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(qub qubVar, ti8 ti8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!qubVar.p() && !ti8Var.p()) {
            Pair i3 = qubVar.i(this.a, this.o, i, xec.T(j));
            Object obj = i3.first;
            if (ti8Var.b(obj) != -1) {
                return i3;
            }
            int T = l74.T(this.a, this.o, this.H, this.I, obj, qubVar, ti8Var);
            if (T != -1) {
                pub pubVar = this.a;
                ti8Var.m(T, pubVar, 0L);
                return e1(ti8Var, T, xec.i0(pubVar.k));
            }
            return e1(ti8Var, -1, -9223372036854775807L);
        }
        if (qubVar.p() || !ti8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(ti8Var, i2, j2);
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
        ph8 ph8Var = this.p0;
        if (ph8Var.e != 1) {
            return;
        }
        ph8 f = ph8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        ph8 c1 = c1(f, i);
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
        qub y0 = y0();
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
            ph8 ph8Var = this.p0;
            if (ph8Var.k.equals(ph8Var.b)) {
                return xec.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        qub y0 = y0();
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
    public final void c(qh8 qh8Var) {
        y1();
        if (this.p0.o.equals(qh8Var)) {
            return;
        }
        ph8 g = this.p0.g(qh8Var);
        this.J++;
        this.l.h.c(4, qh8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        qub y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new qh8(f, f().b));
    }

    @Override
    public final void d0() {
        int e;
        qub y0 = y0();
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

    public final ph8 d1(ph8 ph8Var, qub qubVar, Pair pair) {
        boolean z;
        z07 z07Var;
        l4c l4cVar;
        u4c u4cVar;
        List list;
        int i;
        long j;
        if (!qubVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        yye.f(z);
        qub qubVar2 = ph8Var.a;
        long V0 = V0(ph8Var);
        ph8 j2 = ph8Var.j(qubVar);
        if (qubVar.p()) {
            z07 z07Var2 = ph8.u;
            long T = xec.T(this.r0);
            l4c l4cVar2 = l4c.d;
            u4c u4cVar2 = this.b;
            mp5 mp5Var = op5.b;
            ph8 c = j2.d(z07Var2, T, T, T, 0L, l4cVar2, u4cVar2, rb9.e).c(z07Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = xec.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            z07Var = new z07(pair.first);
        } else {
            z07Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = xec.T(V0);
        if (!qubVar2.p()) {
            T2 -= qubVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == qubVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = qubVar.b(j2.k.a);
                if (b != -1 && qubVar.f(b, this.o, false).c == qubVar.g(z07Var.a, this.o).c) {
                    return j2;
                }
                qubVar.g(z07Var.a, this.o);
                boolean c2 = z07Var.c();
                nub nubVar = this.o;
                if (c2) {
                    j = nubVar.a(z07Var.b, z07Var.c);
                } else {
                    j = nubVar.d;
                }
                z07 z07Var3 = z07Var;
                ph8 c3 = j2.d(z07Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(z07Var3);
                c3.q = j;
                return c3;
            }
            z07 z07Var4 = z07Var;
            yye.p(!z07Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            ph8 d = j2.d(z07Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        z07 z07Var5 = z07Var;
        yye.p(!z07Var5.c());
        if (!equals) {
            l4cVar = l4c.d;
            u4cVar = this.b;
            mp5 mp5Var2 = op5.b;
            list = rb9.e;
        } else {
            l4cVar = j2.h;
            u4cVar = j2.i;
            list = j2.j;
        }
        ph8 c4 = j2.d(z07Var5, longValue, longValue, longValue, 0L, l4cVar, u4cVar, list).c(z07Var5);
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

    public final Pair e1(qub qubVar, int i, long j) {
        if (qubVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= qubVar.o()) {
            i = qubVar.a(this.I);
            j = xec.i0(qubVar.m(i, this.a, 0L).k);
        }
        return qubVar.i(this.a, this.o, i, xec.T(j));
    }

    @Override
    public final qh8 f() {
        y1();
        return this.p0.o;
    }

    @Override
    public final w4c f0() {
        y1();
        return (w4c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        dpa dpaVar = this.Z;
        if (i == dpaVar.a && i2 == dpaVar.b) {
            return;
        }
        this.Z = new dpa(i, i2);
        ye2 ye2Var = this.s0;
        if (ye2Var != null) {
            ye2Var.execute(new at(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new ml0(i, i2, (byte) 1));
        m1(2, 14, new dpa(i, i2));
    }

    @Override
    public final void g(long j) {
        k1(j);
    }

    @Override
    public final ru6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        bid.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + xec.a + "] [" + ku6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.a(false);
        a74 a74Var = this.E;
        if (a74Var != null && Build.VERSION.SDK_INT >= 34) {
            a74Var.a();
        }
        q90 q90Var = this.D;
        ((njb) q90Var.f).f();
        ((b74) q90Var.a).p0((b30) q90Var.b);
        l74 l74Var = this.l;
        if (!l74Var.a0 && l74Var.r.getThread().isAlive()) {
            l74Var.a0 = true;
            xr2 xr2Var = new xr2(l74Var.F);
            l74Var.h.c(7, xr2Var).b();
            z = xr2Var.c(l74Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new bv3((byte) 15));
        }
        this.m.d();
        this.j.f();
        ua3 ua3Var = this.u;
        na3 na3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ua3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            je0 je0Var = (je0) it.next();
            if (je0Var.b == na3Var) {
                je0Var.c = true;
                copyOnWriteArrayList.remove(je0Var);
            }
        }
        ph8 ph8Var = this.p0;
        if (ph8Var.p) {
            ph8Var = ph8Var.a();
            this.p0 = ph8Var;
        }
        ph8 c1 = c1(ph8Var, 1);
        this.p0 = c1;
        ph8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        na3 na3Var2 = this.s;
        njb njbVar = na3Var2.n;
        njbVar.getClass();
        njbVar.e(new ee2(na3Var2, (byte) 24));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = w43.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            ph8 ph8Var2 = this.p0;
            if (ph8Var2.a.b(ph8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            ph8 ph8Var3 = this.p0;
            yye.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", ph8Var3.b.a, ph8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            ph8 ph8Var = this.p0;
            z07 z07Var = ph8Var.b;
            qub qubVar = ph8Var.a;
            Object obj = z07Var.a;
            nub nubVar = this.o;
            qubVar.g(obj, nubVar);
            return xec.i0(nubVar.a(z07Var.b, z07Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final w43 h0() {
        y1();
        return this.e0;
    }

    public final ph8 h1(ph8 ph8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(ph8Var);
        long V0 = V0(ph8Var);
        qub qubVar = ph8Var.a;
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
        bna bnaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = bnaVar.b;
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
        this.O = new bna(iArr2, new Random(bnaVar.a.nextLong()));
        ti8 ti8Var = new ti8(arrayList, this.O);
        ph8 d1 = d1(ph8Var, ti8Var, Y0(qubVar, ti8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (l74.T(this.a, this.o, this.H, this.I, ph8Var.b.a, qubVar, ti8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        bna bnaVar2 = this.O;
        njb njbVar = this.l.h;
        njbVar.getClass();
        mjb d = njb.d();
        d.a = njbVar.a.obtainMessage(20, i, i2, bnaVar2);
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
        h96 h96Var = this.m;
        if (!equals) {
            this.a0 = nzVar;
            m1(1, 3, nzVar);
            h96Var.c(20, new ou3(nzVar, (byte) 9));
        }
        nz nzVar2 = this.a0;
        njb njbVar = this.l.h;
        njbVar.getClass();
        mjb d = njb.d();
        d.a = njbVar.a.obtainMessage(31, z ? 1 : 0, 0, nzVar2);
        d.b();
        h96Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        w64 w64Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != w64Var) {
                bid.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(w64Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(ru6 ru6Var) {
        y1();
        ru6Var.getClass();
        if (ru6Var.equals(this.R)) {
            return;
        }
        this.R = ru6Var;
        this.m.e(15, new s64(this, (byte) 3));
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
            yye.f(z2);
            qub qubVar = this.p0.a;
            if (!qubVar.p() && i >= qubVar.o()) {
                return;
            }
            na3 na3Var = this.s;
            if (!na3Var.r) {
                tj Q = na3Var.Q();
                na3Var.r = true;
                na3Var.V(Q, -1, new qt2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                bid.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                i74 i74Var = new i74(this.p0);
                i74Var.a(1);
                b74 b74Var = this.k.b;
                b74Var.j.e(new ey3(b74Var, i74Var, (byte) 9));
                return;
            }
            ph8 ph8Var = this.p0;
            int i2 = ph8Var.e;
            if (i2 == 3 || (i2 == 4 && !qubVar.p())) {
                ph8Var = this.p0.h(2);
            }
            int l0 = l0();
            ph8 d1 = d1(ph8Var, qubVar, e1(qubVar, i, j));
            this.l.h.c(3, new k74(qubVar, i, xec.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return xec.i0(W0(this.p0));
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
        qub y0 = y0();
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
                oi8 U0 = U0(vg0Var);
                yye.p(!U0.f);
                U0.c = i2;
                yye.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (vg0 vg0Var2 : this.h) {
            if (vg0Var2 != null && (i == -1 || vg0Var2.b == i)) {
                oi8 U02 = U0(vg0Var2);
                yye.p(!U02.f);
                U02.c = i2;
                yye.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        qub y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        pub pubVar = this.a;
        if (y0.m(l0, pubVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (xec.E(pubVar.f) - pubVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            xd xdVar = new xd(i, (byte) 3);
            h96 h96Var = this.m;
            h96Var.c(8, xdVar);
            u1();
            h96Var.b();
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
        return xec.i0(this.p0.r);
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
            l17 l17Var = new l17((rg0) list.get(i3), this.q);
            arrayList2.add(l17Var);
            arrayList.add(i3, new y64(l17Var.b, l17Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        ti8 ti8Var = new ti8(arrayList, this.O);
        boolean p = ti8Var.p();
        int i4 = ti8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = ti8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        ph8 d1 = d1(this.p0, ti8Var, e1(ti8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!ti8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        ph8 c1 = c1(d1, i5);
        this.l.h.c(17, new g74(arrayList2, this.O, i2, xec.T(j2))).b();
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
    public final void p0(di8 di8Var) {
        boolean z;
        y1();
        di8Var.getClass();
        h96 h96Var = this.m;
        if (h96Var.i) {
            if (Thread.currentThread() == h96Var.a) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = h96Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            g96 g96Var = (g96) it.next();
            if (g96Var.a.equals(di8Var)) {
                f96 f96Var = h96Var.c;
                g96Var.d = true;
                if (f96Var != null && g96Var.c) {
                    g96Var.c = false;
                    f96Var.b(g96Var.a, g96Var.b.f());
                }
                copyOnWriteArraySet.remove(g96Var);
            }
        }
    }

    public final void p1(l1a l1aVar) {
        y1();
        if (l1aVar == null) {
            l1aVar = l1a.f;
        }
        if (!this.N.equals(l1aVar)) {
            this.N = l1aVar;
            this.l.h.c(5, l1aVar).b();
        }
    }

    @Override
    public final bi8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(ju6 ju6Var) {
        N0(op5.u(ju6Var));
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
        l74 l74Var = this.l;
        if (!l74Var.a0 && l74Var.r.getThread().isAlive()) {
            xr2 xr2Var = new xr2(l74Var.F);
            l74Var.h.c(30, new Pair(surface, xr2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = xr2Var.c(j);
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
            t1(new n64(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(ju6 ju6Var, long j) {
        T(op5.u(ju6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        bvb bvbVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((y64) arrayList.get(i3)).b.k.a((ju6) list.get(i3 - i))) {
                }
            }
            this.J++;
            njb njbVar = this.l.h;
            njbVar.getClass();
            mjb d = njb.d();
            d.a = njbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                y64 y64Var = (y64) arrayList.get(i4);
                qub qubVar = y64Var.c;
                ju6 ju6Var = (ju6) list.get(i4 - i);
                if (qubVar instanceof bvb) {
                    bvbVar = new bvb(((bvb) qubVar).e, ju6Var);
                } else {
                    bvbVar = new bvb(qubVar, ju6Var);
                }
                y64Var.c = bvbVar;
            }
            w1(this.p0.j(new ti8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        ph8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            bid.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        mp5 mp5Var = op5.b;
        this.e0 = new w43(this.p0.s, rb9.e);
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
        yye.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            qub y0 = y0();
            this.J++;
            xec.S(i, min, min2, arrayList);
            bna bnaVar = this.O;
            bnaVar.getClass();
            this.O = bnaVar;
            ti8 ti8Var = new ti8(arrayList, this.O);
            ph8 ph8Var = this.p0;
            ph8 d1 = d1(ph8Var, ti8Var, Y0(y0, ti8Var, X0(ph8Var), V0(this.p0)));
            bna bnaVar2 = this.O;
            l74 l74Var = this.l;
            l74Var.getClass();
            l74Var.h.c(19, new h74(i, min, min2, bnaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(n64 n64Var) {
        ph8 ph8Var = this.p0;
        ph8 c = ph8Var.c(ph8Var.b);
        c.q = c.s;
        c.r = 0L;
        ph8 c1 = c1(c, 1);
        if (n64Var != null) {
            c1 = c1.f(n64Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final ju6 u() {
        qub y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        qub y0 = y0();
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
        bi8 bi8Var = this.P;
        String str = xec.a;
        b74 b74Var = this.f;
        boolean m = b74Var.m();
        boolean c0 = b74Var.c0();
        boolean b1 = b74Var.b1();
        boolean a1 = b74Var.a1();
        boolean P0 = b74Var.P0();
        boolean u0 = b74Var.u0();
        boolean p = b74Var.y0().p();
        ai8 ai8Var = new ai8();
        ai8Var.a.c(this.c.a);
        boolean z7 = !m;
        ai8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        ai8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        ai8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ai8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        ai8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        ai8Var.a(9, z5);
        ai8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        ai8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        ai8Var.a(12, z8);
        bi8 b = ai8Var.b();
        this.P = b;
        if (!b.equals(bi8Var)) {
            this.m.c(13, new s64(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            t64 t64Var = new t64((byte) 0, z);
            h96 h96Var = this.m;
            h96Var.c(9, t64Var);
            u1();
            h96Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        ph8 ph8Var = this.p0;
        int i3 = ph8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (ph8Var.l == z && i3 == i2 && ph8Var.m == i) {
            return;
        }
        this.J++;
        if (ph8Var.p) {
            ph8Var = ph8Var.a();
        }
        ph8 e = ph8Var.e(i, i2, z);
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
        String str = xec.a;
        long d = nve.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return xec.i(vse.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final ph8 ph8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        ju6 ju6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        ju6 ju6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        ju6 ju6Var3;
        Object obj4;
        long j5;
        boolean z5;
        ph8 ph8Var2 = this.p0;
        this.p0 = ph8Var;
        if (!ph8Var.a.p()) {
            if (ph8Var.a.b(ph8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            yye.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ph8Var.b.a, ph8Var.a.getClass().getName(), Integer.valueOf(ph8Var.a.o())), z5);
        }
        boolean equals = ph8Var2.a.equals(ph8Var.a);
        pub pubVar = this.a;
        nub nubVar = this.o;
        qub qubVar = ph8Var2.a;
        z07 z07Var = ph8Var2.b;
        qub qubVar2 = ph8Var.a;
        z07 z07Var2 = ph8Var.b;
        if (qubVar2.p() && qubVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (qubVar2.p() != qubVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!qubVar.m(qubVar.g(z07Var.a, nubVar).c, pubVar, 0L).a.equals(qubVar2.m(qubVar2.g(z07Var2.a, nubVar).c, pubVar, 0L).a)) {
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
                    wtb.g();
                    return;
                }
            } else if (z && i2 == 0 && z07Var.d < z07Var2.d) {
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
            if (!ph8Var.a.p()) {
                ju6Var = ph8Var.a.m(ph8Var.a.g(ph8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                ju6Var = null;
            }
            this.o0 = ru6.M;
        } else {
            ju6Var = null;
        }
        if (booleanValue || !ph8Var2.j.equals(ph8Var.j)) {
            pu6 a = this.o0.a();
            List list = ph8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                ch7 ch7Var = (ch7) list.get(i12);
                int i13 = i4;
                while (true) {
                    ah7[] ah7VarArr = ch7Var.a;
                    if (i13 < ah7VarArr.length) {
                        ah7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new ru6(a);
        }
        ru6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (ph8Var2.l != ph8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (ph8Var2.e != ph8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (ph8Var2.g != ph8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new u41(ph8Var, i));
        }
        if (z) {
            nub nubVar2 = new nub();
            if (!ph8Var2.a.p()) {
                Object obj5 = ph8Var2.b.a;
                ph8Var2.a.g(obj5, nubVar2);
                int i14 = nubVar2.c;
                int b = ph8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = ph8Var2.a.m(i14, this.a, 0L).a;
                ju6Var2 = this.a.b;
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
                ju6Var2 = null;
                obj2 = null;
            }
            z07 z07Var3 = ph8Var2.b;
            if (i2 == 0) {
                boolean c = z07Var3.c();
                z07 z07Var4 = ph8Var2.b;
                if (c) {
                    j4 = nubVar2.a(z07Var4.b, z07Var4.c);
                    Z0 = Z0(ph8Var2);
                } else if (z07Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = nubVar2.e;
                    j3 = nubVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (z07Var3.c()) {
                j4 = ph8Var2.s;
                Z0 = Z0(ph8Var2);
            } else {
                j2 = nubVar2.e;
                j3 = ph8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = xec.i0(j4);
            long i02 = xec.i0(Z0);
            z07 z07Var5 = ph8Var2.b;
            ei8 ei8Var = new ei8(obj, i10, ju6Var2, obj2, i11, i0, i02, z07Var5.b, z07Var5.c);
            pub pubVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                ph8 ph8Var3 = this.p0;
                Object obj6 = ph8Var3.b.a;
                ph8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, pubVar2, 0L).a;
                ju6Var3 = pubVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                ju6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = xec.i0(j);
            if (this.p0.b.c()) {
                j5 = xec.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            z07 z07Var6 = this.p0.b;
            this.m.c(11, new u64(i2, ei8Var, new ei8(obj3, l0, ju6Var3, obj4, i15, i03, j5, z07Var6.b, z07Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new vg(ju6Var, intValue, (byte) 8));
        }
        if (ph8Var2.f != ph8Var.f) {
            this.m.c(10, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
            if (ph8Var.f != null) {
                this.m.c(10, new e96() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        ph8 ph8Var4 = ph8Var;
                        di8 di8Var = (di8) obj8;
                        switch (b2) {
                            case 0:
                                di8Var.e(ph8Var4.g);
                                di8Var.o(ph8Var4.g);
                                return;
                            case 1:
                                di8Var.H(ph8Var4.e, ph8Var4.l);
                                return;
                            case 2:
                                di8Var.t(ph8Var4.e);
                                return;
                            case 3:
                                di8Var.p(ph8Var4.m, ph8Var4.l);
                                return;
                            case 4:
                                di8Var.b(ph8Var4.n);
                                return;
                            case 5:
                                di8Var.P(ph8Var4.m());
                                return;
                            case 6:
                                di8Var.J(ph8Var4.o);
                                return;
                            case 7:
                                di8Var.E(ph8Var4.f);
                                return;
                            case 8:
                                di8Var.F(ph8Var4.f);
                                return;
                            default:
                                di8Var.z((w4c) ph8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        u4c u4cVar = ph8Var2.i;
        u4c u4cVar2 = ph8Var.i;
        if (u4cVar != u4cVar2) {
            ud3 ud3Var = this.i;
            ud3Var.getClass();
            ud3Var.c = (ko) u4cVar2.f;
            this.m.c(2, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ou3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || ph8Var2.m != ph8Var.m) {
            this.m.c(5, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ph8Var2.n != ph8Var.n) {
            this.m.c(6, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (ph8Var2.m() != ph8Var.m()) {
            this.m.c(7, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!ph8Var2.o.equals(ph8Var.o)) {
            this.m.c(12, new e96() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    ph8 ph8Var4 = ph8Var;
                    di8 di8Var = (di8) obj8;
                    switch (b2) {
                        case 0:
                            di8Var.e(ph8Var4.g);
                            di8Var.o(ph8Var4.g);
                            return;
                        case 1:
                            di8Var.H(ph8Var4.e, ph8Var4.l);
                            return;
                        case 2:
                            di8Var.t(ph8Var4.e);
                            return;
                        case 3:
                            di8Var.p(ph8Var4.m, ph8Var4.l);
                            return;
                        case 4:
                            di8Var.b(ph8Var4.n);
                            return;
                        case 5:
                            di8Var.P(ph8Var4.m());
                            return;
                        case 6:
                            di8Var.J(ph8Var4.o);
                            return;
                        case 7:
                            di8Var.E(ph8Var4.f);
                            return;
                        case 8:
                            di8Var.F(ph8Var4.f);
                            return;
                        default:
                            di8Var.z((w4c) ph8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (ph8Var2.p != ph8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((w64) it.next()).a.x1();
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
        iq5 iq5Var = this.A;
        krc krcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    wtb.g();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                krcVar.c(z);
                iq5Var.a(s());
                return;
            }
        }
        krcVar.c(false);
        iq5Var.a(false);
    }

    @Override
    public final void y(di8 di8Var) {
        di8Var.getClass();
        this.m.a(di8Var);
    }

    @Override
    public final qub y0() {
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
            String str = xec.a;
            Locale locale = Locale.US;
            String j = b00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                bid.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            wtb.i(j);
        }
    }

    @Override
    public final long z() {
        qub y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return xec.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
