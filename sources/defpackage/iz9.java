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
import org.telegram.ui.Components.s;
public final class iz9 {
    public static ay4 n0;
    public boolean A;
    public cz9 B;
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
    public final sx5 b;
    public volatile fz9 b0;
    public final File c;
    public volatile cy9 c0;
    public final nk4 d;
    public volatile File d0;
    public final cie e;
    public fa4 e0;
    public final mx5 f;
    public final uy9 f0;
    public final hw6 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final c50 k0;
    public final ix9 l;
    public int l0;
    public final nx9 m;
    public int m0;
    public final n40 n;
    public final lx9 o;
    public final gz9 p;
    public final int q;
    public final ez9 r;
    public final boolean s;
    public final char t;
    public cz9 u;
    public cz9 v;
    public dz9 w;
    public ez9 x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new z40((byte) 8));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new z40((byte) 9));

    public iz9(az9 az9Var) {
        Context context;
        n40 n40Var;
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
        this.f0 = new uy9(this, (byte) 1);
        this.g0 = new hw6(this, (byte) 26);
        v87 v87Var = new v87(this, (byte) 20);
        this.k0 = new c50(this, (byte) 1);
        E();
        Context context2 = az9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        sx5 sx5Var = az9Var.b;
        this.b = sx5Var;
        File file = az9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.u = az9Var.d;
        gz9 gz9Var = az9Var.e;
        this.p = gz9Var;
        int i = az9Var.h;
        this.q = i;
        dz9 dz9Var = az9Var.f;
        ez9 ez9Var = az9Var.g;
        this.r = ez9Var;
        this.t = (char) 60000;
        boolean z = az9Var.i;
        boolean z2 = az9Var.j;
        this.s = z2;
        this.d = az9Var.l;
        this.e = az9Var.m;
        this.f = az9Var.n;
        lx9 lx9Var = new lx9();
        this.o = lx9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) gz9Var.a);
        sb.append("x");
        eu2.w(sb, gz9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(dz9Var);
        sb.append(", fps=");
        sb.append((int) ez9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        lx9Var.b(sb.toString());
        ix9 ix9Var = new ix9(context, sx5Var, gz9Var, i, dz9Var, ez9Var, z, lx9Var, v87Var);
        this.l = ix9Var;
        if (az9Var.k) {
            n40Var = new n40((byte) 3);
        } else {
            n40Var = null;
        }
        this.n = n40Var;
        if (n40Var != null) {
            ix9Var.q1 = obj;
            ix9Var.r1 = n40Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        rfe.b("RoundVideoSession must be used from the main thread");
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
        fa4 fa4Var = this.e0;
        if (fa4Var == null) {
            return;
        }
        fa4Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        fa4 fa4Var = this.e0;
        if (fa4Var == null) {
            return;
        }
        this.e0 = null;
        fa4Var.p0(this.k0);
        fa4Var.V(false);
        sx5 sx5Var = this.b;
        ay4 ay4Var = new ay4(sx5Var, fa4Var, (byte) 11);
        ay4 ay4Var2 = n0;
        if (ay4Var2 != null) {
            ay4Var2.run();
        }
        n0 = ay4Var;
        sx5Var.postDelayed(ay4Var, 1500L);
    }

    public final void D(File file, cy9 cy9Var, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        lx9 lx9Var = this.o;
        StringBuilder o = nu8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(y69.A(i));
        lx9Var.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        lc3 a = g0i.a(file, this.c0, j, j2, z, j(cy9Var));
        this.c0.g();
        n40 n40Var = this.n;
        if (n40Var != null) {
            n40Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        lx9 lx9Var2 = this.o;
        StringBuilder o2 = nu8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        lx9Var2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + y69.B(i2) + " -> " + y69.B(i) + ", durationMs=" + o());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz9.I():void");
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        hw6 hw6Var = this.g0;
        handler.removeCallbacks(hw6Var);
        if (z) {
            handler.post(hw6Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        cz9 cz9Var;
        boolean z;
        boolean z2;
        boolean z3;
        cz9 cz9Var2 = cz9.b;
        ix9 ix9Var = this.l;
        if (this.B != null && ix9Var.n0 && !ix9Var.m0) {
            cz9Var = this.B;
        } else {
            cz9Var = this.v;
        }
        boolean z4 = true;
        if (this.z && this.m0 != 1) {
            z = true;
        } else {
            z = false;
        }
        this.o.b("flash applied: enabled=" + z + ", target=" + cz9Var + ", active=" + this.v + ", type=" + y69.z(this.m0));
        if (z && cz9Var == cz9.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C != z2) {
            this.C = z2;
            mx5 mx5Var = this.f;
            if (mx5Var != null) {
                s.b(mx5Var.a, z2);
            }
        }
        if (z && cz9Var == cz9Var2 && cz9Var == this.v) {
            z3 = true;
        } else {
            z3 = false;
        }
        Handler handler = ix9Var.n;
        if (ix9Var.V && handler != null) {
            handler.post(new xw9(ix9Var, z3, (byte) 1));
        }
        if (!z || cz9Var != cz9Var2 || cz9Var == this.v) {
            z4 = false;
        }
        Handler handler2 = ix9Var.n;
        if (ix9Var.V && handler2 != null) {
            handler2.post(new xw9(ix9Var, z4, (byte) 0));
        }
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i != 10 && i != 8) {
            this.o.b("cancel requested: state=".concat(y69.B(this.l0)));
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
            fz9 fz9Var = this.b0;
            if (fz9Var != null && fz9Var.e && !z) {
                return false;
            }
            this.M = true;
            if (fz9Var != null && !fz9Var.d) {
                fz9Var.d = true;
                lx9 lx9Var = this.o;
                lx9Var.b("output generation invalidated: id=" + fz9Var.a + ", reason=" + y69.A(i) + ", availableSize=" + fz9Var.c);
                this.k.execute(new ty9(this, fz9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(fz9 fz9Var, File file, long j, boolean z) {
        b4d b;
        int j2 = this.c0.j();
        int i = this.c0.i();
        n40 n40Var = this.n;
        if (n40Var == null) {
            b = null;
        } else {
            b = n40Var.b(j2, i);
        }
        this.k.execute(new wy9(this, fz9Var, file, j, z, j2, i, b));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            fz9 fz9Var = new fz9(j, g);
            this.b0 = fz9Var;
            this.c0 = new cy9(g, this.p.a, z, this.s, this.o, new hv9(this, fz9Var, (byte) 1));
            n40 n40Var = this.n;
            if (n40Var != null) {
                n40Var.i();
                this.c0.g = this.n;
            }
            lx9 lx9Var = this.o;
            lx9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new e49(this, fz9Var, g, (byte) 15));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            lx9 lx9Var = this.o;
            lx9Var.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new e49(this, this.c0, g, (byte) 16));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                jz.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            jz.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void h() {
        this.z = false;
        ix9 ix9Var = this.l;
        ix9Var.X(0.0f);
        this.A = false;
        Handler handler = ix9Var.n;
        if (ix9Var.V && handler != null) {
            handler.post(new xw9(ix9Var, false, (byte) 1));
        }
        Handler handler2 = ix9Var.n;
        if (ix9Var.V && handler2 != null) {
            handler2.post(new xw9(ix9Var, false, (byte) 0));
        }
        if (this.C) {
            this.C = false;
            mx5 mx5Var = this.f;
            if (mx5Var != null) {
                s.b(mx5Var.a, false);
            }
        }
    }

    public final qy9 j(cy9 cy9Var) {
        byte b;
        synchronized (cy9Var) {
            b = cy9Var.u;
        }
        int j = cy9Var.j();
        int i = cy9Var.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new qy9(j, i, i2, b);
    }

    public final void k() {
        if (!this.M) {
            return;
        }
        ej6.n("Round-video operation was cancelled");
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i != 9 && i != 10) {
            this.o.a("fatal error in state=".concat(y69.B(this.l0)), exc);
            if (c(4, false)) {
                h();
                B();
                this.i.removeCallbacks(this.f0);
                fz9 fz9Var = this.b0;
                if (fz9Var != null) {
                    this.k.execute(new ty9(this, fz9Var, exc));
                }
                F(9);
                t("error");
                s sVar = (s) this.d.a;
                sVar.S();
                ug4.g(exc, true);
                cie cieVar = sVar.d0;
                if (cieVar != null) {
                    cieVar.d(true);
                }
                sVar.d0 = null;
                if (sVar.h0) {
                    sVar.h0 = false;
                    sVar.W = null;
                } else {
                    MediaController.x().W(false);
                    if (sVar.l0) {
                        sVar.H(6);
                    } else {
                        ex7.f(sVar.n).k(ex7.o2, Integer.valueOf(sVar.r));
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
        this.j.execute(new uy9(this, (byte) 0));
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

    public final void p(fz9 fz9Var, int i) {
        synchronized (this.g) {
            if (!fz9Var.d && !fz9Var.e) {
                fz9Var.d = true;
                lx9 lx9Var = this.o;
                lx9Var.b("output generation invalidated: id=" + fz9Var.a + ", reason=" + y69.A(i) + ", availableSize=" + fz9Var.c);
                this.k.execute(new ty9(this, fz9Var, i, (byte) 1));
            }
        }
    }

    public final boolean q() {
        yx9 yx9Var = this.l.v;
        if (yx9Var != null) {
            if ((((yx9Var.z0 != 0 && yx9Var.N0) || yx9Var.d0 != 0) && yx9Var.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < yx9Var.b0) {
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
        fz9 fz9Var = this.b0;
        lx9 lx9Var = this.o;
        StringBuilder p = nu8.p("session summary: terminal=", str, ", state=");
        p.append(y69.B(this.l0));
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
        if (fz9Var == null) {
            j = 0;
        } else {
            j = fz9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (fz9Var != null) {
            j2 = fz9Var.c;
        }
        p.append(j2);
        lx9Var.b(p.toString());
    }

    public final void u() {
        cz9 cz9Var = this.u;
        cz9 cz9Var2 = this.v;
        int i = this.m0;
        float f = this.y;
        bz9 bz9Var = new bz9(cz9Var, cz9Var2, i, f);
        s sVar = (s) this.d.a;
        sVar.c0 = bz9Var;
        sVar.d2.setMaxRatio(Math.min(10.0f, f));
        if (cz9Var2 != null) {
            djg.g.b(cz9Var2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz9.v():void");
    }

    public final void w() {
        fa4 fa4Var;
        E();
        if (this.l0 == 5 && (fa4Var = this.e0) != null) {
            fa4Var.V(false);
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
        this.o.b("pause requested while starting: state=".concat(y69.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        fa4 fa4Var;
        E();
        if (this.l0 == 5 && (fa4Var = this.e0) != null) {
            long k = fa4Var.k();
            long j = this.S;
            if (k < j || k >= this.T) {
                this.e0.l1(j);
            }
            this.e0.V(true);
            J(true);
        }
    }
}
