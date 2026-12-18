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
public final class g60 implements k20 {
    public static final sxb k = rlf.a(new f60((byte) 0));
    public final Context a;
    public final ewe b;
    public final oe3 c;
    public final uu6 d;
    public bk6 e;
    public dzb f;
    public h10 g;
    public k10 h;
    public Looper i;
    public Context j;

    public g60(zjd zjdVar) {
        uu6 uu6Var;
        Context context = (Context) zjdVar.b;
        this.a = context;
        oe3 oe3Var = (oe3) zjdVar.c;
        oe3Var.getClass();
        this.c = oe3Var;
        this.b = (ewe) zjdVar.d;
        this.g = (h10) zjdVar.e;
        if (context == null) {
            uu6Var = null;
        } else {
            uu6Var = new uu6(this);
        }
        this.d = uu6Var;
        this.f = dzb.a;
    }

    public final e60 a(j20 j20Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = j20Var.h;
            int i2 = j20Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(j20Var.b).setChannelMask(j20Var.c).setEncoding(j20Var.a).build();
            e10 e10Var = j20Var.g;
            if (j20Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = e10Var.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(j20Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(j20Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new e60(build2, j20Var, this.d, this.f);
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

    public final g20 b(f20 f20Var) {
        e(f20Var);
        ew4 ew4Var = (ew4) f20Var.a;
        e10 e10Var = (e10) f20Var.b;
        c20 a = this.c.a(e10Var, ew4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = ew4Var.t;
        int i = ew4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(e10Var, ew4Var) != null : i == 2) {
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
            wzb.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.j20 c(defpackage.f20 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g60.c(f20):j20");
    }

    public final void d() {
        b6b b6bVar;
        bk6 bk6Var = this.e;
        if (bk6Var != null) {
            bk6Var.d();
        }
        k10 k10Var = this.h;
        if (k10Var != null) {
            Context context = (Context) k10Var.b;
            if (k10Var.a) {
                k10Var.r = null;
                a20.e(context).unregisterAudioDeviceCallback((i10) k10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (b6bVar = (b6b) k10Var.n) != null) {
                    b6bVar.e();
                    k10Var.n = null;
                }
                context.unregisterReceiver((vk) k10Var.f);
                j10 j10Var = (j10) k10Var.h;
                if (j10Var != null) {
                    j10Var.a.unregisterContentObserver(j10Var);
                }
                k10Var.a = false;
            }
        }
    }

    public final void e(f20 f20Var) {
        h10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) f20Var.c;
        e10 e10Var = (e10) f20Var.b;
        f();
        k10 k10Var = this.h;
        if (k10Var == null) {
            Context context = this.a;
            if (context != null) {
                k10 k10Var2 = new k10(context, new l0(this, (byte) 24), e10Var, audioDeviceInfo);
                this.h = k10Var2;
                Handler handler = (Handler) k10Var2.d;
                Context context2 = (Context) k10Var2.b;
                if (k10Var2.a) {
                    b = (h10) k10Var2.r;
                    b.getClass();
                } else {
                    k10Var2.a = true;
                    j10 j10Var = (j10) k10Var2.h;
                    if (j10Var != null) {
                        j10Var.a.registerContentObserver(j10Var.b, false, j10Var);
                    }
                    a20.e(context2).registerAudioDeviceCallback((i10) k10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((b6b) k10Var2.n) == null) {
                        k10Var2.n = new b6b(context2, new a00(k10Var2, (byte) 4), Boolean.valueOf(ovc.T(context2)));
                    }
                    b = h10.b(context2, context2.registerReceiver((vk) k10Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (e10) k10Var2.w, (AudioDeviceInfo) k10Var2.s, k10Var2.m());
                    k10Var2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) k10Var.s)) {
                k10Var.s = audioDeviceInfo;
                Context context3 = (Context) k10Var.b;
                List m = k10Var.m();
                hp9 hp9Var = h10.e;
                k10Var.n(h10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (e10) k10Var.w, audioDeviceInfo, m));
            }
            k10 k10Var3 = this.h;
            if (!Objects.equals(e10Var, (e10) k10Var3.w)) {
                k10Var3.w = e10Var;
                Context context4 = (Context) k10Var3.b;
                List m2 = k10Var3.m();
                hp9 hp9Var2 = h10.e;
                k10Var3.n(h10.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), e10Var, (AudioDeviceInfo) k10Var3.s, m2));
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
            wzb.b(jlf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
