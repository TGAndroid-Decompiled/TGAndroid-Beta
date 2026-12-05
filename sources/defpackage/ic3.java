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
public final class ic3 implements v40 {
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
    public tb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final z17 b;
    public boolean b0;
    public final lj1 c;
    public long c0;
    public final rdc d;
    public long d0;
    public final o0c e;
    public Handler e0;
    public final o0c f;
    public final yf9 g;
    public final ArrayDeque h;
    public byte i;
    public gc3 j;
    public final sz0 k;
    public final sz0 l;
    public vm8 m;
    public s40 n;
    public dj2 o;
    public dj2 p;
    public i30 q;
    public r10 r;
    public fc3 s;
    public i50 t;
    public o00 u;
    public hc3 v;
    public hc3 w;
    public bm8 x;
    public boolean y;
    public long z;

    public ic3(a40 a40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) a40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = o00.i;
        this.b = (z17) a40Var.d;
        this.i = (byte) 0;
        this.r = (k50) a40Var.f;
        ?? cg0Var = new cg0();
        this.c = cg0Var;
        ?? cg0Var2 = new cg0();
        cg0Var2.m = wjc.b;
        this.d = cg0Var2;
        this.e = new o0c((byte) 1);
        this.f = new o0c((byte) 0);
        this.g = rs5.v(cg0Var2, cg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        bm8 bm8Var = bm8.d;
        this.w = new hc3(bm8Var, 0L, 0L);
        this.x = bm8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new sz0(this);
        this.l = new sz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(tb0 tb0Var) {
        if (this.V.equals(tb0Var)) {
            return;
        }
        tb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = tb0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.B(java.nio.ByteBuffer):void");
    }

    public final void C(bm8 bm8Var) {
        if (E()) {
            this.x = bm8Var;
            x();
            return;
        }
        bm8 bm8Var2 = new bm8(wjc.h(bm8Var.a, 0.1f, 8.0f), wjc.h(bm8Var.b, 0.1f, 8.0f));
        this.x = bm8Var2;
        hc3 hc3Var = new hc3(bm8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = hc3Var;
        } else {
            this.w = hc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        dj2 dj2Var = this.p;
        this.q = (i30) dj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((nzb) dj2Var.g) != nzb.a && dj2Var.h != null) {
                kzb kzbVar = new kzb();
                dj2 dj2Var2 = this.p;
                ((nzb) dj2Var2.g).g(dj2Var2.h, kzbVar);
                j2 += kzbVar.e;
            }
        }
        i30 i30Var = this.q;
        k30 k30Var = new k30();
        dj2 dj2Var3 = this.p;
        k30Var.b = (nzb) dj2Var3.g;
        k30Var.c = dj2Var3.h;
        k30Var.a = j2;
        l30 a = k30Var.a();
        yf9 yf9Var = i30Var.a;
        ArrayList arrayList = i30Var.b;
        arrayList.clear();
        i30Var.d = false;
        for (int i = 0; i < yf9Var.d; i++) {
            n30 n30Var = (n30) yf9Var.get(i);
            n30Var.c(a);
            if (n30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = n30Var.g(j3);
                a = obj.a();
                arrayList.add(n30Var);
            }
        }
        i30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= i30Var.a(); i2++) {
            i30Var.c[i2] = ((n30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        dj2 dj2Var = this.p;
        if (dj2Var != null && ((q10) dj2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        bm8 bm8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        z17 z17Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((mr4) this.p.c).Q;
                bm8Var = this.x;
                mva mvaVar = (mva) z17Var.d;
                float f = bm8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                q4f.f(z);
                if (mvaVar.b != f) {
                    mvaVar.b = f;
                    mvaVar.h = true;
                }
                float f2 = bm8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q4f.f(z2);
                if (mvaVar.c != f2) {
                    mvaVar.c = f2;
                    mvaVar.h = true;
                }
            } else {
                bm8Var = bm8.d;
            }
            this.x = bm8Var;
        } else {
            bm8Var = bm8.d;
        }
        bm8 bm8Var2 = bm8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((mr4) this.p.c).Q;
            z3 = this.y;
            ((bsa) z17Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new hc3(bm8Var2, Math.max(0L, j), wjc.Z(((q10) this.p.e).b, l())));
        D(j);
        s40 s40Var = this.n;
        if (s40Var != null) {
            s40Var.i(this.y);
        }
    }

    public final i50 b(q10 q10Var) {
        try {
            return ((k50) this.r).a(q10Var);
        } catch (o10 e) {
            r40 r40Var = new r40(q10Var.b, q10Var.c, q10Var.a, q10Var.f, (mr4) this.p.c, q10Var.e, e);
            s40 s40Var = this.n;
            if (s40Var != null) {
                s40Var.d0(r40Var);
            }
            throw r40Var;
        }
    }

    public final void c(p40 p40Var) {
        int i;
        i30 i30Var;
        mr4 mr4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            fc3 fc3Var = new fc3(this);
            this.s = fc3Var;
            k50 k50Var = (k50) this.r;
            k50Var.f();
            nc6 nc6Var = k50Var.e;
            if (nc6Var == null) {
                nc6Var = new nc6(Thread.currentThread());
                k50Var.e = nc6Var;
            }
            nc6Var.a(fc3Var);
        }
        mr4 mr4Var2 = p40Var.a;
        String str = mr4Var2.t;
        int i3 = mr4Var2.N;
        int i4 = mr4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            q4f.f(wjc.N(i4));
            int u = wjc.u(i4) * i3;
            ?? js5Var = new js5(4);
            js5Var.d(this.g);
            js5Var.c(this.e);
            n30[] n30VarArr = (n30[]) this.b.b;
            int length = n30VarArr.length;
            e3f.a(length, n30VarArr);
            js5Var.e(length);
            System.arraycopy(n30VarArr, 0, js5Var.a, js5Var.b, length);
            js5Var.b += length;
            i30 i30Var2 = new i30(js5Var.f());
            if (i30Var2.equals(this.q)) {
                i30Var2 = this.q;
            }
            int i6 = mr4Var2.R;
            int i7 = mr4Var2.S;
            rdc rdcVar = this.d;
            rdcVar.i = i6;
            rdcVar.j = i7;
            this.c.i = p40Var.b;
            j30 j30Var = new j30(mr4Var2.P, i3, i4);
            try {
                yf9 yf9Var = i30Var2.a;
                if (!j30Var.equals(j30.e)) {
                    for (int i8 = 0; i8 < yf9Var.d; i8++) {
                        n30 n30Var = (n30) yf9Var.get(i8);
                        j30 e = n30Var.e(j30Var);
                        if (n30Var.isActive()) {
                            q4f.p(!e.equals(j30.e));
                            j30Var = e;
                        }
                    }
                    int i9 = j30Var.b;
                    int i10 = j30Var.c;
                    lr4 a = mr4Var2.a();
                    a.P = i10;
                    a.O = j30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = mr4Var2.O;
                    }
                    a.N = i5;
                    mr4 mr4Var3 = new mr4(a);
                    i = u;
                    i30Var = i30Var2;
                    i2 = wjc.u(i10) * i9;
                    mr4Var = mr4Var3;
                } else {
                    throw new m30(j30Var);
                }
            } catch (m30 e2) {
                throw new q40(e2, mr4Var2);
            }
        } else {
            ps5 ps5Var = rs5.b;
            i = -1;
            i30Var = new i30(yf9.e);
            mr4Var = mr4Var2;
            i2 = -1;
        }
        m10 i11 = i(mr4Var);
        mr4 mr4Var4 = (mr4) i11.a;
        try {
            q10 c = ((k50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    nzb nzbVar = p40Var.c;
                    d47 d47Var = p40Var.d;
                    if (d47Var != null) {
                        obj = d47Var.a;
                    } else {
                        obj = null;
                    }
                    dj2 dj2Var = new dj2(mr4Var2, mr4Var, i, i2, c, i30Var, nzbVar, obj);
                    if (p()) {
                        this.o = dj2Var;
                        return;
                    } else {
                        this.p = dj2Var;
                        return;
                    }
                }
                throw new q40("Invalid output channel config (isOffload=" + z + ")", mr4Var4);
            }
            throw new q40("Invalid output encoding (isOffload=" + z + ")", mr4Var4);
        } catch (l10 e3) {
            throw new q40(e3, mr4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.e():boolean");
    }

    public final void f() {
        d50 d50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new hc3(this.x, 0L, 0L);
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
            dj2 dj2Var = this.o;
            if (dj2Var != null) {
                this.p = dj2Var;
                this.o = null;
            }
            i50 i50Var = this.t;
            if (i50Var.e.d.getPlayState() == 3) {
                i50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && i50Var.c()) {
                h50 h50Var = i50Var.h;
                h50Var.getClass();
                h50Var.a();
            }
            if (i >= 24 && (d50Var = i50Var.d) != null) {
                d50Var.b();
                i50Var.d = null;
            }
            AudioTrack audioTrack = i50Var.a;
            nc6 nc6Var = i50Var.i;
            Handler q = wjc.q(null);
            synchronized (i50.s) {
                ScheduledExecutorService scheduledExecutorService = i50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new v30((byte) 9));
                    i50.t = scheduledExecutorService;
                }
                i50.u++;
                scheduledExecutorService.schedule(new lw6(audioTrack, q, nc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        sz0 sz0Var = this.l;
        sz0Var.c = null;
        sz0Var.a = -9223372036854775807L;
        sz0Var.b = -9223372036854775807L;
        sz0 sz0Var2 = this.k;
        sz0Var2.c = null;
        sz0Var2.a = -9223372036854775807L;
        sz0Var2.b = -9223372036854775807L;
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
            return wjc.Z(((q10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = fte.b(((q10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        return wjc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        lva lvaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), wjc.Z(((q10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((hc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (hc3) arrayDeque.remove();
            }
            hc3 hc3Var = this.w;
            long j2 = min - hc3Var.c;
            long D = wjc.D(j2, hc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            z17 z17Var = this.b;
            if (isEmpty) {
                mva mvaVar = (mva) z17Var.d;
                if (mvaVar.isActive()) {
                    if (mvaVar.m >= 1024) {
                        long j3 = mvaVar.l;
                        mvaVar.i.getClass();
                        long o = j3 - (lvaVar.i.o() * (lvaVar.j * lvaVar.b));
                        int i = mvaVar.g.a;
                        int i2 = mvaVar.f.a;
                        long j4 = mvaVar.m;
                        if (i == i2) {
                            j2 = wjc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = wjc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (mvaVar.b * j2);
                    }
                }
                hc3 hc3Var2 = this.w;
                j = hc3Var2.b + j2;
                hc3Var2.d = j2 - D;
            } else {
                hc3 hc3Var3 = this.w;
                j = hc3Var3.b + D + hc3Var3.d;
            }
            long j5 = ((bsa) z17Var.c).l;
            long Z = wjc.Z(((q10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = wjc.Z(((q10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new be2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final m10 i(mr4 mr4Var) {
        ?? obj = new Object();
        obj.a = mr4Var;
        obj.b = o00.i;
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
        obj2.a = (mr4) obj.a;
        obj2.b = (o00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(mr4 mr4Var) {
        boolean z;
        if (wjc.N(mr4Var.Q) && mr4Var.Q != 2) {
            lr4 a = mr4Var.a();
            a.P = 2;
            mr4Var = new mr4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((k50) this.r).b(i(mr4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                i50 i50Var = this.t;
                i50Var.getClass();
                if (l > wjc.b0(a, i50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        i50 i50Var;
        boolean z;
        sz0 sz0Var = this.k;
        boolean z2 = false;
        if (((Exception) sz0Var.c) != null) {
            ((k50) ((ic3) sz0Var.d).r).getClass();
            synchronized (i50.s) {
                if (i50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < sz0Var.b) {
                return false;
            }
        }
        try {
            i50Var = b((q10) this.p.e);
        } catch (r40 e) {
            q10 q10Var = (q10) this.p.e;
            int i = q10Var.f;
            boolean N = wjc.N(q10Var.a);
            dj2 dj2Var = this.p;
            if (N) {
                b = ((q10) dj2Var.e).b * dj2Var.b;
            } else {
                int i2 = ((mr4) dj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = fte.b(((q10) dj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            q10 q10Var2 = (q10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(q10Var2.b, q10Var2.c, q10Var2.a));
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
                p10 a = ((q10) this.p.e).a();
                a.f = i;
                q10 q10Var3 = new q10(a);
                try {
                    i50 b2 = b(q10Var3);
                    this.p = this.p.c(q10Var3);
                    i50Var = b2;
                } catch (r40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((q10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = i50Var;
        gc3 gc3Var = new gc3(this, (q10) this.p.e);
        this.j = gc3Var;
        i50Var.i.a(gc3Var);
        if (this.t.c()) {
            dj2 dj2Var2 = this.p;
            if (((q10) dj2Var2.e).k) {
                i50 i50Var2 = this.t;
                mr4 mr4Var = (mr4) dj2Var2.c;
                i50Var2.d(mr4Var.R, mr4Var.S);
            }
        }
        vm8 vm8Var = this.m;
        if (vm8Var != null) {
            this.t.f(vm8Var);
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
        s40 s40Var = this.n;
        if (s40Var != null) {
            Object obj = this.p.e;
            s40Var.I(new tj5((byte) 14));
            if (z2) {
                this.U = true;
                dj2 dj2Var3 = this.p;
                p10 a2 = ((q10) dj2Var3.e).a();
                a2.h = this.T;
                this.p = dj2Var3.c(new q10(a2));
                dj2 dj2Var4 = this.o;
                if (dj2Var4 != null) {
                    p10 a3 = ((q10) dj2Var4.e).a();
                    a3.h = this.T;
                    this.o = dj2Var4.c(new q10(a3));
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
            i50 i50Var = this.t;
            l50 l50Var = i50Var.e;
            l50Var.e();
            if (l50Var.u == -9223372036854775807L) {
                l50Var.h.a(0);
            }
            l50Var.w = l50Var.a();
            if (!i50Var.j || i50Var.c()) {
                i50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            i50 i50Var = this.t;
            l50 l50Var = i50Var.e;
            if (l50Var.u != -9223372036854775807L) {
                l50Var.b.getClass();
                l50Var.u = wjc.T(SystemClock.elapsedRealtime());
            }
            l50Var.j = wjc.Z(l50Var.e, l50Var.a());
            l50Var.h.a(0);
            if (!i50Var.j || i50Var.c()) {
                i50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            i50 i50Var = this.t;
            if (!i50Var.j) {
                i50Var.j = true;
                l50 l50Var = i50Var.e;
                long b = i50Var.b();
                l50Var.w = l50Var.a();
                l50Var.b.getClass();
                l50Var.u = wjc.T(SystemClock.elapsedRealtime());
                l50Var.x = b;
                i50Var.a.stop();
                i50Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.u(long):void");
    }

    public final void v() {
        dj2 dj2Var = this.p;
        if (dj2Var != null) {
            dj2 dj2Var2 = this.o;
            if (dj2Var2 != null) {
                this.p = dj2Var2;
                this.o = null;
                dj2Var = dj2Var2;
            }
            try {
                this.p = this.p.c(((k50) this.r).c(i((mr4) dj2Var.d)));
            } catch (l10 e) {
                rla.l(new q40(e, (mr4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        ps5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((n30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        i30 i30Var = this.q;
        if (i30Var != null) {
            yf9 yf9Var = i30Var.a;
            for (int i = 0; i < yf9Var.d; i++) {
                n30 n30Var = (n30) yf9Var.get(i);
                n30Var.c(l30.d);
                n30Var.reset();
            }
            i30Var.b.clear();
            i30Var.c = new ByteBuffer[0];
            j30 j30Var = j30.e;
            i30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            i50 i50Var = this.t;
            bm8 bm8Var = this.x;
            AudioTrack audioTrack = i50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(wjc.h(bm8Var.a, 0.1f, 8.0f)).setPitch(wjc.h(bm8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                qnd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            l50 l50Var = i50Var.e;
            l50Var.i = audioTrack.getPlaybackParams().getSpeed();
            l50Var.h.a(0);
            l50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new bm8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(r10 r10Var) {
        if (r10Var.equals(this.r)) {
            return;
        }
        ((k50) this.r).d();
        this.r = r10Var;
        fc3 fc3Var = this.s;
        if (fc3Var != null) {
            k50 k50Var = (k50) r10Var;
            k50Var.f();
            nc6 nc6Var = k50Var.e;
            if (nc6Var == null) {
                nc6Var = new nc6(Thread.currentThread());
                k50Var.e = nc6Var;
            }
            nc6Var.a(fc3Var);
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
