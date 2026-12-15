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
public class i37 {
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
    public h37 k;
    public w47 l;

    public i37(Context context, String str) {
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

    public final h37 b() {
        h37 h37Var;
        synchronized (this.d) {
            h37Var = this.k;
        }
        return h37Var;
    }

    public w47 c() {
        w47 w47Var;
        synchronized (this.d) {
            w47Var = this.l;
        }
        return w47Var;
    }

    public final void d(h37 h37Var, Handler handler) {
        g37 g37Var;
        synchronized (this.d) {
            this.k = h37Var;
            MediaSession mediaSession = this.a;
            if (h37Var == null) {
                g37Var = null;
            } else {
                g37Var = (g37) h37Var.e;
            }
            mediaSession.setCallback(g37Var, handler);
            if (h37Var != null) {
                h37Var.c0(this, handler);
            }
        }
    }

    public void e(w47 w47Var) {
        synchronized (this.d) {
            this.l = w47Var;
        }
    }
}
