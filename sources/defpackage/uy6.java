package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class uy6 implements IBinder.DeathRecipient {
    public final ss6 a = new ss6(this);
    public qc3 b;
    public ts6 c;
    public final byte d;
    public final pp e;

    public uy6(pp ppVar, byte b) {
        this.d = b;
        this.e = ppVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        pp ppVar = this.e;
        switch (b) {
            case 0:
                xy6 xy6Var = (xy6) ppVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                xy6Var.m0 = mediaDescriptionCompat;
                xy6Var.r();
                xy6Var.q(false);
                return;
            default:
                sz6 sz6Var = (sz6) ppVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                sz6Var.c0 = mediaDescriptionCompat;
                sz6Var.f();
                sz6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                xy6 xy6Var = (xy6) this.e;
                xy6Var.l0 = playbackStateCompat;
                xy6Var.q(false);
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
        pp ppVar = this.e;
        switch (b) {
            case 0:
                xy6 xy6Var = (xy6) ppVar;
                sp4 sp4Var = xy6Var.j0;
                if (sp4Var != null) {
                    sp4Var.g0(xy6Var.k0);
                    xy6Var.j0 = null;
                    return;
                }
                return;
            default:
                sz6 sz6Var = (sz6) ppVar;
                sp4 sp4Var2 = sz6Var.a0;
                if (sp4Var2 != null) {
                    sp4Var2.g0(sz6Var.b0);
                    sz6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        qc3 qc3Var = this.b;
        if (qc3Var != null) {
            Message obtainMessage = qc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            qc3 qc3Var = this.b;
            if (qc3Var != null) {
                qc3Var.b = false;
                qc3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        qc3 qc3Var2 = new qc3(this, handler.getLooper());
        this.b = qc3Var2;
        qc3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
