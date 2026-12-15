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
    public static final gpb k = naf.a(new u50((byte) 0));
    public final Context a;
    public final en7 b;
    public final ad3 c;
    public final ui9 d;
    public se6 e;
    public pqb f;
    public b10 g;
    public e10 h;
    public Looper i;
    public Context j;

    public v50(f9d f9dVar) {
        ui9 ui9Var;
        Context context = (Context) f9dVar.a;
        this.a = context;
        ad3 ad3Var = (ad3) f9dVar.b;
        ad3Var.getClass();
        this.c = ad3Var;
        this.b = (en7) f9dVar.c;
        this.g = (b10) f9dVar.d;
        if (context == null) {
            ui9Var = null;
        } else {
            ui9Var = new ui9(this);
        }
        this.d = ui9Var;
        this.f = pqb.a;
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
            y00 y00Var = z10Var.g;
            if (z10Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = y00Var.b();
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
        fs4 fs4Var = (fs4) v10Var.a;
        y00 y00Var = (y00) v10Var.b;
        s10 a = this.c.a(y00Var, fs4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = fs4Var.t;
        int i = fs4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(y00Var, fs4Var) != null : i == 2) {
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
            irb.b("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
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
        zxa zxaVar;
        se6 se6Var = this.e;
        if (se6Var != null) {
            se6Var.d();
        }
        e10 e10Var = this.h;
        if (e10Var != null) {
            Context context = (Context) e10Var.b;
            if (e10Var.a) {
                e10Var.r = null;
                q10.e(context).unregisterAudioDeviceCallback((c10) e10Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (zxaVar = (zxa) e10Var.n) != null) {
                    zxaVar.e();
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

    public final void e(v10 v10Var) {
        b10 b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) v10Var.c;
        y00 y00Var = (y00) v10Var.b;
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
                    q10.e(context2).registerAudioDeviceCallback((c10) e10Var2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((zxa) e10Var2.n) == null) {
                        e10Var2.n = new zxa(context2, new uz(e10Var2, (byte) 4), Boolean.valueOf(gmc.Q(context2)));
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
                fi9 fi9Var = b10.e;
                e10Var.n(b10.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (y00) e10Var.w, audioDeviceInfo, m));
            }
            e10 e10Var3 = this.h;
            if (!Objects.equals(y00Var, (y00) e10Var3.w)) {
                e10Var3.w = y00Var;
                Context context4 = (Context) e10Var3.b;
                List m2 = e10Var3.m();
                fi9 fi9Var2 = b10.e;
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
            irb.b(gaf.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
