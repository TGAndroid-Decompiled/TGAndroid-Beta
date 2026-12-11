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
public final class a94 implements un8 {
    public final vu5 A;
    public final short B;
    public final ay4 C;
    public final ya0 D;
    public final z84 E;
    public final w27 F;
    public final w27 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final t2a M;
    public r6a N;
    public nsa O;
    public qn8 P;
    public uy6 Q;
    public uy6 R;
    public sr4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public xua Z;
    public final i0c a;
    public x00 a0;
    public final jac b;
    public float b0;
    public final qn8 c;
    public float c0;
    public final st2 d;
    public boolean d0;
    public final Context e;
    public u63 e0;
    public final a94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final uf3 i;
    public boolean i0;
    public final gpb j;
    public final fh3 j0;
    public final r84 k;
    public poc k0;
    public final k94 l;
    public final short l0;
    public final wd6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final g0c o;
    public uy6 o0;
    public final ArrayList p;
    public en8 p0;
    public final boolean q;
    public int q0;
    public final a57 r;
    public long r0;
    public final lc3 s;
    public ng2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final sc3 u;
    public final epb v;
    public final v84 w;
    public final w84 x;
    public final hl4 y;
    public final bxc z;

    static {
        ny6.a("media3.exoplayer");
    }

    public a94(n84 n84Var) {
        boolean z;
        int i;
        byte b;
        a94 a94Var;
        boolean z2;
        z84 z84Var;
        a94 obj = new Object();
        obj.a = new i0c();
        obj.t0 = new ArrayList();
        obj.d = new st2();
        try {
            hod.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + nkc.a + "]");
            Context context = n84Var.a;
            epb epbVar = n84Var.b;
            obj.e = context.getApplicationContext();
            n84Var.h.getClass();
            obj.s = new lc3(epbVar);
            obj.h0 = n84Var.j;
            obj.a0 = n84Var.k;
            obj.Y = n84Var.l;
            obj.d0 = false;
            obj.B = n84Var.u;
            v84 v84Var = new v84(obj);
            obj.w = v84Var;
            obj.x = new Object();
            ei0[] d = ((we3) n84Var.c.get()).d(new Handler(n84Var.i), v84Var, v84Var, v84Var, v84Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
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
            uf3 uf3Var = (uf3) n84Var.e.get();
            obj.i = uf3Var;
            obj.r = (a57) n84Var.d.get();
            sc3 d2 = sc3.d(n84Var.g.b);
            obj.u = d2;
            obj.q = n84Var.m;
            obj.N = n84Var.n;
            obj.l0 = n84Var.p;
            obj.m0 = n84Var.q;
            obj.n0 = n84Var.r;
            obj.M = n84Var.o;
            Looper looper = n84Var.i;
            obj.t = looper;
            obj.v = epbVar;
            obj.f = obj;
            obj.m = new wd6(new CopyOnWriteArraySet(), looper, looper.getThread(), epbVar, new fu3(obj, (byte) 18), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new nsa();
            ei0[] ei0VarArr2 = obj.g;
            jac jacVar = new jac(new ki9[ei0VarArr2.length], new m94[ei0VarArr2.length], lac.b, null);
            obj.b = jacVar;
            obj.o = new g0c();
            pn8 pn8Var = new pn8();
            pn8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            uf3Var.getClass();
            pn8Var.a(29, true);
            qn8 b3 = pn8Var.b();
            obj.c = b3;
            pn8 pn8Var2 = new pn8();
            w41 w41Var = pn8Var2.a;
            w41Var.c(b3.a);
            w41Var.b(4);
            w41Var.b(10);
            obj.P = pn8Var2.b();
            obj.j = epbVar.a(looper, null);
            r84 r84Var = new r84(obj, (byte) 0);
            obj.k = r84Var;
            obj.p0 = en8.k(jacVar);
            obj.s.W(obj, looper);
            zn8 zn8Var = new zn8(n84Var.B);
            k94 k94Var = new k94(obj.e, obj.g, obj.h, uf3Var, jacVar, (me3) n84Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, n84Var.s, n84Var.t, n84Var.C, looper, epbVar, r84Var, zn8Var, obj.x, n84Var.D);
            gpb gpbVar = k94Var.h;
            obj.l = k94Var;
            Looper looper2 = k94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            uy6 uy6Var = uy6.M;
            obj.Q = uy6Var;
            obj.R = uy6Var;
            obj.o0 = uy6Var;
            obj.q0 = -1;
            obj.e0 = u63.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = n84Var.z;
                    gpb a = epbVar.a(k94Var.r, null);
                    i = i3;
                    b = 1;
                    eh ehVar = new eh(context2, z3, (Object) obj, zn8Var, (byte) 17);
                    a94Var = obj;
                    a.e(ehVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = i3;
                b = 1;
                a94Var = obj;
            }
            a94 a94Var2 = a94Var;
            try {
                ay4 ay4Var = new ay4((Object) 0, looper2, looper, epbVar, new r84(a94Var, b));
                a94Var2.C = ay4Var;
                ay4Var.m(new fy3(a94Var2, (byte) 10));
                Context context3 = n84Var.a;
                Looper looper3 = n84Var.i;
                v84 v84Var2 = a94Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = epbVar.a(looper2, null);
                obj2.c = new y00(obj2, epbVar.a(looper3, null), v84Var2);
                a94Var2.y = obj2;
                obj2.G();
                if (n84Var.v != Integer.MAX_VALUE && n84Var.w != Integer.MAX_VALUE && n84Var.x != Integer.MAX_VALUE && n84Var.y != Integer.MAX_VALUE) {
                    z2 = b;
                } else {
                    z2 = false;
                }
                bxc bxcVar = new bxc(context, looper2, epbVar);
                a94Var2.z = bxcVar;
                if (bxcVar.a != z2) {
                    bxcVar.a = z2;
                    bxcVar.a(z2, bxcVar.b);
                }
                a94Var2.A = new vu5(context, looper2, epbVar);
                a94Var2.j0 = fh3.c;
                a94Var2.k0 = poc.d;
                a94Var2.Z = xua.c;
                if (i >= 34) {
                    z84Var = new z84(a94Var2, context);
                } else {
                    z84Var = null;
                }
                a94Var2.E = z84Var;
                a94Var2.F = new w27((byte) 24);
                a94Var2.G = new w27((byte) 24);
                obj = a94Var2;
                obj.D = new ya0(obj, a94Var2.w, a94Var2.v, n84Var.v, n84Var.w, n84Var.x, n84Var.y);
                gpbVar.c(38, obj.M).b();
                x00 x00Var = obj.a0;
                gpbVar.getClass();
                fpb d3 = gpb.d();
                d3.a = gpbVar.a.obtainMessage(31, 0, 0, x00Var);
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
                obj = a94Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long Z0(en8 en8Var) {
        i0c i0cVar = new i0c();
        g0c g0cVar = new g0c();
        en8Var.a.g(en8Var.b.a, g0cVar);
        long j = en8Var.c;
        if (j == -9223372036854775807L) {
            return en8Var.a.m(g0cVar.c, i0cVar, 0L).k;
        }
        return g0cVar.e + j;
    }

    public static en8 c1(en8 en8Var, int i) {
        en8 h = en8Var.h(i);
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
        en8 en8Var = this.p0;
        return en8Var.a.b(en8Var.b.a);
    }

    @Override
    public final void A0(int i, my6 my6Var) {
        r0(bu5.u(my6Var), i, i + 1);
    }

    @Override
    public final poc B() {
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
    public final void D0(my6 my6Var) {
        N0(bu5.u(my6Var));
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
    public final x00 F() {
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
    public final iac G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final fh3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        en8 en8Var = this.p0;
        long j = 0;
        if (en8Var.k.d != en8Var.b.d) {
            return nkc.i0(en8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = en8Var.q;
        if (this.p0.k.c()) {
            en8 en8Var2 = this.p0;
            en8Var2.a.g(en8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        en8 en8Var3 = this.p0;
        j0c j0cVar = en8Var3.a;
        Object obj = en8Var3.k.a;
        g0c g0cVar = this.o;
        j0cVar.g(obj, g0cVar);
        return nkc.i0(j + g0cVar.e);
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
                j0c y0 = y0();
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
    public final void M(iac iacVar) {
        y1();
        uf3 uf3Var = this.i;
        uf3Var.getClass();
        iac G0 = G0();
        if (!iacVar.equals(uf3Var.f)) {
            uf3Var.m(iacVar);
        }
        if (!G0.equals(iacVar)) {
            this.m.e(19, new lw3(iacVar, (byte) 11));
        }
    }

    @Override
    public final uy6 M0() {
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
        g5f.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            en8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        j0c y0 = y0();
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
        g5f.f(z);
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
        float h = nkc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new q84(h, (byte) 0));
    }

    public final en8 R0(en8 en8Var, int i, List list) {
        j0c j0cVar = en8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                n57 n57Var = new n57((bi0) list.get(i2), this.q);
                arrayList.add(n57Var);
                arrayList2.add(i2 + i, new x84(n57Var.b, n57Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                io8 io8Var = new io8(arrayList2, this.O);
                en8 d1 = d1(en8Var, io8Var, Y0(j0cVar, io8Var, X0(en8Var), V0(en8Var)));
                nsa nsaVar = this.O;
                gpb gpbVar = this.l.h;
                f94 f94Var = new f94(arrayList, nsaVar, -1, -9223372036854775807L);
                gpbVar.getClass();
                fpb d = gpb.d();
                d.a = gpbVar.a.obtainMessage(18, i, 0, f94Var);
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

    public final uy6 S0() {
        boolean z;
        j0c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        my6 my6Var = y0.m(l0(), this.a, 0L).b;
        sy6 a = this.o0.a();
        uy6 uy6Var = my6Var.d;
        if (uy6Var != null) {
            bu5 bu5Var = uy6Var.L;
            byte[] bArr = uy6Var.k;
            CharSequence charSequence = uy6Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = uy6Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = uy6Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = uy6Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = uy6Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = uy6Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = uy6Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = uy6Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.f(z);
                a.h = l;
            }
            qa9 qa9Var = uy6Var.i;
            if (qa9Var != null) {
                a.i = qa9Var;
            }
            qa9 qa9Var2 = uy6Var.j;
            if (qa9Var2 != null) {
                a.j = qa9Var2;
            }
            Uri uri = uy6Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, uy6Var.m);
                a.l = uy6Var.l;
            }
            Integer num = uy6Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = uy6Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = uy6Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = uy6Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = uy6Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = uy6Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = uy6Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = uy6Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = uy6Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = uy6Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = uy6Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = uy6Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = uy6Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = uy6Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = uy6Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = uy6Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = uy6Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = uy6Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = uy6Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = uy6Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = uy6Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = uy6Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = uy6Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!bu5Var.isEmpty()) {
                a.K = bu5.q(bu5Var);
            }
        }
        return new uy6(a);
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
            arrayList.add(this.r.d((my6) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final m84 U() {
        y1();
        return this.p0.f;
    }

    public final do8 U0(co8 co8Var) {
        int X0 = X0(this.p0);
        j0c j0cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        k94 k94Var = this.l;
        return new do8(k94Var, co8Var, j0cVar, X0, k94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(en8 en8Var) {
        b57 b57Var = en8Var.b;
        long j = en8Var.c;
        j0c j0cVar = en8Var.a;
        if (b57Var.c()) {
            Object obj = en8Var.b.a;
            g0c g0cVar = this.o;
            j0cVar.g(obj, g0cVar);
            if (j == -9223372036854775807L) {
                return nkc.i0(j0cVar.m(X0(en8Var), this.a, 0L).k);
            }
            return nkc.i0(j) + nkc.i0(g0cVar.e);
        }
        return nkc.i0(W0(en8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(en8 en8Var) {
        long j;
        if (en8Var.a.p()) {
            return nkc.T(this.r0);
        }
        if (en8Var.p) {
            j = en8Var.l();
        } else {
            j = en8Var.s;
        }
        if (en8Var.b.c()) {
            return j;
        }
        j0c j0cVar = en8Var.a;
        Object obj = en8Var.b.a;
        g0c g0cVar = this.o;
        j0cVar.g(obj, g0cVar);
        return j + g0cVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(en8 en8Var) {
        if (en8Var.a.p()) {
            return this.q0;
        }
        return en8Var.a.g(en8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(j0c j0cVar, io8 io8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!j0cVar.p() && !io8Var.p()) {
            Pair i3 = j0cVar.i(this.a, this.o, i, nkc.T(j));
            Object obj = i3.first;
            if (io8Var.b(obj) != -1) {
                return i3;
            }
            int T = k94.T(this.a, this.o, this.H, this.I, obj, j0cVar, io8Var);
            if (T != -1) {
                i0c i0cVar = this.a;
                io8Var.m(T, i0cVar, 0L);
                return e1(io8Var, T, nkc.i0(i0cVar.k));
            }
            return e1(io8Var, -1, -9223372036854775807L);
        }
        if (j0cVar.p() || !io8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(io8Var, i2, j2);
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
        en8 en8Var = this.p0;
        if (en8Var.e != 1) {
            return;
        }
        en8 f = en8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        en8 c1 = c1(f, i);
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
        j0c y0 = y0();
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
            en8 en8Var = this.p0;
            if (en8Var.k.equals(en8Var.b)) {
                return nkc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        j0c y0 = y0();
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
    public final void c(fn8 fn8Var) {
        y1();
        if (this.p0.o.equals(fn8Var)) {
            return;
        }
        en8 g = this.p0.g(fn8Var);
        this.J++;
        this.l.h.c(4, fn8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final boolean c0() {
        j0c y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(float f) {
        c(new fn8(f, j().b));
    }

    @Override
    public final void d0() {
        int e;
        j0c y0 = y0();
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

    public final en8 d1(en8 en8Var, j0c j0cVar, Pair pair) {
        boolean z;
        b57 b57Var;
        aac aacVar;
        jac jacVar;
        List list;
        int i;
        long j;
        if (!j0cVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        g5f.f(z);
        j0c j0cVar2 = en8Var.a;
        long V0 = V0(en8Var);
        en8 j2 = en8Var.j(j0cVar);
        if (j0cVar.p()) {
            b57 b57Var2 = en8.u;
            long T = nkc.T(this.r0);
            aac aacVar2 = aac.d;
            jac jacVar2 = this.b;
            zt5 zt5Var = bu5.b;
            en8 c = j2.d(b57Var2, T, T, T, 0L, aacVar2, jacVar2, dh9.e).c(b57Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = nkc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            b57Var = new b57(pair.first);
        } else {
            b57Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = nkc.T(V0);
        if (!j0cVar2.p()) {
            T2 -= j0cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == j0cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = j0cVar.b(j2.k.a);
                if (b != -1 && j0cVar.f(b, this.o, false).c == j0cVar.g(b57Var.a, this.o).c) {
                    return j2;
                }
                j0cVar.g(b57Var.a, this.o);
                boolean c2 = b57Var.c();
                g0c g0cVar = this.o;
                if (c2) {
                    j = g0cVar.a(b57Var.b, b57Var.c);
                } else {
                    j = g0cVar.d;
                }
                b57 b57Var3 = b57Var;
                en8 c3 = j2.d(b57Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(b57Var3);
                c3.q = j;
                return c3;
            }
            b57 b57Var4 = b57Var;
            g5f.p(!b57Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            en8 d = j2.d(b57Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        b57 b57Var5 = b57Var;
        g5f.p(!b57Var5.c());
        if (!equals) {
            aacVar = aac.d;
            jacVar = this.b;
            zt5 zt5Var2 = bu5.b;
            list = dh9.e;
        } else {
            aacVar = j2.h;
            jacVar = j2.i;
            list = j2.j;
        }
        en8 c4 = j2.d(b57Var5, longValue, longValue, longValue, 0L, aacVar, jacVar, list).c(b57Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(long j) {
        k1(j);
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(j0c j0cVar, int i, long j) {
        if (j0cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= j0cVar.o()) {
            i = j0cVar.a(this.I);
            j = nkc.i0(j0cVar.m(i, this.a, 0L).k);
        }
        return j0cVar.i(this.a, this.o, i, nkc.T(j));
    }

    @Override
    public final boolean f() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final lac f0() {
        y1();
        return (lac) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        xua xuaVar = this.Z;
        if (i == xuaVar.a && i2 == xuaVar.b) {
            return;
        }
        this.Z = new xua(i, i2);
        ng2 ng2Var = this.s0;
        if (ng2Var != null) {
            ng2Var.execute(new zt(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new vm0(i, i2, (byte) 1));
        m1(2, 14, new xua(i, i2));
    }

    @Override
    public final boolean g() {
        y1();
        return this.p0.g;
    }

    @Override
    public final uy6 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        hod.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + nkc.a + "] [" + ny6.b() + "]");
        y1();
        this.y.G();
        this.z.b(false);
        this.A.c(false);
        z84 z84Var = this.E;
        if (z84Var != null && Build.VERSION.SDK_INT >= 34) {
            z84Var.a();
        }
        ya0 ya0Var = this.D;
        ((gpb) ya0Var.f).f();
        ((a94) ya0Var.a).p0((j40) ya0Var.b);
        k94 k94Var = this.l;
        if (!k94Var.a0 && k94Var.r.getThread().isAlive()) {
            k94Var.a0 = true;
            st2 st2Var = new st2(k94Var.F);
            k94Var.h.c(7, st2Var).b();
            z = st2Var.c(k94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new fu3((byte) 17));
        }
        this.m.d();
        this.j.f();
        sc3 sc3Var = this.u;
        lc3 lc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) sc3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            rf0 rf0Var = (rf0) it.next();
            if (rf0Var.b == lc3Var) {
                rf0Var.c = true;
                copyOnWriteArrayList.remove(rf0Var);
            }
        }
        en8 en8Var = this.p0;
        if (en8Var.p) {
            en8Var = en8Var.a();
            this.p0 = en8Var;
        }
        en8 c1 = c1(en8Var, 1);
        this.p0 = c1;
        en8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        lc3 lc3Var2 = this.s;
        gpb gpbVar = lc3Var2.n;
        gpbVar.getClass();
        gpbVar.e(new je2(lc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = u63.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            en8 en8Var2 = this.p0;
            if (en8Var2.a.b(en8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            en8 en8Var3 = this.p0;
            g5f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", en8Var3.b.a, en8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            en8 en8Var = this.p0;
            b57 b57Var = en8Var.b;
            j0c j0cVar = en8Var.a;
            Object obj = b57Var.a;
            g0c g0cVar = this.o;
            j0cVar.g(obj, g0cVar);
            return nkc.i0(g0cVar.a(b57Var.b, b57Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final u63 h0() {
        y1();
        return this.e0;
    }

    public final en8 h1(en8 en8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(en8Var);
        long V0 = V0(en8Var);
        j0c j0cVar = en8Var.a;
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
        nsa nsaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = nsaVar.b;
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
        this.O = new nsa(iArr2, new Random(nsaVar.a.nextLong()));
        io8 io8Var = new io8(arrayList, this.O);
        en8 d1 = d1(en8Var, io8Var, Y0(j0cVar, io8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (k94.T(this.a, this.o, this.H, this.I, en8Var.b.a, j0cVar, io8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        nsa nsaVar2 = this.O;
        gpb gpbVar = this.l.h;
        gpbVar.getClass();
        fpb d = gpb.d();
        d.a = gpbVar.a.obtainMessage(20, i, i2, nsaVar2);
        d.b();
        return d1;
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(x00 x00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, x00Var);
        wd6 wd6Var = this.m;
        if (!equals) {
            this.a0 = x00Var;
            m1(1, 3, x00Var);
            wd6Var.c(20, new lw3(x00Var, (byte) 10));
        }
        x00 x00Var2 = this.a0;
        gpb gpbVar = this.l.h;
        gpbVar.getClass();
        fpb d = gpb.d();
        d.a = gpbVar.a.obtainMessage(31, z ? 1 : 0, 0, x00Var2);
        d.b();
        wd6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        v84 v84Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != v84Var) {
                hod.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(v84Var);
            this.V = null;
        }
    }

    @Override
    public final fn8 j() {
        y1();
        return this.p0.o;
    }

    @Override
    public final void j0(uy6 uy6Var) {
        y1();
        uy6Var.getClass();
        if (uy6Var.equals(this.R)) {
            return;
        }
        this.R = uy6Var;
        this.m.e(15, new r84(this, (byte) 3));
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
            g5f.f(z2);
            j0c j0cVar = this.p0.a;
            if (!j0cVar.p() && i >= j0cVar.o()) {
                return;
            }
            lc3 lc3Var = this.s;
            if (!lc3Var.r) {
                nk Q = lc3Var.Q();
                lc3Var.r = true;
                lc3Var.V(Q, -1, new lv2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                hod.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                h94 h94Var = new h94(this.p0);
                h94Var.a(1);
                a94 a94Var = this.k.b;
                a94Var.j.e(new g04(a94Var, h94Var, (byte) 9));
                return;
            }
            en8 en8Var = this.p0;
            int i2 = en8Var.e;
            if (i2 == 3 || (i2 == 4 && !j0cVar.p())) {
                en8Var = this.p0.h(2);
            }
            int l0 = l0();
            en8 d1 = d1(en8Var, j0cVar, e1(j0cVar, i, j));
            this.l.h.c(3, new j94(j0cVar, i, nkc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return nkc.i0(W0(this.p0));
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
        j0c y0 = y0();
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
        ei0[] ei0VarArr;
        ei0[] ei0VarArr2;
        for (ei0 ei0Var : this.g) {
            if (i == -1 || ei0Var.b == i) {
                do8 U0 = U0(ei0Var);
                g5f.p(!U0.f);
                U0.c = i2;
                g5f.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                do8 U02 = U0(ei0Var2);
                g5f.p(!U02.f);
                U02.c = i2;
                g5f.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        j0c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        i0c i0cVar = this.a;
        if (y0.m(l0, i0cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (nkc.E(i0cVar.f) - i0cVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            se seVar = new se(i, (byte) 3);
            wd6 wd6Var = this.m;
            wd6Var.c(8, seVar);
            u1();
            wd6Var.b();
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
        return nkc.i0(this.p0.r);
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
            n57 n57Var = new n57((bi0) list.get(i3), this.q);
            arrayList2.add(n57Var);
            arrayList.add(i3, new x84(n57Var.b, n57Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        io8 io8Var = new io8(arrayList, this.O);
        boolean p = io8Var.p();
        int i4 = io8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = io8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        en8 d1 = d1(this.p0, io8Var, e1(io8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!io8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        en8 c1 = c1(d1, i5);
        this.l.h.c(17, new f94(arrayList2, this.O, i2, nkc.T(j2))).b();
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
    public final void p0(sn8 sn8Var) {
        boolean z;
        y1();
        sn8Var.getClass();
        wd6 wd6Var = this.m;
        if (wd6Var.i) {
            if (Thread.currentThread() == wd6Var.a) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = wd6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            vd6 vd6Var = (vd6) it.next();
            if (vd6Var.a.equals(sn8Var)) {
                ud6 ud6Var = wd6Var.c;
                vd6Var.d = true;
                if (ud6Var != null && vd6Var.c) {
                    vd6Var.c = false;
                    ud6Var.f(vd6Var.a, vd6Var.b.f());
                }
                copyOnWriteArraySet.remove(vd6Var);
            }
        }
    }

    public final void p1(r6a r6aVar) {
        y1();
        if (r6aVar == null) {
            r6aVar = r6a.f;
        }
        if (!this.N.equals(r6aVar)) {
            this.N = r6aVar;
            this.l.h.c(5, r6aVar).b();
        }
    }

    @Override
    public final qn8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(my6 my6Var) {
        N0(bu5.u(my6Var));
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
        k94 k94Var = this.l;
        if (!k94Var.a0 && k94Var.r.getThread().isAlive()) {
            st2 st2Var = new st2(k94Var.F);
            k94Var.h.c(30, new Pair(surface, st2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = st2Var.c(j);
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
            t1(new m84(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(my6 my6Var, long j) {
        T(bu5.u(my6Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        u0c u0cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((x84) arrayList.get(i3)).b.k.a((my6) list.get(i3 - i))) {
                }
            }
            this.J++;
            gpb gpbVar = this.l.h;
            gpbVar.getClass();
            fpb d = gpb.d();
            d.a = gpbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                x84 x84Var = (x84) arrayList.get(i4);
                j0c j0cVar = x84Var.c;
                my6 my6Var = (my6) list.get(i4 - i);
                if (j0cVar instanceof u0c) {
                    u0cVar = new u0c(((u0c) j0cVar).e, my6Var);
                } else {
                    u0cVar = new u0c(j0cVar, my6Var);
                }
                x84Var.c = u0cVar;
            }
            w1(this.p0.j(new io8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        en8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            hod.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        zt5 zt5Var = bu5.b;
        this.e0 = new u63(this.p0.s, dh9.e);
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
        g5f.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            j0c y0 = y0();
            this.J++;
            nkc.S(i, min, min2, arrayList);
            nsa nsaVar = this.O;
            nsaVar.getClass();
            this.O = nsaVar;
            io8 io8Var = new io8(arrayList, this.O);
            en8 en8Var = this.p0;
            en8 d1 = d1(en8Var, io8Var, Y0(y0, io8Var, X0(en8Var), V0(this.p0)));
            nsa nsaVar2 = this.O;
            k94 k94Var = this.l;
            k94Var.getClass();
            k94Var.h.c(19, new g94(i, min, min2, nsaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(m84 m84Var) {
        en8 en8Var = this.p0;
        en8 c = en8Var.c(en8Var.b);
        c.q = c.s;
        c.r = 0L;
        en8 c1 = c1(c, 1);
        if (m84Var != null) {
            c1 = c1.f(m84Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final my6 u() {
        j0c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        j0c y0 = y0();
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
        qn8 qn8Var = this.P;
        String str = nkc.a;
        a94 a94Var = this.f;
        boolean m = a94Var.m();
        boolean c0 = a94Var.c0();
        boolean b1 = a94Var.b1();
        boolean a1 = a94Var.a1();
        boolean P0 = a94Var.P0();
        boolean u0 = a94Var.u0();
        boolean p = a94Var.y0().p();
        pn8 pn8Var = new pn8();
        pn8Var.a.c(this.c.a);
        boolean z7 = !m;
        pn8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        pn8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        pn8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        pn8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        pn8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        pn8Var.a(9, z5);
        pn8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        pn8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        pn8Var.a(12, z8);
        qn8 b = pn8Var.b();
        this.P = b;
        if (!b.equals(qn8Var)) {
            this.m.c(13, new r84(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            s84 s84Var = new s84((byte) 0, z);
            wd6 wd6Var = this.m;
            wd6Var.c(9, s84Var);
            u1();
            wd6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        en8 en8Var = this.p0;
        int i3 = en8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (en8Var.l == z && i3 == i2 && en8Var.m == i) {
            return;
        }
        this.J++;
        if (en8Var.p) {
            en8Var = en8Var.a();
        }
        en8 e = en8Var.e(i, i2, z);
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
        String str = nkc.a;
        long d = w1f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return nkc.i(aze.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final en8 en8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        my6 my6Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        my6 my6Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        my6 my6Var3;
        Object obj4;
        long j5;
        boolean z5;
        en8 en8Var2 = this.p0;
        this.p0 = en8Var;
        if (!en8Var.a.p()) {
            if (en8Var.a.b(en8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            g5f.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", en8Var.b.a, en8Var.a.getClass().getName(), Integer.valueOf(en8Var.a.o())), z5);
        }
        boolean equals = en8Var2.a.equals(en8Var.a);
        i0c i0cVar = this.a;
        g0c g0cVar = this.o;
        j0c j0cVar = en8Var2.a;
        b57 b57Var = en8Var2.b;
        j0c j0cVar2 = en8Var.a;
        b57 b57Var2 = en8Var.b;
        if (j0cVar2.p() && j0cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (j0cVar2.p() != j0cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!j0cVar.m(j0cVar.g(b57Var.a, g0cVar).c, i0cVar, 0L).a.equals(j0cVar2.m(j0cVar2.g(b57Var2.a, g0cVar).c, i0cVar, 0L).a)) {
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
                    xpb.b();
                    return;
                }
            } else if (z && i2 == 0 && b57Var.d < b57Var2.d) {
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
            if (!en8Var.a.p()) {
                my6Var = en8Var.a.m(en8Var.a.g(en8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                my6Var = null;
            }
            this.o0 = uy6.M;
        } else {
            my6Var = null;
        }
        if (booleanValue || !en8Var2.j.equals(en8Var.j)) {
            sy6 a = this.o0.a();
            List list = en8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                kl7 kl7Var = (kl7) list.get(i12);
                int i13 = i4;
                while (true) {
                    il7[] il7VarArr = kl7Var.a;
                    if (i13 < il7VarArr.length) {
                        il7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new uy6(a);
        }
        uy6 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (en8Var2.l != en8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (en8Var2.e != en8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (en8Var2.g != en8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new c61(en8Var, i));
        }
        if (z) {
            g0c g0cVar2 = new g0c();
            if (!en8Var2.a.p()) {
                Object obj5 = en8Var2.b.a;
                en8Var2.a.g(obj5, g0cVar2);
                int i14 = g0cVar2.c;
                int b = en8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = en8Var2.a.m(i14, this.a, 0L).a;
                my6Var2 = this.a.b;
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
                my6Var2 = null;
                obj2 = null;
            }
            b57 b57Var3 = en8Var2.b;
            if (i2 == 0) {
                boolean c = b57Var3.c();
                b57 b57Var4 = en8Var2.b;
                if (c) {
                    j4 = g0cVar2.a(b57Var4.b, b57Var4.c);
                    Z0 = Z0(en8Var2);
                } else if (b57Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = g0cVar2.e;
                    j3 = g0cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (b57Var3.c()) {
                j4 = en8Var2.s;
                Z0 = Z0(en8Var2);
            } else {
                j2 = g0cVar2.e;
                j3 = en8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = nkc.i0(j4);
            long i02 = nkc.i0(Z0);
            b57 b57Var5 = en8Var2.b;
            tn8 tn8Var = new tn8(obj, i10, my6Var2, obj2, i11, i0, i02, b57Var5.b, b57Var5.c);
            i0c i0cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                en8 en8Var3 = this.p0;
                Object obj6 = en8Var3.b.a;
                en8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, i0cVar2, 0L).a;
                my6Var3 = i0cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                my6Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = nkc.i0(j);
            if (this.p0.b.c()) {
                j5 = nkc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            b57 b57Var6 = this.p0.b;
            this.m.c(11, new t84(i2, tn8Var, new tn8(obj3, l0, my6Var3, obj4, i15, i03, j5, b57Var6.b, b57Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new ph(my6Var, intValue, (byte) 8));
        }
        if (en8Var2.f != en8Var.f) {
            this.m.c(10, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
            if (en8Var.f != null) {
                this.m.c(10, new td6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        en8 en8Var4 = en8Var;
                        sn8 sn8Var = (sn8) obj8;
                        switch (b2) {
                            case 0:
                                sn8Var.f(en8Var4.g);
                                sn8Var.o(en8Var4.g);
                                return;
                            case 1:
                                sn8Var.H(en8Var4.e, en8Var4.l);
                                return;
                            case 2:
                                sn8Var.t(en8Var4.e);
                                return;
                            case 3:
                                sn8Var.p(en8Var4.m, en8Var4.l);
                                return;
                            case 4:
                                sn8Var.c(en8Var4.n);
                                return;
                            case 5:
                                sn8Var.P(en8Var4.m());
                                return;
                            case 6:
                                sn8Var.J(en8Var4.o);
                                return;
                            case 7:
                                sn8Var.E(en8Var4.f);
                                return;
                            case 8:
                                sn8Var.F(en8Var4.f);
                                return;
                            default:
                                sn8Var.z((lac) en8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        jac jacVar = en8Var2.i;
        jac jacVar2 = en8Var.i;
        if (jacVar != jacVar2) {
            uf3 uf3Var = this.i;
            uf3Var.getClass();
            uf3Var.c = (ay4) jacVar2.f;
            this.m.c(2, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new lw3(this.Q, (byte) 9));
        }
        if (i8 != 0) {
            this.m.c(3, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || en8Var2.m != en8Var.m) {
            this.m.c(5, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (en8Var2.n != en8Var.n) {
            this.m.c(6, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (en8Var2.m() != en8Var.m()) {
            this.m.c(7, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!en8Var2.o.equals(en8Var.o)) {
            this.m.c(12, new td6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    en8 en8Var4 = en8Var;
                    sn8 sn8Var = (sn8) obj8;
                    switch (b2) {
                        case 0:
                            sn8Var.f(en8Var4.g);
                            sn8Var.o(en8Var4.g);
                            return;
                        case 1:
                            sn8Var.H(en8Var4.e, en8Var4.l);
                            return;
                        case 2:
                            sn8Var.t(en8Var4.e);
                            return;
                        case 3:
                            sn8Var.p(en8Var4.m, en8Var4.l);
                            return;
                        case 4:
                            sn8Var.c(en8Var4.n);
                            return;
                        case 5:
                            sn8Var.P(en8Var4.m());
                            return;
                        case 6:
                            sn8Var.J(en8Var4.o);
                            return;
                        case 7:
                            sn8Var.E(en8Var4.f);
                            return;
                        case 8:
                            sn8Var.F(en8Var4.f);
                            return;
                        default:
                            sn8Var.z((lac) en8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (en8Var2.p != en8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((v84) it.next()).a.x1();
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
        vu5 vu5Var = this.A;
        bxc bxcVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    xpb.b();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                bxcVar.b(z);
                vu5Var.c(s());
                return;
            }
        }
        bxcVar.b(false);
        vu5Var.c(false);
    }

    @Override
    public final void y(sn8 sn8Var) {
        sn8Var.getClass();
        this.m.a(sn8Var);
    }

    @Override
    public final j0c y0() {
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
            String str = nkc.a;
            Locale locale = Locale.US;
            String j = j10.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                hod.g("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            xpb.d(j);
        }
    }

    @Override
    public final long z() {
        j0c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return nkc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
