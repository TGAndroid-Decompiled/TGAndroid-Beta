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
public final class jc3 implements v40 {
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
    public final p17 b;
    public boolean b0;
    public final mj1 c;
    public long c0;
    public final ccc d;
    public long d0;
    public final zyb e;
    public Handler e0;
    public final zyb f;
    public final te9 g;
    public final ArrayDeque h;
    public byte i;
    public hc3 j;
    public final sz0 k;
    public final sz0 l;
    public ol8 m;
    public s40 n;
    public ej2 o;
    public ej2 p;
    public i30 q;
    public r10 r;
    public gc3 s;
    public i50 t;
    public o00 u;
    public ic3 v;
    public ic3 w;
    public uk8 x;
    public boolean y;
    public long z;

    public jc3(a40 a40Var) {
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
        this.b = (p17) a40Var.d;
        this.i = (byte) 0;
        this.r = (k50) a40Var.f;
        ?? cg0Var = new cg0();
        this.c = cg0Var;
        ?? cg0Var2 = new cg0();
        cg0Var2.m = hic.b;
        this.d = cg0Var2;
        this.e = new zyb((byte) 1);
        this.f = new zyb((byte) 0);
        this.g = ks5.v(cg0Var2, cg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        uk8 uk8Var = uk8.d;
        this.w = new ic3(uk8Var, 0L, 0L);
        this.x = uk8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.k(int, java.nio.ByteBuffer):int");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.B(java.nio.ByteBuffer):void");
    }

    public final void C(uk8 uk8Var) {
        if (E()) {
            this.x = uk8Var;
            x();
            return;
        }
        uk8 uk8Var2 = new uk8(hic.h(uk8Var.a, 0.1f, 8.0f), hic.h(uk8Var.b, 0.1f, 8.0f));
        this.x = uk8Var2;
        ic3 ic3Var = new ic3(uk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ic3Var;
        } else {
            this.w = ic3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ej2 ej2Var = this.p;
        this.q = (i30) ej2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((wxb) ej2Var.g) != wxb.a && ej2Var.h != null) {
                txb txbVar = new txb();
                ej2 ej2Var2 = this.p;
                ((wxb) ej2Var2.g).g(ej2Var2.h, txbVar);
                j2 += txbVar.e;
            }
        }
        i30 i30Var = this.q;
        k30 k30Var = new k30();
        ej2 ej2Var3 = this.p;
        k30Var.b = (wxb) ej2Var3.g;
        k30Var.c = ej2Var3.h;
        k30Var.a = j2;
        l30 a = k30Var.a();
        te9 te9Var = i30Var.a;
        ArrayList arrayList = i30Var.b;
        arrayList.clear();
        i30Var.d = false;
        for (int i = 0; i < te9Var.d; i++) {
            n30 n30Var = (n30) te9Var.get(i);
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
        ej2 ej2Var = this.p;
        if (ej2Var != null && ((q10) ej2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        uk8 uk8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        p17 p17Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((er4) this.p.c).Q;
                uk8Var = this.x;
                zta ztaVar = (zta) p17Var.d;
                float f = uk8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                v2f.f(z);
                if (ztaVar.b != f) {
                    ztaVar.b = f;
                    ztaVar.h = true;
                }
                float f2 = uk8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v2f.f(z2);
                if (ztaVar.c != f2) {
                    ztaVar.c = f2;
                    ztaVar.h = true;
                }
            } else {
                uk8Var = uk8.d;
            }
            this.x = uk8Var;
        } else {
            uk8Var = uk8.d;
        }
        uk8 uk8Var2 = uk8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((er4) this.p.c).Q;
            z3 = this.y;
            ((vqa) p17Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new ic3(uk8Var2, Math.max(0L, j), hic.Z(((q10) this.p.e).b, l())));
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
            r40 r40Var = new r40(q10Var.b, q10Var.c, q10Var.a, q10Var.f, (er4) this.p.c, q10Var.e, e);
            s40 s40Var = this.n;
            if (s40Var != null) {
                s40Var.g0(r40Var);
            }
            throw r40Var;
        }
    }

    public final void c(p40 p40Var) {
        int i;
        i30 i30Var;
        er4 er4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            gc3 gc3Var = new gc3(this);
            this.s = gc3Var;
            k50 k50Var = (k50) this.r;
            k50Var.f();
            dc6 dc6Var = k50Var.e;
            if (dc6Var == null) {
                dc6Var = new dc6(Thread.currentThread());
                k50Var.e = dc6Var;
            }
            dc6Var.a(gc3Var);
        }
        er4 er4Var2 = p40Var.a;
        String str = er4Var2.t;
        int i3 = er4Var2.N;
        int i4 = er4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            v2f.f(hic.N(i4));
            int u = hic.u(i4) * i3;
            ?? cs5Var = new cs5(4);
            cs5Var.d(this.g);
            cs5Var.c(this.e);
            n30[] n30VarArr = (n30[]) this.b.b;
            int length = n30VarArr.length;
            l1f.a(length, n30VarArr);
            cs5Var.e(length);
            System.arraycopy(n30VarArr, 0, cs5Var.a, cs5Var.b, length);
            cs5Var.b += length;
            i30 i30Var2 = new i30(cs5Var.f());
            if (i30Var2.equals(this.q)) {
                i30Var2 = this.q;
            }
            int i6 = er4Var2.R;
            int i7 = er4Var2.S;
            ccc cccVar = this.d;
            cccVar.i = i6;
            cccVar.j = i7;
            this.c.i = p40Var.b;
            j30 j30Var = new j30(er4Var2.P, i3, i4);
            try {
                te9 te9Var = i30Var2.a;
                if (!j30Var.equals(j30.e)) {
                    for (int i8 = 0; i8 < te9Var.d; i8++) {
                        n30 n30Var = (n30) te9Var.get(i8);
                        j30 e = n30Var.e(j30Var);
                        if (n30Var.isActive()) {
                            v2f.p(!e.equals(j30.e));
                            j30Var = e;
                        }
                    }
                    int i9 = j30Var.b;
                    int i10 = j30Var.c;
                    dr4 a = er4Var2.a();
                    a.P = i10;
                    a.O = j30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = er4Var2.O;
                    }
                    a.N = i5;
                    er4 er4Var3 = new er4(a);
                    i = u;
                    i30Var = i30Var2;
                    i2 = hic.u(i10) * i9;
                    er4Var = er4Var3;
                } else {
                    throw new m30(j30Var);
                }
            } catch (m30 e2) {
                throw new q40(e2, er4Var2);
            }
        } else {
            is5 is5Var = ks5.b;
            i = -1;
            i30Var = new i30(te9.e);
            er4Var = er4Var2;
            i2 = -1;
        }
        m10 i11 = i(er4Var);
        er4 er4Var4 = (er4) i11.a;
        try {
            q10 c = ((k50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    wxb wxbVar = p40Var.c;
                    t37 t37Var = p40Var.d;
                    if (t37Var != null) {
                        obj = t37Var.a;
                    } else {
                        obj = null;
                    }
                    ej2 ej2Var = new ej2(er4Var2, er4Var, i, i2, c, i30Var, wxbVar, obj);
                    if (p()) {
                        this.o = ej2Var;
                        return;
                    } else {
                        this.p = ej2Var;
                        return;
                    }
                }
                throw new q40("Invalid output channel config (isOffload=" + z + ")", er4Var4);
            }
            throw new q40("Invalid output encoding (isOffload=" + z + ")", er4Var4);
        } catch (l10 e3) {
            throw new q40(e3, er4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.e():boolean");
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
            this.w = new ic3(this.x, 0L, 0L);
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
            ej2 ej2Var = this.o;
            if (ej2Var != null) {
                this.p = ej2Var;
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
            dc6 dc6Var = i50Var.i;
            Handler q = hic.q(null);
            synchronized (i50.s) {
                ScheduledExecutorService scheduledExecutorService = i50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new v30((byte) 9));
                    i50.t = scheduledExecutorService;
                }
                i50.u++;
                scheduledExecutorService.schedule(new bw6(audioTrack, q, dc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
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
            return hic.Z(((q10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = pre.b(((q10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        return hic.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        yta ytaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), hic.Z(((q10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((ic3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (ic3) arrayDeque.remove();
            }
            ic3 ic3Var = this.w;
            long j2 = min - ic3Var.c;
            long D = hic.D(j2, ic3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            p17 p17Var = this.b;
            if (isEmpty) {
                zta ztaVar = (zta) p17Var.d;
                if (ztaVar.isActive()) {
                    if (ztaVar.m >= 1024) {
                        long j3 = ztaVar.l;
                        ztaVar.i.getClass();
                        long o = j3 - (ytaVar.i.o() * (ytaVar.j * ytaVar.b));
                        int i = ztaVar.g.a;
                        int i2 = ztaVar.f.a;
                        long j4 = ztaVar.m;
                        if (i == i2) {
                            j2 = hic.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = hic.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (ztaVar.b * j2);
                    }
                }
                ic3 ic3Var2 = this.w;
                j = ic3Var2.b + j2;
                ic3Var2.d = j2 - D;
            } else {
                ic3 ic3Var3 = this.w;
                j = ic3Var3.b + D + ic3Var3.d;
            }
            long j5 = ((vqa) p17Var.c).l;
            long Z = hic.Z(((q10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = hic.Z(((q10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new ce2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final m10 i(er4 er4Var) {
        ?? obj = new Object();
        obj.a = er4Var;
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
        obj2.a = (er4) obj.a;
        obj2.b = (o00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(er4 er4Var) {
        boolean z;
        if (hic.N(er4Var.Q) && er4Var.Q != 2) {
            dr4 a = er4Var.a();
            a.P = 2;
            er4Var = new er4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((k50) this.r).b(i(er4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                i50 i50Var = this.t;
                i50Var.getClass();
                if (l > hic.b0(a, i50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
            ((k50) ((jc3) sz0Var.d).r).getClass();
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
            boolean N = hic.N(q10Var.a);
            ej2 ej2Var = this.p;
            if (N) {
                b = ((q10) ej2Var.e).b * ej2Var.b;
            } else {
                int i2 = ((er4) ej2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = pre.b(((q10) ej2Var.e).a);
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
        hc3 hc3Var = new hc3(this, (q10) this.p.e);
        this.j = hc3Var;
        i50Var.i.a(hc3Var);
        if (this.t.c()) {
            ej2 ej2Var2 = this.p;
            if (((q10) ej2Var2.e).k) {
                i50 i50Var2 = this.t;
                er4 er4Var = (er4) ej2Var2.c;
                i50Var2.d(er4Var.R, er4Var.S);
            }
        }
        ol8 ol8Var = this.m;
        if (ol8Var != null) {
            this.t.f(ol8Var);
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
            s40Var.K(new lj5((byte) 14));
            if (z2) {
                this.U = true;
                ej2 ej2Var3 = this.p;
                p10 a2 = ((q10) ej2Var3.e).a();
                a2.h = this.T;
                this.p = ej2Var3.c(new q10(a2));
                ej2 ej2Var4 = this.o;
                if (ej2Var4 != null) {
                    p10 a3 = ((q10) ej2Var4.e).a();
                    a3.h = this.T;
                    this.o = ej2Var4.c(new q10(a3));
                }
                this.n.f(this.T);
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
                l50Var.u = hic.T(SystemClock.elapsedRealtime());
            }
            l50Var.j = hic.Z(l50Var.e, l50Var.a());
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
                l50Var.u = hic.T(SystemClock.elapsedRealtime());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc3.u(long):void");
    }

    public final void v() {
        ej2 ej2Var = this.p;
        if (ej2Var != null) {
            ej2 ej2Var2 = this.o;
            if (ej2Var2 != null) {
                this.p = ej2Var2;
                this.o = null;
                ej2Var = ej2Var2;
            }
            try {
                this.p = this.p.c(((k50) this.r).c(i((er4) ej2Var.d)));
            } catch (l10 e) {
                cqa.k(new q40(e, (er4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        is5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((n30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        i30 i30Var = this.q;
        if (i30Var != null) {
            te9 te9Var = i30Var.a;
            for (int i = 0; i < te9Var.d; i++) {
                n30 n30Var = (n30) te9Var.get(i);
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
            uk8 uk8Var = this.x;
            AudioTrack audioTrack = i50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(hic.h(uk8Var.a, 0.1f, 8.0f)).setPitch(hic.h(uk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                amd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            l50 l50Var = i50Var.e;
            l50Var.i = audioTrack.getPlaybackParams().getSpeed();
            l50Var.h.a(0);
            l50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new uk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(r10 r10Var) {
        if (r10Var.equals(this.r)) {
            return;
        }
        ((k50) this.r).d();
        this.r = r10Var;
        gc3 gc3Var = this.s;
        if (gc3Var != null) {
            k50 k50Var = (k50) r10Var;
            k50Var.f();
            dc6 dc6Var = k50Var.e;
            if (dc6Var == null) {
                dc6Var = new dc6(Thread.currentThread());
                k50Var.e = dc6Var;
            }
            dc6Var.a(gc3Var);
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
