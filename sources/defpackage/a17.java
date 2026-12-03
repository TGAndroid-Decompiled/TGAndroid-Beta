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
public class a17 {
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
    public z07 k;
    public o27 l;

    public a17(Context context, String str) {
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

    public final z07 b() {
        z07 z07Var;
        synchronized (this.d) {
            z07Var = this.k;
        }
        return z07Var;
    }

    public o27 c() {
        o27 o27Var;
        synchronized (this.d) {
            o27Var = this.l;
        }
        return o27Var;
    }

    public final void d(z07 z07Var, Handler handler) {
        y07 y07Var;
        synchronized (this.d) {
            this.k = z07Var;
            MediaSession mediaSession = this.a;
            if (z07Var == null) {
                y07Var = null;
            } else {
                y07Var = (y07) z07Var.e;
            }
            mediaSession.setCallback(y07Var, handler);
            if (z07Var != null) {
                z07Var.c0(this, handler);
            }
        }
    }

    public void e(o27 o27Var) {
        synchronized (this.d) {
            this.l = o27Var;
        }
    }
}
