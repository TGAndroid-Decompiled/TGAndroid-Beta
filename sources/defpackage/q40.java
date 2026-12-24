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
public final class q40 {
    public static final bm2 H = new bm2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public o94 A;
    public byte[] B;
    public t30 C;
    public final h40 D;
    public final h40 E;
    public final Context a;
    public final File b;
    public final short c;
    public final m40 d;
    public final boolean e;
    public final a57 f;
    public final vj2 g;
    public final x30 h;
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
    public volatile n40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new g40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new g40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final j40 F = new j40(this, (byte) 0);

    public q40(k40 k40Var) {
        s();
        Context context = (Context) k40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) k40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        m40 m40Var = (m40) k40Var.d;
        this.d = m40Var;
        this.e = k40Var.a;
        this.f = (a57) k40Var.e;
        this.g = (vj2) k40Var.f;
        x30 x30Var = new x30((l40) k40Var.g);
        this.h = x30Var;
        this.D = new Runnable(this) {
            public final q40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                o94 o94Var;
                byte b = r2;
                q40 q40Var = this.b;
                switch (b) {
                    case 0:
                        if (q40Var.G == 3 && !q40Var.w) {
                            q40Var.w = true;
                            x30 x30Var2 = q40Var.h;
                            x30Var2.b("maximum duration reached: durationMs=" + q40Var.k());
                            q40Var.f.getClass();
                            q40Var.o();
                            return;
                        }
                        return;
                    default:
                        if (q40Var.G == 5 && (o94Var = q40Var.A) != null && q40Var.u) {
                            long k = o94Var.k();
                            long j = q40Var.r;
                            if (k < j || k >= q40Var.s) {
                                q40Var.A.k1(j);
                            }
                            a57 a57Var = q40Var.f;
                            q40Var.k();
                            a57Var.getClass();
                            q40Var.i.postDelayed(q40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final q40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                o94 o94Var;
                byte b = r2;
                q40 q40Var = this.b;
                switch (b) {
                    case 0:
                        if (q40Var.G == 3 && !q40Var.w) {
                            q40Var.w = true;
                            x30 x30Var2 = q40Var.h;
                            x30Var2.b("maximum duration reached: durationMs=" + q40Var.k());
                            q40Var.f.getClass();
                            q40Var.o();
                            return;
                        }
                        return;
                    default:
                        if (q40Var.G == 5 && (o94Var = q40Var.A) != null && q40Var.u) {
                            long k = o94Var.k();
                            long j = q40Var.r;
                            if (k < j || k >= q40Var.s) {
                                q40Var.A.k1(j);
                            }
                            a57 a57Var = q40Var.f;
                            q40Var.k();
                            a57Var.getClass();
                            q40Var.i.postDelayed(q40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        x30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + m40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void s() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        cub.b("AudioRecordingSession must be used on the main thread");
    }

    public static long t(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(n40 n40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (n40Var.d && !n40Var.e) {
                long j2 = n40Var.c;
                if (j > j2) {
                    n40Var.c = j;
                    this.k.execute(new f40(this, n40Var, j2, j - j2, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        s();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(o40.C(this.G)));
            h40 h40Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(h40Var);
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
        t30 t30Var = this.C;
        if (t30Var == null) {
            file = null;
        } else {
            file = (File) t30Var.b;
        }
        d40 d40Var = new d40(this, file, (byte) 0);
        try {
            this.j.execute(d40Var);
        } catch (RejectedExecutionException unused) {
            d40Var.run();
        }
    }

    public final n40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        n40 n40Var = new n40(j, f);
        synchronized (this.l) {
            this.z = n40Var;
            this.k.execute(new c40(this, n40Var, f, (byte) 1));
        }
        x30 x30Var = this.h;
        StringBuilder o = vu8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        x30Var.b(o.toString());
        return n40Var;
    }

    public final p40 e() {
        return new p40(this.G);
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
            this.h.a("fatal error in state=".concat(o40.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            r();
            l(3);
            u(9);
            n40 n40Var = this.z;
            if (n40Var != null) {
                this.k.execute(new f40(this, n40Var, exc));
            }
            MediaController mediaController = ((gv6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            zf4.e("AudioRecorderV2 failed", exc);
            xw7.f(mediaController.g1).k(xw7.o2, Integer.valueOf(mediaController.f1));
            mediaController.t(false);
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
        x30 x30Var = this.h;
        x30Var.b("finish requested: state=" + o40.C(this.G) + ", durationMs=" + k() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            u(7);
            this.n.e();
            return;
        }
        r();
        u(7);
        final n40 n40Var = this.z;
        if (n40Var == null) {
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
        final n40 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                n40 n40Var2 = n40Var;
                n40 n40Var3 = d;
                long j3 = j;
                long j4 = j2;
                q40 q40Var = q40.this;
                Handler handler = q40Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = n40Var2.b.getAbsolutePath();
                    File file = n40Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            x30 x30Var2 = q40Var.h;
                            x30Var2.b("final trim completed: source=" + n40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            q40Var.a(n40Var3, file.length());
                            handler.post(new e40(q40Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new d40(obj, th, (byte) 1));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = q40Var;
                }
            }
        });
    }

    public final void j() {
        if (this.G != 7) {
            return;
        }
        n40 n40Var = this.z;
        if (n40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        if (k < this.c) {
            x30 x30Var = this.h;
            x30Var.b("recording rejected as too short: durationMs=" + k);
            MediaController mediaController = ((gv6) this.f.b).a;
            xw7.f(mediaController.g1).k(xw7.u2, Integer.valueOf(mediaController.f1), Boolean.FALSE, Integer.valueOf((int) k));
            mediaController.t(false);
            l(2);
            u(10);
            c();
            v();
            m("too_short");
            return;
        }
        this.j.execute(new b(this, n40Var, k));
    }

    public final long k() {
        s();
        return t(this.p + this.q);
    }

    public final void l(int i) {
        String str;
        synchronized (this.l) {
            n40 n40Var = this.z;
            if (n40Var != null && n40Var.d && !n40Var.e) {
                n40Var.d = false;
                this.k.execute(new f40(this, n40Var, i));
                x30 x30Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(n40Var.a);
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
                x30Var.b(sb.toString());
            }
        }
    }

    public final void m(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = vu8.p("session summary: terminal=", str, ", durationMs=");
        p.append(t(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void n() {
        boolean z;
        a57 a57Var = this.f;
        p40 e = e();
        a57Var.getClass();
        int i = e.a;
        b40 b40Var = (b40) a57Var.c;
        int i2 = b40Var.f;
        b40Var.f = i;
        if (i != 2 && i != 3 && i != 6) {
            z = false;
        } else {
            z = true;
        }
        b40Var.g = z;
        if (i == 3) {
            if (!((b40) a57Var.c).h) {
                if (i2 == 2) {
                    MediaController mediaController = ((gv6) a57Var.b).a;
                    if (!mediaController.z1) {
                        xw7.f(mediaController.g1).k(xw7.n2, Integer.valueOf(mediaController.f1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    MediaController mediaController2 = ((gv6) a57Var.b).a;
                    mediaController2.W(true);
                    xw7.f(mediaController2.g1).k(xw7.r2, new Object[0]);
                }
            }
            b40 b40Var2 = (b40) a57Var.c;
            if (b40Var2.h && (i == 3 || i == 5)) {
                b40Var2.h = false;
                b40Var2.b.i();
            }
            b40 b40Var3 = (b40) a57Var.c;
            if (b40Var3.j && !b40Var3.h) {
                b40Var3.j = false;
                b40Var3.b.o();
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
        n40 n40Var = this.z;
        if (n40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        long k = k();
        this.r = 0L;
        this.s = k;
        this.j.execute(new c(this, n40Var, (byte) 1));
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
        o94 o94Var = this.A;
        if (o94Var != null) {
            o94Var.p0(this.F);
            this.A.g1();
            this.A = null;
        }
    }

    public final void u(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + o40.C(i2) + " -> " + o40.C(i) + ", durationMs=" + t(this.p + this.q));
        n();
    }

    public final void v() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void w(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        n40 n40Var = this.z;
        if (n40Var == null) {
            h(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = n40Var.b;
        m40 m40Var = this.d;
        x30 x30Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = n40Var;
        final d dVar = new d(file2, file, j, j2, m40Var, x30Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                x30 x30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == m40.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                x30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                x30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        x30Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            t30 t30Var = dVar2.g;
                            ((q40) t30Var.c).a((n40) t30Var.b, d);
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
        dVar.i.post(new g10(dVar, (byte) 0));
    }
}
