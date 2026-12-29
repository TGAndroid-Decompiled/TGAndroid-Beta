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
public final class p60 implements u20 {
    public static final ypb k = t2i.a(new o60((byte) 0));
    public final Context a;
    public final ach b;
    public final oc3 c;
    public final oag d;
    public df6 e;
    public irb f;
    public q10 g;
    public t10 h;
    public Looper i;
    public Context j;

    public p60(zzf zzfVar) {
        oag oagVar;
        Context context = (Context) zzfVar.b;
        this.a = context;
        oc3 oc3Var = (oc3) zzfVar.c;
        oc3Var.getClass();
        this.c = oc3Var;
        this.b = (ach) zzfVar.d;
        this.g = (q10) zzfVar.e;
        if (context == null) {
            oagVar = null;
        } else {
            oagVar = new oag(this);
        }
        this.d = oagVar;
        this.f = irb.a;
    }

    public final n60 a(t20 t20Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = t20Var.h;
            int i2 = t20Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(t20Var.b).setChannelMask(t20Var.c).setEncoding(t20Var.a).build();
            n10 n10Var = t20Var.g;
            if (t20Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = n10Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(t20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(t20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new n60(build2, t20Var, this.d, this.f);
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

    public final q20 b(p20 p20Var) {
        e(p20Var);
        et4 et4Var = (et4) p20Var.a;
        n10 n10Var = (n10) p20Var.b;
        m20 a = this.c.a(n10Var, et4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = et4Var.t;
        int i = et4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(n10Var, et4Var) != null : i == 2) {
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
            rfe.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.t20 c(defpackage.p20 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p60.c(p20):t20");
    }

    public final void d() {
        jya jyaVar;
        df6 df6Var = this.e;
        if (df6Var != null) {
            df6Var.d();
        }
        t10 t10Var = this.h;
        if (t10Var != null) {
            Context context = (Context) t10Var.b;
            if (t10Var.a) {
                t10Var.r = null;
                k20.e(context).unregisterAudioDeviceCallback((r10) t10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (jyaVar = (jya) t10Var.n) != null) {
                    jyaVar.e();
                    t10Var.n = null;
                }
                context.unregisterReceiver((gl) t10Var.f);
                s10 s10Var = (s10) t10Var.h;
                if (s10Var != null) {
                    s10Var.a.unregisterContentObserver(s10Var);
                }
                t10Var.a = false;
            }
        }
    }

    public final void e(p20 p20Var) {
        q10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) p20Var.c;
        n10 n10Var = (n10) p20Var.b;
        f();
        t10 t10Var = this.h;
        if (t10Var == null) {
            Context context = this.a;
            if (context != null) {
                t10 t10Var2 = new t10(context, new l0(this, (byte) 26), n10Var, audioDeviceInfo);
                this.h = t10Var2;
                Handler handler = (Handler) t10Var2.d;
                Context context2 = (Context) t10Var2.b;
                if (t10Var2.a) {
                    b = (q10) t10Var2.r;
                    b.getClass();
                } else {
                    t10Var2.a = true;
                    s10 s10Var = (s10) t10Var2.h;
                    if (s10Var != null) {
                        s10Var.a.registerContentObserver(s10Var.b, false, s10Var);
                    }
                    k20.e(context2).registerAudioDeviceCallback((r10) t10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((jya) t10Var2.n) == null) {
                        t10Var2.n = new jya(context2, new qz(t10Var2, (byte) 6), Boolean.valueOf(lbf.T(context2)));
                    }
                    b = q10.b(context2, context2.registerReceiver((gl) t10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (n10) t10Var2.w, (AudioDeviceInfo) t10Var2.s, t10Var2.o());
                    t10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) t10Var.s)) {
                t10Var.s = audioDeviceInfo;
                Context context3 = (Context) t10Var.b;
                List o = t10Var.o();
                gj9 gj9Var = q10.e;
                t10Var.p(q10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (n10) t10Var.w, audioDeviceInfo, o));
            }
            t10 t10Var3 = this.h;
            if (!Objects.equals(n10Var, (n10) t10Var3.w)) {
                t10Var3.w = n10Var;
                Context context4 = (Context) t10Var3.b;
                List o2 = t10Var3.o();
                gj9 gj9Var2 = q10.e;
                t10Var3.p(q10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n10Var, (AudioDeviceInfo) t10Var3.s, o2));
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
            rfe.b(q1i.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
