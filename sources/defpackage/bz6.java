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
public class bz6 {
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
    public az6 k;
    public p07 l;

    public bz6(Context context, String str) {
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

    public final az6 b() {
        az6 az6Var;
        synchronized (this.d) {
            az6Var = this.k;
        }
        return az6Var;
    }

    public p07 c() {
        p07 p07Var;
        synchronized (this.d) {
            p07Var = this.l;
        }
        return p07Var;
    }

    public final void d(az6 az6Var, Handler handler) {
        zy6 zy6Var;
        synchronized (this.d) {
            this.k = az6Var;
            MediaSession mediaSession = this.a;
            if (az6Var == null) {
                zy6Var = null;
            } else {
                zy6Var = (zy6) az6Var.e;
            }
            mediaSession.setCallback(zy6Var, handler);
            if (az6Var != null) {
                az6Var.c0(this, handler);
            }
        }
    }

    public void e(p07 p07Var) {
        synchronized (this.d) {
            this.l = p07Var;
        }
    }
}
