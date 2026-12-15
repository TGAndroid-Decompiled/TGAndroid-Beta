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
public final class fy9 {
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
    public volatile by9 U;
    public volatile zw9 V;
    public volatile File W;
    public q94 X;
    public final Context a;
    public final j40 a0;
    public final dx5 b;
    public final File c;
    public final wl4 d;
    public final cy9 e;
    public final z55 f;
    public final mw9 l;
    public final qw9 m;
    public final dy9 n;
    public final int o;
    public final ay9 p;
    public final boolean q;
    public final char r;
    public yx9 s;
    public yx9 t;
    public zx9 u;
    public ay9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new g40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new g40((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final qx9 Y = new qx9(this, (byte) 1);
    public final gd7 Z = new gd7(this, (byte) 22);

    public fy9(wx9 wx9Var) {
        Context context;
        r89 r89Var = new r89(this, (byte) 6);
        this.a0 = new j40(this, (byte) 1);
        v();
        Context context2 = wx9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        dx5 dx5Var = wx9Var.b;
        this.b = dx5Var;
        File file = wx9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = wx9Var.d;
        dy9 dy9Var = wx9Var.e;
        this.n = dy9Var;
        int i = wx9Var.h;
        this.o = i;
        zx9 zx9Var = wx9Var.f;
        ay9 ay9Var = wx9Var.g;
        this.p = ay9Var;
        this.r = (char) 60000;
        boolean z = wx9Var.i;
        boolean z2 = wx9Var.j;
        this.q = z2;
        this.d = wx9Var.k;
        this.e = wx9Var.l;
        this.f = wx9Var.m;
        qw9 qw9Var = new qw9();
        this.m = qw9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) dy9Var.a);
        sb.append("x");
        zu2.v(sb, dy9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(zx9Var);
        sb.append(", fps=");
        sb.append((int) ay9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        qw9Var.b(sb.toString());
        this.l = new mw9(context, dx5Var, dy9Var, i, zx9Var, ay9Var, z, qw9Var, r89Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        prb.b("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(ps9.A(this.b0)));
            b(3, true);
            e();
            t();
            x(10);
            if (!this.F && !this.l.Y()) {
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
            by9 by9Var = this.U;
            if (by9Var != null && by9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (by9Var != null && !by9Var.d) {
                by9Var.d = true;
                qw9 qw9Var = this.m;
                qw9Var.b("output generation invalidated: id=" + by9Var.a + ", reason=" + ps9.z(i) + ", availableSize=" + by9Var.c);
                this.k.execute(new px9(this, by9Var, i, (byte) 0));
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
            by9 by9Var = new by9(j, d);
            this.U = by9Var;
            this.V = new zw9(d, this.n.a, z, this.q, this.m, new pe8(this, by9Var, (byte) 27));
            qw9 qw9Var = this.m;
            qw9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new eq9(this, by9Var, d, (byte) 6));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                vg.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            vg.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        mw9 mw9Var = this.l;
        mw9Var.U(0.0f);
        mw9Var.T(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        vu3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(ps9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                by9 by9Var = this.U;
                if (by9Var != null) {
                    this.k.execute(new px9(this, by9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                bg4.g(exc, true);
                lub lubVar = rVar.U;
                if (lubVar != null) {
                    lubVar.d(true);
                }
                rVar.U = null;
                if (rVar.b0) {
                    rVar.b0 = false;
                    rVar.Q = null;
                } else {
                    MediaController.y().W(false);
                    if (rVar.i0) {
                        rVar.s(6);
                    } else {
                        rv7.f(rVar.h).k(rv7.o2, Integer.valueOf(rVar.n));
                    }
                    rVar.w(false);
                }
                if (!this.F && !this.l.Y()) {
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
        qx9 qx9Var = new qx9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(qx9Var);
        this.l.L();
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

    public final void k(by9 by9Var, int i) {
        synchronized (this.g) {
            if (!by9Var.d && !by9Var.e) {
                by9Var.d = true;
                qw9 qw9Var = this.m;
                qw9Var.b("output generation invalidated: id=" + by9Var.a + ", reason=" + ps9.z(i) + ", availableSize=" + by9Var.c);
                this.k.execute(new px9(this, by9Var, i, (byte) 1));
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
        by9 by9Var = this.U;
        qw9 qw9Var = this.m;
        StringBuilder p = ct8.p("session summary: terminal=", str, ", state=");
        p.append(ps9.A(this.b0));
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
        if (by9Var == null) {
            j = 0;
        } else {
            j = by9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (by9Var != null) {
            j2 = by9Var.c;
        }
        p.append(j2);
        qw9Var.b(p.toString());
    }

    public final void n() {
        yx9 yx9Var = this.s;
        yx9 yx9Var2 = this.t;
        xx9 xx9Var = new xx9(yx9Var, yx9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = xx9Var;
        if (yx9Var2 != null) {
            ssd.g.b(yx9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        ey9 ey9Var = new ey9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        ey9 ey9Var2 = rVar.S;
        int i3 = rVar.h;
        if (ey9Var2 == null) {
            i = 0;
        } else {
            i = ey9Var2.a;
        }
        rVar.S = ey9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / ey9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                rv7.e().k(rv7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                rv7.f(i3).k(rv7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                rv7.f(i3).k(rv7.r2, new Object[0]);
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
            bm.f3(new ax5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            bm.f3(new ax5(rVar, (byte) 2));
        }
    }

    public final void p() {
        q94 q94Var;
        v();
        if (this.b0 == 5 && (q94Var = this.X) != null) {
            q94Var.V(false);
            z(false);
            this.X.n();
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
        boolean Y = this.l.Y();
        this.F = Y;
        if (!Y) {
            h(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final void r() {
        q94 q94Var;
        v();
        if (this.b0 == 5 && (q94Var = this.X) != null) {
            long n = q94Var.n();
            long j = this.L;
            if (n < j || n >= this.M) {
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
            this.l.L();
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
        q94 q94Var = this.X;
        if (q94Var == null) {
            return;
        }
        q94Var.p0(this.a0);
        q94 q94Var2 = this.X;
        q94Var2.y1();
        dx5 dx5Var = this.b;
        if (dx5Var != null && dx5Var == q94Var2.X) {
            q94Var2.y1();
            q94Var2.i1();
            q94Var2.q1(null);
            q94Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        qw9 qw9Var = this.m;
        StringBuilder o = ct8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(ps9.z(i2));
        qw9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        zw9 zw9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        ox9 a = h9f.a(file, zw9Var, j, j2, z, new nx9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        qw9 qw9Var2 = this.m;
        StringBuilder o2 = ct8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        qw9Var2.b(o2.toString());
        g();
        this.k.execute(new ux9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            z55 z55Var = this.f;
            if (z55Var != null) {
                ((r) z55Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + ps9.A(i2) + " -> " + ps9.A(i) + ", durationMs=" + j());
        o();
    }

    public final void y(float f) {
        v();
        if (this.b0 == 3 && !this.z) {
            this.l.U(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void z(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Handler handler = this.i;
        gd7 gd7Var = this.Z;
        handler.removeCallbacks(gd7Var);
        if (z) {
            handler.post(gd7Var);
        }
        this.d.getClass();
        o();
    }
}
