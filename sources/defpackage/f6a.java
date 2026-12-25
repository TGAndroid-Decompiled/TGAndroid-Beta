package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.Components.s;
public final class f6a {
    public static d25 n0;
    public boolean A;
    public y5a B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public long N;
    public long O;
    public final ArrayList P;
    public final ArrayList Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final l36 b;
    public volatile b6a b0;
    public final File c;
    public volatile y4a c0;
    public final mo4 d;
    public volatile File d0;
    public final c6a e;
    public yd4 e0;
    public final f36 f;
    public final q5a f0;
    public final vj7 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final t50 k0;
    public final c4a l;
    public int l0;
    public final i4a m;
    public int m0;
    public final h4a n;
    public final f4a o;
    public final d6a p;
    public final int q;
    public final a6a r;
    public final boolean s;
    public final char t;
    public y5a u;
    public y5a v;
    public z5a w;
    public a6a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q50((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q50((byte) 8));

    public f6a(w5a w5aVar) {
        Context context;
        h4a h4aVar;
        ?? obj = new Object();
        obj.a = 0;
        obj.c = (byte) 0;
        this.m = obj;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new q5a(this, (byte) 1);
        this.g0 = new vj7(this, (byte) 22);
        ap8 ap8Var = new ap8(this, (byte) 14);
        this.k0 = new t50(this, (byte) 1);
        E();
        Context context2 = w5aVar.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        l36 l36Var = w5aVar.b;
        this.b = l36Var;
        File file = w5aVar.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.u = w5aVar.d;
        d6a d6aVar = w5aVar.e;
        this.p = d6aVar;
        int i = w5aVar.h;
        this.q = i;
        z5a z5aVar = w5aVar.f;
        a6a a6aVar = w5aVar.g;
        this.r = a6aVar;
        this.t = (char) 60000;
        boolean z = w5aVar.i;
        boolean z2 = w5aVar.j;
        this.s = z2;
        this.d = w5aVar.l;
        this.e = w5aVar.m;
        this.f = w5aVar.n;
        f4a f4aVar = new f4a();
        this.o = f4aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) d6aVar.a);
        sb.append("x");
        yw2.w(sb, d6aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(z5aVar);
        sb.append(", fps=");
        sb.append((int) a6aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        f4aVar.b(sb.toString());
        c4a c4aVar = new c4a(context, l36Var, d6aVar, i, z5aVar, a6aVar, z, f4aVar, ap8Var);
        this.l = c4aVar;
        if (w5aVar.k) {
            h4aVar = new h4a();
        } else {
            h4aVar = null;
        }
        this.n = h4aVar;
        if (h4aVar != null) {
            c4aVar.q1 = obj;
            c4aVar.r1 = h4aVar;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qac.g("RoundVideoSession must be used from the main thread");
    }

    public static long i(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        E();
        int i = this.l0;
        if (i == 10) {
            if (!this.K) {
                m();
            }
        } else if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            h();
            B();
        } else if (i != 8) {
            b();
        } else {
            h();
            B();
            this.l.O();
            this.K = true;
            F(10);
            t("released");
            H();
        }
    }

    public final void B() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        yd4 yd4Var = this.e0;
        if (yd4Var == null) {
            return;
        }
        yd4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        yd4 yd4Var = this.e0;
        if (yd4Var == null) {
            return;
        }
        this.e0 = null;
        yd4Var.p0(this.k0);
        yd4Var.V(false);
        l36 l36Var = this.b;
        d25 d25Var = new d25(l36Var, yd4Var, (byte) 11);
        d25 d25Var2 = n0;
        if (d25Var2 != null) {
            d25Var2.run();
        }
        n0 = d25Var;
        l36Var.postDelayed(d25Var, 1500L);
    }

    public final void D(File file, y4a y4aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        f4a f4aVar = this.o;
        StringBuilder o = k09.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(hd9.A(i));
        f4aVar.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        nf3 a = hlf.a(file, this.c0, j, j2, z, j(y4aVar));
        this.c0.g();
        h4a h4aVar = this.n;
        if (h4aVar != null) {
            h4aVar.b(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        f4a f4aVar2 = this.o;
        StringBuilder o2 = k09.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        f4aVar2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + hd9.B(i2) + " -> " + hd9.B(i) + ", durationMs=" + o());
        v();
    }

    public final void G(float f) {
        E();
        if (this.l0 == 3 && !this.D) {
            this.l.X(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void H() {
        this.i.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
        arrayList.clear();
        this.Q.clear();
        this.R = 0L;
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void I() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f6a.I():void");
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        vj7 vj7Var = this.g0;
        handler.removeCallbacks(vj7Var);
        if (z) {
            handler.post(vj7Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        y5a y5aVar;
        boolean z;
        boolean z2;
        boolean z3;
        y5a y5aVar2 = y5a.b;
        c4a c4aVar = this.l;
        if (this.B != null && c4aVar.n0 && !c4aVar.m0) {
            y5aVar = this.B;
        } else {
            y5aVar = this.v;
        }
        boolean z4 = true;
        if (this.z && this.m0 != 1) {
            z = true;
        } else {
            z = false;
        }
        this.o.b("flash applied: enabled=" + z + ", target=" + y5aVar + ", active=" + this.v + ", type=" + hd9.z(this.m0));
        if (z && y5aVar == y5a.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C != z2) {
            this.C = z2;
            f36 f36Var = this.f;
            if (f36Var != null) {
                f36Var.a.setScreenFlashEnabled(z2);
            }
        }
        if (z && y5aVar == y5aVar2 && y5aVar == this.v) {
            z3 = true;
        } else {
            z3 = false;
        }
        Handler handler = c4aVar.n;
        if (c4aVar.V && handler != null) {
            handler.post(new r3a(c4aVar, z3, (byte) 1));
        }
        if (!z || y5aVar != y5aVar2 || y5aVar == this.v) {
            z4 = false;
        }
        Handler handler2 = c4aVar.n;
        if (c4aVar.V && handler2 != null) {
            handler2.post(new r3a(c4aVar, z4, (byte) 0));
        }
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i != 10 && i != 8) {
            this.o.b("cancel requested: state=".concat(hd9.B(this.l0)));
            c(3, true);
            h();
            C();
            F(10);
            if (!this.J && !this.l.b0()) {
                m();
                return true;
            }
            this.J = true;
            this.H = true;
            return true;
        }
        return false;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            b6a b6aVar = this.b0;
            if (b6aVar != null && b6aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (b6aVar != null && !b6aVar.d) {
                b6aVar.d = true;
                f4a f4aVar = this.o;
                f4aVar.b("output generation invalidated: id=" + b6aVar.a + ", reason=" + hd9.A(i) + ", availableSize=" + b6aVar.c);
                this.k.execute(new p5a(this, b6aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(b6a b6aVar, File file, long j, boolean z) {
        TL_videomessage.TL_videoMessageDisplayMetadata a;
        int j2 = this.c0.j();
        int i = this.c0.i();
        h4a h4aVar = this.n;
        if (h4aVar == null) {
            a = null;
        } else {
            a = h4aVar.a(j2, i);
        }
        this.k.execute(new s5a(this, b6aVar, file, j, z, j2, i, a));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            b6a b6aVar = new b6a(j, g);
            this.b0 = b6aVar;
            this.c0 = new y4a(g, this.p.a, z, this.s, this.o, new nk8(this, b6aVar, (byte) 29));
            h4a h4aVar = this.n;
            if (h4aVar != null) {
                h4aVar.f();
                this.c0.g = this.n;
            }
            f4a f4aVar = this.o;
            f4aVar.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new ig9(this, b6aVar, g, (byte) 13));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            f4a f4aVar = this.o;
            f4aVar.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new ig9(this, this.c0, g, (byte) 14));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                a00.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            a00.e(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void h() {
        this.z = false;
        c4a c4aVar = this.l;
        c4aVar.X(0.0f);
        this.A = false;
        Handler handler = c4aVar.n;
        if (c4aVar.V && handler != null) {
            handler.post(new r3a(c4aVar, false, (byte) 1));
        }
        Handler handler2 = c4aVar.n;
        if (c4aVar.V && handler2 != null) {
            handler2.post(new r3a(c4aVar, false, (byte) 0));
        }
        if (this.C) {
            this.C = false;
            f36 f36Var = this.f;
            if (f36Var != null) {
                f36Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final m5a j(y4a y4aVar) {
        byte b;
        synchronized (y4aVar) {
            b = y4aVar.u;
        }
        int j = y4aVar.j();
        int i = y4aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new m5a(j, i, i2, b);
    }

    public final void k() {
        if (!this.M) {
            return;
        }
        fv3.e("Round-video operation was cancelled");
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i != 9 && i != 10) {
            this.o.a("fatal error in state=".concat(hd9.B(this.l0)), exc);
            if (c(4, false)) {
                h();
                B();
                this.i.removeCallbacks(this.f0);
                b6a b6aVar = this.b0;
                if (b6aVar != null) {
                    this.k.execute(new p5a(this, b6aVar, exc));
                }
                F(9);
                t("error");
                s sVar = (s) this.d.b;
                sVar.S();
                rk4.g(exc, true);
                j3c j3cVar = sVar.c0;
                if (j3cVar != null) {
                    j3cVar.d(true);
                }
                sVar.c0 = null;
                if (sVar.g0) {
                    sVar.g0 = false;
                    sVar.V = null;
                } else {
                    MediaController.x().W(false);
                    if (sVar.k0) {
                        sVar.H(6);
                    } else {
                        v28.f(sVar.n).k(v28.o2, Integer.valueOf(sVar.r));
                    }
                    sVar.Q(false);
                }
                if (!this.J && !this.l.b0()) {
                    m();
                    return;
                }
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void m() {
        if (this.K) {
            return;
        }
        this.K = true;
        t("cancelled");
        this.j.execute(new q5a(this, (byte) 0));
        this.l.O();
        H();
    }

    public final ArrayList n(long j) {
        Bitmap copy;
        E();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        if (size != 0 && j > 0) {
            Bitmap[] bitmapArr = new Bitmap[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                long j2 = ((1000 * j) * i2) / size;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.Q;
                    if (Math.abs(((Long) arrayList3.get(i3)).longValue() - j2) > Math.abs(((Long) arrayList3.get(i)).longValue() - j2)) {
                        break;
                    }
                    i = i3;
                }
                if (bitmapArr[i] == null) {
                    Bitmap bitmap = (Bitmap) arrayList2.get(i);
                    if (bitmap.isRecycled()) {
                        copy = null;
                    } else {
                        copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    }
                    bitmapArr[i] = copy;
                    if (copy == null) {
                        for (int i4 = 0; i4 < size; i4++) {
                            Bitmap bitmap2 = bitmapArr[i4];
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        arrayList.clear();
                        return arrayList;
                    }
                    copy.setHasAlpha(false);
                }
                arrayList.add(bitmapArr[i]);
            }
        }
        return arrayList;
    }

    public final long o() {
        E();
        if (this.l0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void p(b6a b6aVar, int i) {
        synchronized (this.g) {
            if (!b6aVar.d && !b6aVar.e) {
                b6aVar.d = true;
                f4a f4aVar = this.o;
                f4aVar.b("output generation invalidated: id=" + b6aVar.a + ", reason=" + hd9.A(i) + ", availableSize=" + b6aVar.c);
                this.k.execute(new p5a(this, b6aVar, i, (byte) 1));
            }
        }
    }

    public final boolean q() {
        u4a u4aVar = this.l.v;
        if (u4aVar != null) {
            if ((((u4aVar.z0 != 0 && u4aVar.N0) || u4aVar.d0 != 0) && u4aVar.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < u4aVar.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        int i = this.l0;
        if (i != 7 && i != 8 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        if (j <= this.t && this.S <= 0 && this.T + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void t(String str) {
        long j;
        if (this.a0) {
            return;
        }
        this.a0 = true;
        b6a b6aVar = this.b0;
        f4a f4aVar = this.o;
        StringBuilder p = k09.p("session summary: terminal=", str, ", state=");
        p.append(hd9.B(this.l0));
        p.append(", durationMs=");
        p.append(o());
        p.append(", pauses=");
        p.append(this.X);
        p.append(", resumes=");
        p.append(this.Y);
        p.append(", cameraSwitches=");
        p.append(this.Z);
        p.append(", facing=");
        p.append(this.v);
        p.append(", cameraMode=");
        p.append(this.w);
        p.append(", generation=");
        long j2 = 0;
        if (b6aVar == null) {
            j = 0;
        } else {
            j = b6aVar.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (b6aVar != null) {
            j2 = b6aVar.c;
        }
        p.append(j2);
        f4aVar.b(p.toString());
    }

    public final void u() {
        y5a y5aVar = this.u;
        y5a y5aVar2 = this.v;
        int i = this.m0;
        float f = this.y;
        x5a x5aVar = new x5a(y5aVar, y5aVar2, i, f);
        s sVar = (s) this.d.b;
        sVar.b0 = x5aVar;
        sVar.c2.setMaxRatio(Math.min(10.0f, f));
        if (y5aVar2 != null) {
            n4e.g.b(y5aVar2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f6a.v():void");
    }

    public final void w() {
        yd4 yd4Var;
        E();
        if (this.l0 == 5 && (yd4Var = this.e0) != null) {
            yd4Var.V(false);
            J(false);
            this.e0.k();
            this.d.getClass();
        }
    }

    public final void x() {
        E();
        if (this.l0 != 3) {
            return;
        }
        this.N = o();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        h();
        this.i.removeCallbacks(this.f0);
        F(4);
        boolean b0 = this.l.b0();
        this.J = b0;
        if (!b0) {
            l(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final boolean y() {
        E();
        int i = this.l0;
        if (i != 2 && i != 6) {
            return false;
        }
        this.o.b("pause requested while starting: state=".concat(hd9.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        yd4 yd4Var;
        E();
        if (this.l0 == 5 && (yd4Var = this.e0) != null) {
            long k = yd4Var.k();
            long j = this.S;
            if (k < j || k >= this.T) {
                this.e0.l1(j);
            }
            this.e0.V(true);
            J(true);
        }
    }
}
