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
public final class qc3 implements f50 {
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
    public dc0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final x27 b;
    public boolean b0;
    public final tj1 c;
    public long c0;
    public final lec d;
    public long d0;
    public final k1c e;
    public Handler e0;
    public final k1c f;
    public final dh9 g;
    public final ArrayDeque h;
    public byte i;
    public oc3 j;
    public final c01 k;
    public final c01 l;
    public zn8 m;
    public c50 n;
    public mj2 o;
    public mj2 p;
    public r30 q;
    public a20 r;
    public nc3 s;
    public s50 t;
    public x00 u;
    public pc3 v;
    public pc3 w;
    public fn8 x;
    public boolean y;
    public long z;

    public qc3(k40 k40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) k40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = x00.i;
        this.b = (x27) k40Var.d;
        this.i = (byte) 0;
        this.r = (u50) k40Var.f;
        ?? mg0Var = new mg0();
        this.c = mg0Var;
        ?? mg0Var2 = new mg0();
        mg0Var2.m = nkc.b;
        this.d = mg0Var2;
        this.e = new k1c((byte) 1);
        this.f = new k1c((byte) 0);
        this.g = bu5.v(mg0Var2, mg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        fn8 fn8Var = fn8.d;
        this.w = new pc3(fn8Var, 0L, 0L);
        this.x = fn8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(dc0 dc0Var) {
        if (this.V.equals(dc0Var)) {
            return;
        }
        dc0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = dc0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.B(java.nio.ByteBuffer):void");
    }

    public final void C(fn8 fn8Var) {
        if (E()) {
            this.x = fn8Var;
            x();
            return;
        }
        fn8 fn8Var2 = new fn8(nkc.h(fn8Var.a, 0.1f, 8.0f), nkc.h(fn8Var.b, 0.1f, 8.0f));
        this.x = fn8Var2;
        pc3 pc3Var = new pc3(fn8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = pc3Var;
        } else {
            this.w = pc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        mj2 mj2Var = this.p;
        this.q = (r30) mj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((j0c) mj2Var.g) != j0c.a && mj2Var.h != null) {
                g0c g0cVar = new g0c();
                mj2 mj2Var2 = this.p;
                ((j0c) mj2Var2.g).g(mj2Var2.h, g0cVar);
                j2 += g0cVar.e;
            }
        }
        r30 r30Var = this.q;
        t30 t30Var = new t30();
        mj2 mj2Var3 = this.p;
        t30Var.b = (j0c) mj2Var3.g;
        t30Var.c = mj2Var3.h;
        t30Var.a = j2;
        u30 a = t30Var.a();
        dh9 dh9Var = r30Var.a;
        ArrayList arrayList = r30Var.b;
        arrayList.clear();
        r30Var.d = false;
        for (int i = 0; i < dh9Var.d; i++) {
            w30 w30Var = (w30) dh9Var.get(i);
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
        mj2 mj2Var = this.p;
        if (mj2Var != null && ((z10) mj2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        fn8 fn8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        x27 x27Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((sr4) this.p.c).Q;
                fn8Var = this.x;
                kwa kwaVar = (kwa) x27Var.d;
                float f = fn8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                g5f.f(z);
                if (kwaVar.b != f) {
                    kwaVar.b = f;
                    kwaVar.h = true;
                }
                float f2 = fn8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g5f.f(z2);
                if (kwaVar.c != f2) {
                    kwaVar.c = f2;
                    kwaVar.h = true;
                }
            } else {
                fn8Var = fn8.d;
            }
            this.x = fn8Var;
        } else {
            fn8Var = fn8.d;
        }
        fn8 fn8Var2 = fn8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((sr4) this.p.c).Q;
            z3 = this.y;
            ((dta) x27Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new pc3(fn8Var2, Math.max(0L, j), nkc.Z(((z10) this.p.e).b, l())));
        D(j);
        c50 c50Var = this.n;
        if (c50Var != null) {
            c50Var.h(this.y);
        }
    }

    public final s50 b(z10 z10Var) {
        try {
            return ((u50) this.r).a(z10Var);
        } catch (x10 e) {
            b50 b50Var = new b50(z10Var.b, z10Var.c, z10Var.a, z10Var.f, (sr4) this.p.c, z10Var.e, e);
            c50 c50Var = this.n;
            if (c50Var != null) {
                c50Var.m0(b50Var);
            }
            throw b50Var;
        }
    }

    public final void c(z40 z40Var) {
        int i;
        r30 r30Var;
        sr4 sr4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            nc3 nc3Var = new nc3(this);
            this.s = nc3Var;
            u50 u50Var = (u50) this.r;
            u50Var.f();
            wd6 wd6Var = u50Var.e;
            if (wd6Var == null) {
                wd6Var = new wd6(Thread.currentThread());
                u50Var.e = wd6Var;
            }
            wd6Var.a(nc3Var);
        }
        sr4 sr4Var2 = z40Var.a;
        String str = sr4Var2.t;
        int i3 = sr4Var2.N;
        int i4 = sr4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            g5f.f(nkc.N(i4));
            int u = nkc.u(i4) * i3;
            ?? tt5Var = new tt5(4);
            tt5Var.d(this.g);
            tt5Var.c(this.e);
            w30[] w30VarArr = (w30[]) this.b.b;
            int length = w30VarArr.length;
            v3f.a(length, w30VarArr);
            tt5Var.e(length);
            System.arraycopy(w30VarArr, 0, tt5Var.a, tt5Var.b, length);
            tt5Var.b += length;
            r30 r30Var2 = new r30(tt5Var.f());
            if (r30Var2.equals(this.q)) {
                r30Var2 = this.q;
            }
            int i6 = sr4Var2.R;
            int i7 = sr4Var2.S;
            lec lecVar = this.d;
            lecVar.i = i6;
            lecVar.j = i7;
            this.c.i = z40Var.b;
            s30 s30Var = new s30(sr4Var2.P, i3, i4);
            try {
                dh9 dh9Var = r30Var2.a;
                if (!s30Var.equals(s30.e)) {
                    for (int i8 = 0; i8 < dh9Var.d; i8++) {
                        w30 w30Var = (w30) dh9Var.get(i8);
                        s30 e = w30Var.e(s30Var);
                        if (w30Var.isActive()) {
                            g5f.p(!e.equals(s30.e));
                            s30Var = e;
                        }
                    }
                    int i9 = s30Var.b;
                    int i10 = s30Var.c;
                    rr4 a = sr4Var2.a();
                    a.P = i10;
                    a.O = s30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = sr4Var2.O;
                    }
                    a.N = i5;
                    sr4 sr4Var3 = new sr4(a);
                    i = u;
                    r30Var = r30Var2;
                    i2 = nkc.u(i10) * i9;
                    sr4Var = sr4Var3;
                } else {
                    throw new v30(s30Var);
                }
            } catch (v30 e2) {
                throw new a50(e2, sr4Var2);
            }
        } else {
            zt5 zt5Var = bu5.b;
            i = -1;
            r30Var = new r30(dh9.e);
            sr4Var = sr4Var2;
            i2 = -1;
        }
        v10 i11 = i(sr4Var);
        sr4 sr4Var4 = (sr4) i11.a;
        try {
            z10 c = ((u50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    j0c j0cVar = z40Var.c;
                    b57 b57Var = z40Var.d;
                    if (b57Var != null) {
                        obj = b57Var.a;
                    } else {
                        obj = null;
                    }
                    mj2 mj2Var = new mj2(sr4Var2, sr4Var, i, i2, c, r30Var, j0cVar, obj);
                    if (p()) {
                        this.o = mj2Var;
                        return;
                    } else {
                        this.p = mj2Var;
                        return;
                    }
                }
                throw new a50("Invalid output channel config (isOffload=" + z + ")", sr4Var4);
            }
            throw new a50("Invalid output encoding (isOffload=" + z + ")", sr4Var4);
        } catch (u10 e3) {
            throw new a50(e3, sr4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.e():boolean");
    }

    public final void f() {
        n50 n50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new pc3(this.x, 0L, 0L);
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
            mj2 mj2Var = this.o;
            if (mj2Var != null) {
                this.p = mj2Var;
                this.o = null;
            }
            s50 s50Var = this.t;
            if (s50Var.e.d.getPlayState() == 3) {
                s50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && s50Var.c()) {
                r50 r50Var = s50Var.h;
                r50Var.getClass();
                r50Var.a();
            }
            if (i >= 24 && (n50Var = s50Var.d) != null) {
                n50Var.b();
                s50Var.d = null;
            }
            AudioTrack audioTrack = s50Var.a;
            wd6 wd6Var = s50Var.i;
            Handler q = nkc.q(null);
            synchronized (s50.s) {
                ScheduledExecutorService scheduledExecutorService = s50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new g40((byte) 9));
                    s50.t = scheduledExecutorService;
                }
                s50.u++;
                scheduledExecutorService.schedule(new kx6(audioTrack, q, wd6Var, (byte) 13), 20L, TimeUnit.MILLISECONDS);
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
            return nkc.Z(((z10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = vte.b(((z10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        g5f.p(z);
        return nkc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        jwa jwaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), nkc.Z(((z10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((pc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (pc3) arrayDeque.remove();
            }
            pc3 pc3Var = this.w;
            long j2 = min - pc3Var.c;
            long D = nkc.D(j2, pc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            x27 x27Var = this.b;
            if (isEmpty) {
                kwa kwaVar = (kwa) x27Var.d;
                if (kwaVar.isActive()) {
                    if (kwaVar.m >= 1024) {
                        long j3 = kwaVar.l;
                        kwaVar.i.getClass();
                        long o = j3 - (jwaVar.i.o() * (jwaVar.j * jwaVar.b));
                        int i = kwaVar.g.a;
                        int i2 = kwaVar.f.a;
                        long j4 = kwaVar.m;
                        if (i == i2) {
                            j2 = nkc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = nkc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (kwaVar.b * j2);
                    }
                }
                pc3 pc3Var2 = this.w;
                j = pc3Var2.b + j2;
                pc3Var2.d = j2 - D;
            } else {
                pc3 pc3Var3 = this.w;
                j = pc3Var3.b + D + pc3Var3.d;
            }
            long j5 = ((dta) x27Var.c).l;
            long Z = nkc.Z(((z10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = nkc.Z(((z10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new je2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final v10 i(sr4 sr4Var) {
        ?? obj = new Object();
        obj.a = sr4Var;
        obj.b = x00.i;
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
        obj2.a = (sr4) obj.a;
        obj2.b = (x00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(sr4 sr4Var) {
        boolean z;
        if (nkc.N(sr4Var.Q) && sr4Var.Q != 2) {
            rr4 a = sr4Var.a();
            a.P = 2;
            sr4Var = new sr4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((u50) this.r).b(i(sr4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                s50 s50Var = this.t;
                s50Var.getClass();
                if (l > nkc.b0(a, s50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        s50 s50Var;
        boolean z;
        c01 c01Var = this.k;
        boolean z2 = false;
        if (((Exception) c01Var.c) != null) {
            ((u50) ((qc3) c01Var.d).r).getClass();
            synchronized (s50.s) {
                if (s50.u > 0) {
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
            s50Var = b((z10) this.p.e);
        } catch (b50 e) {
            z10 z10Var = (z10) this.p.e;
            int i = z10Var.f;
            boolean N = nkc.N(z10Var.a);
            mj2 mj2Var = this.p;
            if (N) {
                b = ((z10) mj2Var.e).b * mj2Var.b;
            } else {
                int i2 = ((sr4) mj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = vte.b(((z10) mj2Var.e).a);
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
                    s50 b2 = b(z10Var3);
                    this.p = this.p.c(z10Var3);
                    s50Var = b2;
                } catch (b50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((z10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = s50Var;
        oc3 oc3Var = new oc3(this, (z10) this.p.e);
        this.j = oc3Var;
        s50Var.i.a(oc3Var);
        if (this.t.c()) {
            mj2 mj2Var2 = this.p;
            if (((z10) mj2Var2.e).k) {
                s50 s50Var2 = this.t;
                sr4 sr4Var = (sr4) mj2Var2.c;
                s50Var2.d(sr4Var.R, sr4Var.S);
            }
        }
        zn8 zn8Var = this.m;
        if (zn8Var != null) {
            this.t.f(zn8Var);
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
        c50 c50Var = this.n;
        if (c50Var != null) {
            Object obj = this.p.e;
            c50Var.P(new cl5((byte) 14));
            if (z2) {
                this.U = true;
                mj2 mj2Var3 = this.p;
                y10 a2 = ((z10) mj2Var3.e).a();
                a2.h = this.T;
                this.p = mj2Var3.c(new z10(a2));
                mj2 mj2Var4 = this.o;
                if (mj2Var4 != null) {
                    y10 a3 = ((z10) mj2Var4.e).a();
                    a3.h = this.T;
                    this.o = mj2Var4.c(new z10(a3));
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
            s50 s50Var = this.t;
            v50 v50Var = s50Var.e;
            v50Var.e();
            if (v50Var.u == -9223372036854775807L) {
                v50Var.h.a(0);
            }
            v50Var.w = v50Var.a();
            if (!s50Var.j || s50Var.c()) {
                s50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            s50 s50Var = this.t;
            v50 v50Var = s50Var.e;
            if (v50Var.u != -9223372036854775807L) {
                v50Var.b.getClass();
                v50Var.u = nkc.T(SystemClock.elapsedRealtime());
            }
            v50Var.j = nkc.Z(v50Var.e, v50Var.a());
            v50Var.h.a(0);
            if (!s50Var.j || s50Var.c()) {
                s50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            s50 s50Var = this.t;
            if (!s50Var.j) {
                s50Var.j = true;
                v50 v50Var = s50Var.e;
                long b = s50Var.b();
                v50Var.w = v50Var.a();
                v50Var.b.getClass();
                v50Var.u = nkc.T(SystemClock.elapsedRealtime());
                v50Var.x = b;
                s50Var.a.stop();
                s50Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.u(long):void");
    }

    public final void v() {
        mj2 mj2Var = this.p;
        if (mj2Var != null) {
            mj2 mj2Var2 = this.o;
            if (mj2Var2 != null) {
                this.p = mj2Var2;
                this.o = null;
                mj2Var = mj2Var2;
            }
            try {
                this.p = this.p.c(((u50) this.r).c(i((sr4) mj2Var.d)));
            } catch (u10 e) {
                sma.l(new a50(e, (sr4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        zt5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((w30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        r30 r30Var = this.q;
        if (r30Var != null) {
            dh9 dh9Var = r30Var.a;
            for (int i = 0; i < dh9Var.d; i++) {
                w30 w30Var = (w30) dh9Var.get(i);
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
            s50 s50Var = this.t;
            fn8 fn8Var = this.x;
            AudioTrack audioTrack = s50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(nkc.h(fn8Var.a, 0.1f, 8.0f)).setPitch(nkc.h(fn8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                hod.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            v50 v50Var = s50Var.e;
            v50Var.i = audioTrack.getPlaybackParams().getSpeed();
            v50Var.h.a(0);
            v50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new fn8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(a20 a20Var) {
        if (a20Var.equals(this.r)) {
            return;
        }
        ((u50) this.r).d();
        this.r = a20Var;
        nc3 nc3Var = this.s;
        if (nc3Var != null) {
            u50 u50Var = (u50) a20Var;
            u50Var.f();
            wd6 wd6Var = u50Var.e;
            if (wd6Var == null) {
                wd6Var = new wd6(Thread.currentThread());
                u50Var.e = wd6Var;
            }
            wd6Var.a(nc3Var);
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
