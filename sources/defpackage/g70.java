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
public final class g70 implements l30 {
    public static final vzb k = eof.a(new f70((byte) 0));
    public final Context a;
    public final sye b;
    public final sf3 c;
    public final ew6 d;
    public kl6 e;
    public f1c f;
    public h20 g;
    public k20 h;
    public Looper i;
    public Context j;

    public g70(omd omdVar) {
        ew6 ew6Var;
        Context context = (Context) omdVar.b;
        this.a = context;
        sf3 sf3Var = (sf3) omdVar.c;
        sf3Var.getClass();
        this.c = sf3Var;
        this.b = (sye) omdVar.d;
        this.g = (h20) omdVar.e;
        if (context == null) {
            ew6Var = null;
        } else {
            ew6Var = new ew6(this);
        }
        this.d = ew6Var;
        this.f = f1c.a;
    }

    public final e70 a(k30 k30Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = k30Var.h;
            int i2 = k30Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(k30Var.b).setChannelMask(k30Var.c).setEncoding(k30Var.a).build();
            e20 e20Var = k30Var.g;
            if (k30Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = e20Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(k30Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(k30Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new e70(build2, k30Var, this.d, this.f);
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

    public final h30 b(g30 g30Var) {
        e(g30Var);
        ix4 ix4Var = (ix4) g30Var.a;
        e20 e20Var = (e20) g30Var.b;
        d30 a = this.c.a(e20Var, ix4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = ix4Var.t;
        int i = ix4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(e20Var, ix4Var) != null : i == 2) {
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
            w5c.h("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.k30 c(defpackage.g30 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g70.c(g30):k30");
    }

    public final void d() {
        x7b x7bVar;
        kl6 kl6Var = this.e;
        if (kl6Var != null) {
            kl6Var.d();
        }
        k20 k20Var = this.h;
        if (k20Var != null) {
            Context context = (Context) k20Var.b;
            if (k20Var.a) {
                k20Var.r = null;
                b30.e(context).unregisterAudioDeviceCallback((i20) k20Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (x7bVar = (x7b) k20Var.n) != null) {
                    x7bVar.e();
                    k20Var.n = null;
                }
                context.unregisterReceiver((vl) k20Var.f);
                j20 j20Var = (j20) k20Var.h;
                if (j20Var != null) {
                    j20Var.a.unregisterContentObserver(j20Var);
                }
                k20Var.a = false;
            }
        }
    }

    public final void e(g30 g30Var) {
        h20 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) g30Var.c;
        e20 e20Var = (e20) g30Var.b;
        f();
        k20 k20Var = this.h;
        if (k20Var == null) {
            Context context = this.a;
            if (context != null) {
                k20 k20Var2 = new k20(context, new l0(this, (byte) 26), e20Var, audioDeviceInfo);
                this.h = k20Var2;
                Handler handler = (Handler) k20Var2.d;
                Context context2 = (Context) k20Var2.b;
                if (k20Var2.a) {
                    b = (h20) k20Var2.r;
                    b.getClass();
                } else {
                    k20Var2.a = true;
                    j20 j20Var = (j20) k20Var2.h;
                    if (j20Var != null) {
                        j20Var.a.registerContentObserver(j20Var.b, false, j20Var);
                    }
                    b30.e(context2).registerAudioDeviceCallback((i20) k20Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((x7b) k20Var2.n) == null) {
                        k20Var2.n = new x7b(context2, new h00(k20Var2, (byte) 6), Boolean.valueOf(ayc.T(context2)));
                    }
                    b = h20.b(context2, context2.registerReceiver((vl) k20Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (e20) k20Var2.w, (AudioDeviceInfo) k20Var2.s, k20Var2.n());
                    k20Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) k20Var.s)) {
                k20Var.s = audioDeviceInfo;
                Context context3 = (Context) k20Var.b;
                List n = k20Var.n();
                zq9 zq9Var = h20.e;
                k20Var.o(h20.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (e20) k20Var.w, audioDeviceInfo, n));
            }
            k20 k20Var3 = this.h;
            if (!Objects.equals(e20Var, (e20) k20Var3.w)) {
                k20Var3.w = e20Var;
                Context context4 = (Context) k20Var3.b;
                List n2 = k20Var3.n();
                zq9 zq9Var2 = h20.e;
                k20Var3.o(h20.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e20Var, (AudioDeviceInfo) k20Var3.s, n2));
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
            w5c.h(wnf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
