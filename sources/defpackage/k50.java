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
public final class k50 implements r10 {
    public static final vmb k = b8f.a(new j50((byte) 0));
    public final Context a;
    public final il7 b;
    public final ec3 c;
    public final ng9 d;
    public nc6 e;
    public eob f;
    public r00 g;
    public u00 h;
    public Looper i;
    public Context j;

    public k50(s6d s6dVar) {
        ng9 ng9Var;
        Context context = (Context) s6dVar.b;
        this.a = context;
        ec3 ec3Var = (ec3) s6dVar.c;
        ec3Var.getClass();
        this.c = ec3Var;
        this.b = (il7) s6dVar.d;
        this.g = (r00) s6dVar.e;
        if (context == null) {
            ng9Var = null;
        } else {
            ng9Var = new ng9(this, (byte) 8);
        }
        this.d = ng9Var;
        this.f = eob.a;
    }

    public final i50 a(q10 q10Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = q10Var.h;
            int i2 = q10Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(q10Var.b).setChannelMask(q10Var.c).setEncoding(q10Var.a).build();
            o00 o00Var = q10Var.g;
            if (q10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = o00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(q10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(q10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new i50(build2, q10Var, this.d, this.f);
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

    public final n10 b(m10 m10Var) {
        e(m10Var);
        mr4 mr4Var = (mr4) m10Var.a;
        o00 o00Var = (o00) m10Var.b;
        j10 a = this.c.a(o00Var, mr4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = mr4Var.t;
        int i = mr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(o00Var, mr4Var) != null : i == 2) {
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
            xob.c("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.q10 c(defpackage.m10 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k50.c(m10):q10");
    }

    public final void d() {
        sva svaVar;
        nc6 nc6Var = this.e;
        if (nc6Var != null) {
            nc6Var.d();
        }
        u00 u00Var = this.h;
        if (u00Var != null) {
            Context context = (Context) u00Var.b;
            if (u00Var.a) {
                u00Var.r = null;
                h10.e(context).unregisterAudioDeviceCallback((s00) u00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (svaVar = (sva) u00Var.n) != null) {
                    svaVar.e();
                    u00Var.n = null;
                }
                context.unregisterReceiver((ik) u00Var.f);
                t00 t00Var = (t00) u00Var.h;
                if (t00Var != null) {
                    t00Var.a.unregisterContentObserver(t00Var);
                }
                u00Var.a = false;
            }
        }
    }

    public final void e(m10 m10Var) {
        r00 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) m10Var.c;
        o00 o00Var = (o00) m10Var.b;
        f();
        u00 u00Var = this.h;
        if (u00Var == null) {
            Context context = this.a;
            if (context != null) {
                u00 u00Var2 = new u00(context, new m0(this, (byte) 24), o00Var, audioDeviceInfo);
                this.h = u00Var2;
                Handler handler = (Handler) u00Var2.d;
                Context context2 = (Context) u00Var2.b;
                if (u00Var2.a) {
                    b = (r00) u00Var2.r;
                    b.getClass();
                } else {
                    u00Var2.a = true;
                    t00 t00Var = (t00) u00Var2.h;
                    if (t00Var != null) {
                        t00Var.a.registerContentObserver(t00Var.b, false, t00Var);
                    }
                    h10.e(context2).registerAudioDeviceCallback((s00) u00Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((sva) u00Var2.n) == null) {
                        u00Var2.n = new sva(context2, new f00(u00Var2, (byte) 3), Boolean.valueOf(wjc.Q(context2)));
                    }
                    b = r00.b(context2, context2.registerReceiver((ik) u00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (o00) u00Var2.w, (AudioDeviceInfo) u00Var2.s, u00Var2.m());
                    u00Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) u00Var.s)) {
                u00Var.s = audioDeviceInfo;
                Context context3 = (Context) u00Var.b;
                List m = u00Var.m();
                yf9 yf9Var = r00.e;
                u00Var.n(r00.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (o00) u00Var.w, audioDeviceInfo, m));
            }
            u00 u00Var3 = this.h;
            if (!Objects.equals(o00Var, (o00) u00Var3.w)) {
                u00Var3.w = o00Var;
                Context context4 = (Context) u00Var3.b;
                List m2 = u00Var3.m();
                yf9 yf9Var2 = r00.e;
                u00Var3.n(r00.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, (AudioDeviceInfo) u00Var3.s, m2));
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
            xob.c(t7f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
