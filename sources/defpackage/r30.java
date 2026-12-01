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
public final class r30 {
    public static final tk2 H = new tk2((byte) 14);
    public static final AtomicLong I = new AtomicLong(1);
    public z74 A;
    public byte[] B;
    public w20 C;
    public final i30 D;
    public final i30 E;
    public final Context a;
    public final File b;
    public final short c;
    public final o30 d;
    public final boolean e;
    public final u07 f;
    public final ni2 g;
    public final a30 h;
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
    public volatile p30 z;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final ExecutorService j = Executors.newSingleThreadExecutor(new h30((byte) 0));
    public final ExecutorService k = Executors.newSingleThreadExecutor(new h30((byte) 1));
    public final Object l = new Object();
    public final ArrayList m = new ArrayList();
    public int G = 1;
    public long t = 1;
    public final l30 F = new l30(this, (byte) 0);

    public r30(m30 m30Var) {
        q();
        Context context = (Context) m30Var.b;
        Context applicationContext = context.getApplicationContext();
        context = applicationContext != null ? applicationContext : context;
        this.a = context;
        File file = (File) m30Var.c;
        this.b = file == null ? context.getCacheDir() : file;
        this.c = (short) 700;
        o30 o30Var = (o30) m30Var.d;
        this.d = o30Var;
        this.e = m30Var.a;
        this.f = (u07) m30Var.e;
        this.g = (ni2) m30Var.f;
        a30 a30Var = new a30((n30) m30Var.g);
        this.h = a30Var;
        this.D = new Runnable(this) {
            public final r30 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                z74 z74Var;
                byte b = r2;
                r30 r30Var = this.b;
                switch (b) {
                    case 0:
                        if (r30Var.G == 3 && !r30Var.w) {
                            r30Var.w = true;
                            a30 a30Var2 = r30Var.h;
                            a30Var2.b("maximum duration reached: durationMs=" + r30Var.j());
                            r30Var.f.getClass();
                            r30Var.n();
                            return;
                        }
                        return;
                    default:
                        if (r30Var.G == 5 && (z74Var = r30Var.A) != null && r30Var.u) {
                            long k = z74Var.k();
                            long j = r30Var.r;
                            if (k < j || k >= r30Var.s) {
                                r30Var.A.k1(j);
                            }
                            u07 u07Var = r30Var.f;
                            r30Var.j();
                            u07Var.getClass();
                            r30Var.i.postDelayed(r30Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        this.E = new Runnable(this) {
            public final r30 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                z74 z74Var;
                byte b = r2;
                r30 r30Var = this.b;
                switch (b) {
                    case 0:
                        if (r30Var.G == 3 && !r30Var.w) {
                            r30Var.w = true;
                            a30 a30Var2 = r30Var.h;
                            a30Var2.b("maximum duration reached: durationMs=" + r30Var.j());
                            r30Var.f.getClass();
                            r30Var.n();
                            return;
                        }
                        return;
                    default:
                        if (r30Var.G == 5 && (z74Var = r30Var.A) != null && r30Var.u) {
                            long k = z74Var.k();
                            long j = r30Var.r;
                            if (k < j || k >= r30Var.s) {
                                r30Var.A.k1(j);
                            }
                            u07 u07Var = r30Var.f;
                            r30Var.j();
                            u07Var.getClass();
                            r30Var.i.postDelayed(r30Var.E, 32L);
                            return;
                        }
                        return;
                }
            }
        };
        a30Var.b("session created: device=" + Build.MANUFACTURER + " " + Build.MODEL + ", sdk=" + Build.VERSION.SDK_INT + ", sampleRate=48000, noiseSuppression=" + o30Var + ", minimumDurationMs=700, maximumDurationMs=0");
    }

    public static void q() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qmb.g("AudioRecordingSession must be used on the main thread");
    }

    public static long r(long j) {
        return (j * 1000) / 48000;
    }

    public final void a(p30 p30Var, long j) {
        if (j <= 0) {
            return;
        }
        synchronized (this.l) {
            if (p30Var.d && !p30Var.e) {
                long j2 = p30Var.c;
                if (j > j2) {
                    p30Var.c = j;
                    this.k.execute(new f30(this, p30Var, j2, j - j2, (byte) 1));
                }
            }
        }
    }

    public final void b() {
        q();
        int i = this.G;
        if (i != 10 && i != 8) {
            this.h.b("cancel requested: state=".concat(m00.C(this.G)));
            i30 i30Var = this.D;
            Handler handler = this.i;
            handler.removeCallbacks(i30Var);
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
        w20 w20Var = this.C;
        if (w20Var == null) {
            file = null;
        } else {
            file = (File) w20Var.b;
        }
        j30 j30Var = new j30(this, file, (byte) 0);
        try {
            this.j.execute(j30Var);
        } catch (RejectedExecutionException unused) {
            j30Var.run();
        }
    }

    public final p30 d() {
        File f = f();
        long j = this.t;
        this.t = 1 + j;
        p30 p30Var = new p30(j, f);
        synchronized (this.l) {
            this.z = p30Var;
            this.k.execute(new hv6(this, p30Var, f, (byte) 12));
        }
        a30 a30Var = this.h;
        StringBuilder o = yo8.o(j, "output generation started: id=", ", file=");
        o.append(f.getName());
        a30Var.b(o.toString());
        return p30Var;
    }

    public final q30 e() {
        return new q30(this.G);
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
            this.h.a("fatal error in state=".concat(m00.C(this.G)), exc);
            Handler handler = this.i;
            handler.removeCallbacks(this.D);
            handler.removeCallbacks(this.E);
            p();
            k(3);
            s(9);
            p30 p30Var = this.z;
            if (p30Var != null) {
                this.k.execute(new f30(this, p30Var, exc));
            }
            MediaController mediaController = ((yq6) this.f.b).a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ae4.e("AudioRecorderV2 failed", exc);
            nr7.f(mediaController.i1).k(nr7.m2, Integer.valueOf(mediaController.h1));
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
        a30 a30Var = this.h;
        a30Var.b("finish requested: state=" + m00.C(this.G) + ", durationMs=" + j() + ", trim=" + this.r + ".." + this.s);
        if (this.G == 3) {
            this.v = true;
            this.i.removeCallbacks(this.D);
            s(7);
            this.n.e();
            return;
        }
        p();
        s(7);
        final p30 p30Var = this.z;
        if (p30Var == null) {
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
        final p30 d = d();
        this.j.execute(new Runnable() {
            @Override
            public final void run() {
                Object obj;
                p30 p30Var2 = p30Var;
                p30 p30Var3 = d;
                long j3 = j;
                long j4 = j2;
                r30 r30Var = r30.this;
                Handler handler = r30Var.i;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String absolutePath = p30Var2.b.getAbsolutePath();
                    File file = p30Var3.b;
                    obj = file.getAbsolutePath();
                    try {
                        if (AudioRecorderNative.b(absolutePath, obj, j3, j4)) {
                            a30 a30Var2 = r30Var.h;
                            a30Var2.b("final trim completed: source=" + p30Var2.b.getName() + ", output=" + file.getName() + ", trim=" + j3 + ".." + j4 + ", bytes=" + file.length() + ", elapsedMs=" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                            r30Var.a(p30Var3, file.length());
                            handler.post(new g30(r30Var, j4, j3, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("Unable to trim final Opus output");
                    } catch (Throwable th) {
                        th = th;
                        handler.post(new yf2(obj, th, (byte) 29));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = r30Var;
                }
            }
        });
    }

    public final void i() {
        if (this.G != 7) {
            return;
        }
        p30 p30Var = this.z;
        if (p30Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        long j = j();
        if (j < this.c) {
            a30 a30Var = this.h;
            a30Var.b("recording rejected as too short: durationMs=" + j);
            MediaController mediaController = ((yq6) this.f.b).a;
            nr7.f(mediaController.i1).k(nr7.s2, Integer.valueOf(mediaController.h1), Boolean.FALSE, Integer.valueOf((int) j));
            mediaController.u(false);
            k(2);
            s(10);
            c();
            t();
            l("too_short");
            return;
        }
        this.j.execute(new b(this, p30Var, j));
    }

    public final long j() {
        q();
        return r(this.p + this.q);
    }

    public final void k(int i) {
        String str;
        synchronized (this.l) {
            p30 p30Var = this.z;
            if (p30Var != null && p30Var.d && !p30Var.e) {
                p30Var.d = false;
                this.k.execute(new f30(this, p30Var, i));
                a30 a30Var = this.h;
                StringBuilder sb = new StringBuilder("output generation invalidated: id=");
                sb.append(p30Var.a);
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
                a30Var.b(sb.toString());
            }
        }
    }

    public final void l(String str) {
        if (this.y) {
            return;
        }
        this.y = true;
        StringBuilder p = yo8.p("session summary: terminal=", str, ", durationMs=");
        p.append(r(this.p + this.q));
        p.append(", generations=");
        p.append(this.t - 1);
        this.h.b(p.toString());
    }

    public final void m() {
        q30 e = e();
        u07 u07Var = this.f;
        MediaController mediaController = ((yq6) u07Var.b).a;
        int i = e.a;
        e30 e30Var = (e30) u07Var.c;
        r30 r30Var = e30Var.b;
        int i2 = e30Var.f;
        e30Var.f = i;
        if (i == 3) {
            if (!e30Var.g) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = MediaController.W1;
                    if (!mediaController.J1) {
                        nr7.f(mediaController.i1).k(nr7.l2, Integer.valueOf(mediaController.h1), Boolean.TRUE);
                    }
                } else if (i2 == 6) {
                    mediaController.b0(true);
                    nr7.f(mediaController.i1).k(nr7.p2, new Object[0]);
                }
            }
            if (e30Var.g && (i == 3 || i == 5)) {
                e30Var.g = false;
                r30Var.h();
            }
            if (e30Var.i && !e30Var.g) {
                e30Var.i = false;
                r30Var.n();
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
        z74 z74Var = this.A;
        if (z74Var != null) {
            z74Var.p0(this.F);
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
        this.h.b("state: " + m00.C(i2) + " -> " + m00.C(i) + ", durationMs=" + r(this.p + this.q));
        m();
    }

    public final void t() {
        this.j.shutdown();
        this.k.shutdown();
    }

    public final void u(long j, long j2, File file) {
        long j3 = this.o + 1;
        this.o = j3;
        p30 p30Var = this.z;
        if (p30Var == null) {
            g(new IllegalStateException("Output generation is missing"));
            return;
        }
        File file2 = p30Var.b;
        o30 o30Var = this.d;
        a30 a30Var = this.h;
        ?? obj = new Object();
        obj.c = this;
        obj.a = j3;
        obj.b = p30Var;
        final d dVar = new d(file2, file, j, j2, o30Var, a30Var, obj);
        this.n = dVar;
        this.q = 0L;
        dVar.k.post(new Runnable() {
            @Override
            public final void run() {
                String str;
                d dVar2 = d.this;
                File file3 = dVar2.b;
                a30 a30Var2 = dVar2.f;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    AudioRecorderNative a = AudioRecorderNative.a(dVar2.c, dVar2.d, dVar2.a, dVar2.b);
                    dVar2.t = a;
                    if (a != null) {
                        if (dVar2.e == o30.b) {
                            AudioNoiseSuppressor a2 = AudioNoiseSuppressor.a();
                            dVar2.u = a2;
                            if (a2 == null) {
                                a30Var2.b("RNNoise unavailable; recording unprocessed PCM");
                            } else {
                                a30Var2.b("RNNoise started: sampleRate=48000, captureFrameSamples=960");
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
                        a30Var2.b(sb.toString());
                        dVar2.x = SystemClock.elapsedRealtime();
                        if (d > 0) {
                            w20 w20Var = dVar2.g;
                            ((r30) w20Var.c).a((p30) w20Var.b, d);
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
        dVar.i.post(new h00(dVar, (byte) 0));
    }
}
