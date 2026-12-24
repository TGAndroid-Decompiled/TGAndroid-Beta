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
public final class o94 implements qq8 {
    public final fw5 A;
    public final short B;
    public final xy4 C;
    public final za0 D;
    public final n94 E;
    public final a57 F;
    public final a57 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final z5a M;
    public w9a N;
    public tva O;
    public mq8 P;
    public x07 Q;
    public x07 R;
    public is4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public kya Z;
    public final x4c a;
    public z00 a0;
    public final bs6 b;
    public float b0;
    public final mq8 c;
    public float c0;
    public final cu2 d;
    public boolean d0;
    public final Context e;
    public d73 e0;
    public final o94 f;
    public final boolean f0;
    public final ei0[] g;
    public boolean g0;
    public final ei0[] h;
    public final int h0;
    public final eg3 i;
    public boolean i0;
    public final ktb j;
    public final ph3 j0;
    public final f94 k;
    public buc k0;
    public final y94 l;
    public final short l0;
    public final jf6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final v4c o;
    public x07 o0;
    public final ArrayList p;
    public aq8 p0;
    public final boolean q;
    public int q0;
    public final e77 r;
    public long r0;
    public final uc3 s;
    public wg2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final bd3 u;
    public final itb v;
    public final j94 w;
    public final k94 x;
    public final sl4 y;
    public final o2d z;

    static {
        q07.a("media3.exoplayer");
    }

    public o94(b94 b94Var) {
        Context context;
        itb itbVar;
        boolean z;
        Looper looper;
        ktb ktbVar;
        Looper looper2;
        int i;
        byte b;
        o94 o94Var;
        o94 o94Var2;
        boolean z2;
        n94 n94Var;
        o94 obj = new Object();
        obj.a = new x4c();
        obj.t0 = new ArrayList();
        obj.d = new cu2();
        try {
            rtd.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + spc.a + "]");
            context = b94Var.a;
            itbVar = b94Var.b;
            obj.e = context.getApplicationContext();
            b94Var.h.getClass();
            obj.s = new uc3(itbVar);
            obj.h0 = b94Var.j;
            obj.a0 = b94Var.k;
            obj.Y = b94Var.l;
            obj.d0 = false;
            obj.B = b94Var.u;
            j94 j94Var = new j94(obj);
            obj.w = j94Var;
            obj.x = new Object();
            ei0[] d = ((gf3) b94Var.c.get()).d(new Handler(b94Var.i), j94Var, j94Var, j94Var, j94Var);
            obj.g = d;
            if (d.length > 0) {
                z = true;
            } else {
                z = false;
            }
            uaf.p(z);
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
            eg3 eg3Var = (eg3) b94Var.e.get();
            obj.i = eg3Var;
            obj.r = (e77) b94Var.d.get();
            bd3 d2 = bd3.d(b94Var.g.b);
            obj.u = d2;
            obj.q = b94Var.m;
            obj.N = b94Var.n;
            obj.l0 = b94Var.p;
            obj.m0 = b94Var.q;
            obj.n0 = b94Var.r;
            obj.M = b94Var.o;
            looper = b94Var.i;
            obj.t = looper;
            obj.v = itbVar;
            obj.f = obj;
            obj.m = new jf6(new CopyOnWriteArraySet(), looper, looper.getThread(), itbVar, new xu3(obj, (byte) 17), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new tva();
            ei0[] ei0VarArr2 = obj.g;
            bs6 bs6Var = new bs6(new nl9[ei0VarArr2.length], new aa4[ei0VarArr2.length], dfc.b, null);
            obj.b = bs6Var;
            obj.o = new v4c();
            lq8 lq8Var = new lq8();
            lq8Var.a.e(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            eg3Var.getClass();
            lq8Var.a(29, true);
            mq8 b3 = lq8Var.b();
            obj.c = b3;
            lq8 lq8Var2 = new lq8();
            t41 t41Var = lq8Var2.a;
            t41Var.c(b3.a);
            t41Var.b(4);
            t41Var.b(10);
            obj.P = lq8Var2.b();
            obj.j = itbVar.a(looper, null);
            f94 f94Var = new f94(obj, (byte) 0);
            obj.k = f94Var;
            obj.p0 = aq8.k(bs6Var);
            obj.s.W(obj, looper);
            vq8 vq8Var = new vq8(b94Var.B);
            y94 y94Var = new y94(obj.e, obj.g, obj.h, eg3Var, bs6Var, (we3) b94Var.f.get(), d2, obj.H, obj.I, obj.s, obj.N, b94Var.s, b94Var.t, b94Var.C, looper, itbVar, f94Var, vq8Var, obj.x, b94Var.D);
            ktbVar = y94Var.h;
            obj.l = y94Var;
            looper2 = y94Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            x07 x07Var = x07.M;
            obj.Q = x07Var;
            obj.R = x07Var;
            obj.o0 = x07Var;
            obj.q0 = -1;
            obj.e0 = d73.d;
            obj.f0 = true;
            obj.y(obj.s);
            d2.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = b94Var.z;
                    ktb a = itbVar.a(y94Var.r, null);
                    i = i3;
                    b = 1;
                    fh fhVar = new fh(context2, z3, (Object) obj, vq8Var, (byte) 17);
                    o94Var = obj;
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
                o94Var = obj;
            }
            o94Var2 = o94Var;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            xy4 xy4Var = new xy4((Object) 0, looper2, looper, itbVar, new f94(o94Var, b));
            o94Var2.C = xy4Var;
            xy4Var.m(new nz3(o94Var2, (byte) 8));
            Context context3 = b94Var.a;
            Looper looper3 = b94Var.i;
            j94 j94Var2 = o94Var2.w;
            ?? obj2 = new Object();
            obj2.b = context3.getApplicationContext();
            obj2.d = itbVar.a(looper2, null);
            obj2.c = new a10(obj2, itbVar.a(looper3, null), j94Var2);
            o94Var2.y = obj2;
            obj2.F();
            if (b94Var.v != Integer.MAX_VALUE && b94Var.w != Integer.MAX_VALUE && b94Var.x != Integer.MAX_VALUE && b94Var.y != Integer.MAX_VALUE) {
                z2 = b;
            } else {
                z2 = false;
            }
            o2d o2dVar = new o2d(context, looper2, itbVar);
            o94Var2.z = o2dVar;
            if (o2dVar.a != z2) {
                o2dVar.a = z2;
                o2dVar.a(z2, o2dVar.b);
            }
            o94Var2.A = new fw5(context, looper2, itbVar);
            o94Var2.j0 = ph3.c;
            o94Var2.k0 = buc.d;
            o94Var2.Z = kya.c;
            if (i >= 34) {
                n94Var = new n94(o94Var2, context);
            } else {
                n94Var = null;
            }
            o94Var2.E = n94Var;
            o94Var2.F = new a57((byte) 25);
            o94Var2.G = new a57((byte) 25);
            obj = o94Var2;
            obj.D = new za0(obj, o94Var2.w, o94Var2.v, b94Var.v, b94Var.w, b94Var.x, b94Var.y);
            ktbVar.c(38, obj.M).b();
            z00 z00Var = obj.a0;
            ktbVar.getClass();
            jtb d3 = ktb.d();
            d3.a = ktbVar.a.obtainMessage(31, 0, 0, z00Var);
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
            obj = o94Var2;
            obj.d.e();
            throw th;
        }
    }

    public static long Z0(aq8 aq8Var) {
        x4c x4cVar = new x4c();
        v4c v4cVar = new v4c();
        aq8Var.a.g(aq8Var.b.a, v4cVar);
        long j = aq8Var.c;
        if (j == -9223372036854775807L) {
            return aq8Var.a.m(v4cVar.c, x4cVar, 0L).k;
        }
        return v4cVar.e + j;
    }

    public static aq8 c1(aq8 aq8Var, int i) {
        aq8 h = aq8Var.h(i);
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
        aq8 aq8Var = this.p0;
        return aq8Var.a.b(aq8Var.b.a);
    }

    @Override
    public final void A0(int i, p07 p07Var) {
        r0(lv5.u(p07Var), i, i + 1);
    }

    @Override
    public final buc B() {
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
    public final void D0(p07 p07Var) {
        N0(lv5.u(p07Var));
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
    public final z00 F() {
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
    public final bfc G0() {
        y1();
        return this.i.f;
    }

    @Override
    public final ph3 H() {
        y1();
        return this.j0;
    }

    @Override
    public final long H0() {
        y1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        aq8 aq8Var = this.p0;
        long j = 0;
        if (aq8Var.k.d != aq8Var.b.d) {
            return spc.i0(aq8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = aq8Var.q;
        if (this.p0.k.c()) {
            aq8 aq8Var2 = this.p0;
            aq8Var2.a.g(aq8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        aq8 aq8Var3 = this.p0;
        y4c y4cVar = aq8Var3.a;
        Object obj = aq8Var3.k.a;
        v4c v4cVar = this.o;
        y4cVar.g(obj, v4cVar);
        return spc.i0(j + v4cVar.e);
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
                y4c y0 = y0();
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
    public final void M(bfc bfcVar) {
        y1();
        eg3 eg3Var = this.i;
        eg3Var.getClass();
        bfc G0 = G0();
        if (!bfcVar.equals(eg3Var.f)) {
            eg3Var.m(bfcVar);
        }
        if (!G0.equals(bfcVar)) {
            this.m.e(19, new dx3(bfcVar, (byte) 11));
        }
    }

    @Override
    public final x07 M0() {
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
        uaf.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            aq8 h1 = h1(this.p0, i, min);
            w1(h1, 0, !h1.b.a.equals(this.p0.b.a), 4, W0(h1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        y4c y0 = y0();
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
        uaf.f(z);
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
        float h = spc.h(f, 0.0f, 1.0f);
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
        this.m.e(22, new e94(h, (byte) 0));
    }

    public final aq8 R0(aq8 aq8Var, int i, List list) {
        y4c y4cVar = aq8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                r77 r77Var = new r77((bi0) list.get(i2), this.q);
                arrayList.add(r77Var);
                arrayList2.add(i2 + i, new l94(r77Var.b, r77Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                er8 er8Var = new er8(arrayList2, this.O);
                aq8 d1 = d1(aq8Var, er8Var, Y0(y4cVar, er8Var, X0(aq8Var), V0(aq8Var)));
                tva tvaVar = this.O;
                ktb ktbVar = this.l.h;
                t94 t94Var = new t94(arrayList, tvaVar, -1, -9223372036854775807L);
                ktbVar.getClass();
                jtb d = ktb.d();
                d.a = ktbVar.a.obtainMessage(18, i, 0, t94Var);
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

    public final x07 S0() {
        boolean z;
        y4c y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        p07 p07Var = y0.m(l0(), this.a, 0L).b;
        v07 a = this.o0.a();
        x07 x07Var = p07Var.d;
        if (x07Var != null) {
            lv5 lv5Var = x07Var.L;
            byte[] bArr = x07Var.k;
            CharSequence charSequence = x07Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = x07Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = x07Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = x07Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = x07Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = x07Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = x07Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = x07Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                uaf.f(z);
                a.h = l;
            }
            td9 td9Var = x07Var.i;
            if (td9Var != null) {
                a.i = td9Var;
            }
            td9 td9Var2 = x07Var.j;
            if (td9Var2 != null) {
                a.j = td9Var2;
            }
            Uri uri = x07Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, x07Var.m);
                a.l = x07Var.l;
            }
            Integer num = x07Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = x07Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = x07Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = x07Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = x07Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = x07Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = x07Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = x07Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = x07Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = x07Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = x07Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = x07Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = x07Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = x07Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = x07Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = x07Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = x07Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = x07Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = x07Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = x07Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = x07Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = x07Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = x07Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!lv5Var.isEmpty()) {
                a.K = lv5.q(lv5Var);
            }
        }
        return new x07(a);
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
            arrayList.add(this.r.d((p07) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final a94 U() {
        y1();
        return this.p0.f;
    }

    public final zq8 U0(yq8 yq8Var) {
        int X0 = X0(this.p0);
        y4c y4cVar = this.p0.a;
        if (X0 == -1) {
            X0 = 0;
        }
        y94 y94Var = this.l;
        return new zq8(y94Var, yq8Var, y4cVar, X0, y94Var.r);
    }

    @Override
    public final void V(boolean z) {
        y1();
        v1(1, z);
    }

    public final long V0(aq8 aq8Var) {
        f77 f77Var = aq8Var.b;
        long j = aq8Var.c;
        y4c y4cVar = aq8Var.a;
        if (f77Var.c()) {
            Object obj = aq8Var.b.a;
            v4c v4cVar = this.o;
            y4cVar.g(obj, v4cVar);
            if (j == -9223372036854775807L) {
                return spc.i0(y4cVar.m(X0(aq8Var), this.a, 0L).k);
            }
            return spc.i0(j) + spc.i0(v4cVar.e);
        }
        return spc.i0(W0(aq8Var));
    }

    @Override
    public final void W(int i) {
        j1(i, -9223372036854775807L, false);
    }

    public final long W0(aq8 aq8Var) {
        long j;
        if (aq8Var.a.p()) {
            return spc.T(this.r0);
        }
        if (aq8Var.p) {
            j = aq8Var.l();
        } else {
            j = aq8Var.s;
        }
        if (aq8Var.b.c()) {
            return j;
        }
        y4c y4cVar = aq8Var.a;
        Object obj = aq8Var.b.a;
        v4c v4cVar = this.o;
        y4cVar.g(obj, v4cVar);
        return j + v4cVar.e;
    }

    @Override
    public final long X() {
        y1();
        return this.m0;
    }

    public final int X0(aq8 aq8Var) {
        if (aq8Var.a.p()) {
            return this.q0;
        }
        return aq8Var.a.g(aq8Var.b.a, this.o).c;
    }

    @Override
    public final long Y() {
        y1();
        return V0(this.p0);
    }

    public final Pair Y0(y4c y4cVar, er8 er8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!y4cVar.p() && !er8Var.p()) {
            Pair i3 = y4cVar.i(this.a, this.o, i, spc.T(j));
            Object obj = i3.first;
            if (er8Var.b(obj) != -1) {
                return i3;
            }
            int T = y94.T(this.a, this.o, this.H, this.I, obj, y4cVar, er8Var);
            if (T != -1) {
                x4c x4cVar = this.a;
                er8Var.m(T, x4cVar, 0L);
                return e1(er8Var, T, spc.i0(x4cVar.k));
            }
            return e1(er8Var, -1, -9223372036854775807L);
        }
        if (y4cVar.p() || !er8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return e1(er8Var, i2, j2);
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
        aq8 aq8Var = this.p0;
        if (aq8Var.e != 1) {
            return;
        }
        aq8 f = aq8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        aq8 c1 = c1(f, i);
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
        y4c y0 = y0();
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
    public final void b(bq8 bq8Var) {
        y1();
        if (this.p0.o.equals(bq8Var)) {
            return;
        }
        aq8 g = this.p0.g(bq8Var);
        this.J++;
        this.l.h.c(4, bq8Var).b();
        w1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        y1();
        if (m()) {
            aq8 aq8Var = this.p0;
            if (aq8Var.k.equals(aq8Var.b)) {
                return spc.i0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int k;
        y4c y0 = y0();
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
    public final void c() {
        V(false);
    }

    @Override
    public final boolean c0() {
        y4c y0 = y0();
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
        y4c y0 = y0();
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

    public final aq8 d1(aq8 aq8Var, y4c y4cVar, Pair pair) {
        boolean z;
        f77 f77Var;
        tec tecVar;
        bs6 bs6Var;
        List list;
        int i;
        long j;
        if (!y4cVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        uaf.f(z);
        y4c y4cVar2 = aq8Var.a;
        long V0 = V0(aq8Var);
        aq8 j2 = aq8Var.j(y4cVar);
        if (y4cVar.p()) {
            f77 f77Var2 = aq8.u;
            long T = spc.T(this.r0);
            tec tecVar2 = tec.d;
            bs6 bs6Var2 = this.b;
            jv5 jv5Var = lv5.b;
            aq8 c = j2.d(f77Var2, T, T, T, 0L, tecVar2, bs6Var2, gk9.e).c(f77Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = spc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            f77Var = new f77(pair.first);
        } else {
            f77Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long T2 = spc.T(V0);
        if (!y4cVar2.p()) {
            T2 -= y4cVar2.g(obj, this.o).e;
            if (equals && T2 - longValue == 1 && T2 == y4cVar2.g(obj, this.o).d) {
                T2--;
            }
        }
        if (equals && longValue >= T2) {
            if (i == 0) {
                int b = y4cVar.b(j2.k.a);
                if (b != -1 && y4cVar.f(b, this.o, false).c == y4cVar.g(f77Var.a, this.o).c) {
                    return j2;
                }
                y4cVar.g(f77Var.a, this.o);
                boolean c2 = f77Var.c();
                v4c v4cVar = this.o;
                if (c2) {
                    j = v4cVar.a(f77Var.b, f77Var.c);
                } else {
                    j = v4cVar.d;
                }
                f77 f77Var3 = f77Var;
                aq8 c3 = j2.d(f77Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(f77Var3);
                c3.q = j;
                return c3;
            }
            f77 f77Var4 = f77Var;
            uaf.p(!f77Var4.c());
            long max = Math.max(0L, j2.r - (longValue - T2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            aq8 d = j2.d(f77Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        f77 f77Var5 = f77Var;
        uaf.p(!f77Var5.c());
        if (!equals) {
            tecVar = tec.d;
            bs6Var = this.b;
            jv5 jv5Var2 = lv5.b;
            list = gk9.e;
        } else {
            tecVar = j2.h;
            bs6Var = j2.i;
            list = j2.j;
        }
        aq8 c4 = j2.d(f77Var5, longValue, longValue, longValue, 0L, tecVar, bs6Var, list).c(f77Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final void e(float f) {
        b(new bq8(f, f().b));
    }

    @Override
    public final void e0(int i) {
        y1();
    }

    public final Pair e1(y4c y4cVar, int i, long j) {
        if (y4cVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= y4cVar.o()) {
            i = y4cVar.a(this.I);
            j = spc.i0(y4cVar.m(i, this.a, 0L).k);
        }
        return y4cVar.i(this.a, this.o, i, spc.T(j));
    }

    @Override
    public final bq8 f() {
        y1();
        return this.p0.o;
    }

    @Override
    public final dfc f0() {
        y1();
        return (dfc) this.p0.i.e;
    }

    public final void f1(int i, int i2) {
        kya kyaVar = this.Z;
        if (i == kyaVar.a && i2 == kyaVar.b) {
            return;
        }
        this.Z = new kya(i, i2);
        wg2 wg2Var = this.s0;
        if (wg2Var != null) {
            wg2Var.execute(new au(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new tm0(i, i2, (byte) 1));
        m1(2, 14, new kya(i, i2));
    }

    @Override
    public final boolean g() {
        y1();
        return this.p0.g;
    }

    @Override
    public final x07 g0() {
        y1();
        return this.R;
    }

    public final void g1() {
        boolean z;
        boolean z2;
        rtd.e("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + spc.a + "] [" + q07.b() + "]");
        y1();
        this.y.F();
        this.z.b(false);
        this.A.a(false);
        n94 n94Var = this.E;
        if (n94Var != null && Build.VERSION.SDK_INT >= 34) {
            n94Var.a();
        }
        za0 za0Var = this.D;
        ((ktb) za0Var.f).f();
        ((o94) za0Var.a).p0((j40) za0Var.b);
        y94 y94Var = this.l;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            y94Var.a0 = true;
            cu2 cu2Var = new cu2(y94Var.F);
            y94Var.h.c(7, cu2Var).b();
            z = cu2Var.c(y94Var.K);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new xu3((byte) 16));
        }
        this.m.d();
        this.j.f();
        bd3 bd3Var = this.u;
        uc3 uc3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) bd3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            sf0 sf0Var = (sf0) it.next();
            if (sf0Var.b == uc3Var) {
                sf0Var.c = true;
                copyOnWriteArrayList.remove(sf0Var);
            }
        }
        aq8 aq8Var = this.p0;
        if (aq8Var.p) {
            aq8Var = aq8Var.a();
            this.p0 = aq8Var;
        }
        aq8 c1 = c1(aq8Var, 1);
        this.p0 = c1;
        aq8 c = c1.c(c1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        uc3 uc3Var2 = this.s;
        ktb ktbVar = uc3Var2.n;
        ktbVar.getClass();
        ktbVar.e(new pe2(uc3Var2, (byte) 26));
        i1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = d73.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            aq8 aq8Var2 = this.p0;
            if (aq8Var2.a.b(aq8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            aq8 aq8Var3 = this.p0;
            uaf.o(String.format(locale, "periodUid %s not found in timeline %s with size %d", aq8Var3.b.a, aq8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final long getDuration() {
        y1();
        if (m()) {
            aq8 aq8Var = this.p0;
            f77 f77Var = aq8Var.b;
            y4c y4cVar = aq8Var.a;
            Object obj = f77Var.a;
            v4c v4cVar = this.o;
            y4cVar.g(obj, v4cVar);
            return spc.i0(v4cVar.a(f77Var.b, f77Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        y1();
        return this.p0.e;
    }

    @Override
    public final d73 h0() {
        y1();
        return this.e0;
    }

    public final aq8 h1(aq8 aq8Var, int i, int i2) {
        ArrayList arrayList;
        int X0 = X0(aq8Var);
        long V0 = V0(aq8Var);
        y4c y4cVar = aq8Var.a;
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
        tva tvaVar = this.O;
        int i4 = i2 - i;
        int[] iArr = tvaVar.b;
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
        this.O = new tva(iArr2, new Random(tvaVar.a.nextLong()));
        er8 er8Var = new er8(arrayList, this.O);
        aq8 d1 = d1(aq8Var, er8Var, Y0(y4cVar, er8Var, X0, V0));
        int i9 = d1.e;
        if (i9 != 1 && i9 != 4 && X0 >= i && X0 < i2) {
            if (y94.T(this.a, this.o, this.H, this.I, aq8Var.b.a, y4cVar, er8Var) == -1) {
                d1 = c1(d1, 4);
            }
        }
        tva tvaVar2 = this.O;
        ktb ktbVar = this.l.h;
        ktbVar.getClass();
        jtb d = ktb.d();
        d.a = ktbVar.a.obtainMessage(20, i, i2, tvaVar2);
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
    public final void i0(z00 z00Var, boolean z) {
        y1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, z00Var);
        jf6 jf6Var = this.m;
        if (!equals) {
            this.a0 = z00Var;
            m1(1, 3, z00Var);
            jf6Var.c(20, new dx3(z00Var, (byte) 10));
        }
        z00 z00Var2 = this.a0;
        ktb ktbVar = this.l.h;
        ktbVar.getClass();
        jtb d = ktb.d();
        d.a = ktbVar.a.obtainMessage(31, z ? 1 : 0, 0, z00Var2);
        d.b();
        jf6Var.b();
    }

    public final void i1() {
        TextureView textureView = this.X;
        j94 j94Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != j94Var) {
                rtd.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(j94Var);
            this.V = null;
        }
    }

    @Override
    public final void j() {
        V(true);
    }

    @Override
    public final void j0(x07 x07Var) {
        y1();
        x07Var.getClass();
        if (x07Var.equals(this.R)) {
            return;
        }
        this.R = x07Var;
        this.m.e(15, new f94(this, (byte) 3));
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
            uaf.f(z2);
            y4c y4cVar = this.p0.a;
            if (!y4cVar.p() && i >= y4cVar.o()) {
                return;
            }
            uc3 uc3Var = this.s;
            if (!uc3Var.r) {
                ok Q = uc3Var.Q();
                uc3Var.r = true;
                uc3Var.V(Q, -1, new uv2(Q, (byte) 16));
            }
            this.J++;
            if (m()) {
                rtd.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                v94 v94Var = new v94(this.p0);
                v94Var.a(1);
                o94 o94Var = this.k.b;
                o94Var.j.e(new z24(o94Var, v94Var, (byte) 7));
                return;
            }
            aq8 aq8Var = this.p0;
            int i2 = aq8Var.e;
            if (i2 == 3 || (i2 == 4 && !y4cVar.p())) {
                aq8Var = this.p0.h(2);
            }
            int l0 = l0();
            aq8 d1 = d1(aq8Var, y4cVar, e1(y4cVar, i, j));
            this.l.h.c(3, new x94(y4cVar, i, spc.T(j))).b();
            w1(d1, 0, true, 1, W0(d1), l0, z);
        }
    }

    @Override
    public final long k() {
        y1();
        return spc.i0(W0(this.p0));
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
        y4c y0 = y0();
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
                zq8 U0 = U0(ei0Var);
                uaf.p(!U0.f);
                U0.c = i2;
                uaf.p(!U0.f);
                U0.d = obj;
                U0.b();
            }
        }
        for (ei0 ei0Var2 : this.h) {
            if (ei0Var2 != null && (i == -1 || ei0Var2.b == i)) {
                zq8 U02 = U0(ei0Var2);
                uaf.p(!U02.f);
                U02.c = i2;
                uaf.p(!U02.f);
                U02.d = obj;
                U02.b();
            }
        }
    }

    @Override
    public final long n() {
        y4c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        x4c x4cVar = this.a;
        if (y0.m(l0, x4cVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (spc.E(x4cVar.f) - x4cVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        y1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            te teVar = new te(i, (byte) 4);
            jf6 jf6Var = this.m;
            jf6Var.c(8, teVar);
            u1();
            jf6Var.b();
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
        return spc.i0(this.p0.r);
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
            r77 r77Var = new r77((bi0) list.get(i3), this.q);
            arrayList2.add(r77Var);
            arrayList.add(i3, new l94(r77Var.b, r77Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        er8 er8Var = new er8(arrayList, this.O);
        boolean p = er8Var.p();
        int i4 = er8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = er8Var.a(this.I);
        } else if (i == -1) {
            i2 = X0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        aq8 d1 = d1(this.p0, er8Var, e1(er8Var, i2, j2));
        int i5 = d1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!er8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        aq8 c1 = c1(d1, i5);
        this.l.h.c(17, new t94(arrayList2, this.O, i2, spc.T(j2))).b();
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
    public final void p0(oq8 oq8Var) {
        boolean z;
        y1();
        oq8Var.getClass();
        jf6 jf6Var = this.m;
        if (jf6Var.i) {
            if (Thread.currentThread() == jf6Var.a) {
                z = true;
            } else {
                z = false;
            }
            uaf.p(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = jf6Var.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            if6 if6Var = (if6) it.next();
            if (if6Var.a.equals(oq8Var)) {
                hf6 hf6Var = jf6Var.c;
                if6Var.d = true;
                if (hf6Var != null && if6Var.c) {
                    if6Var.c = false;
                    hf6Var.c(if6Var.a, if6Var.b.f());
                }
                copyOnWriteArraySet.remove(if6Var);
            }
        }
    }

    public final void p1(w9a w9aVar) {
        y1();
        if (w9aVar == null) {
            w9aVar = w9a.f;
        }
        if (!this.N.equals(w9aVar)) {
            this.N = w9aVar;
            this.l.h.c(5, w9aVar).b();
        }
    }

    @Override
    public final mq8 q() {
        y1();
        return this.P;
    }

    @Override
    public final void q0(p07 p07Var) {
        N0(lv5.u(p07Var));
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
        y94 y94Var = this.l;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            cu2 cu2Var = new cu2(y94Var.F);
            y94Var.h.c(30, new Pair(surface, cu2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = cu2Var.c(j);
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
            t1(new a94(2, new RuntimeException("Detaching surface timed out."), 1003));
        }
    }

    @Override
    public final void r(p07 p07Var, long j) {
        T(lv5.u(p07Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        n5c n5cVar;
        y1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((l94) arrayList.get(i3)).b.k.a((p07) list.get(i3 - i))) {
                }
            }
            this.J++;
            ktb ktbVar = this.l.h;
            ktbVar.getClass();
            jtb d = ktb.d();
            d.a = ktbVar.a.obtainMessage(27, i, min, list);
            d.b();
            for (int i4 = i; i4 < min; i4++) {
                l94 l94Var = (l94) arrayList.get(i4);
                y4c y4cVar = l94Var.c;
                p07 p07Var = (p07) list.get(i4 - i);
                if (y4cVar instanceof n5c) {
                    n5cVar = new n5c(((n5c) y4cVar).e, p07Var);
                } else {
                    n5cVar = new n5c(y4cVar, p07Var);
                }
                l94Var.c = n5cVar;
            }
            w1(this.p0.j(new er8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        aq8 h1 = h1(R0(this.p0, min, T0), i, min);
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
            rtd.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        jv5 jv5Var = lv5.b;
        this.e0 = new d73(this.p0.s, gk9.e);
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
        uaf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            y4c y0 = y0();
            this.J++;
            spc.S(i, min, min2, arrayList);
            tva tvaVar = this.O;
            tvaVar.getClass();
            this.O = tvaVar;
            er8 er8Var = new er8(arrayList, this.O);
            aq8 aq8Var = this.p0;
            aq8 d1 = d1(aq8Var, er8Var, Y0(y0, er8Var, X0(aq8Var), V0(this.p0)));
            tva tvaVar2 = this.O;
            y94 y94Var = this.l;
            y94Var.getClass();
            y94Var.h.c(19, new u94(i, min, min2, tvaVar2)).b();
            w1(d1, 0, false, 5, -9223372036854775807L, -1, false);
        }
    }

    public final void t1(a94 a94Var) {
        aq8 aq8Var = this.p0;
        aq8 c = aq8Var.c(aq8Var.b);
        c.q = c.s;
        c.r = 0L;
        aq8 c1 = c1(c, 1);
        if (a94Var != null) {
            c1 = c1.f(a94Var);
        }
        this.J++;
        this.l.h.a(6).b();
        w1(c1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final p07 u() {
        y4c y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        y4c y0 = y0();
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
        mq8 mq8Var = this.P;
        String str = spc.a;
        o94 o94Var = this.f;
        boolean m = o94Var.m();
        boolean c0 = o94Var.c0();
        boolean b1 = o94Var.b1();
        boolean a1 = o94Var.a1();
        boolean P0 = o94Var.P0();
        boolean u0 = o94Var.u0();
        boolean p = o94Var.y0().p();
        lq8 lq8Var = new lq8();
        lq8Var.a.c(this.c.a);
        boolean z7 = !m;
        lq8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        lq8Var.a(5, z);
        if (b1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        lq8Var.a(6, z2);
        if (!p && ((b1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        lq8Var.a(7, z3);
        if (a1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        lq8Var.a(8, z4);
        if (!p && ((a1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        lq8Var.a(9, z5);
        lq8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        lq8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        lq8Var.a(12, z8);
        mq8 b = lq8Var.b();
        this.P = b;
        if (!b.equals(mq8Var)) {
            this.m.c(13, new f94(this, (byte) 2));
        }
    }

    @Override
    public final void v(boolean z) {
        y1();
        if (this.I != z) {
            this.I = z;
            this.l.h.b(12, z ? 1 : 0, 0).b();
            g94 g94Var = new g94((byte) 0, z);
            jf6 jf6Var = this.m;
            jf6Var.c(9, g94Var);
            u1();
            jf6Var.b();
        }
    }

    @Override
    public final int v0() {
        y1();
        return this.p0.n;
    }

    public final void v1(int i, boolean z) {
        int i2;
        aq8 aq8Var = this.p0;
        int i3 = aq8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (aq8Var.l == z && i3 == i2 && aq8Var.m == i) {
            return;
        }
        this.J++;
        if (aq8Var.p) {
            aq8Var = aq8Var.a();
        }
        aq8 e = aq8Var.e(i, i2, z);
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
        String str = spc.a;
        long d = k7f.d(b0, 100L);
        if (d != Long.MAX_VALUE && d != Long.MIN_VALUE) {
            j = d / duration;
        } else {
            j = b0 / (duration / 100);
        }
        return spc.i(o4f.d(j), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(final aq8 aq8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        p07 p07Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        p07 p07Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long Z0;
        Object obj3;
        p07 p07Var3;
        Object obj4;
        long j5;
        boolean z5;
        aq8 aq8Var2 = this.p0;
        this.p0 = aq8Var;
        if (!aq8Var.a.p()) {
            if (aq8Var.a.b(aq8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            uaf.o(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", aq8Var.b.a, aq8Var.a.getClass().getName(), Integer.valueOf(aq8Var.a.o())), z5);
        }
        boolean equals = aq8Var2.a.equals(aq8Var.a);
        x4c x4cVar = this.a;
        v4c v4cVar = this.o;
        y4c y4cVar = aq8Var2.a;
        f77 f77Var = aq8Var2.b;
        y4c y4cVar2 = aq8Var.a;
        f77 f77Var2 = aq8Var.b;
        if (y4cVar2.p() && y4cVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (y4cVar2.p() != y4cVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!y4cVar.m(y4cVar.g(f77Var.a, v4cVar).c, x4cVar, 0L).a.equals(y4cVar2.m(y4cVar2.g(f77Var2.a, v4cVar).c, x4cVar, 0L).a)) {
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
                    cub.a();
                    return;
                }
            } else if (z && i2 == 0 && f77Var.d < f77Var2.d) {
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
            if (!aq8Var.a.p()) {
                p07Var = aq8Var.a.m(aq8Var.a.g(aq8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                p07Var = null;
            }
            this.o0 = x07.M;
        } else {
            p07Var = null;
        }
        if (booleanValue || !aq8Var2.j.equals(aq8Var.j)) {
            v07 a = this.o0.a();
            List list = aq8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                pn7 pn7Var = (pn7) list.get(i12);
                int i13 = i4;
                while (true) {
                    nn7[] nn7VarArr = pn7Var.a;
                    if (i13 < nn7VarArr.length) {
                        nn7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new x07(a);
        }
        x07 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (aq8Var2.l != aq8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (aq8Var2.e != aq8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            x1();
        }
        if (aq8Var2.g != aq8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new z51(aq8Var, i));
        }
        if (z) {
            v4c v4cVar2 = new v4c();
            if (!aq8Var2.a.p()) {
                Object obj5 = aq8Var2.b.a;
                aq8Var2.a.g(obj5, v4cVar2);
                int i14 = v4cVar2.c;
                int b = aq8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = aq8Var2.a.m(i14, this.a, 0L).a;
                p07Var2 = this.a.b;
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
                p07Var2 = null;
                obj2 = null;
            }
            f77 f77Var3 = aq8Var2.b;
            if (i2 == 0) {
                boolean c = f77Var3.c();
                f77 f77Var4 = aq8Var2.b;
                if (c) {
                    j4 = v4cVar2.a(f77Var4.b, f77Var4.c);
                    Z0 = Z0(aq8Var2);
                } else if (f77Var4.e != -1) {
                    j4 = Z0(this.p0);
                    Z0 = j4;
                } else {
                    j2 = v4cVar2.e;
                    j3 = v4cVar2.d;
                    j4 = j2 + j3;
                    Z0 = j4;
                }
            } else if (f77Var3.c()) {
                j4 = aq8Var2.s;
                Z0 = Z0(aq8Var2);
            } else {
                j2 = v4cVar2.e;
                j3 = aq8Var2.s;
                j4 = j2 + j3;
                Z0 = j4;
            }
            long i0 = spc.i0(j4);
            long i02 = spc.i0(Z0);
            f77 f77Var5 = aq8Var2.b;
            pq8 pq8Var = new pq8(obj, i10, p07Var2, obj2, i11, i0, i02, f77Var5.b, f77Var5.c);
            x4c x4cVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                aq8 aq8Var3 = this.p0;
                Object obj6 = aq8Var3.b.a;
                aq8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, x4cVar2, 0L).a;
                p07Var3 = x4cVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                p07Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long i03 = spc.i0(j);
            if (this.p0.b.c()) {
                j5 = spc.i0(Z0(this.p0));
            } else {
                j5 = i03;
            }
            f77 f77Var6 = this.p0.b;
            this.m.c(11, new h94(i2, pq8Var, new pq8(obj3, l0, p07Var3, obj4, i15, i03, j5, f77Var6.b, f77Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new qh(p07Var, intValue, (byte) 7));
        }
        if (aq8Var2.f != aq8Var.f) {
            this.m.c(10, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
            if (aq8Var.f != null) {
                this.m.c(10, new gf6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        aq8 aq8Var4 = aq8Var;
                        oq8 oq8Var = (oq8) obj8;
                        switch (b2) {
                            case 0:
                                oq8Var.e(aq8Var4.g);
                                oq8Var.o(aq8Var4.g);
                                return;
                            case 1:
                                oq8Var.H(aq8Var4.e, aq8Var4.l);
                                return;
                            case 2:
                                oq8Var.t(aq8Var4.e);
                                return;
                            case 3:
                                oq8Var.p(aq8Var4.m, aq8Var4.l);
                                return;
                            case 4:
                                oq8Var.c(aq8Var4.n);
                                return;
                            case 5:
                                oq8Var.P(aq8Var4.m());
                                return;
                            case 6:
                                oq8Var.J(aq8Var4.o);
                                return;
                            case 7:
                                oq8Var.E(aq8Var4.f);
                                return;
                            case 8:
                                oq8Var.F(aq8Var4.f);
                                return;
                            default:
                                oq8Var.z((dfc) aq8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        bs6 bs6Var = aq8Var2.i;
        bs6 bs6Var2 = aq8Var.i;
        if (bs6Var != bs6Var2) {
            eg3 eg3Var = this.i;
            eg3Var.getClass();
            eg3Var.c = (xy4) bs6Var2.f;
            this.m.c(2, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new dx3(this.Q, (byte) 9));
        }
        if (i8 != 0) {
            this.m.c(3, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || aq8Var2.m != aq8Var.m) {
            this.m.c(5, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (aq8Var2.n != aq8Var.n) {
            this.m.c(6, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (aq8Var2.m() != aq8Var.m()) {
            this.m.c(7, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!aq8Var2.o.equals(aq8Var.o)) {
            this.m.c(12, new gf6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    aq8 aq8Var4 = aq8Var;
                    oq8 oq8Var = (oq8) obj8;
                    switch (b2) {
                        case 0:
                            oq8Var.e(aq8Var4.g);
                            oq8Var.o(aq8Var4.g);
                            return;
                        case 1:
                            oq8Var.H(aq8Var4.e, aq8Var4.l);
                            return;
                        case 2:
                            oq8Var.t(aq8Var4.e);
                            return;
                        case 3:
                            oq8Var.p(aq8Var4.m, aq8Var4.l);
                            return;
                        case 4:
                            oq8Var.c(aq8Var4.n);
                            return;
                        case 5:
                            oq8Var.P(aq8Var4.m());
                            return;
                        case 6:
                            oq8Var.J(aq8Var4.o);
                            return;
                        case 7:
                            oq8Var.E(aq8Var4.f);
                            return;
                        case 8:
                            oq8Var.F(aq8Var4.f);
                            return;
                        default:
                            oq8Var.z((dfc) aq8Var4.i.e);
                            return;
                    }
                }
            });
        }
        u1();
        this.m.b();
        if (aq8Var2.p != aq8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((j94) it.next()).a.x1();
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
        fw5 fw5Var = this.A;
        o2d o2dVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    cub.a();
                    return;
                }
            } else {
                y1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                o2dVar.b(z);
                fw5Var.a(s());
                return;
            }
        }
        o2dVar.b(false);
        fw5Var.a(false);
    }

    @Override
    public final void y(oq8 oq8Var) {
        oq8Var.getClass();
        this.m.a(oq8Var);
    }

    @Override
    public final y4c y0() {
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
            String str = spc.a;
            Locale locale = Locale.US;
            String k = o40.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                rtd.g("ExoPlayerImpl", k, illegalStateException);
                this.g0 = true;
                return;
            }
            cub.b(k);
        }
    }

    @Override
    public final long z() {
        y4c y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return spc.i0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        y1();
        return false;
    }
}
