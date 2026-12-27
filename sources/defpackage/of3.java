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
public final class of3 implements p60 {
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
    public nd0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final t63 b;
    public boolean b0;
    public final jl1 c;
    public long c0;
    public final oae d;
    public long d0;
    public final gxd e;
    public Handler e0;
    public final gxd f;
    public final tq9 g;
    public final ArrayDeque h;
    public byte i;
    public mf3 j;
    public final k11 k;
    public final k11 l;
    public ex8 m;
    public m60 n;
    public vl2 o;
    public vl2 p;
    public a50 q;
    public j30 r;
    public lf3 s;
    public c70 t;
    public c20 u;
    public nf3 v;
    public nf3 w;
    public jw8 x;
    public boolean y;
    public long z;

    public of3(s50 s50Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) s50Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = c20.i;
        this.b = (t63) s50Var.d;
        this.i = (byte) 0;
        this.r = (e70) s50Var.f;
        ?? wh0Var = new wh0();
        this.c = wh0Var;
        ?? wh0Var2 = new wh0();
        wh0Var2.m = ghe.b;
        this.d = wh0Var2;
        this.e = new gxd((byte) 1);
        this.f = new gxd((byte) 0);
        this.g = t06.v(wh0Var2, wh0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        jw8 jw8Var = jw8.d;
        this.w = new nf3(jw8Var, 0L, 0L);
        this.x = jw8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new k11(this);
        this.l = new k11(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(nd0 nd0Var) {
        if (this.V.equals(nd0Var)) {
            return;
        }
        nd0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = nd0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of3.B(java.nio.ByteBuffer):void");
    }

    public final void C(jw8 jw8Var) {
        if (E()) {
            this.x = jw8Var;
            x();
            return;
        }
        jw8 jw8Var2 = new jw8(ghe.i(jw8Var.a, 0.1f, 8.0f), ghe.i(jw8Var.b, 0.1f, 8.0f));
        this.x = jw8Var2;
        nf3 nf3Var = new nf3(jw8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = nf3Var;
        } else {
            this.w = nf3Var;
        }
    }

    public final void D(long j) {
        long j2;
        vl2 vl2Var = this.p;
        this.q = (a50) vl2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((awd) vl2Var.g) != awd.a && vl2Var.h != null) {
                xvd xvdVar = new xvd();
                vl2 vl2Var2 = this.p;
                ((awd) vl2Var2.g).g(vl2Var2.h, xvdVar);
                j2 += xvdVar.e;
            }
        }
        a50 a50Var = this.q;
        c50 c50Var = new c50((byte) 0);
        vl2 vl2Var3 = this.p;
        c50Var.b = (awd) vl2Var3.g;
        c50Var.c = vl2Var3.h;
        c50Var.a = j2;
        a50Var.b(c50Var.a());
    }

    public final boolean E() {
        vl2 vl2Var = this.p;
        if (vl2Var != null && ((i30) vl2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        jw8 jw8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        t63 t63Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((cx4) this.p.c).Q;
                jw8Var = this.x;
                k7b k7bVar = (k7b) t63Var.d;
                float f = jw8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                i4h.f(z);
                if (k7bVar.d != f) {
                    k7bVar.d = f;
                    k7bVar.j = true;
                }
                float f2 = jw8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i4h.f(z2);
                if (k7bVar.e != f2) {
                    k7bVar.e = f2;
                    k7bVar.j = true;
                }
            } else {
                jw8Var = jw8.d;
            }
            this.x = jw8Var;
        } else {
            jw8Var = jw8.d;
        }
        jw8 jw8Var2 = jw8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((cx4) this.p.c).Q;
            z3 = this.y;
            ((t3b) t63Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new nf3(jw8Var2, Math.max(0L, j), ghe.e0(((i30) this.p.e).b, l())));
        D(j);
        m60 m60Var = this.n;
        if (m60Var != null) {
            m60Var.k(this.y);
        }
    }

    public final c70 b(i30 i30Var) {
        try {
            return ((e70) this.r).a(i30Var);
        } catch (g30 e) {
            l60 l60Var = new l60(i30Var.b, i30Var.c, i30Var.a, i30Var.f, (cx4) this.p.c, i30Var.e, e);
            m60 m60Var = this.n;
            if (m60Var != null) {
                m60Var.n0(l60Var);
            }
            throw l60Var;
        }
    }

    public final void c(j60 j60Var) {
        int i;
        int i2;
        a50 a50Var;
        cx4 cx4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            lf3 lf3Var = new lf3(this);
            this.s = lf3Var;
            e70 e70Var = (e70) this.r;
            e70Var.f();
            el6 el6Var = e70Var.e;
            if (el6Var == null) {
                el6Var = new el6(Thread.currentThread());
                e70Var.e = el6Var;
            }
            el6Var.a(lf3Var);
        }
        cx4 cx4Var2 = j60Var.a;
        String str = cx4Var2.t;
        int i3 = cx4Var2.N;
        int i4 = cx4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            i4h.f(ghe.P(i4));
            int w = ghe.w(i4) * i3;
            ?? m06Var = new m06(4);
            m06Var.d(this.g);
            m06Var.c(this.e);
            m06Var.f((f50[]) this.b.b);
            a50 a50Var2 = new a50(m06Var.g());
            if (a50Var2.equals(this.q)) {
                a50Var2 = this.q;
            }
            int i6 = cx4Var2.R;
            int i7 = cx4Var2.S;
            oae oaeVar = this.d;
            oaeVar.i = i6;
            oaeVar.j = i7;
            this.c.i = j60Var.b;
            try {
                b50 a = a50Var2.a(new b50(cx4Var2));
                int i8 = a.b;
                int i9 = a.c;
                bx4 a2 = cx4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = cx4Var2.O;
                }
                a2.N = i5;
                cx4 cx4Var3 = new cx4(a2);
                int w2 = ghe.w(i9) * i8;
                i = w;
                i2 = w2;
                a50Var = a50Var2;
                cx4Var = cx4Var3;
            } catch (e50 e) {
                throw new k60(e, cx4Var2);
            }
        } else {
            vv4 vv4Var = t06.b;
            i = -1;
            i2 = -1;
            a50Var = new a50(tq9.e);
            cx4Var = cx4Var2;
        }
        e30 i10 = i(cx4Var);
        cx4 cx4Var4 = (cx4) i10.a;
        try {
            i30 c = ((e70) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    awd awdVar = j60Var.c;
                    xc7 xc7Var = j60Var.d;
                    if (xc7Var != null) {
                        obj = xc7Var.a;
                    } else {
                        obj = null;
                    }
                    vl2 vl2Var = new vl2(cx4Var2, cx4Var, i, i2, c, a50Var, awdVar, obj);
                    if (p()) {
                        this.o = vl2Var;
                        return;
                    } else {
                        this.p = vl2Var;
                        return;
                    }
                }
                throw new k60(cx4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new k60(cx4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (d30 e2) {
            throw new k60(e2, cx4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of3.d(long):void");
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
        x60 x60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new nf3(this.x, 0L, 0L);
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
            vl2 vl2Var = this.o;
            if (vl2Var != null) {
                this.p = vl2Var;
                this.o = null;
            }
            c70 c70Var = this.t;
            if (c70Var.e.d.getPlayState() == 3) {
                c70Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && c70Var.c()) {
                b70 b70Var = c70Var.h;
                b70Var.getClass();
                b70Var.a();
            }
            if (i >= 24 && (x60Var = c70Var.d) != null) {
                x60Var.b();
                c70Var.d = null;
            }
            AudioTrack audioTrack = c70Var.a;
            el6 el6Var = c70Var.i;
            Handler r = ghe.r(null);
            synchronized (c70.s) {
                ScheduledExecutorService scheduledExecutorService = c70.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new cw2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    c70.t = scheduledExecutorService;
                }
                c70.u++;
                scheduledExecutorService.schedule(new h57(audioTrack, r, el6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        k11 k11Var = this.l;
        k11Var.c = null;
        k11Var.a = -9223372036854775807L;
        k11Var.b = -9223372036854775807L;
        k11 k11Var2 = this.k;
        k11Var2.c = null;
        k11Var2.a = -9223372036854775807L;
        k11Var2.b = -9223372036854775807L;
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
            return ghe.e0(((i30) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = etg.b(((i30) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        return ghe.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        j7b j7bVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), ghe.e0(((i30) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((nf3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (nf3) arrayDeque.remove();
            }
            nf3 nf3Var = this.w;
            long j2 = min - nf3Var.c;
            long F = ghe.F(j2, nf3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            t63 t63Var = this.b;
            if (isEmpty) {
                k7b k7bVar = (k7b) t63Var.d;
                if (k7bVar.isActive()) {
                    if (k7bVar.o >= 1024) {
                        long j3 = k7bVar.n;
                        k7bVar.k.getClass();
                        long o = j3 - (j7bVar.i.o() * (j7bVar.j * j7bVar.b));
                        int i = k7bVar.i.a;
                        int i2 = k7bVar.h.a;
                        long j4 = k7bVar.o;
                        if (i == i2) {
                            j2 = ghe.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = ghe.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (k7bVar.d * j2);
                    }
                }
                nf3 nf3Var2 = this.w;
                j = nf3Var2.b + j2;
                nf3Var2.d = j2 - F;
            } else {
                nf3 nf3Var3 = this.w;
                j = nf3Var3.b + F + nf3Var3.d;
            }
            long j5 = ((t3b) t63Var.c).l;
            long e0 = ghe.e0(((i30) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = ghe.e0(((i30) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new xc2(this, (byte) 29), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final e30 i(cx4 cx4Var) {
        ?? obj = new Object();
        obj.a = cx4Var;
        obj.b = c20.i;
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
        obj2.a = (cx4) obj.a;
        obj2.b = (c20) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(cx4 cx4Var) {
        boolean z;
        if (ghe.P(cx4Var.Q) && cx4Var.Q != 2) {
            bx4 a = cx4Var.a();
            a.P = 2;
            cx4Var = new cx4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((e70) this.r).b(i(cx4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                c70 c70Var = this.t;
                c70Var.getClass();
                if (l > ghe.s(c70Var.a.getSampleRate(), a)) {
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
        c70 c70Var;
        boolean z;
        k11 k11Var = this.k;
        boolean z2 = false;
        if (((Exception) k11Var.c) != null) {
            ((e70) ((of3) k11Var.d).r).getClass();
            synchronized (c70.s) {
                if (c70.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < k11Var.b) {
                return false;
            }
        }
        try {
            c70Var = b((i30) this.p.e);
        } catch (l60 e) {
            i30 i30Var = (i30) this.p.e;
            int i = i30Var.f;
            boolean P = ghe.P(i30Var.a);
            vl2 vl2Var = this.p;
            if (P) {
                b = ((i30) vl2Var.e).b * vl2Var.b;
            } else {
                int i2 = ((cx4) vl2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = etg.b(((i30) vl2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            i30 i30Var2 = (i30) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(i30Var2.b, i30Var2.c, i30Var2.a));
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
                h30 a = ((i30) this.p.e).a();
                a.f = i;
                i30 i30Var3 = new i30(a);
                try {
                    c70 b2 = b(i30Var3);
                    this.p = this.p.c(i30Var3);
                    c70Var = b2;
                } catch (l60 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((i30) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = c70Var;
        mf3 mf3Var = new mf3(this, (i30) this.p.e);
        this.j = mf3Var;
        c70Var.i.a(mf3Var);
        if (this.t.c()) {
            vl2 vl2Var2 = this.p;
            if (((i30) vl2Var2.e).k) {
                c70 c70Var2 = this.t;
                cx4 cx4Var = (cx4) vl2Var2.c;
                c70Var2.d(cx4Var.R, cx4Var.S);
            }
        }
        ex8 ex8Var = this.m;
        if (ex8Var != null) {
            this.t.f(ex8Var);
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
        m60 m60Var = this.n;
        if (m60Var != 0) {
            Object obj = this.p.e;
            m60Var.Z(new Object());
            if (z2) {
                this.U = true;
                vl2 vl2Var3 = this.p;
                h30 a2 = ((i30) vl2Var3.e).a();
                a2.h = this.T;
                this.p = vl2Var3.c(new i30(a2));
                vl2 vl2Var4 = this.o;
                if (vl2Var4 != null) {
                    h30 a3 = ((i30) vl2Var4.e).a();
                    a3.h = this.T;
                    this.o = vl2Var4.c(new i30(a3));
                }
                this.n.h(this.T);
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
            c70 c70Var = this.t;
            f70 f70Var = c70Var.e;
            f70Var.e();
            if (f70Var.u == -9223372036854775807L) {
                f70Var.h.a(0);
            }
            f70Var.w = f70Var.a();
            if (!c70Var.j || c70Var.c()) {
                c70Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            c70 c70Var = this.t;
            f70 f70Var = c70Var.e;
            if (f70Var.u != -9223372036854775807L) {
                f70Var.b.getClass();
                f70Var.u = ghe.X(SystemClock.elapsedRealtime());
            }
            f70Var.j = ghe.e0(f70Var.e, f70Var.a());
            f70Var.h.a(0);
            if (!c70Var.j || c70Var.c()) {
                c70Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            c70 c70Var = this.t;
            if (!c70Var.j) {
                c70Var.j = true;
                f70 f70Var = c70Var.e;
                long b = c70Var.b();
                f70Var.w = f70Var.a();
                f70Var.b.getClass();
                f70Var.u = ghe.X(SystemClock.elapsedRealtime());
                f70Var.x = b;
                c70Var.a.stop();
                c70Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of3.u(long):void");
    }

    public final void v() {
        vl2 vl2Var = this.p;
        if (vl2Var != null) {
            vl2 vl2Var2 = this.o;
            if (vl2Var2 != null) {
                this.p = vl2Var2;
                this.o = null;
                vl2Var = vl2Var2;
            }
            try {
                this.p = this.p.c(((e70) this.r).c(i((cx4) vl2Var.d)));
            } catch (d30 e) {
                oga.r(new k60(e, (cx4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        vv4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((f50) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        a50 a50Var = this.q;
        if (a50Var != null) {
            a50Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            c70 c70Var = this.t;
            jw8 jw8Var = this.x;
            AudioTrack audioTrack = c70Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ghe.i(jw8Var.a, 0.1f, 8.0f)).setPitch(ghe.i(jw8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                rmf.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            f70 f70Var = c70Var.e;
            f70Var.i = audioTrack.getPlaybackParams().getSpeed();
            f70Var.h.a(0);
            f70Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new jw8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(j30 j30Var) {
        if (j30Var.equals(this.r)) {
            return;
        }
        ((e70) this.r).d();
        this.r = j30Var;
        lf3 lf3Var = this.s;
        if (lf3Var != null) {
            e70 e70Var = (e70) j30Var;
            e70Var.f();
            el6 el6Var = e70Var.e;
            if (el6Var == null) {
                el6Var = new el6(Thread.currentThread());
                e70Var.e = el6Var;
            }
            el6Var.a(lf3Var);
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
