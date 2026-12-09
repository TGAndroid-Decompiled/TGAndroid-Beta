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
public final class fx9 {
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
    public volatile bx9 U;
    public volatile zv9 V;
    public volatile File W;
    public b94 X;
    public final Context a;
    public final j40 a0;
    public final hw5 b;
    public final File c;
    public final wr3 d;
    public final cx9 e;
    public final c35 f;
    public final mv9 l;
    public final qv9 m;
    public final dx9 n;
    public final int o;
    public final ax9 p;
    public final boolean q;
    public final char r;
    public yw9 s;
    public yw9 t;
    public zw9 u;
    public ax9 v;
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
    public final qw9 Y = new qw9(this, (byte) 1);
    public final va7 Z = new va7(this, (byte) 23);

    public fx9(ww9 ww9Var) {
        Context context;
        dk9 dk9Var = new dk9(this, (byte) 3);
        this.a0 = new j40(this, (byte) 1);
        v();
        Context context2 = ww9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        hw5 hw5Var = ww9Var.b;
        this.b = hw5Var;
        File file = ww9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = ww9Var.d;
        dx9 dx9Var = ww9Var.e;
        this.n = dx9Var;
        int i = ww9Var.h;
        this.o = i;
        zw9 zw9Var = ww9Var.f;
        ax9 ax9Var = ww9Var.g;
        this.p = ax9Var;
        this.r = (char) 60000;
        boolean z = ww9Var.i;
        boolean z2 = ww9Var.j;
        this.q = z2;
        this.d = ww9Var.k;
        this.e = ww9Var.l;
        this.f = ww9Var.m;
        qv9 qv9Var = new qv9();
        this.m = qv9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) dx9Var.a);
        sb.append("x");
        lu2.v(sb, dx9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(zw9Var);
        sb.append(", fps=");
        sb.append((int) ax9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        qv9Var.b(sb.toString());
        this.l = new mv9(context, hw5Var, dx9Var, i, zw9Var, ax9Var, z, qv9Var, dk9Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        bqb.d("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(op9.A(this.b0)));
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
            bx9 bx9Var = this.U;
            if (bx9Var != null && bx9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (bx9Var != null && !bx9Var.d) {
                bx9Var.d = true;
                qv9 qv9Var = this.m;
                qv9Var.b("output generation invalidated: id=" + bx9Var.a + ", reason=" + op9.z(i) + ", availableSize=" + bx9Var.c);
                this.k.execute(new pw9(this, bx9Var, i, (byte) 0));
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
            bx9 bx9Var = new bx9(j, d);
            this.U = bx9Var;
            this.V = new zv9(d, this.n.a, z, this.q, this.m, new gg8(this, bx9Var, (byte) 25));
            qv9 qv9Var = this.m;
            qv9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new zt9(this, bx9Var, d, (byte) 3));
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
        mv9 mv9Var = this.l;
        mv9Var.U(0.0f);
        mv9Var.T(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        hu3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(op9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                bx9 bx9Var = this.U;
                if (bx9Var != null) {
                    this.k.execute(new pw9(this, bx9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                mf4.g(exc, true);
                vsb vsbVar = rVar.U;
                if (vsbVar != null) {
                    vsbVar.d(true);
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
                        dv7.f(rVar.h).k(dv7.o2, Integer.valueOf(rVar.n));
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
        qw9 qw9Var = new qw9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(qw9Var);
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

    public final void k(bx9 bx9Var, int i) {
        synchronized (this.g) {
            if (!bx9Var.d && !bx9Var.e) {
                bx9Var.d = true;
                qv9 qv9Var = this.m;
                qv9Var.b("output generation invalidated: id=" + bx9Var.a + ", reason=" + op9.z(i) + ", availableSize=" + bx9Var.c);
                this.k.execute(new pw9(this, bx9Var, i, (byte) 1));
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
        bx9 bx9Var = this.U;
        qv9 qv9Var = this.m;
        StringBuilder p = js8.p("session summary: terminal=", str, ", state=");
        p.append(op9.A(this.b0));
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
        if (bx9Var == null) {
            j = 0;
        } else {
            j = bx9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (bx9Var != null) {
            j2 = bx9Var.c;
        }
        p.append(j2);
        qv9Var.b(p.toString());
    }

    public final void n() {
        yw9 yw9Var = this.s;
        yw9 yw9Var2 = this.t;
        xw9 xw9Var = new xw9(yw9Var, yw9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = xw9Var;
        if (yw9Var2 != null) {
            xqd.h.b(yw9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        ex9 ex9Var = new ex9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        ex9 ex9Var2 = rVar.S;
        int i3 = rVar.h;
        if (ex9Var2 == null) {
            i = 0;
        } else {
            i = ex9Var2.a;
        }
        rVar.S = ex9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / ex9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                dv7.e().k(dv7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                dv7.f(i3).k(dv7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                dv7.f(i3).k(dv7.r2, new Object[0]);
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
            bm.f3(new ew5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            bm.f3(new ew5(rVar, (byte) 2));
        }
    }

    public final void p() {
        b94 b94Var;
        v();
        if (this.b0 == 5 && (b94Var = this.X) != null) {
            b94Var.V(false);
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
        b94 b94Var;
        v();
        if (this.b0 == 5 && (b94Var = this.X) != null) {
            long k = b94Var.k();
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
        b94 b94Var = this.X;
        if (b94Var == null) {
            return;
        }
        b94Var.p0(this.a0);
        b94 b94Var2 = this.X;
        b94Var2.y1();
        hw5 hw5Var = this.b;
        if (hw5Var != null && hw5Var == b94Var2.X) {
            b94Var2.y1();
            b94Var2.i1();
            b94Var2.q1(null);
            b94Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        qv9 qv9Var = this.m;
        StringBuilder o = js8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(op9.z(i2));
        qv9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        zv9 zv9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        ow9 a = k7f.a(file, zv9Var, j, j2, z, new nw9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        qv9 qv9Var2 = this.m;
        StringBuilder o2 = js8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        qv9Var2.b(o2.toString());
        g();
        this.k.execute(new uw9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            c35 c35Var = this.f;
            if (c35Var != null) {
                ((r) c35Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + op9.A(i2) + " -> " + op9.A(i) + ", durationMs=" + j());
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
        va7 va7Var = this.Z;
        handler.removeCallbacks(va7Var);
        if (z) {
            handler.post(va7Var);
        }
        this.d.getClass();
        o();
    }
}
