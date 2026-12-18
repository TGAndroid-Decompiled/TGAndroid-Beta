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
public final class te3 implements r50 {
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
    public pc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final re3 b;
    public boolean b0;
    public final qk1 c;
    public long c0;
    public final fpc d;
    public long d0;
    public final wbc e;
    public Handler e0;
    public final wbc f;
    public final hp9 g;
    public final ArrayDeque h;
    public byte i;
    public qe3 j;
    public final q01 k;
    public final q01 l;
    public wv8 m;
    public o50 n;
    public bl2 o;
    public bl2 p;
    public b40 q;
    public k20 r;
    public pe3 s;
    public e60 t;
    public e10 u;
    public se3 v;
    public se3 w;
    public bv8 x;
    public boolean y;
    public long z;

    public te3(u40 u40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) u40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = e10.i;
        this.b = (re3) u40Var.d;
        this.i = (byte) 0;
        this.r = (g60) u40Var.f;
        ?? yg0Var = new yg0();
        this.c = yg0Var;
        ?? yg0Var2 = new yg0();
        yg0Var2.m = ovc.b;
        this.d = yg0Var2;
        this.e = new wbc((byte) 1);
        this.f = new wbc((byte) 0);
        this.g = uz5.v(yg0Var2, yg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        bv8 bv8Var = bv8.d;
        this.w = new se3(bv8Var, 0L, 0L);
        this.x = bv8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new q01(this);
        this.l = new q01(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(pc0 pc0Var) {
        if (this.V.equals(pc0Var)) {
            return;
        }
        pc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = pc0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.B(java.nio.ByteBuffer):void");
    }

    public final void C(bv8 bv8Var) {
        if (E()) {
            this.x = bv8Var;
            x();
            return;
        }
        bv8 bv8Var2 = new bv8(ovc.i(bv8Var.a, 0.1f, 8.0f), ovc.i(bv8Var.b, 0.1f, 8.0f));
        this.x = bv8Var2;
        se3 se3Var = new se3(bv8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = se3Var;
        } else {
            this.w = se3Var;
        }
    }

    public final void D(long j) {
        long j2;
        bl2 bl2Var = this.p;
        this.q = (b40) bl2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((uac) bl2Var.g) != uac.a && bl2Var.h != null) {
                rac racVar = new rac();
                bl2 bl2Var2 = this.p;
                ((uac) bl2Var2.g).g(bl2Var2.h, racVar);
                j2 += racVar.e;
            }
        }
        b40 b40Var = this.q;
        d40 d40Var = new d40();
        bl2 bl2Var3 = this.p;
        d40Var.b = (uac) bl2Var3.g;
        d40Var.c = bl2Var3.h;
        d40Var.a = j2;
        b40Var.b(d40Var.a());
    }

    public final boolean E() {
        bl2 bl2Var = this.p;
        if (bl2Var != null && ((j20) bl2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        bv8 bv8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        re3 re3Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((ew4) this.p.c).Q;
                bv8Var = this.x;
                v5b v5bVar = (v5b) re3Var.d;
                float f = bv8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                nif.f(z);
                if (v5bVar.d != f) {
                    v5bVar.d = f;
                    v5bVar.j = true;
                }
                float f2 = bv8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nif.f(z2);
                if (v5bVar.e != f2) {
                    v5bVar.e = f2;
                    v5bVar.j = true;
                }
            } else {
                bv8Var = bv8.d;
            }
            this.x = bv8Var;
        } else {
            bv8Var = bv8.d;
        }
        bv8 bv8Var2 = bv8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ew4) this.p.c).Q;
            z3 = this.y;
            ((n2b) re3Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new se3(bv8Var2, Math.max(0L, j), ovc.e0(((j20) this.p.e).b, l())));
        D(j);
        o50 o50Var = this.n;
        if (o50Var != null) {
            o50Var.j(this.y);
        }
    }

    public final e60 b(j20 j20Var) {
        try {
            return ((g60) this.r).a(j20Var);
        } catch (h20 e) {
            n50 n50Var = new n50(j20Var.b, j20Var.c, j20Var.a, j20Var.f, (ew4) this.p.c, j20Var.e, e);
            o50 o50Var = this.n;
            if (o50Var != null) {
                o50Var.b0(n50Var);
            }
            throw n50Var;
        }
    }

    public final void c(l50 l50Var) {
        int i;
        int i2;
        b40 b40Var;
        ew4 ew4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            pe3 pe3Var = new pe3(this);
            this.s = pe3Var;
            g60 g60Var = (g60) this.r;
            g60Var.f();
            bk6 bk6Var = g60Var.e;
            if (bk6Var == null) {
                bk6Var = new bk6(Thread.currentThread());
                g60Var.e = bk6Var;
            }
            bk6Var.a(pe3Var);
        }
        ew4 ew4Var2 = l50Var.a;
        String str = ew4Var2.t;
        int i3 = ew4Var2.N;
        int i4 = ew4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            nif.f(ovc.P(i4));
            int w = ovc.w(i4) * i3;
            ?? nz5Var = new nz5(4);
            nz5Var.d(this.g);
            nz5Var.c(this.e);
            nz5Var.f((g40[]) this.b.b);
            b40 b40Var2 = new b40(nz5Var.g());
            if (b40Var2.equals(this.q)) {
                b40Var2 = this.q;
            }
            int i6 = ew4Var2.R;
            int i7 = ew4Var2.S;
            fpc fpcVar = this.d;
            fpcVar.i = i6;
            fpcVar.j = i7;
            this.c.i = l50Var.b;
            try {
                c40 a = b40Var2.a(new c40(ew4Var2));
                int i8 = a.b;
                int i9 = a.c;
                dw4 a2 = ew4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = ew4Var2.O;
                }
                a2.N = i5;
                ew4 ew4Var3 = new ew4(a2);
                int w2 = ovc.w(i9) * i8;
                i = w;
                i2 = w2;
                b40Var = b40Var2;
                ew4Var = ew4Var3;
            } catch (f40 e) {
                throw new m50(e, ew4Var2);
            }
        } else {
            xu4 xu4Var = uz5.b;
            i = -1;
            i2 = -1;
            b40Var = new b40(hp9.e);
            ew4Var = ew4Var2;
        }
        f20 i10 = i(ew4Var);
        ew4 ew4Var4 = (ew4) i10.a;
        try {
            j20 c = ((g60) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    uac uacVar = l50Var.c;
                    sb7 sb7Var = l50Var.d;
                    if (sb7Var != null) {
                        obj = sb7Var.a;
                    } else {
                        obj = null;
                    }
                    bl2 bl2Var = new bl2(ew4Var2, ew4Var, i, i2, c, b40Var, uacVar, obj);
                    if (p()) {
                        this.o = bl2Var;
                        return;
                    } else {
                        this.p = bl2Var;
                        return;
                    }
                }
                throw new m50(ew4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new m50(ew4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (e20 e2) {
            throw new m50(e2, ew4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.d(long):void");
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
        z50 z50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new se3(this.x, 0L, 0L);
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
            bl2 bl2Var = this.o;
            if (bl2Var != null) {
                this.p = bl2Var;
                this.o = null;
            }
            e60 e60Var = this.t;
            if (e60Var.e.d.getPlayState() == 3) {
                e60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && e60Var.c()) {
                d60 d60Var = e60Var.h;
                d60Var.getClass();
                d60Var.a();
            }
            if (i >= 24 && (z50Var = e60Var.d) != null) {
                z50Var.b();
                e60Var.d = null;
            }
            AudioTrack audioTrack = e60Var.a;
            bk6 bk6Var = e60Var.i;
            Handler r = ovc.r(null);
            synchronized (e60.s) {
                ScheduledExecutorService scheduledExecutorService = e60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new hv2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    e60.t = scheduledExecutorService;
                }
                e60.u++;
                scheduledExecutorService.schedule(new e47(audioTrack, r, bk6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        q01 q01Var = this.l;
        q01Var.c = null;
        q01Var.a = -9223372036854775807L;
        q01Var.b = -9223372036854775807L;
        q01 q01Var2 = this.k;
        q01Var2.c = null;
        q01Var2.a = -9223372036854775807L;
        q01Var2.b = -9223372036854775807L;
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
            return ovc.e0(((j20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = h7f.b(((j20) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        return ovc.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        u5b u5bVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), ovc.e0(((j20) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((se3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (se3) arrayDeque.remove();
            }
            se3 se3Var = this.w;
            long j2 = min - se3Var.c;
            long F = ovc.F(j2, se3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            re3 re3Var = this.b;
            if (isEmpty) {
                v5b v5bVar = (v5b) re3Var.d;
                if (v5bVar.isActive()) {
                    if (v5bVar.o >= 1024) {
                        long j3 = v5bVar.n;
                        v5bVar.k.getClass();
                        long o = j3 - (u5bVar.i.o() * (u5bVar.j * u5bVar.b));
                        int i = v5bVar.i.a;
                        int i2 = v5bVar.h.a;
                        long j4 = v5bVar.o;
                        if (i == i2) {
                            j2 = ovc.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = ovc.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (v5bVar.d * j2);
                    }
                }
                se3 se3Var2 = this.w;
                j = se3Var2.b + j2;
                se3Var2.d = j2 - F;
            } else {
                se3 se3Var3 = this.w;
                j = se3Var3.b + F + se3Var3.d;
            }
            long j5 = ((n2b) re3Var.c).l;
            long e0 = ovc.e0(((j20) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = ovc.e0(((j20) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new og2(this, (byte) 26), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final f20 i(ew4 ew4Var) {
        ?? obj = new Object();
        obj.a = ew4Var;
        obj.b = e10.i;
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
        obj2.a = (ew4) obj.a;
        obj2.b = (e10) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(ew4 ew4Var) {
        boolean z;
        if (ovc.P(ew4Var.Q) && ew4Var.Q != 2) {
            dw4 a = ew4Var.a();
            a.P = 2;
            ew4Var = new ew4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((g60) this.r).b(i(ew4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                e60 e60Var = this.t;
                e60Var.getClass();
                if (l > ovc.s(e60Var.a.getSampleRate(), a)) {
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
        e60 e60Var;
        boolean z;
        q01 q01Var = this.k;
        boolean z2 = false;
        if (((Exception) q01Var.c) != null) {
            ((g60) ((te3) q01Var.d).r).getClass();
            synchronized (e60.s) {
                if (e60.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < q01Var.b) {
                return false;
            }
        }
        try {
            e60Var = b((j20) this.p.e);
        } catch (n50 e) {
            j20 j20Var = (j20) this.p.e;
            int i = j20Var.f;
            boolean P = ovc.P(j20Var.a);
            bl2 bl2Var = this.p;
            if (P) {
                b = ((j20) bl2Var.e).b * bl2Var.b;
            } else {
                int i2 = ((ew4) bl2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = h7f.b(((j20) bl2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            j20 j20Var2 = (j20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(j20Var2.b, j20Var2.c, j20Var2.a));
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
                i20 a = ((j20) this.p.e).a();
                a.f = i;
                j20 j20Var3 = new j20(a);
                try {
                    e60 b2 = b(j20Var3);
                    this.p = this.p.c(j20Var3);
                    e60Var = b2;
                } catch (n50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((j20) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = e60Var;
        qe3 qe3Var = new qe3(this, (j20) this.p.e);
        this.j = qe3Var;
        e60Var.i.a(qe3Var);
        if (this.t.c()) {
            bl2 bl2Var2 = this.p;
            if (((j20) bl2Var2.e).k) {
                e60 e60Var2 = this.t;
                ew4 ew4Var = (ew4) bl2Var2.c;
                e60Var2.d(ew4Var.R, ew4Var.S);
            }
        }
        wv8 wv8Var = this.m;
        if (wv8Var != null) {
            this.t.f(wv8Var);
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
        o50 o50Var = this.n;
        if (o50Var != 0) {
            Object obj = this.p.e;
            o50Var.T(new Object());
            if (z2) {
                this.U = true;
                bl2 bl2Var3 = this.p;
                i20 a2 = ((j20) bl2Var3.e).a();
                a2.h = this.T;
                this.p = bl2Var3.c(new j20(a2));
                bl2 bl2Var4 = this.o;
                if (bl2Var4 != null) {
                    i20 a3 = ((j20) bl2Var4.e).a();
                    a3.h = this.T;
                    this.o = bl2Var4.c(new j20(a3));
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
            e60 e60Var = this.t;
            h60 h60Var = e60Var.e;
            h60Var.e();
            if (h60Var.u == -9223372036854775807L) {
                h60Var.h.a(0);
            }
            h60Var.w = h60Var.a();
            if (!e60Var.j || e60Var.c()) {
                e60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            e60 e60Var = this.t;
            h60 h60Var = e60Var.e;
            if (h60Var.u != -9223372036854775807L) {
                h60Var.b.getClass();
                h60Var.u = ovc.X(SystemClock.elapsedRealtime());
            }
            h60Var.j = ovc.e0(h60Var.e, h60Var.a());
            h60Var.h.a(0);
            if (!e60Var.j || e60Var.c()) {
                e60Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            e60 e60Var = this.t;
            if (!e60Var.j) {
                e60Var.j = true;
                h60 h60Var = e60Var.e;
                long b = e60Var.b();
                h60Var.w = h60Var.a();
                h60Var.b.getClass();
                h60Var.u = ovc.X(SystemClock.elapsedRealtime());
                h60Var.x = b;
                e60Var.a.stop();
                e60Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.u(long):void");
    }

    public final void v() {
        bl2 bl2Var = this.p;
        if (bl2Var != null) {
            bl2 bl2Var2 = this.o;
            if (bl2Var2 != null) {
                this.p = bl2Var2;
                this.o = null;
                bl2Var = bl2Var2;
            }
            try {
                this.p = this.p.c(((g60) this.r).c(i((ew4) bl2Var.d)));
            } catch (e20 e) {
                ffa.o(new m50(e, (ew4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        xu4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((g40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        b40 b40Var = this.q;
        if (b40Var != null) {
            b40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            e60 e60Var = this.t;
            bv8 bv8Var = this.x;
            AudioTrack audioTrack = e60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ovc.i(bv8Var.a, 0.1f, 8.0f)).setPitch(ovc.i(bv8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                v0e.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            h60 h60Var = e60Var.e;
            h60Var.i = audioTrack.getPlaybackParams().getSpeed();
            h60Var.h.a(0);
            h60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new bv8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(k20 k20Var) {
        if (k20Var.equals(this.r)) {
            return;
        }
        ((g60) this.r).d();
        this.r = k20Var;
        pe3 pe3Var = this.s;
        if (pe3Var != null) {
            g60 g60Var = (g60) k20Var;
            g60Var.f();
            bk6 bk6Var = g60Var.e;
            if (bk6Var == null) {
                bk6Var = new bk6(Thread.currentThread());
                g60Var.e = bk6Var;
            }
            bk6Var.a(pe3Var);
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
