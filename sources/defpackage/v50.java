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
public final class v50 implements a20 {
    public static final zrb k = gef.a(new u50((byte) 0));
    public final Context a;
    public final mo7 b;
    public final vc3 c;
    public final cq6 d;
    public jf6 e;
    public itb f;
    public c10 g;
    public f10 h;
    public Looper i;
    public Context j;

    public v50(xcd xcdVar) {
        cq6 cq6Var;
        Context context = (Context) xcdVar.a;
        this.a = context;
        vc3 vc3Var = (vc3) xcdVar.b;
        vc3Var.getClass();
        this.c = vc3Var;
        this.b = (mo7) xcdVar.c;
        this.g = (c10) xcdVar.d;
        if (context == null) {
            cq6Var = null;
        } else {
            cq6Var = new cq6(this, (byte) 6);
        }
        this.d = cq6Var;
        this.f = itb.a;
    }

    public final t50 a(z10 z10Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = z10Var.h;
            int i2 = z10Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(z10Var.b).setChannelMask(z10Var.c).setEncoding(z10Var.a).build();
            z00 z00Var = z10Var.g;
            if (z10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = z00Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(z10Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(z10Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new t50(build2, z10Var, this.d, this.f);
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

    public final w10 b(v10 v10Var) {
        e(v10Var);
        is4 is4Var = (is4) v10Var.a;
        z00 z00Var = (z00) v10Var.b;
        s10 a = this.c.a(z00Var, is4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = is4Var.t;
        int i = is4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(z00Var, is4Var) != null : i == 2) {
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
            cub.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.z10 c(defpackage.v10 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v50.c(v10):z10");
    }

    public final void d() {
        d0b d0bVar;
        jf6 jf6Var = this.e;
        if (jf6Var != null) {
            jf6Var.d();
        }
        f10 f10Var = this.h;
        if (f10Var != null) {
            Context context = (Context) f10Var.b;
            if (f10Var.a) {
                f10Var.r = null;
                q10.e(context).unregisterAudioDeviceCallback((d10) f10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (d0bVar = (d0b) f10Var.n) != null) {
                    d0bVar.e();
                    f10Var.n = null;
                }
                context.unregisterReceiver((uk) f10Var.f);
                e10 e10Var = (e10) f10Var.h;
                if (e10Var != null) {
                    e10Var.a.unregisterContentObserver(e10Var);
                }
                f10Var.a = false;
            }
        }
    }

    public final void e(v10 v10Var) {
        c10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) v10Var.c;
        z00 z00Var = (z00) v10Var.b;
        f();
        f10 f10Var = this.h;
        if (f10Var == null) {
            Context context = this.a;
            if (context != null) {
                f10 f10Var2 = new f10(context, new m0(this, (byte) 24), z00Var, audioDeviceInfo);
                this.h = f10Var2;
                Handler handler = (Handler) f10Var2.d;
                Context context2 = (Context) f10Var2.b;
                if (f10Var2.a) {
                    b = (c10) f10Var2.r;
                    b.getClass();
                } else {
                    f10Var2.a = true;
                    e10 e10Var = (e10) f10Var2.h;
                    if (e10Var != null) {
                        e10Var.a.registerContentObserver(e10Var.b, false, e10Var);
                    }
                    q10.e(context2).registerAudioDeviceCallback((d10) f10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((d0b) f10Var2.n) == null) {
                        f10Var2.n = new d0b(context2, new vz(f10Var2, (byte) 4), Boolean.valueOf(spc.Q(context2)));
                    }
                    b = c10.b(context2, context2.registerReceiver((uk) f10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (z00) f10Var2.w, (AudioDeviceInfo) f10Var2.s, f10Var2.m());
                    f10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) f10Var.s)) {
                f10Var.s = audioDeviceInfo;
                Context context3 = (Context) f10Var.b;
                List m = f10Var.m();
                gk9 gk9Var = c10.e;
                f10Var.n(c10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (z00) f10Var.w, audioDeviceInfo, m));
            }
            f10 f10Var3 = this.h;
            if (!Objects.equals(z00Var, (z00) f10Var3.w)) {
                f10Var3.w = z00Var;
                Context context4 = (Context) f10Var3.b;
                List m2 = f10Var3.m();
                gk9 gk9Var2 = c10.e;
                f10Var3.n(c10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), z00Var, (AudioDeviceInfo) f10Var3.s, m2));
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
            cub.b(ydf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
