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
public final class nc3 implements a50 {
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
    public yb0 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final f27 b;
    public boolean b0;
    public final rj1 c;
    public long c0;
    public final wdc d;
    public long d0;
    public final v0c e;
    public Handler e0;
    public final v0c f;
    public final ig9 g;
    public final ArrayDeque h;
    public byte i;
    public lc3 j;
    public final xz0 k;
    public final xz0 l;
    public cn8 m;
    public x40 n;
    public ij2 o;
    public ij2 p;
    public n30 q;
    public w10 r;
    public kc3 s;
    public n50 t;
    public t00 u;
    public mc3 v;
    public mc3 w;
    public im8 x;
    public boolean y;
    public long z;

    public nc3(f40 f40Var) {
        Context applicationContext;
        int deviceId;
        Context context = (Context) f40Var.b;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        this.u = t00.i;
        this.b = (f27) f40Var.d;
        this.i = (byte) 0;
        this.r = (p50) f40Var.f;
        ?? hg0Var = new hg0();
        this.c = hg0Var;
        ?? hg0Var2 = new hg0();
        hg0Var2.m = dkc.b;
        this.d = hg0Var2;
        this.e = new v0c((byte) 1);
        this.f = new v0c((byte) 0);
        this.g = ys5.v(hg0Var2, hg0Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new Object();
        im8 im8Var = im8.d;
        this.w = new mc3(im8Var, 0L, 0L);
        this.x = im8Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new xz0(this);
        this.l = new xz0(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    public static int k(int r10, java.nio.ByteBuffer r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.k(int, java.nio.ByteBuffer):int");
    }

    public final void A(yb0 yb0Var) {
        if (this.V.equals(yb0Var)) {
            return;
        }
        yb0Var.getClass();
        if (this.t != null) {
            this.V.getClass();
        }
        this.V = yb0Var;
    }

    public final void B(java.nio.ByteBuffer r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.B(java.nio.ByteBuffer):void");
    }

    public final void C(im8 im8Var) {
        if (E()) {
            this.x = im8Var;
            x();
            return;
        }
        im8 im8Var2 = new im8(dkc.h(im8Var.a, 0.1f, 8.0f), dkc.h(im8Var.b, 0.1f, 8.0f));
        this.x = im8Var2;
        mc3 mc3Var = new mc3(im8Var2, -9223372036854775807L, -9223372036854775807L);
        if (p()) {
            this.v = mc3Var;
        } else {
            this.w = mc3Var;
        }
    }

    public final void D(long j) {
        long j2;
        ij2 ij2Var = this.p;
        this.q = (n30) ij2Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((uzb) ij2Var.g) != uzb.a && ij2Var.h != null) {
                rzb rzbVar = new rzb();
                ij2 ij2Var2 = this.p;
                ((uzb) ij2Var2.g).g(ij2Var2.h, rzbVar);
                j2 += rzbVar.e;
            }
        }
        n30 n30Var = this.q;
        p30 p30Var = new p30();
        ij2 ij2Var3 = this.p;
        p30Var.b = (uzb) ij2Var3.g;
        p30Var.c = ij2Var3.h;
        p30Var.a = j2;
        q30 a = p30Var.a();
        ig9 ig9Var = n30Var.a;
        ArrayList arrayList = n30Var.b;
        arrayList.clear();
        n30Var.d = false;
        for (int i = 0; i < ig9Var.d; i++) {
            s30 s30Var = (s30) ig9Var.get(i);
            s30Var.c(a);
            if (s30Var.isActive()) {
                ?? obj = new Object();
                long j3 = a.a;
                obj.a = j3;
                obj.b = a.b;
                obj.c = a.c;
                obj.a = s30Var.g(j3);
                a = obj.a();
                arrayList.add(s30Var);
            }
        }
        n30Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= n30Var.a(); i2++) {
            n30Var.c[i2] = ((s30) arrayList.get(i2)).b();
        }
    }

    public final boolean E() {
        ij2 ij2Var = this.p;
        if (ij2Var != null && ((v10) ij2Var.e).j) {
            return true;
        }
        return false;
    }

    public final void a(long j) {
        im8 im8Var;
        boolean z;
        boolean z2;
        boolean E = E();
        boolean z3 = false;
        f27 f27Var = this.b;
        if (!E) {
            if (!this.Y && this.p.d()) {
                int i = ((or4) this.p.c).Q;
                im8Var = this.x;
                uva uvaVar = (uva) f27Var.d;
                float f = im8Var.a;
                if (f > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                u4f.f(z);
                if (uvaVar.b != f) {
                    uvaVar.b = f;
                    uvaVar.h = true;
                }
                float f2 = im8Var.b;
                if (f2 > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u4f.f(z2);
                if (uvaVar.c != f2) {
                    uvaVar.c = f2;
                    uvaVar.h = true;
                }
            } else {
                im8Var = im8.d;
            }
            this.x = im8Var;
        } else {
            im8Var = im8.d;
        }
        im8 im8Var2 = im8Var;
        if (!this.Y && this.p.d()) {
            int i2 = ((or4) this.p.c).Q;
            z3 = this.y;
            ((osa) f27Var.c).j = z3;
        }
        this.y = z3;
        this.h.add(new mc3(im8Var2, Math.max(0L, j), dkc.Z(((v10) this.p.e).b, l())));
        D(j);
        x40 x40Var = this.n;
        if (x40Var != null) {
            x40Var.h(this.y);
        }
    }

    public final n50 b(v10 v10Var) {
        try {
            return ((p50) this.r).a(v10Var);
        } catch (t10 e) {
            w40 w40Var = new w40(v10Var.b, v10Var.c, v10Var.a, v10Var.f, (or4) this.p.c, v10Var.e, e);
            x40 x40Var = this.n;
            if (x40Var != null) {
                x40Var.n0(w40Var);
            }
            throw w40Var;
        }
    }

    public final void c(u40 u40Var) {
        int i;
        n30 n30Var;
        or4 or4Var;
        int i2;
        Object obj;
        if (this.s == null && this.a != null) {
            kc3 kc3Var = new kc3(this);
            this.s = kc3Var;
            p50 p50Var = (p50) this.r;
            p50Var.f();
            sc6 sc6Var = p50Var.e;
            if (sc6Var == null) {
                sc6Var = new sc6(Thread.currentThread());
                p50Var.e = sc6Var;
            }
            sc6Var.a(kc3Var);
        }
        or4 or4Var2 = u40Var.a;
        String str = or4Var2.t;
        int i3 = or4Var2.N;
        int i4 = or4Var2.Q;
        int i5 = -1;
        if ("audio/raw".equals(str)) {
            u4f.f(dkc.N(i4));
            int u = dkc.u(i4) * i3;
            ?? qs5Var = new qs5(4);
            qs5Var.d(this.g);
            qs5Var.c(this.e);
            s30[] s30VarArr = (s30[]) this.b.b;
            int length = s30VarArr.length;
            i3f.a(length, s30VarArr);
            qs5Var.e(length);
            System.arraycopy(s30VarArr, 0, qs5Var.a, qs5Var.b, length);
            qs5Var.b += length;
            n30 n30Var2 = new n30(qs5Var.f());
            if (n30Var2.equals(this.q)) {
                n30Var2 = this.q;
            }
            int i6 = or4Var2.R;
            int i7 = or4Var2.S;
            wdc wdcVar = this.d;
            wdcVar.i = i6;
            wdcVar.j = i7;
            this.c.i = u40Var.b;
            o30 o30Var = new o30(or4Var2.P, i3, i4);
            try {
                ig9 ig9Var = n30Var2.a;
                if (!o30Var.equals(o30.e)) {
                    for (int i8 = 0; i8 < ig9Var.d; i8++) {
                        s30 s30Var = (s30) ig9Var.get(i8);
                        o30 e = s30Var.e(o30Var);
                        if (s30Var.isActive()) {
                            u4f.p(!e.equals(o30.e));
                            o30Var = e;
                        }
                    }
                    int i9 = o30Var.b;
                    int i10 = o30Var.c;
                    nr4 a = or4Var2.a();
                    a.P = i10;
                    a.O = o30Var.a;
                    a.M = i9;
                    if (i9 == i3) {
                        i5 = or4Var2.O;
                    }
                    a.N = i5;
                    or4 or4Var3 = new or4(a);
                    i = u;
                    n30Var = n30Var2;
                    i2 = dkc.u(i10) * i9;
                    or4Var = or4Var3;
                } else {
                    throw new r30(o30Var);
                }
            } catch (r30 e2) {
                throw new v40(e2, or4Var2);
            }
        } else {
            ws5 ws5Var = ys5.b;
            i = -1;
            n30Var = new n30(ig9.e);
            or4Var = or4Var2;
            i2 = -1;
        }
        r10 i11 = i(or4Var);
        or4 or4Var4 = (or4) i11.a;
        try {
            v10 c = ((p50) this.r).c(i11);
            boolean z = c.e;
            if (c.a != 0) {
                if (c.c != 0) {
                    this.a0 = false;
                    uzb uzbVar = u40Var.c;
                    j47 j47Var = u40Var.d;
                    if (j47Var != null) {
                        obj = j47Var.a;
                    } else {
                        obj = null;
                    }
                    ij2 ij2Var = new ij2(or4Var2, or4Var, i, i2, c, n30Var, uzbVar, obj);
                    if (p()) {
                        this.o = ij2Var;
                        return;
                    } else {
                        this.p = ij2Var;
                        return;
                    }
                }
                throw new v40("Invalid output channel config (isOffload=" + z + ")", or4Var4);
            }
            throw new v40("Invalid output encoding (isOffload=" + z + ")", or4Var4);
        } catch (q10 e3) {
            throw new v40(e3, or4Var2);
        }
    }

    public final void d(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.d(long):void");
    }

    public final boolean e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.e():boolean");
    }

    public final void f() {
        i50 i50Var;
        if (p()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new mc3(this.x, 0L, 0L);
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
            ij2 ij2Var = this.o;
            if (ij2Var != null) {
                this.p = ij2Var;
                this.o = null;
            }
            n50 n50Var = this.t;
            if (n50Var.e.d.getPlayState() == 3) {
                n50Var.a.pause();
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 29 && n50Var.c()) {
                m50 m50Var = n50Var.h;
                m50Var.getClass();
                m50Var.a();
            }
            if (i >= 24 && (i50Var = n50Var.d) != null) {
                i50Var.b();
                n50Var.d = null;
            }
            AudioTrack audioTrack = n50Var.a;
            sc6 sc6Var = n50Var.i;
            Handler q = dkc.q(null);
            synchronized (n50.s) {
                ScheduledExecutorService scheduledExecutorService = n50.t;
                if (scheduledExecutorService == null) {
                    scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new a40((byte) 9));
                    n50.t = scheduledExecutorService;
                }
                n50.u++;
                scheduledExecutorService.schedule(new rw6(audioTrack, q, sc6Var, (byte) 14), 20L, TimeUnit.MILLISECONDS);
            }
            this.t = null;
        }
        xz0 xz0Var = this.l;
        xz0Var.c = null;
        xz0Var.a = -9223372036854775807L;
        xz0Var.b = -9223372036854775807L;
        xz0 xz0Var2 = this.k;
        xz0Var2.c = null;
        xz0Var2.a = -9223372036854775807L;
        xz0Var2.b = -9223372036854775807L;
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
            return dkc.Z(((v10) this.p.e).b, this.t.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.t.a.getBufferSizeInFrames();
        int b = kte.b(((v10) this.p.e).a);
        if (b != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        return dkc.b0(bufferSizeInFrames, 1000000L, b, RoundingMode.DOWN);
    }

    public final long h() {
        ArrayDeque arrayDeque;
        long j;
        tva tvaVar;
        if (p() && !this.H) {
            long min = Math.min(this.t.a(), dkc.Z(((v10) this.p.e).b, l()));
            while (true) {
                arrayDeque = this.h;
                if (arrayDeque.isEmpty() || min < ((mc3) arrayDeque.getFirst()).c) {
                    break;
                }
                this.w = (mc3) arrayDeque.remove();
            }
            mc3 mc3Var = this.w;
            long j2 = min - mc3Var.c;
            long D = dkc.D(j2, mc3Var.a.a);
            boolean isEmpty = arrayDeque.isEmpty();
            f27 f27Var = this.b;
            if (isEmpty) {
                uva uvaVar = (uva) f27Var.d;
                if (uvaVar.isActive()) {
                    if (uvaVar.m >= 1024) {
                        long j3 = uvaVar.l;
                        uvaVar.i.getClass();
                        long o = j3 - (tvaVar.i.o() * (tvaVar.j * tvaVar.b));
                        int i = uvaVar.g.a;
                        int i2 = uvaVar.f.a;
                        long j4 = uvaVar.m;
                        if (i == i2) {
                            j2 = dkc.b0(j2, o, j4, RoundingMode.DOWN);
                        } else {
                            j2 = dkc.b0(j2, o * i, j4 * i2, RoundingMode.DOWN);
                        }
                    } else {
                        j2 = (long) (uvaVar.b * j2);
                    }
                }
                mc3 mc3Var2 = this.w;
                j = mc3Var2.b + j2;
                mc3Var2.d = j2 - D;
            } else {
                mc3 mc3Var3 = this.w;
                j = mc3Var3.b + D + mc3Var3.d;
            }
            long j5 = ((osa) f27Var.c).l;
            long Z = dkc.Z(((v10) this.p.e).b, j5) + j;
            long j6 = this.c0;
            if (j5 > j6) {
                long Z2 = dkc.Z(((v10) this.p.e).b, j5 - j6);
                this.c0 = j5;
                this.d0 += Z2;
                Handler handler = this.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    this.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                this.e0.postDelayed(new ge2(this, (byte) 27), 100L);
            }
            return Z;
        }
        return Long.MIN_VALUE;
    }

    public final r10 i(or4 or4Var) {
        ?? obj = new Object();
        obj.a = or4Var;
        obj.b = t00.i;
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
        obj2.a = (or4) obj.a;
        obj2.b = (t00) obj.b;
        obj2.c = (AudioDeviceInfo) obj.c;
        obj2.d = obj.d;
        obj2.e = obj.e;
        obj2.f = obj.f;
        obj2.g = obj.g;
        return obj2;
    }

    public final int j(or4 or4Var) {
        boolean z;
        if (dkc.N(or4Var.Q) && or4Var.Q != 2) {
            nr4 a = or4Var.a();
            a.P = 2;
            or4Var = new or4(a);
            z = true;
        } else {
            z = false;
        }
        byte b = ((p50) this.r).b(i(or4Var)).d;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.m(long, int, java.nio.ByteBuffer):boolean");
    }

    public final boolean n() {
        if (p()) {
            if (Build.VERSION.SDK_INT < 29 || !this.t.c() || !this.Q) {
                long l = l();
                long a = this.t.a();
                n50 n50Var = this.t;
                n50Var.getClass();
                if (l > dkc.b0(a, n50Var.a.getSampleRate(), 1000000L, RoundingMode.UP)) {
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
        n50 n50Var;
        boolean z;
        xz0 xz0Var = this.k;
        boolean z2 = false;
        if (((Exception) xz0Var.c) != null) {
            ((p50) ((nc3) xz0Var.d).r).getClass();
            synchronized (n50.s) {
                if (n50.u > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z || SystemClock.elapsedRealtime() < xz0Var.b) {
                return false;
            }
        }
        try {
            n50Var = b((v10) this.p.e);
        } catch (w40 e) {
            v10 v10Var = (v10) this.p.e;
            int i = v10Var.f;
            boolean N = dkc.N(v10Var.a);
            ij2 ij2Var = this.p;
            if (N) {
                b = ((v10) ij2Var.e).b * ij2Var.b;
            } else {
                int i2 = ((or4) ij2Var.c).k;
                if (i2 != -1) {
                    b = i2 / 8;
                } else {
                    b = kte.b(((v10) ij2Var.e).a);
                    if (b == -2147483647) {
                        b = 1000000;
                    }
                }
            }
            v10 v10Var2 = (v10) this.p.e;
            int max = Math.max(b, AudioTrack.getMinBufferSize(v10Var2.b, v10Var2.c, v10Var2.a));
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
                u10 a = ((v10) this.p.e).a();
                a.f = i;
                v10 v10Var3 = new v10(a);
                try {
                    n50 b2 = b(v10Var3);
                    this.p = this.p.c(v10Var3);
                    n50Var = b2;
                } catch (w40 e2) {
                    e.addSuppressed(e2);
                }
            }
            if (((v10) this.p.e).e) {
                this.a0 = true;
            }
            throw e;
        }
        this.t = n50Var;
        lc3 lc3Var = new lc3(this, (v10) this.p.e);
        this.j = lc3Var;
        n50Var.i.a(lc3Var);
        if (this.t.c()) {
            ij2 ij2Var2 = this.p;
            if (((v10) ij2Var2.e).k) {
                n50 n50Var2 = this.t;
                or4 or4Var = (or4) ij2Var2.c;
                n50Var2.d(or4Var.R, or4Var.S);
            }
        }
        cn8 cn8Var = this.m;
        if (cn8Var != null) {
            this.t.f(cn8Var);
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
        x40 x40Var = this.n;
        if (x40Var != null) {
            Object obj = this.p.e;
            x40Var.R(new zj5((byte) 14));
            if (z2) {
                this.U = true;
                ij2 ij2Var3 = this.p;
                u10 a2 = ((v10) ij2Var3.e).a();
                a2.h = this.T;
                this.p = ij2Var3.c(new v10(a2));
                ij2 ij2Var4 = this.o;
                if (ij2Var4 != null) {
                    u10 a3 = ((v10) ij2Var4.e).a();
                    a3.h = this.T;
                    this.o = ij2Var4.c(new v10(a3));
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
            n50 n50Var = this.t;
            q50 q50Var = n50Var.e;
            q50Var.e();
            if (q50Var.u == -9223372036854775807L) {
                q50Var.h.a(0);
            }
            q50Var.w = q50Var.a();
            if (!n50Var.j || n50Var.c()) {
                n50Var.a.pause();
            }
        }
    }

    public final void r() {
        this.R = true;
        if (p()) {
            n50 n50Var = this.t;
            q50 q50Var = n50Var.e;
            if (q50Var.u != -9223372036854775807L) {
                q50Var.b.getClass();
                q50Var.u = dkc.T(SystemClock.elapsedRealtime());
            }
            q50Var.j = dkc.Z(q50Var.e, q50Var.a());
            q50Var.h.a(0);
            if (!n50Var.j || n50Var.c()) {
                n50Var.a.play();
            }
        }
    }

    public final void s() {
        if (!this.P) {
            this.P = true;
            if (this.t.c()) {
                this.Q = false;
            }
            n50 n50Var = this.t;
            if (!n50Var.j) {
                n50Var.j = true;
                q50 q50Var = n50Var.e;
                long b = n50Var.b();
                q50Var.w = q50Var.a();
                q50Var.b.getClass();
                q50Var.u = dkc.T(SystemClock.elapsedRealtime());
                q50Var.x = b;
                n50Var.a.stop();
                n50Var.o = 0;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc3.u(long):void");
    }

    public final void v() {
        ij2 ij2Var = this.p;
        if (ij2Var != null) {
            ij2 ij2Var2 = this.o;
            if (ij2Var2 != null) {
                this.p = ij2Var2;
                this.o = null;
                ij2Var = ij2Var2;
            }
            try {
                this.p = this.p.c(((p50) this.r).c(i((or4) ij2Var.d)));
            } catch (q10 e) {
                dma.k(new v40(e, (or4) this.p.c));
                return;
            }
        }
        f();
    }

    public final void w() {
        f();
        ws5 listIterator = this.g.listIterator(0);
        while (listIterator.hasNext()) {
            ((s30) listIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        n30 n30Var = this.q;
        if (n30Var != null) {
            ig9 ig9Var = n30Var.a;
            for (int i = 0; i < ig9Var.d; i++) {
                s30 s30Var = (s30) ig9Var.get(i);
                s30Var.c(q30.d);
                s30Var.reset();
            }
            n30Var.b.clear();
            n30Var.c = new ByteBuffer[0];
            o30 o30Var = o30.e;
            n30Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void x() {
        if (p()) {
            n50 n50Var = this.t;
            im8 im8Var = this.x;
            AudioTrack audioTrack = n50Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(dkc.h(im8Var.a, 0.1f, 8.0f)).setPitch(dkc.h(im8Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                vnd.g("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            q50 q50Var = n50Var.e;
            q50Var.i = audioTrack.getPlaybackParams().getSpeed();
            q50Var.h.a(0);
            q50Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new im8(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    public final void y(w10 w10Var) {
        if (w10Var.equals(this.r)) {
            return;
        }
        ((p50) this.r).d();
        this.r = w10Var;
        kc3 kc3Var = this.s;
        if (kc3Var != null) {
            p50 p50Var = (p50) w10Var;
            p50Var.f();
            sc6 sc6Var = p50Var.e;
            if (sc6Var == null) {
                sc6Var = new sc6(Thread.currentThread());
                p50Var.e = sc6Var;
            }
            sc6Var.a(kc3Var);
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
