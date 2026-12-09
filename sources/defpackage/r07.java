package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class r07 implements IBinder.DeathRecipient {
    public final pu6 a = new pu6(this);
    public ad3 b;
    public qu6 c;
    public final byte d;
    public final cq e;

    public r07(cq cqVar, byte b) {
        this.d = b;
        this.e = cqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        cq cqVar = this.e;
        switch (b) {
            case 0:
                u07 u07Var = (u07) cqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                u07Var.m0 = mediaDescriptionCompat;
                u07Var.r();
                u07Var.q(false);
                return;
            default:
                p17 p17Var = (p17) cqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                p17Var.c0 = mediaDescriptionCompat;
                p17Var.f();
                p17Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                u07 u07Var = (u07) this.e;
                u07Var.l0 = playbackStateCompat;
                u07Var.q(false);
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
        cq cqVar = this.e;
        switch (b) {
            case 0:
                u07 u07Var = (u07) cqVar;
                kt4 kt4Var = u07Var.j0;
                if (kt4Var != null) {
                    kt4Var.S(u07Var.k0);
                    u07Var.j0 = null;
                    return;
                }
                return;
            default:
                p17 p17Var = (p17) cqVar;
                kt4 kt4Var2 = p17Var.a0;
                if (kt4Var2 != null) {
                    kt4Var2.S(p17Var.b0);
                    p17Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        ad3 ad3Var = this.b;
        if (ad3Var != null) {
            Message obtainMessage = ad3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            ad3 ad3Var = this.b;
            if (ad3Var != null) {
                ad3Var.b = false;
                ad3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        ad3 ad3Var2 = new ad3(this, handler.getLooper());
        this.b = ad3Var2;
        ad3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
