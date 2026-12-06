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
public final class k40 {
    public static final ll2 H = new ll2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public x84 A;
    public byte[] B;
    public p30 C;
    public final b40 D;
    public final b40 E;
    public final Context a;
    public final File b;
    public final short c;
    public final h40 d;
    public final boolean e;
    public final e27 f;
    public final fj2 g;
    public final t30 h;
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
    public volatile i40 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new a40((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new a40((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final e40 F = new e40(this, (byte) 0);

    public k40(f40 f40Var) {
        q();
        Context context = (Context) f40Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) f40Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        h40 h40Var = (h40) f40Var.d;
        this.d = h40Var;
        this.e = f40Var.a;
        this.f = (e27) f40Var.e;
        this.g = (fj2) f40Var.f;
        t30 t30Var = new t30((g40) f40Var.g);
        this.h = t30Var;
        this.D = new Runnable(this) {
            public final k40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                x84 x84Var;
                byte b = r2;
                k40 k40Var = this.b;
                switch (b) {
                    case 0:
                        if (k40Var.G == 3 && !k40Var.w) {
                            k40Var.w = true;
                            t30 t30Var2 = k40Var.h;
                            t30Var2.b("maximum duration reached: durationMs=" + k40Var.j());
                            k40Var.f.getClass();
                            k40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (k40Var.G == 5 && (x84Var = k40Var.A) != null && k40Var.u) {
                            long k = x84Var.k();
                            long j = k40Var.r;
                            if (k < j || k >= k40Var.s) {
                                k40Var.A.k1(j);
                            }
                            e27 e27Var = k40Var.f;
                            k40Var.j();
                            e27Var.getClass();
                            k40Var.i.postDelayed(k40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final k40 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                x84 x84Var;
                byte b = r2;
                k40 k40Var = this.b;
                switch (b) {
                    case 0:
                        if (k40Var.G == 3 && !k40Var.w) {
                            k40Var.w = true;
                            t30 t30Var2 = k40Var.h;
                            t30Var2.b("maximum duration reached: durationMs=" + k40Var.j());
                            k40Var.f.getClass();
                            k40Var.n();
                            return;
                        }
                        return;
                    default:
                        if (k40Var.G == 5 && (x84Var = k40Var.A) != null && k40Var.u) {
                            long k = x84Var.k();
                            long j = k40Var.r;
                            if (k < j || k >= k40Var.s) {
                                k40Var.A.k1(j);
                            }
                            e27 e27Var = k40Var.f;
                            k40Var.j();
                            e27Var.getClass();
                            k40Var.i.postDelayed(k40Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        t30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + h40Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        fpb.c("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(i40 i40Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (i40Var.d && !i40Var.e) {
                long j2 = i40Var.c;
                if (j > j2) {
                    i40Var.c = j;
                    this.k.execute(new y30(this, i40Var, j2, j - j2, (byte) 1));
                }
            }
        }
    }

    public final void b() {
        q();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(f10.C(this.G)));
            b40 b40Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(b40Var);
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
        p30 p30Var = this.C;
        if (p30Var == null) {
            file = null;
        } else {
            file = (File) p30Var.b;
        }
        c40 c40Var = new c40(this, file, (byte) 0);
        try {
            this.j.execute(c40Var);
        } catch (RejectedExecutionException unused) {
            c40Var.run();
        }
    }

    public final i40 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        i40 i40Var = new i40(j, f);
        synchronized (this.l) {
            this.z = i40Var;
            this.k.execute(new rw6(this, i40Var, f, (byte) 12));
        }
        t30 t30Var = this.h;
        StringBuilder o = er8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        t30Var.b(o.toString());
        return i40Var;
    }

    public final j40 e() {
        return new j40(this.G);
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
            this.h.a("fatal error in state=".concat(f10.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            p();
            k(3);
            s(9);
            i40 i40Var = this.z;
            if (i40Var != null) {
                this.k.execute(new y30(this, i40Var, exc));
            }
            MediaController mediaController = ((is6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            if4.e("AudioRecorderV2 failed", exc);
            yt7.f(mediaController.i1).k(yt7.o2, Integer.valueOf(mediaController.h1));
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
        t30 t30Var = this.h;
        t30Var.b("finish requested: state=" + f10.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            s(7);
            this.n.e();
            return;
        }
        p();
        s(7);
        final i40 i40Var = this.z;
        if (i40Var == null) {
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
        final i40 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                i40 i40Var2 = i40Var;
                i40 i40Var3 = d;
                long j3 = j;
                long j4 = j2;
                k40 k40Var = k40.this;
                Handler handler = k40Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = i40Var2.b.getAbsolutePath();
                    File file = i40Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            t30 t30Var2 = k40Var.h;
                            t30Var2.b("final trim completed: source=" + i40Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            k40Var.a(i40Var3, file.length());
                            handler.post(new z30(k40Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new qg2(obj, th, (byte) 29));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = k40Var;
                }
            }
        });
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        i40 i40Var = this.z;
        if (i40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j < this.c) {
            t30 t30Var = this.h;
            t30Var.b("recording rejected as too short: durationMs=" + j);
            MediaController mediaController = ((is6) this.f.b).a;
            yt7.f(mediaController.i1).k(yt7.u2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
            mediaController.u(false);
            k(2);
            s(10);
            c();
            t();
            l("too_short");
            return;
        }
        this.j.execute(new b(this, i40Var, j));
    }

    public final long j() {
        q();
        return r(this.p + this.q);
    }

    public final void k(int i) {
        String str;
        synchronized (this.l) {
            i40 i40Var = this.z;
            if (i40Var != null && i40Var.d && !i40Var.e) {
                i40Var.d = false;
                this.k.execute(new y30(this, i40Var, i));
                t30 t30Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(i40Var.a);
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
                t30Var.b(sb.toString());
            }
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = er8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        j40 e = e();
        e27 e27Var = this.f;
        MediaController mediaController = ((is6) e27Var.b).a;
        int i = e.a;
        x30 x30Var = (x30) e27Var.c;
        k40 k40Var = x30Var.b;
        int i2 = x30Var.f;
        x30Var.f = i;
        if (i == 3) {
            if (!x30Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        yt7.f(mediaController.i1).k(yt7.n2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.b0(true);
                    yt7.f(mediaController.i1).k(yt7.r2, new Object[0]);
                }
            }
            if (x30Var.g && (i == 3 || i == 5)) {
                x30Var.g = false;
                k40Var.h();
            }
            if (x30Var.i && !x30Var.g) {
                x30Var.i = false;
                k40Var.n();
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
        x84 x84Var = this.A;
        if (x84Var != null) {
            x84Var.p0(this.F);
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
        this.h.b("state: " + f10.C(i2) + " -> " + f10.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        i40 i40Var = this.z;
        if (i40Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = i40Var.b;
        h40 h40Var = this.d;
        t30 t30Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = i40Var;
        final d dVar = new d(file2, file, j, j2, h40Var, t30Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                t30 t30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == h40.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                t30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                t30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        t30Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            p30 p30Var = dVar2.g;
                            ((k40) p30Var.c).a((i40) p30Var.b, d);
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
        dVar.i.post(new a10(dVar, (byte) 0));
    }
}
