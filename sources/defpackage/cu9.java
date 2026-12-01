package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class cu9 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public volatile boolean I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long O;
    public long P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public volatile yt9 U;
    public volatile ws9 V;
    public volatile File W;
    public z74 X;
    public final Context a;
    public final l30 a0;
    public final vt5 b;
    public final File c;
    public final uh4 d;
    public final zt9 e;
    public final u25 f;
    public final is9 l;
    public final ms9 m;
    public final au9 n;
    public final int o;
    public final xt9 p;
    public final boolean q;
    public final char r;
    public vt9 s;
    public vt9 t;
    public wt9 u;
    public xt9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new h30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new h30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final nt9 Y = new nt9(this, (byte) 1);
    public final g87 Z = new g87(this, (byte) 23);

    public cu9(tt9 tt9Var) {
        Context context;
        wm8 wm8Var = new wm8(this, (byte) 11);
        this.a0 = new l30(this, (byte) 1);
        v();
        Context context2 = tt9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        vt5 vt5Var = tt9Var.b;
        this.b = vt5Var;
        File file = tt9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = tt9Var.d;
        au9 au9Var = tt9Var.e;
        this.n = au9Var;
        int i = tt9Var.h;
        this.o = i;
        wt9 wt9Var = tt9Var.f;
        xt9 xt9Var = tt9Var.g;
        this.p = xt9Var;
        this.r = (char) 60000;
        boolean z = tt9Var.i;
        boolean z2 = tt9Var.j;
        this.q = z2;
        this.d = tt9Var.k;
        this.e = tt9Var.l;
        this.f = tt9Var.m;
        ms9 ms9Var = new ms9();
        this.m = ms9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) au9Var.a);
        sb.append("x");
        et2.v(sb, au9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(wt9Var);
        sb.append(", fps=");
        sb.append((int) xt9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        ms9Var.b(sb.toString());
        this.l = new is9(context, vt5Var, au9Var, i, wt9Var, xt9Var, z, ms9Var, wm8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qmb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(mm9.A(this.b0)));
            b(3, true);
            e();
            t();
            x(10);
            if (!this.F && !this.l.W()) {
                i();
                return true;
            }
            this.F = true;
            this.D = true;
            return true;
        }
        return false;
    }

    public final boolean b(int i, boolean z) {
        synchronized (this.g) {
            yt9 yt9Var = this.U;
            if (yt9Var != null && yt9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (yt9Var != null && !yt9Var.d) {
                yt9Var.d = true;
                ms9 ms9Var = this.m;
                ms9Var.b("output generation invalidated: id=" + yt9Var.a + ", reason=" + mm9.z(i) + ", availableSize=" + yt9Var.c);
                this.k.execute(new mt9(this, yt9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void c(boolean z) {
        synchronized (this.g) {
            g();
            File d = d("round_video_");
            long j = this.N;
            this.N = 1 + j;
            yt9 yt9Var = new yt9(j, d);
            this.U = yt9Var;
            this.V = new ws9(d, this.n.a, z, this.q, this.m, new vc8(this, yt9Var, (byte) 26));
            ms9 ms9Var = this.m;
            ms9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new os9(this, yt9Var, d, (byte) 1));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                ag.g(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            ag.g(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        is9 is9Var = this.l;
        is9Var.T(0.0f);
        is9Var.S(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        et3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(mm9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                yt9 yt9Var = this.U;
                if (yt9Var != null) {
                    this.k.execute(new mt9(this, yt9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                ae4.g(exc, true);
                kpb kpbVar = rVar.U;
                if (kpbVar != null) {
                    kpbVar.d(true);
                }
                rVar.U = null;
                if (rVar.b0) {
                    rVar.b0 = false;
                    rVar.Q = null;
                } else {
                    MediaController.z().b0(false);
                    if (rVar.i0) {
                        rVar.s(6);
                    } else {
                        nr7.f(rVar.h).k(nr7.m2, Integer.valueOf(rVar.n));
                    }
                    rVar.w(false);
                }
                if (!this.F && !this.l.W()) {
                    i();
                    return;
                }
                this.F = true;
                this.D = true;
            }
        }
    }

    public final void i() {
        if (this.G) {
            return;
        }
        this.G = true;
        m("cancelled");
        nt9 nt9Var = new nt9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(nt9Var);
        this.l.K();
        this.i.removeCallbacksAndMessages(null);
        executorService.shutdown();
        this.k.shutdown();
    }

    public final long j() {
        v();
        if (this.b0 != 3) {
            return this.J;
        }
        return Math.min(this.r, (SystemClock.elapsedRealtime() + this.J) - this.K);
    }

    public final void k(yt9 yt9Var, int i) {
        synchronized (this.g) {
            if (!yt9Var.d && !yt9Var.e) {
                yt9Var.d = true;
                ms9 ms9Var = this.m;
                ms9Var.b("output generation invalidated: id=" + yt9Var.a + ", reason=" + mm9.z(i) + ", availableSize=" + yt9Var.c);
                this.k.execute(new mt9(this, yt9Var, i, (byte) 1));
            }
        }
    }

    public final boolean l() {
        long j = this.P;
        if (j <= 0) {
            j = this.J;
        }
        if (j <= this.r && this.L <= 0 && this.M + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void m(String str) {
        long j;
        if (this.T) {
            return;
        }
        this.T = true;
        yt9 yt9Var = this.U;
        ms9 ms9Var = this.m;
        StringBuilder p = yo8.p("session summary: terminal=", str, ", state=");
        p.append(mm9.A(this.b0));
        p.append(", durationMs=");
        p.append(j());
        p.append(", pauses=");
        p.append(this.Q);
        p.append(", resumes=");
        p.append(this.R);
        p.append(", cameraSwitches=");
        p.append(this.S);
        p.append(", facing=");
        p.append(this.t);
        p.append(", cameraMode=");
        p.append(this.u);
        p.append(", generation=");
        long j2 = 0;
        if (yt9Var == null) {
            j = 0;
        } else {
            j = yt9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (yt9Var != null) {
            j2 = yt9Var.c;
        }
        p.append(j2);
        ms9Var.b(p.toString());
    }

    public final void n() {
        vt9 vt9Var = this.s;
        vt9 vt9Var2 = this.t;
        ut9 ut9Var = new ut9(vt9Var, vt9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = ut9Var;
        if (vt9Var2 != null) {
            knd.i.b(vt9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        bu9 bu9Var = new bu9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        bu9 bu9Var2 = rVar.S;
        int i3 = rVar.h;
        if (bu9Var2 == null) {
            i = 0;
        } else {
            i = bu9Var2.a;
        }
        rVar.S = bu9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / bu9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                nr7.e().k(nr7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                nr7.f(i3).k(nr7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                nr7.f(i3).k(nr7.p2, new Object[0]);
            }
        }
        if (i2 == 8 || i2 == 9 || i2 == 10) {
            rVar.g();
            rVar.x();
        }
        if (i == 3 && i2 == 4) {
            rVar.s(2);
        }
        rVar.z();
        if (rVar.W != null && !rVar.a0) {
            gl.d3(new st5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            gl.d3(new st5(rVar, (byte) 2));
        }
    }

    public final void p() {
        z74 z74Var;
        v();
        if (this.b0 == 5 && (z74Var = this.X) != null) {
            z74Var.V(false);
            z(false);
            this.X.k();
            this.d.getClass();
        }
    }

    public final void q() {
        v();
        if (this.b0 != 3) {
            return;
        }
        this.J = j();
        this.Q++;
        this.m.b("pause requested: durationMs=" + this.J);
        e();
        this.i.removeCallbacks(this.Y);
        x(4);
        boolean W = this.l.W();
        this.F = W;
        if (!W) {
            h(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final void r() {
        z74 z74Var;
        v();
        if (this.b0 == 5 && (z74Var = this.X) != null) {
            long k = z74Var.k();
            long j = this.L;
            if (k < j || k >= this.M) {
                this.X.k1(j);
            }
            this.X.V(true);
            z(true);
        }
    }

    public final void s() {
        v();
        int i = this.b0;
        if (i == 10) {
            if (!this.G) {
                i();
            }
        } else if (i == 7) {
            if (this.H) {
                return;
            }
            this.H = true;
            this.m.b("release deferred: output is still finishing");
            e();
            t();
        } else if (i != 8) {
            a();
        } else {
            e();
            t();
            this.l.K();
            this.G = true;
            x(10);
            m("released");
            this.i.removeCallbacksAndMessages(null);
            this.j.shutdown();
            this.k.shutdown();
        }
    }

    public final void t() {
        this.i.removeCallbacks(this.Z);
        this.A = false;
        z74 z74Var = this.X;
        if (z74Var == null) {
            return;
        }
        z74Var.p0(this.a0);
        z74 z74Var2 = this.X;
        z74Var2.y1();
        vt5 vt5Var = this.b;
        if (vt5Var != null && vt5Var == z74Var2.X) {
            z74Var2.y1();
            z74Var2.i1();
            z74Var2.q1(null);
            z74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        ms9 ms9Var = this.m;
        StringBuilder o = yo8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(mm9.z(i2));
        ms9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        ws9 ws9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        lt9 a = t3f.a(file, ws9Var, j, j2, z, new kt9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        ms9 ms9Var2 = this.m;
        StringBuilder o2 = yo8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        ms9Var2.b(o2.toString());
        g();
        this.k.execute(new rt9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            u25 u25Var = this.f;
            if (u25Var != null) {
                ((r) u25Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + mm9.A(i2) + " -> " + mm9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 == 3 && !this.z) {
            this.l.T(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        g87 g87Var = this.Z;
        handler.removeCallbacks(g87Var);
        if (z) {
            handler.post(g87Var);
        }
        this.d.getClass();
        o();
    }
}
