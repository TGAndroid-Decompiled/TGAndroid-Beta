package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.MediaController;
import org.telegram.utils.recorder.audio.b;
import org.telegram.utils.recorder.audio.c;
import org.telegram.utils.recorder.audio.d;
public final class j50 {
    public static final gn7 H = new Object();
    public static final AtomicLong I = new AtomicLong(1);
    public ea4 A;
    public byte[] B;
    public n40 C;
    public final a50 D;
    public final a50 E;
    public final Context a;
    public final File b;
    public final short c;
    public final f50 d;
    public final boolean e;
    public final fj2 f;
    public final v37 g;
    public final r40 h;
    public d n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public volatile g50 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new z40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new z40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final c50 F = new c50(this, (byte) 0);

    public j50(d50 d50Var) {
        s();
        Context context = (Context) d50Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) d50Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        f50 f50Var = (f50) d50Var.d;
        this.d = f50Var;
        this.e = d50Var.a;
        this.f = (fj2) d50Var.e;
        this.g = (v37) d50Var.f;
        r40 r40Var = new r40((e50) d50Var.g);
        this.h = r40Var;
        this.D = new Runnable(this) {
            public final j50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                ea4 ea4Var;
                byte b = r2;
                j50 j50Var = this.b;
                switch (b) {
                    case 0:
                        if (j50Var.G == 3 && !j50Var.w) {
                            j50Var.w = true;
                            r40 r40Var2 = j50Var.h;
                            r40Var2.b("maximum duration reached: durationMs=" + j50Var.k());
                            j50Var.f.getClass();
                            j50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (j50Var.G == 5 && (ea4Var = j50Var.A) != null && j50Var.u) {
                            long k = ea4Var.k();
                            long j = j50Var.r;
                            if (k < j || k >= j50Var.s) {
                                j50Var.A.l1(j);
                            }
                            fj2 fj2Var = j50Var.f;
                            j50Var.k();
                            fj2Var.getClass();
                            j50Var.i.postDelayed(j50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final j50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                ea4 ea4Var;
                byte b = r2;
                j50 j50Var = this.b;
                switch (b) {
                    case 0:
                        if (j50Var.G == 3 && !j50Var.w) {
                            j50Var.w = true;
                            r40 r40Var2 = j50Var.h;
                            r40Var2.b("maximum duration reached: durationMs=" + j50Var.k());
                            j50Var.f.getClass();
                            j50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (j50Var.G == 5 && (ea4Var = j50Var.A) != null && j50Var.u) {
                            long k = ea4Var.k();
                            long j = j50Var.r;
                            if (k < j || k >= j50Var.s) {
                                j50Var.A.l1(j);
                            }
                            fj2 fj2Var = j50Var.f;
                            j50Var.k();
                            fj2Var.getClass();
                            j50Var.i.postDelayed(j50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        r40Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + f50Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        vce.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(g50 g50Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (g50Var.d && !g50Var.e) {
                long j2 = g50Var.c;
                if (j > j2) {
                    g50Var.c = j;
                    this.k.execute(new y40(this, g50Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(h50.C(this.G)));
            a50 a50Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(a50Var);
            handler.removeCallbacks(this.E);
            r();
            l(2);
            u(10);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
                return;
            }
            c();
            v();
        }
    }

    public final void c() {
        File file;
        if (this.x) {
            return;
        }
        this.x = true;
        n40 n40Var = this.C;
        if (n40Var == null) {
            file = null;
        } else {
            file = (File) n40Var.b;
        }
        j20 j20Var = new j20(this, file, (byte) 1);
        try {
            this.j.execute(j20Var);
        } catch (RejectedExecutionException unused) {
            j20Var.run();
        }
    }

    public final g50 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        g50 g50Var = new g50(j, f);
        synchronized (this.l) {
            this.z = g50Var;
            this.k.execute(new w40(this, g50Var, f, (byte) 1));
        }
        r40 r40Var = this.h;
        StringBuilder o = vs8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        r40Var.b(o.toString());
        return g50Var;
    }

    public final i50 e() {
        return new i50(this.G);
    }

    public final File f() {
        File file = this.b;
        File file2 = new File(file, "audio_recording_voice_" + System.currentTimeMillis() + "_" + I.getAndIncrement() + ".ogg");
        synchronized (this.m) {
            this.m.add(file2);
        }
        return file2;
    }

    public final boolean g() {
        File file = this.b;
        if ((file.isDirectory() || file.mkdirs()) && file.canWrite()) {
            return true;
        }
        h(new IllegalStateException("Output directory is not writable: " + file));
        return false;
    }

    public final void h(Exception exc) {
        int i = this.G;
        if (i != 9 && i != 10 && i != 8) {
            this.h.a("fatal error in state=".concat(h50.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            g50 g50Var = this.z;
            if (g50Var != null) {
                this.k.execute(new y40(this, g50Var, exc));
            }
            MediaController mediaController = ((gu6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            tg4.e("AudioRecorderV2 failed", exc);
            yv7.f(mediaController.j1).k(yv7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
            } else {
                c();
                v();
            }
            m("error");
        }
    }

    public final void i() {
        s();
        int i = this.G;
        if (i != 3 && i != 5) {
            return;
        }
        r40 r40Var = this.h;
        r40Var.b("finish requested: state=" + h50.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final g50 g50Var = this.z;
        if (g50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long t = t(this.p);
        final long j = this.r;
        if (j == 0 && this.s == t) {
            j();
            return;
        }
        final long j2 = this.s;
        l(1);
        final g50 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                g50 g50Var2 = g50Var;
                g50 g50Var3 = d;
                long j3 = j;
                long j4 = j2;
                j50 j50Var = j50.this;
                Handler handler = j50Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = g50Var2.b.getAbsolutePath();
                    File file = g50Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            r40 r40Var2 = j50Var.h;
                            r40Var2.b("final trim completed: source=" + g50Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            j50Var.a(g50Var3, file.length());
                            handler.post(new x40(j50Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new j20(obj, th, (byte) 2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = j50Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        g50 g50Var = this.z;
        if (g50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            r40 r40Var = this.h;
            r40Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((gu6) this.f.b).a;
            yv7.f(mediaController.j1).k(yv7.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.s(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, g50Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            g50 g50Var = this.z;
            if (g50Var != null && g50Var.d && !g50Var.e) {
                g50Var.d = false;
                this.k.execute(new y40(this, g50Var, i));
                r40 r40Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(g50Var.a);
                sb.append(", reason=");
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            str = "null";
                        } else {
                            str = "ERROR";
                        }
                    } else {
                        str = "CANCELLED";
                    }
                } else {
                    str = "REBUILT";
                }
                sb.append(str);
                r40Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = vs8.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        fj2 fj2Var = this.f;
        i50 e = e();
        fj2Var.getClass();
        int i = e.a;
        v40 v40Var = (v40) fj2Var.c;
        int i2 = v40Var.f;
        v40Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        v40Var.g = z;
        if (i == 3) {
            if (!((v40) fj2Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((gu6) fj2Var.b).a;
                    if (!mediaController.C1) {
                        yv7.f(mediaController.j1).k(yv7.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((gu6) fj2Var.b).a;
                    mediaController2.W(true);
                    yv7.f(mediaController2.j1).k(yv7.r2, new Object[0]);
                }
            }
            v40 v40Var2 = (v40) fj2Var.c;
            if (v40Var2.h && (i == 3 || i == 5)) {
                v40Var2.h = false;
                v40Var2.b.i();
            }
            v40 v40Var3 = (v40) fj2Var.c;
            if (v40Var3.j && !v40Var3.h) {
                v40Var3.j = false;
                v40Var3.b.o();
            }
        }
    }

    public final boolean o() {
        s();
        if (this.G == 3 && this.n != null) {
            this.h.b("pause requested: durationMs=" + k());
            this.i.removeCallbacks(this.D);
            u(4);
            this.n.e();
            return true;
        }
        return false;
    }

    public final void p() {
        g50 g50Var = this.z;
        if (g50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, g50Var, (byte) 1));
    }

    public final void q() {
        s();
        int i = this.G;
        if (i == 10) {
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        r();
        c();
        u(10);
        m("released");
    }

    public final void r() {
        this.i.removeCallbacks(this.E);
        this.u = false;
        ea4 ea4Var = this.A;
        if (ea4Var != null) {
            ea4Var.p0(this.F);
            this.A.h1();
            this.A = null;
        }
    }

    public final void u(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + h50.C(i2) + " -> " + h50.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        g50 g50Var = this.z;
        if (g50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = g50Var.b;
        f50 f50Var = this.d;
        r40 r40Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = g50Var;
        final d dVar = new d(file2, file, j, j2, f50Var, r40Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                r40 r40Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == f50.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                r40Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                r40Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
                            }
                        }
                        long d = dVar2.t.d();
                        StringBuilder sb = new StringBuilder("Opus encoder started: prefix=");
                        if (file3 == null) {
                            str = "none";
                        } else {
                            str = file3.getName() + " " + dVar2.c + ".." + dVar2.d;
                        }
                        sb.append(str);
                        sb.append(", initialBytes=");
                        sb.append(d);
                        sb.append(", queuedChunks=");
                        sb.append(dVar2.m.get());
                        sb.append(", elapsedMs=");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        r40Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            n40 n40Var = dVar2.g;
                            ((j50) n40Var.c).a((g50) n40Var.b, d);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Unable to initialize native Opus recorder");
                } catch (Throwable th) {
                    if (dVar2.v == null) {
                        dVar2.f.a("encoding failed", th);
                        dVar2.v = d.a(th);
                        dVar2.n = true;
                    }
                }
            }
        });
        dVar.i.post(new u10(dVar, (byte) 0));
    }
}
