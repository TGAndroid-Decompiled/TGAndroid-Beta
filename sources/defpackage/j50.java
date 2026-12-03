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
public final class j50 implements q10 {
    public static final hlb k = i6f.a(new i50((byte) 0));
    public final Context a;
    public final wk7 b;
    public final ec3 c;
    public final hf9 d;
    public bc6 e;
    public qmb f;
    public q00 g;
    public t00 h;
    public Looper i;
    public Context j;

    public j50(c5d c5dVar) {
        hf9 hf9Var;
        Context context = (Context) c5dVar.b;
        this.a = context;
        ec3 ec3Var = (ec3) c5dVar.c;
        ec3Var.getClass();
        this.c = ec3Var;
        this.b = (wk7) c5dVar.d;
        this.g = (q00) c5dVar.e;
        if (context == null) {
            hf9Var = null;
        } else {
            hf9Var = new hf9(this, (byte) 7);
        }
        this.d = hf9Var;
        this.f = qmb.a;
    }

    public final h50 a(p10 p10Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = p10Var.h;
            int i2 = p10Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(p10Var.b).setChannelMask(p10Var.c).setEncoding(p10Var.a).build();
            n00 n00Var = p10Var.g;
            if (p10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = n00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(p10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(p10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new h50(build2, p10Var, this.d, this.f);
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

    public final m10 b(l10 l10Var) {
        e(l10Var);
        cr4 cr4Var = (cr4) l10Var.a;
        n00 n00Var = (n00) l10Var.b;
        i10 a = this.c.a(n00Var, cr4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = cr4Var.t;
        int i = cr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(n00Var, cr4Var) != null : i == 2) {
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
            jnb.g("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.p10 c(defpackage.l10 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j50.c(l10):p10");
    }

    public final void d() {
        eua euaVar;
        bc6 bc6Var = this.e;
        if (bc6Var != null) {
            bc6Var.d();
        }
        t00 t00Var = this.h;
        if (t00Var != null) {
            Context context = (Context) t00Var.b;
            if (t00Var.a) {
                t00Var.r = null;
                g10.e(context).unregisterAudioDeviceCallback((r00) t00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (euaVar = (eua) t00Var.n) != null) {
                    euaVar.e();
                    t00Var.n = null;
                }
                context.unregisterReceiver((hk) t00Var.f);
                s00 s00Var = (s00) t00Var.h;
                if (s00Var != null) {
                    s00Var.a.unregisterContentObserver(s00Var);
                }
                t00Var.a = false;
            }
        }
    }

    public final void e(l10 l10Var) {
        q00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) l10Var.c;
        n00 n00Var = (n00) l10Var.b;
        f();
        t00 t00Var = this.h;
        if (t00Var == null) {
            Context context = this.a;
            if (context != null) {
                t00 t00Var2 = new t00(context, new m0(this, (byte) 24), n00Var, audioDeviceInfo);
                this.h = t00Var2;
                Handler handler = (Handler) t00Var2.d;
                Context context2 = (Context) t00Var2.b;
                if (t00Var2.a) {
                    b = (q00) t00Var2.r;
                    b.getClass();
                } else {
                    t00Var2.a = true;
                    s00 s00Var = (s00) t00Var2.h;
                    if (s00Var != null) {
                        s00Var.a.registerContentObserver(s00Var.b, false, s00Var);
                    }
                    g10.e(context2).registerAudioDeviceCallback((r00) t00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((eua) t00Var2.n) == null) {
                        t00Var2.n = new eua(context2, new e00(t00Var2, (byte) 3), Boolean.valueOf(gic.Q(context2)));
                    }
                    b = q00.b(context2, context2.registerReceiver((hk) t00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (n00) t00Var2.w, (AudioDeviceInfo) t00Var2.s, t00Var2.m());
                    t00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) t00Var.s)) {
                t00Var.s = audioDeviceInfo;
                Context context3 = (Context) t00Var.b;
                List m = t00Var.m();
                se9 se9Var = q00.e;
                t00Var.n(q00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (n00) t00Var.w, audioDeviceInfo, m));
            }
            t00 t00Var3 = this.h;
            if (!Objects.equals(n00Var, (n00) t00Var3.w)) {
                t00Var3.w = n00Var;
                Context context4 = (Context) t00Var3.b;
                List m2 = t00Var3.m();
                se9 se9Var2 = q00.e;
                t00Var3.n(q00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n00Var, (AudioDeviceInfo) t00Var3.s, m2));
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
            jnb.g(a6f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
