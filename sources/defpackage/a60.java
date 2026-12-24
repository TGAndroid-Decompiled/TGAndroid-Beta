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
public final class a60 {
    public static final nu7 H = new Object();
    public static final AtomicLong I = new AtomicLong(1);
    public ae4 A;
    public byte[] B;
    public e50 C;
    public final r50 D;
    public final r50 E;
    public final Context a;
    public final File b;
    public final short c;
    public final w50 d;
    public final boolean e;
    public final bm2 f;
    public final ab7 g;
    public final i50 h;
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
    public volatile x50 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new q50((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new q50((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final t50 F = new t50(this, (byte) 0);

    public a60(u50 u50Var) {
        s();
        Context context = (Context) u50Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) u50Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        w50 w50Var = (w50) u50Var.d;
        this.d = w50Var;
        this.e = u50Var.a;
        this.f = (bm2) u50Var.e;
        this.g = (ab7) u50Var.f;
        i50 i50Var = new i50((v50) u50Var.g);
        this.h = i50Var;
        this.D = new Runnable(this) {
            public final a60 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                ae4 ae4Var;
                byte b = r2;
                a60 a60Var = this.b;
                switch (b) {
                    case 0:
                        if (a60Var.G == 3 && !a60Var.w) {
                            a60Var.w = true;
                            i50 i50Var2 = a60Var.h;
                            i50Var2.b("maximum duration reached: durationMs=" + a60Var.k());
                            a60Var.f.getClass();
                            a60Var.o();
                            return;
                        }
                        return;
                    default:
                        if (a60Var.G == 5 && (ae4Var = a60Var.A) != null && a60Var.u) {
                            long k = ae4Var.k();
                            long j = a60Var.r;
                            if (k < j || k >= a60Var.s) {
                                a60Var.A.l1(j);
                            }
                            bm2 bm2Var = a60Var.f;
                            a60Var.k();
                            bm2Var.getClass();
                            a60Var.i.postDelayed(a60Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final a60 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                ae4 ae4Var;
                byte b = r2;
                a60 a60Var = this.b;
                switch (b) {
                    case 0:
                        if (a60Var.G == 3 && !a60Var.w) {
                            a60Var.w = true;
                            i50 i50Var2 = a60Var.h;
                            i50Var2.b("maximum duration reached: durationMs=" + a60Var.k());
                            a60Var.f.getClass();
                            a60Var.o();
                            return;
                        }
                        return;
                    default:
                        if (a60Var.G == 5 && (ae4Var = a60Var.A) != null && a60Var.u) {
                            long k = ae4Var.k();
                            long j = a60Var.r;
                            if (k < j || k >= a60Var.s) {
                                a60Var.A.l1(j);
                            }
                            bm2 bm2Var = a60Var.f;
                            a60Var.k();
                            bm2Var.getClass();
                            a60Var.i.postDelayed(a60Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        i50Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + w50Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        w5c.h("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(x50 x50Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (x50Var.d && !x50Var.e) {
                long j2 = x50Var.c;
                if (j > j2) {
                    x50Var.c = j;
                    this.k.execute(new p50(this, x50Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(y50.C(this.G)));
            r50 r50Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(r50Var);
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
        e50 e50Var = this.C;
        if (e50Var == null) {
            file = null;
        } else {
            file = (File) e50Var.b;
        }
        a30 a30Var = new a30(this, file, (byte) 1);
        try {
            this.j.execute(a30Var);
        } catch (RejectedExecutionException unused) {
            a30Var.run();
        }
    }

    public final x50 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        x50 x50Var = new x50(j, f);
        synchronized (this.l) {
            this.z = x50Var;
            this.k.execute(new n50(this, x50Var, f, (byte) 1));
        }
        i50 i50Var = this.h;
        StringBuilder o = j19.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        i50Var.b(o.toString());
        return x50Var;
    }

    public final z50 e() {
        return new z50(this.G);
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
            this.h.a("fatal error in state=".concat(y50.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            x50 x50Var = this.z;
            if (x50Var != null) {
                this.k.execute(new p50(this, x50Var, exc));
            }
            MediaController mediaController = ((l17) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            tk4.e("AudioRecorderV2 failed", exc);
            j38.f(mediaController.j1).k(j38.o2, Integer.valueOf(mediaController.i1));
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
        i50 i50Var = this.h;
        i50Var.b("finish requested: state=" + y50.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final x50 x50Var = this.z;
        if (x50Var == null) {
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
        final x50 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                x50 x50Var2 = x50Var;
                x50 x50Var3 = d;
                long j3 = j;
                long j4 = j2;
                a60 a60Var = a60.this;
                Handler handler = a60Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = x50Var2.b.getAbsolutePath();
                    File file = x50Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            i50 i50Var2 = a60Var.h;
                            i50Var2.b("final trim completed: source=" + x50Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            a60Var.a(x50Var3, file.length());
                            handler.post(new o50(a60Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new a30(obj, th, (byte) 2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = a60Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        x50 x50Var = this.z;
        if (x50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            i50 i50Var = this.h;
            i50Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((l17) this.f.b).a;
            j38.f(mediaController.j1).k(j38.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.s(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, x50Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            x50 x50Var = this.z;
            if (x50Var != null && x50Var.d && !x50Var.e) {
                x50Var.d = false;
                this.k.execute(new p50(this, x50Var, i));
                i50 i50Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(x50Var.a);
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
                i50Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = j19.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        bm2 bm2Var = this.f;
        z50 e = e();
        bm2Var.getClass();
        int i = e.a;
        m50 m50Var = (m50) bm2Var.c;
        int i2 = m50Var.f;
        m50Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        m50Var.g = z;
        if (i == 3) {
            if (!((m50) bm2Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((l17) bm2Var.b).a;
                    if (!mediaController.C1) {
                        j38.f(mediaController.j1).k(j38.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((l17) bm2Var.b).a;
                    mediaController2.W(true);
                    j38.f(mediaController2.j1).k(j38.r2, new Object[0]);
                }
            }
            m50 m50Var2 = (m50) bm2Var.c;
            if (m50Var2.h && (i == 3 || i == 5)) {
                m50Var2.h = false;
                m50Var2.b.i();
            }
            m50 m50Var3 = (m50) bm2Var.c;
            if (m50Var3.j && !m50Var3.h) {
                m50Var3.j = false;
                m50Var3.b.o();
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
        x50 x50Var = this.z;
        if (x50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, x50Var, (byte) 1));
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
        ae4 ae4Var = this.A;
        if (ae4Var != null) {
            ae4Var.p0(this.F);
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
        this.h.b("state: " + y50.C(i2) + " -> " + y50.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        x50 x50Var = this.z;
        if (x50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = x50Var.b;
        w50 w50Var = this.d;
        i50 i50Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = x50Var;
        final d dVar = new d(file2, file, j, j2, w50Var, i50Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                i50 i50Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == w50.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                i50Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                i50Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        i50Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            e50 e50Var = dVar2.g;
                            ((a60) e50Var.c).a((x50) e50Var.b, d);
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
        dVar.i.post(new l20(dVar, (byte) 0));
    }
}
