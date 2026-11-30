package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class ex6 implements IBinder.DeathRecipient {
    public final cr6 a = new cr6(this);
    public db3 b;
    public dr6 c;
    public final byte d;
    public final dp e;

    public ex6(dp dpVar, byte b) {
        this.d = b;
        this.e = dpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dp dpVar = this.e;
        switch (b) {
            case 0:
                hx6 hx6Var = (hx6) dpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                hx6Var.m0 = mediaDescriptionCompat;
                hx6Var.r();
                hx6Var.q(false);
                return;
            default:
                cy6 cy6Var = (cy6) dpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                cy6Var.c0 = mediaDescriptionCompat;
                cy6Var.f();
                cy6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                hx6 hx6Var = (hx6) this.e;
                hx6Var.l0 = playbackStateCompat;
                hx6Var.q(false);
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
        dp dpVar = this.e;
        switch (b) {
            case 0:
                hx6 hx6Var = (hx6) dpVar;
                wn4 wn4Var = hx6Var.j0;
                if (wn4Var != null) {
                    wn4Var.e0(hx6Var.k0);
                    hx6Var.j0 = null;
                    return;
                }
                return;
            default:
                cy6 cy6Var = (cy6) dpVar;
                wn4 wn4Var2 = cy6Var.a0;
                if (wn4Var2 != null) {
                    wn4Var2.e0(cy6Var.b0);
                    cy6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        db3 db3Var = this.b;
        if (db3Var != null) {
            Message obtainMessage = db3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            db3 db3Var = this.b;
            if (db3Var != null) {
                db3Var.b = false;
                db3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        db3 db3Var2 = new db3(this, handler.getLooper());
        this.b = db3Var2;
        db3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
