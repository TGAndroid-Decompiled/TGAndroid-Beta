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
public final class uf3 implements r60 {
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
    public pd0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final z63 b;
    public boolean b0;
    public final nl1 c;
    public long c0;
    public final bqc d;
    public long d0;
    public final rcc e;
    public Handler e0;
    public final rcc f;
    public final zp9 g;
    public final ArrayDeque h;
    public byte i;
    public sf3 j;
    public final p11 k;
    public final p11 l;
    public jw8 m;
    public o60 n;
    public cm2 o;
    public cm2 p;
    public c50 q;
    public l30 r;
    public rf3 s;
    public e70 t;
    public e20 u;
    public tf3 v;
    public tf3 w;
    public ov8 x;
    public boolean y;
    public long z;

    public uf3(u50 u50Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) u50Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = e20.i;
        this.b = (z63) u50Var.d;
        this.i = (byte) 0;
        this.r = (g70) u50Var.f;
        ?? zh0Var = new zh0();
        this.c = zh0Var;
        ?? zh0Var2 = new zh0();
        zh0Var2.m = swc.b;
        this.d = zh0Var2;
        this.e = new rcc((byte) 1);
        this.f = new rcc((byte) 0);
        this.g = x06.v(zh0Var2, zh0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        ov8 ov8Var = ov8.d;
        this.w = new tf3(ov8Var, 0L, 0L);
        this.x = ov8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new p11(this);
        this.l = new p11(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(pd0 pd0Var) {
        if (this.V.equals(pd0Var)) {
            return;
        }
        pd0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = pd0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.B(java.nio.ByteBuffer):void");
    }

    public final void C(ov8 ov8Var) {
        if (E()) {
            this.x = ov8Var;
            x();
            return;
        }
        ov8 ov8Var2 = new ov8(swc.i(ov8Var.a, 0.1f, 8.0f), swc.i(ov8Var.b, 0.1f, 8.0f));
        this.x = ov8Var2;
        tf3 tf3Var = new tf3(ov8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = tf3Var;
        } else {
            this.w = tf3Var;
        }
    }

    public final void D(long j) {
        long j2;
        cm2 cm2Var = this.p;
        this.q = (c50) cm2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((lbc) cm2Var.g) != lbc.a && cm2Var.h != null) {
                ibc ibcVar = new ibc();
                cm2 cm2Var2 = this.p;
                ((lbc) cm2Var2.g).g(cm2Var2.h, ibcVar);
                j2 += ibcVar.e;
            }
        }
        c50 c50Var = this.q;
        e50 e50Var = new e50();
        cm2 cm2Var3 = this.p;
        e50Var.b = (lbc) cm2Var3.g;
        e50Var.c = cm2Var3.h;
        e50Var.a = j2;
        c50Var.b(e50Var.a());
    }

    public final boolean E() {
        cm2 cm2Var = this.p;
        if (cm2Var != null && ((k30) cm2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        ov8 ov8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        z63 z63Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((gx4) this.p.c).Q;
                ov8Var = this.x;
                s6b s6bVar = (s6b) z63Var.d;
                float f = ov8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.f(z);
                if (s6bVar.d != f) {
                    s6bVar.d = f;
                    s6bVar.j = true;
                }
                float f2 = ov8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tjf.f(z2);
                if (s6bVar.e != f2) {
                    s6bVar.e = f2;
                    s6bVar.j = true;
                }
            } else {
                ov8Var = ov8.d;
            }
            this.x = ov8Var;
        } else {
            ov8Var = ov8.d;
        }
        ov8 ov8Var2 = ov8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((gx4) this.p.c).Q;
            z3 = this.y;
            ((b3b) z63Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new tf3(ov8Var2, Math.max(0L, j), swc.e0(((k30) this.p.e).b, l())));
        D(j);
        o60 o60Var = this.n;
        if (o60Var != null) {
            o60Var.j(this.y);
        }
    }

    public final e70 b(k30 k30Var) {
        try {
            return ((g70) this.r).a(k30Var);
        } catch (i30 e) {
            n60 n60Var = new n60(k30Var.b, k30Var.c, k30Var.a, k30Var.f, (gx4) this.p.c, k30Var.e, e);
            o60 o60Var = this.n;
            if (o60Var != null) {
                o60Var.b0(n60Var);
            }
            throw n60Var;
        }
    }

    public final void c(l60 l60Var) {
        int i;
        int i2;
        c50 c50Var;
        gx4 gx4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            rf3 rf3Var = new rf3(this);
            this.s = rf3Var;
            g70 g70Var = (g70) this.r;
            g70Var.f();
            il6 il6Var = g70Var.e;
            if (il6Var == null) {
                il6Var = new il6(Thread.currentThread());
                g70Var.e = il6Var;
            }
            il6Var.a(rf3Var);
        }
        gx4 gx4Var2 = l60Var.a;
        String str = gx4Var2.t;
        int i3 = gx4Var2.N;
        int i4 = gx4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            tjf.f(swc.P(i4));
            int w = swc.w(i4) * i3;
            ?? q06Var = new q06(4);
            q06Var.d(this.g);
            q06Var.c(this.e);
            q06Var.f((h50[]) this.b.b);
            c50 c50Var2 = new c50(q06Var.g());
            if (c50Var2.equals(this.q)) {
                c50Var2 = this.q;
            }
            int i6 = gx4Var2.R;
            int i7 = gx4Var2.S;
            bqc bqcVar = this.d;
            bqcVar.i = i6;
            bqcVar.j = i7;
            this.c.i = l60Var.b;
            try {
                d50 a = c50Var2.a(new d50(gx4Var2));
                int i8 = a.b;
                int i9 = a.c;
                fx4 a2 = gx4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = gx4Var2.O;
                }
                a2.N = i5;
                gx4 gx4Var3 = new gx4(a2);
                int w2 = swc.w(i9) * i8;
                i = w;
                i2 = w2;
                c50Var = c50Var2;
                gx4Var = gx4Var3;
            } catch (g50 e) {
                throw new m60(e, gx4Var2);
            }
        } else {
            zv4 zv4Var = x06.b;
            i = -1;
            i2 = -1;
            c50Var = new c50(zp9.e);
            gx4Var = gx4Var2;
        }
        g30 i10 = i(gx4Var);
        gx4 gx4Var4 = (gx4) i10.a;
        try {
            k30 c = ((g70) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    lbc lbcVar = l60Var.c;
                    qc7 qc7Var = l60Var.d;
                    if (qc7Var != null) {
                        obj = qc7Var.a;
                    } else {
                        obj = null;
                    }
                    cm2 cm2Var = new cm2(gx4Var2, gx4Var, i, i2, c, c50Var, lbcVar, obj);
                    if (p()) {
                        this.o = cm2Var;
                        return;
                    } else {
                        this.p = cm2Var;
                        return;
                    }
                }
                throw new m60(gx4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new m60(gx4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (f30 e2) {
            throw new m60(e2, gx4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.d(long):void");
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
        z60 z60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new tf3(this.x, 0L, 0L);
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
            cm2 cm2Var = this.o;
            if (cm2Var != null) {
                this.p = cm2Var;
                this.o = null;
            }
            e70 e70Var = this.t;
            if (e70Var.e.d.getPlayState() == 3) {
                e70Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && e70Var.c()) {
                d70 d70Var = e70Var.h;
                d70Var.getClass();
                d70Var.a();
            }
            if (i >= 24 && (z60Var = e70Var.d) != null) {
                z60Var.b();
                e70Var.d = null;
            }
            AudioTrack audioTrack = e70Var.a;
            il6 il6Var = e70Var.i;
            Handler r = swc.r(null);
            synchronized (e70.s) {
                ScheduledExecutorService scheduledExecutorService = e70.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new iw2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    e70.t = scheduledExecutorService;
                }
                e70.u++;
                scheduledExecutorService.schedule(new z47(audioTrack, r, il6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        p11 p11Var = this.l;
        p11Var.c = null;
        p11Var.a = -9223372036854775807L;
        p11Var.b = -9223372036854775807L;
        p11 p11Var2 = this.k;
        p11Var2.c = null;
        p11Var2.a = -9223372036854775807L;
        p11Var2.b = -9223372036854775807L;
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
            return swc.e0(((k30) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = p8f.b(((k30) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        return swc.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        r6b r6bVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), swc.e0(((k30) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((tf3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (tf3) arrayDeque.remove();
            }
            tf3 tf3Var = this.w;
            long j2 = min - tf3Var.c;
            long F = swc.F(j2, tf3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            z63 z63Var = this.b;
            if (isEmpty) {
                s6b s6bVar = (s6b) z63Var.d;
                if (s6bVar.isActive()) {
                    if (s6bVar.o >= 1024) {
                        long j3 = s6bVar.n;
                        s6bVar.k.getClass();
                        long o = j3 - (r6bVar.i.o() * (r6bVar.j * r6bVar.b));
                        int i = s6bVar.i.a;
                        int i2 = s6bVar.h.a;
                        long j4 = s6bVar.o;
                        if (i == i2) {
                            j2 = swc.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = swc.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (s6bVar.d * j2);
                    }
                }
                tf3 tf3Var2 = this.w;
                j = tf3Var2.b + j2;
                tf3Var2.d = j2 - F;
            } else {
                tf3 tf3Var3 = this.w;
                j = tf3Var3.b + F + tf3Var3.d;
            }
            long j5 = ((b3b) z63Var.c).l;
            long e0 = swc.e0(((k30) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = swc.e0(((k30) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new dd2(this, (byte) 29), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final g30 i(gx4 gx4Var) {
        ?? obj = new Object();
        obj.a = gx4Var;
        obj.b = e20.i;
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
        obj2.a = (gx4) obj.a;
        obj2.b = (e20) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(gx4 gx4Var) {
        boolean z;
        if (swc.P(gx4Var.Q) && gx4Var.Q != 2) {
            fx4 a = gx4Var.a();
            a.P = 2;
            gx4Var = new gx4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((g70) this.r).b(i(gx4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                e70 e70Var = this.t;
                e70Var.getClass();
                if (l > swc.s(e70Var.a.getSampleRate(), a)) {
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
        e70 e70Var;
        boolean z;
        p11 p11Var = this.k;
        boolean z2 = false;
        if (((Exception) p11Var.c) != null) {
            ((g70) ((uf3) p11Var.d).r).getClass();
            synchronized (e70.s) {
                if (e70.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < p11Var.b) {
                return false;
            }
        }
        try {
            e70Var = b((k30) this.p.e);
        } catch (n60 e) {
            k30 k30Var = (k30) this.p.e;
            int i = k30Var.f;
            boolean P = swc.P(k30Var.a);
            cm2 cm2Var = this.p;
            if (P) {
                b = ((k30) cm2Var.e).b * cm2Var.b;
            } else {
                int i2 = ((gx4) cm2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = p8f.b(((k30) cm2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            k30 k30Var2 = (k30) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(k30Var2.b, k30Var2.c, k30Var2.a));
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
                j30 a = ((k30) this.p.e).a();
                a.f = i;
                k30 k30Var3 = new k30(a);
                try {
                    e70 b2 = b(k30Var3);
                    this.p = this.p.c(k30Var3);
                    e70Var = b2;
                } catch (n60 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((k30) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = e70Var;
        sf3 sf3Var = new sf3(this, (k30) this.p.e);
        this.j = sf3Var;
        e70Var.i.a(sf3Var);
        if (this.t.c()) {
            cm2 cm2Var2 = this.p;
            if (((k30) cm2Var2.e).k) {
                e70 e70Var2 = this.t;
                gx4 gx4Var = (gx4) cm2Var2.c;
                e70Var2.d(gx4Var.R, gx4Var.S);
            }
        }
        jw8 jw8Var = this.m;
        if (jw8Var != null) {
            this.t.f(jw8Var);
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
        o60 o60Var = this.n;
        if (o60Var != 0) {
            Object obj = this.p.e;
            o60Var.Q(new Object());
            if (z2) {
                this.U = true;
                cm2 cm2Var3 = this.p;
                j30 a2 = ((k30) cm2Var3.e).a();
                a2.h = this.T;
                this.p = cm2Var3.c(new k30(a2));
                cm2 cm2Var4 = this.o;
                if (cm2Var4 != null) {
                    j30 a3 = ((k30) cm2Var4.e).a();
                    a3.h = this.T;
                    this.o = cm2Var4.c(new k30(a3));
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
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            h70Var.e();
            if (h70Var.u == -9223372036854775807L) {
                h70Var.h.a(0);
            }
            h70Var.w = h70Var.a();
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            e70 e70Var = this.t;
            h70 h70Var = e70Var.e;
            if (h70Var.u != -9223372036854775807L) {
                h70Var.b.getClass();
                h70Var.u = swc.X(SystemClock.elapsedRealtime());
            }
            h70Var.j = swc.e0(h70Var.e, h70Var.a());
            h70Var.h.a(0);
            if (!e70Var.j || e70Var.c()) {
                e70Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            e70 e70Var = this.t;
            if (!e70Var.j) {
                e70Var.j = true;
                h70 h70Var = e70Var.e;
                long b = e70Var.b();
                h70Var.w = h70Var.a();
                h70Var.b.getClass();
                h70Var.u = swc.X(SystemClock.elapsedRealtime());
                h70Var.x = b;
                e70Var.a.stop();
                e70Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf3.u(long):void");
    }

    public final void v() {
        cm2 cm2Var = this.p;
        if (cm2Var != null) {
            cm2 cm2Var2 = this.o;
            if (cm2Var2 != null) {
                this.p = cm2Var2;
                this.o = null;
                cm2Var = cm2Var2;
            }
            try {
                this.p = this.p.c(((g70) this.r).c(i((gx4) cm2Var.d)));
            } catch (f30 e) {
                wfa.q(new m60(e, (gx4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        zv4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((h50) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        c50 c50Var = this.q;
        if (c50Var != null) {
            c50Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            e70 e70Var = this.t;
            ov8 ov8Var = this.x;
            AudioTrack audioTrack = e70Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(swc.i(ov8Var.a, 0.1f, 8.0f)).setPitch(swc.i(ov8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                b2e.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            h70 h70Var = e70Var.e;
            h70Var.i = audioTrack.getPlaybackParams().getSpeed();
            h70Var.h.a(0);
            h70Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new ov8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(l30 l30Var) {
        if (l30Var.equals(this.r)) {
            return;
        }
        ((g70) this.r).d();
        this.r = l30Var;
        rf3 rf3Var = this.s;
        if (rf3Var != null) {
            g70 g70Var = (g70) l30Var;
            g70Var.f();
            il6 il6Var = g70Var.e;
            if (il6Var == null) {
                il6Var = new il6(Thread.currentThread());
                g70Var.e = il6Var;
            }
            il6Var.a(rf3Var);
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
