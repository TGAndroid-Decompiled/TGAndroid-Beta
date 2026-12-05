package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class gz6 implements IBinder.DeathRecipient {
    public final et6 a = new et6(this);
    public qc3 b;
    public ft6 c;
    public final byte d;
    public final qp e;

    public gz6(qp qpVar, byte b) {
        this.d = b;
        this.e = qpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        qp qpVar = this.e;
        switch (b) {
            case 0:
                jz6 jz6Var = (jz6) qpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                jz6Var.m0 = mediaDescriptionCompat;
                jz6Var.r();
                jz6Var.q(false);
                return;
            default:
                e07 e07Var = (e07) qpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                e07Var.c0 = mediaDescriptionCompat;
                e07Var.f();
                e07Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                jz6 jz6Var = (jz6) this.e;
                jz6Var.l0 = playbackStateCompat;
                jz6Var.q(false);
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
        qp qpVar = this.e;
        switch (b) {
            case 0:
                jz6 jz6Var = (jz6) qpVar;
                cq4 cq4Var = jz6Var.j0;
                if (cq4Var != null) {
                    cq4Var.g0(jz6Var.k0);
                    jz6Var.j0 = null;
                    return;
                }
                return;
            default:
                e07 e07Var = (e07) qpVar;
                cq4 cq4Var2 = e07Var.a0;
                if (cq4Var2 != null) {
                    cq4Var2.g0(e07Var.b0);
                    e07Var.a0 = null;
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
