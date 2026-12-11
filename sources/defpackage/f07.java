package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class f07 implements IBinder.DeathRecipient {
    public final du6 a = new du6(this);
    public yc3 b;
    public eu6 c;
    public final byte d;
    public final cq e;

    public f07(cq cqVar, byte b) {
        this.d = b;
        this.e = cqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        cq cqVar = this.e;
        switch (b) {
            case 0:
                i07 i07Var = (i07) cqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                i07Var.m0 = mediaDescriptionCompat;
                i07Var.r();
                i07Var.q(false);
                return;
            default:
                d17 d17Var = (d17) cqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                d17Var.c0 = mediaDescriptionCompat;
                d17Var.f();
                d17Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                i07 i07Var = (i07) this.e;
                i07Var.l0 = playbackStateCompat;
                i07Var.q(false);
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
                i07 i07Var = (i07) cqVar;
                it4 it4Var = i07Var.j0;
                if (it4Var != null) {
                    it4Var.T(i07Var.k0);
                    i07Var.j0 = null;
                    return;
                }
                return;
            default:
                d17 d17Var = (d17) cqVar;
                it4 it4Var2 = d17Var.a0;
                if (it4Var2 != null) {
                    it4Var2.T(d17Var.b0);
                    d17Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        yc3 yc3Var = this.b;
        if (yc3Var != null) {
            Message obtainMessage = yc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            yc3 yc3Var = this.b;
            if (yc3Var != null) {
                yc3Var.b = false;
                yc3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        yc3 yc3Var2 = new yc3(this, handler.getLooper());
        this.b = yc3Var2;
        yc3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
