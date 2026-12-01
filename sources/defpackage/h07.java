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
public class h07 {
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
    public g07 k;
    public v17 l;

    public h07(Context context, String str) {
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

    public final g07 b() {
        g07 g07Var;
        synchronized (this.d) {
            g07Var = this.k;
        }
        return g07Var;
    }

    public v17 c() {
        v17 v17Var;
        synchronized (this.d) {
            v17Var = this.l;
        }
        return v17Var;
    }

    public final void d(g07 g07Var, Handler handler) {
        f07 f07Var;
        synchronized (this.d) {
            this.k = g07Var;
            MediaSession mediaSession = this.a;
            if (g07Var == null) {
                f07Var = null;
            } else {
                f07Var = (f07) g07Var.e;
            }
            mediaSession.setCallback(f07Var, handler);
            if (g07Var != null) {
                g07Var.c0(this, handler);
            }
        }
    }

    public void e(v17 v17Var) {
        synchronized (this.d) {
            this.l = v17Var;
        }
    }
}
