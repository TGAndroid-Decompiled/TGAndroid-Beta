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
public final class pb3 implements h40 {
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
    public fb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final u07 b;
    public boolean b0;
    public final yi1 c;
    public long c0;
    public final jbc d;
    public long d0;
    public final hyb e;
    public Handler e0;
    public final hyb f;
    public final de9 g;
    public final ArrayDeque h;
    public byte i;
    public nb3 j;
    public final fz0 k;
    public final fz0 l;
    public yk8 m;
    public e40 n;
    public qi2 o;
    public qi2 p;
    public u20 q;
    public d10 r;
    public mb3 s;
    public u40 t;
    public a00 u;
    public ob3 v;
    public ob3 w;
    public ek8 x;
    public boolean y;
    public long z;

    public pb3(m30 m30Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) m30Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = a00.i;
        this.b = (u07) m30Var.d;
        this.i = (byte) 0;
        this.r = (w40) m30Var.f;
        ?? of0Var = new of0();
        this.c = of0Var;
        ?? of0Var2 = new of0();
        of0Var2.m = mhc.b;
        this.d = of0Var2;
        this.e = new hyb((byte) 1);
        this.f = new hyb((byte) 0);
        this.g = or5.v(of0Var2, of0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        ek8 ek8Var = ek8.d;
        this.w = new ob3(ek8Var, 0L, 0L);
        this.x = ek8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new fz0(this);
        this.l = new fz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(fb0 fb0Var) {
        if (this.V.equals(fb0Var)) {
            return;
        }
        fb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = fb0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.B(java.nio.ByteBuffer):void");
    }

    public final void C(ek8 ek8Var) {
        if (E()) {
            this.x = ek8Var;
            x();
            return;
        }
        ek8 ek8Var2 = new ek8(mhc.h(ek8Var.a, 0.1f, 8.0f), mhc.h(ek8Var.b, 0.1f, 8.0f));
        this.x = ek8Var2;
        ob3 ob3Var = new ob3(ek8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = ob3Var;
        } else {
            this.w = ob3Var;
        }
    }

    public final void D(long j) {
        long j2;
        qi2 qi2Var = this.p;
        this.q = (u20) qi2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((exb) qi2Var.g) != exb.a && qi2Var.h != null) {
                bxb bxbVar = new bxb();
                qi2 qi2Var2 = this.p;
                ((exb) qi2Var2.g).g(qi2Var2.h, bxbVar);
                j2 += bxbVar.e;
            }
        }
        u20 u20Var = this.q;
        w20 w20Var = new w20();
        qi2 qi2Var3 = this.p;
        w20Var.b = (exb) qi2Var3.g;
        w20Var.c = qi2Var3.h;
        w20Var.a = j2;
        x20 a = w20Var.a();
        de9 de9Var = u20Var.a;
        ArrayList arrayList = u20Var.b;
        arrayList.clear();
        u20Var.d = false;
        for (int i = 0; i < de9Var.d; i++) {
            z20 z20Var = (z20) de9Var.get(i);
            z20Var.c(a);
            if (z20Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = z20Var.g(j3);
                a = obj.a();
                arrayList.add(z20Var);
            }
        }
        u20Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= u20Var.a(); i2++) {
            u20Var.c[i2] = ((z20) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        qi2 qi2Var = this.p;
        if (qi2Var != null && ((c10) qi2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        ek8 ek8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        u07 u07Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((jq4) this.p.c).Q;
                ek8Var = this.x;
                gta gtaVar = (gta) u07Var.d;
                float f = ek8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                y1f.f(z);
                if (gtaVar.b != f) {
                    gtaVar.b = f;
                    gtaVar.h = true;
                }
                float f2 = ek8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y1f.f(z2);
                if (gtaVar.c != f2) {
                    gtaVar.c = f2;
                    gtaVar.h = true;
                }
            } else {
                ek8Var = ek8.d;
            }
            this.x = ek8Var;
        } else {
            ek8Var = ek8.d;
        }
        ek8 ek8Var2 = ek8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((jq4) this.p.c).Q;
            z3 = this.y;
            ((fqa) u07Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new ob3(ek8Var2, Math.max(0L, j), mhc.Z(((c10) this.p.e).b, l())));
        D(j);
        e40 e40Var = this.n;
        if (e40Var != null) {
            e40Var.i(this.y);
        }
    }

    public final u40 b(c10 c10Var) {
        try {
            return ((w40) this.r).a(c10Var);
        } catch (a10 e) {
            d40 d40Var = new d40(c10Var.b, c10Var.c, c10Var.a, c10Var.f, (jq4) this.p.c, c10Var.e, e);
            e40 e40Var = this.n;
            if (e40Var != null) {
                e40Var.e0(d40Var);
            }
            throw d40Var;
        }
    }

    public final void c(b40 b40Var) {
        int i;
        u20 u20Var;
        jq4 jq4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            mb3 mb3Var = new mb3(this);
            this.s = mb3Var;
            w40 w40Var = (w40) this.r;
            w40Var.f();
            ib6 ib6Var = w40Var.e;
            if (ib6Var == null) {
                ib6Var = new ib6(Thread.currentThread());
                w40Var.e = ib6Var;
            }
            ib6Var.a(mb3Var);
        }
        jq4 jq4Var2 = b40Var.a;
        String str = jq4Var2.t;
        int i3 = jq4Var2.N;
        int i4 = jq4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            y1f.f(mhc.N(i4));
            int u = mhc.u(i4) * i3;
            ?? gr5Var = new gr5(4);
            gr5Var.d(this.g);
            gr5Var.c(this.e);
            z20[] z20VarArr = (z20[]) this.b.b;
            int length = z20VarArr.length;
            o0f.a(length, z20VarArr);
            gr5Var.e(length);
            System.arraycopy(z20VarArr, 0, gr5Var.a, gr5Var.b, length);
            gr5Var.b += length;
            u20 u20Var2 = new u20(gr5Var.f());
            if (u20Var2.equals(this.q)) {
                u20Var2 = this.q;
            }
            int i6 = jq4Var2.R;
            int i7 = jq4Var2.S;
            jbc jbcVar = this.d;
            jbcVar.i = i6;
            jbcVar.j = i7;
            this.c.i = b40Var.b;
            v20 v20Var = new v20(jq4Var2.P, i3, i4);
            try {
                de9 de9Var = u20Var2.a;
                if (!v20Var.equals(v20.e)) {
                    for (int i8 = 0; i8 < de9Var.d; i8++) {
                        z20 z20Var = (z20) de9Var.get(i8);
                        v20 e = z20Var.e(v20Var);
                        if (z20Var.isActive()) {
                            y1f.p(!e.equals(v20.e));
                            v20Var = e;
                        }
                    }
                    int i9 = v20Var.b;
                    int i10 = v20Var.c;
                    iq4 a = jq4Var2.a();
                    a.P = i10;
                    a.O = v20Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = jq4Var2.O;
                    }
                    a.N = i5;
                    jq4 jq4Var3 = new jq4(a);
                    i = u;
                    u20Var = u20Var2;
                    i2 = mhc.u(i10) * i9;
                    jq4Var = jq4Var3;
                } else {
                    throw new y20(v20Var);
                }
            } catch (y20 e2) {
                throw new c40(e2, jq4Var2);
            }
        } else {
            mr5 mr5Var = or5.b;
            i = -1;
            u20Var = new u20(de9.e);
            jq4Var = jq4Var2;
            i2 = -1;
        }
        y00 i11 = i(jq4Var);
        jq4 jq4Var4 = (jq4) i11.a;
        try {
            c10 c = ((w40) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    exb exbVar = b40Var.c;
                    y27 y27Var = b40Var.d;
                    if (y27Var != null) {
                        obj = y27Var.a;
                    } else {
                        obj = null;
                    }
                    qi2 qi2Var = new qi2(jq4Var2, jq4Var, i, i2, c, u20Var, exbVar, obj);
                    if (p()) {
                        this.o = qi2Var;
                        return;
                    } else {
                        this.p = qi2Var;
                        return;
                    }
                }
                throw new c40("Invalid output channel config (isOffload=" + z + ")", jq4Var4);
            }
            throw new c40("Invalid output encoding (isOffload=" + z + ")", jq4Var4);
        } catch (x00 e3) {
            throw new c40(e3, jq4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.e():boolean");
    }

    public final void f() {
        p40 p40Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new ob3(this.x, 0L, 0L);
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
            qi2 qi2Var = this.o;
            if (qi2Var != null) {
                this.p = qi2Var;
                this.o = null;
            }
            u40 u40Var = this.t;
            if (u40Var.e.d.getPlayState() == 3) {
                u40Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && u40Var.c()) {
                t40 t40Var = u40Var.h;
                t40Var.getClass();
                t40Var.a();
            }
            if (i >= 24 && (p40Var = u40Var.d) != null) {
                p40Var.b();
                u40Var.d = null;
            }
            AudioTrack audioTrack = u40Var.a;
            ib6 ib6Var = u40Var.i;
            Handler q = mhc.q(null);
            synchronized (u40.s) {
                ScheduledExecutorService scheduledExecutorService = u40.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new h30((byte) 9));
                    u40.t = scheduledExecutorService;
                }
                u40.u++;
                scheduledExecutorService.schedule(new gv6(audioTrack, q, ib6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        fz0 fz0Var = this.l;
        fz0Var.c = null;
        fz0Var.a = -9223372036854775807L;
        fz0Var.b = -9223372036854775807L;
        fz0 fz0Var2 = this.k;
        fz0Var2.c = null;
        fz0Var2.a = -9223372036854775807L;
        fz0Var2.b = -9223372036854775807L;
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
            return mhc.Z(((c10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = rqe.b(((c10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        y1f.p(z);
        return mhc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        fta ftaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), mhc.Z(((c10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((ob3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (ob3) arrayDeque.remove();
            }
            ob3 ob3Var = this.w;
            long j2 = min - ob3Var.c;
            long D = mhc.D(j2, ob3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            u07 u07Var = this.b;
            if (isEmpty) {
                gta gtaVar = (gta) u07Var.d;
                if (gtaVar.isActive()) {
                    if (gtaVar.m >= 1024) {
                        long j3 = gtaVar.l;
                        gtaVar.i.getClass();
                        long o = j3 - (ftaVar.i.o() * (ftaVar.j * ftaVar.b));
                        int i = gtaVar.g.a;
                        int i2 = gtaVar.f.a;
                        long j4 = gtaVar.m;
                        if (i == i2) {
                            j2 = mhc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = mhc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (gtaVar.b * j2);
                    }
                }
                ob3 ob3Var2 = this.w;
                j = ob3Var2.b + j2;
                ob3Var2.d = j2 - D;
            } else {
                ob3 ob3Var3 = this.w;
                j = ob3Var3.b + D + ob3Var3.d;
            }
            long j5 = ((fqa) u07Var.c).l;
            long Z = mhc.Z(((c10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = mhc.Z(((c10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new od2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final y00 i(jq4 jq4Var) {
        ?? obj = new Object();
        obj.a = jq4Var;
        obj.b = a00.i;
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
        obj2.a = (jq4) obj.a;
        obj2.b = (a00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(jq4 jq4Var) {
        boolean z;
        if (mhc.N(jq4Var.Q) && jq4Var.Q != 2) {
            iq4 a = jq4Var.a();
            a.P = 2;
            jq4Var = new jq4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((w40) this.r).b(i(jq4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                u40 u40Var = this.t;
                u40Var.getClass();
                if (l > mhc.b0(a, u40Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        u40 u40Var;
        boolean z;
        fz0 fz0Var = this.k;
        boolean z2 = false;
        if (((Exception) fz0Var.c) != null) {
            ((w40) ((pb3) fz0Var.d).r).getClass();
            synchronized (u40.s) {
                if (u40.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < fz0Var.b) {
                return false;
            }
        }
        try {
            u40Var = b((c10) this.p.e);
        } catch (d40 e) {
            c10 c10Var = (c10) this.p.e;
            int i = c10Var.f;
            boolean N = mhc.N(c10Var.a);
            qi2 qi2Var = this.p;
            if (N) {
                b = ((c10) qi2Var.e).b * qi2Var.b;
            } else {
                int i2 = ((jq4) qi2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = rqe.b(((c10) qi2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            c10 c10Var2 = (c10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(c10Var2.b, c10Var2.c, c10Var2.a));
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
                b10 a = ((c10) this.p.e).a();
                a.f = i;
                c10 c10Var3 = new c10(a);
                try {
                    u40 b2 = b(c10Var3);
                    this.p = this.p.c(c10Var3);
                    u40Var = b2;
                } catch (d40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((c10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = u40Var;
        nb3 nb3Var = new nb3(this, (c10) this.p.e);
        this.j = nb3Var;
        u40Var.i.a(nb3Var);
        if (this.t.c()) {
            qi2 qi2Var2 = this.p;
            if (((c10) qi2Var2.e).k) {
                u40 u40Var2 = this.t;
                jq4 jq4Var = (jq4) qi2Var2.c;
                u40Var2.d(jq4Var.R, jq4Var.S);
            }
        }
        yk8 yk8Var = this.m;
        if (yk8Var != null) {
            this.t.f(yk8Var);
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
        e40 e40Var = this.n;
        if (e40Var != null) {
            Object obj = this.p.e;
            e40Var.J(new pi5((byte) 14));
            if (z2) {
                this.U = true;
                qi2 qi2Var3 = this.p;
                b10 a2 = ((c10) qi2Var3.e).a();
                a2.h = this.T;
                this.p = qi2Var3.c(new c10(a2));
                qi2 qi2Var4 = this.o;
                if (qi2Var4 != null) {
                    b10 a3 = ((c10) qi2Var4.e).a();
                    a3.h = this.T;
                    this.o = qi2Var4.c(new c10(a3));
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
            u40 u40Var = this.t;
            x40 x40Var = u40Var.e;
            x40Var.e();
            if (x40Var.u == -9223372036854775807L) {
                x40Var.h.a(0);
            }
            x40Var.w = x40Var.a();
            if (!u40Var.j || u40Var.c()) {
                u40Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            u40 u40Var = this.t;
            x40 x40Var = u40Var.e;
            if (x40Var.u != -9223372036854775807L) {
                x40Var.b.getClass();
                x40Var.u = mhc.T(SystemClock.elapsedRealtime());
            }
            x40Var.j = mhc.Z(x40Var.e, x40Var.a());
            x40Var.h.a(0);
            if (!u40Var.j || u40Var.c()) {
                u40Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            u40 u40Var = this.t;
            if (!u40Var.j) {
                u40Var.j = true;
                x40 x40Var = u40Var.e;
                long b = u40Var.b();
                x40Var.w = x40Var.a();
                x40Var.b.getClass();
                x40Var.u = mhc.T(SystemClock.elapsedRealtime());
                x40Var.x = b;
                u40Var.a.stop();
                u40Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb3.u(long):void");
    }

    public final void v() {
        qi2 qi2Var = this.p;
        if (qi2Var != null) {
            qi2 qi2Var2 = this.o;
            if (qi2Var2 != null) {
                this.p = qi2Var2;
                this.o = null;
                qi2Var = qi2Var2;
            }
            try {
                this.p = this.p.c(((w40) this.r).c(i((jq4) qi2Var.d)));
            } catch (x00 e) {
                wka.k(new c40(e, (jq4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        mr5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((z20) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        u20 u20Var = this.q;
        if (u20Var != null) {
            de9 de9Var = u20Var.a;
            for (int i = 0; i < de9Var.d; i++) {
                z20 z20Var = (z20) de9Var.get(i);
                z20Var.c(x20.d);
                z20Var.reset();
            }
            u20Var.b.clear();
            u20Var.c = new ByteBuffer[0];
            v20 v20Var = v20.e;
            u20Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            u40 u40Var = this.t;
            ek8 ek8Var = this.x;
            AudioTrack audioTrack = u40Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(mhc.h(ek8Var.a, 0.1f, 8.0f)).setPitch(mhc.h(ek8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                bld.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            x40 x40Var = u40Var.e;
            x40Var.i = audioTrack.getPlaybackParams().getSpeed();
            x40Var.h.a(0);
            x40Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new ek8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(d10 d10Var) {
        if (d10Var.equals(this.r)) {
            return;
        }
        ((w40) this.r).d();
        this.r = d10Var;
        mb3 mb3Var = this.s;
        if (mb3Var != null) {
            w40 w40Var = (w40) d10Var;
            w40Var.f();
            ib6 ib6Var = w40Var.e;
            if (ib6Var == null) {
                ib6Var = new ib6(Thread.currentThread());
                w40Var.e = ib6Var;
            }
            ib6Var.a(mb3Var);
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
