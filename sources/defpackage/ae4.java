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
public final class ae4 implements ex8 {
    public final x16 A;
    public final short B;
    public final y35 C;
    public final kc0 D;
    public final zd4 E;
    public final bm2 F;
    public final bm2 G;
    public int H;
    public boolean I;
    public int J;
    public byte K;
    public boolean L;
    public final jda M;
    public jha N;
    public k3b O;
    public ax8 P;
    public a77 Q;
    public a77 R;
    public ix4 S;
    public Surface T;
    public Surface U;
    public SurfaceHolder V;
    public boolean W;
    public TextureView X;
    public final boolean Y;
    public d6b Z;
    public final vcc a;
    public e20 a0;
    public final dy6 b;
    public float b0;
    public final ax8 c;
    public float c0;
    public final nw2 d;
    public boolean d0;
    public final Context e;
    public p93 e0;
    public final ae4 f;
    public final boolean f0;
    public final qj0[] g;
    public boolean g0;
    public final qj0[] h;
    public final int h0;
    public final kj3 i;
    public boolean i0;
    public final h1c j;
    public final ll3 j0;
    public final qd4 k;
    public l3d k0;
    public final ke4 l;
    public final short l0;
    public final kl6 m;
    public final short m0;
    public final CopyOnWriteArraySet n;
    public final short n0;
    public final tcc o;
    public a77 o0;
    public final ArrayList p;
    public nw8 p0;
    public final boolean q;
    public int q0;
    public final ed7 r;
    public long r0;
    public final nf3 s;
    public dj2 s0;
    public final Looper t;
    public final ArrayList t0;
    public final yf3 u;
    public final f1c v;
    public final ud4 w;
    public final vd4 x;
    public final vq4 y;
    public final ccd z;

    static {
        t67.a("media3.exoplayer");
    }

    public ae4(kd4 kd4Var) {
        boolean z;
        int i;
        ae4 ae4Var;
        boolean z2;
        zd4 zd4Var;
        ae4 obj = new Object();
        obj.a = new vcc();
        obj.t0 = new ArrayList();
        obj.d = new nw2();
        try {
            j3e.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "]");
            Context context = kd4Var.a;
            obj.e = context.getApplicationContext();
            p61 p61Var = kd4Var.h;
            f1c f1cVar = kd4Var.b;
            p61Var.getClass();
            obj.s = new nf3(f1cVar);
            obj.h0 = kd4Var.j;
            obj.a0 = kd4Var.k;
            obj.Y = kd4Var.l;
            obj.d0 = false;
            obj.B = kd4Var.u;
            ud4 ud4Var = new ud4(obj);
            obj.w = ud4Var;
            obj.x = new Object();
            Handler handler = new Handler(kd4Var.i);
            is9 is9Var = (is9) kd4Var.c.get();
            qj0[] b = is9Var.b(handler, ud4Var, ud4Var, ud4Var, ud4Var);
            obj.g = b;
            if (b.length > 0) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            obj.h = new qj0[b.length];
            int i2 = 0;
            while (true) {
                qj0[] qj0VarArr = obj.h;
                if (i2 >= qj0VarArr.length) {
                    break;
                }
                is9Var.a(obj.g[i2]);
                qj0VarArr[i2] = null;
                i2++;
            }
            kj3 kj3Var = (kj3) kd4Var.e.get();
            obj.i = kj3Var;
            obj.r = (ed7) kd4Var.d.get();
            yf3 d = yf3.d(kd4Var.g.b);
            obj.u = d;
            obj.q = kd4Var.m;
            obj.N = kd4Var.n;
            obj.l0 = kd4Var.p;
            obj.m0 = kd4Var.q;
            obj.n0 = kd4Var.r;
            obj.M = kd4Var.o;
            Looper looper = kd4Var.i;
            obj.t = looper;
            f1c f1cVar2 = kd4Var.b;
            obj.v = f1cVar2;
            obj.f = obj;
            obj.m = new kl6(new CopyOnWriteArraySet(), looper, looper.getThread(), f1cVar2, new hv3(obj, (byte) 22), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.n = copyOnWriteArraySet;
            obj.p = new ArrayList();
            obj.O = new k3b();
            qj0[] qj0VarArr2 = obj.g;
            dy6 dy6Var = new dy6(new gs9[qj0VarArr2.length], new ne4[qj0VarArr2.length], cnc.b, null);
            obj.b = dy6Var;
            obj.o = new tcc();
            zw8 zw8Var = new zw8();
            zw8Var.a.d(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            kj3Var.getClass();
            zw8Var.a(29, true);
            ax8 b2 = zw8Var.b();
            obj.c = b2;
            zw8 zw8Var2 = new zw8();
            n61 n61Var = zw8Var2.a;
            n61Var.c(b2.a);
            n61Var.b(4);
            n61Var.b(10);
            obj.P = zw8Var2.b();
            obj.j = f1cVar2.a(looper, null);
            qd4 qd4Var = new qd4(obj, (byte) 0);
            obj.k = qd4Var;
            obj.p0 = nw8.k(dy6Var);
            obj.s.W(obj, looper);
            jx8 jx8Var = new jx8(kd4Var.B);
            ke4 ke4Var = new ke4(obj.e, obj.g, obj.h, kj3Var, dy6Var, (yh3) kd4Var.f.get(), d, obj.H, obj.I, obj.s, obj.N, kd4Var.s, kd4Var.t, kd4Var.C, looper, f1cVar2, qd4Var, jx8Var, obj.x, kd4Var.D);
            h1c h1cVar = ke4Var.h;
            obj.l = ke4Var;
            Looper looper2 = ke4Var.r;
            obj.b0 = 1.0f;
            obj.H = 0;
            a77 a77Var = a77.M;
            obj.Q = a77Var;
            obj.R = a77Var;
            obj.o0 = a77Var;
            obj.q0 = -1;
            obj.e0 = p93.d;
            obj.f0 = true;
            obj.y(obj.s);
            d.a(new Handler(looper), obj.s);
            copyOnWriteArraySet.add(obj.w);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                try {
                    Context context2 = obj.e;
                    boolean z3 = kd4Var.z;
                    h1c a = f1cVar2.a(ke4Var.r, null);
                    i = 31;
                    gi giVar = new gi(context2, z3, (Object) obj, jx8Var, (byte) 17);
                    ae4Var = obj;
                    a.f(giVar);
                } catch (Throwable th) {
                    th = th;
                    obj = obj;
                    obj.d.e();
                    throw th;
                }
            } else {
                i = 31;
                ae4Var = obj;
            }
            ae4 ae4Var2 = ae4Var;
            try {
                y35 y35Var = new y35((Object) 0, looper2, looper, f1cVar2, new qd4(ae4Var, (byte) 1));
                ae4Var2.C = y35Var;
                y35Var.m(new j24(ae4Var2, (byte) 13));
                Context context3 = kd4Var.a;
                Looper looper3 = kd4Var.i;
                ud4 ud4Var2 = ae4Var2.w;
                ?? obj2 = new Object();
                obj2.b = context3.getApplicationContext();
                obj2.d = f1cVar2.a(looper2, null);
                obj2.c = new f20(obj2, f1cVar2.a(looper3, null), ud4Var2);
                ae4Var2.y = obj2;
                obj2.D();
                if (kd4Var.v != Integer.MAX_VALUE && kd4Var.w != Integer.MAX_VALUE && kd4Var.x != Integer.MAX_VALUE && kd4Var.y != Integer.MAX_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ccd ccdVar = new ccd(context, looper2, f1cVar2);
                ae4Var2.z = ccdVar;
                if (ccdVar.a != z2) {
                    ccdVar.a = z2;
                    ccdVar.a(z2, ccdVar.b);
                }
                ae4Var2.A = new x16(context, looper2, f1cVar2);
                ae4Var2.j0 = ll3.c;
                ae4Var2.k0 = l3d.d;
                ae4Var2.Z = d6b.c;
                if (i3 >= 34) {
                    zd4Var = new zd4(ae4Var2, context);
                } else {
                    zd4Var = null;
                }
                ae4Var2.E = zd4Var;
                ae4Var2.F = new bm2((byte) 27);
                ae4Var2.G = new bm2((byte) 27);
                obj = ae4Var2;
                obj.D = new kc0(obj, ae4Var2.w, ae4Var2.v, kd4Var.v, kd4Var.w, kd4Var.x, kd4Var.y);
                h1cVar.c(38, obj.M).b();
                h1cVar.d(obj.a0, i, 0, 0).b();
                obj.n1(1, 3, obj.a0);
                obj.n1(2, 4, Integer.valueOf(obj.Y ? 1 : 0));
                obj.n1(2, 5, 0);
                obj.n1(1, 9, Boolean.valueOf(obj.d0));
                obj.n1(6, 8, obj.x);
                obj.n1(-1, 16, Integer.valueOf(obj.h0));
                obj.d.e();
            } catch (Throwable th2) {
                th = th2;
                obj = ae4Var2;
                obj.d.e();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static long a1(nw8 nw8Var) {
        vcc vccVar = new vcc();
        tcc tccVar = new tcc();
        nw8Var.a.g(nw8Var.b.a, tccVar);
        long j = nw8Var.c;
        if (j == -9223372036854775807L) {
            return nw8Var.a.m(tccVar.c, vccVar, 0L).k;
        }
        return tccVar.e + j;
    }

    public static nw8 d1(nw8 nw8Var, int i) {
        nw8 h = nw8Var.h(i);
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
        nw8 nw8Var = this.p0;
        return nw8Var.a.b(nw8Var.b.a);
    }

    @Override
    public final void A0(int i, s67 s67Var) {
        r0(b16.u(s67Var), i, i + 1);
    }

    public final void A1() {
        int h = h();
        x16 x16Var = this.A;
        ccd ccdVar = this.z;
        boolean z = false;
        if (h != 1) {
            if (h != 2 && h != 3) {
                if (h != 4) {
                    w5c.e();
                    return;
                }
            } else {
                B1();
                boolean z2 = this.p0.p;
                if (s() && !z2) {
                    z = true;
                }
                ccdVar.b(z);
                x16Var.c(s());
                return;
            }
        }
        ccdVar.b(false);
        x16Var.c(false);
    }

    @Override
    public final l3d B() {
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
            String str = ayc.a;
            Locale locale = Locale.US;
            String j = y50.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.f0) {
                if (this.g0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                j3e.h("ExoPlayerImpl", j, illegalStateException);
                this.g0 = true;
                return;
            }
            w5c.h(j);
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
    public final void D0(s67 s67Var) {
        N0(b16.u(s67Var));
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
    public final e20 F() {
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
    public final anc G0() {
        B1();
        return this.i.f;
    }

    @Override
    public final ll3 H() {
        B1();
        return this.j0;
    }

    @Override
    public final long H0() {
        B1();
        if (this.p0.a.p()) {
            return this.r0;
        }
        nw8 nw8Var = this.p0;
        long j = 0;
        if (nw8Var.k.d != nw8Var.b.d) {
            return ayc.n0(nw8Var.a.m(l0(), this.a, 0L).l);
        }
        long j2 = nw8Var.q;
        if (this.p0.k.c()) {
            nw8 nw8Var2 = this.p0;
            nw8Var2.a.g(nw8Var2.k.a, this.o).d(this.p0.k.b);
        } else {
            j = j2;
        }
        nw8 nw8Var3 = this.p0;
        wcc wccVar = nw8Var3.a;
        Object obj = nw8Var3.k.a;
        tcc tccVar = this.o;
        wccVar.g(obj, tccVar);
        return ayc.n0(j + tccVar.e);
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
                wcc y0 = y0();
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
    public final void M(anc ancVar) {
        B1();
        kj3 kj3Var = this.i;
        kj3Var.getClass();
        anc G0 = G0();
        if (!ancVar.equals(kj3Var.f)) {
            kj3Var.m(ancVar);
        }
        if (!G0.equals(ancVar)) {
            this.m.e(19, new ay3(ancVar, (byte) 12));
        }
    }

    @Override
    public final a77 M0() {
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
        alf.f(z);
        int size = this.p.size();
        int min = Math.min(i2, size);
        if (i < size && i != min) {
            nw8 i1 = i1(this.p0, i, min);
            z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
        }
    }

    @Override
    public final boolean P0() {
        wcc y0 = y0();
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
        alf.f(z);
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
        float i = ayc.i(f, 0.0f, 1.0f);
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
        this.m.e(22, new tc(i, (byte) 2));
    }

    public final nw8 R0(nw8 nw8Var, int i, List list) {
        wcc wccVar = nw8Var.a;
        this.J++;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = list.size();
            ArrayList arrayList2 = this.p;
            if (i2 < size) {
                rd7 rd7Var = new rd7((nj0) list.get(i2), this.q);
                arrayList.add(rd7Var);
                arrayList2.add(i2 + i, new wd4(rd7Var.b, rd7Var.a));
                i2++;
            } else {
                this.O = this.O.b(i, arrayList.size());
                sx8 sx8Var = new sx8(arrayList2, this.O);
                nw8 e1 = e1(nw8Var, sx8Var, Z0(wccVar, sx8Var, Y0(nw8Var), W0(nw8Var)));
                this.l.h.d(new fe4(arrayList, this.O, -1, -9223372036854775807L), 18, i, 0).b();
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

    public final a77 S0() {
        boolean z;
        wcc y0 = y0();
        if (y0.p()) {
            return this.o0;
        }
        s67 s67Var = y0.m(l0(), this.a, 0L).b;
        y67 a = this.o0.a();
        a77 a77Var = s67Var.d;
        if (a77Var != null) {
            b16 b16Var = a77Var.L;
            byte[] bArr = a77Var.k;
            CharSequence charSequence = a77Var.a;
            if (charSequence != null) {
                a.a = charSequence;
            }
            CharSequence charSequence2 = a77Var.b;
            if (charSequence2 != null) {
                a.b = charSequence2;
            }
            CharSequence charSequence3 = a77Var.c;
            if (charSequence3 != null) {
                a.c = charSequence3;
            }
            CharSequence charSequence4 = a77Var.d;
            if (charSequence4 != null) {
                a.d = charSequence4;
            }
            CharSequence charSequence5 = a77Var.e;
            if (charSequence5 != null) {
                a.e = charSequence5;
            }
            CharSequence charSequence6 = a77Var.f;
            if (charSequence6 != null) {
                a.f = charSequence6;
            }
            CharSequence charSequence7 = a77Var.g;
            if (charSequence7 != null) {
                a.g = charSequence7;
            }
            Long l = a77Var.h;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                alf.f(z);
                a.h = l;
            }
            ok9 ok9Var = a77Var.i;
            if (ok9Var != null) {
                a.i = ok9Var;
            }
            ok9 ok9Var2 = a77Var.j;
            if (ok9Var2 != null) {
                a.j = ok9Var2;
            }
            Uri uri = a77Var.n;
            if (uri != null || bArr != null) {
                a.n = uri;
                a.b(bArr, a77Var.m);
                a.l = a77Var.l;
            }
            Integer num = a77Var.o;
            if (num != null) {
                a.o = num;
            }
            Integer num2 = a77Var.p;
            if (num2 != null) {
                a.p = num2;
            }
            Integer num3 = a77Var.q;
            if (num3 != null) {
                a.q = num3;
            }
            Boolean bool = a77Var.r;
            if (bool != null) {
                a.r = bool;
            }
            Boolean bool2 = a77Var.s;
            if (bool2 != null) {
                a.s = bool2;
            }
            Integer num4 = a77Var.t;
            if (num4 != null) {
                a.t = num4;
            }
            Integer num5 = a77Var.u;
            if (num5 != null) {
                a.t = num5;
            }
            Integer num6 = a77Var.v;
            if (num6 != null) {
                a.u = num6;
            }
            Integer num7 = a77Var.w;
            if (num7 != null) {
                a.v = num7;
            }
            Integer num8 = a77Var.x;
            if (num8 != null) {
                a.w = num8;
            }
            Integer num9 = a77Var.y;
            if (num9 != null) {
                a.x = num9;
            }
            Integer num10 = a77Var.z;
            if (num10 != null) {
                a.y = num10;
            }
            CharSequence charSequence8 = a77Var.A;
            if (charSequence8 != null) {
                a.z = charSequence8;
            }
            CharSequence charSequence9 = a77Var.B;
            if (charSequence9 != null) {
                a.A = charSequence9;
            }
            CharSequence charSequence10 = a77Var.C;
            if (charSequence10 != null) {
                a.B = charSequence10;
            }
            CharSequence charSequence11 = a77Var.D;
            if (charSequence11 != null) {
                a.C = charSequence11;
            }
            Integer num11 = a77Var.E;
            if (num11 != null) {
                a.D = num11;
            }
            Integer num12 = a77Var.F;
            if (num12 != null) {
                a.E = num12;
            }
            CharSequence charSequence12 = a77Var.G;
            if (charSequence12 != null) {
                a.F = charSequence12;
            }
            CharSequence charSequence13 = a77Var.H;
            if (charSequence13 != null) {
                a.G = charSequence13;
            }
            CharSequence charSequence14 = a77Var.I;
            if (charSequence14 != null) {
                a.H = charSequence14;
            }
            Integer num13 = a77Var.J;
            if (num13 != null) {
                a.I = num13;
            }
            Bundle bundle = a77Var.K;
            if (bundle != null) {
                a.J = bundle;
            }
            if (!b16Var.isEmpty()) {
                a.K = b16.q(b16Var);
            }
        }
        return new a77(a);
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
    public final jd4 U() {
        B1();
        return this.p0.f;
    }

    public final ArrayList U0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.r.d((s67) list.get(i)));
        }
        return arrayList;
    }

    @Override
    public final void V(boolean z) {
        B1();
        y1(1, z);
    }

    public final nx8 V0(mx8 mx8Var) {
        int Y0 = Y0(this.p0);
        wcc wccVar = this.p0.a;
        if (Y0 == -1) {
            Y0 = 0;
        }
        ke4 ke4Var = this.l;
        return new nx8(ke4Var, mx8Var, wccVar, Y0, ke4Var.r);
    }

    @Override
    public final void W(int i) {
        k1(i, -9223372036854775807L, false);
    }

    public final long W0(nw8 nw8Var) {
        fd7 fd7Var = nw8Var.b;
        long j = nw8Var.c;
        wcc wccVar = nw8Var.a;
        if (fd7Var.c()) {
            Object obj = nw8Var.b.a;
            tcc tccVar = this.o;
            wccVar.g(obj, tccVar);
            if (j == -9223372036854775807L) {
                return ayc.n0(wccVar.m(Y0(nw8Var), this.a, 0L).k);
            }
            return ayc.n0(j) + ayc.n0(tccVar.e);
        }
        return ayc.n0(X0(nw8Var));
    }

    @Override
    public final long X() {
        B1();
        return this.m0;
    }

    public final long X0(nw8 nw8Var) {
        long j;
        if (nw8Var.a.p()) {
            return ayc.X(this.r0);
        }
        if (nw8Var.p) {
            j = nw8Var.l();
        } else {
            j = nw8Var.s;
        }
        if (nw8Var.b.c()) {
            return j;
        }
        wcc wccVar = nw8Var.a;
        Object obj = nw8Var.b.a;
        tcc tccVar = this.o;
        wccVar.g(obj, tccVar);
        return j + tccVar.e;
    }

    @Override
    public final long Y() {
        B1();
        return W0(this.p0);
    }

    public final int Y0(nw8 nw8Var) {
        if (nw8Var.a.p()) {
            return this.q0;
        }
        return nw8Var.a.g(nw8Var.b.a, this.o).c;
    }

    @Override
    public final void Z(int i, List list) {
        B1();
        Q0(i, U0(list));
    }

    public final Pair Z0(wcc wccVar, sx8 sx8Var, int i, long j) {
        long j2 = -9223372036854775807L;
        int i2 = -1;
        if (!wccVar.p() && !sx8Var.p()) {
            Pair i3 = wccVar.i(this.a, this.o, i, ayc.X(j));
            Object obj = i3.first;
            if (sx8Var.b(obj) != -1) {
                return i3;
            }
            int T = ke4.T(this.a, this.o, this.H, this.I, obj, wccVar, sx8Var);
            if (T != -1) {
                vcc vccVar = this.a;
                sx8Var.m(T, vccVar, 0L);
                return f1(sx8Var, T, ayc.n0(vccVar.k));
            }
            return f1(sx8Var, -1, -9223372036854775807L);
        }
        if (wccVar.p() || !sx8Var.p()) {
            i2 = i;
            j2 = j;
        }
        return f1(sx8Var, i2, j2);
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
    public final void b(ow8 ow8Var) {
        B1();
        if (this.p0.o.equals(ow8Var)) {
            return;
        }
        nw8 g = this.p0.g(ow8Var);
        this.J++;
        this.l.h.c(4, ow8Var).b();
        z1(g, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long b0() {
        B1();
        if (m()) {
            nw8 nw8Var = this.p0;
            if (nw8Var.k.equals(nw8Var.b)) {
                return ayc.n0(this.p0.q);
            }
            return getDuration();
        }
        return H0();
    }

    public final boolean b1() {
        int e;
        wcc y0 = y0();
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
        wcc y0 = y0();
        if (!y0.p() && y0.m(l0(), this.a, 0L).g) {
            return true;
        }
        return false;
    }

    public final boolean c1() {
        int k;
        wcc y0 = y0();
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
        nw8 nw8Var = this.p0;
        if (nw8Var.e != 1) {
            return;
        }
        nw8 f = nw8Var.f(null);
        if (f.a.p()) {
            i = 4;
        } else {
            i = 2;
        }
        nw8 d1 = d1(f, i);
        this.J++;
        this.l.h.a(29).b();
        z1(d1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final void d0() {
        int e;
        wcc y0 = y0();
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
        b(new ow8(f, j().b));
    }

    @Override
    public final void e0(int i) {
        B1();
    }

    public final nw8 e1(nw8 nw8Var, wcc wccVar, Pair pair) {
        boolean z;
        fd7 fd7Var;
        smc smcVar;
        dy6 dy6Var;
        List list;
        int i;
        long j;
        if (!wccVar.p() && pair == null) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        wcc wccVar2 = nw8Var.a;
        long W0 = W0(nw8Var);
        nw8 j2 = nw8Var.j(wccVar);
        if (wccVar.p()) {
            fd7 fd7Var2 = nw8.u;
            long X = ayc.X(this.r0);
            smc smcVar2 = smc.d;
            dy6 dy6Var2 = this.b;
            bw4 bw4Var = b16.b;
            nw8 c = j2.d(fd7Var2, X, X, X, 0L, smcVar2, dy6Var2, zq9.e).c(fd7Var2);
            c.q = c.s;
            return c;
        }
        Object obj = j2.b.a;
        String str = ayc.a;
        boolean equals = obj.equals(pair.first);
        if (!equals) {
            fd7Var = new fd7(pair.first);
        } else {
            fd7Var = j2.b;
        }
        long longValue = ((Long) pair.second).longValue();
        long X2 = ayc.X(W0);
        if (!wccVar2.p()) {
            X2 -= wccVar2.g(obj, this.o).e;
            if (equals && X2 - longValue == 1 && X2 == wccVar2.g(obj, this.o).d) {
                X2--;
            }
        }
        if (equals && longValue >= X2) {
            if (i == 0) {
                int b = wccVar.b(j2.k.a);
                if (b != -1 && wccVar.f(b, this.o, false).c == wccVar.g(fd7Var.a, this.o).c) {
                    return j2;
                }
                wccVar.g(fd7Var.a, this.o);
                boolean c2 = fd7Var.c();
                tcc tccVar = this.o;
                if (c2) {
                    j = tccVar.a(fd7Var.b, fd7Var.c);
                } else {
                    j = tccVar.d;
                }
                fd7 fd7Var3 = fd7Var;
                nw8 c3 = j2.d(fd7Var3, j2.s, j2.s, j2.d, j - j2.s, j2.h, j2.i, j2.j).c(fd7Var3);
                c3.q = j;
                return c3;
            }
            fd7 fd7Var4 = fd7Var;
            alf.q(!fd7Var4.c());
            long max = Math.max(0L, j2.r - (longValue - X2));
            long j3 = j2.q;
            if (j2.k.equals(j2.b)) {
                j3 = longValue + max;
            }
            nw8 d = j2.d(fd7Var4, longValue, longValue, longValue, max, j2.h, j2.i, j2.j);
            d.q = j3;
            return d;
        }
        fd7 fd7Var5 = fd7Var;
        alf.q(!fd7Var5.c());
        if (!equals) {
            smcVar = smc.d;
            dy6Var = this.b;
            bw4 bw4Var2 = b16.b;
            list = zq9.e;
        } else {
            smcVar = j2.h;
            dy6Var = j2.i;
            list = j2.j;
        }
        nw8 c4 = j2.d(fd7Var5, longValue, longValue, longValue, 0L, smcVar, dy6Var, list).c(fd7Var5);
        c4.q = longValue;
        return c4;
    }

    @Override
    public final boolean f() {
        B1();
        return this.p0.g;
    }

    @Override
    public final cnc f0() {
        B1();
        return (cnc) this.p0.i.e;
    }

    public final Pair f1(wcc wccVar, int i, long j) {
        if (wccVar.p()) {
            this.q0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.r0 = j;
            return null;
        }
        if (i == -1 || i >= wccVar.o()) {
            i = wccVar.a(this.I);
            j = ayc.n0(wccVar.m(i, this.a, 0L).k);
        }
        return wccVar.i(this.a, this.o, i, ayc.X(j));
    }

    @Override
    public final boolean g() {
        if (h() == 3 && s() && v0() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final a77 g0() {
        B1();
        return this.R;
    }

    public final void g1(int i, int i2) {
        d6b d6bVar = this.Z;
        if (i == d6bVar.a && i2 == d6bVar.b) {
            return;
        }
        this.Z = new d6b(i, i2);
        dj2 dj2Var = this.s0;
        if (dj2Var != null) {
            dj2Var.execute(new cv(this, i, i2, (byte) 7));
            return;
        }
        this.m.e(24, new lo0(i, i2, (byte) 1));
        n1(2, 14, new d6b(i, i2));
    }

    @Override
    public final long getDuration() {
        B1();
        if (m()) {
            nw8 nw8Var = this.p0;
            fd7 fd7Var = nw8Var.b;
            wcc wccVar = nw8Var.a;
            Object obj = fd7Var.a;
            tcc tccVar = this.o;
            wccVar.g(obj, tccVar);
            return ayc.n0(tccVar.a(fd7Var.b, fd7Var.c));
        }
        return z();
    }

    @Override
    public final int h() {
        B1();
        return this.p0.e;
    }

    @Override
    public final p93 h0() {
        B1();
        return this.e0;
    }

    public final void h1() {
        boolean z;
        boolean z2;
        j3e.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ayc.a + "] [" + t67.b() + "]");
        B1();
        this.y.D();
        this.z.b(false);
        this.A.c(false);
        zd4 zd4Var = this.E;
        if (zd4Var != null && Build.VERSION.SDK_INT >= 34) {
            zd4Var.a();
        }
        kc0 kc0Var = this.D;
        ((h1c) kc0Var.f).h();
        ((ae4) kc0Var.a).p0((t50) kc0Var.b);
        ke4 ke4Var = this.l;
        if (!ke4Var.d0 && ke4Var.r.getThread().isAlive()) {
            ke4Var.d0 = true;
            nw2 nw2Var = new nw2(ke4Var.I);
            ke4Var.h.c(7, nw2Var).b();
            z = nw2Var.c(ke4Var.N);
        } else {
            z = true;
        }
        if (!z) {
            this.m.e(10, new hv3((byte) 21));
        }
        this.m.d();
        this.j.h();
        yf3 yf3Var = this.u;
        nf3 nf3Var = this.s;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) yf3Var.c.b;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            eh0 eh0Var = (eh0) it.next();
            if (eh0Var.b == nf3Var) {
                eh0Var.c = true;
                copyOnWriteArrayList.remove(eh0Var);
            }
        }
        nw8 nw8Var = this.p0;
        if (nw8Var.p) {
            nw8Var = nw8Var.a();
            this.p0 = nw8Var;
        }
        nw8 d1 = d1(nw8Var, 1);
        this.p0 = d1;
        nw8 c = d1.c(d1.b);
        this.p0 = c;
        c.q = c.s;
        this.p0.r = 0L;
        nf3 nf3Var2 = this.s;
        h1c h1cVar = nf3Var2.n;
        h1cVar.getClass();
        h1cVar.f(new mg2(nf3Var2, (byte) 27));
        j1();
        Surface surface = this.U;
        if (surface != null) {
            surface.release();
            this.U = null;
        }
        this.e0 = p93.d;
        this.i0 = true;
        if (!this.p0.a.p()) {
            nw8 nw8Var2 = this.p0;
            if (nw8Var2.a.b(nw8Var2.b.a) != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Locale locale = Locale.US;
            nw8 nw8Var3 = this.p0;
            alf.p(String.format(locale, "periodUid %s not found in timeline %s with size %d", nw8Var3.b.a, nw8Var3.a.getClass().getName(), Integer.valueOf(this.p0.a.o())), z2);
        }
    }

    @Override
    public final void i() {
        V(true);
    }

    @Override
    public final void i0(e20 e20Var, boolean z) {
        B1();
        if (this.i0) {
            return;
        }
        boolean equals = Objects.equals(this.a0, e20Var);
        kl6 kl6Var = this.m;
        if (!equals) {
            this.a0 = e20Var;
            n1(1, 3, e20Var);
            kl6Var.c(20, new ay3(e20Var, (byte) 11));
        }
        this.l.h.d(this.a0, 31, z ? 1 : 0, 0).b();
        kl6Var.b();
    }

    public final nw8 i1(nw8 nw8Var, int i, int i2) {
        ArrayList arrayList;
        int Y0 = Y0(nw8Var);
        long W0 = W0(nw8Var);
        wcc wccVar = nw8Var.a;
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
        k3b k3bVar = this.O;
        int i4 = i2 - i;
        int[] iArr = k3bVar.b;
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
        this.O = new k3b(iArr2, new Random(k3bVar.a.nextLong()));
        sx8 sx8Var = new sx8(arrayList, this.O);
        nw8 e1 = e1(nw8Var, sx8Var, Z0(wccVar, sx8Var, Y0, W0));
        int i9 = e1.e;
        if (i9 != 1 && i9 != 4 && Y0 >= i && Y0 < i2) {
            if (ke4.T(this.a, this.o, this.H, this.I, nw8Var.b.a, wccVar, sx8Var) == -1) {
                e1 = d1(e1, 4);
            }
        }
        this.l.h.d(this.O, 20, i, i2).b();
        return e1;
    }

    @Override
    public final ow8 j() {
        B1();
        return this.p0.o;
    }

    @Override
    public final void j0(a77 a77Var) {
        B1();
        a77Var.getClass();
        if (a77Var.equals(this.R)) {
            return;
        }
        this.R = a77Var;
        this.m.e(15, new qd4(this, (byte) 3));
    }

    public final void j1() {
        TextureView textureView = this.X;
        ud4 ud4Var = this.w;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != ud4Var) {
                j3e.g("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.V;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(ud4Var);
            this.V = null;
        }
    }

    @Override
    public final long k() {
        B1();
        return ayc.n0(X0(this.p0));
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
            alf.f(z2);
            wcc wccVar = this.p0.a;
            if (!wccVar.p() && i >= wccVar.o()) {
                return;
            }
            nf3 nf3Var = this.s;
            if (!nf3Var.r) {
                pl Q = nf3Var.Q();
                nf3Var.r = true;
                nf3Var.V(Q, -1, new wq2(Q, (byte) 17));
            }
            this.J++;
            if (m()) {
                j3e.g("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                he4 he4Var = new he4(this.p0);
                he4Var.a(1);
                ae4 ae4Var = this.k.b;
                ae4Var.j.f(new j34(ae4Var, he4Var, (byte) 10));
                return;
            }
            nw8 nw8Var = this.p0;
            int i2 = nw8Var.e;
            if (i2 == 3 || (i2 == 4 && !wccVar.p())) {
                nw8Var = this.p0.h(2);
            }
            int l0 = l0();
            nw8 e1 = e1(nw8Var, wccVar, f1(wccVar, i, j));
            this.l.h.c(3, new je4(wccVar, i, ayc.X(j))).b();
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
        wcc y0 = y0();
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
        wcc y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        int l0 = l0();
        vcc vccVar = this.a;
        if (y0.m(l0, vccVar, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (ayc.G(vccVar.f) - vccVar.e) - Y();
    }

    @Override
    public final void n0(int i) {
        B1();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            vf vfVar = new vf(i, (byte) 4);
            kl6 kl6Var = this.m;
            kl6Var.c(8, vfVar);
            x1();
            kl6Var.b();
        }
    }

    public final void n1(int i, int i2, Object obj) {
        qj0[] qj0VarArr;
        qj0[] qj0VarArr2;
        for (qj0 qj0Var : this.g) {
            if (i == -1 || qj0Var.b == i) {
                nx8 V0 = V0(qj0Var);
                alf.q(!V0.f);
                V0.c = i2;
                alf.q(!V0.f);
                V0.d = obj;
                V0.b();
            }
        }
        for (qj0 qj0Var2 : this.h) {
            if (qj0Var2 != null && (i == -1 || qj0Var2.b == i)) {
                nx8 V02 = V0(qj0Var2);
                alf.q(!V02.f);
                V02.c = i2;
                alf.q(!V02.f);
                V02.d = obj;
                V02.b();
            }
        }
    }

    @Override
    public final long o() {
        B1();
        return ayc.n0(this.p0.r);
    }

    @Override
    public final void o0(boolean z) {
        B1();
    }

    public final void o1(nj0 nj0Var, boolean z) {
        B1();
        List singletonList = Collections.singletonList(nj0Var);
        B1();
        p1(-1, -9223372036854775807L, singletonList, z);
    }

    @Override
    public final void p(int i, long j) {
        k1(i, j, false);
    }

    @Override
    public final void p0(cx8 cx8Var) {
        boolean z;
        B1();
        cx8Var.getClass();
        kl6 kl6Var = this.m;
        if (kl6Var.j) {
            if (Thread.currentThread() == kl6Var.b) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = kl6Var.e;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            jl6 jl6Var = (jl6) it.next();
            if (jl6Var.a.equals(cx8Var)) {
                il6 il6Var = kl6Var.d;
                jl6Var.d = true;
                if (il6Var != null && jl6Var.c) {
                    jl6Var.c = false;
                    il6Var.d(jl6Var.a, jl6Var.b.f());
                }
                copyOnWriteArraySet.remove(jl6Var);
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
            rd7 rd7Var = new rd7((nj0) list.get(i3), this.q);
            arrayList2.add(rd7Var);
            arrayList.add(i3, new wd4(rd7Var.b, rd7Var.a));
        }
        this.O = this.O.a().b(0, arrayList2.size());
        sx8 sx8Var = new sx8(arrayList, this.O);
        boolean p = sx8Var.p();
        int i4 = sx8Var.g;
        if (!p && i >= i4) {
            throw new IllegalStateException();
        }
        if (z) {
            j2 = -9223372036854775807L;
            i2 = sx8Var.a(this.I);
        } else if (i == -1) {
            i2 = Y0;
            j2 = k;
        } else {
            i2 = i;
            j2 = j;
        }
        nw8 e1 = e1(this.p0, sx8Var, f1(sx8Var, i2, j2));
        int i5 = e1.e;
        if (i5 == 1) {
            i5 = 1;
        } else {
            if (!sx8Var.p()) {
                if (i2 != -1) {
                    if (i2 < i4) {
                        i5 = 2;
                    }
                }
            }
            i5 = 4;
        }
        nw8 d1 = d1(e1, i5);
        this.l.h.c(17, new fe4(arrayList2, this.O, i2, ayc.X(j2))).b();
        if (!this.p0.b.a.equals(d1.b.a) && !this.p0.a.p()) {
            z2 = true;
        } else {
            z2 = false;
        }
        z1(d1, 0, z2, 4, X0(d1), -1, false);
    }

    @Override
    public final ax8 q() {
        B1();
        return this.P;
    }

    @Override
    public final void q0(s67 s67Var) {
        N0(b16.u(s67Var));
    }

    public final void q1(jha jhaVar) {
        B1();
        if (jhaVar == null) {
            jhaVar = jha.f;
        }
        if (!this.N.equals(jhaVar)) {
            this.N = jhaVar;
            this.l.h.c(5, jhaVar).b();
        }
    }

    @Override
    public final void r(s67 s67Var, long j) {
        T(b16.u(s67Var), 0, j);
    }

    @Override
    public final void r0(List list, int i, int i2) {
        boolean z;
        ldc ldcVar;
        B1();
        boolean z2 = true;
        if (i >= 0 && i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (min - i == list.size()) {
            for (int i3 = i; i3 < min; i3++) {
                if (((wd4) arrayList.get(i3)).b.k.a((s67) list.get(i3 - i))) {
                }
            }
            this.J++;
            this.l.h.d(list, 27, i, min).b();
            for (int i4 = i; i4 < min; i4++) {
                wd4 wd4Var = (wd4) arrayList.get(i4);
                wcc wccVar = wd4Var.c;
                s67 s67Var = (s67) list.get(i4 - i);
                if (wccVar instanceof ldc) {
                    ldcVar = new ldc(((ldc) wccVar).e, s67Var);
                } else {
                    ldcVar = new ldc(wccVar, s67Var);
                }
                wd4Var.c = ldcVar;
            }
            z1(this.p0.j(new sx8(arrayList, this.O)), 0, false, 4, -9223372036854775807L, -1, false);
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
        nw8 i1 = i1(R0(this.p0, min, U0), i, min);
        z1(i1, 0, !i1.b.a.equals(this.p0.b.a), 4, X0(i1), -1, false);
    }

    public final void r1(List list) {
        B1();
        try {
            SingleInputVideoGraph$Factory.class.getConstructor(c1d.class);
            n1(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            hv3.f("Could not find required lib-effect dependencies.", e);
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

    public final void s1(u0d u0dVar) {
        B1();
        nx8 V0 = V0(this.x);
        alf.q(!V0.f);
        V0.c = (byte) 7;
        alf.q(!V0.f);
        V0.d = u0dVar;
        V0.b();
    }

    @Override
    public final void stop() {
        B1();
        w1(null);
        bw4 bw4Var = b16.b;
        this.e0 = new p93(this.p0.s, zq9.e);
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
        alf.f(z);
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i < size && i != min && i != min2) {
            wcc y0 = y0();
            this.J++;
            ayc.W(i, min, min2, arrayList);
            k3b k3bVar = this.O;
            k3bVar.getClass();
            this.O = k3bVar;
            sx8 sx8Var = new sx8(arrayList, this.O);
            nw8 nw8Var = this.p0;
            nw8 e1 = e1(nw8Var, sx8Var, Z0(y0, sx8Var, Y0(nw8Var), W0(this.p0)));
            k3b k3bVar2 = this.O;
            ke4 ke4Var = this.l;
            ke4Var.getClass();
            ke4Var.h.c(19, new ge4(i, min, min2, k3bVar2)).b();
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
        ke4 ke4Var = this.l;
        if (!ke4Var.d0 && ke4Var.r.getThread().isAlive()) {
            nw2 nw2Var = new nw2(ke4Var.I);
            ke4Var.h.c(30, new Pair(surface, nw2Var)).b();
            if (j != -9223372036854775807L) {
                z2 = nw2Var.c(j);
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
            w1(new jd4(2, new le4(3), 1003));
        }
    }

    @Override
    public final s67 u() {
        wcc y0 = y0();
        if (y0.p()) {
            return null;
        }
        return y0.m(l0(), this.a, 0L).b;
    }

    @Override
    public final boolean u0() {
        wcc y0 = y0();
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
            rd4 rd4Var = new rd4((byte) 0, z);
            kl6 kl6Var = this.m;
            kl6Var.c(9, rd4Var);
            x1();
            kl6Var.b();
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
            j3e.g("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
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
        return ayc.j(ayc.b0(b0, duration), 0, 100);
    }

    @Override
    public final void w0(List list) {
        Z(Integer.MAX_VALUE, list);
    }

    public final void w1(jd4 jd4Var) {
        nw8 nw8Var = this.p0;
        nw8 c = nw8Var.c(nw8Var.b);
        c.q = c.s;
        c.r = 0L;
        nw8 d1 = d1(c, 1);
        if (jd4Var != null) {
            d1 = d1.f(jd4Var);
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
        ax8 ax8Var = this.P;
        String str = ayc.a;
        ae4 ae4Var = this.f;
        boolean m = ae4Var.m();
        boolean c0 = ae4Var.c0();
        boolean c1 = ae4Var.c1();
        boolean b1 = ae4Var.b1();
        boolean P0 = ae4Var.P0();
        boolean u0 = ae4Var.u0();
        boolean p = ae4Var.y0().p();
        zw8 zw8Var = new zw8();
        zw8Var.a.c(this.c.a);
        boolean z7 = !m;
        zw8Var.a(4, z7);
        boolean z8 = false;
        if (c0 && !m) {
            z = true;
        } else {
            z = false;
        }
        zw8Var.a(5, z);
        if (c1 && !m) {
            z2 = true;
        } else {
            z2 = false;
        }
        zw8Var.a(6, z2);
        if (!p && ((c1 || !P0 || c0) && !m)) {
            z3 = true;
        } else {
            z3 = false;
        }
        zw8Var.a(7, z3);
        if (b1 && !m) {
            z4 = true;
        } else {
            z4 = false;
        }
        zw8Var.a(8, z4);
        if (!p && ((b1 || (P0 && u0)) && !m)) {
            z5 = true;
        } else {
            z5 = false;
        }
        zw8Var.a(9, z5);
        zw8Var.a(10, z7);
        if (c0 && !m) {
            z6 = true;
        } else {
            z6 = false;
        }
        zw8Var.a(11, z6);
        if (c0 && !m) {
            z8 = true;
        }
        zw8Var.a(12, z8);
        ax8 b = zw8Var.b();
        this.P = b;
        if (!b.equals(ax8Var)) {
            this.m.c(13, new qd4(this, (byte) 2));
        }
    }

    @Override
    public final void y(cx8 cx8Var) {
        cx8Var.getClass();
        this.m.a(cx8Var);
    }

    @Override
    public final wcc y0() {
        B1();
        return this.p0.a;
    }

    public final void y1(int i, boolean z) {
        int i2;
        nw8 nw8Var = this.p0;
        int i3 = nw8Var.n;
        if (i3 == 1 && !z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (nw8Var.l == z && i3 == i2 && nw8Var.m == i) {
            return;
        }
        this.J++;
        if (nw8Var.p) {
            nw8Var = nw8Var.a();
        }
        nw8 e = nw8Var.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, (i2 << 4) | i).b();
        z1(e, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override
    public final long z() {
        wcc y0 = y0();
        if (y0.p()) {
            return -9223372036854775807L;
        }
        return ayc.n0(y0.m(l0(), this.a, 0L).l);
    }

    @Override
    public final boolean z0() {
        B1();
        return false;
    }

    public final void z1(final nw8 nw8Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        Pair pair;
        int i5;
        s67 s67Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        boolean z4;
        int i10;
        int i11;
        Object obj;
        s67 s67Var2;
        Object obj2;
        long j2;
        long j3;
        long j4;
        long a1;
        Object obj3;
        s67 s67Var3;
        Object obj4;
        long j5;
        boolean z5;
        nw8 nw8Var2 = this.p0;
        this.p0 = nw8Var;
        if (!nw8Var.a.p()) {
            if (nw8Var.a.b(nw8Var.b.a) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            alf.p(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", nw8Var.b.a, nw8Var.a.getClass().getName(), Integer.valueOf(nw8Var.a.o())), z5);
        }
        boolean equals = nw8Var2.a.equals(nw8Var.a);
        vcc vccVar = this.a;
        tcc tccVar = this.o;
        wcc wccVar = nw8Var2.a;
        fd7 fd7Var = nw8Var2.b;
        wcc wccVar2 = nw8Var.a;
        fd7 fd7Var2 = nw8Var.b;
        if (wccVar2.p() && wccVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i4 = 0;
        } else {
            i4 = 0;
            if (wccVar2.p() != wccVar.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (!wccVar.m(wccVar.g(fd7Var.a, tccVar).c, vccVar, 0L).a.equals(wccVar2.m(wccVar2.g(fd7Var2.a, tccVar).c, vccVar, 0L).a)) {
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
                    w5c.e();
                    return;
                }
            } else if (z && i2 == 0 && fd7Var.d < fd7Var2.d) {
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
            if (!nw8Var.a.p()) {
                s67Var = nw8Var.a.m(nw8Var.a.g(nw8Var.b.a, this.o).c, this.a, 0L).b;
            } else {
                s67Var = null;
            }
            this.o0 = a77.M;
        } else {
            s67Var = null;
        }
        if (booleanValue || !nw8Var2.j.equals(nw8Var.j)) {
            y67 a = this.o0.a();
            List list = nw8Var.j;
            for (int i12 = i4; i12 < list.size(); i12++) {
                qt7 qt7Var = (qt7) list.get(i12);
                int i13 = i4;
                while (true) {
                    ot7[] ot7VarArr = qt7Var.a;
                    if (i13 < ot7VarArr.length) {
                        ot7VarArr[i13].b(a);
                        i13++;
                    }
                }
            }
            this.o0 = new a77(a);
        }
        a77 S0 = S0();
        boolean equals2 = S0.equals(this.Q);
        this.Q = S0;
        if (nw8Var2.l != nw8Var.l) {
            i6 = 1;
        } else {
            i6 = i4;
        }
        if (nw8Var2.e != nw8Var.e) {
            i7 = 1;
        } else {
            i7 = i4;
        }
        if (i7 != 0 || i6 != 0) {
            A1();
        }
        if (nw8Var2.g != nw8Var.g) {
            i8 = 1;
        } else {
            i8 = i4;
        }
        if (!equals) {
            this.m.c(i4, new t71(nw8Var, i));
        }
        if (z) {
            tcc tccVar2 = new tcc();
            if (!nw8Var2.a.p()) {
                Object obj5 = nw8Var2.b.a;
                nw8Var2.a.g(obj5, tccVar2);
                int i14 = tccVar2.c;
                int b = nw8Var2.a.b(obj5);
                i9 = i6;
                z3 = equals2;
                z4 = booleanValue;
                obj = nw8Var2.a.m(i14, this.a, 0L).a;
                s67Var2 = this.a.b;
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
                s67Var2 = null;
                obj2 = null;
            }
            fd7 fd7Var3 = nw8Var2.b;
            if (i2 == 0) {
                boolean c = fd7Var3.c();
                fd7 fd7Var4 = nw8Var2.b;
                if (c) {
                    j4 = tccVar2.a(fd7Var4.b, fd7Var4.c);
                    a1 = a1(nw8Var2);
                } else if (fd7Var4.e != -1) {
                    j4 = a1(this.p0);
                    a1 = j4;
                } else {
                    j2 = tccVar2.e;
                    j3 = tccVar2.d;
                    j4 = j2 + j3;
                    a1 = j4;
                }
            } else if (fd7Var3.c()) {
                j4 = nw8Var2.s;
                a1 = a1(nw8Var2);
            } else {
                j2 = tccVar2.e;
                j3 = nw8Var2.s;
                j4 = j2 + j3;
                a1 = j4;
            }
            long n0 = ayc.n0(j4);
            long n02 = ayc.n0(a1);
            fd7 fd7Var5 = nw8Var2.b;
            dx8 dx8Var = new dx8(obj, i10, s67Var2, obj2, i11, n0, n02, fd7Var5.b, fd7Var5.c);
            vcc vccVar2 = this.a;
            int l0 = l0();
            int A = A();
            if (!this.p0.a.p()) {
                nw8 nw8Var3 = this.p0;
                Object obj6 = nw8Var3.b.a;
                nw8Var3.a.g(obj6, this.o);
                A = this.p0.a.b(obj6);
                Object obj7 = this.p0.a.m(l0, vccVar2, 0L).a;
                s67Var3 = vccVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            } else {
                obj3 = null;
                s67Var3 = null;
                obj4 = null;
            }
            int i15 = A;
            long n03 = ayc.n0(j);
            if (this.p0.b.c()) {
                j5 = ayc.n0(a1(this.p0));
            } else {
                j5 = n03;
            }
            fd7 fd7Var6 = this.p0.b;
            this.m.c(11, new sd4(i2, dx8Var, new dx8(obj3, l0, s67Var3, obj4, i15, n03, j5, fd7Var6.b, fd7Var6.c)));
        } else {
            i9 = i6;
            z3 = equals2;
            z4 = booleanValue;
        }
        if (z4) {
            this.m.c(1, new ri(s67Var, intValue, (byte) 8));
        }
        if (nw8Var2.f != nw8Var.f) {
            this.m.c(10, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
            if (nw8Var.f != null) {
                this.m.c(10, new hl6() {
                    @Override
                    public final void invoke(Object obj8) {
                        byte b2 = r2;
                        nw8 nw8Var4 = nw8Var;
                        cx8 cx8Var = (cx8) obj8;
                        switch (b2) {
                            case 0:
                                cx8Var.e(nw8Var4.g);
                                cx8Var.p(nw8Var4.g);
                                return;
                            case 1:
                                cx8Var.I(nw8Var4.e, nw8Var4.l);
                                return;
                            case 2:
                                cx8Var.u(nw8Var4.e);
                                return;
                            case 3:
                                cx8Var.q(nw8Var4.m, nw8Var4.l);
                                return;
                            case 4:
                                cx8Var.c(nw8Var4.n);
                                return;
                            case 5:
                                cx8Var.P(nw8Var4.m());
                                return;
                            case 6:
                                cx8Var.K(nw8Var4.o);
                                return;
                            case 7:
                                cx8Var.F(nw8Var4.f);
                                return;
                            case 8:
                                cx8Var.G(nw8Var4.f);
                                return;
                            default:
                                cx8Var.A((cnc) nw8Var4.i.e);
                                return;
                        }
                    }
                });
            }
        }
        dy6 dy6Var = nw8Var2.i;
        dy6 dy6Var2 = nw8Var.i;
        if (dy6Var != dy6Var2) {
            kj3 kj3Var = this.i;
            kj3Var.getClass();
            kj3Var.c = (y35) dy6Var2.f;
            this.m.c(2, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!z3) {
            this.m.c(14, new ay3(this.Q, (byte) 10));
        }
        if (i8 != 0) {
            this.m.c(3, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0 || i9 != 0) {
            this.m.c(-1, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i7 != 0) {
            this.m.c(4, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (i9 != 0 || nw8Var2.m != nw8Var.m) {
            this.m.c(5, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (nw8Var2.n != nw8Var.n) {
            this.m.c(6, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (nw8Var2.m() != nw8Var.m()) {
            this.m.c(7, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        if (!nw8Var2.o.equals(nw8Var.o)) {
            this.m.c(12, new hl6() {
                @Override
                public final void invoke(Object obj8) {
                    byte b2 = r2;
                    nw8 nw8Var4 = nw8Var;
                    cx8 cx8Var = (cx8) obj8;
                    switch (b2) {
                        case 0:
                            cx8Var.e(nw8Var4.g);
                            cx8Var.p(nw8Var4.g);
                            return;
                        case 1:
                            cx8Var.I(nw8Var4.e, nw8Var4.l);
                            return;
                        case 2:
                            cx8Var.u(nw8Var4.e);
                            return;
                        case 3:
                            cx8Var.q(nw8Var4.m, nw8Var4.l);
                            return;
                        case 4:
                            cx8Var.c(nw8Var4.n);
                            return;
                        case 5:
                            cx8Var.P(nw8Var4.m());
                            return;
                        case 6:
                            cx8Var.K(nw8Var4.o);
                            return;
                        case 7:
                            cx8Var.F(nw8Var4.f);
                            return;
                        case 8:
                            cx8Var.G(nw8Var4.f);
                            return;
                        default:
                            cx8Var.A((cnc) nw8Var4.i.e);
                            return;
                    }
                }
            });
        }
        x1();
        this.m.b();
        if (nw8Var2.p != nw8Var.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((ud4) it.next()).a.A1();
            }
        }
    }
}
