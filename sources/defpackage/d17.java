package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class d17 implements IBinder.DeathRecipient {
    public final ev6 a = new ev6(this);
    public ad3 b;
    public fv6 c;
    public final byte d;
    public final pq e;

    public d17(pq pqVar, byte b) {
        this.d = b;
        this.e = pqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        pq pqVar = this.e;
        switch (b) {
            case 0:
                g17 g17Var = (g17) pqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                g17Var.p0 = mediaDescriptionCompat;
                g17Var.r();
                g17Var.q(false);
                return;
            default:
                b27 b27Var = (b27) pqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                b27Var.f0 = mediaDescriptionCompat;
                b27Var.f();
                b27Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                g17 g17Var = (g17) this.e;
                g17Var.o0 = playbackStateCompat;
                g17Var.q(false);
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
        pq pqVar = this.e;
        switch (b) {
            case 0:
                g17 g17Var = (g17) pqVar;
                jf4 jf4Var = g17Var.m0;
                if (jf4Var != null) {
                    jf4Var.V(g17Var.n0);
                    g17Var.m0 = null;
                    return;
                }
                return;
            default:
                b27 b27Var = (b27) pqVar;
                jf4 jf4Var2 = b27Var.d0;
                if (jf4Var2 != null) {
                    jf4Var2.V(b27Var.e0);
                    b27Var.d0 = null;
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
