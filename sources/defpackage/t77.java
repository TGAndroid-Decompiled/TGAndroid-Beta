package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class t77 implements IBinder.DeathRecipient {
    public final u17 a = new u17(this);
    public dg3 b;
    public v17 c;
    public final byte d;
    public final er e;

    public t77(er erVar, byte b) {
        this.d = b;
        this.e = erVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        er erVar = this.e;
        switch (b) {
            case 0:
                w77 w77Var = (w77) erVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                w77Var.p0 = mediaDescriptionCompat;
                w77Var.r();
                w77Var.q(false);
                return;
            default:
                r87 r87Var = (r87) erVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                r87Var.f0 = mediaDescriptionCompat;
                r87Var.f();
                r87Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                w77 w77Var = (w77) this.e;
                w77Var.o0 = playbackStateCompat;
                w77Var.q(false);
                return;
            default:
                return;
        }
    }

    @Override
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        er erVar = this.e;
        switch (b) {
            case 0:
                w77 w77Var = (w77) erVar;
                yi4 yi4Var = w77Var.m0;
                if (yi4Var != null) {
                    yi4Var.G(w77Var.n0);
                    w77Var.m0 = null;
                    return;
                }
                return;
            default:
                r87 r87Var = (r87) erVar;
                yi4 yi4Var2 = r87Var.d0;
                if (yi4Var2 != null) {
                    yi4Var2.G(r87Var.e0);
                    r87Var.d0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        dg3 dg3Var = this.b;
        if (dg3Var != null) {
            Message obtainMessage = dg3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            dg3 dg3Var = this.b;
            if (dg3Var != null) {
                dg3Var.b = false;
                dg3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        dg3 dg3Var2 = new dg3(this, handler.getLooper());
        this.b = dg3Var2;
        dg3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
