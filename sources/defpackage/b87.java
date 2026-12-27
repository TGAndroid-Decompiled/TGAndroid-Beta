package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class b87 implements IBinder.DeathRecipient {
    public final b27 a = new b27(this);
    public xf3 b;
    public c27 c;
    public final byte d;
    public final cr e;

    public b87(cr crVar, byte b) {
        this.d = b;
        this.e = crVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        cr crVar = this.e;
        switch (b) {
            case 0:
                e87 e87Var = (e87) crVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                e87Var.p0 = mediaDescriptionCompat;
                e87Var.r();
                e87Var.q(false);
                return;
            default:
                z87 z87Var = (z87) crVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                z87Var.f0 = mediaDescriptionCompat;
                z87Var.f();
                z87Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                e87 e87Var = (e87) this.e;
                e87Var.o0 = playbackStateCompat;
                e87Var.q(false);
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
        cr crVar = this.e;
        switch (b) {
            case 0:
                e87 e87Var = (e87) crVar;
                ti4 ti4Var = e87Var.m0;
                if (ti4Var != null) {
                    ti4Var.D(e87Var.n0);
                    e87Var.m0 = null;
                    return;
                }
                return;
            default:
                z87 z87Var = (z87) crVar;
                ti4 ti4Var2 = z87Var.d0;
                if (ti4Var2 != null) {
                    ti4Var2.D(z87Var.e0);
                    z87Var.d0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        xf3 xf3Var = this.b;
        if (xf3Var != null) {
            Message obtainMessage = xf3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            xf3 xf3Var = this.b;
            if (xf3Var != null) {
                xf3Var.b = false;
                xf3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        xf3 xf3Var2 = new xf3(this, handler.getLooper());
        this.b = xf3Var2;
        xf3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
