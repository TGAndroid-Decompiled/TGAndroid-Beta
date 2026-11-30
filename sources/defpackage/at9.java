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
public final class at9 {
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
    public volatile ws9 U;
    public volatile tr9 V;
    public volatile File W;
    public d74 X;
    public final Context a;
    public final b30 a0;
    public final xs5 b;
    public final File c;
    public final bj4 d;
    public final xs9 e;
    public final n25 f;
    public final gr9 l;
    public final kr9 m;
    public final ys9 n;
    public final int o;
    public final vs9 p;
    public final boolean q;
    public final char r;
    public ts9 s;
    public ts9 t;
    public us9 u;
    public vs9 v;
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
    public final ls9 Y = new ls9(this, (byte) 1);
    public final wk7 Z = new wk7(this, (byte) 21);

    public at9(rs9 rs9Var) {
        Context context;
        du8 du8Var = new du8(this, (byte) 8);
        this.a0 = new b30(this, (byte) 1);
        v();
        Context context2 = rs9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        xs5 xs5Var = rs9Var.b;
        this.b = xs5Var;
        File file = rs9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = rs9Var.d;
        ys9 ys9Var = rs9Var.e;
        this.n = ys9Var;
        int i = rs9Var.h;
        this.o = i;
        us9 us9Var = rs9Var.f;
        vs9 vs9Var = rs9Var.g;
        this.p = vs9Var;
        this.r = (char) 60000;
        boolean z = rs9Var.i;
        boolean z2 = rs9Var.j;
        this.q = z2;
        this.d = rs9Var.k;
        this.e = rs9Var.l;
        this.f = rs9Var.m;
        kr9 kr9Var = new kr9();
        this.m = kr9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) ys9Var.a);
        sb.append("x");
        ls2.v(sb, ys9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(us9Var);
        sb.append(", fps=");
        sb.append((int) vs9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        kr9Var.b(sb.toString());
        this.l = new gr9(context, xs5Var, ys9Var, i, us9Var, vs9Var, z, kr9Var, du8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        llb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(jl9.A(this.b0)));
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
            ws9 ws9Var = this.U;
            if (ws9Var != null && ws9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (ws9Var != null && !ws9Var.d) {
                ws9Var.d = true;
                kr9 kr9Var = this.m;
                kr9Var.b("output generation invalidated: id=" + ws9Var.a + ", reason=" + jl9.z(i) + ", availableSize=" + ws9Var.c);
                this.k.execute(new ks9(this, ws9Var, i, (byte) 0));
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
            ws9 ws9Var = new ws9(j, d);
            this.U = ws9Var;
            this.V = new tr9(d, this.n.a, z, this.q, this.m, new rb8(this, ws9Var, (byte) 26));
            kr9 kr9Var = this.m;
            kr9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new oq9(this, ws9Var, d, (byte) 2));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                bg.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            bg.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        gr9 gr9Var = this.l;
        gr9Var.T(0.0f);
        gr9Var.S(false);
        w(false);
    }

    public final void g() {
        if (!this.I) {
            return;
        }
        js3.e("Round-video operation was cancelled");
    }

    public final void h(Exception exc) {
        int i = this.b0;
        if (i != 9 && i != 10) {
            this.m.a("fatal error in state=".concat(jl9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                ws9 ws9Var = this.U;
                if (ws9Var != null) {
                    this.k.execute(new ks9(this, ws9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                ed4.g(exc, true);
                eob eobVar = rVar.U;
                if (eobVar != null) {
                    eobVar.d(true);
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
                        lq7.f(rVar.h).k(lq7.m2, Integer.valueOf(rVar.n));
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
        ls9 ls9Var = new ls9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(ls9Var);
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

    public final void k(ws9 ws9Var, int i) {
        synchronized (this.g) {
            if (!ws9Var.d && !ws9Var.e) {
                ws9Var.d = true;
                kr9 kr9Var = this.m;
                kr9Var.b("output generation invalidated: id=" + ws9Var.a + ", reason=" + jl9.z(i) + ", availableSize=" + ws9Var.c);
                this.k.execute(new ks9(this, ws9Var, i, (byte) 1));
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
        ws9 ws9Var = this.U;
        kr9 kr9Var = this.m;
        StringBuilder p = tn8.p("session summary: terminal=", str, ", state=");
        p.append(jl9.A(this.b0));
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
        if (ws9Var == null) {
            j = 0;
        } else {
            j = ws9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (ws9Var != null) {
            j2 = ws9Var.c;
        }
        p.append(j2);
        kr9Var.b(p.toString());
    }

    public final void n() {
        ts9 ts9Var = this.s;
        ts9 ts9Var2 = this.t;
        ss9 ss9Var = new ss9(ts9Var, ts9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = ss9Var;
        if (ts9Var2 != null) {
            gmd.i.b(ts9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        zs9 zs9Var = new zs9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        zs9 zs9Var2 = rVar.S;
        int i3 = rVar.h;
        if (zs9Var2 == null) {
            i = 0;
        } else {
            i = zs9Var2.a;
        }
        rVar.S = zs9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / zs9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                lq7.e().k(lq7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                lq7.f(i3).k(lq7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                lq7.f(i3).k(lq7.p2, new Object[0]);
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
            hl.d3(new us5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            hl.d3(new us5(rVar, (byte) 2));
        }
    }

    public final void p() {
        d74 d74Var;
        v();
        if (this.b0 == 5 && (d74Var = this.X) != null) {
            d74Var.V(false);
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
        d74 d74Var;
        v();
        if (this.b0 == 5 && (d74Var = this.X) != null) {
            long k = d74Var.k();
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
        d74 d74Var = this.X;
        if (d74Var == null) {
            return;
        }
        d74Var.p0(this.a0);
        d74 d74Var2 = this.X;
        d74Var2.y1();
        xs5 xs5Var = this.b;
        if (xs5Var != null && xs5Var == d74Var2.X) {
            d74Var2.y1();
            d74Var2.i1();
            d74Var2.q1(null);
            d74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        kr9 kr9Var = this.m;
        StringBuilder o = tn8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(jl9.z(i2));
        kr9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        tr9 tr9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        js9 a = q2f.a(file, tr9Var, j, j2, z, new is9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        kr9 kr9Var2 = this.m;
        StringBuilder o2 = tn8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        kr9Var2.b(o2.toString());
        g();
        this.k.execute(new ps9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            n25 n25Var = this.f;
            if (n25Var != null) {
                ((r) n25Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + jl9.A(i2) + " -> " + jl9.A(i) + ", durationMs=" + j());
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
        wk7 wk7Var = this.Z;
        handler.removeCallbacks(wk7Var);
        if (z) {
            handler.post(wk7Var);
        }
        this.d.getClass();
        o();
    }
}
