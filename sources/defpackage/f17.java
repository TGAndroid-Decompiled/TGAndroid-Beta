package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class f17 implements IBinder.DeathRecipient {
    public final ev6 a = new ev6(this);
    public md3 b;
    public fv6 c;
    public final byte d;
    public final dq e;

    public f17(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                i17 i17Var = (i17) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                i17Var.m0 = mediaDescriptionCompat;
                i17Var.r();
                i17Var.q(false);
                return;
            default:
                d27 d27Var = (d27) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                d27Var.c0 = mediaDescriptionCompat;
                d27Var.f();
                d27Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                i17 i17Var = (i17) this.e;
                i17Var.l0 = playbackStateCompat;
                i17Var.q(false);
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
        dq dqVar = this.e;
        switch (b) {
            case 0:
                i17 i17Var = (i17) dqVar;
                yt4 yt4Var = i17Var.j0;
                if (yt4Var != null) {
                    yt4Var.l0(i17Var.k0);
                    i17Var.j0 = null;
                    return;
                }
                return;
            default:
                d27 d27Var = (d27) dqVar;
                yt4 yt4Var2 = d27Var.a0;
                if (yt4Var2 != null) {
                    yt4Var2.l0(d27Var.b0);
                    d27Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        md3 md3Var = this.b;
        if (md3Var != null) {
            Message obtainMessage = md3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            md3 md3Var = this.b;
            if (md3Var != null) {
                md3Var.b = false;
                md3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        md3 md3Var2 = new md3(this, handler.getLooper());
        this.b = md3Var2;
        md3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
