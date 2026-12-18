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
public final class a50 {
    public static final bt7 H = new Object();
    public static final AtomicLong I = new AtomicLong(1);
    public vc4 A;
    public byte[] B;
    public d40 C;
    public final r40 D;
    public final r40 E;
    public final Context a;
    public final File b;
    public final short c;
    public final w40 d;
    public final boolean e;
    public final o97 f;
    public final yk2 g;
    public final h40 h;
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
    public volatile x40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final t40 F = new t40(this, (byte) 0);

    public a50(u40 u40Var) {
        s();
        Context context = (Context) u40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) u40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        w40 w40Var = (w40) u40Var.d;
        this.d = w40Var;
        this.e = u40Var.a;
        this.f = (o97) u40Var.e;
        this.g = (yk2) u40Var.f;
        h40 h40Var = new h40((v40) u40Var.g);
        this.h = h40Var;
        this.D = new Runnable(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                vc4 vc4Var;
                byte b = r2;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        if (a50Var.G == 3 && !a50Var.w) {
                            a50Var.w = true;
                            h40 h40Var2 = a50Var.h;
                            h40Var2.b("maximum duration reached: durationMs=" + a50Var.k());
                            a50Var.f.getClass();
                            a50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (a50Var.G == 5 && (vc4Var = a50Var.A) != null && a50Var.u) {
                            long k = vc4Var.k();
                            long j = a50Var.r;
                            if (k < j || k >= a50Var.s) {
                                a50Var.A.l1(j);
                            }
                            o97 o97Var = a50Var.f;
                            a50Var.k();
                            o97Var.getClass();
                            a50Var.i.postDelayed(a50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final a50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                vc4 vc4Var;
                byte b = r2;
                a50 a50Var = this.b;
                switch (b) {
                    case 0:
                        if (a50Var.G == 3 && !a50Var.w) {
                            a50Var.w = true;
                            h40 h40Var2 = a50Var.h;
                            h40Var2.b("maximum duration reached: durationMs=" + a50Var.k());
                            a50Var.f.getClass();
                            a50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (a50Var.G == 5 && (vc4Var = a50Var.A) != null && a50Var.u) {
                            long k = vc4Var.k();
                            long j = a50Var.r;
                            if (k < j || k >= a50Var.s) {
                                a50Var.A.l1(j);
                            }
                            o97 o97Var = a50Var.f;
                            a50Var.k();
                            o97Var.getClass();
                            a50Var.i.postDelayed(a50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        h40Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + w40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wzb.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(x40 x40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (x40Var.d && !x40Var.e) {
                long j2 = x40Var.c;
                if (j > j2) {
                    x40Var.c = j;
                    this.k.execute(new p40(this, x40Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(y40.C(this.G)));
            r40 r40Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(r40Var);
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
        d40 d40Var = this.C;
        if (d40Var == null) {
            file = null;
        } else {
            file = (File) d40Var.b;
        }
        n40 n40Var = new n40(this, file, (byte) 0);
        try {
            this.j.execute(n40Var);
        } catch (RejectedExecutionException unused) {
            n40Var.run();
        }
    }

    public final x40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        x40 x40Var = new x40(j, f);
        synchronized (this.l) {
            this.z = x40Var;
            this.k.execute(new m40(this, x40Var, f, (byte) 1));
        }
        h40 h40Var = this.h;
        StringBuilder o = wz8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        h40Var.b(o.toString());
        return x40Var;
    }

    public final z40 e() {
        return new z40(this.G);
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
            this.h.a("fatal error in state=".concat(y40.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            x40 x40Var = this.z;
            if (x40Var != null) {
                this.k.execute(new p40(this, x40Var, exc));
            }
            MediaController mediaController = ((a07) this.f.a).a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            pj4.e("AudioRecorderV2 failed", exc);
            v18.f(mediaController.j1).k(v18.o2, Integer.valueOf(mediaController.i1));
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
        h40 h40Var = this.h;
        h40Var.b("finish requested: state=" + y40.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final x40 x40Var = this.z;
        if (x40Var == null) {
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
        final x40 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                x40 x40Var2 = x40Var;
                x40 x40Var3 = d;
                long j3 = j;
                long j4 = j2;
                a50 a50Var = a50.this;
                Handler handler = a50Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = x40Var2.b.getAbsolutePath();
                    File file = x40Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            h40 h40Var2 = a50Var.h;
                            h40Var2.b("final trim completed: source=" + x40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            a50Var.a(x40Var3, file.length());
                            handler.post(new o40(a50Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new n40(obj, th, (byte) 1));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = a50Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        x40 x40Var = this.z;
        if (x40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            h40 h40Var = this.h;
            h40Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((a07) this.f.a).a;
            v18.f(mediaController.j1).k(v18.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.s(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, x40Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            x40 x40Var = this.z;
            if (x40Var != null && x40Var.d && !x40Var.e) {
                x40Var.d = false;
                this.k.execute(new p40(this, x40Var, i));
                h40 h40Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(x40Var.a);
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
                h40Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = wz8.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        o97 o97Var = this.f;
        z40 e = e();
        o97Var.getClass();
        int i = e.a;
        l40 l40Var = (l40) o97Var.b;
        int i2 = l40Var.f;
        l40Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        l40Var.g = z;
        if (i == 3) {
            if (!((l40) o97Var.b).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((a07) o97Var.a).a;
                    if (!mediaController.C1) {
                        v18.f(mediaController.j1).k(v18.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((a07) o97Var.a).a;
                    mediaController2.W(true);
                    v18.f(mediaController2.j1).k(v18.r2, new Object[0]);
                }
            }
            l40 l40Var2 = (l40) o97Var.b;
            if (l40Var2.h && (i == 3 || i == 5)) {
                l40Var2.h = false;
                l40Var2.b.i();
            }
            l40 l40Var3 = (l40) o97Var.b;
            if (l40Var3.j && !l40Var3.h) {
                l40Var3.j = false;
                l40Var3.b.o();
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
        x40 x40Var = this.z;
        if (x40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, x40Var, (byte) 1));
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
        vc4 vc4Var = this.A;
        if (vc4Var != null) {
            vc4Var.p0(this.F);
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
        this.h.b("state: " + y40.C(i2) + " -> " + y40.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        x40 x40Var = this.z;
        if (x40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = x40Var.b;
        w40 w40Var = this.d;
        h40 h40Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = x40Var;
        final d dVar = new d(file2, file, j, j2, w40Var, h40Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                h40 h40Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == w40.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                h40Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                h40Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        h40Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            d40 d40Var = dVar2.g;
                            ((a50) d40Var.c).a((x40) d40Var.b, d);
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
        dVar.i.post(new l10(dVar, (byte) 0));
    }
}
