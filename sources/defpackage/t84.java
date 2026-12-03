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
public final class t84 implements il8 {
    public final ct5 A;
    public final short B;
    public final ix4 C;
    public final na0 D;
    public final s84 E;
    public final m17 F;
    public final m17 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final o0a M;
    public k4a N;
    public fqa O;
    public el8 P;
    public jx6 Q;
    public jx6 R;
    public cr4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public gsa Z;
    public final vxb a;
    public n00 a0;
    public final a8c b;
    public float b0;
    public final el8 c;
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
    public final smb j;
    public final vg3 j0;
    public final k84 k;
    public hmc k0;
    public final d94 l;
    public final short l0;
    public final bc6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final txb o;
    public jx6 o0;
    public final ArrayList p;
    public sk8 p0;
    public final boolean q;
    public int q0;
    public final q37 r;
    public long r0;
    public final dc3 s;
    public fg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final kc3 u;
    public final qmb v;
    public final o84 w;
    public final p84 x;
    public final pk4 y;
    public final tuc z;

    static {
        cx6.a("media3.exoplayer");
    }

    public t84(g84 g84Var) {
        boolean z;
        int i;
        byte b;
        t84 t84Var;
        boolean z2;
        s84 s84Var;
        t84 obj = new Object();
        obj.a = new vxb();
        obj.t0 = new ArrayList();
        obj.d = new jt2();
        try {
            amd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + gic.a + "]");
            Context context = g84Var.a;
            qmb qmbVar = g84Var.b;
            obj.e = context.getApplicationContext();
            g84Var.h.getClass();
            obj.s = new dc3(qmbVar);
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
            v2f.p(z);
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
            obj.r = (q37) g84Var.d.get();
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
            obj.v = qmbVar;
            obj.f = obj;
            obj.m = new bc6(new CopyOnWriteArraySet(), looper, looper.getThread(), qmbVar, new xt3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new fqa();
            sh0[] sh0VarArr2 = obj.g;
            a8c a8cVar = new a8c(new zf9[sh0VarArr2.length], new f94[sh0VarArr2.length], c8c.b, null);
            obj.b = a8cVar;
            obj.o = new txb();
            dl8 dl8Var = new dl8();
            dl8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            lf3Var.getClass();
            dl8Var.a(29, true);
            el8 b3 = dl8Var.b();
            obj.c = b3;
            dl8 dl8Var2 = new dl8();
            l41 l41Var = dl8Var2.a;
            l41Var.c(b3.a);
            l41Var.b(4);
            l41Var.b(10);
            obj.P = dl8Var2.b();
            obj.j = qmbVar.a(looper, null);
            k84 k84Var = new k84(obj, (byte) 0);
            obj.k = k84Var;
            obj.p0 = sk8.k(a8cVar);
            obj.s.W(obj, looper);
            nl8 nl8Var = new nl8(g84Var.B);
            d94 d94Var = new d94(obj.e, obj.g, obj.h, lf3Var, a8cVar, (de3) g84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, g84Var.s, g84Var.t, g84Var.C, looper, qmbVar, k84Var, nl8Var, obj.x, g84Var.D);
            smb smbVar = d94Var.h;
            obj.l = d94Var;
            Looper looper2 = d94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            jx6 jx6Var = jx6.M;
            obj.Q = jx6Var;
            obj.R = jx6Var;
            obj.o0 = jx6Var;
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
                    smb a = qmbVar.a(d94Var.r, null);
                    i = i3;
                    b = 1;
                    sg sgVar = new sg(context2, z3, (Object) obj, nl8Var, (byte) 17);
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
                ix4 ix4Var = new ix4((Object) 0, looper2, looper, qmbVar, new k84(t84Var, b));
                t84Var2.C = ix4Var;
                ix4Var.m(new xx3(t84Var2, (byte) 10));
                Context context3 = g84Var.a;
                Looper looper3 = g84Var.i;
                o84 o84Var2 = t84Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = qmbVar.a(looper2, null);
                obj2.c = new o00(obj2, qmbVar.a(looper3, null), o84Var2);
                t84Var2.y = obj2;
                obj2.G();
                if (g84Var.v != Integer.MAX_VALUE && g84Var.w != Integer.MAX_VALUE && g84Var.x != Integer.MAX_VALUE && g84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                tuc tucVar = new tuc(context, looper2, qmbVar);
                t84Var2.z = tucVar;
                if (tucVar.a != z2) {
                    tucVar.a = z2;
                    tucVar.b(z2, tucVar.b);
                }
                t84Var2.A = new ct5(context, looper2, qmbVar);
                t84Var2.j0 = vg3.c;
                t84Var2.k0 = hmc.d;
                t84Var2.Z = gsa.c;
                if (i >= 34) {
                    s84Var = new s84(t84Var2, context);
                } else {
                    s84Var = null;
                }
                t84Var2.E = s84Var;
                t84Var2.F = new m17((byte) 25);
                t84Var2.G = new m17((byte) 25);
                obj = t84Var2;
                obj.D = new na0(obj, t84Var2.w, t84Var2.v, g84Var.v, g84Var.w, g84Var.x, g84Var.y);
                smbVar.c(38, obj.M).b();
                n00 n00Var = obj.a0;
                smbVar.getClass();
                rmb d3 = smb.d();
                d3.a = smbVar.a.obtainMessage(31, 0, 0, n00Var);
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

    public static long Z0(sk8 sk8Var) {
        vxb vxbVar = new vxb();
        txb txbVar = new txb();
        sk8Var.a.g(sk8Var.b.a, txbVar);
        long j = sk8Var.c;
        if (j == -9223372036854775807L) {
            return sk8Var.a.m(txbVar.c, vxbVar, 0L).k;
        }
        return txbVar.e + j;
    }

    public static sk8 c1(sk8 sk8Var, int i) {
        sk8 h = sk8Var.h(i);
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
        sk8 sk8Var = this.p0;
        return sk8Var.a.b(sk8Var.b.a);
    }

    @Override
    public final void A0(int i, bx6 bx6Var) {
        r0(is5.u(bx6Var), i, i + 1);
    }

    @Override
    public final hmc B() {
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
    public final void D0(bx6 bx6Var) {
        N0(is5.u(bx6Var));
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
    public final z7c G0() {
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
        sk8 sk8Var = this.p0;
        long j = 0;
        if (sk8Var.k.d != sk8Var.b.d) {
            return gic.i0(sk8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = sk8Var.q;
        if (this.p0.k.c()) {
            sk8 sk8Var2 = this.p0;
            sk8Var2.a.g(sk8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        sk8 sk8Var3 = this.p0;
        wxb wxbVar = sk8Var3.a;
        Object obj = sk8Var3.k.a;
        txb txbVar = this.o;
        wxbVar.g(obj, txbVar);
        return gic.i0(j + txbVar.e);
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
                wxb y0 = y0();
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
    public final void M(z7c z7cVar) {
        y1();
        lf3 lf3Var = this.i;
        lf3Var.getClass();
        z7c G0 = G0();
        if (!z7cVar.equals(lf3Var.f)) {
            lf3Var.m(z7cVar);
        }
        if (!G0.equals(z7cVar)) {
            this.m.e(19, new iw3(z7cVar, (byte) 10));
        }
    }

    @Override
    public final jx6 M0() {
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
        v2f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            sk8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        wxb y0 = y0();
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
        v2f.f(z);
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
        float h = gic.h(f, 0.0f, 1.0f);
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

    public final sk8 R0(sk8 sk8Var, int i, List list) {
        wxb wxbVar = sk8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                d47 d47Var = new d47((ph0) list.get(i2), this.q);
                arrayList.add(d47Var);
                arrayList2.add(i2 + i, new q84(d47Var.b, d47Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                wl8 wl8Var = new wl8(arrayList2, this.O);
                sk8 d1 = d1(sk8Var, wl8Var, Y0(wxbVar, wl8Var, X0(sk8Var), V0(sk8Var)));
                fqa fqaVar = this.O;
                smb smbVar = this.l.h;
                y84 y84Var = new y84(arrayList, fqaVar, -1, -9223372036854775807L);
                smbVar.getClass();
                rmb d = smb.d();
                d.a = smbVar.a.obtainMessage(18, i, 0, y84Var);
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

    public final jx6 S0() {
        boolean z;
        wxb y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        bx6 bx6Var = y0.m(l0(), this.a, 0L).b;
        hx6 a = this.o0.a();
        jx6 jx6Var = bx6Var.d;
        if (jx6Var != null) {
            is5 is5Var = jx6Var.L;
            byte[] bArr = jx6Var.k;
            CharSequence charSequence = jx6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = jx6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = jx6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = jx6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = jx6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = jx6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = jx6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = jx6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.f(z);
                a.h = l;
            }
            b89 b89Var = jx6Var.i;
            if (b89Var != null) {
                a.i = b89Var;
            }
            b89 b89Var2 = jx6Var.j;
            if (b89Var2 != null) {
                a.j = b89Var2;
            }
            Uri uri = jx6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, jx6Var.m);
                a.l = jx6Var.l;
            }
            Integer num = jx6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = jx6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = jx6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = jx6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = jx6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = jx6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = jx6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = jx6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = jx6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = jx6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = jx6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = jx6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = jx6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = jx6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = jx6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = jx6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = jx6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = jx6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = jx6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = jx6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = jx6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = jx6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = jx6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!is5Var.isEmpty()) {
                a.K = is5.q(is5Var);
            }
        }
        return new jx6(a);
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
            arrayList.add(this.r.d((bx6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final f84 U() {
        y1();
        return this.p0.f;
    }

    public final rl8 U0(ql8 ql8Var) {
        int X0 = X0(this.p0);
        wxb wxbVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        d94 d94Var = this.l;
        return new rl8(d94Var, ql8Var, wxbVar, X0, d94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(sk8 sk8Var) {
        r37 r37Var = sk8Var.b;
        long j = sk8Var.c;
        wxb wxbVar = sk8Var.a;
        if (r37Var.c()) {
            Object obj = sk8Var.b.a;
            txb txbVar = this.o;
            wxbVar.g(obj, txbVar);
            if (j == -9223372036854775807L) {
                return gic.i0(wxbVar.m(X0(sk8Var), this.a, 0L).k);
            }
            return gic.i0(j) + gic.i0(txbVar.e);
        }
        return gic.i0(W0(sk8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(sk8 sk8Var) {
        long j;
        if (sk8Var.a.p()) {
            return gic.T(this.r0);
        }
        if (sk8Var.p) {
            j = sk8Var.l();
        } else {
            j = sk8Var.s;
        }
        if (sk8Var.b.c()) {
            return j;
        }
        wxb wxbVar = sk8Var.a;
        Object obj = sk8Var.b.a;
        txb txbVar = this.o;
        wxbVar.g(obj, txbVar);
        return j + txbVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(sk8 sk8Var) {
        if (sk8Var.a.p()) {
            return this.q0;
        }
        return sk8Var.a.g(sk8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(wxb wxbVar, wl8 wl8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!wxbVar.p() && !wl8Var.p()) {
            Pair i3 = wxbVar.i(this.a, this.o, i, gic.T(j));
            Object obj = i3.first;
            if (wl8Var.b(obj) != -1) {
                return i3;
            }
            int T = d94.T(this.a, this.o, this.H, this.I, obj, wxbVar, wl8Var);
            if (T != -1) {
                vxb vxbVar = this.a;
                wl8Var.m(T, vxbVar, 0L);
                return e1(wl8Var, T, gic.i0(vxbVar.k));
            }
            return e1(wl8Var, -1, -9223372036854775807L);
        }
        if (wxbVar.p() || !wl8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(wl8Var, i2, j2);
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
        sk8 sk8Var = this.p0;
        if (sk8Var.e != 1) {
            return;
        }
        sk8 f = sk8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        sk8 c1 = c1(f, i);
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
        wxb y0 = y0();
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
            sk8 sk8Var = this.p0;
            if (sk8Var.k.equals(sk8Var.b)) {
                return gic.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        wxb y0 = y0();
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
    public final void c(tk8 tk8Var) {
        y1();
        if (this.p0.o.equals(tk8Var)) {
            return;
        }
        sk8 g = this.p0.g(tk8Var);
        this.J++;
        this.l.h.c(4, tk8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        wxb y0 = y0();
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
        wxb y0 = y0();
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

    public final sk8 d1(sk8 sk8Var, wxb wxbVar, Pair pair) {
        boolean z;
        r37 r37Var;
        r7c r7cVar;
        a8c a8cVar;
        List list;
        int i;
        long j;
        if (!wxbVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        wxb wxbVar2 = sk8Var.a;
        long V0 = V0(sk8Var);
        sk8 j2 = sk8Var.j(wxbVar);
        if (wxbVar.p()) {
            r37 r37Var2 = sk8.u;
            long T = gic.T(this.r0);
            r7c r7cVar2 = r7c.d;
            a8c a8cVar2 = this.b;
            gs5 gs5Var = is5.b;
            sk8 c = j2.d(r37Var2, T, T, T, 0L, r7cVar2, a8cVar2, se9.e).c(r37Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = gic.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            r37Var = new r37(pair.first);
        } else {
            r37Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = gic.T(V0);
        if (!wxbVar2.p()) {
            T2 -= wxbVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == wxbVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = wxbVar.b(j2.k.a);
                if (b != -1 && wxbVar.f(b, this.o, false).c == wxbVar.g(r37Var.a, this.o).c) {
                    return j2;
                }
                wxbVar.g(r37Var.a, this.o);
                boolean c2 = r37Var.c();
                txb txbVar = this.o;
                if (c2) {
                    j = txbVar.a(r37Var.b, r37Var.c);
                } else {
                    j = txbVar.d;
                }
                r37 r37Var3 = r37Var;
                sk8 c3 = j2.d(r37Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(r37Var3);
                c3.q = j;
                return c3;
            }
            r37 r37Var4 = r37Var;
            v2f.p(!r37Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            sk8 d = j2.d(r37Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        r37 r37Var5 = r37Var;
        v2f.p(!r37Var5.c());
        if (!equals) {
            r7cVar = r7c.d;
            a8cVar = this.b;
            gs5 gs5Var2 = is5.b;
            list = se9.e;
        } else {
            r7cVar = j2.h;
            a8cVar = j2.i;
            list = j2.j;
        }
        sk8 c4 = j2.d(r37Var5, longValue, longValue, longValue, 0L, r7cVar, a8cVar, list).c(r37Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        c(new tk8(f, i().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(wxb wxbVar, int i, long j) {
        if (wxbVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= wxbVar.o()) {
            i = wxbVar.a(this.I);
            j = gic.i0(wxbVar.m(i, this.a, 0L).k);
        }
        return wxbVar.i(this.a, this.o, i, gic.T(j));
    }

    @Override
    public final boolean f() {
        y1();
        return this.p0.g;
    }

    @Override
    public final c8c f0() {
        y1();
        return (c8c) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        gsa gsaVar = this.Z;
        if (i == gsaVar.a && i2 == gsaVar.b) {
            return;
        }
        this.Z = new gsa(i, i2);
        fg2 fg2Var = this.s0;
        if (fg2Var != null) {
            fg2Var.execute(new nt(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new jm0(i, i2, (byte) 1));
        m1(2, 14, new gsa(i, i2));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final jx6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        amd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + gic.a + "] [" + cx6.b() + "]");
        y1();
        this.y.G();
        this.z.c(false);
        this.A.e(false);
        s84 s84Var = this.E;
        if (s84Var != null && Build.VERSION.SDK_INT >= 34) {
            s84Var.a();
        }
        na0 na0Var = this.D;
        ((smb) na0Var.f).f();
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
        sk8 sk8Var = this.p0;
        if (sk8Var.p) {
            sk8Var = sk8Var.a();
            this.p0 = sk8Var;
        }
        sk8 c1 = c1(sk8Var, 1);
        this.p0 = c1;
        sk8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        dc3 dc3Var2 = this.s;
        smb smbVar = dc3Var2.n;
        smbVar.getClass();
        smbVar.e(new be2(dc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = m63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            sk8 sk8Var2 = this.p0;
            if (sk8Var2.a.b(sk8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            sk8 sk8Var3 = this.p0;
            v2f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", sk8Var3.b.a, sk8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            sk8 sk8Var = this.p0;
            r37 r37Var = sk8Var.b;
            wxb wxbVar = sk8Var.a;
            Object obj = r37Var.a;
            txb txbVar = this.o;
            wxbVar.g(obj, txbVar);
            return gic.i0(txbVar.a(r37Var.b, r37Var.c));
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

    public final sk8 h1(sk8 sk8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(sk8Var);
        long V0 = V0(sk8Var);
        wxb wxbVar = sk8Var.a;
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
        fqa fqaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = fqaVar.b;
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
        this.O = new fqa(iArr2, new Random(fqaVar.a.nextLong()));
        wl8 wl8Var = new wl8(arrayList, this.O);
        sk8 d1 = d1(sk8Var, wl8Var, Y0(wxbVar, wl8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (d94.T(this.a, this.o, this.H, this.I, sk8Var.b.a, wxbVar, wl8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        fqa fqaVar2 = this.O;
        smb smbVar = this.l.h;
        smbVar.getClass();
        rmb d = smb.d();
        d.a = smbVar.a.obtainMessage(20, i, i2, fqaVar2);
        d.b();
        return d1;
    }

    @Override
    public final tk8 i() {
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
        bc6 bc6Var = this.m;
        if (!equals) {
            this.a0 = n00Var;
            m1(1, 3, n00Var);
            bc6Var.c(20, new iw3(n00Var, (byte) 9));
        }
        n00 n00Var2 = this.a0;
        smb smbVar = this.l.h;
        smbVar.getClass();
        rmb d = smb.d();
        d.a = smbVar.a.obtainMessage(31, z ? 1 : 0, 0, n00Var2);
        d.b();
        bc6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        o84 o84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != o84Var) {
                amd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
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
    public final void j0(jx6 jx6Var) {
        y1();
        jx6Var.getClass();
        if (jx6Var.equals(this.R)) {
            return;
        }
        this.R = jx6Var;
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
            v2f.f(z2);
            wxb wxbVar = this.p0.a;
            if (!wxbVar.p() && i >= wxbVar.o()) {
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
                amd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                a94 a94Var = new a94(this.p0);
                a94Var.a(1);
                t84 t84Var = this.k.b;
                t84Var.j.e(new c24(t84Var, a94Var, (byte) 8));
                return;
            }
            sk8 sk8Var = this.p0;
            int i2 = sk8Var.e;
            if (i2 == 3 || (i2 == 4 && !wxbVar.p())) {
                sk8Var = this.p0.h(2);
            }
            int l0 = l0();
            sk8 d1 = d1(sk8Var, wxbVar, e1(wxbVar, i, j));
            this.l.h.c(3, new c94(wxbVar, i, gic.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return gic.i0(W0(this.p0));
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
        wxb y0 = y0();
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
                rl8 U0 = U0(sh0Var);
                v2f.p(!U0.f);
                U0.c = i2;
                v2f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (sh0 sh0Var2 : this.h) {
            if (sh0Var2 != null && (i == -1 || sh0Var2.b == i)) {
                rl8 U02 = U0(sh0Var2);
                v2f.p(!U02.f);
                U02.c = i2;
                v2f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        wxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        vxb vxbVar = this.a;
        if (y0.m(l0, vxbVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (gic.E(vxbVar.f) - vxbVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            fe feVar = new fe(i, (byte) 3);
            bc6 bc6Var = this.m;
            bc6Var.c(8, feVar);
            u1();
            bc6Var.b();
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
        return gic.i0(this.p0.r);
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
            d47 d47Var = new d47((ph0) list.get(i3), this.q);
            arrayList2.add(d47Var);
            arrayList.add(i3, new q84(d47Var.b, d47Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        wl8 wl8Var = new wl8(arrayList, this.O);
        boolean p = wl8Var.p();
        int i4 = wl8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = wl8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        sk8 d1 = d1(this.p0, wl8Var, e1(wl8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!wl8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        sk8 c1 = c1(d1, i5);
        this.l.h.c(17, new y84(arrayList2, this.O, i2, gic.T(j2))).b();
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
    public final void p0(gl8 gl8Var) {
        boolean z;
        y1();
        gl8Var.getClass();
        bc6 bc6Var = this.m;
        if (bc6Var.i) {
            if (Thread.currentThread() == bc6Var.a) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = bc6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ac6 ac6Var = (ac6) it.next();
            if (ac6Var.a.equals(gl8Var)) {
                zb6 zb6Var = bc6Var.c;
                ac6Var.d = true;
                if (zb6Var != null && ac6Var.c) {
                    ac6Var.c = false;
                    zb6Var.b(ac6Var.a, ac6Var.b.f());
                }
                copyOnWriteArraySet.remove(ac6Var);
            }
        }
    }

    public final void p1(k4a k4aVar) {
        y1();
        if (k4aVar == null) {
            k4aVar = k4a.f;
        }
        if (!this.N.equals(k4aVar)) {
            this.N = k4aVar;
            this.l.h.c(5, k4aVar).b();
        }
    }

    @Override
    public final el8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(bx6 bx6Var) {
        N0(is5.u(bx6Var));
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
    public final void r(bx6 bx6Var, long j) {
        T(is5.u(bx6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        iyb iybVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((q84) arrayList.get(i3)).b.k.a((bx6) list.get(i3 - i))) {
                }
            }
            this.J++;
            smb smbVar = this.l.h;
            smbVar.getClass();
            rmb d = smb.d();
            d.a = smbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                q84 q84Var = (q84) arrayList.get(i4);
                wxb wxbVar = q84Var.c;
                bx6 bx6Var = (bx6) list.get(i4 - i);
                if (wxbVar instanceof iyb) {
                    iybVar = new iyb(((iyb) wxbVar).e, bx6Var);
                } else {
                    iybVar = new iyb(wxbVar, bx6Var);
                }
                q84Var.c = iybVar;
            }
            w1(this.p0.j(new wl8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        sk8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            amd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        gs5 gs5Var = is5.b;
        this.e0 = new m63(this.p0.s, se9.e);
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
        v2f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            wxb y0 = y0();
            this.J++;
            gic.S(i, min, min2, arrayList);
            fqa fqaVar = this.O;
            fqaVar.getClass();
            this.O = fqaVar;
            wl8 wl8Var = new wl8(arrayList, this.O);
            sk8 sk8Var = this.p0;
            sk8 d1 = d1(sk8Var, wl8Var, Y0(y0, wl8Var, X0(sk8Var), V0(this.p0)));
            fqa fqaVar2 = this.O;
            d94 d94Var = this.l;
            d94Var.getClass();
            d94Var.h.c(19, new z84(i, min, min2, fqaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(f84 f84Var) {
        sk8 sk8Var = this.p0;
        sk8 c = sk8Var.c(sk8Var.b);
        c.q = c.s;
        c.r = 0L;
        sk8 c1 = c1(c, 1);
        if (f84Var != null) {
            c1 = c1.f(f84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final bx6 u() {
        wxb y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        wxb y0 = y0();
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
        el8 el8Var = this.P;
        String str = gic.a;
        t84 t84Var = this.f;
        boolean m = t84Var.m();
        boolean c0 = t84Var.c0();
        boolean b1 = t84Var.b1();
        boolean a1 = t84Var.a1();
        boolean P0 = t84Var.P0();
        boolean u0 = t84Var.u0();
        boolean p = t84Var.y0().p();
        dl8 dl8Var = new dl8();
        dl8Var.a.c(this.c.a);
        boolean z7 = !m;
        dl8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        dl8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        dl8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        dl8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        dl8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        dl8Var.a(9, z5);
        dl8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        dl8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        dl8Var.a(12, z8);
        el8 b = dl8Var.b();
        this.P = b;
        if (!b.equals(el8Var)) {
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
            bc6 bc6Var = this.m;
            bc6Var.c(9, l84Var);
            u1();
            bc6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        sk8 sk8Var = this.p0;
        int i3 = sk8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (sk8Var.l == z && i3 == i2 && sk8Var.m == i) {
            return;
        }
        this.J++;
        if (sk8Var.p) {
            sk8Var = sk8Var.a();
        }
        sk8 e = sk8Var.e(i, i2, z);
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
        String str = gic.a;
        long d = pze.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return gic.i(twe.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final sk8 sk8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        bx6 bx6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        bx6 bx6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        bx6 bx6Var3;
        Object obj4;
        long j5;
        boolean z5;
        sk8 sk8Var2 = this.p0;
        this.p0 = sk8Var;
        if (!sk8Var.a.p()) {
            if (sk8Var.a.b(sk8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            v2f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", sk8Var.b.a, sk8Var.a.getClass().getName(), Integer.valueOf(sk8Var.a.o())), z5);
        }
        boolean equals = sk8Var2.a.equals(sk8Var.a);
        vxb vxbVar = this.a;
        txb txbVar = this.o;
        wxb wxbVar = sk8Var2.a;
        r37 r37Var = sk8Var2.b;
        wxb wxbVar2 = sk8Var.a;
        r37 r37Var2 = sk8Var.b;
        if (wxbVar2.p() && wxbVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (wxbVar2.p() != wxbVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!wxbVar.m(wxbVar.g(r37Var.a, txbVar).c, vxbVar, 0L).a.equals(wxbVar2.m(wxbVar2.g(r37Var2.a, txbVar).c, vxbVar, 0L).a)) {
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
                    jnb.c();
                    return;
                }
            } else if (z && i2 == 0 && r37Var.d < r37Var2.d) {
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
            if (!sk8Var.a.p()) {
                bx6Var = sk8Var.a.m(sk8Var.a.g(sk8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                bx6Var = null;
            }
            this.o0 = jx6.M;
        } else {
            bx6Var = null;
        }
        if (booleanValue || !sk8Var2.j.equals(sk8Var.j)) {
            hx6 a = this.o0.a();
            List list = sk8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                zj7 zj7Var = (zj7) list.get(i12);
                int i13 = i4;
                while (true) {
                    xj7[] xj7VarArr = zj7Var.a;
                    if (i13 < xj7VarArr.length) {
                        xj7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new jx6(a);
        }
        jx6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (sk8Var2.l != sk8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (sk8Var2.e != sk8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (sk8Var2.g != sk8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new r51(sk8Var, i));
        }
        if (z) {
            txb txbVar2 = new txb();
            if (!sk8Var2.a.p()) {
                Object obj5 = sk8Var2.b.a;
                sk8Var2.a.g(obj5, txbVar2);
                int i14 = txbVar2.c;
                int b = sk8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = sk8Var2.a.m(i14, this.a, 0L).a;
                bx6Var2 = this.a.b;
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
                bx6Var2 = null;
                obj2 = null;
            }
            r37 r37Var3 = sk8Var2.b;
            if (i2 == 0) {
                boolean c = r37Var3.c();
                r37 r37Var4 = sk8Var2.b;
                if (c) {
                    j4 = txbVar2.a(r37Var4.b, r37Var4.c);
                    Z0 = Z0(sk8Var2);
                } else if (r37Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = txbVar2.e;
                    j3 = txbVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (r37Var3.c()) {
                j4 = sk8Var2.s;
                Z0 = Z0(sk8Var2);
            } else {
                j2 = txbVar2.e;
                j3 = sk8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = gic.i0(j4);
            long i02 = gic.i0(Z0);
            r37 r37Var5 = sk8Var2.b;
            hl8 hl8Var = new hl8(obj, i10, bx6Var2, obj2, i11, i0, i02, r37Var5.b, r37Var5.c);
            vxb vxbVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                sk8 sk8Var3 = this.p0;
                Object obj6 = sk8Var3.b.a;
                sk8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, vxbVar2, 0L).a;
                bx6Var3 = vxbVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                bx6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = gic.i0(j);
            if (this.p0.b.c()) {
                j5 = gic.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            r37 r37Var6 = this.p0.b;
            this.m.c(11, new m84(i2, hl8Var, new hl8(obj3, l0, bx6Var3, obj4, i15, i03, j5, r37Var6.b, r37Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new dh(bx6Var, intValue, (byte) 8));
        }
        if (sk8Var2.f != sk8Var.f) {
            this.m.c(10, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
            if (sk8Var.f != null) {
                this.m.c(10, new yb6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        sk8 sk8Var4 = sk8Var;
                        gl8 gl8Var = (gl8) obj8;
                        switch (b2) {
                            case 0:
                                gl8Var.d(sk8Var4.g);
                                gl8Var.o(sk8Var4.g);
                                return;
                            case 1:
                                gl8Var.H(sk8Var4.e, sk8Var4.l);
                                return;
                            case 2:
                                gl8Var.t(sk8Var4.e);
                                return;
                            case 3:
                                gl8Var.p(sk8Var4.m, sk8Var4.l);
                                return;
                            case 4:
                                gl8Var.b(sk8Var4.n);
                                return;
                            case 5:
                                gl8Var.P(sk8Var4.m());
                                return;
                            case 6:
                                gl8Var.J(sk8Var4.o);
                                return;
                            case 7:
                                gl8Var.E(sk8Var4.f);
                                return;
                            case 8:
                                gl8Var.F(sk8Var4.f);
                                return;
                            default:
                                gl8Var.z((c8c) sk8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        a8c a8cVar = sk8Var2.i;
        a8c a8cVar2 = sk8Var.i;
        if (a8cVar != a8cVar2) {
            lf3 lf3Var = this.i;
            lf3Var.getClass();
            lf3Var.c = (ix4) a8cVar2.f;
            this.m.c(2, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new iw3(this.Q, (byte) 8));
        }
        if (i8 != 0) {
            this.m.c(3, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || sk8Var2.m != sk8Var.m) {
            this.m.c(5, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (sk8Var2.n != sk8Var.n) {
            this.m.c(6, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (sk8Var2.m() != sk8Var.m()) {
            this.m.c(7, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!sk8Var2.o.equals(sk8Var.o)) {
            this.m.c(12, new yb6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    sk8 sk8Var4 = sk8Var;
                    gl8 gl8Var = (gl8) obj8;
                    switch (b2) {
                        case 0:
                            gl8Var.d(sk8Var4.g);
                            gl8Var.o(sk8Var4.g);
                            return;
                        case 1:
                            gl8Var.H(sk8Var4.e, sk8Var4.l);
                            return;
                        case 2:
                            gl8Var.t(sk8Var4.e);
                            return;
                        case 3:
                            gl8Var.p(sk8Var4.m, sk8Var4.l);
                            return;
                        case 4:
                            gl8Var.b(sk8Var4.n);
                            return;
                        case 5:
                            gl8Var.P(sk8Var4.m());
                            return;
                        case 6:
                            gl8Var.J(sk8Var4.o);
                            return;
                        case 7:
                            gl8Var.E(sk8Var4.f);
                            return;
                        case 8:
                            gl8Var.F(sk8Var4.f);
                            return;
                        default:
                            gl8Var.z((c8c) sk8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (sk8Var2.p != sk8Var.p) {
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
        ct5 ct5Var = this.A;
        tuc tucVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    jnb.c();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                tucVar.c(z);
                ct5Var.e(s());
                return;
            }
        }
        tucVar.c(false);
        ct5Var.e(false);
    }

    @Override
    public final void y(gl8 gl8Var) {
        gl8Var.getClass();
        this.m.a(gl8Var);
    }

    @Override
    public final wxb y0() {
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
            String str = gic.a;
            Locale locale = Locale.US;
            String j = z00.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                amd.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            jnb.g(j);
        }
    }

    @Override
    public final long z() {
        wxb y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return gic.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
