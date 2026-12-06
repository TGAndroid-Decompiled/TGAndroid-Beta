package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.List;
public final class p50 implements w10 {
    public static final dnb k = g8f.a(new o50((byte) 0));
    public final Context a;
    public final ol7 b;
    public final jc3 c;
    public final in6 d;
    public sc6 e;
    public mob f;
    public w00 g;
    public z00 h;
    public Looper i;
    public Context j;

    public p50(z6d z6dVar) {
        in6 in6Var;
        Context context = (Context) z6dVar.b;
        this.a = context;
        jc3 jc3Var = (jc3) z6dVar.c;
        jc3Var.getClass();
        this.c = jc3Var;
        this.b = (ol7) z6dVar.d;
        this.g = (w00) z6dVar.e;
        if (context == null) {
            in6Var = null;
        } else {
            in6Var = new in6(this);
        }
        this.d = in6Var;
        this.f = mob.a;
    }

    public final n50 a(v10 v10Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = v10Var.h;
            int i2 = v10Var.i;
            if (i2 != -1 && (context2 = this.a) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            } else {
                context = null;
            }
            AudioFormat build = new AudioFormat.Builder().setSampleRate(v10Var.b).setChannelMask(v10Var.c).setEncoding(v10Var.a).build();
            t00 t00Var = v10Var.g;
            if (v10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = t00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(v10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(v10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new n50(build2, v10Var, this.d, this.f);
            }
            try {
                build2.release();
            } catch (Exception unused) {
            }
            throw new Exception();
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new Exception(e);
        }
    }

    public final s10 b(r10 r10Var) {
        e(r10Var);
        or4 or4Var = (or4) r10Var.a;
        t00 t00Var = (t00) r10Var.b;
        o10 a = this.c.a(t00Var, or4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = or4Var.t;
        int i = or4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(t00Var, or4Var) != null : i == 2) {
            b = 2;
        }
        obj.d = b;
        boolean z = a.a;
        obj.a = z;
        boolean z2 = a.b;
        obj.b = z2;
        boolean z3 = a.c;
        obj.c = z3;
        if (!z && (z2 || z3)) {
            fpb.c("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.v10 c(defpackage.r10 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p50.c(r10):v10");
    }

    public final void d() {
        awa awaVar;
        sc6 sc6Var = this.e;
        if (sc6Var != null) {
            sc6Var.d();
        }
        z00 z00Var = this.h;
        if (z00Var != null) {
            Context context = (Context) z00Var.b;
            if (z00Var.a) {
                z00Var.r = null;
                m10.e(context).unregisterAudioDeviceCallback((x00) z00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (awaVar = (awa) z00Var.n) != null) {
                    awaVar.e();
                    z00Var.n = null;
                }
                context.unregisterReceiver((ok) z00Var.f);
                y00 y00Var = (y00) z00Var.h;
                if (y00Var != null) {
                    y00Var.a.unregisterContentObserver(y00Var);
                }
                z00Var.a = false;
            }
        }
    }

    public final void e(r10 r10Var) {
        w00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) r10Var.c;
        t00 t00Var = (t00) r10Var.b;
        f();
        z00 z00Var = this.h;
        if (z00Var == null) {
            Context context = this.a;
            if (context != null) {
                z00 z00Var2 = new z00(context, new m0(this, (byte) 23), t00Var, audioDeviceInfo);
                this.h = z00Var2;
                Handler handler = (Handler) z00Var2.d;
                Context context2 = (Context) z00Var2.b;
                if (z00Var2.a) {
                    b = (w00) z00Var2.r;
                    b.getClass();
                } else {
                    z00Var2.a = true;
                    y00 y00Var = (y00) z00Var2.h;
                    if (y00Var != null) {
                        y00Var.a.registerContentObserver(y00Var.b, false, y00Var);
                    }
                    m10.e(context2).registerAudioDeviceCallback((x00) z00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((awa) z00Var2.n) == null) {
                        z00Var2.n = new awa(context2, new k00(z00Var2, (byte) 3), Boolean.valueOf(dkc.Q(context2)));
                    }
                    b = w00.b(context2, context2.registerReceiver((ok) z00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (t00) z00Var2.w, (AudioDeviceInfo) z00Var2.s, z00Var2.m());
                    z00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) z00Var.s)) {
                z00Var.s = audioDeviceInfo;
                Context context3 = (Context) z00Var.b;
                List m = z00Var.m();
                ig9 ig9Var = w00.e;
                z00Var.n(w00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (t00) z00Var.w, audioDeviceInfo, m));
            }
            z00 z00Var3 = this.h;
            if (!Objects.equals(t00Var, (t00) z00Var3.w)) {
                z00Var3.w = t00Var;
                Context context4 = (Context) z00Var3.b;
                List m2 = z00Var3.m();
                ig9 ig9Var2 = w00.e;
                z00Var3.n(w00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), t00Var, (AudioDeviceInfo) z00Var3.s, m2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        boolean z;
        String name;
        if (this.a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.i;
        if (looper != null && looper != myLooper) {
            z = false;
        } else {
            z = true;
        }
        String str = "null";
        if (looper == null) {
            name = "null";
        } else {
            name = looper.getThread().getName();
        }
        if (myLooper != null) {
            str = myLooper.getThread().getName();
        }
        if (z) {
            this.i = myLooper;
        } else {
            fpb.c(y7f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
