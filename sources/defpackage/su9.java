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
public final class su9 {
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
    public volatile ou9 U;
    public volatile mt9 V;
    public volatile File W;
    public t84 X;
    public final Context a;
    public final y30 a0;
    public final ou5 b;
    public final File c;
    public final bo4 d;
    public final pu9 e;
    public final n35 f;
    public final zs9 l;
    public final dt9 m;
    public final qu9 n;
    public final int o;
    public final nu9 p;
    public final boolean q;
    public final char r;
    public lu9 s;
    public lu9 t;
    public mu9 u;
    public nu9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new u30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new u30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final du9 Y = new du9(this, (byte) 1);
    public final y87 Z = new y87(this, (byte) 23);

    public su9(ju9 ju9Var) {
        Context context;
        xc9 xc9Var = new xc9(this, (byte) 4);
        this.a0 = new y30(this, (byte) 1);
        v();
        Context context2 = ju9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        ou5 ou5Var = ju9Var.b;
        this.b = ou5Var;
        File file = ju9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = ju9Var.d;
        qu9 qu9Var = ju9Var.e;
        this.n = qu9Var;
        int i = ju9Var.h;
        this.o = i;
        mu9 mu9Var = ju9Var.f;
        nu9 nu9Var = ju9Var.g;
        this.p = nu9Var;
        this.r = (char) 60000;
        boolean z = ju9Var.i;
        boolean z2 = ju9Var.j;
        this.q = z2;
        this.d = ju9Var.k;
        this.e = ju9Var.l;
        this.f = ju9Var.m;
        dt9 dt9Var = new dt9();
        this.m = dt9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) qu9Var.a);
        sb.append("x");
        wt2.w(sb, qu9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(mu9Var);
        sb.append(", fps=");
        sb.append((int) nu9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        dt9Var.b(sb.toString());
        this.l = new zs9(context, ou5Var, qu9Var, i, mu9Var, nu9Var, z, dt9Var, xc9Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        jnb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(cn9.A(this.b0)));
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
            ou9 ou9Var = this.U;
            if (ou9Var != null && ou9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (ou9Var != null && !ou9Var.d) {
                ou9Var.d = true;
                dt9 dt9Var = this.m;
                dt9Var.b("output generation invalidated: id=" + ou9Var.a + ", reason=" + cn9.z(i) + ", availableSize=" + ou9Var.c);
                this.k.execute(new cu9(this, ou9Var, i, (byte) 0));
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
            ou9 ou9Var = new ou9(j, d);
            this.U = ou9Var;
            this.V = new mt9(d, this.n.a, z, this.q, this.m, new ld8(this, ou9Var, (byte) 26));
            dt9 dt9Var = this.m;
            dt9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new hs9(this, ou9Var, d, (byte) 2));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                ig.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            ig.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        zs9 zs9Var = this.l;
        zs9Var.T(0.0f);
        zs9Var.S(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        xt3.e("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(cn9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                ou9 ou9Var = this.U;
                if (ou9Var != null) {
                    this.k.execute(new cu9(this, ou9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                ue4.g(exc, true);
                eqb eqbVar = rVar.U;
                if (eqbVar != null) {
                    eqbVar.d(true);
                }
                rVar.U = null;
                if (rVar.b0) {
                    rVar.b0 = false;
                    rVar.Q = null;
                } else {
                    MediaController.y().a0(false);
                    if (rVar.i0) {
                        rVar.s(6);
                    } else {
                        ds7.f(rVar.h).k(ds7.m2, Integer.valueOf(rVar.n));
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
        du9 du9Var = new du9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(du9Var);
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

    public final void k(ou9 ou9Var, int i) {
        synchronized (this.g) {
            if (!ou9Var.d && !ou9Var.e) {
                ou9Var.d = true;
                dt9 dt9Var = this.m;
                dt9Var.b("output generation invalidated: id=" + ou9Var.a + ", reason=" + cn9.z(i) + ", availableSize=" + ou9Var.c);
                this.k.execute(new cu9(this, ou9Var, i, (byte) 1));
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
        ou9 ou9Var = this.U;
        dt9 dt9Var = this.m;
        StringBuilder p = np8.p("session summary: terminal=", str, ", state=");
        p.append(cn9.A(this.b0));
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
        if (ou9Var == null) {
            j = 0;
        } else {
            j = ou9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (ou9Var != null) {
            j2 = ou9Var.c;
        }
        p.append(j2);
        dt9Var.b(p.toString());
    }

    public final void n() {
        lu9 lu9Var = this.s;
        lu9 lu9Var2 = this.t;
        ku9 ku9Var = new ku9(lu9Var, lu9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = ku9Var;
        if (lu9Var2 != null) {
            kod.i.b(lu9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        ru9 ru9Var = new ru9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        ru9 ru9Var2 = rVar.S;
        int i3 = rVar.h;
        if (ru9Var2 == null) {
            i = 0;
        } else {
            i = ru9Var2.a;
        }
        rVar.S = ru9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / ru9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                ds7.e().k(ds7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                ds7.f(i3).k(ds7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                ds7.f(i3).k(ds7.p2, new Object[0]);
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
            ol.d3(new lu5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            ol.d3(new lu5(rVar, (byte) 2));
        }
    }

    public final void p() {
        t84 t84Var;
        v();
        if (this.b0 == 5 && (t84Var = this.X) != null) {
            t84Var.V(false);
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
        t84 t84Var;
        v();
        if (this.b0 == 5 && (t84Var = this.X) != null) {
            long k = t84Var.k();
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
        t84 t84Var = this.X;
        if (t84Var == null) {
            return;
        }
        t84Var.p0(this.a0);
        t84 t84Var2 = this.X;
        t84Var2.y1();
        ou5 ou5Var = this.b;
        if (ou5Var != null && ou5Var == t84Var2.X) {
            t84Var2.y1();
            t84Var2.i1();
            t84Var2.q1(null);
            t84Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        dt9 dt9Var = this.m;
        StringBuilder o = np8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(cn9.z(i2));
        dt9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        mt9 mt9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        bu9 a = r4f.a(file, mt9Var, j, j2, z, new au9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        dt9 dt9Var2 = this.m;
        StringBuilder o2 = np8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        dt9Var2.b(o2.toString());
        g();
        this.k.execute(new hu9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            n35 n35Var = this.f;
            if (n35Var != null) {
                ((r) n35Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + cn9.A(i2) + " -> " + cn9.A(i) + ", durationMs=" + j());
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
        y87 y87Var = this.Z;
        handler.removeCallbacks(y87Var);
        if (z) {
            handler.post(y87Var);
        }
        this.d.getClass();
        o();
    }
}
