package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class db3 implements v50 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public sc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final oh2 b;
    public boolean b0;
    public final ij1 c;
    public long c0;
    public final fdf d;
    public long d0;
    public final e0f e;
    public Handler e0;
    public final e0f f;
    public final wd9 g;
    public final ArrayDeque h;
    public byte i;
    public bb3 j;
    public final yz0 k;
    public final yz0 l;
    public sl8 m;
    public s50 n;
    public xh2 o;
    public xh2 p;
    public g40 q;
    public p20 r;
    public ab3 s;
    public i60 t;
    public i10 u;
    public cb3 v;
    public cb3 w;
    public xk8 x;
    public boolean y;
    public long z;

    public db3(y40 y40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) y40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = i10.i;
        this.b = (oh2) y40Var.d;
        this.i = (byte) 0;
        this.r = (k60) y40Var.f;
        ?? xg0Var = new xg0();
        this.c = xg0Var;
        ?? xg0Var2 = new xg0();
        xg0Var2.m = pjf.b;
        this.d = xg0Var2;
        this.e = new e0f((byte) 1);
        this.f = new e0f((byte) 0);
        this.g = vr5.v(xg0Var2, xg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        xk8 xk8Var = xk8.d;
        this.w = new cb3(xk8Var, 0L, 0L);
        this.x = xk8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new yz0(this);
        this.l = new yz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(sc0 sc0Var) {
        if (this.V.equals(sc0Var)) {
            return;
        }
        sc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = sc0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.B(java.nio.ByteBuffer):void");
    }

    public final void C(xk8 xk8Var) {
        if (E()) {
            this.x = xk8Var;
            x();
            return;
        }
        xk8 xk8Var2 = new xk8(pjf.i(xk8Var.a, 0.1f, 8.0f), pjf.i(xk8Var.b, 0.1f, 8.0f));
        this.x = xk8Var2;
        cb3 cb3Var = new cb3(xk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = cb3Var;
        } else {
            this.w = cb3Var;
        }
    }

    public final void D(long j) {
        long j2;
        xh2 xh2Var = this.p;
        this.q = (g40) xh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((zye) xh2Var.g) != zye.a && xh2Var.h != null) {
                wye wyeVar = new wye();
                xh2 xh2Var2 = this.p;
                ((zye) xh2Var2.g).g(xh2Var2.h, wyeVar);
                j2 += wyeVar.e;
            }
        }
        g40 g40Var = this.q;
        i40 i40Var = new i40((byte) 0);
        xh2 xh2Var3 = this.p;
        i40Var.b = (zye) xh2Var3.g;
        i40Var.c = xh2Var3.h;
        i40Var.a = j2;
        g40Var.b(i40Var.a());
    }

    public final boolean E() {
        xh2 xh2Var = this.p;
        if (xh2Var != null && ((o20) xh2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        xk8 xk8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        oh2 oh2Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((qq4) this.p.c).Q;
                xk8Var = this.x;
                lra lraVar = (lra) oh2Var.d;
                float f = xk8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.f(z);
                if (lraVar.d != f) {
                    lraVar.d = f;
                    lraVar.j = true;
                }
                float f2 = xk8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a7i.f(z2);
                if (lraVar.e != f2) {
                    lraVar.e = f2;
                    lraVar.j = true;
                }
            } else {
                xk8Var = xk8.d;
            }
            this.x = xk8Var;
        } else {
            xk8Var = xk8.d;
        }
        xk8 xk8Var2 = xk8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((qq4) this.p.c).Q;
            z3 = this.y;
            ((xna) oh2Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new cb3(xk8Var2, Math.max(0L, j), pjf.e0(((o20) this.p.e).b, l())));
        D(j);
        s50 s50Var = this.n;
        if (s50Var != null) {
            s50Var.h(this.y);
        }
    }

    public final i60 b(o20 o20Var) {
        try {
            return ((k60) this.r).a(o20Var);
        } catch (m20 e) {
            r50 r50Var = new r50(o20Var.b, o20Var.c, o20Var.a, o20Var.f, (qq4) this.p.c, o20Var.e, e);
            s50 s50Var = this.n;
            if (s50Var != null) {
                s50Var.V0(r50Var);
            }
            throw r50Var;
        }
    }

    public final void c(p50 p50Var) {
        int i;
        int i2;
        g40 g40Var;
        qq4 qq4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            ab3 ab3Var = new ab3(this);
            this.s = ab3Var;
            k60 k60Var = (k60) this.r;
            k60Var.f();
            pb6 pb6Var = k60Var.e;
            if (pb6Var == null) {
                pb6Var = new pb6(Thread.currentThread());
                k60Var.e = pb6Var;
            }
            pb6Var.a(ab3Var);
        }
        qq4 qq4Var2 = p50Var.a;
        String str = qq4Var2.t;
        int i3 = qq4Var2.N;
        int i4 = qq4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            a7i.f(pjf.P(i4));
            int w = pjf.w(i4) * i3;
            ?? pr5Var = new pr5(4);
            pr5Var.d(this.g);
            pr5Var.c(this.e);
            pr5Var.f((l40[]) this.b.b);
            g40 g40Var2 = new g40(pr5Var.g());
            if (g40Var2.equals(this.q)) {
                g40Var2 = this.q;
            }
            int i6 = qq4Var2.R;
            int i7 = qq4Var2.S;
            fdf fdfVar = this.d;
            fdfVar.i = i6;
            fdfVar.j = i7;
            this.c.i = p50Var.b;
            try {
                h40 a = g40Var2.a(new h40(qq4Var2));
                int i8 = a.b;
                int i9 = a.c;
                pq4 a2 = qq4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = qq4Var2.O;
                }
                a2.N = i5;
                qq4 qq4Var3 = new qq4(a2);
                int w2 = pjf.w(i9) * i8;
                i = w;
                i2 = w2;
                g40Var = g40Var2;
                qq4Var = qq4Var3;
            } catch (k40 e) {
                throw new q50(e, qq4Var2);
            }
        } else {
            mp4 mp4Var = vr5.b;
            i = -1;
            i2 = -1;
            g40Var = new g40(wd9.e);
            qq4Var = qq4Var2;
        }
        k20 i10 = i(qq4Var);
        qq4 qq4Var4 = (qq4) i10.a;
        try {
            o20 c = ((k60) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    zye zyeVar = p50Var.c;
                    k37 k37Var = p50Var.d;
                    if (k37Var != null) {
                        obj = k37Var.a;
                    } else {
                        obj = null;
                    }
                    xh2 xh2Var = new xh2(qq4Var2, qq4Var, i, i2, c, g40Var, zyeVar, obj);
                    if (p()) {
                        this.o = xh2Var;
                        return;
                    } else {
                        this.p = xh2Var;
                        return;
                    }
                }
                throw new q50(qq4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new q50(qq4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (j20 e2) {
            throw new q50(e2, qq4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.d(long):void");
    }

    public final boolean e() {
        ByteBuffer byteBuffer;
        if (!this.q.f()) {
            d(Long.MIN_VALUE);
            if (this.N != null) {
                return false;
            }
            return true;
        }
        this.q.h();
        u(Long.MIN_VALUE);
        if (!this.q.e() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        d60 d60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new cb3(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            D(-9223372036854775807L);
            this.j = null;
            xh2 xh2Var = this.o;
            if (xh2Var != null) {
                this.p = xh2Var;
                this.o = null;
            }
            i60 i60Var = this.t;
            if (i60Var.e.d.getPlayState() == 3) {
                i60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && i60Var.c()) {
                h60 h60Var = i60Var.h;
                h60Var.getClass();
                h60Var.a();
            }
            if (i >= 24 && (d60Var = i60Var.d) != null) {
                d60Var.b();
                i60Var.d = null;
            }
            AudioTrack audioTrack = i60Var.a;
            pb6 pb6Var = i60Var.i;
            Handler r = pjf.r(null);
            synchronized (i60.s) {
                ScheduledExecutorService scheduledExecutorService = i60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new yr2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    i60.t = scheduledExecutorService;
                }
                i60.u++;
                scheduledExecutorService.schedule(new ft6(audioTrack, r, pb6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        yz0 yz0Var = this.l;
        yz0Var.c = null;
        yz0Var.a = -9223372036854775807L;
        yz0Var.b = -9223372036854775807L;
        yz0 yz0Var2 = this.k;
        yz0Var2.c = null;
        yz0Var2.a = -9223372036854775807L;
        yz0Var2.b = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final long g() {
        boolean z;
        if (!p()) {
            return -9223372036854775807L;
        }
        if (this.p.d()) {
            return pjf.e0(((o20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = lwh.b(((o20) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return pjf.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        kra kraVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), pjf.e0(((o20) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((cb3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (cb3) arrayDeque.remove();
            }
            cb3 cb3Var = this.w;
            long j2 = min - cb3Var.c;
            long F = pjf.F(j2, cb3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            oh2 oh2Var = this.b;
            if (isEmpty) {
                lra lraVar = (lra) oh2Var.d;
                if (lraVar.isActive()) {
                    if (lraVar.o >= 1024) {
                        long j3 = lraVar.n;
                        lraVar.k.getClass();
                        long o = j3 - (kraVar.i.o() * (kraVar.j * kraVar.b));
                        int i = lraVar.i.a;
                        int i2 = lraVar.h.a;
                        long j4 = lraVar.o;
                        if (i == i2) {
                            j2 = pjf.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = pjf.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (lraVar.d * j2);
                    }
                }
                cb3 cb3Var2 = this.w;
                j = cb3Var2.b + j2;
                cb3Var2.d = j2 - F;
            } else {
                cb3 cb3Var3 = this.w;
                j = cb3Var3.b + F + cb3Var3.d;
            }
            long j5 = ((xna) oh2Var.c).l;
            long e0 = pjf.e0(((o20) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = pjf.e0(((o20) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new p92(this, (byte) 29), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final k20 i(qq4 qq4Var) {
        ?? obj = new Object();
        obj.a = qq4Var;
        obj.b = i10.i;
        boolean z = false;
        obj.e = 0;
        obj.f = -1;
        obj.b = this.u;
        if (this.i != 0) {
            z = true;
        }
        obj.d = z;
        obj.c = this.W;
        obj.e = this.T;
        obj.g = this.Y;
        obj.f = this.X;
        ?? obj2 = new Object();
        obj2.a = (qq4) obj.a;
        obj2.b = (i10) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(qq4 qq4Var) {
        boolean z;
        if (pjf.P(qq4Var.Q) && qq4Var.Q != 2) {
            pq4 a = qq4Var.a();
            a.P = 2;
            qq4Var = new qq4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((k60) this.r).b(i(qq4Var)).d;
        if (b != 1) {
            if (b != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long l() {
        if (this.p.d()) {
            long j = this.B;
            long j2 = this.p.b;
            return ((j + j2) - 1) / j2;
        }
        return this.C;
    }

    public final boolean m(long r19, int r21, java.nio.ByteBuffer r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                i60 i60Var = this.t;
                i60Var.getClass();
                if (l > pjf.s(i60Var.a.getSampleRate(), a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        int b;
        i60 i60Var;
        boolean z;
        yz0 yz0Var = this.k;
        boolean z2 = false;
        if (((Exception) yz0Var.c) != null) {
            ((k60) ((db3) yz0Var.d).r).getClass();
            synchronized (i60.s) {
                if (i60.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < yz0Var.b) {
                return false;
            }
        }
        try {
            i60Var = b((o20) this.p.e);
        } catch (r50 e) {
            o20 o20Var = (o20) this.p.e;
            int i = o20Var.f;
            boolean P = pjf.P(o20Var.a);
            xh2 xh2Var = this.p;
            if (P) {
                b = ((o20) xh2Var.e).b * xh2Var.b;
            } else {
                int i2 = ((qq4) xh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = lwh.b(((o20) xh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            o20 o20Var2 = (o20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(o20Var2.b, o20Var2.c, o20Var2.a));
            int i3 = this.p.b;
            if (i3 == -1) {
                i3 = 1;
            }
            while (i > max) {
                i = Math.max(max, i / 2);
                int i4 = i % i3;
                if (i4 != 0) {
                    i = (i3 - i4) + i;
                }
                n20 a = ((o20) this.p.e).a();
                a.f = i;
                o20 o20Var3 = new o20(a);
                try {
                    i60 b2 = b(o20Var3);
                    this.p = this.p.c(o20Var3);
                    i60Var = b2;
                } catch (r50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((o20) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = i60Var;
        bb3 bb3Var = new bb3(this, (o20) this.p.e);
        this.j = bb3Var;
        i60Var.i.a(bb3Var);
        if (this.t.c()) {
            xh2 xh2Var2 = this.p;
            if (((o20) xh2Var2.e).k) {
                i60 i60Var2 = this.t;
                qq4 qq4Var = (qq4) xh2Var2.c;
                i60Var2.d(qq4Var.R, qq4Var.S);
            }
        }
        sl8 sl8Var = this.m;
        if (sl8Var != null) {
            this.t.f(sl8Var);
        }
        if (p()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        if (audioSessionId != this.T) {
            z2 = true;
        }
        this.T = audioSessionId;
        s50 s50Var = this.n;
        if (s50Var != null) {
            Object obj = this.p.e;
            s50Var.A0(new ojh((byte) 14));
            if (z2) {
                this.U = true;
                xh2 xh2Var3 = this.p;
                n20 a2 = ((o20) xh2Var3.e).a();
                a2.h = this.T;
                this.p = xh2Var3.c(new o20(a2));
                xh2 xh2Var4 = this.o;
                if (xh2Var4 != null) {
                    n20 a3 = ((o20) xh2Var4.e).a();
                    a3.h = this.T;
                    this.o = xh2Var4.c(new o20(a3));
                }
                this.n.d(this.T);
            }
        }
        return true;
    }

    public final boolean p() {
        if (this.t != null) {
            return true;
        }
        return false;
    }

    public final void q() {
        this.R = false;
        if (p()) {
            i60 i60Var = this.t;
            l60 l60Var = i60Var.e;
            l60Var.e();
            if (l60Var.u == -9223372036854775807L) {
                l60Var.h.a(0);
            }
            l60Var.w = l60Var.a();
            if (!i60Var.j || i60Var.c()) {
                i60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            i60 i60Var = this.t;
            l60 l60Var = i60Var.e;
            if (l60Var.u != -9223372036854775807L) {
                l60Var.b.getClass();
                l60Var.u = pjf.X(SystemClock.elapsedRealtime());
            }
            l60Var.j = pjf.e0(l60Var.e, l60Var.a());
            l60Var.h.a(0);
            if (!i60Var.j || i60Var.c()) {
                i60Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            i60 i60Var = this.t;
            if (!i60Var.j) {
                i60Var.j = true;
                l60 l60Var = i60Var.e;
                long b = i60Var.b();
                l60Var.w = l60Var.a();
                l60Var.b.getClass();
                l60Var.u = pjf.X(SystemClock.elapsedRealtime());
                l60Var.x = b;
                i60Var.a.stop();
                i60Var.o = 0;
            }
        }
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.u(long):void");
    }

    public final void v() {
        xh2 xh2Var = this.p;
        if (xh2Var != null) {
            xh2 xh2Var2 = this.o;
            if (xh2Var2 != null) {
                this.p = xh2Var2;
                this.o = null;
                xh2Var = xh2Var2;
            }
            try {
                this.p = this.p.c(((k60) this.r).c(i((qq4) xh2Var.d)));
            } catch (j20 e) {
                qba.p(new q50(e, (qq4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mp4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((l40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        g40 g40Var = this.q;
        if (g40Var != null) {
            g40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            i60 i60Var = this.t;
            xk8 xk8Var = this.x;
            AudioTrack audioTrack = i60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(pjf.i(xk8Var.a, 0.1f, 8.0f)).setPitch(pjf.i(xk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                log.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            l60 l60Var = i60Var.e;
            l60Var.i = audioTrack.getPlaybackParams().getSpeed();
            l60Var.h.a(0);
            l60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new xk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(p20 p20Var) {
        if (p20Var.equals(this.r)) {
            return;
        }
        ((k60) this.r).d();
        this.r = p20Var;
        ab3 ab3Var = this.s;
        if (ab3Var != null) {
            k60 k60Var = (k60) p20Var;
            k60Var.f();
            pb6 pb6Var = k60Var.e;
            if (pb6Var == null) {
                pb6Var = new pb6(Thread.currentThread());
                k60Var.e = pb6Var;
            }
            pb6Var.a(ab3Var);
        }
        v();
    }

    public final void z(int i) {
        boolean z = false;
        if (this.U) {
            if (this.T == i) {
                this.U = false;
            } else {
                return;
            }
        }
        if (this.T != i) {
            this.T = i;
            if (i != 0) {
                z = true;
            }
            this.S = z;
            v();
        }
    }
}
