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
public final class k60 implements p20 {
    public static final nib k = cbi.a(new j60((byte) 0));
    public final Context a;
    public final ojh b;
    public final za3 c;
    public final dig d;
    public pb6 e;
    public xjb f;
    public l10 g;
    public o10 h;
    public Looper i;
    public Context j;

    public k60(r7g r7gVar) {
        dig digVar;
        Context context = (Context) r7gVar.a;
        this.a = context;
        za3 za3Var = (za3) r7gVar.b;
        za3Var.getClass();
        this.c = za3Var;
        this.b = (ojh) r7gVar.c;
        this.g = (l10) r7gVar.d;
        if (context == null) {
            digVar = null;
        } else {
            digVar = new dig(this);
        }
        this.d = digVar;
        this.f = xjb.a;
    }

    public final i60 a(o20 o20Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = o20Var.h;
            int i2 = o20Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(o20Var.b).setChannelMask(o20Var.c).setEncoding(o20Var.a).build();
            i10 i10Var = o20Var.g;
            if (o20Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = i10Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(o20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(o20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new i60(build2, o20Var, this.d, this.f);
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

    public final l20 b(k20 k20Var) {
        e(k20Var);
        qq4 qq4Var = (qq4) k20Var.a;
        i10 i10Var = (i10) k20Var.b;
        h20 a = this.c.a(i10Var, qq4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = qq4Var.t;
        int i = qq4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(i10Var, qq4Var) != null : i == 2) {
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
            une.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.o20 c(defpackage.k20 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k60.c(k20):o20");
    }

    public final void d() {
        rra rraVar;
        pb6 pb6Var = this.e;
        if (pb6Var != null) {
            pb6Var.d();
        }
        o10 o10Var = this.h;
        if (o10Var != null) {
            Context context = (Context) o10Var.b;
            if (o10Var.a) {
                o10Var.r = null;
                f20.e(context).unregisterAudioDeviceCallback((m10) o10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (rraVar = (rra) o10Var.n) != null) {
                    rraVar.e();
                    o10Var.n = null;
                }
                context.unregisterReceiver((il) o10Var.f);
                n10 n10Var = (n10) o10Var.h;
                if (n10Var != null) {
                    n10Var.a.unregisterContentObserver(n10Var);
                }
                o10Var.a = false;
            }
        }
    }

    public final void e(k20 k20Var) {
        l10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) k20Var.c;
        i10 i10Var = (i10) k20Var.b;
        f();
        o10 o10Var = this.h;
        if (o10Var == null) {
            Context context = this.a;
            if (context != null) {
                o10 o10Var2 = new o10(context, new l0(this, (byte) 26), i10Var, audioDeviceInfo);
                this.h = o10Var2;
                Handler handler = (Handler) o10Var2.d;
                Context context2 = (Context) o10Var2.b;
                if (o10Var2.a) {
                    b = (l10) o10Var2.r;
                    b.getClass();
                } else {
                    o10Var2.a = true;
                    n10 n10Var = (n10) o10Var2.h;
                    if (n10Var != null) {
                        n10Var.a.registerContentObserver(n10Var.b, false, n10Var);
                    }
                    f20.e(context2).registerAudioDeviceCallback((m10) o10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((rra) o10Var2.n) == null) {
                        o10Var2.n = new rra(context2, new mz(o10Var2, (byte) 6), Boolean.valueOf(pjf.T(context2)));
                    }
                    b = l10.b(context2, context2.registerReceiver((il) o10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (i10) o10Var2.w, (AudioDeviceInfo) o10Var2.s, o10Var2.o());
                    o10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) o10Var.s)) {
                o10Var.s = audioDeviceInfo;
                Context context3 = (Context) o10Var.b;
                List o = o10Var.o();
                wd9 wd9Var = l10.e;
                o10Var.p(l10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (i10) o10Var.w, audioDeviceInfo, o));
            }
            o10 o10Var3 = this.h;
            if (!Objects.equals(i10Var, (i10) o10Var3.w)) {
                o10Var3.w = i10Var;
                Context context4 = (Context) o10Var3.b;
                List o2 = o10Var3.o();
                wd9 wd9Var2 = l10.e;
                o10Var3.p(l10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), i10Var, (AudioDeviceInfo) o10Var3.s, o2));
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
            une.b(pai.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
