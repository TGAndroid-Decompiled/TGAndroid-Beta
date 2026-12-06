package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class mz6 implements IBinder.DeathRecipient {
    public final kt6 a = new kt6(this);
    public vc3 b;
    public lt6 c;
    public final byte d;
    public final vp e;

    public mz6(vp vpVar, byte b) {
        this.d = b;
        this.e = vpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        vp vpVar = this.e;
        switch (b) {
            case 0:
                pz6 pz6Var = (pz6) vpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                pz6Var.m0 = mediaDescriptionCompat;
                pz6Var.r();
                pz6Var.q(false);
                return;
            default:
                k07 k07Var = (k07) vpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                k07Var.c0 = mediaDescriptionCompat;
                k07Var.f();
                k07Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                pz6 pz6Var = (pz6) this.e;
                pz6Var.l0 = playbackStateCompat;
                pz6Var.q(false);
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
        vp vpVar = this.e;
        switch (b) {
            case 0:
                pz6 pz6Var = (pz6) vpVar;
                et4 et4Var = pz6Var.j0;
                if (et4Var != null) {
                    et4Var.T(pz6Var.k0);
                    pz6Var.j0 = null;
                    return;
                }
                return;
            default:
                k07 k07Var = (k07) vpVar;
                et4 et4Var2 = k07Var.a0;
                if (et4Var2 != null) {
                    et4Var2.T(k07Var.b0);
                    k07Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        vc3 vc3Var = this.b;
        if (vc3Var != null) {
            Message obtainMessage = vc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            vc3 vc3Var = this.b;
            if (vc3Var != null) {
                vc3Var.b = false;
                vc3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        vc3 vc3Var2 = new vc3(this, handler.getLooper());
        this.b = vc3Var2;
        vc3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
