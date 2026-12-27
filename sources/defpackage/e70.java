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
public final class e70 implements j30 {
    public static final ozb k = q7h.a(new d70((byte) 0));
    public final Context a;
    public final yhg b;
    public final kf3 c;
    public final xv6 d;
    public el6 e;
    public y0c f;
    public f20 g;
    public i20 h;
    public Looper i;
    public Context j;

    public e70(t5f t5fVar) {
        xv6 xv6Var;
        Context context = (Context) t5fVar.b;
        this.a = context;
        kf3 kf3Var = (kf3) t5fVar.c;
        kf3Var.getClass();
        this.c = kf3Var;
        this.b = (yhg) t5fVar.d;
        this.g = (f20) t5fVar.e;
        if (context == null) {
            xv6Var = null;
        } else {
            xv6Var = new xv6(this);
        }
        this.d = xv6Var;
        this.f = y0c.a;
    }

    public final c70 a(i30 i30Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = i30Var.h;
            int i2 = i30Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i30Var.b).setChannelMask(i30Var.c).setEncoding(i30Var.a).build();
            c20 c20Var = i30Var.g;
            if (i30Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = c20Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(i30Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(i30Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new c70(build2, i30Var, this.d, this.f);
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

    public final f30 b(e30 e30Var) {
        e(e30Var);
        cx4 cx4Var = (cx4) e30Var.a;
        c20 c20Var = (c20) e30Var.b;
        b30 a = this.c.a(c20Var, cx4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = cx4Var.t;
        int i = cx4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(c20Var, cx4Var) != null : i == 2) {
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
            dld.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.i30 c(defpackage.e30 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e70.c(e30):i30");
    }

    public final void d() {
        q7b q7bVar;
        el6 el6Var = this.e;
        if (el6Var != null) {
            el6Var.d();
        }
        i20 i20Var = this.h;
        if (i20Var != null) {
            Context context = (Context) i20Var.b;
            if (i20Var.a) {
                i20Var.r = null;
                z20.e(context).unregisterAudioDeviceCallback((g20) i20Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (q7bVar = (q7b) i20Var.n) != null) {
                    q7bVar.e();
                    i20Var.n = null;
                }
                context.unregisterReceiver((tl) i20Var.f);
                h20 h20Var = (h20) i20Var.h;
                if (h20Var != null) {
                    h20Var.a.unregisterContentObserver(h20Var);
                }
                i20Var.a = false;
            }
        }
    }

    public final void e(e30 e30Var) {
        f20 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) e30Var.c;
        c20 c20Var = (c20) e30Var.b;
        f();
        i20 i20Var = this.h;
        if (i20Var == null) {
            Context context = this.a;
            if (context != null) {
                i20 i20Var2 = new i20(context, new l0(this, (byte) 26), c20Var, audioDeviceInfo);
                this.h = i20Var2;
                Handler handler = (Handler) i20Var2.d;
                Context context2 = (Context) i20Var2.b;
                if (i20Var2.a) {
                    b = (f20) i20Var2.r;
                    b.getClass();
                } else {
                    i20Var2.a = true;
                    h20 h20Var = (h20) i20Var2.h;
                    if (h20Var != null) {
                        h20Var.a.registerContentObserver(h20Var.b, false, h20Var);
                    }
                    z20.e(context2).registerAudioDeviceCallback((g20) i20Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((q7b) i20Var2.n) == null) {
                        i20Var2.n = new q7b(context2, new f00(i20Var2, (byte) 6), Boolean.valueOf(ghe.T(context2)));
                    }
                    b = f20.b(context2, context2.registerReceiver((tl) i20Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (c20) i20Var2.w, (AudioDeviceInfo) i20Var2.s, i20Var2.o());
                    i20Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) i20Var.s)) {
                i20Var.s = audioDeviceInfo;
                Context context3 = (Context) i20Var.b;
                List o = i20Var.o();
                tq9 tq9Var = f20.e;
                i20Var.p(f20.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (c20) i20Var.w, audioDeviceInfo, o));
            }
            i20 i20Var3 = this.h;
            if (!Objects.equals(c20Var, (c20) i20Var3.w)) {
                i20Var3.w = c20Var;
                Context context4 = (Context) i20Var3.b;
                List o2 = i20Var3.o();
                tq9 tq9Var2 = f20.e;
                i20Var3.p(f20.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var, (AudioDeviceInfo) i20Var3.s, o2));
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
            dld.b(h7h.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
