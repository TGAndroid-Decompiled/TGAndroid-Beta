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
public final class sc3 implements f50 {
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
    public final j37 b;
    public boolean b0;
    public final vj1 c;
    public long c0;
    public final qec d;
    public long d0;
    public final q1c e;
    public Handler e0;
    public final q1c f;
    public final mh9 g;
    public final ArrayDeque h;
    public byte i;
    public qc3 j;
    public final c01 k;
    public final c01 l;
    public jo8 m;
    public c50 n;
    public mj2 o;
    public mj2 p;
    public s30 q;
    public b20 r;
    public pc3 s;
    public s50 t;
    public y00 u;
    public rc3 v;
    public rc3 w;
    public pn8 x;
    public boolean y;
    public long z;

    public sc3(k40 k40Var) {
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
        this.b = (j37) k40Var.d;
        this.i = (byte) 0;
        this.r = (u50) k40Var.f;
        ?? mg0Var = new mg0();
        this.c = mg0Var;
        ?? mg0Var2 = new mg0();
        mg0Var2.m = wkc.b;
        this.d = mg0Var2;
        this.e = new q1c((byte) 1);
        this.f = new q1c((byte) 0);
        this.g = cu5.v(mg0Var2, mg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        pn8 pn8Var = pn8.d;
        this.w = new rc3(pn8Var, 0L, 0L);
        this.x = pn8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.k(int, java.nio.ByteBuffer):int");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.B(java.nio.ByteBuffer):void");
    }

    public final void C(pn8 pn8Var) {
        if (E()) {
            this.x = pn8Var;
            x();
            return;
        }
        pn8 pn8Var2 = new pn8(wkc.h(pn8Var.a, 0.1f, 8.0f), wkc.h(pn8Var.b, 0.1f, 8.0f));
        this.x = pn8Var2;
        rc3 rc3Var = new rc3(pn8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = rc3Var;
        } else {
            this.w = rc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        mj2 mj2Var = this.p;
        this.q = (s30) mj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((o0c) mj2Var.g) != o0c.a && mj2Var.h != null) {
                l0c l0cVar = new l0c();
                mj2 mj2Var2 = this.p;
                ((o0c) mj2Var2.g).g(mj2Var2.h, l0cVar);
                j2 += l0cVar.e;
            }
        }
        s30 s30Var = this.q;
        u30 u30Var = new u30();
        mj2 mj2Var3 = this.p;
        u30Var.b = (o0c) mj2Var3.g;
        u30Var.c = mj2Var3.h;
        u30Var.a = j2;
        v30 a = u30Var.a();
        mh9 mh9Var = s30Var.a;
        ArrayList arrayList = s30Var.b;
        arrayList.clear();
        s30Var.d = false;
        for (int i = 0; i < mh9Var.d; i++) {
            x30 x30Var = (x30) mh9Var.get(i);
            x30Var.c(a);
            if (x30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = x30Var.g(j3);
                a = obj.a();
                arrayList.add(x30Var);
            }
        }
        s30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= s30Var.a(); i2++) {
            s30Var.c[i2] = ((x30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        mj2 mj2Var = this.p;
        if (mj2Var != null && ((a20) mj2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        pn8 pn8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        j37 j37Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((ur4) this.p.c).Q;
                pn8Var = this.x;
                qwa qwaVar = (qwa) j37Var.d;
                float f = pn8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                p5f.f(z);
                if (qwaVar.b != f) {
                    qwaVar.b = f;
                    qwaVar.h = true;
                }
                float f2 = pn8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p5f.f(z2);
                if (qwaVar.c != f2) {
                    qwaVar.c = f2;
                    qwaVar.h = true;
                }
            } else {
                pn8Var = pn8.d;
            }
            this.x = pn8Var;
        } else {
            pn8Var = pn8.d;
        }
        pn8 pn8Var2 = pn8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ur4) this.p.c).Q;
            z3 = this.y;
            ((kta) j37Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new rc3(pn8Var2, Math.max(0L, j), wkc.Z(((a20) this.p.e).b, l())));
        D(j);
        c50 c50Var = this.n;
        if (c50Var != null) {
            c50Var.h(this.y);
        }
    }

    public final s50 b(a20 a20Var) {
        try {
            return ((u50) this.r).a(a20Var);
        } catch (y10 e) {
            b50 b50Var = new b50(a20Var.b, a20Var.c, a20Var.a, a20Var.f, (ur4) this.p.c, a20Var.e, e);
            c50 c50Var = this.n;
            if (c50Var != null) {
                c50Var.n0(b50Var);
            }
            throw b50Var;
        }
    }

    public final void c(z40 z40Var) {
        int i;
        s30 s30Var;
        ur4 ur4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            pc3 pc3Var = new pc3(this);
            this.s = pc3Var;
            u50 u50Var = (u50) this.r;
            u50Var.f();
            xd6 xd6Var = u50Var.e;
            if (xd6Var == null) {
                xd6Var = new xd6(Thread.currentThread());
                u50Var.e = xd6Var;
            }
            xd6Var.a(pc3Var);
        }
        ur4 ur4Var2 = z40Var.a;
        String str = ur4Var2.t;
        int i3 = ur4Var2.N;
        int i4 = ur4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            p5f.f(wkc.N(i4));
            int u = wkc.u(i4) * i3;
            ?? ut5Var = new ut5(4);
            ut5Var.d(this.g);
            ut5Var.c(this.e);
            x30[] x30VarArr = (x30[]) this.b.b;
            int length = x30VarArr.length;
            e4f.a(length, x30VarArr);
            ut5Var.e(length);
            System.arraycopy(x30VarArr, 0, ut5Var.a, ut5Var.b, length);
            ut5Var.b += length;
            s30 s30Var2 = new s30(ut5Var.f());
            if (s30Var2.equals(this.q)) {
                s30Var2 = this.q;
            }
            int i6 = ur4Var2.R;
            int i7 = ur4Var2.S;
            qec qecVar = this.d;
            qecVar.i = i6;
            qecVar.j = i7;
            this.c.i = z40Var.b;
            t30 t30Var = new t30(ur4Var2.P, i3, i4);
            try {
                mh9 mh9Var = s30Var2.a;
                if (!t30Var.equals(t30.e)) {
                    for (int i8 = 0; i8 < mh9Var.d; i8++) {
                        x30 x30Var = (x30) mh9Var.get(i8);
                        t30 e = x30Var.e(t30Var);
                        if (x30Var.isActive()) {
                            p5f.p(!e.equals(t30.e));
                            t30Var = e;
                        }
                    }
                    int i9 = t30Var.b;
                    int i10 = t30Var.c;
                    tr4 a = ur4Var2.a();
                    a.P = i10;
                    a.O = t30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = ur4Var2.O;
                    }
                    a.N = i5;
                    ur4 ur4Var3 = new ur4(a);
                    i = u;
                    s30Var = s30Var2;
                    i2 = wkc.u(i10) * i9;
                    ur4Var = ur4Var3;
                } else {
                    throw new w30(t30Var);
                }
            } catch (w30 e2) {
                throw new a50(e2, ur4Var2);
            }
        } else {
            au5 au5Var = cu5.b;
            i = -1;
            s30Var = new s30(mh9.e);
            ur4Var = ur4Var2;
            i2 = -1;
        }
        w10 i11 = i(ur4Var);
        ur4 ur4Var4 = (ur4) i11.a;
        try {
            a20 c = ((u50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    o0c o0cVar = z40Var.c;
                    n57 n57Var = z40Var.d;
                    if (n57Var != null) {
                        obj = n57Var.a;
                    } else {
                        obj = null;
                    }
                    mj2 mj2Var = new mj2(ur4Var2, ur4Var, i, i2, c, s30Var, o0cVar, obj);
                    if (p()) {
                        this.o = mj2Var;
                        return;
                    } else {
                        this.p = mj2Var;
                        return;
                    }
                }
                throw new a50("Invalid output channel config (isOffload=" + z + ")", ur4Var4);
            }
            throw new a50("Invalid output encoding (isOffload=" + z + ")", ur4Var4);
        } catch (v10 e3) {
            throw new a50(e3, ur4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.e():boolean");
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
            this.w = new rc3(this.x, 0L, 0L);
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
            xd6 xd6Var = s50Var.i;
            Handler q = wkc.q(null);
            synchronized (s50.s) {
                ScheduledExecutorService scheduledExecutorService = s50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new g40((byte) 9));
                    s50.t = scheduledExecutorService;
                }
                s50.u++;
                scheduledExecutorService.schedule(new wx6(audioTrack, q, xd6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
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
            return wkc.Z(((a20) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = due.b(((a20) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        return wkc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        pwa pwaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), wkc.Z(((a20) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((rc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (rc3) arrayDeque.remove();
            }
            rc3 rc3Var = this.w;
            long j2 = min - rc3Var.c;
            long D = wkc.D(j2, rc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            j37 j37Var = this.b;
            if (isEmpty) {
                qwa qwaVar = (qwa) j37Var.d;
                if (qwaVar.isActive()) {
                    if (qwaVar.m >= 1024) {
                        long j3 = qwaVar.l;
                        qwaVar.i.getClass();
                        long o = j3 - (pwaVar.i.o() * (pwaVar.j * pwaVar.b));
                        int i = qwaVar.g.a;
                        int i2 = qwaVar.f.a;
                        long j4 = qwaVar.m;
                        if (i == i2) {
                            j2 = wkc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = wkc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (qwaVar.b * j2);
                    }
                }
                rc3 rc3Var2 = this.w;
                j = rc3Var2.b + j2;
                rc3Var2.d = j2 - D;
            } else {
                rc3 rc3Var3 = this.w;
                j = rc3Var3.b + D + rc3Var3.d;
            }
            long j5 = ((kta) j37Var.c).l;
            long Z = wkc.Z(((a20) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = wkc.Z(((a20) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new ab2(this, (byte) 29), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final w10 i(ur4 ur4Var) {
        ?? obj = new Object();
        obj.a = ur4Var;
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
        obj2.a = (ur4) obj.a;
        obj2.b = (y00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(ur4 ur4Var) {
        boolean z;
        if (wkc.N(ur4Var.Q) && ur4Var.Q != 2) {
            tr4 a = ur4Var.a();
            a.P = 2;
            ur4Var = new ur4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((u50) this.r).b(i(ur4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                s50 s50Var = this.t;
                s50Var.getClass();
                if (l > wkc.b0(a, s50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
            ((u50) ((sc3) c01Var.d).r).getClass();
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
            s50Var = b((a20) this.p.e);
        } catch (b50 e) {
            a20 a20Var = (a20) this.p.e;
            int i = a20Var.f;
            boolean N = wkc.N(a20Var.a);
            mj2 mj2Var = this.p;
            if (N) {
                b = ((a20) mj2Var.e).b * mj2Var.b;
            } else {
                int i2 = ((ur4) mj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = due.b(((a20) mj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            a20 a20Var2 = (a20) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(a20Var2.b, a20Var2.c, a20Var2.a));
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
                z10 a = ((a20) this.p.e).a();
                a.f = i;
                a20 a20Var3 = new a20(a);
                try {
                    s50 b2 = b(a20Var3);
                    this.p = this.p.c(a20Var3);
                    s50Var = b2;
                } catch (b50 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((a20) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = s50Var;
        qc3 qc3Var = new qc3(this, (a20) this.p.e);
        this.j = qc3Var;
        s50Var.i.a(qc3Var);
        if (this.t.c()) {
            mj2 mj2Var2 = this.p;
            if (((a20) mj2Var2.e).k) {
                s50 s50Var2 = this.t;
                ur4 ur4Var = (ur4) mj2Var2.c;
                s50Var2.d(ur4Var.R, ur4Var.S);
            }
        }
        jo8 jo8Var = this.m;
        if (jo8Var != null) {
            this.t.f(jo8Var);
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
            c50Var.R(new dl5((byte) 14));
            if (z2) {
                this.U = true;
                mj2 mj2Var3 = this.p;
                z10 a2 = ((a20) mj2Var3.e).a();
                a2.h = this.T;
                this.p = mj2Var3.c(new a20(a2));
                mj2 mj2Var4 = this.o;
                if (mj2Var4 != null) {
                    z10 a3 = ((a20) mj2Var4.e).a();
                    a3.h = this.T;
                    this.o = mj2Var4.c(new a20(a3));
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
                v50Var.u = wkc.T(SystemClock.elapsedRealtime());
            }
            v50Var.j = wkc.Z(v50Var.e, v50Var.a());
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
                v50Var.u = wkc.T(SystemClock.elapsedRealtime());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc3.u(long):void");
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
                this.p = this.p.c(((u50) this.r).c(i((ur4) mj2Var.d)));
            } catch (v10 e) {
                zma.k(new a50(e, (ur4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        au5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((x30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        s30 s30Var = this.q;
        if (s30Var != null) {
            mh9 mh9Var = s30Var.a;
            for (int i = 0; i < mh9Var.d; i++) {
                x30 x30Var = (x30) mh9Var.get(i);
                x30Var.c(v30.d);
                x30Var.reset();
            }
            s30Var.b.clear();
            s30Var.c = new ByteBuffer[0];
            t30 t30Var = t30.e;
            s30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            s50 s50Var = this.t;
            pn8 pn8Var = this.x;
            AudioTrack audioTrack = s50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(wkc.h(pn8Var.a, 0.1f, 8.0f)).setPitch(wkc.h(pn8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                ood.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            v50 v50Var = s50Var.e;
            v50Var.i = audioTrack.getPlaybackParams().getSpeed();
            v50Var.h.a(0);
            v50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new pn8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(b20 b20Var) {
        if (b20Var.equals(this.r)) {
            return;
        }
        ((u50) this.r).d();
        this.r = b20Var;
        pc3 pc3Var = this.s;
        if (pc3Var != null) {
            u50 u50Var = (u50) b20Var;
            u50Var.f();
            xd6 xd6Var = u50Var.e;
            if (xd6Var == null) {
                xd6Var = new xd6(Thread.currentThread());
                u50Var.e = xd6Var;
            }
            xd6Var.a(pc3Var);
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
