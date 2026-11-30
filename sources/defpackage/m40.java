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
public final class m40 implements s00 {
    public static final cib k = n2f.a(new l40((byte) 0));
    public final Context a;
    public final zh7 b;
    public final oa3 c;
    public final wj6 d;
    public h96 e;
    public ljb f;
    public rz g;
    public uz h;
    public Looper i;
    public Context j;

    public m40(i1d i1dVar) {
        wj6 wj6Var;
        Context context = (Context) i1dVar.b;
        this.a = context;
        oa3 oa3Var = (oa3) i1dVar.c;
        oa3Var.getClass();
        this.c = oa3Var;
        this.b = (zh7) i1dVar.d;
        this.g = (rz) i1dVar.e;
        if (context == null) {
            wj6Var = null;
        } else {
            wj6Var = new wj6(this, (byte) 7);
        }
        this.d = wj6Var;
        this.f = ljb.a;
    }

    public final k40 a(r00 r00Var) {
        Context context;
        AudioAttributes b;
        Context context2;
        try {
            int i = r00Var.h;
            int i2 = r00Var.i;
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
            AudioFormat build = new AudioFormat.Builder().setSampleRate(r00Var.b).setChannelMask(r00Var.c).setEncoding(r00Var.a).build();
            nz nzVar = r00Var.g;
            if (r00Var.d) {
                b = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
            } else {
                b = nzVar.b();
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(b).setAudioFormat(build).setTransferMode(1).setBufferSizeInBytes(r00Var.f).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(r00Var.e);
            }
            if (i3 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build2 = sessionId.build();
            if (build2.getState() == 1) {
                return new k40(build2, r00Var, this.d, this.f);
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

    public final o00 b(n00 n00Var) {
        e(n00Var);
        ip4 ip4Var = (ip4) n00Var.a;
        nz nzVar = (nz) n00Var.b;
        k00 a = this.c.a(nzVar, ip4Var);
        ?? obj = new Object();
        byte b = 0;
        obj.d = (byte) 0;
        String str = ip4Var.t;
        int i = ip4Var.Q;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(nzVar, ip4Var) != null : i == 2) {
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
            wtb.i("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        ?? obj2 = new Object();
        obj2.a = obj.a;
        obj2.b = obj.b;
        obj2.c = obj.c;
        obj2.d = obj.d;
        return obj2;
    }

    public final defpackage.r00 c(defpackage.n00 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.c(n00):r00");
    }

    public final void d() {
        zqa zqaVar;
        h96 h96Var = this.e;
        if (h96Var != null) {
            h96Var.d();
        }
        uz uzVar = this.h;
        if (uzVar != null) {
            Context context = (Context) uzVar.b;
            if (uzVar.a) {
                uzVar.r = null;
                i00.e(context).unregisterAudioDeviceCallback((sz) uzVar.e);
                if (Build.VERSION.SDK_INT >= 32 && (zqaVar = (zqa) uzVar.n) != null) {
                    zqaVar.e();
                    uzVar.n = null;
                }
                context.unregisterReceiver((zj) uzVar.f);
                tz tzVar = (tz) uzVar.h;
                if (tzVar != null) {
                    tzVar.a.unregisterContentObserver(tzVar);
                }
                uzVar.a = false;
            }
        }
    }

    public final void e(n00 n00Var) {
        rz b;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) n00Var.c;
        nz nzVar = (nz) n00Var.b;
        f();
        uz uzVar = this.h;
        if (uzVar == null) {
            Context context = this.a;
            if (context != null) {
                uz uzVar2 = new uz(context, new m0(this, (byte) 23), nzVar, audioDeviceInfo);
                this.h = uzVar2;
                Handler handler = (Handler) uzVar2.d;
                Context context2 = (Context) uzVar2.b;
                if (uzVar2.a) {
                    b = (rz) uzVar2.r;
                    b.getClass();
                } else {
                    uzVar2.a = true;
                    tz tzVar = (tz) uzVar2.h;
                    if (tzVar != null) {
                        tzVar.a.registerContentObserver(tzVar.b, false, tzVar);
                    }
                    i00.e(context2).registerAudioDeviceCallback((sz) uzVar2.e, handler);
                    if (Build.VERSION.SDK_INT >= 32 && ((zqa) uzVar2.n) == null) {
                        uzVar2.n = new zqa(context2, new oz(uzVar2, (byte) 1), Boolean.valueOf(xec.Q(context2)));
                    }
                    b = rz.b(context2, context2.registerReceiver((zj) uzVar2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (nz) uzVar2.w, (AudioDeviceInfo) uzVar2.s, uzVar2.j());
                    uzVar2.r = b;
                }
                this.g = b;
            }
        } else {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) uzVar.s)) {
                uzVar.s = audioDeviceInfo;
                Context context3 = (Context) uzVar.b;
                List j = uzVar.j();
                rb9 rb9Var = rz.e;
                uzVar.k(rz.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (nz) uzVar.w, audioDeviceInfo, j));
            }
            uz uzVar3 = this.h;
            if (!Objects.equals(nzVar, (nz) uzVar3.w)) {
                uzVar3.w = nzVar;
                Context context4 = (Context) uzVar3.b;
                List j2 = uzVar3.j();
                rb9 rb9Var2 = rz.e;
                uzVar3.k(rz.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), nzVar, (AudioDeviceInfo) uzVar3.s, j2));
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
            wtb.i(d2f.a("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, str));
        }
    }
}
