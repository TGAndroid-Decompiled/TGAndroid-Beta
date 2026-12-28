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
public final class rc3 implements a60 {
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
    public xc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final bl2 b;
    public boolean b0;
    public final yj1 c;
    public long c0;
    public final h1f d;
    public long d0;
    public final hoe e;
    public Handler e0;
    public final hoe f;
    public final oh9 g;
    public final ArrayDeque h;
    public byte i;
    public pc3 j;
    public final j01 k;
    public final j01 l;
    public uo8 m;
    public x50 n;
    public ij2 o;
    public ij2 p;
    public l40 q;
    public u20 r;
    public oc3 s;
    public n60 t;
    public n10 u;
    public qc3 v;
    public qc3 w;
    public zn8 x;
    public boolean y;
    public long z;

    public rc3(d50 d50Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) d50Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = n10.i;
        this.b = (bl2) d50Var.d;
        this.i = (byte) 0;
        this.r = (p60) d50Var.f;
        ?? dh0Var = new dh0();
        this.c = dh0Var;
        ?? dh0Var2 = new dh0();
        dh0Var2.m = t7f.b;
        this.d = dh0Var2;
        this.e = new hoe((byte) 1);
        this.f = new hoe((byte) 0);
        this.g = dv5.v(dh0Var2, dh0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        zn8 zn8Var = zn8.d;
        this.w = new qc3(zn8Var, 0L, 0L);
        this.x = zn8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new j01(this);
        this.l = new j01(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(xc0 xc0Var) {
        if (this.V.equals(xc0Var)) {
            return;
        }
        xc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = xc0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc3.B(java.nio.ByteBuffer):void");
    }

    public final void C(zn8 zn8Var) {
        if (E()) {
            this.x = zn8Var;
            x();
            return;
        }
        zn8 zn8Var2 = new zn8(t7f.i(zn8Var.a, 0.1f, 8.0f), t7f.i(zn8Var.b, 0.1f, 8.0f));
        this.x = zn8Var2;
        qc3 qc3Var = new qc3(zn8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = qc3Var;
        } else {
            this.w = qc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ij2 ij2Var = this.p;
        this.q = (l40) ij2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((cne) ij2Var.g) != cne.a && ij2Var.h != null) {
                zme zmeVar = new zme();
                ij2 ij2Var2 = this.p;
                ((cne) ij2Var2.g).g(ij2Var2.h, zmeVar);
                j2 += zmeVar.e;
            }
        }
        l40 l40Var = this.q;
        n40 n40Var = new n40((byte) 0);
        ij2 ij2Var3 = this.p;
        n40Var.b = (cne) ij2Var3.g;
        n40Var.c = ij2Var3.h;
        n40Var.a = j2;
        l40Var.b(n40Var.a());
    }

    public final boolean E() {
        ij2 ij2Var = this.p;
        if (ij2Var != null && ((t20) ij2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        zn8 zn8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        bl2 bl2Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((dt4) this.p.c).Q;
                zn8Var = this.x;
                iwa iwaVar = (iwa) bl2Var.d;
                float f = zn8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                evh.f(z);
                if (iwaVar.d != f) {
                    iwaVar.d = f;
                    iwaVar.j = true;
                }
                float f2 = zn8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                evh.f(z2);
                if (iwaVar.e != f2) {
                    iwaVar.e = f2;
                    iwaVar.j = true;
                }
            } else {
                zn8Var = zn8.d;
            }
            this.x = zn8Var;
        } else {
            zn8Var = zn8.d;
        }
        zn8 zn8Var2 = zn8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((dt4) this.p.c).Q;
            z3 = this.y;
            ((vsa) bl2Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new qc3(zn8Var2, Math.max(0L, j), t7f.e0(((t20) this.p.e).b, l())));
        D(j);
        x50 x50Var = this.n;
        if (x50Var != null) {
            x50Var.h(this.y);
        }
    }

    public final n60 b(t20 t20Var) {
        try {
            return ((p60) this.r).a(t20Var);
        } catch (r20 e) {
            w50 w50Var = new w50(t20Var.b, t20Var.c, t20Var.a, t20Var.f, (dt4) this.p.c, t20Var.e, e);
            x50 x50Var = this.n;
            if (x50Var != null) {
                x50Var.V(w50Var);
            }
            throw w50Var;
        }
    }

    public final void c(u50 u50Var) {
        int i;
        int i2;
        l40 l40Var;
        dt4 dt4Var;
        Object obj;
        if (this.s == null && this.a != null) {
            oc3 oc3Var = new oc3(this);
            this.s = oc3Var;
            p60 p60Var = (p60) this.r;
            p60Var.f();
            ze6 ze6Var = p60Var.e;
            if (ze6Var == null) {
                ze6Var = new ze6(Thread.currentThread());
                p60Var.e = ze6Var;
            }
            ze6Var.a(oc3Var);
        }
        dt4 dt4Var2 = u50Var.a;
        String str = dt4Var2.t;
        int i3 = dt4Var2.N;
        int i4 = dt4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            evh.f(t7f.P(i4));
            int w = t7f.w(i4) * i3;
            ?? wu5Var = new wu5(4);
            wu5Var.d(this.g);
            wu5Var.c(this.e);
            wu5Var.f((q40[]) this.b.b);
            l40 l40Var2 = new l40(wu5Var.g());
            if (l40Var2.equals(this.q)) {
                l40Var2 = this.q;
            }
            int i6 = dt4Var2.R;
            int i7 = dt4Var2.S;
            h1f h1fVar = this.d;
            h1fVar.i = i6;
            h1fVar.j = i7;
            this.c.i = u50Var.b;
            try {
                m40 a = l40Var2.a(new m40(dt4Var2));
                int i8 = a.b;
                int i9 = a.c;
                ct4 a2 = dt4Var2.a();
                a2.P = i9;
                a2.O = a.a;
                a2.M = i8;
                if (i8 == i3) {
                    i5 = dt4Var2.O;
                }
                a2.N = i5;
                dt4 dt4Var3 = new dt4(a2);
                int w2 = t7f.w(i9) * i8;
                i = w;
                i2 = w2;
                l40Var = l40Var2;
                dt4Var = dt4Var3;
            } catch (p40 e) {
                throw new v50(e, dt4Var2);
            }
        } else {
            xr4 xr4Var = dv5.b;
            i = -1;
            i2 = -1;
            l40Var = new l40(oh9.e);
            dt4Var = dt4Var2;
        }
        p20 i10 = i(dt4Var);
        dt4 dt4Var4 = (dt4) i10.a;
        try {
            t20 c = ((p60) this.r).c(i10);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    cne cneVar = u50Var.c;
                    a67 a67Var = u50Var.d;
                    if (a67Var != null) {
                        obj = a67Var.a;
                    } else {
                        obj = null;
                    }
                    ij2 ij2Var = new ij2(dt4Var2, dt4Var, i, i2, c, l40Var, cneVar, obj);
                    if (p()) {
                        this.o = ij2Var;
                        return;
                    } else {
                        this.p = ij2Var;
                        return;
                    }
                }
                throw new v50(dt4Var4, "Invalid output channel config (isOffload=" + z + ")");
            }
            throw new v50(dt4Var4, "Invalid output encoding (isOffload=" + z + ")");
        } catch (o20 e2) {
            throw new v50(e2, dt4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc3.d(long):void");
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
        i60 i60Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new qc3(this.x, 0L, 0L);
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
            ij2 ij2Var = this.o;
            if (ij2Var != null) {
                this.p = ij2Var;
                this.o = null;
            }
            n60 n60Var = this.t;
            if (n60Var.e.d.getPlayState() == 3) {
                n60Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && n60Var.c()) {
                m60 m60Var = n60Var.h;
                m60Var.getClass();
                m60Var.a();
            }
            if (i >= 24 && (i60Var = n60Var.d) != null) {
                i60Var.b();
                n60Var.d = null;
            }
            AudioTrack audioTrack = n60Var.a;
            ze6 ze6Var = n60Var.i;
            Handler r = t7f.r(null);
            synchronized (n60.s) {
                ScheduledExecutorService scheduledExecutorService = n60.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new nt2("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                    n60.t = scheduledExecutorService;
                }
                n60.u++;
                scheduledExecutorService.schedule(new jy6(audioTrack, r, ze6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        j01 j01Var = this.l;
        j01Var.c = null;
        j01Var.a = -9223372036854775807L;
        j01Var.b = -9223372036854775807L;
        j01 j01Var2 = this.k;
        j01Var2.c = null;
        j01Var2.a = -9223372036854775807L;
        j01Var2.b = -9223372036854775807L;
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
            return t7f.e0(((t20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = pkh.b(((t20) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return t7f.g0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        hwa hwaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), t7f.e0(((t20) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((qc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (qc3) arrayDeque.remove();
            }
            qc3 qc3Var = this.w;
            long j2 = min - qc3Var.c;
            long F = t7f.F(j2, qc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            bl2 bl2Var = this.b;
            if (isEmpty) {
                iwa iwaVar = (iwa) bl2Var.d;
                if (iwaVar.isActive()) {
                    if (iwaVar.o >= 1024) {
                        long j3 = iwaVar.n;
                        iwaVar.k.getClass();
                        long o = j3 - (hwaVar.i.o() * (hwaVar.j * hwaVar.b));
                        int i = iwaVar.i.a;
                        int i2 = iwaVar.h.a;
                        long j4 = iwaVar.o;
                        if (i == i2) {
                            j2 = t7f.g0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = t7f.g0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (iwaVar.d * j2);
                    }
                }
                qc3 qc3Var2 = this.w;
                j = qc3Var2.b + j2;
                qc3Var2.d = j2 - F;
            } else {
                qc3 qc3Var3 = this.w;
                j = qc3Var3.b + F + qc3Var3.d;
            }
            long j5 = ((vsa) bl2Var.c).l;
            long e0 = t7f.e0(((t20) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long e02 = t7f.e0(((t20) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += e02;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new va2(this, (byte) 29), 100L);
            }
            return e0;
        }
        return Long.MIN_VALUE;
    }

    public final p20 i(dt4 dt4Var) {
        ?? obj = new Object();
        obj.a = dt4Var;
        obj.b = n10.i;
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
        obj2.a = (dt4) obj.a;
        obj2.b = (n10) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(dt4 dt4Var) {
        boolean z;
        if (t7f.P(dt4Var.Q) && dt4Var.Q != 2) {
            ct4 a = dt4Var.a();
            a.P = 2;
            dt4Var = new dt4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((p60) this.r).b(i(dt4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                n60 n60Var = this.t;
                n60Var.getClass();
                if (l > t7f.s(n60Var.a.getSampleRate(), a)) {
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
        n60 n60Var;
        boolean z;
        j01 j01Var = this.k;
        boolean z2 = false;
        if (((Exception) j01Var.c) != null) {
            ((p60) ((rc3) j01Var.d).r).getClass();
            synchronized (n60.s) {
                if (n60.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < j01Var.b) {
                return false;
            }
        }
        try {
            n60Var = b((t20) this.p.e);
        } catch (w50 e) {
            t20 t20Var = (t20) this.p.e;
            int i = t20Var.f;
            boolean P = t7f.P(t20Var.a);
            ij2 ij2Var = this.p;
            if (P) {
                b = ((t20) ij2Var.e).b * ij2Var.b;
            } else {
                int i2 = ((dt4) ij2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = pkh.b(((t20) ij2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            t20 t20Var2 = (t20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(t20Var2.b, t20Var2.c, t20Var2.a));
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
                s20 a = ((t20) this.p.e).a();
                a.f = i;
                t20 t20Var3 = new t20(a);
                try {
                    n60 b2 = b(t20Var3);
                    this.p = this.p.c(t20Var3);
                    n60Var = b2;
                } catch (w50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((t20) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = n60Var;
        pc3 pc3Var = new pc3(this, (t20) this.p.e);
        this.j = pc3Var;
        n60Var.i.a(pc3Var);
        if (this.t.c()) {
            ij2 ij2Var2 = this.p;
            if (((t20) ij2Var2.e).k) {
                n60 n60Var2 = this.t;
                dt4 dt4Var = (dt4) ij2Var2.c;
                n60Var2.d(dt4Var.R, dt4Var.S);
            }
        }
        uo8 uo8Var = this.m;
        if (uo8Var != null) {
            this.t.f(uo8Var);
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
        x50 x50Var = this.n;
        if (x50Var != 0) {
            Object obj = this.p.e;
            x50Var.M(new Object());
            if (z2) {
                this.U = true;
                ij2 ij2Var3 = this.p;
                s20 a2 = ((t20) ij2Var3.e).a();
                a2.h = this.T;
                this.p = ij2Var3.c(new t20(a2));
                ij2 ij2Var4 = this.o;
                if (ij2Var4 != null) {
                    s20 a3 = ((t20) ij2Var4.e).a();
                    a3.h = this.T;
                    this.o = ij2Var4.c(new t20(a3));
                }
                this.n.c(this.T);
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
            n60 n60Var = this.t;
            q60 q60Var = n60Var.e;
            q60Var.e();
            if (q60Var.u == -9223372036854775807L) {
                q60Var.h.a(0);
            }
            q60Var.w = q60Var.a();
            if (!n60Var.j || n60Var.c()) {
                n60Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            n60 n60Var = this.t;
            q60 q60Var = n60Var.e;
            if (q60Var.u != -9223372036854775807L) {
                q60Var.b.getClass();
                q60Var.u = t7f.X(SystemClock.elapsedRealtime());
            }
            q60Var.j = t7f.e0(q60Var.e, q60Var.a());
            q60Var.h.a(0);
            if (!n60Var.j || n60Var.c()) {
                n60Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            n60 n60Var = this.t;
            if (!n60Var.j) {
                n60Var.j = true;
                q60 q60Var = n60Var.e;
                long b = n60Var.b();
                q60Var.w = q60Var.a();
                q60Var.b.getClass();
                q60Var.u = t7f.X(SystemClock.elapsedRealtime());
                q60Var.x = b;
                n60Var.a.stop();
                n60Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc3.u(long):void");
    }

    public final void v() {
        ij2 ij2Var = this.p;
        if (ij2Var != null) {
            ij2 ij2Var2 = this.o;
            if (ij2Var2 != null) {
                this.p = ij2Var2;
                this.o = null;
                ij2Var = ij2Var2;
            }
            try {
                this.p = this.p.c(((p60) this.r).c(i((dt4) ij2Var.d)));
            } catch (o20 e) {
                t6a.q(new v50(e, (dt4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        xr4 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((q40) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        l40 l40Var = this.q;
        if (l40Var != null) {
            l40Var.j();
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            n60 n60Var = this.t;
            zn8 zn8Var = this.x;
            AudioTrack audioTrack = n60Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(t7f.i(zn8Var.a, 0.1f, 8.0f)).setPitch(t7f.i(zn8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                cdg.h("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            q60 q60Var = n60Var.e;
            q60Var.i = audioTrack.getPlaybackParams().getSpeed();
            q60Var.h.a(0);
            q60Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new zn8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(u20 u20Var) {
        if (u20Var.equals(this.r)) {
            return;
        }
        ((p60) this.r).d();
        this.r = u20Var;
        oc3 oc3Var = this.s;
        if (oc3Var != null) {
            p60 p60Var = (p60) u20Var;
            p60Var.f();
            ze6 ze6Var = p60Var.e;
            if (ze6Var == null) {
                ze6Var = new ze6(Thread.currentThread());
                p60Var.e = ze6Var;
            }
            ze6Var.a(oc3Var);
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
