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
public class i07 {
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
    public h07 k;
    public w17 l;

    public i07(Context context, String str) {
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

    public final h07 b() {
        h07 h07Var;
        synchronized (this.d) {
            h07Var = this.k;
        }
        return h07Var;
    }

    public w17 c() {
        w17 w17Var;
        synchronized (this.d) {
            w17Var = this.l;
        }
        return w17Var;
    }

    public final void d(h07 h07Var, Handler handler) {
        g07 g07Var;
        synchronized (this.d) {
            this.k = h07Var;
            MediaSession mediaSession = this.a;
            if (h07Var == null) {
                g07Var = null;
            } else {
                g07Var = (g07) h07Var.e;
            }
            mediaSession.setCallback(g07Var, handler);
            if (h07Var != null) {
                h07Var.c0(this, handler);
            }
        }
    }

    public void e(w17 w17Var) {
        synchronized (this.d) {
            this.l = w17Var;
        }
    }
}
