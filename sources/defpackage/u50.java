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
public final class u50 implements b20 {
    public static final znb k = b9f.a(new t50((byte) 0));
    public final Context a;
    public final um7 b;
    public final oc3 c;
    public final oo6 d;
    public xd6 e;
    public ipb f;
    public b10 g;
    public e10 h;
    public Looper i;
    public Context j;

    public u50(t7d t7dVar) {
        oo6 oo6Var;
        Context context = (Context) t7dVar.a;
        this.a = context;
        oc3 oc3Var = (oc3) t7dVar.b;
        oc3Var.getClass();
        this.c = oc3Var;
        this.b = (um7) t7dVar.c;
        this.g = (b10) t7dVar.d;
        if (context == null) {
            oo6Var = null;
        } else {
            oo6Var = new oo6(this);
        }
        this.d = oo6Var;
        this.f = ipb.a;
    }

    public final s50 a(a20 a20Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = a20Var.h;
            int i2 = a20Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(a20Var.b).setChannelMask(a20Var.c).setEncoding(a20Var.a).build();
            y00 y00Var = a20Var.g;
            if (a20Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = y00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(a20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(a20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new s50(build2, a20Var, this.d, this.f);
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

    public final x10 b(w10 w10Var) {
        e(w10Var);
        ur4 ur4Var = (ur4) w10Var.a;
        y00 y00Var = (y00) w10Var.b;
        t10 a = this.c.a(y00Var, ur4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = ur4Var.t;
        int i = ur4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(y00Var, ur4Var) != null : i == 2) {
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
            bqb.d("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.a20 c(defpackage.w10 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u50.c(w10):a20");
    }

    public final void d() {
        wwa wwaVar;
        xd6 xd6Var = this.e;
        if (xd6Var != null) {
            xd6Var.d();
        }
        e10 e10Var = this.h;
        if (e10Var != null) {
            Context context = (Context) e10Var.b;
            if (e10Var.a) {
                e10Var.r = null;
                r10.e(context).unregisterAudioDeviceCallback((c10) e10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (wwaVar = (wwa) e10Var.n) != null) {
                    wwaVar.e();
                    e10Var.n = null;
                }
                context.unregisterReceiver((uk) e10Var.f);
                d10 d10Var = (d10) e10Var.h;
                if (d10Var != null) {
                    d10Var.a.unregisterContentObserver(d10Var);
                }
                e10Var.a = false;
            }
        }
    }

    public final void e(w10 w10Var) {
        b10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) w10Var.c;
        y00 y00Var = (y00) w10Var.b;
        f();
        e10 e10Var = this.h;
        if (e10Var == null) {
            Context context = this.a;
            if (context != null) {
                e10 e10Var2 = new e10(context, new m0(this, (byte) 24), y00Var, audioDeviceInfo);
                this.h = e10Var2;
                Handler handler = (Handler) e10Var2.d;
                Context context2 = (Context) e10Var2.b;
                if (e10Var2.a) {
                    b = (b10) e10Var2.r;
                    b.getClass();
                } else {
                    e10Var2.a = true;
                    d10 d10Var = (d10) e10Var2.h;
                    if (d10Var != null) {
                        d10Var.a.registerContentObserver(d10Var.b, false, d10Var);
                    }
                    r10.e(context2).registerAudioDeviceCallback((c10) e10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((wwa) e10Var2.n) == null) {
                        e10Var2.n = new wwa(context2, new bz(e10Var2, (byte) 5), Boolean.valueOf(wkc.Q(context2)));
                    }
                    b = b10.b(context2, context2.registerReceiver((uk) e10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (y00) e10Var2.w, (AudioDeviceInfo) e10Var2.s, e10Var2.m());
                    e10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) e10Var.s)) {
                e10Var.s = audioDeviceInfo;
                Context context3 = (Context) e10Var.b;
                List m = e10Var.m();
                mh9 mh9Var = b10.e;
                e10Var.n(b10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (y00) e10Var.w, audioDeviceInfo, m));
            }
            e10 e10Var3 = this.h;
            if (!Objects.equals(y00Var, (y00) e10Var3.w)) {
                e10Var3.w = y00Var;
                Context context4 = (Context) e10Var3.b;
                List m2 = e10Var3.m();
                mh9 mh9Var2 = b10.e;
                e10Var3.n(b10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), y00Var, (AudioDeviceInfo) e10Var3.s, m2));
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
            bqb.d(t8f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
