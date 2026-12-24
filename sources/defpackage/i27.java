package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class i27 implements IBinder.DeathRecipient {
    public final fw6 a = new fw6(this);
    public hd3 b;
    public gw6 c;
    public final byte d;
    public final dq e;

    public i27(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                l27 l27Var = (l27) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                l27Var.m0 = mediaDescriptionCompat;
                l27Var.r();
                l27Var.q(false);
                return;
            default:
                g37 g37Var = (g37) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                g37Var.c0 = mediaDescriptionCompat;
                g37Var.f();
                g37Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                l27 l27Var = (l27) this.e;
                l27Var.l0 = playbackStateCompat;
                l27Var.q(false);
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
                l27 l27Var = (l27) dqVar;
                xq4 xq4Var = l27Var.j0;
                if (xq4Var != null) {
                    xq4Var.o0(l27Var.k0);
                    l27Var.j0 = null;
                    return;
                }
                return;
            default:
                g37 g37Var = (g37) dqVar;
                xq4 xq4Var2 = g37Var.a0;
                if (xq4Var2 != null) {
                    xq4Var2.o0(g37Var.b0);
                    g37Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        hd3 hd3Var = this.b;
        if (hd3Var != null) {
            Message obtainMessage = hd3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            hd3 hd3Var = this.b;
            if (hd3Var != null) {
                hd3Var.b = false;
                hd3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        hd3 hd3Var2 = new hd3(this, handler.getLooper());
        this.b = hd3Var2;
        hd3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
