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
public final class e50 {
    public static final fk7 H = new fk7((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public e84 A;
    public byte[] B;
    public i40 C;
    public final v40 D;
    public final v40 E;
    public final Context a;
    public final File b;
    public final short c;
    public final a50 d;
    public final boolean e;
    public final uh2 f;
    public final e17 g;
    public final m40 h;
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
    public volatile b50 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new u40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new u40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final x40 F = new x40(this, (byte) 0);

    public e50(y40 y40Var) {
        s();
        Context context = (Context) y40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) y40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        a50 a50Var = (a50) y40Var.d;
        this.d = a50Var;
        this.e = y40Var.a;
        this.f = (uh2) y40Var.e;
        this.g = (e17) y40Var.f;
        m40 m40Var = new m40((z40) y40Var.g);
        this.h = m40Var;
        this.D = new Runnable(this) {
            public final e50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e84 e84Var;
                byte b = r2;
                e50 e50Var = this.b;
                switch (b) {
                    case 0:
                        if (e50Var.G == 3 && !e50Var.w) {
                            e50Var.w = true;
                            m40 m40Var2 = e50Var.h;
                            m40Var2.b("maximum duration reached: durationMs=" + e50Var.k());
                            e50Var.f.getClass();
                            e50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (e50Var.G == 5 && (e84Var = e50Var.A) != null && e50Var.u) {
                            long k = e84Var.k();
                            long j = e50Var.r;
                            if (k < j || k >= e50Var.s) {
                                e50Var.A.l1(j);
                            }
                            uh2 uh2Var = e50Var.f;
                            e50Var.k();
                            uh2Var.getClass();
                            e50Var.i.postDelayed(e50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final e50 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                e84 e84Var;
                byte b = r2;
                e50 e50Var = this.b;
                switch (b) {
                    case 0:
                        if (e50Var.G == 3 && !e50Var.w) {
                            e50Var.w = true;
                            m40 m40Var2 = e50Var.h;
                            m40Var2.b("maximum duration reached: durationMs=" + e50Var.k());
                            e50Var.f.getClass();
                            e50Var.o();
                            return;
                        }
                        return;
                    default:
                        if (e50Var.G == 5 && (e84Var = e50Var.A) != null && e50Var.u) {
                            long k = e84Var.k();
                            long j = e50Var.r;
                            if (k < j || k >= e50Var.s) {
                                e50Var.A.l1(j);
                            }
                            uh2 uh2Var = e50Var.f;
                            e50Var.k();
                            uh2Var.getClass();
                            e50Var.i.postDelayed(e50Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        m40Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + a50Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        une.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(b50 b50Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (b50Var.d && !b50Var.e) {
                long j2 = b50Var.c;
                if (j > j2) {
                    b50Var.c = j;
                    this.k.execute(new t40(this, b50Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(c50.C(this.G)));
            v40 v40Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(v40Var);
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
        i40 i40Var = this.C;
        if (i40Var == null) {
            file = null;
        } else {
            file = (File) i40Var.b;
        }
        e20 e20Var = new e20(this, file, (byte) 1);
        try {
            this.j.execute(e20Var);
        } catch (RejectedExecutionException unused) {
            e20Var.run();
        }
    }

    public final b50 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        b50 b50Var = new b50(j, f);
        synchronized (this.l) {
            this.z = b50Var;
            this.k.execute(new r40(this, b50Var, f, (byte) 1));
        }
        m40 m40Var = this.h;
        StringBuilder o = qp8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        m40Var.b(o.toString());
        return b50Var;
    }

    public final d50 e() {
        return new d50(this.G);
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
            this.h.a("fatal error in state=".concat(c50.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            b50 b50Var = this.z;
            if (b50Var != null) {
                this.k.execute(new t40(this, b50Var, exc));
            }
            MediaController mediaController = ((pr6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            qe4.e("AudioRecorderV2 failed", exc);
            ws7.f(mediaController.j1).k(ws7.o2, Integer.valueOf(mediaController.i1));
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
        m40 m40Var = this.h;
        m40Var.b("finish requested: state=" + c50.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final b50 b50Var = this.z;
        if (b50Var == null) {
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
        final b50 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                b50 b50Var2 = b50Var;
                b50 b50Var3 = d;
                long j3 = j;
                long j4 = j2;
                e50 e50Var = e50.this;
                Handler handler = e50Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = b50Var2.b.getAbsolutePath();
                    File file = b50Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            m40 m40Var2 = e50Var.h;
                            m40Var2.b("final trim completed: source=" + b50Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            e50Var.a(b50Var3, file.length());
                            handler.post(new s40(e50Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new e20(obj, th, (byte) 2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = e50Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        b50 b50Var = this.z;
        if (b50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            m40 m40Var = this.h;
            m40Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((pr6) this.f.b).a;
            ws7.f(mediaController.j1).k(ws7.u2, Integer.valueOf(mediaController.i1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.s(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, b50Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            b50 b50Var = this.z;
            if (b50Var != null && b50Var.d && !b50Var.e) {
                b50Var.d = false;
                this.k.execute(new t40(this, b50Var, i));
                m40 m40Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(b50Var.a);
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
                m40Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = qp8.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        uh2 uh2Var = this.f;
        d50 e = e();
        uh2Var.getClass();
        int i = e.a;
        q40 q40Var = (q40) uh2Var.c;
        int i2 = q40Var.f;
        q40Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        q40Var.g = z;
        if (i == 3) {
            if (!((q40) uh2Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((pr6) uh2Var.b).a;
                    if (!mediaController.C1) {
                        ws7.f(mediaController.j1).k(ws7.n2, Integer.valueOf(mediaController.i1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((pr6) uh2Var.b).a;
                    mediaController2.W(true);
                    ws7.f(mediaController2.j1).k(ws7.r2, new Object[0]);
                }
            }
            q40 q40Var2 = (q40) uh2Var.c;
            if (q40Var2.h && (i == 3 || i == 5)) {
                q40Var2.h = false;
                q40Var2.b.i();
            }
            q40 q40Var3 = (q40) uh2Var.c;
            if (q40Var3.j && !q40Var3.h) {
                q40Var3.j = false;
                q40Var3.b.o();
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
        b50 b50Var = this.z;
        if (b50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, b50Var, (byte) 1));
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
        e84 e84Var = this.A;
        if (e84Var != null) {
            e84Var.p0(this.F);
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
        this.h.b("state: " + c50.C(i2) + " -> " + c50.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        b50 b50Var = this.z;
        if (b50Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = b50Var.b;
        a50 a50Var = this.d;
        m40 m40Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = b50Var;
        final d dVar = new d(file2, file, j, j2, a50Var, m40Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                m40 m40Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == a50.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                m40Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                m40Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        m40Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            i40 i40Var = dVar2.g;
                            ((e50) i40Var.c).a((b50) i40Var.b, d);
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
        dVar.i.post(new p10(dVar, (byte) 0));
    }
}
