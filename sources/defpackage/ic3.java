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
public final class ic3 implements u40 {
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
    public sb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final o17 b;
    public boolean b0;
    public final lj1 c;
    public long c0;
    public final ccc d;
    public long d0;
    public final azb e;
    public Handler e0;
    public final azb f;
    public final te9 g;
    public final ArrayDeque h;
    public byte i;
    public gc3 j;
    public final rz0 k;
    public final rz0 l;
    public ol8 m;
    public r40 n;
    public dj2 o;
    public dj2 p;
    public h30 q;
    public q10 r;
    public fc3 s;
    public h50 t;
    public n00 u;
    public hc3 v;
    public hc3 w;
    public uk8 x;
    public boolean y;
    public long z;

    public ic3(z30 z30Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) z30Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = n00.i;
        this.b = (o17) z30Var.d;
        this.i = (byte) 0;
        this.r = (j50) z30Var.f;
        ?? bg0Var = new bg0();
        this.c = bg0Var;
        ?? bg0Var2 = new bg0();
        bg0Var2.m = hic.b;
        this.d = bg0Var2;
        this.e = new azb((byte) 1);
        this.f = new azb((byte) 0);
        this.g = js5.v(bg0Var2, bg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        uk8 uk8Var = uk8.d;
        this.w = new hc3(uk8Var, 0L, 0L);
        this.x = uk8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new rz0(this);
        this.l = new rz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(sb0 sb0Var) {
        if (this.V.equals(sb0Var)) {
            return;
        }
        sb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = sb0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.B(java.nio.ByteBuffer):void");
    }

    public final void C(uk8 uk8Var) {
        if (E()) {
            this.x = uk8Var;
            x();
            return;
        }
        uk8 uk8Var2 = new uk8(hic.h(uk8Var.a, 0.1f, 8.0f), hic.h(uk8Var.b, 0.1f, 8.0f));
        this.x = uk8Var2;
        hc3 hc3Var = new hc3(uk8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = hc3Var;
        } else {
            this.w = hc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        dj2 dj2Var = this.p;
        this.q = (h30) dj2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((xxb) dj2Var.g) != xxb.a && dj2Var.h != null) {
                uxb uxbVar = new uxb();
                dj2 dj2Var2 = this.p;
                ((xxb) dj2Var2.g).g(dj2Var2.h, uxbVar);
                j2 += uxbVar.e;
            }
        }
        h30 h30Var = this.q;
        j30 j30Var = new j30();
        dj2 dj2Var3 = this.p;
        j30Var.b = (xxb) dj2Var3.g;
        j30Var.c = dj2Var3.h;
        j30Var.a = j2;
        k30 a = j30Var.a();
        te9 te9Var = h30Var.a;
        ArrayList arrayList = h30Var.b;
        arrayList.clear();
        h30Var.d = false;
        for (int i = 0; i < te9Var.d; i++) {
            m30 m30Var = (m30) te9Var.get(i);
            m30Var.c(a);
            if (m30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = m30Var.g(j3);
                a = obj.a();
                arrayList.add(m30Var);
            }
        }
        h30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= h30Var.a(); i2++) {
            h30Var.c[i2] = ((m30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        dj2 dj2Var = this.p;
        if (dj2Var != null && ((p10) dj2Var.e).j) {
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
        o17 o17Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((dr4) this.p.c).Q;
                uk8Var = this.x;
                zta ztaVar = (zta) o17Var.d;
                float f = uk8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                w2f.f(z);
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
                w2f.f(z2);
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
            int i2 = ((dr4) this.p.c).Q;
            z3 = this.y;
            ((vqa) o17Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new hc3(uk8Var2, Math.max(0L, j), hic.Z(((p10) this.p.e).b, l())));
        D(j);
        r40 r40Var = this.n;
        if (r40Var != null) {
            r40Var.i(this.y);
        }
    }

    public final h50 b(p10 p10Var) {
        try {
            return ((j50) this.r).a(p10Var);
        } catch (n10 e) {
            q40 q40Var = new q40(p10Var.b, p10Var.c, p10Var.a, p10Var.f, (dr4) this.p.c, p10Var.e, e);
            r40 r40Var = this.n;
            if (r40Var != null) {
                r40Var.g0(q40Var);
            }
            throw q40Var;
        }
    }

    public final void c(o40 o40Var) {
        int i;
        h30 h30Var;
        dr4 dr4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            fc3 fc3Var = new fc3(this);
            this.s = fc3Var;
            j50 j50Var = (j50) this.r;
            j50Var.f();
            cc6 cc6Var = j50Var.e;
            if (cc6Var == null) {
                cc6Var = new cc6(Thread.currentThread());
                j50Var.e = cc6Var;
            }
            cc6Var.a(fc3Var);
        }
        dr4 dr4Var2 = o40Var.a;
        String str = dr4Var2.t;
        int i3 = dr4Var2.N;
        int i4 = dr4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            w2f.f(hic.N(i4));
            int u = hic.u(i4) * i3;
            ?? bs5Var = new bs5(4);
            bs5Var.d(this.g);
            bs5Var.c(this.e);
            m30[] m30VarArr = (m30[]) this.b.b;
            int length = m30VarArr.length;
            m1f.a(length, m30VarArr);
            bs5Var.e(length);
            System.arraycopy(m30VarArr, 0, bs5Var.a, bs5Var.b, length);
            bs5Var.b += length;
            h30 h30Var2 = new h30(bs5Var.f());
            if (h30Var2.equals(this.q)) {
                h30Var2 = this.q;
            }
            int i6 = dr4Var2.R;
            int i7 = dr4Var2.S;
            ccc cccVar = this.d;
            cccVar.i = i6;
            cccVar.j = i7;
            this.c.i = o40Var.b;
            i30 i30Var = new i30(dr4Var2.P, i3, i4);
            try {
                te9 te9Var = h30Var2.a;
                if (!i30Var.equals(i30.e)) {
                    for (int i8 = 0; i8 < te9Var.d; i8++) {
                        m30 m30Var = (m30) te9Var.get(i8);
                        i30 e = m30Var.e(i30Var);
                        if (m30Var.isActive()) {
                            w2f.p(!e.equals(i30.e));
                            i30Var = e;
                        }
                    }
                    int i9 = i30Var.b;
                    int i10 = i30Var.c;
                    cr4 a = dr4Var2.a();
                    a.P = i10;
                    a.O = i30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = dr4Var2.O;
                    }
                    a.N = i5;
                    dr4 dr4Var3 = new dr4(a);
                    i = u;
                    h30Var = h30Var2;
                    i2 = hic.u(i10) * i9;
                    dr4Var = dr4Var3;
                } else {
                    throw new l30(i30Var);
                }
            } catch (l30 e2) {
                throw new p40(e2, dr4Var2);
            }
        } else {
            hs5 hs5Var = js5.b;
            i = -1;
            h30Var = new h30(te9.e);
            dr4Var = dr4Var2;
            i2 = -1;
        }
        l10 i11 = i(dr4Var);
        dr4 dr4Var4 = (dr4) i11.a;
        try {
            p10 c = ((j50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    xxb xxbVar = o40Var.c;
                    s37 s37Var = o40Var.d;
                    if (s37Var != null) {
                        obj = s37Var.a;
                    } else {
                        obj = null;
                    }
                    dj2 dj2Var = new dj2(dr4Var2, dr4Var, i, i2, c, h30Var, xxbVar, obj);
                    if (p()) {
                        this.o = dj2Var;
                        return;
                    } else {
                        this.p = dj2Var;
                        return;
                    }
                }
                throw new p40("Invalid output channel config (isOffload=" + z + ")", dr4Var4);
            }
            throw new p40("Invalid output encoding (isOffload=" + z + ")", dr4Var4);
        } catch (k10 e3) {
            throw new p40(e3, dr4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.e():boolean");
    }

    public final void f() {
        c50 c50Var;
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
            h50 h50Var = this.t;
            if (h50Var.e.d.getPlayState() == 3) {
                h50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && h50Var.c()) {
                g50 g50Var = h50Var.h;
                g50Var.getClass();
                g50Var.a();
            }
            if (i >= 24 && (c50Var = h50Var.d) != null) {
                c50Var.b();
                h50Var.d = null;
            }
            AudioTrack audioTrack = h50Var.a;
            cc6 cc6Var = h50Var.i;
            Handler q = hic.q(null);
            synchronized (h50.s) {
                ScheduledExecutorService scheduledExecutorService = h50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new u30((byte) 9));
                    h50.t = scheduledExecutorService;
                }
                h50.u++;
                scheduledExecutorService.schedule(new aw6(audioTrack, q, cc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        rz0 rz0Var = this.l;
        rz0Var.c = null;
        rz0Var.a = -9223372036854775807L;
        rz0Var.b = -9223372036854775807L;
        rz0 rz0Var2 = this.k;
        rz0Var2.c = null;
        rz0Var2.a = -9223372036854775807L;
        rz0Var2.b = -9223372036854775807L;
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
            return hic.Z(((p10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = qre.b(((p10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        return hic.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        yta ytaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), hic.Z(((p10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((hc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (hc3) arrayDeque.remove();
            }
            hc3 hc3Var = this.w;
            long j2 = min - hc3Var.c;
            long D = hic.D(j2, hc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            o17 o17Var = this.b;
            if (isEmpty) {
                zta ztaVar = (zta) o17Var.d;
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
                hc3 hc3Var2 = this.w;
                j = hc3Var2.b + j2;
                hc3Var2.d = j2 - D;
            } else {
                hc3 hc3Var3 = this.w;
                j = hc3Var3.b + D + hc3Var3.d;
            }
            long j5 = ((vqa) o17Var.c).l;
            long Z = hic.Z(((p10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = hic.Z(((p10) this.p.e).b, j5 - j6);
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

    public final l10 i(dr4 dr4Var) {
        ?? obj = new Object();
        obj.a = dr4Var;
        obj.b = n00.i;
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
        obj2.a = (dr4) obj.a;
        obj2.b = (n00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(dr4 dr4Var) {
        boolean z;
        if (hic.N(dr4Var.Q) && dr4Var.Q != 2) {
            cr4 a = dr4Var.a();
            a.P = 2;
            dr4Var = new dr4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((j50) this.r).b(i(dr4Var)).d;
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
                h50 h50Var = this.t;
                h50Var.getClass();
                if (l > hic.b0(a, h50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        h50 h50Var;
        boolean z;
        rz0 rz0Var = this.k;
        boolean z2 = false;
        if (((Exception) rz0Var.c) != null) {
            ((j50) ((ic3) rz0Var.d).r).getClass();
            synchronized (h50.s) {
                if (h50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < rz0Var.b) {
                return false;
            }
        }
        try {
            h50Var = b((p10) this.p.e);
        } catch (q40 e) {
            p10 p10Var = (p10) this.p.e;
            int i = p10Var.f;
            boolean N = hic.N(p10Var.a);
            dj2 dj2Var = this.p;
            if (N) {
                b = ((p10) dj2Var.e).b * dj2Var.b;
            } else {
                int i2 = ((dr4) dj2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = qre.b(((p10) dj2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            p10 p10Var2 = (p10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(p10Var2.b, p10Var2.c, p10Var2.a));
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
                o10 a = ((p10) this.p.e).a();
                a.f = i;
                p10 p10Var3 = new p10(a);
                try {
                    h50 b2 = b(p10Var3);
                    this.p = this.p.c(p10Var3);
                    h50Var = b2;
                } catch (q40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((p10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = h50Var;
        gc3 gc3Var = new gc3(this, (p10) this.p.e);
        this.j = gc3Var;
        h50Var.i.a(gc3Var);
        if (this.t.c()) {
            dj2 dj2Var2 = this.p;
            if (((p10) dj2Var2.e).k) {
                h50 h50Var2 = this.t;
                dr4 dr4Var = (dr4) dj2Var2.c;
                h50Var2.d(dr4Var.R, dr4Var.S);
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
        r40 r40Var = this.n;
        if (r40Var != null) {
            Object obj = this.p.e;
            r40Var.K(new kj5((byte) 14));
            if (z2) {
                this.U = true;
                dj2 dj2Var3 = this.p;
                o10 a2 = ((p10) dj2Var3.e).a();
                a2.h = this.T;
                this.p = dj2Var3.c(new p10(a2));
                dj2 dj2Var4 = this.o;
                if (dj2Var4 != null) {
                    o10 a3 = ((p10) dj2Var4.e).a();
                    a3.h = this.T;
                    this.o = dj2Var4.c(new p10(a3));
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
            h50 h50Var = this.t;
            k50 k50Var = h50Var.e;
            k50Var.e();
            if (k50Var.u == -9223372036854775807L) {
                k50Var.h.a(0);
            }
            k50Var.w = k50Var.a();
            if (!h50Var.j || h50Var.c()) {
                h50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            h50 h50Var = this.t;
            k50 k50Var = h50Var.e;
            if (k50Var.u != -9223372036854775807L) {
                k50Var.b.getClass();
                k50Var.u = hic.T(SystemClock.elapsedRealtime());
            }
            k50Var.j = hic.Z(k50Var.e, k50Var.a());
            k50Var.h.a(0);
            if (!h50Var.j || h50Var.c()) {
                h50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            h50 h50Var = this.t;
            if (!h50Var.j) {
                h50Var.j = true;
                k50 k50Var = h50Var.e;
                long b = h50Var.b();
                k50Var.w = k50Var.a();
                k50Var.b.getClass();
                k50Var.u = hic.T(SystemClock.elapsedRealtime());
                k50Var.x = b;
                h50Var.a.stop();
                h50Var.o = 0;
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
                this.p = this.p.c(((j50) this.r).c(i((dr4) dj2Var.d)));
            } catch (k10 e) {
                cqa.k(new p40(e, (dr4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        hs5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((m30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        h30 h30Var = this.q;
        if (h30Var != null) {
            te9 te9Var = h30Var.a;
            for (int i = 0; i < te9Var.d; i++) {
                m30 m30Var = (m30) te9Var.get(i);
                m30Var.c(k30.d);
                m30Var.reset();
            }
            h30Var.b.clear();
            h30Var.c = new ByteBuffer[0];
            i30 i30Var = i30.e;
            h30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            h50 h50Var = this.t;
            uk8 uk8Var = this.x;
            AudioTrack audioTrack = h50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(hic.h(uk8Var.a, 0.1f, 8.0f)).setPitch(hic.h(uk8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bmd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            k50 k50Var = h50Var.e;
            k50Var.i = audioTrack.getPlaybackParams().getSpeed();
            k50Var.h.a(0);
            k50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new uk8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(q10 q10Var) {
        if (q10Var.equals(this.r)) {
            return;
        }
        ((j50) this.r).d();
        this.r = q10Var;
        fc3 fc3Var = this.s;
        if (fc3Var != null) {
            j50 j50Var = (j50) q10Var;
            j50Var.f();
            cc6 cc6Var = j50Var.e;
            if (cc6Var == null) {
                cc6Var = new cc6(Thread.currentThread());
                j50Var.e = cc6Var;
            }
            cc6Var.a(fc3Var);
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
