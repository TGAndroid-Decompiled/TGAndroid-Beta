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
public final class va3 implements x30 {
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
    public va0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final wz6 b;
    public boolean b0;
    public final mi1 c;
    public long c0;
    public final bac d;
    public long d0;
    public final zwb e;
    public Handler e0;
    public final zwb f;
    public final yc9 g;
    public final ArrayDeque h;
    public byte i;
    public ta3 j;
    public final uy0 k;
    public final uy0 l;
    public sj8 m;
    public u30 n;
    public xh2 o;
    public xh2 p;
    public k20 q;
    public s00 r;
    public sa3 s;
    public k40 t;
    public nz u;
    public ua3 v;
    public ua3 w;
    public yi8 x;
    public boolean y;
    public long z;

    public va3(c30 c30Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) c30Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = nz.i;
        this.b = (wz6) c30Var.d;
        this.i = (byte) 0;
        this.r = (m40) c30Var.f;
        ?? ef0Var = new ef0();
        this.c = ef0Var;
        ?? ef0Var2 = new ef0();
        ef0Var2.m = egc.b;
        this.d = ef0Var2;
        this.e = new zwb((byte) 1);
        this.f = new zwb((byte) 0);
        this.g = sq5.v(ef0Var2, ef0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        yi8 yi8Var = yi8.d;
        this.w = new ua3(yi8Var, 0L, 0L);
        this.x = yi8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new uy0(this);
        this.l = new uy0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(va0 va0Var) {
        if (this.V.equals(va0Var)) {
            return;
        }
        va0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = va0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.B(java.nio.ByteBuffer):void");
    }

    public final void C(yi8 yi8Var) {
        if (E()) {
            this.x = yi8Var;
            x();
            return;
        }
        yi8 yi8Var2 = new yi8(egc.h(yi8Var.a, 0.1f, 8.0f), egc.h(yi8Var.b, 0.1f, 8.0f));
        this.x = yi8Var2;
        ua3 ua3Var = new ua3(yi8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ua3Var;
        } else {
            this.w = ua3Var;
        }
    }

    public final void D(long j) {
        long j2;
        xh2 xh2Var = this.p;
        this.q = (k20) xh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((xvb) xh2Var.g) != xvb.a && xh2Var.h != null) {
                uvb uvbVar = new uvb();
                xh2 xh2Var2 = this.p;
                ((xvb) xh2Var2.g).g(xh2Var2.h, uvbVar);
                j2 += uvbVar.e;
            }
        }
        k20 k20Var = this.q;
        m20 m20Var = new m20();
        xh2 xh2Var3 = this.p;
        m20Var.b = (xvb) xh2Var3.g;
        m20Var.c = xh2Var3.h;
        m20Var.a = j2;
        n20 a = m20Var.a();
        yc9 yc9Var = k20Var.a;
        ArrayList arrayList = k20Var.b;
        arrayList.clear();
        k20Var.d = false;
        for (int i = 0; i < yc9Var.d; i++) {
            p20 p20Var = (p20) yc9Var.get(i);
            p20Var.c(a);
            if (p20Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = p20Var.g(j3);
                a = obj.a();
                arrayList.add(p20Var);
            }
        }
        k20Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= k20Var.a(); i2++) {
            k20Var.c[i2] = ((p20) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        xh2 xh2Var = this.p;
        if (xh2Var != null && ((r00) xh2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        yi8 yi8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        wz6 wz6Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((np4) this.p.c).Q;
                yi8Var = this.x;
                bsa bsaVar = (bsa) wz6Var.d;
                float f = yi8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.f(z);
                if (bsaVar.b != f) {
                    bsaVar.b = f;
                    bsaVar.h = true;
                }
                float f2 = yi8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u0f.f(z2);
                if (bsaVar.c != f2) {
                    bsaVar.c = f2;
                    bsaVar.h = true;
                }
            } else {
                yi8Var = yi8.d;
            }
            this.x = yi8Var;
        } else {
            yi8Var = yi8.d;
        }
        yi8 yi8Var2 = yi8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((np4) this.p.c).Q;
            z3 = this.y;
            ((xoa) wz6Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new ua3(yi8Var2, Math.max(0L, j), egc.Z(((r00) this.p.e).b, l())));
        D(j);
        u30 u30Var = this.n;
        if (u30Var != null) {
            u30Var.h(this.y);
        }
    }

    public final k40 b(r00 r00Var) {
        try {
            return ((m40) this.r).a(r00Var);
        } catch (p00 e) {
            t30 t30Var = new t30(r00Var.b, r00Var.c, r00Var.a, r00Var.f, (np4) this.p.c, r00Var.e, e);
            u30 u30Var = this.n;
            if (u30Var != null) {
                u30Var.g0(t30Var);
            }
            throw t30Var;
        }
    }

    public final void c(r30 r30Var) {
        int i;
        k20 k20Var;
        np4 np4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            sa3 sa3Var = new sa3(this);
            this.s = sa3Var;
            m40 m40Var = (m40) this.r;
            m40Var.f();
            ka6 ka6Var = m40Var.e;
            if (ka6Var == null) {
                ka6Var = new ka6(Thread.currentThread());
                m40Var.e = ka6Var;
            }
            ka6Var.a(sa3Var);
        }
        np4 np4Var2 = r30Var.a;
        String str = np4Var2.t;
        int i3 = np4Var2.N;
        int i4 = np4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            u0f.f(egc.N(i4));
            int u = egc.u(i4) * i3;
            ?? kq5Var = new kq5(4);
            kq5Var.d(this.g);
            kq5Var.c(this.e);
            p20[] p20VarArr = (p20[]) this.b.b;
            int length = p20VarArr.length;
            jze.a(length, p20VarArr);
            kq5Var.e(length);
            System.arraycopy(p20VarArr, 0, kq5Var.a, kq5Var.b, length);
            kq5Var.b += length;
            k20 k20Var2 = new k20(kq5Var.f());
            if (k20Var2.equals(this.q)) {
                k20Var2 = this.q;
            }
            int i6 = np4Var2.R;
            int i7 = np4Var2.S;
            bac bacVar = this.d;
            bacVar.i = i6;
            bacVar.j = i7;
            this.c.i = r30Var.b;
            l20 l20Var = new l20(np4Var2.P, i3, i4);
            try {
                yc9 yc9Var = k20Var2.a;
                if (!l20Var.equals(l20.e)) {
                    for (int i8 = 0; i8 < yc9Var.d; i8++) {
                        p20 p20Var = (p20) yc9Var.get(i8);
                        l20 e = p20Var.e(l20Var);
                        if (p20Var.isActive()) {
                            u0f.p(!e.equals(l20.e));
                            l20Var = e;
                        }
                    }
                    int i9 = l20Var.b;
                    int i10 = l20Var.c;
                    mp4 a = np4Var2.a();
                    a.P = i10;
                    a.O = l20Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = np4Var2.O;
                    }
                    a.N = i5;
                    np4 np4Var3 = new np4(a);
                    i = u;
                    k20Var = k20Var2;
                    i2 = egc.u(i10) * i9;
                    np4Var = np4Var3;
                } else {
                    throw new o20(l20Var);
                }
            } catch (o20 e2) {
                throw new s30(e2, np4Var2);
            }
        } else {
            qq5 qq5Var = sq5.b;
            i = -1;
            k20Var = new k20(yc9.e);
            np4Var = np4Var2;
            i2 = -1;
        }
        n00 i11 = i(np4Var);
        np4 np4Var4 = (np4) i11.a;
        try {
            r00 c = ((m40) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    xvb xvbVar = r30Var.c;
                    a27 a27Var = r30Var.d;
                    if (a27Var != null) {
                        obj = a27Var.a;
                    } else {
                        obj = null;
                    }
                    xh2 xh2Var = new xh2(np4Var2, np4Var, i, i2, c, k20Var, xvbVar, obj);
                    if (p()) {
                        this.o = xh2Var;
                        return;
                    } else {
                        this.p = xh2Var;
                        return;
                    }
                }
                throw new s30("Invalid output channel config (isOffload=" + z + ")", np4Var4);
            }
            throw new s30("Invalid output encoding (isOffload=" + z + ")", np4Var4);
        } catch (m00 e3) {
            throw new s30(e3, np4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.e():boolean");
    }

    public final void f() {
        f40 f40Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ua3(this.x, 0L, 0L);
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
            xh2 xh2Var = this.o;
            if (xh2Var != null) {
                this.p = xh2Var;
                this.o = null;
            }
            k40 k40Var = this.t;
            if (k40Var.e.d.getPlayState() == 3) {
                k40Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && k40Var.c()) {
                j40 j40Var = k40Var.h;
                j40Var.getClass();
                j40Var.a();
            }
            if (i >= 24 && (f40Var = k40Var.d) != null) {
                f40Var.b();
                k40Var.d = null;
            }
            AudioTrack audioTrack = k40Var.a;
            ka6 ka6Var = k40Var.i;
            Handler q = egc.q(null);
            synchronized (k40.s) {
                ScheduledExecutorService scheduledExecutorService = k40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new x20((byte) 9));
                    k40.t = scheduledExecutorService;
                }
                k40.u++;
                scheduledExecutorService.schedule(new ju6(audioTrack, q, ka6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        uy0 uy0Var = this.l;
        uy0Var.c = null;
        uy0Var.a = -9223372036854775807L;
        uy0Var.b = -9223372036854775807L;
        uy0 uy0Var2 = this.k;
        uy0Var2.c = null;
        uy0Var2.a = -9223372036854775807L;
        uy0Var2.b = -9223372036854775807L;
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
            return egc.Z(((r00) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = kpe.b(((r00) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        return egc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        asa asaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), egc.Z(((r00) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((ua3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (ua3) arrayDeque.remove();
            }
            ua3 ua3Var = this.w;
            long j2 = min - ua3Var.c;
            long D = egc.D(j2, ua3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            wz6 wz6Var = this.b;
            if (isEmpty) {
                bsa bsaVar = (bsa) wz6Var.d;
                if (bsaVar.isActive()) {
                    if (bsaVar.m >= 1024) {
                        long j3 = bsaVar.l;
                        bsaVar.i.getClass();
                        long o = j3 - (asaVar.i.o() * (asaVar.j * asaVar.b));
                        int i = bsaVar.g.a;
                        int i2 = bsaVar.f.a;
                        long j4 = bsaVar.m;
                        if (i == i2) {
                            j2 = egc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = egc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (bsaVar.b * j2);
                    }
                }
                ua3 ua3Var2 = this.w;
                j = ua3Var2.b + j2;
                ua3Var2.d = j2 - D;
            } else {
                ua3 ua3Var3 = this.w;
                j = ua3Var3.b + D + ua3Var3.d;
            }
            long j5 = ((xoa) wz6Var.c).l;
            long Z = egc.Z(((r00) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = egc.Z(((r00) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new fe2(this, (byte) 25), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final n00 i(np4 np4Var) {
        ?? obj = new Object();
        obj.a = np4Var;
        obj.b = nz.i;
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
        obj2.b = (nz) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(np4 np4Var) {
        boolean z;
        if (egc.N(np4Var.Q) && np4Var.Q != 2) {
            mp4 a = np4Var.a();
            a.P = 2;
            np4Var = new np4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((m40) this.r).b(i(np4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                k40 k40Var = this.t;
                k40Var.getClass();
                if (l > egc.b0(a, k40Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        k40 k40Var;
        boolean z;
        uy0 uy0Var = this.k;
        boolean z2 = false;
        if (((Exception) uy0Var.c) != null) {
            ((m40) ((va3) uy0Var.d).r).getClass();
            synchronized (k40.s) {
                if (k40.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < uy0Var.b) {
                return false;
            }
        }
        try {
            k40Var = b((r00) this.p.e);
        } catch (t30 e) {
            r00 r00Var = (r00) this.p.e;
            int i = r00Var.f;
            boolean N = egc.N(r00Var.a);
            xh2 xh2Var = this.p;
            if (N) {
                b = ((r00) xh2Var.e).b * xh2Var.b;
            } else {
                int i2 = ((np4) xh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = kpe.b(((r00) xh2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            r00 r00Var2 = (r00) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(r00Var2.b, r00Var2.c, r00Var2.a));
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
                q00 a = ((r00) this.p.e).a();
                a.f = i;
                r00 r00Var3 = new r00(a);
                try {
                    k40 b2 = b(r00Var3);
                    this.p = this.p.c(r00Var3);
                    k40Var = b2;
                } catch (t30 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((r00) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = k40Var;
        ta3 ta3Var = new ta3(this, (r00) this.p.e);
        this.j = ta3Var;
        k40Var.i.a(ta3Var);
        if (this.t.c()) {
            xh2 xh2Var2 = this.p;
            if (((r00) xh2Var2.e).k) {
                k40 k40Var2 = this.t;
                np4 np4Var = (np4) xh2Var2.c;
                k40Var2.d(np4Var.R, np4Var.S);
            }
        }
        sj8 sj8Var = this.m;
        if (sj8Var != null) {
            this.t.f(sj8Var);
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
        u30 u30Var = this.n;
        if (u30Var != null) {
            Object obj = this.p.e;
            u30Var.L(new sh5((byte) 14));
            if (z2) {
                this.U = true;
                xh2 xh2Var3 = this.p;
                q00 a2 = ((r00) xh2Var3.e).a();
                a2.h = this.T;
                this.p = xh2Var3.c(new r00(a2));
                xh2 xh2Var4 = this.o;
                if (xh2Var4 != null) {
                    q00 a3 = ((r00) xh2Var4.e).a();
                    a3.h = this.T;
                    this.o = xh2Var4.c(new r00(a3));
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
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            n40Var.e();
            if (n40Var.u == -9223372036854775807L) {
                n40Var.h.a(0);
            }
            n40Var.w = n40Var.a();
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            k40 k40Var = this.t;
            n40 n40Var = k40Var.e;
            if (n40Var.u != -9223372036854775807L) {
                n40Var.b.getClass();
                n40Var.u = egc.T(SystemClock.elapsedRealtime());
            }
            n40Var.j = egc.Z(n40Var.e, n40Var.a());
            n40Var.h.a(0);
            if (!k40Var.j || k40Var.c()) {
                k40Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            k40 k40Var = this.t;
            if (!k40Var.j) {
                k40Var.j = true;
                n40 n40Var = k40Var.e;
                long b = k40Var.b();
                n40Var.w = n40Var.a();
                n40Var.b.getClass();
                n40Var.u = egc.T(SystemClock.elapsedRealtime());
                n40Var.x = b;
                k40Var.a.stop();
                k40Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va3.u(long):void");
    }

    public final void v() {
        xh2 xh2Var = this.p;
        if (xh2Var != null) {
            xh2 xh2Var2 = this.o;
            if (xh2Var2 != null) {
                this.p = xh2Var2;
                this.o = null;
                xh2Var = xh2Var2;
            }
            try {
                this.p = this.p.c(((m40) this.r).c(i((np4) xh2Var.d)));
            } catch (m00 e) {
                qja.k(new s30(e, (np4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        qq5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k20 k20Var = this.q;
        if (k20Var != null) {
            yc9 yc9Var = k20Var.a;
            for (int i = 0; i < yc9Var.d; i++) {
                p20 p20Var = (p20) yc9Var.get(i);
                p20Var.c(n20.d);
                p20Var.reset();
            }
            k20Var.b.clear();
            k20Var.c = new ByteBuffer[0];
            l20 l20Var = l20.e;
            k20Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            k40 k40Var = this.t;
            yi8 yi8Var = this.x;
            AudioTrack audioTrack = k40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(egc.h(yi8Var.a, 0.1f, 8.0f)).setPitch(egc.h(yi8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                xjd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n40 n40Var = k40Var.e;
            n40Var.i = audioTrack.getPlaybackParams().getSpeed();
            n40Var.h.a(0);
            n40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new yi8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s00 s00Var) {
        if (s00Var.equals(this.r)) {
            return;
        }
        ((m40) this.r).d();
        this.r = s00Var;
        sa3 sa3Var = this.s;
        if (sa3Var != null) {
            m40 m40Var = (m40) s00Var;
            m40Var.f();
            ka6 ka6Var = m40Var.e;
            if (ka6Var == null) {
                ka6Var = new ka6(Thread.currentThread());
                m40Var.e = ka6Var;
            }
            ka6Var.a(sa3Var);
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
