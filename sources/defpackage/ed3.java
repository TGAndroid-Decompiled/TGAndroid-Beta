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
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class ed3 implements g50 {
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
    public ec0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final w37 b;
    public boolean b0;
    public final wj1 c;
    public long c0;
    public final ngc d;
    public long d0;
    public final m3c e;
    public Handler e0;
    public final m3c f;
    public final ji9 g;
    public final ArrayDeque h;
    public byte i;
    public cd3 j;
    public final c01 k;
    public final c01 l;
    public dp8 m;
    public d50 n;
    public yj2 o;
    public yj2 p;
    public r30 q;
    public a20 r;
    public bd3 s;
    public t50 t;
    public y00 u;
    public dd3 v;
    public dd3 w;
    public jo8 x;
    public boolean y;
    public long z;

    public ed3(k40 k40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) k40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = y00.i;
        this.b = (w37) k40Var.d;
        this.i = (byte) 0;
        this.r = (v50) k40Var.f;
        ?? ng0Var = new ng0();
        this.c = ng0Var;
        ?? ng0Var2 = new ng0();
        ng0Var2.m = pmc.b;
        this.d = ng0Var2;
        this.e = new m3c((byte) 1);
        this.f = new m3c((byte) 0);
        this.g = zu5.v(ng0Var2, ng0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        jo8 jo8Var = jo8.d;
        this.w = new dd3(jo8Var, 0L, 0L);
        this.x = jo8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new c01(this);
        this.l = new c01(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(ec0 ec0Var) {
        if (this.V.equals(ec0Var)) {
            return;
        }
        ec0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = ec0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.B(java.nio.ByteBuffer):void");
    }

    public final void C(jo8 jo8Var) {
        if (E()) {
            this.x = jo8Var;
            x();
            return;
        }
        jo8 jo8Var2 = new jo8(pmc.h(jo8Var.a, 0.1f, 8.0f), pmc.h(jo8Var.b, 0.1f, 8.0f));
        this.x = jo8Var2;
        dd3 dd3Var = new dd3(jo8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = dd3Var;
        } else {
            this.w = dd3Var;
        }
    }

    public final void D(long j) {
        long j2;
        yj2 yj2Var = this.p;
        this.q = (r30) yj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((j2c) yj2Var.g) != j2c.a && yj2Var.h != null) {
                g2c g2cVar = new g2c();
                yj2 yj2Var2 = this.p;
                ((j2c) yj2Var2.g).g(yj2Var2.h, g2cVar);
                j2 += g2cVar.e;
            }
        }
        r30 r30Var = this.q;
        t30 t30Var = new t30();
        yj2 yj2Var3 = this.p;
        t30Var.b = (j2c) yj2Var3.g;
        t30Var.c = yj2Var3.h;
        t30Var.a = j2;
        u30 a = t30Var.a();
        ji9 ji9Var = r30Var.a;
        ArrayList arrayList = r30Var.b;
        arrayList.clear();
        r30Var.d = false;
        for (int i = 0; i < ji9Var.d; i++) {
            w30 w30Var = (w30) ji9Var.get(i);
            w30Var.c(a);
            if (w30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = w30Var.g(j3);
                a = obj.a();
                arrayList.add(w30Var);
            }
        }
        r30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= r30Var.a(); i2++) {
            r30Var.c[i2] = ((w30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        yj2 yj2Var = this.p;
        if (yj2Var != null && ((z10) yj2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        jo8 jo8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        w37 w37Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((is4) this.p.c).Q;
                jo8Var = this.x;
                xxa xxaVar = (xxa) w37Var.d;
                float f = jo8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                m7f.f(z);
                if (xxaVar.b != f) {
                    xxaVar.b = f;
                    xxaVar.h = true;
                }
                float f2 = jo8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m7f.f(z2);
                if (xxaVar.c != f2) {
                    xxaVar.c = f2;
                    xxaVar.h = true;
                }
            } else {
                jo8Var = jo8.d;
            }
            this.x = jo8Var;
        } else {
            jo8Var = jo8.d;
        }
        jo8 jo8Var2 = jo8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((is4) this.p.c).Q;
            z3 = this.y;
            ((qua) w37Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new dd3(jo8Var2, Math.max(0L, j), pmc.Z(((z10) this.p.e).b, l())));
        D(j);
        d50 d50Var = this.n;
        if (d50Var != null) {
            d50Var.j(this.y);
        }
    }

    public final t50 b(z10 z10Var) {
        try {
            return ((v50) this.r).a(z10Var);
        } catch (x10 e) {
            c50 c50Var = new c50(z10Var.b, z10Var.c, z10Var.a, z10Var.f, (is4) this.p.c, z10Var.e, e);
            d50 d50Var = this.n;
            if (d50Var != null) {
                d50Var.x1(c50Var);
            }
            throw c50Var;
        }
    }

    public final void c(a50 a50Var) {
        int i;
        r30 r30Var;
        is4 is4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            bd3 bd3Var = new bd3(this);
            this.s = bd3Var;
            v50 v50Var = (v50) this.r;
            v50Var.f();
            ve6 ve6Var = v50Var.e;
            if (ve6Var == null) {
                ve6Var = new ve6(Thread.currentThread());
                v50Var.e = ve6Var;
            }
            ve6Var.a(bd3Var);
        }
        is4 is4Var2 = a50Var.a;
        String str = is4Var2.t;
        int i3 = is4Var2.N;
        int i4 = is4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            m7f.f(pmc.N(i4));
            int u = pmc.u(i4) * i3;
            ?? ru5Var = new ru5(4);
            ru5Var.d(this.g);
            ru5Var.c(this.e);
            w30[] w30VarArr = (w30[]) this.b.b;
            int length = w30VarArr.length;
            d6f.a(length, w30VarArr);
            ru5Var.e(length);
            System.arraycopy(w30VarArr, 0, ru5Var.a, ru5Var.b, length);
            ru5Var.b += length;
            r30 r30Var2 = new r30(ru5Var.f());
            if (r30Var2.equals(this.q)) {
                r30Var2 = this.q;
            }
            int i6 = is4Var2.R;
            int i7 = is4Var2.S;
            ngc ngcVar = this.d;
            ngcVar.i = i6;
            ngcVar.j = i7;
            this.c.i = a50Var.b;
            s30 s30Var = new s30(is4Var2.P, i3, i4);
            try {
                ji9 ji9Var = r30Var2.a;
                if (!s30Var.equals(s30.e)) {
                    for (int i8 = 0; i8 < ji9Var.d; i8++) {
                        w30 w30Var = (w30) ji9Var.get(i8);
                        s30 e = w30Var.e(s30Var);
                        if (w30Var.isActive()) {
                            m7f.p(!e.equals(s30.e));
                            s30Var = e;
                        }
                    }
                    int i9 = s30Var.b;
                    int i10 = s30Var.c;
                    hs4 a = is4Var2.a();
                    a.P = i10;
                    a.O = s30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = is4Var2.O;
                    }
                    a.N = i5;
                    is4 is4Var3 = new is4(a);
                    i = u;
                    r30Var = r30Var2;
                    i2 = pmc.u(i10) * i9;
                    is4Var = is4Var3;
                } else {
                    throw new v30(s30Var);
                }
            } catch (v30 e2) {
                throw new b50(e2, is4Var2);
            }
        } else {
            xu5 xu5Var = zu5.b;
            i = -1;
            r30Var = new r30(ji9.e);
            is4Var = is4Var2;
            i2 = -1;
        }
        v10 i11 = i(is4Var);
        is4 is4Var4 = (is4) i11.a;
        try {
            z10 c = ((v50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    j2c j2cVar = a50Var.c;
                    a67 a67Var = a50Var.d;
                    if (a67Var != null) {
                        obj = a67Var.a;
                    } else {
                        obj = null;
                    }
                    yj2 yj2Var = new yj2(is4Var2, is4Var, i, i2, c, r30Var, j2cVar, obj);
                    if (p()) {
                        this.o = yj2Var;
                        return;
                    } else {
                        this.p = yj2Var;
                        return;
                    }
                }
                throw new b50("Invalid output channel config (isOffload=" + z + ")", is4Var4);
            }
            throw new b50("Invalid output encoding (isOffload=" + z + ")", is4Var4);
        } catch (u10 e3) {
            throw new b50(e3, is4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.e():boolean");
    }

    public final void f() {
        o50 o50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new dd3(this.x, 0L, 0L);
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
            yj2 yj2Var = this.o;
            if (yj2Var != null) {
                this.p = yj2Var;
                this.o = null;
            }
            t50 t50Var = this.t;
            if (t50Var.e.d.getPlayState() == 3) {
                t50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && t50Var.c()) {
                s50 s50Var = t50Var.h;
                s50Var.getClass();
                s50Var.a();
            }
            if (i >= 24 && (o50Var = t50Var.d) != null) {
                o50Var.b();
                t50Var.d = null;
            }
            AudioTrack audioTrack = t50Var.a;
            ve6 ve6Var = t50Var.i;
            Handler q = pmc.q(null);
            synchronized (t50.s) {
                ScheduledExecutorService scheduledExecutorService = t50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new g40((byte) 9));
                    t50.t = scheduledExecutorService;
                }
                t50.u++;
                scheduledExecutorService.schedule(new jy6(audioTrack, q, ve6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        c01 c01Var = this.l;
        c01Var.c = null;
        c01Var.a = -9223372036854775807L;
        c01Var.b = -9223372036854775807L;
        c01 c01Var2 = this.k;
        c01Var2.c = null;
        c01Var2.a = -9223372036854775807L;
        c01Var2.b = -9223372036854775807L;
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
            return pmc.Z(((z10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = fwe.b(((z10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        m7f.p(z);
        return pmc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        wxa wxaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), pmc.Z(((z10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((dd3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (dd3) arrayDeque.remove();
            }
            dd3 dd3Var = this.w;
            long j2 = min - dd3Var.c;
            long D = pmc.D(j2, dd3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            w37 w37Var = this.b;
            if (isEmpty) {
                xxa xxaVar = (xxa) w37Var.d;
                if (xxaVar.isActive()) {
                    if (xxaVar.m >= 1024) {
                        long j3 = xxaVar.l;
                        xxaVar.i.getClass();
                        long o = j3 - (wxaVar.i.o() * (wxaVar.j * wxaVar.b));
                        int i = xxaVar.g.a;
                        int i2 = xxaVar.f.a;
                        long j4 = xxaVar.m;
                        if (i == i2) {
                            j2 = pmc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = pmc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (xxaVar.b * j2);
                    }
                }
                dd3 dd3Var2 = this.w;
                j = dd3Var2.b + j2;
                dd3Var2.d = j2 - D;
            } else {
                dd3 dd3Var3 = this.w;
                j = dd3Var3.b + D + dd3Var3.d;
            }
            long j5 = ((qua) w37Var.c).l;
            long Z = pmc.Z(((z10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = pmc.Z(((z10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new pe2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final v10 i(is4 is4Var) {
        ?? obj = new Object();
        obj.a = is4Var;
        obj.b = y00.i;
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
        obj2.a = (is4) obj.a;
        obj2.b = (y00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(is4 is4Var) {
        boolean z;
        if (pmc.N(is4Var.Q) && is4Var.Q != 2) {
            hs4 a = is4Var.a();
            a.P = 2;
            is4Var = new is4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((v50) this.r).b(i(is4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                t50 t50Var = this.t;
                t50Var.getClass();
                if (l > pmc.b0(a, t50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        t50 t50Var;
        boolean z;
        c01 c01Var = this.k;
        boolean z2 = false;
        if (((Exception) c01Var.c) != null) {
            ((v50) ((ed3) c01Var.d).r).getClass();
            synchronized (t50.s) {
                if (t50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < c01Var.b) {
                return false;
            }
        }
        try {
            t50Var = b((z10) this.p.e);
        } catch (c50 e) {
            z10 z10Var = (z10) this.p.e;
            int i = z10Var.f;
            boolean N = pmc.N(z10Var.a);
            yj2 yj2Var = this.p;
            if (N) {
                b = ((z10) yj2Var.e).b * yj2Var.b;
            } else {
                int i2 = ((is4) yj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = fwe.b(((z10) yj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            z10 z10Var2 = (z10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(z10Var2.b, z10Var2.c, z10Var2.a));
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
                y10 a = ((z10) this.p.e).a();
                a.f = i;
                z10 z10Var3 = new z10(a);
                try {
                    t50 b2 = b(z10Var3);
                    this.p = this.p.c(z10Var3);
                    t50Var = b2;
                } catch (c50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((z10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = t50Var;
        cd3 cd3Var = new cd3(this, (z10) this.p.e);
        this.j = cd3Var;
        t50Var.i.a(cd3Var);
        if (this.t.c()) {
            yj2 yj2Var2 = this.p;
            if (((z10) yj2Var2.e).k) {
                t50 t50Var2 = this.t;
                is4 is4Var = (is4) yj2Var2.c;
                t50Var2.d(is4Var.R, is4Var.S);
            }
        }
        dp8 dp8Var = this.m;
        if (dp8Var != null) {
            this.t.f(dp8Var);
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
        d50 d50Var = this.n;
        if (d50Var != null) {
            Object obj = this.p.e;
            d50Var.v0(new am5((byte) 14));
            if (z2) {
                this.U = true;
                yj2 yj2Var3 = this.p;
                y10 a2 = ((z10) yj2Var3.e).a();
                a2.h = this.T;
                this.p = yj2Var3.c(new z10(a2));
                yj2 yj2Var4 = this.o;
                if (yj2Var4 != null) {
                    y10 a3 = ((z10) yj2Var4.e).a();
                    a3.h = this.T;
                    this.o = yj2Var4.c(new z10(a3));
                }
                this.n.e(this.T);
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
            t50 t50Var = this.t;
            w50 w50Var = t50Var.e;
            w50Var.e();
            if (w50Var.u == -9223372036854775807L) {
                w50Var.h.a(0);
            }
            w50Var.w = w50Var.a();
            if (!t50Var.j || t50Var.c()) {
                t50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            t50 t50Var = this.t;
            w50 w50Var = t50Var.e;
            if (w50Var.u != -9223372036854775807L) {
                w50Var.b.getClass();
                w50Var.u = pmc.T(SystemClock.elapsedRealtime());
            }
            w50Var.j = pmc.Z(w50Var.e, w50Var.a());
            w50Var.h.a(0);
            if (!t50Var.j || t50Var.c()) {
                t50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            t50 t50Var = this.t;
            if (!t50Var.j) {
                t50Var.j = true;
                w50 w50Var = t50Var.e;
                long b = t50Var.b();
                w50Var.w = w50Var.a();
                w50Var.b.getClass();
                w50Var.u = pmc.T(SystemClock.elapsedRealtime());
                w50Var.x = b;
                t50Var.a.stop();
                t50Var.o = 0;
            }
        }
    }

    public final void t() {
        if (!this.O && p() && e()) {
            s();
            this.O = true;
        }
    }

    public final void u(long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed3.u(long):void");
    }

    public final void v() {
        yj2 yj2Var = this.p;
        if (yj2Var != null) {
            yj2 yj2Var2 = this.o;
            if (yj2Var2 != null) {
                this.p = yj2Var2;
                this.o = null;
                yj2Var = yj2Var2;
            }
            try {
                this.p = this.p.c(((v50) this.r).c(i((is4) yj2Var.d)));
            } catch (u10 e) {
                kja.l(new b50(e, (is4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        xu5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((w30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        r30 r30Var = this.q;
        if (r30Var != null) {
            ji9 ji9Var = r30Var.a;
            for (int i = 0; i < ji9Var.d; i++) {
                w30 w30Var = (w30) ji9Var.get(i);
                w30Var.c(u30.d);
                w30Var.reset();
            }
            r30Var.b.clear();
            r30Var.c = new ByteBuffer[0];
            s30 s30Var = s30.e;
            r30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            t50 t50Var = this.t;
            jo8 jo8Var = this.x;
            AudioTrack audioTrack = t50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(pmc.h(jo8Var.a, 0.1f, 8.0f)).setPitch(pmc.h(jo8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                lqd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            w50 w50Var = t50Var.e;
            w50Var.i = audioTrack.getPlaybackParams().getSpeed();
            w50Var.h.a(0);
            w50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new jo8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(a20 a20Var) {
        if (a20Var.equals(this.r)) {
            return;
        }
        ((v50) this.r).d();
        this.r = a20Var;
        bd3 bd3Var = this.s;
        if (bd3Var != null) {
            v50 v50Var = (v50) a20Var;
            v50Var.f();
            ve6 ve6Var = v50Var.e;
            if (ve6Var == null) {
                ve6Var = new ve6(Thread.currentThread());
                v50Var.e = ve6Var;
            }
            ve6Var.a(bd3Var);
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
