package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class k27 implements IBinder.DeathRecipient {
    public final kw6 a = new kw6(this);
    public bd3 b;
    public lw6 c;
    public final byte d;
    public final pq e;

    public k27(pq pqVar, byte b) {
        this.d = b;
        this.e = pqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        pq pqVar = this.e;
        switch (b) {
            case 0:
                n27 n27Var = (n27) pqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                n27Var.p0 = mediaDescriptionCompat;
                n27Var.r();
                n27Var.q(false);
                return;
            default:
                i37 i37Var = (i37) pqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                i37Var.f0 = mediaDescriptionCompat;
                i37Var.f();
                i37Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                n27 n27Var = (n27) this.e;
                n27Var.o0 = playbackStateCompat;
                n27Var.q(false);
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
                n27 n27Var = (n27) pqVar;
                kf4 kf4Var = n27Var.m0;
                if (kf4Var != null) {
                    kf4Var.W(n27Var.n0);
                    n27Var.m0 = null;
                    return;
                }
                return;
            default:
                i37 i37Var = (i37) pqVar;
                kf4 kf4Var2 = i37Var.d0;
                if (kf4Var2 != null) {
                    kf4Var2.W(i37Var.e0);
                    i37Var.d0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        bd3 bd3Var = this.b;
        if (bd3Var != null) {
            Message obtainMessage = bd3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            bd3 bd3Var = this.b;
            if (bd3Var != null) {
                bd3Var.b = false;
                bd3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        bd3 bd3Var2 = new bd3(this, handler.getLooper());
        this.b = bd3Var2;
        bd3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
