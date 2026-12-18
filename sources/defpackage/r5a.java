package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.Components.s;
public final class r5a {
    public static a15 m0;
    public boolean A;
    public k5a B;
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
    public final i26 b;
    public volatile n5a b0;
    public final File c;
    public volatile k4a c0;
    public final kn4 d;
    public volatile File d0;
    public final o5a e;
    public vc4 e0;
    public final c26 f;
    public final c5a f0;
    public final zi7 g0;
    public boolean h0;
    public boolean i0;
    public final t40 j0;
    public int k0;
    public final o3a l;
    public int l0;
    public final u3a m;
    public final t3a n;
    public final r3a o;
    public final p5a p;
    public final int q;
    public final m5a r;
    public final boolean s;
    public final char t;
    public k5a u;
    public k5a v;
    public l5a w;
    public m5a x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q40((byte) 8));

    public r5a(i5a i5aVar) {
        Context context;
        t3a t3aVar;
        ?? obj = new Object();
        obj.a = 0;
        obj.c = (byte) 0;
        this.m = obj;
        this.k0 = 1;
        this.l0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new c5a(this, (byte) 1);
        this.g0 = new zi7(this, (byte) 22);
        pf9 pf9Var = new pf9(this, (byte) 6);
        this.j0 = new t40(this, (byte) 1);
        C();
        Context context2 = i5aVar.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        i26 i26Var = i5aVar.b;
        this.b = i26Var;
        File file = i5aVar.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.u = i5aVar.d;
        p5a p5aVar = i5aVar.e;
        this.p = p5aVar;
        int i = i5aVar.h;
        this.q = i;
        l5a l5aVar = i5aVar.f;
        m5a m5aVar = i5aVar.g;
        this.r = m5aVar;
        this.t = (char) 60000;
        boolean z = i5aVar.i;
        boolean z2 = i5aVar.j;
        this.s = z2;
        this.d = i5aVar.l;
        this.e = i5aVar.m;
        this.f = i5aVar.n;
        r3a r3aVar = new r3a();
        this.o = r3aVar;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) p5aVar.a);
        sb.append("x");
        xv2.w(sb, p5aVar.a, ", bitrate=", i, ", cameraMode=");
        sb.append(l5aVar);
        sb.append(", fps=");
        sb.append((int) m5aVar.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        r3aVar.b(sb.toString());
        o3a o3aVar = new o3a(context, i26Var, p5aVar, i, l5aVar, m5aVar, z, r3aVar, pf9Var);
        this.l = o3aVar;
        if (i5aVar.k) {
            t3aVar = new t3a();
        } else {
            t3aVar = null;
        }
        this.n = t3aVar;
        if (t3aVar != null) {
            o3aVar.p1 = obj;
            o3aVar.q1 = t3aVar;
        }
    }

    public static void C() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wzb.b("RoundVideoSession must be used from the main thread");
    }

    public static long h(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        vc4 vc4Var = this.e0;
        if (vc4Var == null) {
            return;
        }
        this.e0 = null;
        vc4Var.p0(this.j0);
        vc4Var.V(false);
        i26 i26Var = this.b;
        a15 a15Var = new a15(i26Var, vc4Var, (byte) 11);
        a15 a15Var2 = m0;
        if (a15Var2 != null) {
            a15Var2.run();
        }
        m0 = a15Var;
        i26Var.postDelayed(a15Var, 1500L);
    }

    public final void B(File file, k4a k4aVar, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        r3a r3aVar = this.o;
        StringBuilder o = wz8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(le9.A(i));
        r3aVar.b(o.toString());
        j();
        o(this.b0, i);
        e(z);
        j();
        le3 a = ckf.a(file, this.c0, j, j2, z, i(k4aVar));
        this.c0.g();
        t3a t3aVar = this.n;
        if (t3aVar != null) {
            t3aVar.b(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        r3a r3aVar2 = this.o;
        StringBuilder o2 = wz8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(h(nanoTime));
        r3aVar2.b(o2.toString());
        j();
        d(this.b0, this.c0.a, h, z);
    }

    public final void D(int i) {
        int i2 = this.k0;
        this.k0 = i;
        this.o.b("state: " + le9.B(i2) + " -> " + le9.B(i) + ", durationMs=" + n());
        u();
    }

    public final void E(float f) {
        C();
        if (this.k0 == 3 && !this.D) {
            this.l.V(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void F() {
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

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r5a.G():void");
    }

    public final void H(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        zi7 zi7Var = this.g0;
        handler.removeCallbacks(zi7Var);
        if (z) {
            handler.post(zi7Var);
        }
        this.d.getClass();
        u();
    }

    public final void a() {
        boolean z;
        boolean z2;
        boolean z3;
        k5a k5aVar = k5a.b;
        o3a o3aVar = this.l;
        k5a k5aVar2 = this.B;
        if (k5aVar2 == null || !o3aVar.n0 || o3aVar.m0) {
            k5aVar2 = this.v;
        }
        boolean z4 = true;
        if (this.z && this.l0 != 1) {
            z = true;
        } else {
            z = false;
        }
        this.o.b("flash applied: enabled=" + z + ", target=" + k5aVar2 + ", active=" + this.v + ", type=" + le9.z(this.l0));
        if (z && k5aVar2 == k5a.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C != z2) {
            this.C = z2;
            c26 c26Var = this.f;
            if (c26Var != null) {
                c26Var.a.setScreenFlashEnabled(z2);
            }
        }
        if (z && k5aVar2 == k5aVar && k5aVar2 == this.v) {
            z3 = true;
        } else {
            z3 = false;
        }
        Handler handler = o3aVar.n;
        if (o3aVar.V && handler != null) {
            handler.post(new d3a(o3aVar, z3, (byte) 1));
        }
        if (!z || k5aVar2 != k5aVar || k5aVar2 == this.v) {
            z4 = false;
        }
        Handler handler2 = o3aVar.n;
        if (o3aVar.V && handler2 != null) {
            handler2.post(new d3a(o3aVar, z4, (byte) 0));
        }
    }

    public final boolean b() {
        C();
        int i = this.k0;
        if (i != 10 && i != 8) {
            this.o.b("cancel requested: state=".concat(le9.B(this.k0)));
            c(3, true);
            g();
            A();
            D(10);
            if (!this.J && !this.l.Z()) {
                l();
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
            n5a n5aVar = this.b0;
            if (n5aVar != null && n5aVar.e && !z) {
                return false;
            }
            this.M = true;
            if (n5aVar != null && !n5aVar.d) {
                n5aVar.d = true;
                r3a r3aVar = this.o;
                r3aVar.b("output generation invalidated: id=" + n5aVar.a + ", reason=" + le9.A(i) + ", availableSize=" + n5aVar.c);
                this.k.execute(new b5a(this, n5aVar, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(n5a n5aVar, File file, long j, boolean z) {
        TL_videomessage.TL_videoMessageDisplayMetadata a;
        int i = this.c0.i();
        t3a t3aVar = this.n;
        if (t3aVar == null) {
            a = null;
        } else {
            a = t3aVar.a(i);
        }
        this.k.execute(new f5a(this, n5aVar, file, j, z, i, a));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            j();
            File f = f("round_video_");
            long j = this.U;
            this.U = 1 + j;
            n5a n5aVar = new n5a(j, f);
            this.b0 = n5aVar;
            this.c0 = new k4a(f, this.p.a, z, this.s, this.o, new kk8(this, n5aVar, (byte) 28));
            t3a t3aVar = this.n;
            if (t3aVar != null) {
                t3aVar.f();
                this.c0.g = this.n;
            }
            r3a r3aVar = this.o;
            r3aVar.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + f.getName());
            this.k.execute(new es9(this, n5aVar, f, (byte) 9));
        }
    }

    public final File f(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                wg.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            wg.e(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void g() {
        this.z = false;
        o3a o3aVar = this.l;
        o3aVar.V(0.0f);
        this.A = false;
        Handler handler = o3aVar.n;
        if (o3aVar.V && handler != null) {
            handler.post(new d3a(o3aVar, false, (byte) 1));
        }
        Handler handler2 = o3aVar.n;
        if (o3aVar.V && handler2 != null) {
            handler2.post(new d3a(o3aVar, false, (byte) 0));
        }
        if (this.C) {
            this.C = false;
            c26 c26Var = this.f;
            if (c26Var != null) {
                c26Var.a.setScreenFlashEnabled(false);
            }
        }
    }

    public final y4a i(k4a k4aVar) {
        byte b;
        synchronized (k4aVar) {
            b = k4aVar.u;
        }
        int i = k4aVar.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new y4a(i, i2, b);
    }

    public final void j() {
        if (!this.M) {
            return;
        }
        nn6.o("Round-video operation was cancelled");
    }

    public final void k(Exception exc) {
        int i = this.k0;
        if (i != 9 && i != 10) {
            this.o.a("fatal error in state=".concat(le9.B(this.k0)), exc);
            if (c(4, false)) {
                g();
                z();
                this.i.removeCallbacks(this.f0);
                n5a n5aVar = this.b0;
                if (n5aVar != null) {
                    this.k.execute(new b5a(this, n5aVar, exc));
                }
                D(9);
                s("error");
                s sVar = (s) this.d.a;
                sVar.P();
                pj4.g(exc, true);
                o2c o2cVar = sVar.c0;
                if (o2cVar != null) {
                    o2cVar.d(true);
                }
                sVar.c0 = null;
                if (sVar.g0) {
                    sVar.g0 = false;
                    sVar.V = null;
                } else {
                    MediaController.x().W(false);
                    if (sVar.k0) {
                        sVar.E(6);
                    } else {
                        v18.f(sVar.n).k(v18.o2, Integer.valueOf(sVar.r));
                    }
                    sVar.N(false);
                }
                if (!this.J && !this.l.Z()) {
                    l();
                    return;
                }
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void l() {
        if (this.K) {
            return;
        }
        this.K = true;
        s("cancelled");
        this.j.execute(new c5a(this, (byte) 0));
        this.l.M();
        F();
    }

    public final ArrayList m(long j) {
        Bitmap copy;
        C();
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

    public final long n() {
        C();
        if (this.k0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void o(n5a n5aVar, int i) {
        synchronized (this.g) {
            if (!n5aVar.d && !n5aVar.e) {
                n5aVar.d = true;
                r3a r3aVar = this.o;
                r3aVar.b("output generation invalidated: id=" + n5aVar.a + ", reason=" + le9.A(i) + ", availableSize=" + n5aVar.c);
                this.k.execute(new b5a(this, n5aVar, i, (byte) 1));
            }
        }
    }

    public final boolean p() {
        g4a g4aVar = this.l.v;
        if (g4aVar != null) {
            if ((((g4aVar.z0 != 0 && g4aVar.N0) || g4aVar.d0 != 0) && g4aVar.Z1 >= 2) || SystemClock.elapsedRealtimeNanos() < g4aVar.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean q() {
        int i = this.k0;
        if (i != 7 && i != 8 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    public final boolean r() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        if (j <= this.t && this.S <= 0 && this.T + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void s(String str) {
        long j;
        if (this.a0) {
            return;
        }
        this.a0 = true;
        n5a n5aVar = this.b0;
        r3a r3aVar = this.o;
        StringBuilder p = wz8.p("session summary: terminal=", str, ", state=");
        p.append(le9.B(this.k0));
        p.append(", durationMs=");
        p.append(n());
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
        if (n5aVar == null) {
            j = 0;
        } else {
            j = n5aVar.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (n5aVar != null) {
            j2 = n5aVar.c;
        }
        p.append(j2);
        r3aVar.b(p.toString());
    }

    public final void t() {
        k5a k5aVar = this.u;
        k5a k5aVar2 = this.v;
        int i = this.l0;
        float f = this.y;
        j5a j5aVar = new j5a(k5aVar, k5aVar2, i, f);
        s sVar = (s) this.d.a;
        sVar.b0 = j5aVar;
        sVar.Z1.setMaxRatio(Math.min(10.0f, f));
        if (k5aVar2 != null) {
            d3e.g.b(k5aVar2);
        }
        sVar.X();
    }

    public final void u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r5a.u():void");
    }

    public final void v() {
        vc4 vc4Var;
        C();
        if (this.k0 == 5 && (vc4Var = this.e0) != null) {
            vc4Var.V(false);
            H(false);
            this.e0.k();
            this.d.getClass();
        }
    }

    public final void w() {
        C();
        if (this.k0 != 3) {
            return;
        }
        this.N = n();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        g();
        this.i.removeCallbacks(this.f0);
        D(4);
        boolean Z = this.l.Z();
        this.J = Z;
        if (!Z) {
            k(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final void x() {
        vc4 vc4Var;
        C();
        if (this.k0 == 5 && (vc4Var = this.e0) != null) {
            long k = vc4Var.k();
            long j = this.S;
            if (k < j || k >= this.T) {
                this.e0.l1(j);
            }
            this.e0.V(true);
            H(true);
        }
    }

    public final void y() {
        C();
        int i = this.k0;
        if (i == 10) {
            if (!this.K) {
                l();
            }
        } else if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            g();
            z();
        } else if (i != 8) {
            b();
        } else {
            g();
            z();
            this.l.M();
            this.K = true;
            D(10);
            s("released");
            F();
        }
    }

    public final void z() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        vc4 vc4Var = this.e0;
        if (vc4Var == null) {
            return;
        }
        vc4Var.p0(this.j0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }
}
