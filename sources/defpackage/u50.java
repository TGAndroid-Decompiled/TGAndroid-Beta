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
public final class u50 implements a20 {
    public static final vnb k = s8f.a(new t50((byte) 0));
    public final Context a;
    public final hm7 b;
    public final mc3 c;
    public final no6 d;
    public wd6 e;
    public epb f;
    public a10 g;
    public d10 h;
    public Looper i;
    public Context j;

    public u50(k7d k7dVar) {
        no6 no6Var;
        Context context = (Context) k7dVar.a;
        this.a = context;
        mc3 mc3Var = (mc3) k7dVar.b;
        mc3Var.getClass();
        this.c = mc3Var;
        this.b = (hm7) k7dVar.c;
        this.g = (a10) k7dVar.d;
        if (context == null) {
            no6Var = null;
        } else {
            no6Var = new no6(this);
        }
        this.d = no6Var;
        this.f = epb.a;
    }

    public final s50 a(z10 z10Var) {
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
            x00 x00Var = z10Var.g;
            if (z10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = x00Var.b();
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
                return new s50(build2, z10Var, this.d, this.f);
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
        sr4 sr4Var = (sr4) v10Var.a;
        x00 x00Var = (x00) v10Var.b;
        s10 a = this.c.a(x00Var, sr4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = sr4Var.t;
        int i = sr4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(x00Var, sr4Var) != null : i == 2) {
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
            xpb.d("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u50.c(v10):z10");
    }

    public final void d() {
        qwa qwaVar;
        wd6 wd6Var = this.e;
        if (wd6Var != null) {
            wd6Var.d();
        }
        d10 d10Var = this.h;
        if (d10Var != null) {
            Context context = (Context) d10Var.b;
            if (d10Var.a) {
                d10Var.r = null;
                q10.e(context).unregisterAudioDeviceCallback((b10) d10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (qwaVar = (qwa) d10Var.n) != null) {
                    qwaVar.e();
                    d10Var.n = null;
                }
                context.unregisterReceiver((tk) d10Var.f);
                c10 c10Var = (c10) d10Var.h;
                if (c10Var != null) {
                    c10Var.a.unregisterContentObserver(c10Var);
                }
                d10Var.a = false;
            }
        }
    }

    public final void e(v10 v10Var) {
        a10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) v10Var.c;
        x00 x00Var = (x00) v10Var.b;
        f();
        d10 d10Var = this.h;
        if (d10Var == null) {
            Context context = this.a;
            if (context != null) {
                d10 d10Var2 = new d10(context, new m0(this, (byte) 24), x00Var, audioDeviceInfo);
                this.h = d10Var2;
                Handler handler = (Handler) d10Var2.d;
                Context context2 = (Context) d10Var2.b;
                if (d10Var2.a) {
                    b = (a10) d10Var2.r;
                    b.getClass();
                } else {
                    d10Var2.a = true;
                    c10 c10Var = (c10) d10Var2.h;
                    if (c10Var != null) {
                        c10Var.a.registerContentObserver(c10Var.b, false, c10Var);
                    }
                    q10.e(context2).registerAudioDeviceCallback((b10) d10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((qwa) d10Var2.n) == null) {
                        d10Var2.n = new qwa(context2, new tz(d10Var2, (byte) 4), Boolean.valueOf(nkc.Q(context2)));
                    }
                    b = a10.b(context2, context2.registerReceiver((tk) d10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (x00) d10Var2.w, (AudioDeviceInfo) d10Var2.s, d10Var2.m());
                    d10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) d10Var.s)) {
                d10Var.s = audioDeviceInfo;
                Context context3 = (Context) d10Var.b;
                List m = d10Var.m();
                dh9 dh9Var = a10.e;
                d10Var.n(a10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (x00) d10Var.w, audioDeviceInfo, m));
            }
            d10 d10Var3 = this.h;
            if (!Objects.equals(x00Var, (x00) d10Var3.w)) {
                d10Var3.w = x00Var;
                Context context4 = (Context) d10Var3.b;
                List m2 = d10Var3.m();
                dh9 dh9Var2 = a10.e;
                d10Var3.n(a10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), x00Var, (AudioDeviceInfo) d10Var3.s, m2));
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
            xpb.d(k8f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
