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
import org.telegram.utils.recorder.audio.d;
public final class e40 {
    public static final gl2 H = new gl2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public t84 A;
    public byte[] B;
    public j30 C;
    public final v30 D;
    public final v30 E;
    public final Context a;
    public final File b;
    public final short c;
    public final b40 d;
    public final boolean e;
    public final n17 f;
    public final aj2 g;
    public final n30 h;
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
    public volatile c40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new u30((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new u30((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final y30 F = new y30(this, (byte) 0);

    public e40(z30 z30Var) {
        q();
        Context context = (Context) z30Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) z30Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        b40 b40Var = (b40) z30Var.d;
        this.d = b40Var;
        this.e = z30Var.a;
        this.f = (n17) z30Var.e;
        this.g = (aj2) z30Var.f;
        n30 n30Var = new n30((a40) z30Var.g);
        this.h = n30Var;
        this.D = new Runnable(this) {
            public final e40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                t84 t84Var;
                byte b = r2;
                e40 e40Var = this.b;
                switch (b) {
                    case 0:
                        if (e40Var.G == 3 && !e40Var.w) {
                            e40Var.w = true;
                            n30 n30Var2 = e40Var.h;
                            n30Var2.b("maximum duration reached: durationMs=" + e40Var.j());
                            e40Var.f.getClass();
                            e40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (e40Var.G == 5 && (t84Var = e40Var.A) != null && e40Var.u) {
                            long k = t84Var.k();
                            long j = e40Var.r;
                            if (k < j || k >= e40Var.s) {
                                e40Var.A.k1(j);
                            }
                            n17 n17Var = e40Var.f;
                            e40Var.j();
                            n17Var.getClass();
                            e40Var.i.postDelayed(e40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final e40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                t84 t84Var;
                byte b = r2;
                e40 e40Var = this.b;
                switch (b) {
                    case 0:
                        if (e40Var.G == 3 && !e40Var.w) {
                            e40Var.w = true;
                            n30 n30Var2 = e40Var.h;
                            n30Var2.b("maximum duration reached: durationMs=" + e40Var.j());
                            e40Var.f.getClass();
                            e40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (e40Var.G == 5 && (t84Var = e40Var.A) != null && e40Var.u) {
                            long k = t84Var.k();
                            long j = e40Var.r;
                            if (k < j || k >= e40Var.s) {
                                e40Var.A.k1(j);
                            }
                            n17 n17Var = e40Var.f;
                            e40Var.j();
                            n17Var.getClass();
                            e40Var.i.postDelayed(e40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        n30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + b40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(c40 c40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (c40Var.d && !c40Var.e) {
                long j2 = c40Var.c;
                if (j > j2) {
                    c40Var.c = j;
                    this.k.execute(new s30(this, c40Var, j2, j - j2, (byte) 1));
                }
            }
        }
    }

    public final void b() {
        q();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(z00.C(this.G)));
            v30 v30Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(v30Var);
            handler.removeCallbacks(this.E);
            p();
            k(2);
            s(10);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
                return;
            }
            c();
            t();
        }
    }

    public final void c() {
        File file;
        if (this.x) {
            return;
        }
        this.x = true;
        j30 j30Var = this.C;
        if (j30Var == null) {
            file = null;
        } else {
            file = (File) j30Var.b;
        }
        w30 w30Var = new w30(this, file, (byte) 0);
        try {
            this.j.execute(w30Var);
        } catch (RejectedExecutionException unused) {
            w30Var.run();
        }
    }

    public final c40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        c40 c40Var = new c40(j, f);
        synchronized (this.l) {
            this.z = c40Var;
            this.k.execute(new aw6(this, c40Var, f, (byte) 12));
        }
        n30 n30Var = this.h;
        StringBuilder o = op8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        n30Var.b(o.toString());
        return c40Var;
    }

    public final d40 e() {
        return new d40(this.G);
    }

    public final File f() {
        File file = this.b;
        File file2 = new File(file, "audio_recording_voice_" + System.currentTimeMillis() + "_" + I.getAndIncrement() + ".ogg");
        synchronized (this.m) {
            this.m.add(file2);
        }
        return file2;
    }

    public final void g(Exception exc) {
        int i = this.G;
        if (i != 9 && i != 10 && i != 8) {
            this.h.a("fatal error in state=".concat(z00.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            p();
            k(3);
            s(9);
            c40 c40Var = this.z;
            if (c40Var != null) {
                this.k.execute(new s30(this, c40Var, exc));
            }
            MediaController mediaController = ((rr6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ve4.e("AudioRecorderV2 failed", exc);
            es7.f(mediaController.i1).k(es7.m2, Integer.valueOf(mediaController.h1));
            mediaController.t(false);
            d dVar = this.n;
            if (dVar != null) {
                dVar.e();
            } else {
                c();
                t();
            }
            l("error");
        }
    }

    public final void h() {
        q();
        int i = this.G;
        if (i != 3 && i != 5) {
            return;
        }
        n30 n30Var = this.h;
        n30Var.b("finish requested: state=" + z00.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            s(7);
            this.n.e();
            return;
        }
        p();
        s(7);
        final c40 c40Var = this.z;
        if (c40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long r = r(this.p);
        final long j = this.r;
        if (j == 0 && this.s == r) {
            i();
            return;
        }
        final long j2 = this.s;
        k(1);
        final c40 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                c40 c40Var2 = c40Var;
                c40 c40Var3 = d;
                long j3 = j;
                long j4 = j2;
                e40 e40Var = e40.this;
                Handler handler = e40Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = c40Var2.b.getAbsolutePath();
                    File file = c40Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            n30 n30Var2 = e40Var.h;
                            n30Var2.b("final trim completed: source=" + c40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            e40Var.a(c40Var3, file.length());
                            handler.post(new t30(e40Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new lg2(obj, th, (byte) 29));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = e40Var;
                }
            }
        });
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        c40 c40Var = this.z;
        if (c40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j < this.c) {
            n30 n30Var = this.h;
            n30Var.b("recording rejected as too short: durationMs=" + j);
            MediaController mediaController = ((rr6) this.f.b).a;
            es7.f(mediaController.i1).k(es7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
            mediaController.t(false);
            k(2);
            s(10);
            c();
            t();
            l("too_short");
            return;
        }
        this.j.execute(new b(this, c40Var, j));
    }

    public final long j() {
        q();
        return r(this.p + this.q);
    }

    public final void k(int i) {
        String str;
        synchronized (this.l) {
            c40 c40Var = this.z;
            if (c40Var != null && c40Var.d && !c40Var.e) {
                c40Var.d = false;
                this.k.execute(new s30(this, c40Var, i));
                n30 n30Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(c40Var.a);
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
                n30Var.b(sb.toString());
            }
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = op8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        d40 e = e();
        n17 n17Var = this.f;
        MediaController mediaController = ((rr6) n17Var.b).a;
        int i = e.a;
        r30 r30Var = (r30) n17Var.c;
        e40 e40Var = r30Var.b;
        int i2 = r30Var.f;
        r30Var.f = i;
        if (i == 3) {
            if (!r30Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        es7.f(mediaController.i1).k(es7.l2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.a0(true);
                    es7.f(mediaController.i1).k(es7.p2, new Object[0]);
                }
            }
            if (r30Var.g && (i == 3 || i == 5)) {
                r30Var.g = false;
                e40Var.h();
            }
            if (r30Var.i && !r30Var.g) {
                r30Var.i = false;
                e40Var.n();
            }
        }
    }

    public final boolean n() {
        q();
        if (this.G == 3 && this.n != null) {
            this.h.b("pause requested: durationMs=" + j());
            this.i.removeCallbacks(this.D);
            s(4);
            this.n.e();
            return true;
        }
        return false;
    }

    public final void o() {
        q();
        int i = this.G;
        if (i == 10) {
            return;
        }
        if (i != 8) {
            b();
            return;
        }
        p();
        c();
        s(10);
        l("released");
    }

    public final void p() {
        this.i.removeCallbacks(this.E);
        this.u = false;
        t84 t84Var = this.A;
        if (t84Var != null) {
            t84Var.p0(this.F);
            this.A.g1();
            this.A = null;
        }
    }

    public final void s(int i) {
        int i2 = this.G;
        if (i2 == i) {
            return;
        }
        this.G = i;
        this.h.b("state: " + z00.C(i2) + " -> " + z00.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        c40 c40Var = this.z;
        if (c40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = c40Var.b;
        b40 b40Var = this.d;
        n30 n30Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = c40Var;
        final d dVar = new d(file2, file, j, j2, b40Var, n30Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                n30 n30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == b40.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                n30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                n30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        n30Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            j30 j30Var = dVar2.g;
                            ((e40) j30Var.c).a((c40) j30Var.b, d);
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
        dVar.i.post(new u00(dVar, (byte) 0));
    }
}
