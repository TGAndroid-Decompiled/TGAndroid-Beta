package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class c17 implements IBinder.DeathRecipient {
    public final bv6 a = new bv6(this);
    public md3 b;
    public cv6 c;
    public final byte d;
    public final dq e;

    public c17(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                f17 f17Var = (f17) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                f17Var.m0 = mediaDescriptionCompat;
                f17Var.r();
                f17Var.q(false);
                return;
            default:
                a27 a27Var = (a27) dqVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                a27Var.c0 = mediaDescriptionCompat;
                a27Var.f();
                a27Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                f17 f17Var = (f17) this.e;
                f17Var.l0 = playbackStateCompat;
                f17Var.q(false);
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
                f17 f17Var = (f17) dqVar;
                xt4 xt4Var = f17Var.j0;
                if (xt4Var != null) {
                    xt4Var.l0(f17Var.k0);
                    f17Var.j0 = null;
                    return;
                }
                return;
            default:
                a27 a27Var = (a27) dqVar;
                xt4 xt4Var2 = a27Var.a0;
                if (xt4Var2 != null) {
                    xt4Var2.l0(a27Var.b0);
                    a27Var.a0 = null;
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
