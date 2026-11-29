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
public final class rb3 implements x40 {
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
    public vb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final oz6 b;
    public boolean b0;
    public final kj1 c;
    public long c0;
    public final f9c d;
    public long d0;
    public final dwb e;
    public Handler e0;
    public final dwb f;
    public final bc9 g;
    public final ArrayDeque h;
    public byte i;
    public pb3 j;
    public final tz0 k;
    public final tz0 l;
    public ti8 m;
    public u40 n;
    public vi2 o;
    public vi2 p;
    public k30 q;
    public s10 r;
    public ob3 s;
    public k50 t;
    public o00 u;
    public qb3 v;
    public qb3 w;
    public zh8 x;
    public boolean y;
    public long z;

    public rb3(c40 c40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) c40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = o00.i;
        this.b = (oz6) c40Var.d;
        this.i = (byte) 0;
        this.r = (m50) c40Var.f;
        ?? eg0Var = new eg0();
        this.c = eg0Var;
        ?? eg0Var2 = new eg0();
        eg0Var2.m = ifc.b;
        this.d = eg0Var2;
        this.e = new dwb((byte) 1);
        this.f = new dwb((byte) 0);
        this.g = kq5.v(eg0Var2, eg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        zh8 zh8Var = zh8.d;
        this.w = new qb3(zh8Var, 0L, 0L);
        this.x = zh8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new tz0(this);
        this.l = new tz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(vb0 vb0Var) {
        if (this.V.equals(vb0Var)) {
            return;
        }
        vb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = vb0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.B(java.nio.ByteBuffer):void");
    }

    public final void C(zh8 zh8Var) {
        if (E()) {
            this.x = zh8Var;
            x();
            return;
        }
        zh8 zh8Var2 = new zh8(ifc.h(zh8Var.a, 0.1f, 8.0f), ifc.h(zh8Var.b, 0.1f, 8.0f));
        this.x = zh8Var2;
        qb3 qb3Var = new qb3(zh8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = qb3Var;
        } else {
            this.w = qb3Var;
        }
    }

    public final void D(long j) {
        long j2;
        vi2 vi2Var = this.p;
        this.q = (k30) vi2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((cvb) vi2Var.g) != cvb.a && vi2Var.h != null) {
                zub zubVar = new zub();
                vi2 vi2Var2 = this.p;
                ((cvb) vi2Var2.g).g(vi2Var2.h, zubVar);
                j2 += zubVar.e;
            }
        }
        k30 k30Var = this.q;
        m30 m30Var = new m30();
        vi2 vi2Var3 = this.p;
        m30Var.b = (cvb) vi2Var3.g;
        m30Var.c = vi2Var3.h;
        m30Var.a = j2;
        n30 a = m30Var.a();
        bc9 bc9Var = k30Var.a;
        ArrayList arrayList = k30Var.b;
        arrayList.clear();
        k30Var.d = false;
        for (int i = 0; i < bc9Var.d; i++) {
            p30 p30Var = (p30) bc9Var.get(i);
            p30Var.c(a);
            if (p30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = p30Var.g(j3);
                a = obj.a();
                arrayList.add(p30Var);
            }
        }
        k30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= k30Var.a(); i2++) {
            k30Var.c[i2] = ((p30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        vi2 vi2Var = this.p;
        if (vi2Var != null && ((r10) vi2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        zh8 zh8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        oz6 oz6Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((np4) this.p.c).Q;
                zh8Var = this.x;
                cra craVar = (cra) oz6Var.d;
                float f = zh8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                kze.f(z);
                if (craVar.b != f) {
                    craVar.b = f;
                    craVar.h = true;
                }
                float f2 = zh8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kze.f(z2);
                if (craVar.c != f2) {
                    craVar.c = f2;
                    craVar.h = true;
                }
            } else {
                zh8Var = zh8.d;
            }
            this.x = zh8Var;
        } else {
            zh8Var = zh8.d;
        }
        zh8 zh8Var2 = zh8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((np4) this.p.c).Q;
            z3 = this.y;
            ((zna) oz6Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new qb3(zh8Var2, Math.max(0L, j), ifc.Z(((r10) this.p.e).b, l())));
        D(j);
        u40 u40Var = this.n;
        if (u40Var != null) {
            u40Var.h(this.y);
        }
    }

    public final k50 b(r10 r10Var) {
        try {
            return ((m50) this.r).a(r10Var);
        } catch (p10 e) {
            t40 t40Var = new t40(r10Var.b, r10Var.c, r10Var.a, r10Var.f, (np4) this.p.c, r10Var.e, e);
            u40 u40Var = this.n;
            if (u40Var != null) {
                u40Var.g0(t40Var);
            }
            throw t40Var;
        }
    }

    public final void c(r40 r40Var) {
        int i;
        k30 k30Var;
        np4 np4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            ob3 ob3Var = new ob3(this);
            this.s = ob3Var;
            m50 m50Var = (m50) this.r;
            m50Var.f();
            ca6 ca6Var = m50Var.e;
            if (ca6Var == null) {
                ca6Var = new ca6(Thread.currentThread());
                m50Var.e = ca6Var;
            }
            ca6Var.a(ob3Var);
        }
        np4 np4Var2 = r40Var.a;
        String str = np4Var2.t;
        int i3 = np4Var2.N;
        int i4 = np4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            kze.f(ifc.N(i4));
            int u = ifc.u(i4) * i3;
            ?? cq5Var = new cq5(4);
            cq5Var.d(this.g);
            cq5Var.c(this.e);
            p30[] p30VarArr = (p30[]) this.b.b;
            int length = p30VarArr.length;
            bye.a(length, p30VarArr);
            cq5Var.e(length);
            System.arraycopy(p30VarArr, 0, cq5Var.a, cq5Var.b, length);
            cq5Var.b += length;
            k30 k30Var2 = new k30(cq5Var.f());
            if (k30Var2.equals(this.q)) {
                k30Var2 = this.q;
            }
            int i6 = np4Var2.R;
            int i7 = np4Var2.S;
            f9c f9cVar = this.d;
            f9cVar.i = i6;
            f9cVar.j = i7;
            this.c.i = r40Var.b;
            l30 l30Var = new l30(np4Var2.P, i3, i4);
            try {
                bc9 bc9Var = k30Var2.a;
                if (!l30Var.equals(l30.e)) {
                    for (int i8 = 0; i8 < bc9Var.d; i8++) {
                        p30 p30Var = (p30) bc9Var.get(i8);
                        l30 e = p30Var.e(l30Var);
                        if (p30Var.isActive()) {
                            kze.p(!e.equals(l30.e));
                            l30Var = e;
                        }
                    }
                    int i9 = l30Var.b;
                    int i10 = l30Var.c;
                    mp4 a = np4Var2.a();
                    a.P = i10;
                    a.O = l30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = np4Var2.O;
                    }
                    a.N = i5;
                    np4 np4Var3 = new np4(a);
                    i = u;
                    k30Var = k30Var2;
                    i2 = ifc.u(i10) * i9;
                    np4Var = np4Var3;
                } else {
                    throw new o30(l30Var);
                }
            } catch (o30 e2) {
                throw new s40(e2, np4Var2);
            }
        } else {
            iq5 iq5Var = kq5.b;
            i = -1;
            k30Var = new k30(bc9.e);
            np4Var = np4Var2;
            i2 = -1;
        }
        n10 i11 = i(np4Var);
        np4 np4Var4 = (np4) i11.a;
        try {
            r10 c = ((m50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    cvb cvbVar = r40Var.c;
                    s17 s17Var = r40Var.d;
                    if (s17Var != null) {
                        obj = s17Var.a;
                    } else {
                        obj = null;
                    }
                    vi2 vi2Var = new vi2(np4Var2, np4Var, i, i2, c, k30Var, cvbVar, obj);
                    if (p()) {
                        this.o = vi2Var;
                        return;
                    } else {
                        this.p = vi2Var;
                        return;
                    }
                }
                throw new s40("Invalid output channel config (isOffload=" + z + ")", np4Var4);
            }
            throw new s40("Invalid output encoding (isOffload=" + z + ")", np4Var4);
        } catch (m10 e3) {
            throw new s40(e3, np4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.e():boolean");
    }

    public final void f() {
        f50 f50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new qb3(this.x, 0L, 0L);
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
            vi2 vi2Var = this.o;
            if (vi2Var != null) {
                this.p = vi2Var;
                this.o = null;
            }
            k50 k50Var = this.t;
            if (k50Var.e.d.getPlayState() == 3) {
                k50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && k50Var.c()) {
                j50 j50Var = k50Var.h;
                j50Var.getClass();
                j50Var.a();
            }
            if (i >= 24 && (f50Var = k50Var.d) != null) {
                f50Var.b();
                k50Var.d = null;
            }
            AudioTrack audioTrack = k50Var.a;
            ca6 ca6Var = k50Var.i;
            Handler q = ifc.q(null);
            synchronized (k50.s) {
                ScheduledExecutorService scheduledExecutorService = k50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new y30((byte) 9));
                    k50.t = scheduledExecutorService;
                }
                k50.u++;
                scheduledExecutorService.schedule(new bu6(audioTrack, q, ca6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        tz0 tz0Var = this.l;
        tz0Var.c = null;
        tz0Var.a = -9223372036854775807L;
        tz0Var.b = -9223372036854775807L;
        tz0 tz0Var2 = this.k;
        tz0Var2.c = null;
        tz0Var2.a = -9223372036854775807L;
        tz0Var2.b = -9223372036854775807L;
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
            return ifc.Z(((r10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = zne.b(((r10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        return ifc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        bra braVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), ifc.Z(((r10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((qb3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (qb3) arrayDeque.remove();
            }
            qb3 qb3Var = this.w;
            long j2 = min - qb3Var.c;
            long D = ifc.D(j2, qb3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            oz6 oz6Var = this.b;
            if (isEmpty) {
                cra craVar = (cra) oz6Var.d;
                if (craVar.isActive()) {
                    if (craVar.m >= 1024) {
                        long j3 = craVar.l;
                        craVar.i.getClass();
                        long o = j3 - (braVar.i.o() * (braVar.j * braVar.b));
                        int i = craVar.g.a;
                        int i2 = craVar.f.a;
                        long j4 = craVar.m;
                        if (i == i2) {
                            j2 = ifc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = ifc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (craVar.b * j2);
                    }
                }
                qb3 qb3Var2 = this.w;
                j = qb3Var2.b + j2;
                qb3Var2.d = j2 - D;
            } else {
                qb3 qb3Var3 = this.w;
                j = qb3Var3.b + D + qb3Var3.d;
            }
            long j5 = ((zna) oz6Var.c).l;
            long Z = ifc.Z(((r10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = ifc.Z(((r10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new rd2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final n10 i(np4 np4Var) {
        ?? obj = new Object();
        obj.a = np4Var;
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
        obj2.a = (np4) obj.a;
        obj2.b = (o00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(np4 np4Var) {
        boolean z;
        if (ifc.N(np4Var.Q) && np4Var.Q != 2) {
            mp4 a = np4Var.a();
            a.P = 2;
            np4Var = new np4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((m50) this.r).b(i(np4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                k50 k50Var = this.t;
                k50Var.getClass();
                if (l > ifc.b0(a, k50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        k50 k50Var;
        boolean z;
        tz0 tz0Var = this.k;
        boolean z2 = false;
        if (((Exception) tz0Var.c) != null) {
            ((m50) ((rb3) tz0Var.d).r).getClass();
            synchronized (k50.s) {
                if (k50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < tz0Var.b) {
                return false;
            }
        }
        try {
            k50Var = b((r10) this.p.e);
        } catch (t40 e) {
            r10 r10Var = (r10) this.p.e;
            int i = r10Var.f;
            boolean N = ifc.N(r10Var.a);
            vi2 vi2Var = this.p;
            if (N) {
                b = ((r10) vi2Var.e).b * vi2Var.b;
            } else {
                int i2 = ((np4) vi2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = zne.b(((r10) vi2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            r10 r10Var2 = (r10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(r10Var2.b, r10Var2.c, r10Var2.a));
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
                q10 a = ((r10) this.p.e).a();
                a.f = i;
                r10 r10Var3 = new r10(a);
                try {
                    k50 b2 = b(r10Var3);
                    this.p = this.p.c(r10Var3);
                    k50Var = b2;
                } catch (t40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((r10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = k50Var;
        pb3 pb3Var = new pb3(this, (r10) this.p.e);
        this.j = pb3Var;
        k50Var.i.a(pb3Var);
        if (this.t.c()) {
            vi2 vi2Var2 = this.p;
            if (((r10) vi2Var2.e).k) {
                k50 k50Var2 = this.t;
                np4 np4Var = (np4) vi2Var2.c;
                k50Var2.d(np4Var.R, np4Var.S);
            }
        }
        ti8 ti8Var = this.m;
        if (ti8Var != null) {
            this.t.f(ti8Var);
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
        u40 u40Var = this.n;
        if (u40Var != null) {
            Object obj = this.p.e;
            u40Var.L(new jh5((byte) 14));
            if (z2) {
                this.U = true;
                vi2 vi2Var3 = this.p;
                q10 a2 = ((r10) vi2Var3.e).a();
                a2.h = this.T;
                this.p = vi2Var3.c(new r10(a2));
                vi2 vi2Var4 = this.o;
                if (vi2Var4 != null) {
                    q10 a3 = ((r10) vi2Var4.e).a();
                    a3.h = this.T;
                    this.o = vi2Var4.c(new r10(a3));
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
            k50 k50Var = this.t;
            n50 n50Var = k50Var.e;
            n50Var.e();
            if (n50Var.u == -9223372036854775807L) {
                n50Var.h.a(0);
            }
            n50Var.w = n50Var.a();
            if (!k50Var.j || k50Var.c()) {
                k50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            k50 k50Var = this.t;
            n50 n50Var = k50Var.e;
            if (n50Var.u != -9223372036854775807L) {
                n50Var.b.getClass();
                n50Var.u = ifc.T(SystemClock.elapsedRealtime());
            }
            n50Var.j = ifc.Z(n50Var.e, n50Var.a());
            n50Var.h.a(0);
            if (!k50Var.j || k50Var.c()) {
                k50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            k50 k50Var = this.t;
            if (!k50Var.j) {
                k50Var.j = true;
                n50 n50Var = k50Var.e;
                long b = k50Var.b();
                n50Var.w = n50Var.a();
                n50Var.b.getClass();
                n50Var.u = ifc.T(SystemClock.elapsedRealtime());
                n50Var.x = b;
                k50Var.a.stop();
                k50Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb3.u(long):void");
    }

    public final void v() {
        vi2 vi2Var = this.p;
        if (vi2Var != null) {
            vi2 vi2Var2 = this.o;
            if (vi2Var2 != null) {
                this.p = vi2Var2;
                this.o = null;
                vi2Var = vi2Var2;
            }
            try {
                this.p = this.p.c(((m50) this.r).c(i((np4) vi2Var.d)));
            } catch (m10 e) {
                ou9.i(new s40(e, (np4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        iq5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k30 k30Var = this.q;
        if (k30Var != null) {
            bc9 bc9Var = k30Var.a;
            for (int i = 0; i < bc9Var.d; i++) {
                p30 p30Var = (p30) bc9Var.get(i);
                p30Var.c(n30.d);
                p30Var.reset();
            }
            k30Var.b.clear();
            k30Var.c = new ByteBuffer[0];
            l30 l30Var = l30.e;
            k30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            k50 k50Var = this.t;
            zh8 zh8Var = this.x;
            AudioTrack audioTrack = k50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ifc.h(zh8Var.a, 0.1f, 8.0f)).setPitch(ifc.h(zh8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                rid.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n50 n50Var = k50Var.e;
            n50Var.i = audioTrack.getPlaybackParams().getSpeed();
            n50Var.h.a(0);
            n50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new zh8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s10 s10Var) {
        if (s10Var.equals(this.r)) {
            return;
        }
        ((m50) this.r).d();
        this.r = s10Var;
        ob3 ob3Var = this.s;
        if (ob3Var != null) {
            m50 m50Var = (m50) s10Var;
            m50Var.f();
            ca6 ca6Var = m50Var.e;
            if (ca6Var == null) {
                ca6Var = new ca6(Thread.currentThread());
                m50Var.e = ca6Var;
            }
            ca6Var.a(ob3Var);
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
