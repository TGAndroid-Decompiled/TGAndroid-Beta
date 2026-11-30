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
public final class sa3 implements x30 {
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
    public final vy6 b;
    public boolean b0;
    public final mi1 c;
    public long c0;
    public final u8c d;
    public long d0;
    public final tvb e;
    public Handler e0;
    public final tvb f;
    public final rb9 g;
    public final ArrayDeque h;
    public byte i;
    public qa3 j;
    public final uy0 k;
    public final uy0 l;
    public ki8 m;
    public u30 n;
    public wh2 o;
    public wh2 p;
    public k20 q;
    public s00 r;
    public pa3 s;
    public k40 t;
    public nz u;
    public ra3 v;
    public ra3 w;
    public qh8 x;
    public boolean y;
    public long z;

    public sa3(c30 c30Var) {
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
        this.b = (vy6) c30Var.d;
        this.i = (byte) 0;
        this.r = (m40) c30Var.f;
        ?? ef0Var = new ef0();
        this.c = ef0Var;
        ?? ef0Var2 = new ef0();
        ef0Var2.m = xec.b;
        this.d = ef0Var2;
        this.e = new tvb((byte) 1);
        this.f = new tvb((byte) 0);
        this.g = op5.v(ef0Var2, ef0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        qh8 qh8Var = qh8.d;
        this.w = new ra3(qh8Var, 0L, 0L);
        this.x = qh8Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.k(int, java.nio.ByteBuffer):int");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.B(java.nio.ByteBuffer):void");
    }

    public final void C(qh8 qh8Var) {
        if (E()) {
            this.x = qh8Var;
            x();
            return;
        }
        qh8 qh8Var2 = new qh8(xec.h(qh8Var.a, 0.1f, 8.0f), xec.h(qh8Var.b, 0.1f, 8.0f));
        this.x = qh8Var2;
        ra3 ra3Var = new ra3(qh8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ra3Var;
        } else {
            this.w = ra3Var;
        }
    }

    public final void D(long j) {
        long j2;
        wh2 wh2Var = this.p;
        this.q = (k20) wh2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((qub) wh2Var.g) != qub.a && wh2Var.h != null) {
                nub nubVar = new nub();
                wh2 wh2Var2 = this.p;
                ((qub) wh2Var2.g).g(wh2Var2.h, nubVar);
                j2 += nubVar.e;
            }
        }
        k20 k20Var = this.q;
        m20 m20Var = new m20();
        wh2 wh2Var3 = this.p;
        m20Var.b = (qub) wh2Var3.g;
        m20Var.c = wh2Var3.h;
        m20Var.a = j2;
        n20 a = m20Var.a();
        rb9 rb9Var = k20Var.a;
        ArrayList arrayList = k20Var.b;
        arrayList.clear();
        k20Var.d = false;
        for (int i = 0; i < rb9Var.d; i++) {
            p20 p20Var = (p20) rb9Var.get(i);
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
        wh2 wh2Var = this.p;
        if (wh2Var != null && ((r00) wh2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        qh8 qh8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        vy6 vy6Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((ip4) this.p.c).Q;
                qh8Var = this.x;
                tqa tqaVar = (tqa) vy6Var.d;
                float f = qh8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                yye.f(z);
                if (tqaVar.b != f) {
                    tqaVar.b = f;
                    tqaVar.h = true;
                }
                float f2 = qh8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yye.f(z2);
                if (tqaVar.c != f2) {
                    tqaVar.c = f2;
                    tqaVar.h = true;
                }
            } else {
                qh8Var = qh8.d;
            }
            this.x = qh8Var;
        } else {
            qh8Var = qh8.d;
        }
        qh8 qh8Var2 = qh8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((ip4) this.p.c).Q;
            z3 = this.y;
            ((qna) vy6Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new ra3(qh8Var2, Math.max(0L, j), xec.Z(((r00) this.p.e).b, l())));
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
            t30 t30Var = new t30(r00Var.b, r00Var.c, r00Var.a, r00Var.f, (ip4) this.p.c, r00Var.e, e);
            u30 u30Var = this.n;
            if (u30Var != null) {
                u30Var.h0(t30Var);
            }
            throw t30Var;
        }
    }

    public final void c(r30 r30Var) {
        int i;
        k20 k20Var;
        ip4 ip4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            pa3 pa3Var = new pa3(this);
            this.s = pa3Var;
            m40 m40Var = (m40) this.r;
            m40Var.f();
            h96 h96Var = m40Var.e;
            if (h96Var == null) {
                h96Var = new h96(Thread.currentThread());
                m40Var.e = h96Var;
            }
            h96Var.a(pa3Var);
        }
        ip4 ip4Var2 = r30Var.a;
        String str = ip4Var2.t;
        int i3 = ip4Var2.N;
        int i4 = ip4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            yye.f(xec.N(i4));
            int u = xec.u(i4) * i3;
            ?? gp5Var = new gp5(4);
            gp5Var.d(this.g);
            gp5Var.c(this.e);
            p20[] p20VarArr = (p20[]) this.b.b;
            int length = p20VarArr.length;
            pxe.a(length, p20VarArr);
            gp5Var.e(length);
            System.arraycopy(p20VarArr, 0, gp5Var.a, gp5Var.b, length);
            gp5Var.b += length;
            k20 k20Var2 = new k20(gp5Var.f());
            if (k20Var2.equals(this.q)) {
                k20Var2 = this.q;
            }
            int i6 = ip4Var2.R;
            int i7 = ip4Var2.S;
            u8c u8cVar = this.d;
            u8cVar.i = i6;
            u8cVar.j = i7;
            this.c.i = r30Var.b;
            l20 l20Var = new l20(ip4Var2.P, i3, i4);
            try {
                rb9 rb9Var = k20Var2.a;
                if (!l20Var.equals(l20.e)) {
                    for (int i8 = 0; i8 < rb9Var.d; i8++) {
                        p20 p20Var = (p20) rb9Var.get(i8);
                        l20 e = p20Var.e(l20Var);
                        if (p20Var.isActive()) {
                            yye.p(!e.equals(l20.e));
                            l20Var = e;
                        }
                    }
                    int i9 = l20Var.b;
                    int i10 = l20Var.c;
                    hp4 a = ip4Var2.a();
                    a.P = i10;
                    a.O = l20Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = ip4Var2.O;
                    }
                    a.N = i5;
                    ip4 ip4Var3 = new ip4(a);
                    i = u;
                    k20Var = k20Var2;
                    i2 = xec.u(i10) * i9;
                    ip4Var = ip4Var3;
                } else {
                    throw new o20(l20Var);
                }
            } catch (o20 e2) {
                throw new s30(e2, ip4Var2);
            }
        } else {
            mp5 mp5Var = op5.b;
            i = -1;
            k20Var = new k20(rb9.e);
            ip4Var = ip4Var2;
            i2 = -1;
        }
        n00 i11 = i(ip4Var);
        ip4 ip4Var4 = (ip4) i11.a;
        try {
            r00 c = ((m40) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    qub qubVar = r30Var.c;
                    z07 z07Var = r30Var.d;
                    if (z07Var != null) {
                        obj = z07Var.a;
                    } else {
                        obj = null;
                    }
                    wh2 wh2Var = new wh2(ip4Var2, ip4Var, i, i2, c, k20Var, qubVar, obj);
                    if (p()) {
                        this.o = wh2Var;
                        return;
                    } else {
                        this.p = wh2Var;
                        return;
                    }
                }
                throw new s30("Invalid output channel config (isOffload=" + z + ")", ip4Var4);
            }
            throw new s30("Invalid output encoding (isOffload=" + z + ")", ip4Var4);
        } catch (m00 e3) {
            throw new s30(e3, ip4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.e():boolean");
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
            this.w = new ra3(this.x, 0L, 0L);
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
            wh2 wh2Var = this.o;
            if (wh2Var != null) {
                this.p = wh2Var;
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
            h96 h96Var = k40Var.i;
            Handler q = xec.q(null);
            synchronized (k40.s) {
                ScheduledExecutorService scheduledExecutorService = k40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new x20((byte) 9));
                    k40.t = scheduledExecutorService;
                }
                k40.u++;
                scheduledExecutorService.schedule(new ht6(audioTrack, q, h96Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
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
            return xec.Z(((r00) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = mne.b(((r00) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        return xec.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        sqa sqaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), xec.Z(((r00) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((ra3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (ra3) arrayDeque.remove();
            }
            ra3 ra3Var = this.w;
            long j2 = min - ra3Var.c;
            long D = xec.D(j2, ra3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            vy6 vy6Var = this.b;
            if (isEmpty) {
                tqa tqaVar = (tqa) vy6Var.d;
                if (tqaVar.isActive()) {
                    if (tqaVar.m >= 1024) {
                        long j3 = tqaVar.l;
                        tqaVar.i.getClass();
                        long o = j3 - (sqaVar.i.o() * (sqaVar.j * sqaVar.b));
                        int i = tqaVar.g.a;
                        int i2 = tqaVar.f.a;
                        long j4 = tqaVar.m;
                        if (i == i2) {
                            j2 = xec.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = xec.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (tqaVar.b * j2);
                    }
                }
                ra3 ra3Var2 = this.w;
                j = ra3Var2.b + j2;
                ra3Var2.d = j2 - D;
            } else {
                ra3 ra3Var3 = this.w;
                j = ra3Var3.b + D + ra3Var3.d;
            }
            long j5 = ((qna) vy6Var.c).l;
            long Z = xec.Z(((r00) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = xec.Z(((r00) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new ee2(this, (byte) 25), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final n00 i(ip4 ip4Var) {
        ?? obj = new Object();
        obj.a = ip4Var;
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
        obj2.a = (ip4) obj.a;
        obj2.b = (nz) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(ip4 ip4Var) {
        boolean z;
        if (xec.N(ip4Var.Q) && ip4Var.Q != 2) {
            hp4 a = ip4Var.a();
            a.P = 2;
            ip4Var = new ip4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((m40) this.r).b(i(ip4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                k40 k40Var = this.t;
                k40Var.getClass();
                if (l > xec.b0(a, k40Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
            ((m40) ((sa3) uy0Var.d).r).getClass();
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
            boolean N = xec.N(r00Var.a);
            wh2 wh2Var = this.p;
            if (N) {
                b = ((r00) wh2Var.e).b * wh2Var.b;
            } else {
                int i2 = ((ip4) wh2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = mne.b(((r00) wh2Var.e).a);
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
        qa3 qa3Var = new qa3(this, (r00) this.p.e);
        this.j = qa3Var;
        k40Var.i.a(qa3Var);
        if (this.t.c()) {
            wh2 wh2Var2 = this.p;
            if (((r00) wh2Var2.e).k) {
                k40 k40Var2 = this.t;
                ip4 ip4Var = (ip4) wh2Var2.c;
                k40Var2.d(ip4Var.R, ip4Var.S);
            }
        }
        ki8 ki8Var = this.m;
        if (ki8Var != null) {
            this.t.f(ki8Var);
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
            u30Var.M(new og5((byte) 14));
            if (z2) {
                this.U = true;
                wh2 wh2Var3 = this.p;
                q00 a2 = ((r00) wh2Var3.e).a();
                a2.h = this.T;
                this.p = wh2Var3.c(new r00(a2));
                wh2 wh2Var4 = this.o;
                if (wh2Var4 != null) {
                    q00 a3 = ((r00) wh2Var4.e).a();
                    a3.h = this.T;
                    this.o = wh2Var4.c(new r00(a3));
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
                n40Var.u = xec.T(SystemClock.elapsedRealtime());
            }
            n40Var.j = xec.Z(n40Var.e, n40Var.a());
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
                n40Var.u = xec.T(SystemClock.elapsedRealtime());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa3.u(long):void");
    }

    public final void v() {
        wh2 wh2Var = this.p;
        if (wh2Var != null) {
            wh2 wh2Var2 = this.o;
            if (wh2Var2 != null) {
                this.p = wh2Var2;
                this.o = null;
                wh2Var = wh2Var2;
            }
            try {
                this.p = this.p.c(((m40) this.r).c(i((ip4) wh2Var.d)));
            } catch (m00 e) {
                eu9.l(new s30(e, (ip4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mp5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((p20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        k20 k20Var = this.q;
        if (k20Var != null) {
            rb9 rb9Var = k20Var.a;
            for (int i = 0; i < rb9Var.d; i++) {
                p20 p20Var = (p20) rb9Var.get(i);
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
            qh8 qh8Var = this.x;
            AudioTrack audioTrack = k40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(xec.h(qh8Var.a, 0.1f, 8.0f)).setPitch(xec.h(qh8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bid.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            n40 n40Var = k40Var.e;
            n40Var.i = audioTrack.getPlaybackParams().getSpeed();
            n40Var.h.a(0);
            n40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new qh8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(s00 s00Var) {
        if (s00Var.equals(this.r)) {
            return;
        }
        ((m40) this.r).d();
        this.r = s00Var;
        pa3 pa3Var = this.s;
        if (pa3Var != null) {
            m40 m40Var = (m40) s00Var;
            m40Var.f();
            h96 h96Var = m40Var.e;
            if (h96Var == null) {
                h96Var = new h96(Thread.currentThread());
                m40Var.e = h96Var;
            }
            h96Var.a(pa3Var);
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
