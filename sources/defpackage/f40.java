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
public final class f40 {
    public static final gl2 H = new gl2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public t84 A;
    public byte[] B;
    public k30 C;
    public final w30 D;
    public final w30 E;
    public final Context a;
    public final File b;
    public final short c;
    public final c40 d;
    public final boolean e;
    public final y17 f;
    public final aj2 g;
    public final o30 h;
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
    public volatile d40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new v30((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new v30((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final z30 F = new z30(this, (byte) 0);

    public f40(a40 a40Var) {
        q();
        Context context = (Context) a40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) a40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        c40 c40Var = (c40) a40Var.d;
        this.d = c40Var;
        this.e = a40Var.a;
        this.f = (y17) a40Var.e;
        this.g = (aj2) a40Var.f;
        o30 o30Var = new o30((b40) a40Var.g);
        this.h = o30Var;
        this.D = new Runnable(this) {
            public final f40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                t84 t84Var;
                byte b = r2;
                f40 f40Var = this.b;
                switch (b) {
                    case 0:
                        if (f40Var.G == 3 && !f40Var.w) {
                            f40Var.w = true;
                            o30 o30Var2 = f40Var.h;
                            o30Var2.b("maximum duration reached: durationMs=" + f40Var.j());
                            f40Var.f.getClass();
                            f40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (f40Var.G == 5 && (t84Var = f40Var.A) != null && f40Var.u) {
                            long k = t84Var.k();
                            long j = f40Var.r;
                            if (k < j || k >= f40Var.s) {
                                f40Var.A.k1(j);
                            }
                            y17 y17Var = f40Var.f;
                            f40Var.j();
                            y17Var.getClass();
                            f40Var.i.postDelayed(f40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final f40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                t84 t84Var;
                byte b = r2;
                f40 f40Var = this.b;
                switch (b) {
                    case 0:
                        if (f40Var.G == 3 && !f40Var.w) {
                            f40Var.w = true;
                            o30 o30Var2 = f40Var.h;
                            o30Var2.b("maximum duration reached: durationMs=" + f40Var.j());
                            f40Var.f.getClass();
                            f40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (f40Var.G == 5 && (t84Var = f40Var.A) != null && f40Var.u) {
                            long k = t84Var.k();
                            long j = f40Var.r;
                            if (k < j || k >= f40Var.s) {
                                f40Var.A.k1(j);
                            }
                            y17 y17Var = f40Var.f;
                            f40Var.j();
                            y17Var.getClass();
                            f40Var.i.postDelayed(f40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        o30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + c40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xob.c("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(d40 d40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (d40Var.d && !d40Var.e) {
                long j2 = d40Var.c;
                if (j > j2) {
                    d40Var.c = j;
                    this.k.execute(new t30(this, d40Var, j2, j - j2, (byte) 1));
                }
            }
        }
    }

    public final void b() {
        q();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(a10.C(this.G)));
            w30 w30Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(w30Var);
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
        k30 k30Var = this.C;
        if (k30Var == null) {
            file = null;
        } else {
            file = (File) k30Var.b;
        }
        x30 x30Var = new x30(this, file, (byte) 0);
        try {
            this.j.execute(x30Var);
        } catch (RejectedExecutionException unused) {
            x30Var.run();
        }
    }

    public final d40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        d40 d40Var = new d40(j, f);
        synchronized (this.l) {
            this.z = d40Var;
            this.k.execute(new lw6(this, d40Var, f, (byte) 12));
        }
        o30 o30Var = this.h;
        StringBuilder o = xq8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        o30Var.b(o.toString());
        return d40Var;
    }

    public final e40 e() {
        return new e40(this.G);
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
            this.h.a("fatal error in state=".concat(a10.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            p();
            k(3);
            s(9);
            d40 d40Var = this.z;
            if (d40Var != null) {
                this.k.execute(new t30(this, d40Var, exc));
            }
            MediaController mediaController = ((cs6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ef4.e("AudioRecorderV2 failed", exc);
            rt7.f(mediaController.i1).k(rt7.o2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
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
        o30 o30Var = this.h;
        o30Var.b("finish requested: state=" + a10.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            s(7);
            this.n.e();
            return;
        }
        p();
        s(7);
        final d40 d40Var = this.z;
        if (d40Var == null) {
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
        final d40 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                d40 d40Var2 = d40Var;
                d40 d40Var3 = d;
                long j3 = j;
                long j4 = j2;
                f40 f40Var = f40.this;
                Handler handler = f40Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = d40Var2.b.getAbsolutePath();
                    File file = d40Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            o30 o30Var2 = f40Var.h;
                            o30Var2.b("final trim completed: source=" + d40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            f40Var.a(d40Var3, file.length());
                            handler.post(new u30(f40Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new lg2(obj, th, (byte) 29));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = f40Var;
                }
            }
        });
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        d40 d40Var = this.z;
        if (d40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j < this.c) {
            o30 o30Var = this.h;
            o30Var.b("recording rejected as too short: durationMs=" + j);
            MediaController mediaController = ((cs6) this.f.b).a;
            rt7.f(mediaController.i1).k(rt7.u2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
            mediaController.u(false);
            k(2);
            s(10);
            c();
            t();
            l("too_short");
            return;
        }
        this.j.execute(new b(this, d40Var, j));
    }

    public final long j() {
        q();
        return r(this.p + this.q);
    }

    public final void k(int i) {
        String str;
        synchronized (this.l) {
            d40 d40Var = this.z;
            if (d40Var != null && d40Var.d && !d40Var.e) {
                d40Var.d = false;
                this.k.execute(new t30(this, d40Var, i));
                o30 o30Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(d40Var.a);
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
                o30Var.b(sb.toString());
            }
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = xq8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        e40 e = e();
        y17 y17Var = this.f;
        MediaController mediaController = ((cs6) y17Var.b).a;
        int i = e.a;
        s30 s30Var = (s30) y17Var.c;
        f40 f40Var = s30Var.b;
        int i2 = s30Var.f;
        s30Var.f = i;
        if (i == 3) {
            if (!s30Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        rt7.f(mediaController.i1).k(rt7.n2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.b0(true);
                    rt7.f(mediaController.i1).k(rt7.r2, new Object[0]);
                }
            }
            if (s30Var.g && (i == 3 || i == 5)) {
                s30Var.g = false;
                f40Var.h();
            }
            if (s30Var.i && !s30Var.g) {
                s30Var.i = false;
                f40Var.n();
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
        this.h.b("state: " + a10.C(i2) + " -> " + a10.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        d40 d40Var = this.z;
        if (d40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = d40Var.b;
        c40 c40Var = this.d;
        o30 o30Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = d40Var;
        final d dVar = new d(file2, file, j, j2, c40Var, o30Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                o30 o30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == c40.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                o30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                o30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        o30Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            k30 k30Var = dVar2.g;
                            ((f40) k30Var.c).a((d40) k30Var.b, d);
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
        dVar.i.post(new v00(dVar, (byte) 0));
    }
}
