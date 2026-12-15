package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class d17 implements IBinder.DeathRecipient {
    public final cv6 a = new cv6(this);
    public md3 b;
    public dv6 c;
    public final byte d;
    public final dq e;

    public d17(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                g17 g17Var = (g17) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                g17Var.m0 = mediaDescriptionCompat;
                g17Var.r();
                g17Var.q(false);
                return;
            default:
                b27 b27Var = (b27) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                b27Var.c0 = mediaDescriptionCompat;
                b27Var.f();
                b27Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                g17 g17Var = (g17) this.e;
                g17Var.l0 = playbackStateCompat;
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
        dq dqVar = this.e;
        switch (b) {
            case 0:
                g17 g17Var = (g17) dqVar;
                yt4 yt4Var = g17Var.j0;
                if (yt4Var != null) {
                    yt4Var.l0(g17Var.k0);
                    g17Var.j0 = null;
                    return;
                }
                return;
            default:
                b27 b27Var = (b27) dqVar;
                yt4 yt4Var2 = b27Var.a0;
                if (yt4Var2 != null) {
                    yt4Var2.l0(b27Var.b0);
                    b27Var.a0 = null;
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
