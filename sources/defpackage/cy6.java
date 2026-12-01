package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class cy6 implements IBinder.DeathRecipient {
    public final as6 a = new as6(this);
    public xb3 b;
    public bs6 c;
    public final byte d;
    public final cp e;

    public cy6(cp cpVar, byte b) {
        this.d = b;
        this.e = cpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        cp cpVar = this.e;
        switch (b) {
            case 0:
                fy6 fy6Var = (fy6) cpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                fy6Var.m0 = mediaDescriptionCompat;
                fy6Var.r();
                fy6Var.q(false);
                return;
            default:
                az6 az6Var = (az6) cpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                az6Var.c0 = mediaDescriptionCompat;
                az6Var.f();
                az6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                fy6 fy6Var = (fy6) this.e;
                fy6Var.l0 = playbackStateCompat;
                fy6Var.q(false);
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
        cp cpVar = this.e;
        switch (b) {
            case 0:
                fy6 fy6Var = (fy6) cpVar;
                ap4 ap4Var = fy6Var.j0;
                if (ap4Var != null) {
                    ap4Var.g0(fy6Var.k0);
                    fy6Var.j0 = null;
                    return;
                }
                return;
            default:
                az6 az6Var = (az6) cpVar;
                ap4 ap4Var2 = az6Var.a0;
                if (ap4Var2 != null) {
                    ap4Var2.g0(az6Var.b0);
                    az6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        xb3 xb3Var = this.b;
        if (xb3Var != null) {
            Message obtainMessage = xb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            xb3 xb3Var = this.b;
            if (xb3Var != null) {
                xb3Var.b = false;
                xb3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        xb3 xb3Var2 = new xb3(this, handler.getLooper());
        this.b = xb3Var2;
        xb3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
