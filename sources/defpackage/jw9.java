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
public final class jw9 {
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
    public volatile fw9 U;
    public volatile dv9 V;
    public volatile File W;
    public x84 X;
    public final Context a;
    public final e40 a0;
    public final dv5 b;
    public final File c;
    public final kt4 d;
    public final gw9 e;
    public final d45 f;
    public final qu9 l;
    public final uu9 m;
    public final hw9 n;
    public final int o;
    public final ew9 p;
    public final boolean q;
    public final char r;
    public cw9 s;
    public cw9 t;
    public dw9 u;
    public ew9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new a40((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new a40((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final uv9 Y = new uv9(this, (byte) 1);
    public final q97 Z = new q97(this, (byte) 23);

    public jw9(aw9 aw9Var) {
        Context context;
        sg9 sg9Var = new sg9(this, (byte) 4);
        this.a0 = new e40(this, (byte) 1);
        v();
        Context context2 = aw9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        dv5 dv5Var = aw9Var.b;
        this.b = dv5Var;
        File file = aw9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = aw9Var.d;
        hw9 hw9Var = aw9Var.e;
        this.n = hw9Var;
        int i = aw9Var.h;
        this.o = i;
        dw9 dw9Var = aw9Var.f;
        ew9 ew9Var = aw9Var.g;
        this.p = ew9Var;
        this.r = (char) 60000;
        boolean z = aw9Var.i;
        boolean z2 = aw9Var.j;
        this.q = z2;
        this.d = aw9Var.k;
        this.e = aw9Var.l;
        this.f = aw9Var.m;
        uu9 uu9Var = new uu9();
        this.m = uu9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) hw9Var.a);
        sb.append("x");
        gu2.v(sb, hw9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(dw9Var);
        sb.append(", fps=");
        sb.append((int) ew9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        uu9Var.b(sb.toString());
        this.l = new qu9(context, dv5Var, hw9Var, i, dw9Var, ew9Var, z, uu9Var, sg9Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fpb.c("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(to9.A(this.b0)));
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
            fw9 fw9Var = this.U;
            if (fw9Var != null && fw9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (fw9Var != null && !fw9Var.d) {
                fw9Var.d = true;
                uu9 uu9Var = this.m;
                uu9Var.b("output generation invalidated: id=" + fw9Var.a + ", reason=" + to9.z(i) + ", availableSize=" + fw9Var.c);
                this.k.execute(new tv9(this, fw9Var, i, (byte) 0));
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
            fw9 fw9Var = new fw9(j, d);
            this.U = fw9Var;
            this.V = new dv9(d, this.n.a, z, this.q, this.m, new bf8(this, fw9Var, (byte) 25));
            uu9 uu9Var = this.m;
            uu9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new et9(this, fw9Var, d, (byte) 3));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                pg.e(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            pg.e(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        qu9 qu9Var = this.l;
        qu9Var.U(0.0f);
        qu9Var.T(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        du3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(to9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                fw9 fw9Var = this.U;
                if (fw9Var != null) {
                    this.k.execute(new tv9(this, fw9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                if4.g(exc, true);
                zrb zrbVar = rVar.U;
                if (zrbVar != null) {
                    zrbVar.d(true);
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
                        yt7.f(rVar.h).k(yt7.o2, Integer.valueOf(rVar.n));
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
        uv9 uv9Var = new uv9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(uv9Var);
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

    public final void k(fw9 fw9Var, int i) {
        synchronized (this.g) {
            if (!fw9Var.d && !fw9Var.e) {
                fw9Var.d = true;
                uu9 uu9Var = this.m;
                uu9Var.b("output generation invalidated: id=" + fw9Var.a + ", reason=" + to9.z(i) + ", availableSize=" + fw9Var.c);
                this.k.execute(new tv9(this, fw9Var, i, (byte) 1));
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
        fw9 fw9Var = this.U;
        uu9 uu9Var = this.m;
        StringBuilder p = er8.p("session summary: terminal=", str, ", state=");
        p.append(to9.A(this.b0));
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
        if (fw9Var == null) {
            j = 0;
        } else {
            j = fw9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (fw9Var != null) {
            j2 = fw9Var.c;
        }
        p.append(j2);
        uu9Var.b(p.toString());
    }

    public final void n() {
        cw9 cw9Var = this.s;
        cw9 cw9Var2 = this.t;
        bw9 bw9Var = new bw9(cw9Var, cw9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = bw9Var;
        if (cw9Var2 != null) {
            eqd.h.b(cw9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        iw9 iw9Var = new iw9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        iw9 iw9Var2 = rVar.S;
        int i3 = rVar.h;
        if (iw9Var2 == null) {
            i = 0;
        } else {
            i = iw9Var2.a;
        }
        rVar.S = iw9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / iw9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                yt7.e().k(yt7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                yt7.f(i3).k(yt7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                yt7.f(i3).k(yt7.r2, new Object[0]);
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
            ul.e3(new av5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            ul.e3(new av5(rVar, (byte) 2));
        }
    }

    public final void p() {
        x84 x84Var;
        v();
        if (this.b0 == 5 && (x84Var = this.X) != null) {
            x84Var.V(false);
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
        boolean Y = this.l.Y();
        this.F = Y;
        if (!Y) {
            h(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final void r() {
        x84 x84Var;
        v();
        if (this.b0 == 5 && (x84Var = this.X) != null) {
            long k = x84Var.k();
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
        x84 x84Var = this.X;
        if (x84Var == null) {
            return;
        }
        x84Var.p0(this.a0);
        x84 x84Var2 = this.X;
        x84Var2.y1();
        dv5 dv5Var = this.b;
        if (dv5Var != null && dv5Var == x84Var2.X) {
            x84Var2.y1();
            x84Var2.i1();
            x84Var2.q1(null);
            x84Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        uu9 uu9Var = this.m;
        StringBuilder o = er8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(to9.z(i2));
        uu9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        dv9 dv9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        sv9 a = p6f.a(file, dv9Var, j, j2, z, new rv9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        uu9 uu9Var2 = this.m;
        StringBuilder o2 = er8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        uu9Var2.b(o2.toString());
        g();
        this.k.execute(new yv9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            d45 d45Var = this.f;
            if (d45Var != null) {
                ((r) d45Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + to9.A(i2) + " -> " + to9.A(i) + ", durationMs=" + j());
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
        q97 q97Var = this.Z;
        handler.removeCallbacks(q97Var);
        if (z) {
            handler.post(q97Var);
        }
        this.d.getClass();
        o();
    }
}
