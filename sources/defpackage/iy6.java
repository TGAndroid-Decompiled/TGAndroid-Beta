package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.d;
import java.util.ArrayList;
public class iy6 {
    public final MediaSession a;
    public final d b;
    public final MediaSessionCompat$Token c;
    public final Object d = new Object();
    public final RemoteCallbackList e = new RemoteCallbackList();
    public PlaybackStateCompat f;
    public ArrayList g;
    public MediaMetadataCompat h;
    public byte i;
    public int j;
    public hy6 k;
    public wz6 l;

    public iy6(Context context, String str) {
        MediaSession a = a(context, str);
        this.a = a;
        d dVar = new d(this);
        this.b = dVar;
        this.c = new MediaSessionCompat$Token(a.getSessionToken(), dVar);
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str) {
        return new MediaSession(context, str);
    }

    public final hy6 b() {
        hy6 hy6Var;
        synchronized (this.d) {
            hy6Var = this.k;
        }
        return hy6Var;
    }

    public wz6 c() {
        wz6 wz6Var;
        synchronized (this.d) {
            wz6Var = this.l;
        }
        return wz6Var;
    }

    public final void d(hy6 hy6Var, Handler handler) {
        gy6 gy6Var;
        synchronized (this.d) {
            this.k = hy6Var;
            MediaSession mediaSession = this.a;
            if (hy6Var == null) {
                gy6Var = null;
            } else {
                gy6Var = (gy6) hy6Var.e;
            }
            mediaSession.setCallback(gy6Var, handler);
            if (hy6Var != null) {
                hy6Var.c0(this, handler);
            }
        }
    }

    public void e(wz6 wz6Var) {
        synchronized (this.d) {
            this.l = wz6Var;
        }
    }
}
