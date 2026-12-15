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
public final class gy9 {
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
    public volatile cy9 U;
    public volatile ax9 V;
    public volatile File W;
    public r94 X;
    public final Context a;
    public final j40 a0;
    public final ex5 b;
    public final File c;
    public final xl4 d;
    public final dy9 e;
    public final a65 f;
    public final nw9 l;
    public final rw9 m;
    public final ey9 n;
    public final int o;
    public final by9 p;
    public final boolean q;
    public final char r;
    public zx9 s;
    public zx9 t;
    public ay9 u;
    public by9 v;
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
    public final rx9 Y = new rx9(this, (byte) 1);
    public final hd7 Z = new hd7(this, (byte) 22);

    public gy9(xx9 xx9Var) {
        Context context;
        s89 s89Var = new s89(this, (byte) 6);
        this.a0 = new j40(this, (byte) 1);
        v();
        Context context2 = xx9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        ex5 ex5Var = xx9Var.b;
        this.b = ex5Var;
        File file = xx9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = xx9Var.d;
        ey9 ey9Var = xx9Var.e;
        this.n = ey9Var;
        int i = xx9Var.h;
        this.o = i;
        ay9 ay9Var = xx9Var.f;
        by9 by9Var = xx9Var.g;
        this.p = by9Var;
        this.r = (char) 60000;
        boolean z = xx9Var.i;
        boolean z2 = xx9Var.j;
        this.q = z2;
        this.d = xx9Var.k;
        this.e = xx9Var.l;
        this.f = xx9Var.m;
        rw9 rw9Var = new rw9();
        this.m = rw9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) ey9Var.a);
        sb.append("x");
        zu2.v(sb, ey9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(ay9Var);
        sb.append(", fps=");
        sb.append((int) by9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        rw9Var.b(sb.toString());
        this.l = new nw9(context, ex5Var, ey9Var, i, ay9Var, by9Var, z, rw9Var, s89Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        trb.b("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(qs9.A(this.b0)));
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
            cy9 cy9Var = this.U;
            if (cy9Var != null && cy9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (cy9Var != null && !cy9Var.d) {
                cy9Var.d = true;
                rw9 rw9Var = this.m;
                rw9Var.b("output generation invalidated: id=" + cy9Var.a + ", reason=" + qs9.z(i) + ", availableSize=" + cy9Var.c);
                this.k.execute(new qx9(this, cy9Var, i, (byte) 0));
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
            cy9 cy9Var = new cy9(j, d);
            this.U = cy9Var;
            this.V = new ax9(d, this.n.a, z, this.q, this.m, new qe8(this, cy9Var, (byte) 27));
            rw9 rw9Var = this.m;
            rw9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new fq9(this, cy9Var, d, (byte) 6));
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
        nw9 nw9Var = this.l;
        nw9Var.U(0.0f);
        nw9Var.T(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        wu3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(qs9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                cy9 cy9Var = this.U;
                if (cy9Var != null) {
                    this.k.execute(new qx9(this, cy9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                cg4.g(exc, true);
                nub nubVar = rVar.U;
                if (nubVar != null) {
                    nubVar.d(true);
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
                        sv7.f(rVar.h).k(sv7.o2, Integer.valueOf(rVar.n));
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
        rx9 rx9Var = new rx9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(rx9Var);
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

    public final void k(cy9 cy9Var, int i) {
        synchronized (this.g) {
            if (!cy9Var.d && !cy9Var.e) {
                cy9Var.d = true;
                rw9 rw9Var = this.m;
                rw9Var.b("output generation invalidated: id=" + cy9Var.a + ", reason=" + qs9.z(i) + ", availableSize=" + cy9Var.c);
                this.k.execute(new qx9(this, cy9Var, i, (byte) 1));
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
        cy9 cy9Var = this.U;
        rw9 rw9Var = this.m;
        StringBuilder p = dt8.p("session summary: terminal=", str, ", state=");
        p.append(qs9.A(this.b0));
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
        if (cy9Var == null) {
            j = 0;
        } else {
            j = cy9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (cy9Var != null) {
            j2 = cy9Var.c;
        }
        p.append(j2);
        rw9Var.b(p.toString());
    }

    public final void n() {
        zx9 zx9Var = this.s;
        zx9 zx9Var2 = this.t;
        yx9 yx9Var = new yx9(zx9Var, zx9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = yx9Var;
        if (zx9Var2 != null) {
            usd.g.b(zx9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        fy9 fy9Var = new fy9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        fy9 fy9Var2 = rVar.S;
        int i3 = rVar.h;
        if (fy9Var2 == null) {
            i = 0;
        } else {
            i = fy9Var2.a;
        }
        rVar.S = fy9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / fy9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                sv7.e().k(sv7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                sv7.f(i3).k(sv7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                sv7.f(i3).k(sv7.r2, new Object[0]);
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
            bm.f3(new bx5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            bm.f3(new bx5(rVar, (byte) 2));
        }
    }

    public final void p() {
        r94 r94Var;
        v();
        if (this.b0 == 5 && (r94Var = this.X) != null) {
            r94Var.V(false);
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
        r94 r94Var;
        v();
        if (this.b0 == 5 && (r94Var = this.X) != null) {
            long n = r94Var.n();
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
        r94 r94Var = this.X;
        if (r94Var == null) {
            return;
        }
        r94Var.p0(this.a0);
        r94 r94Var2 = this.X;
        r94Var2.y1();
        ex5 ex5Var = this.b;
        if (ex5Var != null && ex5Var == r94Var2.X) {
            r94Var2.y1();
            r94Var2.i1();
            r94Var2.q1(null);
            r94Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        rw9 rw9Var = this.m;
        StringBuilder o = dt8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(qs9.z(i2));
        rw9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        ax9 ax9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        px9 a = j9f.a(file, ax9Var, j, j2, z, new ox9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        rw9 rw9Var2 = this.m;
        StringBuilder o2 = dt8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        rw9Var2.b(o2.toString());
        g();
        this.k.execute(new vx9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            a65 a65Var = this.f;
            if (a65Var != null) {
                ((r) a65Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + qs9.A(i2) + " -> " + qs9.A(i) + ", durationMs=" + j());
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
        hd7 hd7Var = this.Z;
        handler.removeCallbacks(hd7Var);
        if (z) {
            handler.post(hd7Var);
        }
        this.d.getClass();
        o();
    }
}
