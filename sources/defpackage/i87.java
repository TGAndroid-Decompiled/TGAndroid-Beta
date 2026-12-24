package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class i87 implements IBinder.DeathRecipient {
    public final i27 a = new i27(this);
    public fg3 b;
    public j27 c;
    public final byte d;
    public final er e;

    public i87(er erVar, byte b) {
        this.d = b;
        this.e = erVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        er erVar = this.e;
        switch (b) {
            case 0:
                l87 l87Var = (l87) erVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                l87Var.p0 = mediaDescriptionCompat;
                l87Var.r();
                l87Var.q(false);
                return;
            default:
                g97 g97Var = (g97) erVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                g97Var.f0 = mediaDescriptionCompat;
                g97Var.f();
                g97Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                l87 l87Var = (l87) this.e;
                l87Var.o0 = playbackStateCompat;
                l87Var.q(false);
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
                l87 l87Var = (l87) erVar;
                aj4 aj4Var = l87Var.m0;
                if (aj4Var != null) {
                    aj4Var.G(l87Var.n0);
                    l87Var.m0 = null;
                    return;
                }
                return;
            default:
                g97 g97Var = (g97) erVar;
                aj4 aj4Var2 = g97Var.d0;
                if (aj4Var2 != null) {
                    aj4Var2.G(g97Var.e0);
                    g97Var.d0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        fg3 fg3Var = this.b;
        if (fg3Var != null) {
            Message obtainMessage = fg3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            fg3 fg3Var = this.b;
            if (fg3Var != null) {
                fg3Var.b = false;
                fg3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        fg3 fg3Var2 = new fg3(this, handler.getLooper());
        this.b = fg3Var2;
        fg3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
