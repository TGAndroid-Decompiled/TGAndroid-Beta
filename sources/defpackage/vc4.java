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
public final class vc4 implements rv8 {
    public final q06 A;
    public final short B;
    public final u25 C;
    public final kb0 D;
    public final uc4 E;
    public final o97 F;
    public final o97 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final vba M;
    public tfa N;
    public w1b O;
    public nv8 P;
    public o57 Q;
    public o57 R;
    public ew4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public h4b Z;
    public final tac a;
    public e10 a0;
    public final sw6 b;
    public float b0;
    public final nv8 c;
    public float c0;
    public final kv2 d;
    public boolean d0;
    public final Context e;
    public l83 e0;
    public final vc4 f;
    public final boolean f0;
    public final qi0[] g;
    public boolean g0;
    public final qi0[] h;
    public final int h0;
    public final fi3 i;
    public boolean i0;
    public final fzb j;
    public final gk3 j0;
    public final lc4 k;
    public b1d k0;
    public final fd4 l;
    public final short l0;
    public final bk6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final rac o;
    public o57 o0;
    public final ArrayList p;
    public av8 p0;
    public final boolean q;
    public int q0;
    public final rb7 r;
    public long r0;
    public final je3 s;
    public zh2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final ve3 u;
    public final dzb v;
    public final pc4 w;
    public final qc4 x;
    public final pp4 y;
    public final q9d z;

    static {
        h57.a("media3.exoplayer");
    }

    public vc4(ec4 ec4Var) {
        boolean z;
        int i;
        vc4 vc4Var;
        boolean z2;
        uc4 uc4Var;
        vc4 obj = new Object();
        obj.a = new tac();
        obj.t0 = new ArrayList();
        obj.d = new kv2();
        try {
            v0e.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "]");
            Context context = ec4Var.a;
            obj.e = context.getApplicationContext();
            p51 p51Var = ec4Var.h;
            dzb dzbVar = ec4Var.b;
            p51Var.getClass();
            obj.s = new je3(dzbVar);
            obj.h0 = ec4Var.j;
            obj.a0 = ec4Var.k;
            obj.Y = ec4Var.l;
            obj.d0 = false;
            obj.B = ec4Var.u;
            pc4 pc4Var = new pc4(obj);
            obj.w = pc4Var;
            obj.x = new Object();
            Handler handler = new Handler(ec4Var.i);
            qq9 qq9Var = (qq9) ec4Var.c.get();
            qi0[] b = qq9Var.b(handler, pc4Var, pc4Var, pc4Var, pc4Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            obj.h = new qi0[b.length];
            int i2 = 0;
            while (true) {
                qi0[] qi0VarArr = obj.h;
                if (i2 >= qi0VarArr.length) {
                    break;
                }
                qq9Var.a(obj.g[i2]);
                qi0VarArr[i2] = null;
                i2++;
            }
            fi3 fi3Var = (fi3) ec4Var.e.get();
            obj.i = fi3Var;
            obj.r = (rb7) ec4Var.d.get();
            ve3 d = ve3.d(ec4Var.g.b);
            obj.u = d;
            obj.q = ec4Var.m;
            obj.N = ec4Var.n;
            obj.l0 = ec4Var.p;
            obj.m0 = ec4Var.q;
            obj.n0 = ec4Var.r;
            obj.M = ec4Var.o;
            Looper looper = ec4Var.i;
            obj.t = looper;
            dzb dzbVar2 = ec4Var.b;
            obj.v = dzbVar2;
            obj.f = obj;
            obj.m = new bk6(new CopyOnWriteArraySet(), looper, looper.getThread(), dzbVar2, new au3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new w1b();
            qi0[] qi0VarArr2 = obj.g;
            sw6 sw6Var = new sw6(new oq9[qi0VarArr2.length], new id4[qi0VarArr2.length], ykc.b, null);
            obj.b = sw6Var;
            obj.o = new rac();
            mv8 mv8Var = new mv8();
            mv8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            fi3Var.getClass();
            mv8Var.a(29, true);
            nv8 b2 = mv8Var.b();
            obj.c = b2;
            mv8 mv8Var2 = new mv8();
            n51 n51Var = mv8Var2.a;
            n51Var.c(b2.a);
            n51Var.b(4);
            n51Var.b(10);
            obj.P = mv8Var2.b();
            obj.j = dzbVar2.a(looper, null);
            lc4 lc4Var = new lc4(obj, (byte) 0);
            obj.k = lc4Var;
            obj.p0 = av8.k(sw6Var);
            obj.s.W(obj, looper);
            wv8 wv8Var = new wv8(ec4Var.B);
            fd4 fd4Var = new fd4(obj.e, obj.g, obj.h, fi3Var, sw6Var, (ug3) ec4Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, ec4Var.s, ec4Var.t, ec4Var.C, looper, dzbVar2, lc4Var, wv8Var, obj.x, ec4Var.D);
            fzb fzbVar = fd4Var.h;
            obj.l = fd4Var;
            Looper looper2 = fd4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            o57 o57Var = o57.M;
            obj.Q = o57Var;
            obj.R = o57Var;
            obj.o0 = o57Var;
            obj.q0 = -1;
            obj.e0 = l83.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = ec4Var.z;
                    fzb a = dzbVar2.a(fd4Var.r, null);
                    i = 31;
                    gh ghVar = new gh(context2, z3, (Object) obj, wv8Var, (byte) 17);
                    vc4Var = obj;
                    a.f(ghVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                vc4Var = obj;
            }
            vc4 vc4Var2 = vc4Var;
            try {
                u25 u25Var = new u25((Object) 0, looper2, looper, dzbVar2, new lc4(vc4Var, (byte) 1));
                vc4Var2.C = u25Var;
                u25Var.m(new b24(vc4Var2, (byte) 9));
                Context context3 = ec4Var.a;
                Looper looper3 = ec4Var.i;
                pc4 pc4Var2 = vc4Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = dzbVar2.a(looper2, null);
                obj2.c = new f10(obj2, dzbVar2.a(looper3, null), pc4Var2);
                vc4Var2.y = obj2;
                obj2.D();
                if (ec4Var.v != Integer.MAX_VALUE && ec4Var.w != Integer.MAX_VALUE && ec4Var.x != Integer.MAX_VALUE && ec4Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q9d q9dVar = new q9d(context, looper2, dzbVar2);
                vc4Var2.z = q9dVar;
                if (q9dVar.a != z2) {
                    q9dVar.a = z2;
                    q9dVar.a(z2, q9dVar.b);
                }
                vc4Var2.A = new q06(context, looper2, dzbVar2);
                vc4Var2.j0 = gk3.c;
                vc4Var2.k0 = b1d.d;
                vc4Var2.Z = h4b.c;
                if (i3 >= 34) {
                    uc4Var = new uc4(vc4Var2, context);
                } else {
                    uc4Var = null;
                }
                vc4Var2.E = uc4Var;
                vc4Var2.F = new o97((byte) 26);
                vc4Var2.G = new o97((byte) 26);
                obj = vc4Var2;
                obj.D = new kb0(obj, vc4Var2.w, vc4Var2.v, ec4Var.v, ec4Var.w, ec4Var.x, ec4Var.y);
                fzbVar.c(38, obj.M).b();
                fzbVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = vc4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(av8 av8Var) {
        tac tacVar = new tac();
        rac racVar = new rac();
        av8Var.a.g(av8Var.b.a, racVar);
        long j = av8Var.c;
        if (j == -9223372036854775807L) {
            return av8Var.a.m(racVar.c, tacVar, 0L).k;
        }
        return racVar.e + j;
    }

    public static av8 d1(av8 av8Var, int i) {
        av8 h = av8Var.h(i);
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
        av8 av8Var = this.p0;
        return av8Var.a.b(av8Var.b.a);
    }

    @Override
    public final void A0(int i, g57 g57Var) {
        r0(uz5.u(g57Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        q06 q06Var = this.A;
        q9d q9dVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    wzb.a();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                q9dVar.b(z);
                q06Var.a(s());
                return;
            }
        }
        q9dVar.b(false);
        q06Var.a(false);
    }

    @Override
    public final b1d B() {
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
            String str = ovc.a;
            Locale locale = Locale.US;
            String j = y40.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                v0e.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            wzb.b(j);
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
    public final void D0(g57 g57Var) {
        N0(uz5.u(g57Var));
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
    public final e10 F() {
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
    public final wkc G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final gk3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        av8 av8Var = this.p0;
        long j = 0;
        if (av8Var.k.d != av8Var.b.d) {
            return ovc.n0(av8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = av8Var.q;
        if (this.p0.k.c()) {
            av8 av8Var2 = this.p0;
            av8Var2.a.g(av8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        av8 av8Var3 = this.p0;
        uac uacVar = av8Var3.a;
        Object obj = av8Var3.k.a;
        rac racVar = this.o;
        uacVar.g(obj, racVar);
        return ovc.n0(j + racVar.e);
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
                uac y0 = y0();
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
    public final void M(wkc wkcVar) {
        B1();
        fi3 fi3Var = this.i;
        fi3Var.getClass();
        wkc G0 = G0();
        if (!wkcVar.equals(fi3Var.f)) {
            fi3Var.m(wkcVar);
        }
        if (!G0.equals(wkcVar)) {
            this.m.e(19, new b04(wkcVar, (byte) 9));
        }
    }

    @Override
    public final o57 M0() {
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
        nif.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            av8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        uac y0 = y0();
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
        nif.f(z);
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
        float i = ovc.i(f, 0.0f, 1.0f);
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
        this.m.e(22, new kc4(i, (byte) 0));
    }

    public final av8 R0(av8 av8Var, int i, List list) {
        uac uacVar = av8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                ec7 ec7Var = new ec7((ni0) list.get(i2), this.q);
                arrayList.add(ec7Var);
                arrayList2.add(i2 + i, new rc4(ec7Var.b, ec7Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                fw8 fw8Var = new fw8(arrayList2, this.O);
                av8 e1 = e1(av8Var, fw8Var, Z0(uacVar, fw8Var, Y0(av8Var), W0(av8Var)));
                this.l.h.d(new ad4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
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

    public final o57 S0() {
        boolean z;
        uac y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        g57 g57Var = y0.m(l0(), this.a, 0L).b;
        m57 a = this.o0.a();
        o57 o57Var = g57Var.d;
        if (o57Var != null) {
            uz5 uz5Var = o57Var.L;
            byte[] bArr = o57Var.k;
            CharSequence charSequence = o57Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = o57Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = o57Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = o57Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = o57Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = o57Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = o57Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = o57Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                nif.f(z);
                a.h = l;
            }
            ti9 ti9Var = o57Var.i;
            if (ti9Var != null) {
                a.i = ti9Var;
            }
            ti9 ti9Var2 = o57Var.j;
            if (ti9Var2 != null) {
                a.j = ti9Var2;
            }
            Uri uri = o57Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, o57Var.m);
                a.l = o57Var.l;
            }
            Integer num = o57Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = o57Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = o57Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = o57Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = o57Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = o57Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = o57Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = o57Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = o57Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = o57Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = o57Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = o57Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = o57Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = o57Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = o57Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = o57Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = o57Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = o57Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = o57Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = o57Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = o57Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = o57Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = o57Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!uz5Var.isEmpty()) {
                a.K = uz5.q(uz5Var);
            }
        }
        return new o57(a);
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
    public final dc4 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((g57) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final aw8 V0(zv8 zv8Var) {
        int Y0 = Y0(this.p0);
        uac uacVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        fd4 fd4Var = this.l;
        return new aw8(fd4Var, zv8Var, uacVar, Y0, fd4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(av8 av8Var) {
        sb7 sb7Var = av8Var.b;
        long j = av8Var.c;
        uac uacVar = av8Var.a;
        if (sb7Var.c()) {
            Object obj = av8Var.b.a;
            rac racVar = this.o;
            uacVar.g(obj, racVar);
            if (j == -9223372036854775807L) {
                return ovc.n0(uacVar.m(Y0(av8Var), this.a, 0L).k);
            }
            return ovc.n0(j) + ovc.n0(racVar.e);
        }
        return ovc.n0(X0(av8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(av8 av8Var) {
        long j;
        if (av8Var.a.p()) {
            return ovc.X(this.r0);
        }
        if (av8Var.p) {
            j = av8Var.l();
        } else {
            j = av8Var.s;
        }
        if (av8Var.b.c()) {
            return j;
        }
        uac uacVar = av8Var.a;
        Object obj = av8Var.b.a;
        rac racVar = this.o;
        uacVar.g(obj, racVar);
        return j + racVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(av8 av8Var) {
        if (av8Var.a.p()) {
            return this.q0;
        }
        return av8Var.a.g(av8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(uac uacVar, fw8 fw8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!uacVar.p() && !fw8Var.p()) {
            Pair i3 = uacVar.i(this.a, this.o, i, ovc.X(j));
            Object obj = i3.first;
            if (fw8Var.b(obj) != -1) {
                return i3;
            }
            int S = fd4.S(this.a, this.o, this.H, this.I, obj, uacVar, fw8Var);
            if (S != -1) {
                tac tacVar = this.a;
                fw8Var.m(S, tacVar, 0L);
                return f1(fw8Var, S, ovc.n0(tacVar.k));
            }
            return f1(fw8Var, -1, -9223372036854775807L);
        }
        if (uacVar.p() || !fw8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(fw8Var, i2, j2);
    }

    @Override
    public final void a() {
        V(false);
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
    public final void b(bv8 bv8Var) {
        B1();
        if (this.p0.o.equals(bv8Var)) {
            return;
        }
        av8 g = this.p0.g(bv8Var);
        this.J++;
        this.l.h.c(4, bv8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        B1();
        if (m()) {
            av8 av8Var = this.p0;
            if (av8Var.k.equals(av8Var.b)) {
                return ovc.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        uac y0 = y0();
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
    public final void c(long j) {
        l1(j);
    }

    @Override
    public final boolean c0() {
        uac y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        uac y0 = y0();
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
    public final void d() {
        int i;
        B1();
        av8 av8Var = this.p0;
        if (av8Var.e != 1) {
            return;
        }
        av8 f = av8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        av8 d1 = d1(f, i);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void d0() {
        int e;
        uac y0 = y0();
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
        b(new bv8(f, j().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final av8 e1(av8 av8Var, uac uacVar, Pair pair) {
        boolean z;
        sb7 sb7Var;
        okc okcVar;
        sw6 sw6Var;
        List list;
        int i;
        long j;
        if (!uacVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        uac uacVar2 = av8Var.a;
        long W0 = W0(av8Var);
        av8 j2 = av8Var.j(uacVar);
        if (uacVar.p()) {
            sb7 sb7Var2 = av8.u;
            long X = ovc.X(this.r0);
            okc okcVar2 = okc.d;
            sw6 sw6Var2 = this.b;
            xu4 xu4Var = uz5.b;
            av8 c = j2.d(sb7Var2, X, X, X, 0L, okcVar2, sw6Var2, hp9.e).c(sb7Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = ovc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            sb7Var = new sb7(pair.first);
        } else {
            sb7Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = ovc.X(W0);
        if (!uacVar2.p()) {
            X2 -= uacVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == uacVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = uacVar.b(j2.k.a);
                if (b != -1 && uacVar.f(b, this.o, false).c == uacVar.g(sb7Var.a, this.o).c) {
                    return j2;
                }
                uacVar.g(sb7Var.a, this.o);
                boolean c2 = sb7Var.c();
                rac racVar = this.o;
                if (c2) {
                    j = racVar.a(sb7Var.b, sb7Var.c);
                } else {
                    j = racVar.d;
                }
                sb7 sb7Var3 = sb7Var;
                av8 c3 = j2.d(sb7Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(sb7Var3);
                c3.q = j;
                return c3;
            }
            sb7 sb7Var4 = sb7Var;
            nif.q(!sb7Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            av8 d = j2.d(sb7Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        sb7 sb7Var5 = sb7Var;
        nif.q(!sb7Var5.c());
        if (!equals) {
            okcVar = okc.d;
            sw6Var = this.b;
            xu4 xu4Var2 = uz5.b;
            list = hp9.e;
        } else {
            okcVar = j2.h;
            sw6Var = j2.i;
            list = j2.j;
        }
        av8 c4 = j2.d(sb7Var5, longValue, longValue, longValue, 0L, okcVar, sw6Var, list).c(sb7Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final ykc f0() {
        B1();
        return (ykc) this.p0.i.e;
    }

    public final Pair f1(uac uacVar, int i, long j) {
        if (uacVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= uacVar.o()) {
            i = uacVar.a(this.I);
            j = ovc.n0(uacVar.m(i, this.a, 0L).k);
        }
        return uacVar.i(this.a, this.o, i, ovc.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final o57 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        h4b h4bVar = this.Z;
        if (i == h4bVar.a && i2 == h4bVar.b) {
            return;
        }
        this.Z = new h4b(i, i2);
        zh2 zh2Var = this.s0;
        if (zh2Var != null) {
            zh2Var.execute(new cu(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new ln0(i, i2, (byte) 1));
        n1(2, 14, new h4b(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            av8 av8Var = this.p0;
            sb7 sb7Var = av8Var.b;
            uac uacVar = av8Var.a;
            Object obj = sb7Var.a;
            rac racVar = this.o;
            uacVar.g(obj, racVar);
            return ovc.n0(racVar.a(sb7Var.b, sb7Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final l83 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        v0e.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "] [" + h57.b() + "]");
        B1();
        this.y.D();
        this.z.b(false);
        this.A.a(false);
        uc4 uc4Var = this.E;
        if (uc4Var != null && Build.VERSION.SDK_INT >= 34) {
            uc4Var.a();
        }
        kb0 kb0Var = this.D;
        ((fzb) kb0Var.f).h();
        ((vc4) kb0Var.a).p0((t40) kb0Var.b);
        fd4 fd4Var = this.l;
        if (!fd4Var.d0 && fd4Var.r.getThread().isAlive()) {
            fd4Var.d0 = true;
            kv2 kv2Var = new kv2(fd4Var.I);
            fd4Var.h.c(7, kv2Var).b();
            z = kv2Var.c(fd4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new au3((byte) 21));
        }
        this.m.d();
        this.j.h();
        ve3 ve3Var = this.u;
        je3 je3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ve3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            dg0 dg0Var = (dg0) it.next();
            if (dg0Var.b == je3Var) {
                dg0Var.c = true;
                copyOnWriteArrayList.remove(dg0Var);
            }
        }
        av8 av8Var = this.p0;
        if (av8Var.p) {
            av8Var = av8Var.a();
            this.p0 = av8Var;
        }
        av8 d1 = d1(av8Var, 1);
        this.p0 = d1;
        av8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        je3 je3Var2 = this.s;
        fzb fzbVar = je3Var2.n;
        fzbVar.getClass();
        fzbVar.f(new og2(je3Var2, (byte) 25));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = l83.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            av8 av8Var2 = this.p0;
            if (av8Var2.a.b(av8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            av8 av8Var3 = this.p0;
            nif.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", av8Var3.b.a, av8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(e10 e10Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, e10Var);
        bk6 bk6Var = this.m;
        if (!equals) {
            this.a0 = e10Var;
            n1(1, 3, e10Var);
            bk6Var.c(20, new b04(e10Var, (byte) 8));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        bk6Var.b();
    }

    public final av8 i1(av8 av8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(av8Var);
        long W0 = W0(av8Var);
        uac uacVar = av8Var.a;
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
        w1b w1bVar = this.O;
        int i4 = i2 - i;
        int[] iArr = w1bVar.b;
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
        this.O = new w1b(iArr2, new Random(w1bVar.a.nextLong()));
        fw8 fw8Var = new fw8(arrayList, this.O);
        av8 e1 = e1(av8Var, fw8Var, Z0(uacVar, fw8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (fd4.S(this.a, this.o, this.H, this.I, av8Var.b.a, uacVar, fw8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final bv8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(o57 o57Var) {
        B1();
        o57Var.getClass();
        if (o57Var.equals(this.R)) {
            return;
        }
        this.R = o57Var;
        this.m.e(15, new lc4(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        pc4 pc4Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != pc4Var) {
                v0e.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(pc4Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return ovc.n0(X0(this.p0));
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
            nif.f(z2);
            uac uacVar = this.p0.a;
            if (!uacVar.p() && i >= uacVar.o()) {
                return;
            }
            je3 je3Var = this.s;
            if (!je3Var.r) {
                pk Q = je3Var.Q();
                je3Var.r = true;
                je3Var.V(Q, -1, new lz2(Q, (byte) 14));
            }
            this.J++;
            if (m()) {
                v0e.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                cd4 cd4Var = new cd4(this.p0);
                cd4Var.a(1);
                vc4 vc4Var = this.k.b;
                vc4Var.j.f(new s34(vc4Var, cd4Var, (byte) 9));
                return;
            }
            av8 av8Var = this.p0;
            int i2 = av8Var.e;
            if (i2 == 3 || (i2 == 4 && !uacVar.p())) {
                av8Var = this.p0.h(2);
            }
            int l0 = l0();
            av8 e1 = e1(av8Var, uacVar, f1(uacVar, i, j));
            this.l.h.c(3, new ed4(uacVar, i, ovc.X(j))).b();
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
        uac y0 = y0();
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
        uac y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        tac tacVar = this.a;
        if (y0.m(l0, tacVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ovc.G(tacVar.f) - tacVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            ue ueVar = new ue(i, (byte) 3);
            bk6 bk6Var = this.m;
            bk6Var.c(8, ueVar);
            x1();
            bk6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        qi0[] qi0VarArr;
        qi0[] qi0VarArr2;
        for (qi0 qi0Var : this.g) {
            if (i == -1 || qi0Var.b == i) {
                aw8 V0 = V0(qi0Var);
                nif.q(!V0.f);
                V0.c = i2;
                nif.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (qi0 qi0Var2 : this.h) {
            if (qi0Var2 != null && (i == -1 || qi0Var2.b == i)) {
                aw8 V02 = V0(qi0Var2);
                nif.q(!V02.f);
                V02.c = i2;
                nif.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return ovc.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(ni0 ni0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(ni0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(pv8 pv8Var) {
        boolean z;
        B1();
        pv8Var.getClass();
        bk6 bk6Var = this.m;
        if (bk6Var.j) {
            if (Thread.currentThread() == bk6Var.b) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = bk6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ak6 ak6Var = (ak6) it.next();
            if (ak6Var.a.equals(pv8Var)) {
                zj6 zj6Var = bk6Var.d;
                ak6Var.d = true;
                if (zj6Var != null && ak6Var.c) {
                    ak6Var.c = false;
                    zj6Var.d(ak6Var.a, ak6Var.b.f());
                }
                copyOnWriteArraySet.remove(ak6Var);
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
            ec7 ec7Var = new ec7((ni0) list.get(i3), this.q);
            arrayList2.add(ec7Var);
            arrayList.add(i3, new rc4(ec7Var.b, ec7Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        fw8 fw8Var = new fw8(arrayList, this.O);
        boolean p = fw8Var.p();
        int i4 = fw8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = fw8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        av8 e1 = e1(this.p0, fw8Var, f1(fw8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!fw8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        av8 d1 = d1(e1, i5);
        this.l.h.c(17, new ad4(arrayList2, this.O, i2, ovc.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final nv8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(g57 g57Var) {
        N0(uz5.u(g57Var));
    }

    public final void q1(tfa tfaVar) {
        B1();
        if (tfaVar == null) {
            tfaVar = tfa.f;
        }
        if (!this.N.equals(tfaVar)) {
            this.N = tfaVar;
            this.l.h.c(5, tfaVar).b();
        }
    }

    @Override
    public final void r(g57 g57Var, long j) {
        T(uz5.u(g57Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        gbc gbcVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((rc4) arrayList.get(i3)).b.k.a((g57) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                rc4 rc4Var = (rc4) arrayList.get(i4);
                uac uacVar = rc4Var.c;
                g57 g57Var = (g57) list.get(i4 - i);
                if (uacVar instanceof gbc) {
                    gbcVar = new gbc(((gbc) uacVar).e, g57Var);
                } else {
                    gbcVar = new gbc(uacVar, g57Var);
                }
                rc4Var.c = gbcVar;
            }
            z1(this.p0.j(new fw8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        av8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(ryc.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            au3.f("Could not find required lib-effect dependencies.", e);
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

    public final void s1(jyc jycVar) {
        B1();
        aw8 V0 = V0(this.x);
        nif.q(!V0.f);
        V0.c = (byte) 7;
        nif.q(!V0.f);
        V0.d = jycVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        xu4 xu4Var = uz5.b;
        this.e0 = new l83(this.p0.s, hp9.e);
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
        nif.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            uac y0 = y0();
            this.J++;
            ovc.W(i, min, min2, arrayList);
            w1b w1bVar = this.O;
            w1bVar.getClass();
            this.O = w1bVar;
            fw8 fw8Var = new fw8(arrayList, this.O);
            av8 av8Var = this.p0;
            av8 e1 = e1(av8Var, fw8Var, Z0(y0, fw8Var, Y0(av8Var), W0(this.p0)));
            w1b w1bVar2 = this.O;
            fd4 fd4Var = this.l;
            fd4Var.getClass();
            fd4Var.h.c(19, new bd4(i, min, min2, w1bVar2)).b();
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
        fd4 fd4Var = this.l;
        if (!fd4Var.d0 && fd4Var.r.getThread().isAlive()) {
            kv2 kv2Var = new kv2(fd4Var.I);
            fd4Var.h.c(30, new Pair(surface, kv2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = kv2Var.c(j);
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
            w1(new dc4(2, new gd4(3), 1003));
        }
    }

    @Override
    public final g57 u() {
        uac y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        uac y0 = y0();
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
            mc4 mc4Var = new mc4((byte) 0, z);
            bk6 bk6Var = this.m;
            bk6Var.c(9, mc4Var);
            x1();
            bk6Var.b();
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
            v0e.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        return ovc.j(ovc.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(dc4 dc4Var) {
        av8 av8Var = this.p0;
        av8 c = av8Var.c(av8Var.b);
        c.q = c.s;
        c.r = 0L;
        av8 d1 = d1(c, 1);
        if (dc4Var != null) {
            d1 = d1.f(dc4Var);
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
        nv8 nv8Var = this.P;
        String str = ovc.a;
        vc4 vc4Var = this.f;
        boolean m = vc4Var.m();
        boolean c0 = vc4Var.c0();
        boolean c1 = vc4Var.c1();
        boolean b1 = vc4Var.b1();
        boolean P0 = vc4Var.P0();
        boolean u0 = vc4Var.u0();
        boolean p = vc4Var.y0().p();
        mv8 mv8Var = new mv8();
        mv8Var.a.c(this.c.a);
        boolean z7 = !m;
        mv8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        mv8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        mv8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        mv8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        mv8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        mv8Var.a(9, z5);
        mv8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        mv8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        mv8Var.a(12, z8);
        nv8 b = mv8Var.b();
        this.P = b;
        if (!b.equals(nv8Var)) {
            this.m.c(13, new lc4(this, (byte) 2));
        }
    }

    @Override
    public final void y(pv8 pv8Var) {
        pv8Var.getClass();
        this.m.a(pv8Var);
    }

    @Override
    public final uac y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        av8 av8Var = this.p0;
        int i3 = av8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (av8Var.l == z && i3 == i2 && av8Var.m == i) {
            return;
        }
        this.J++;
        if (av8Var.p) {
            av8Var = av8Var.a();
        }
        av8 e = av8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        uac y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ovc.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final av8 av8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        g57 g57Var;
        int i6;
        boolean z3;
        boolean z4;
        int i7;
        int i8;
        Object obj;
        g57 g57Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        g57 g57Var3;
        Object obj4;
        av8 av8Var2 = this.p0;
        this.p0 = av8Var;
        if (!av8Var.a.p()) {
            nif.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", av8Var.b.a, av8Var.a.getClass().getName(), Integer.valueOf(av8Var.a.o())), av8Var.a.b(av8Var.b.a) != -1);
        }
        boolean equals = av8Var2.a.equals(av8Var.a);
        tac tacVar = this.a;
        rac racVar = this.o;
        uac uacVar = av8Var2.a;
        sb7 sb7Var = av8Var2.b;
        uac uacVar2 = av8Var.a;
        sb7 sb7Var2 = av8Var.b;
        if (uacVar2.p() && uacVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (uacVar2.p() != uacVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!uacVar.m(uacVar.g(sb7Var.a, racVar).c, tacVar, 0L).a.equals(uacVar2.m(uacVar2.g(sb7Var2.a, racVar).c, tacVar, 0L).a)) {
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
                    wzb.a();
                    return;
                }
            } else if (z && i2 == 0 && sb7Var.d < sb7Var2.d) {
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
            g57Var = !av8Var.a.p() ? av8Var.a.m(av8Var.a.g(av8Var.b.a, this.o).c, this.a, 0L).b : null;
            this.o0 = o57.M;
        } else {
            g57Var = null;
        }
        if (booleanValue || !av8Var2.j.equals(av8Var.j)) {
            m57 a = this.o0.a();
            List list = av8Var.j;
            for (int i9 = i4; i9 < list.size(); i9++) {
                es7 es7Var = (es7) list.get(i9);
                int i10 = i4;
                while (true) {
                    cs7[] cs7VarArr = es7Var.a;
                    if (i10 < cs7VarArr.length) {
                        cs7VarArr[i10].b(a);
                        i10++;
                    }
                }
            }
            this.o0 = new o57(a);
        }
        o57 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        int i11 = av8Var2.l != av8Var.l ? 1 : i4;
        int i12 = av8Var2.e != av8Var.e ? 1 : i4;
        if (i12 != 0 || i11 != 0) {
            A1();
        }
        int i13 = av8Var2.g != av8Var.g ? 1 : i4;
        if (!equals) {
            this.m.c(i4, new t61(av8Var, i));
        }
        if (z) {
            rac racVar2 = new rac();
            if (av8Var2.a.p()) {
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                i7 = i3;
                i8 = i7;
                obj = null;
                g57Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = av8Var2.b.a;
                av8Var2.a.g(obj5, racVar2);
                int i14 = racVar2.c;
                int b = av8Var2.a.b(obj5);
                i6 = i11;
                z3 = equals2;
                z4 = booleanValue;
                obj = av8Var2.a.m(i14, this.a, 0L).a;
                g57Var2 = this.a.b;
                obj2 = obj5;
                i7 = i14;
                i8 = b;
            }
            sb7 sb7Var3 = av8Var2.b;
            if (i2 == 0) {
                boolean c = sb7Var3.c();
                sb7 sb7Var4 = av8Var2.b;
                if (c) {
                    j4 = racVar2.a(sb7Var4.b, sb7Var4.c);
                    a1 = a1(av8Var2);
                } else if (sb7Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = racVar2.e;
                    j3 = racVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (sb7Var3.c()) {
                j4 = av8Var2.s;
                a1 = a1(av8Var2);
            } else {
                j2 = racVar2.e;
                j3 = av8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = ovc.n0(j4);
            long n02 = ovc.n0(a1);
            sb7 sb7Var5 = av8Var2.b;
            qv8 qv8Var = new qv8(obj, i7, g57Var2, obj2, i8, n0, n02, sb7Var5.b, sb7Var5.c);
            tac tacVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (this.p0.a.p()) {
                obj3 = null;
                g57Var3 = null;
                obj4 = null;
            } else {
                av8 av8Var3 = this.p0;
                Object obj6 = av8Var3.b.a;
                av8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, tacVar2, 0L).a;
                g57Var3 = tacVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i15 = A;
            long n03 = ovc.n0(j);
            long n04 = this.p0.b.c() ? ovc.n0(a1(this.p0)) : n03;
            sb7 sb7Var6 = this.p0.b;
            this.m.c(11, new nc4(i2, qv8Var, new qv8(obj3, l0, g57Var3, obj4, i15, n03, n04, sb7Var6.b, sb7Var6.c)));
        } else {
            i6 = i11;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new rh(g57Var, intValue, (byte) 8));
        }
        if (av8Var2.f != av8Var.f) {
            this.m.c(10, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
            if (av8Var.f != null) {
                this.m.c(10, new yj6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        av8 av8Var4 = av8Var;
                        pv8 pv8Var = (pv8) obj8;
                        switch (b2) {
                            case 0:
                                pv8Var.e(av8Var4.g);
                                pv8Var.p(av8Var4.g);
                                return;
                            case 1:
                                pv8Var.I(av8Var4.e, av8Var4.l);
                                return;
                            case 2:
                                pv8Var.u(av8Var4.e);
                                return;
                            case 3:
                                pv8Var.q(av8Var4.m, av8Var4.l);
                                return;
                            case 4:
                                pv8Var.c(av8Var4.n);
                                return;
                            case 5:
                                pv8Var.P(av8Var4.m());
                                return;
                            case 6:
                                pv8Var.K(av8Var4.o);
                                return;
                            case 7:
                                pv8Var.F(av8Var4.f);
                                return;
                            case 8:
                                pv8Var.G(av8Var4.f);
                                return;
                            default:
                                pv8Var.A((ykc) av8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        sw6 sw6Var = av8Var2.i;
        sw6 sw6Var2 = av8Var.i;
        if (sw6Var != sw6Var2) {
            fi3 fi3Var = this.i;
            fi3Var.getClass();
            fi3Var.c = (u25) sw6Var2.f;
            this.m.c(2, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new b04(this.Q, (byte) 7));
        }
        if (i13 != 0) {
            this.m.c(3, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i12 != 0 || i6 != 0) {
            this.m.c(-1, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i12 != 0) {
            this.m.c(4, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i6 != 0 || av8Var2.m != av8Var.m) {
            this.m.c(5, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (av8Var2.n != av8Var.n) {
            this.m.c(6, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (av8Var2.m() != av8Var.m()) {
            this.m.c(7, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!av8Var2.o.equals(av8Var.o)) {
            this.m.c(12, new yj6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    av8 av8Var4 = av8Var;
                    pv8 pv8Var = (pv8) obj8;
                    switch (b2) {
                        case 0:
                            pv8Var.e(av8Var4.g);
                            pv8Var.p(av8Var4.g);
                            return;
                        case 1:
                            pv8Var.I(av8Var4.e, av8Var4.l);
                            return;
                        case 2:
                            pv8Var.u(av8Var4.e);
                            return;
                        case 3:
                            pv8Var.q(av8Var4.m, av8Var4.l);
                            return;
                        case 4:
                            pv8Var.c(av8Var4.n);
                            return;
                        case 5:
                            pv8Var.P(av8Var4.m());
                            return;
                        case 6:
                            pv8Var.K(av8Var4.o);
                            return;
                        case 7:
                            pv8Var.F(av8Var4.f);
                            return;
                        case 8:
                            pv8Var.G(av8Var4.f);
                            return;
                        default:
                            pv8Var.A((ykc) av8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (av8Var2.p != av8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((pc4) it.next()).a.A1();
            }
        }
    }
}
