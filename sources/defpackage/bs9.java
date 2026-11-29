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
public final class bs9 {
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
    public volatile xr9 U;
    public volatile vq9 V;
    public volatile File W;
    public v74 X;
    public final Context a;
    public final b40 a0;
    public final ps5 b;
    public final File c;
    public final dj4 d;
    public final yr9 e;
    public final ux4 f;
    public final iq9 l;
    public final mq9 m;
    public final zr9 n;
    public final int o;
    public final wr9 p;
    public final boolean q;
    public final char r;
    public ur9 s;
    public ur9 t;
    public vr9 u;
    public wr9 v;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new y30((byte) 7));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new y30((byte) 8));
    public int b0 = 1;
    public int c0 = 1;
    public float w = 1.0f;
    public long N = 1;
    public final mr9 Y = new mr9(this, (byte) 1);
    public final pk7 Z = new pk7(this, (byte) 21);

    public bs9(sr9 sr9Var) {
        Context context;
        et8 et8Var = new et8(this, (byte) 8);
        this.a0 = new b40(this, (byte) 1);
        v();
        Context context2 = sr9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        ps5 ps5Var = sr9Var.b;
        this.b = ps5Var;
        File file = sr9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.s = sr9Var.d;
        zr9 zr9Var = sr9Var.e;
        this.n = zr9Var;
        int i = sr9Var.h;
        this.o = i;
        vr9 vr9Var = sr9Var.f;
        wr9 wr9Var = sr9Var.g;
        this.p = wr9Var;
        this.r = (char) 60000;
        boolean z = sr9Var.i;
        boolean z2 = sr9Var.j;
        this.q = z2;
        this.d = sr9Var.k;
        this.e = sr9Var.l;
        this.f = sr9Var.m;
        mq9 mq9Var = new mq9();
        this.m = mq9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) zr9Var.a);
        sb.append("x");
        ht2.w(sb, zr9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(vr9Var);
        sb.append(", fps=");
        sb.append((int) wr9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.s);
        sb.append(", maxDurationMs=60000");
        mq9Var.b(sb.toString());
        this.l = new iq9(context, ps5Var, zr9Var, i, vr9Var, wr9Var, z, mq9Var, et8Var);
    }

    public static long f(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static void v() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        okb.g("RoundVideoSession must be used from the main thread");
    }

    public final boolean a() {
        v();
        int i = this.b0;
        if (i != 10 && i != 8) {
            this.m.b("cancel requested: state=".concat(mk9.A(this.b0)));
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
            xr9 xr9Var = this.U;
            if (xr9Var != null && xr9Var.e && !z) {
                return false;
            }
            this.I = true;
            if (xr9Var != null && !xr9Var.d) {
                xr9Var.d = true;
                mq9 mq9Var = this.m;
                mq9Var.b("output generation invalidated: id=" + xr9Var.a + ", reason=" + mk9.z(i) + ", availableSize=" + xr9Var.c);
                this.k.execute(new lr9(this, xr9Var, i, (byte) 0));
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
            xr9 xr9Var = new xr9(j, d);
            this.U = xr9Var;
            this.V = new vq9(d, this.n.a, z, this.q, this.m, new va8(this, xr9Var, (byte) 26));
            mq9 mq9Var = this.m;
            mq9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + d.getName());
            this.k.execute(new bd8(this, xr9Var, d, (byte) 26));
        }
    }

    public final File d(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                bh.f(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            bh.f(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void e() {
        this.x = false;
        iq9 iq9Var = this.l;
        iq9Var.T(0.0f);
        iq9Var.S(false);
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
            this.m.a("fatal error in state=".concat(mk9.A(this.b0)), exc);
            if (b(4, false)) {
                e();
                t();
                this.i.removeCallbacks(this.Y);
                xr9 xr9Var = this.U;
                if (xr9Var != null) {
                    this.k.execute(new lr9(this, xr9Var, exc));
                }
                x(9);
                m("error");
                r rVar = (r) this.d.b;
                rVar.x();
                fd4.g(exc, true);
                inb inbVar = rVar.U;
                if (inbVar != null) {
                    inbVar.d(true);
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
                        op7.f(rVar.h).k(op7.m2, Integer.valueOf(rVar.n));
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
        mr9 mr9Var = new mr9(this, (byte) 0);
        ExecutorService executorService = this.j;
        executorService.execute(mr9Var);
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

    public final void k(xr9 xr9Var, int i) {
        synchronized (this.g) {
            if (!xr9Var.d && !xr9Var.e) {
                xr9Var.d = true;
                mq9 mq9Var = this.m;
                mq9Var.b("output generation invalidated: id=" + xr9Var.a + ", reason=" + mk9.z(i) + ", availableSize=" + xr9Var.c);
                this.k.execute(new lr9(this, xr9Var, i, (byte) 1));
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
        xr9 xr9Var = this.U;
        mq9 mq9Var = this.m;
        StringBuilder p = um8.p("session summary: terminal=", str, ", state=");
        p.append(mk9.A(this.b0));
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
        if (xr9Var == null) {
            j = 0;
        } else {
            j = xr9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (xr9Var != null) {
            j2 = xr9Var.c;
        }
        p.append(j2);
        mq9Var.b(p.toString());
    }

    public final void n() {
        ur9 ur9Var = this.s;
        ur9 ur9Var2 = this.t;
        tr9 tr9Var = new tr9(ur9Var, ur9Var2, this.c0, this.w);
        r rVar = (r) this.d.b;
        rVar.T = tr9Var;
        if (ur9Var2 != null) {
            zkd.i.b(ur9Var2);
        }
        rVar.z();
    }

    public final void o() {
        int i;
        int i2 = this.b0;
        long j = this.J;
        boolean z = this.A;
        as9 as9Var = new as9(i2, j, this.K, this.r, z, this.z, this.x);
        r rVar = (r) this.d.b;
        as9 as9Var2 = rVar.S;
        int i3 = rVar.h;
        if (as9Var2 == null) {
            i = 0;
        } else {
            i = as9Var2.a;
        }
        rVar.S = as9Var;
        if (i == 3 && i2 != 3) {
            rVar.t(true);
        }
        rVar.x0 = Math.max(rVar.x0, j);
        if (i2 != 3) {
            rVar.setRecordingUiFrameClockActive(false);
            rVar.x.setProgress(((float) j) / as9Var.d);
        } else {
            if (!rVar.F0) {
                rVar.F0 = true;
                op7.e().k(op7.j1, 512);
            }
            rVar.o();
            rVar.setRecordingUiFrameClockActive(true);
            rVar.B();
            if (!rVar.i0) {
                rVar.i0 = true;
                op7.f(i3).k(op7.l2, Integer.valueOf(rVar.n), Boolean.FALSE);
            } else if (rVar.j0) {
                rVar.j0 = false;
                op7.f(i3).k(op7.p2, new Object[0]);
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
            hm.c3(new ms5(rVar, (byte) 1));
        }
        if (z && rVar.getWindowVisibility() != 0) {
            hm.c3(new ms5(rVar, (byte) 2));
        }
    }

    public final void p() {
        v74 v74Var;
        v();
        if (this.b0 == 5 && (v74Var = this.X) != null) {
            v74Var.V(false);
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
        v74 v74Var;
        v();
        if (this.b0 == 5 && (v74Var = this.X) != null) {
            long k = v74Var.k();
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
        v74 v74Var = this.X;
        if (v74Var == null) {
            return;
        }
        v74Var.p0(this.a0);
        v74 v74Var2 = this.X;
        v74Var2.y1();
        ps5 ps5Var = this.b;
        if (ps5Var != null && ps5Var == v74Var2.X) {
            v74Var2.y1();
            v74Var2.i1();
            v74Var2.q1(null);
            v74Var2.f1(0, 0);
        }
        this.X.g1();
        this.X = null;
    }

    public final void u(File file, int i, long j, long j2, boolean z, int i2) {
        long nanoTime = System.nanoTime();
        mq9 mq9Var = this.m;
        StringBuilder o = um8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(mk9.z(i2));
        mq9Var.b(o.toString());
        g();
        k(this.U, i2);
        c(z);
        g();
        vq9 vq9Var = this.V;
        int i3 = i;
        short s = this.n.a;
        int i4 = this.o;
        if (i3 <= 0) {
            i3 = this.p.a;
        }
        kr9 a = g1f.a(file, vq9Var, j, j2, z, new jr9(s, i4, i3));
        this.V.g();
        long h = this.V.h();
        mq9 mq9Var2 = this.m;
        StringBuilder o2 = um8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append(a.c);
        o2.append(", size=");
        o2.append(this.V.a.length());
        o2.append(", elapsedMs=");
        o2.append(f(nanoTime));
        mq9Var2.b(o2.toString());
        g();
        this.k.execute(new qr9(this, this.U, this.V.a, h, z));
    }

    public final void w(boolean z) {
        if (this.y != z) {
            this.y = z;
            ux4 ux4Var = this.f;
            if (ux4Var != null) {
                ((r) ux4Var.b).setScreenFlashEnabled(z);
            }
        }
    }

    public final void x(int i) {
        int i2 = this.b0;
        this.b0 = i;
        this.m.b("state: " + mk9.A(i2) + " -> " + mk9.A(i) + ", durationMs=" + j());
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
        pk7 pk7Var = this.Z;
        handler.removeCallbacks(pk7Var);
        if (z) {
            handler.post(pk7Var);
        }
        this.d.getClass();
        o();
    }
}
