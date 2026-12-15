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
public final class cy9 {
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
    public volatile yx9 U;
    public volatile ww9 V;
    public volatile File W;
    public o94 X;
    public final Context a;
    public final j40 a0;
    public final bx5 b;
    public final File c;
    public final ul4 d;
    public final zx9 e;
    public final x55 f;
    public final jw9 l;
    public final nw9 m;
    public final ay9 n;
    public final int o;
    public final xx9 p;
    public final boolean q;
    public final char r;
    public vx9 s;
    public vx9 t;
    public wx9 u;
    public xx9 v;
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
    public final nx9 Y = new nx9(this, (byte) 1);
    public final dd7 Z = new dd7(this, (byte) 22);

    public cy9(tx9 tx9Var) {
        Context context;
        o89 o89Var = new o89(this, (byte) 6);
        this.a0 = new j40(this, (byte) 1);
        v();
        Context context2 = tx9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        bx5 bx5Var = tx9Var.b;
        this.b = bx5Var;
        File file = tx9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = tx9Var.d;
        ay9 ay9Var = tx9Var.e;
        this.n = ay9Var;
        int i = tx9Var.h;
        this.o = i;
        wx9 wx9Var = tx9Var.f;
        xx9 xx9Var = tx9Var.g;
        this.p = xx9Var;
        this.r = (char) 60000;
        boolean z = tx9Var.i;
        boolean z2 = tx9Var.j;
        this.q = z2;
        this.d = tx9Var.k;
        this.e = tx9Var.l;
        this.f = tx9Var.m;
        nw9 nw9Var = new nw9();
        this.m = nw9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) ay9Var.a);
        sb.append("x");
        zu2.v(sb, ay9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(wx9Var);
        sb.append(", fps=");
        sb.append((int) xx9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        nw9Var.b(sb.toString());
        this.l = new jw9(context, bx5Var, ay9Var, i, wx9Var, xx9Var, z, nw9Var, o89Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        irb.b("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(ms9.A(this.b0)));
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
            yx9 yx9Var = this.U;
            if (yx9Var != null && yx9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (yx9Var != null && !yx9Var.d) {
                yx9Var.d = true;
                nw9 nw9Var = this.m;
                nw9Var.b("output generation invalidated: id=" + yx9Var.a + ", reason=" + ms9.z(i) + ", availableSize=" + yx9Var.c);
                this.k.execute(new mx9(this, yx9Var, i, (byte) 0));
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
            yx9 yx9Var = new yx9(j, d);
            this.U = yx9Var;
            this.V = new ww9(d, this.n.a, z, this.q, this.m, new me8(this, yx9Var, (byte) 27));
            nw9 nw9Var = this.m;
            nw9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new aq9(this, yx9Var, d, (byte) 6));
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
        jw9 jw9Var = this.l;
        jw9Var.U(0.0f);
        jw9Var.T(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        tu3.d("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(ms9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                yx9 yx9Var = this.U;
                if (yx9Var != null) {
                    this.k.execute(new mx9(this, yx9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                zf4.g(exc, true);
                eub eubVar = rVar.U;
                if (eubVar != null) {
                    eubVar.d(true);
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
                        ov7.f(rVar.h).k(ov7.o2, Integer.valueOf(rVar.n));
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
        nx9 nx9Var = new nx9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(nx9Var);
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

    public final void k(yx9 yx9Var, int i) {
        synchronized (this.g) {
            if (!yx9Var.d && !yx9Var.e) {
                yx9Var.d = true;
                nw9 nw9Var = this.m;
                nw9Var.b("output generation invalidated: id=" + yx9Var.a + ", reason=" + ms9.z(i) + ", availableSize=" + yx9Var.c);
                this.k.execute(new mx9(this, yx9Var, i, (byte) 1));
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
        yx9 yx9Var = this.U;
        nw9 nw9Var = this.m;
        StringBuilder p = zs8.p("session summary: terminal=", str, ", state=");
        p.append(ms9.A(this.b0));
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
        if (yx9Var == null) {
            j = 0;
        } else {
            j = yx9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (yx9Var != null) {
            j2 = yx9Var.c;
        }
        p.append(j2);
        nw9Var.b(p.toString());
    }

    public final void n() {
        vx9 vx9Var = this.s;
        vx9 vx9Var2 = this.t;
        ux9 ux9Var = new ux9(vx9Var, vx9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = ux9Var;
        if (vx9Var2 != null) {
            isd.g.b(vx9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        by9 by9Var = new by9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        by9 by9Var2 = rVar.S;
        int i3 = rVar.h;
        if (by9Var2 == null) {
            i = 0;
        } else {
            i = by9Var2.a;
        }
        rVar.S = by9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / by9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                ov7.e().k(ov7.l1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                ov7.f(i3).k(ov7.n2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                ov7.f(i3).k(ov7.r2, new Object[0]);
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
            bm.f3(new yw5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            bm.f3(new yw5(rVar, (byte) 2));
        }
    }

    public final void p() {
        o94 o94Var;
        v();
        if (this.b0 == 5 && (o94Var = this.X) != null) {
            o94Var.V(false);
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
        o94 o94Var;
        v();
        if (this.b0 == 5 && (o94Var = this.X) != null) {
            long n = o94Var.n();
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
        o94 o94Var = this.X;
        if (o94Var == null) {
            return;
        }
        o94Var.p0(this.a0);
        o94 o94Var2 = this.X;
        o94Var2.y1();
        bx5 bx5Var = this.b;
        if (bx5Var != null && bx5Var == o94Var2.X) {
            o94Var2.y1();
            o94Var2.i1();
            o94Var2.q1(null);
            o94Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        nw9 nw9Var = this.m;
        StringBuilder o = zs8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(ms9.z(i2));
        nw9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        ww9 ww9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        lx9 a = x8f.a(file, ww9Var, j, j2, z, new kx9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        nw9 nw9Var2 = this.m;
        StringBuilder o2 = zs8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        nw9Var2.b(o2.toString());
        g();
        this.k.execute(new rx9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            x55 x55Var = this.f;
            if (x55Var != null) {
                ((r) x55Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + ms9.A(i2) + " -> " + ms9.A(i) + ", durationMs=" + j());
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
        dd7 dd7Var = this.Z;
        handler.removeCallbacks(dd7Var);
        if (z) {
            handler.post(dd7Var);
        }
        this.d.getClass();
        o();
    }
}
