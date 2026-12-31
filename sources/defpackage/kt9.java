package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class kt9 {
    public static kv4 n0;
    public boolean A;
    public et9 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public long N;
    public long O;
    public final ArrayList P;
    public final ArrayList Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int X;
    public int Y;
    public int Z;
    public final Context a;
    public boolean a0;
    public final iu5 b;
    public volatile ht9 b0;
    public final File c;
    public volatile ds9 c0;
    public final lh3 d;
    public volatile File d0;
    public final ere e;
    public e84 e0;
    public final cu5 f;
    public final vs9 f0;
    public final js6 g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final x40 k0;
    public final jr9 l;
    public int l0;
    public final or9 m;
    public int m0;
    public final i40 n;
    public final mr9 o;
    public final it9 p;
    public final int q;
    public final gt9 r;
    public final boolean s;
    public final char t;
    public et9 u;
    public et9 v;
    public ft9 w;
    public gt9 x;
    public float y;
    public boolean z;
    public final Object g = new Object();
    public final Matrix h = new Matrix();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new u40((byte) 8));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new u40((byte) 9));

    public kt9(ct9 ct9Var) {
        Context context;
        i40 i40Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.c = (byte) 0;
        this.m = obj;
        this.l0 = 1;
        this.m0 = 1;
        this.y = 1.0f;
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.U = 1L;
        this.f0 = new vs9(this, (byte) 1);
        this.g0 = new js6(this, (byte) 26);
        g88 g88Var = new g88(this, (byte) 19);
        this.k0 = new x40(this, (byte) 1);
        E();
        Context context2 = ct9Var.a;
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext == null) {
            context = context2;
        } else {
            context = applicationContext;
        }
        this.a = context;
        iu5 iu5Var = ct9Var.b;
        this.b = iu5Var;
        File file = ct9Var.c;
        this.c = file == null ? context.getCacheDir() : file;
        this.u = ct9Var.d;
        it9 it9Var = ct9Var.e;
        this.p = it9Var;
        int i = ct9Var.h;
        this.q = i;
        ft9 ft9Var = ct9Var.f;
        gt9 gt9Var = ct9Var.g;
        this.r = gt9Var;
        this.t = (char) 60000;
        boolean z = ct9Var.i;
        boolean z2 = ct9Var.j;
        this.s = z2;
        this.d = ct9Var.l;
        this.e = ct9Var.m;
        this.f = ct9Var.n;
        mr9 mr9Var = new mr9();
        this.o = mr9Var;
        StringBuilder sb = new StringBuilder("session created: device=");
        sb.append(Build.MANUFACTURER);
        sb.append(" ");
        sb.append(Build.MODEL);
        sb.append(", sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(", output=");
        sb.append((int) it9Var.a);
        sb.append("x");
        os2.w(sb, it9Var.a, ", bitrate=", i, ", cameraMode=");
        sb.append(ft9Var);
        sb.append(", fps=");
        sb.append((int) gt9Var.a);
        sb.append(", composition=");
        sb.append(z);
        sb.append(", appendOnlyOutput=");
        sb.append(z2);
        sb.append(", facing=");
        sb.append(this.u);
        sb.append(", maxDurationMs=60000");
        mr9Var.b(sb.toString());
        jr9 jr9Var = new jr9(context, iu5Var, it9Var, i, ft9Var, gt9Var, z, mr9Var, g88Var);
        this.l = jr9Var;
        if (ct9Var.k) {
            i40Var = new i40((byte) 3);
        } else {
            i40Var = null;
        }
        this.n = i40Var;
        if (i40Var != null) {
            jr9Var.q1 = obj;
            jr9Var.r1 = i40Var;
        }
    }

    public static void E() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        une.b("RoundVideoSession must be used from the main thread");
    }

    public static long i(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public final void A() {
        E();
        int i = this.l0;
        if (i == 10) {
            if (!this.K) {
                m();
            }
        } else if (i == 7) {
            if (this.L) {
                return;
            }
            this.L = true;
            this.o.b("release deferred: output is still finishing");
            h();
            B();
        } else if (i != 8) {
            b();
        } else {
            h();
            B();
            this.l.O();
            this.K = true;
            F(10);
            t("released");
            H();
        }
    }

    public final void B() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        e84 e84Var = this.e0;
        if (e84Var == null) {
            return;
        }
        e84Var.p0(this.k0);
        this.e0.T0(this.b);
        this.e0.h1();
        this.e0 = null;
    }

    public final void C() {
        this.i.removeCallbacks(this.g0);
        this.E = false;
        e84 e84Var = this.e0;
        if (e84Var == null) {
            return;
        }
        this.e0 = null;
        e84Var.p0(this.k0);
        e84Var.V(false);
        iu5 iu5Var = this.b;
        kv4 kv4Var = new kv4(iu5Var, e84Var, (byte) 11);
        kv4 kv4Var2 = n0;
        if (kv4Var2 != null) {
            kv4Var2.run();
        }
        n0 = kv4Var;
        iu5Var.postDelayed(kv4Var, 1500L);
    }

    public final void D(File file, ds9 ds9Var, long j, long j2, boolean z, int i) {
        long nanoTime = System.nanoTime();
        mr9 mr9Var = this.o;
        StringBuilder o = qp8.o(j, "final range remux started: range=", "..");
        o.append(j2);
        o.append(", includeAudio=");
        o.append(z);
        o.append(", reason=");
        o.append(dd8.A(i));
        mr9Var.b(o.toString());
        k();
        p(this.b0, i);
        e(z);
        k();
        wa3 a = i8i.a(file, this.c0, j, j2, z, j(ds9Var));
        this.c0.g();
        i40 i40Var = this.n;
        if (i40Var != null) {
            i40Var.d(a.a * 1000, 1000 * j2);
        }
        long h = this.c0.h();
        mr9 mr9Var2 = this.o;
        StringBuilder o2 = qp8.o(h, "final range remux completed: durationMs=", ", requestedDurationMs=");
        o2.append(j2 - j);
        o2.append(", actualStartMs=");
        o2.append(a.a);
        o2.append(", mode=");
        o2.append((String) a.c);
        o2.append(", size=");
        o2.append(this.c0.a.length());
        o2.append(", elapsedMs=");
        o2.append(i(nanoTime));
        mr9Var2.b(o2.toString());
        k();
        d(this.b0, this.c0.a, h, z);
    }

    public final void F(int i) {
        int i2 = this.l0;
        this.l0 = i;
        this.o.b("state: " + dd8.B(i2) + " -> " + dd8.B(i) + ", durationMs=" + o());
        v();
    }

    public final void G(float f) {
        E();
        if (this.l0 == 3 && !this.D) {
            this.l.X(Math.max(0.0f, Math.min(1.0f, f)));
        }
    }

    public final void H() {
        this.i.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
        arrayList.clear();
        this.Q.clear();
        this.R = 0L;
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void I() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt9.I():void");
    }

    public final void J(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        Handler handler = this.i;
        js6 js6Var = this.g0;
        handler.removeCallbacks(js6Var);
        if (z) {
            handler.post(js6Var);
        }
        this.d.getClass();
        v();
    }

    public final void a() {
        et9 et9Var;
        boolean z;
        boolean z2;
        boolean z3;
        et9 et9Var2 = et9.b;
        jr9 jr9Var = this.l;
        if (this.B != null && jr9Var.n0 && !jr9Var.m0) {
            et9Var = this.B;
        } else {
            et9Var = this.v;
        }
        boolean z4 = true;
        if (this.z && this.m0 != 1) {
            z = true;
        } else {
            z = false;
        }
        this.o.b("flash applied: enabled=" + z + ", target=" + et9Var + ", active=" + this.v + ", type=" + dd8.z(this.m0));
        if (z && et9Var == et9.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.C != z2) {
            this.C = z2;
            cu5 cu5Var = this.f;
            if (cu5Var != null) {
                s.b(cu5Var.a, z2);
            }
        }
        if (z && et9Var == et9Var2 && et9Var == this.v) {
            z3 = true;
        } else {
            z3 = false;
        }
        Handler handler = jr9Var.n;
        if (jr9Var.V && handler != null) {
            handler.post(new yq9(jr9Var, z3, (byte) 1));
        }
        if (!z || et9Var != et9Var2 || et9Var == this.v) {
            z4 = false;
        }
        Handler handler2 = jr9Var.n;
        if (jr9Var.V && handler2 != null) {
            handler2.post(new yq9(jr9Var, z4, (byte) 0));
        }
    }

    public final boolean b() {
        E();
        int i = this.l0;
        if (i != 10 && i != 8) {
            this.o.b("cancel requested: state=".concat(dd8.B(this.l0)));
            c(3, true);
            h();
            C();
            F(10);
            if (!this.J && !this.l.b0()) {
                m();
                return true;
            }
            this.J = true;
            this.H = true;
            return true;
        }
        return false;
    }

    public final boolean c(int i, boolean z) {
        synchronized (this.g) {
            ht9 ht9Var = this.b0;
            if (ht9Var != null && ht9Var.e && !z) {
                return false;
            }
            this.M = true;
            if (ht9Var != null && !ht9Var.d) {
                ht9Var.d = true;
                mr9 mr9Var = this.o;
                mr9Var.b("output generation invalidated: id=" + ht9Var.a + ", reason=" + dd8.A(i) + ", availableSize=" + ht9Var.c);
                this.k.execute(new us9(this, ht9Var, i, (byte) 0));
            }
            return true;
        }
    }

    public final void d(ht9 ht9Var, File file, long j, boolean z) {
        tad b;
        int j2 = this.c0.j();
        int i = this.c0.i();
        i40 i40Var = this.n;
        if (i40Var == null) {
            b = null;
        } else {
            b = i40Var.b(j2, i);
        }
        this.k.execute(new xs9(this, ht9Var, file, j, z, j2, i, b));
    }

    public final void e(boolean z) {
        synchronized (this.g) {
            k();
            File g = g("round_video_");
            long j = this.U;
            this.U = 1 + j;
            ht9 ht9Var = new ht9(j, g);
            this.b0 = ht9Var;
            this.c0 = new ds9(g, this.p.a, z, this.s, this.o, new zs9(this, ht9Var, (byte) 0));
            i40 i40Var = this.n;
            if (i40Var != null) {
                i40Var.i();
                this.c0.g = this.n;
            }
            mr9 mr9Var = this.o;
            mr9Var.b("output generation started: id=" + j + ", includeAudio=" + z + ", file=" + g.getName());
            this.k.execute(new yy8(this, ht9Var, g, (byte) 15));
        }
    }

    public final void f() {
        try {
            File g = g("round_video_preview_");
            this.d0 = g;
            this.V = System.nanoTime();
            mr9 mr9Var = this.o;
            mr9Var.b("preview snapshot started: file=" + g.getName());
            this.j.execute(new yy8(this, this.c0, g, (byte) 16));
        } catch (IOException e) {
            l(e);
        }
    }

    public final File g(String str) {
        File file = this.c;
        if (file.exists()) {
            if (!file.isDirectory()) {
                fz.c(file, "Round-video output path is not a directory: ");
                return null;
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            fz.c(file, "Cannot create round-video output directory: ");
            return null;
        }
        return File.createTempFile(str, ".mp4", file);
    }

    public final void h() {
        this.z = false;
        jr9 jr9Var = this.l;
        jr9Var.X(0.0f);
        this.A = false;
        Handler handler = jr9Var.n;
        if (jr9Var.V && handler != null) {
            handler.post(new yq9(jr9Var, false, (byte) 1));
        }
        Handler handler2 = jr9Var.n;
        if (jr9Var.V && handler2 != null) {
            handler2.post(new yq9(jr9Var, false, (byte) 0));
        }
        if (this.C) {
            this.C = false;
            cu5 cu5Var = this.f;
            if (cu5Var != null) {
                s.b(cu5Var.a, false);
            }
        }
    }

    public final rs9 j(ds9 ds9Var) {
        byte b;
        synchronized (ds9Var) {
            b = ds9Var.u;
        }
        int j = ds9Var.j();
        int i = ds9Var.i();
        short s = this.p.a;
        int i2 = this.q;
        if (i > s) {
            i2 = (i2 * 3) / 2;
        }
        if (b <= 0) {
            b = this.r.a;
        }
        return new rs9(j, i, i2, b);
    }

    public final void k() {
        if (!this.M) {
            return;
        }
        qf6.o("Round-video operation was cancelled");
    }

    public final void l(Exception exc) {
        int i = this.l0;
        if (i != 9 && i != 10) {
            this.o.a("fatal error in state=".concat(dd8.B(this.l0)), exc);
            if (c(4, false)) {
                h();
                B();
                this.i.removeCallbacks(this.f0);
                ht9 ht9Var = this.b0;
                if (ht9Var != null) {
                    this.k.execute(new us9(this, ht9Var, exc));
                }
                F(9);
                t("error");
                s sVar = (s) this.d.b;
                sVar.S();
                qe4.g(exc, true);
                ere ereVar = sVar.d0;
                if (ereVar != null) {
                    ereVar.d(true);
                }
                sVar.d0 = null;
                if (sVar.h0) {
                    sVar.h0 = false;
                    sVar.W = null;
                } else {
                    MediaController.x().W(false);
                    if (sVar.l0) {
                        sVar.H(6);
                    } else {
                        ws7.f(sVar.n).k(ws7.o2, Integer.valueOf(sVar.r));
                    }
                    sVar.Q(false);
                }
                if (!this.J && !this.l.b0()) {
                    m();
                    return;
                }
                this.J = true;
                this.H = true;
            }
        }
    }

    public final void m() {
        if (this.K) {
            return;
        }
        this.K = true;
        t("cancelled");
        this.j.execute(new vs9(this, (byte) 0));
        this.l.O();
        H();
    }

    public final ArrayList n(long j) {
        Bitmap copy;
        E();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        if (size != 0 && j > 0) {
            Bitmap[] bitmapArr = new Bitmap[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                long j2 = ((1000 * j) * i2) / size;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= size) {
                        break;
                    }
                    ArrayList arrayList3 = this.Q;
                    if (Math.abs(((Long) arrayList3.get(i3)).longValue() - j2) > Math.abs(((Long) arrayList3.get(i)).longValue() - j2)) {
                        break;
                    }
                    i = i3;
                }
                if (bitmapArr[i] == null) {
                    Bitmap bitmap = (Bitmap) arrayList2.get(i);
                    if (bitmap.isRecycled()) {
                        copy = null;
                    } else {
                        copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    }
                    bitmapArr[i] = copy;
                    if (copy == null) {
                        for (int i4 = 0; i4 < size; i4++) {
                            Bitmap bitmap2 = bitmapArr[i4];
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                        }
                        arrayList.clear();
                        return arrayList;
                    }
                    copy.setHasAlpha(false);
                }
                arrayList.add(bitmapArr[i]);
            }
        }
        return arrayList;
    }

    public final long o() {
        E();
        if (this.l0 != 3) {
            return this.N;
        }
        return Math.min(this.t, (SystemClock.elapsedRealtime() + this.N) - this.O);
    }

    public final void p(ht9 ht9Var, int i) {
        synchronized (this.g) {
            if (!ht9Var.d && !ht9Var.e) {
                ht9Var.d = true;
                mr9 mr9Var = this.o;
                mr9Var.b("output generation invalidated: id=" + ht9Var.a + ", reason=" + dd8.A(i) + ", availableSize=" + ht9Var.c);
                this.k.execute(new us9(this, ht9Var, i, (byte) 1));
            }
        }
    }

    public final boolean q() {
        zr9 zr9Var = this.l.v;
        if (zr9Var != null) {
            if ((((zr9Var.z0 != 0 && zr9Var.N0) || zr9Var.d0 != 0) && zr9Var.b2 >= 2) || SystemClock.elapsedRealtimeNanos() < zr9Var.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean r() {
        int i = this.l0;
        if (i != 7 && i != 8 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        long j = this.W;
        if (j <= 0) {
            j = this.N;
        }
        if (j <= this.t && this.S <= 0 && this.T + 10 >= j) {
            return false;
        }
        return true;
    }

    public final void t(String str) {
        long j;
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ht9 ht9Var = this.b0;
        mr9 mr9Var = this.o;
        StringBuilder p = qp8.p("session summary: terminal=", str, ", state=");
        p.append(dd8.B(this.l0));
        p.append(", durationMs=");
        p.append(o());
        p.append(", pauses=");
        p.append(this.X);
        p.append(", resumes=");
        p.append(this.Y);
        p.append(", cameraSwitches=");
        p.append(this.Z);
        p.append(", facing=");
        p.append(this.v);
        p.append(", cameraMode=");
        p.append(this.w);
        p.append(", generation=");
        long j2 = 0;
        if (ht9Var == null) {
            j = 0;
        } else {
            j = ht9Var.a;
        }
        p.append(j);
        p.append(", availableSize=");
        if (ht9Var != null) {
            j2 = ht9Var.c;
        }
        p.append(j2);
        mr9Var.b(p.toString());
    }

    public final void u() {
        et9 et9Var = this.u;
        et9 et9Var2 = this.v;
        int i = this.m0;
        float f = this.y;
        dt9 dt9Var = new dt9(et9Var, et9Var2, i, f);
        s sVar = (s) this.d.b;
        sVar.c0 = dt9Var;
        sVar.d2.setMaxRatio(Math.min(10.0f, f));
        if (et9Var2 != null) {
            vqg.g.b(et9Var2);
        }
        if (sVar.y()) {
            sVar.b0();
        }
        sVar.a0();
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt9.v():void");
    }

    public final void w() {
        e84 e84Var;
        E();
        if (this.l0 == 5 && (e84Var = this.e0) != null) {
            e84Var.V(false);
            J(false);
            this.e0.k();
            this.d.getClass();
        }
    }

    public final void x() {
        E();
        if (this.l0 != 3) {
            return;
        }
        this.N = o();
        this.X++;
        this.o.b("pause requested: durationMs=" + this.N);
        h();
        this.i.removeCallbacks(this.f0);
        F(4);
        boolean b0 = this.l.b0();
        this.J = b0;
        if (!b0) {
            l(new IllegalStateException("Unable to stop the camera segment"));
        }
    }

    public final boolean y() {
        E();
        int i = this.l0;
        if (i != 2 && i != 6) {
            return false;
        }
        this.o.b("pause requested while starting: state=".concat(dd8.B(this.l0)));
        this.I = true;
        return true;
    }

    public final void z() {
        e84 e84Var;
        E();
        if (this.l0 == 5 && (e84Var = this.e0) != null) {
            long k = e84Var.k();
            long j = this.S;
            if (k < j || k >= this.T) {
                this.e0.l1(j);
            }
            this.e0.V(true);
            J(true);
        }
    }
}
