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
public final class tr9 {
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
    public volatile pr9 U;
    public volatile lq9 V;
    public volatile File W;
    public b74 X;
    public final Context a;
    public final b30 a0;
    public final ur5 b;
    public final File c;
    public final hk4 d;
    public final qr9 e;
    public final b15 f;
    public final yp9 l;
    public final cq9 m;
    public final rr9 n;
    public final int o;
    public final or9 p;
    public final boolean q;
    public final char r;
    public mr9 s;
    public mr9 t;
    public nr9 u;
    public or9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new x20((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new x20((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final er9 Y = new er9(this, (byte) 1);
    public final uj7 Z = new uj7(this, (byte) 21);

    public tr9(kr9 kr9Var) {
        Context context;
        us8 us8Var = new us8(this, (byte) 10);
        this.a0 = new b30(this, (byte) 1);
        v();
        Context context2 = kr9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        ur5 ur5Var = kr9Var.b;
        this.b = ur5Var;
        File file = kr9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = kr9Var.d;
        rr9 rr9Var = kr9Var.e;
        this.n = rr9Var;
        int i = kr9Var.h;
        this.o = i;
        nr9 nr9Var = kr9Var.f;
        or9 or9Var = kr9Var.g;
        this.p = or9Var;
        this.r = (char) 60000;
        boolean z = kr9Var.i;
        boolean z2 = kr9Var.j;
        this.q = z2;
        this.d = kr9Var.k;
        this.e = kr9Var.l;
        this.f = kr9Var.m;
        cq9 cq9Var = new cq9();
        this.m = cq9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) rr9Var.a);
        sb.append("x");
        ks2.w(sb, rr9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(nr9Var);
        sb.append(", fps=");
        sb.append((int) or9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        cq9Var.b(sb.toString());
        this.l = new yp9(context, ur5Var, rr9Var, i, nr9Var, or9Var, z, cq9Var, us8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wtb.i("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(ck9.A(this.b0)));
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
            pr9 pr9Var = this.U;
            if (pr9Var != null && pr9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (pr9Var != null && !pr9Var.d) {
                pr9Var.d = true;
                cq9 cq9Var = this.m;
                cq9Var.b("output generation invalidated: id=" + pr9Var.a + ", reason=" + ck9.z(i) + ", availableSize=" + pr9Var.c);
                this.k.execute(new dr9(this, pr9Var, i, (byte) 0));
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
            pr9 pr9Var = new pr9(j, d);
            this.U = pr9Var;
            this.V = new lq9(d, this.n.a, z, this.q, this.m, new ka8(this, pr9Var, (byte) 26));
            cq9 cq9Var = this.m;
            cq9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new hp9(this, pr9Var, d, (byte) 2));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                ag.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            ag.e(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        yp9 yp9Var = this.l;
        yp9Var.T(0.0f);
        yp9Var.S(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        bv3.e("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(ck9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                pr9 pr9Var = this.U;
                if (pr9Var != null) {
                    this.k.execute(new dr9(this, pr9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                yc4.g(exc, true);
                wmb wmbVar = rVar.U;
                if (wmbVar != null) {
                    wmbVar.d(true);
                }
                rVar.U = null;
                if (rVar.b0) {
                    rVar.b0 = false;
                    rVar.Q = null;
                } else {
                    MediaController.z().c0(false);
                    if (rVar.i0) {
                        rVar.s(6);
                    } else {
                        ep7.f(rVar.h).k(ep7.m2, Integer.valueOf(rVar.n));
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
        er9 er9Var = new er9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(er9Var);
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

    public final void k(pr9 pr9Var, int i) {
        synchronized (this.g) {
            if (!pr9Var.d && !pr9Var.e) {
                pr9Var.d = true;
                cq9 cq9Var = this.m;
                cq9Var.b("output generation invalidated: id=" + pr9Var.a + ", reason=" + ck9.z(i) + ", availableSize=" + pr9Var.c);
                this.k.execute(new dr9(this, pr9Var, i, (byte) 1));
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
        pr9 pr9Var = this.U;
        cq9 cq9Var = this.m;
        StringBuilder p = km8.p("session summary: terminal=", str, ", state=");
        p.append(ck9.A(this.b0));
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
        if (pr9Var == null) {
            j = 0;
        } else {
            j = pr9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (pr9Var != null) {
            j2 = pr9Var.c;
        }
        p.append(j2);
        cq9Var.b(p.toString());
    }

    public final void n() {
        mr9 mr9Var = this.s;
        mr9 mr9Var2 = this.t;
        lr9 lr9Var = new lr9(mr9Var, mr9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = lr9Var;
        if (mr9Var2 != null) {
            mkd.i.b(mr9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        sr9 sr9Var = new sr9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        sr9 sr9Var2 = rVar.S;
        int i3 = rVar.h;
        if (sr9Var2 == null) {
            i = 0;
        } else {
            i = sr9Var2.a;
        }
        rVar.S = sr9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / sr9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                ep7.e().k(ep7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                ep7.f(i3).k(ep7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                ep7.f(i3).k(ep7.p2, new Object[0]);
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
            gl.d3(new rr5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            gl.d3(new rr5(rVar, (byte) 2));
        }
    }

    public final void p() {
        b74 b74Var;
        v();
        if (this.b0 == 5 && (b74Var = this.X) != null) {
            b74Var.V(false);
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
        b74 b74Var;
        v();
        if (this.b0 == 5 && (b74Var = this.X) != null) {
            long k = b74Var.k();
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
        b74 b74Var = this.X;
        if (b74Var == null) {
            return;
        }
        b74Var.p0(this.a0);
        b74 b74Var2 = this.X;
        b74Var2.y1();
        ur5 ur5Var = this.b;
        if (ur5Var != null && ur5Var == b74Var2.X) {
            b74Var2.y1();
            b74Var2.i1();
            b74Var2.q1(null);
            b74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        cq9 cq9Var = this.m;
        StringBuilder o = km8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(ck9.z(i2));
        cq9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        lq9 lq9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        cr9 a = u0f.a(file, lq9Var, j, j2, z, new br9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        cq9 cq9Var2 = this.m;
        StringBuilder o2 = km8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        cq9Var2.b(o2.toString());
        g();
        this.k.execute(new ir9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            b15 b15Var = this.f;
            if (b15Var != null) {
                ((r) b15Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + ck9.A(i2) + " -> " + ck9.A(i) + ", durationMs=" + j());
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
        uj7 uj7Var = this.Z;
        handler.removeCallbacks(uj7Var);
        if (z) {
            handler.post(uj7Var);
        }
        this.d.getClass();
        o();
    }
}
