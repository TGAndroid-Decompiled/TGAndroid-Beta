package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
public final class by6 implements IBinder.DeathRecipient {
    public final zr6 a = new zr6(this);
    public xb3 b;
    public as6 c;
    public final byte d;
    public final cp e;

    public by6(cp cpVar, byte b) {
        this.d = b;
        this.e = cpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        MediaDescriptionCompat mediaDescriptionCompat = null;
        cp cpVar = this.e;
        switch (b) {
            case 0:
                ey6 ey6Var = (ey6) cpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                ey6Var.m0 = mediaDescriptionCompat;
                ey6Var.r();
                ey6Var.q(false);
                return;
            default:
                zy6 zy6Var = (zy6) cpVar;
                if (mediaMetadataCompat != null) {
                    mediaDescriptionCompat = mediaMetadataCompat.a();
                }
                zy6Var.c0 = mediaDescriptionCompat;
                zy6Var.f();
                zy6Var.k();
                return;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                ey6 ey6Var = (ey6) this.e;
                ey6Var.l0 = playbackStateCompat;
                ey6Var.q(false);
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
        cp cpVar = this.e;
        switch (b) {
            case 0:
                ey6 ey6Var = (ey6) cpVar;
                zo4 zo4Var = ey6Var.j0;
                if (zo4Var != null) {
                    zo4Var.g0(ey6Var.k0);
                    ey6Var.j0 = null;
                    return;
                }
                return;
            default:
                zy6 zy6Var = (zy6) cpVar;
                zo4 zo4Var2 = zy6Var.a0;
                if (zo4Var2 != null) {
                    zo4Var2.g0(zy6Var.b0);
                    zy6Var.a0 = null;
                    return;
                }
                return;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        xb3 xb3Var = this.b;
        if (xb3Var != null) {
            Message obtainMessage = xb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler == null) {
            xb3 xb3Var = this.b;
            if (xb3Var != null) {
                xb3Var.b = false;
                xb3Var.removeCallbacksAndMessages(null);
                this.b = null;
                return;
            }
            return;
        }
        xb3 xb3Var2 = new xb3(this, handler.getLooper());
        this.b = xb3Var2;
        xb3Var2.b = true;
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
