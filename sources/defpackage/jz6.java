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
public class jz6 {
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
    public iz6 k;
    public x07 l;

    public jz6(Context context, String str) {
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

    public final iz6 b() {
        iz6 iz6Var;
        synchronized (this.d) {
            iz6Var = this.k;
        }
        return iz6Var;
    }

    public x07 c() {
        x07 x07Var;
        synchronized (this.d) {
            x07Var = this.l;
        }
        return x07Var;
    }

    public final void d(iz6 iz6Var, Handler handler) {
        hz6 hz6Var;
        synchronized (this.d) {
            this.k = iz6Var;
            MediaSession mediaSession = this.a;
            if (iz6Var == null) {
                hz6Var = null;
            } else {
                hz6Var = (hz6) iz6Var.e;
            }
            mediaSession.setCallback(hz6Var, handler);
            if (iz6Var != null) {
                iz6Var.c0(this, handler);
            }
        }
    }

    public void e(x07 x07Var) {
        synchronized (this.d) {
            this.l = x07Var;
        }
    }
}
