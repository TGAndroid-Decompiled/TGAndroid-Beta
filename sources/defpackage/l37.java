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
public class l37 {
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
    public k37 k;
    public z47 l;

    public l37(Context context, String str) {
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

    public final k37 b() {
        k37 k37Var;
        synchronized (this.d) {
            k37Var = this.k;
        }
        return k37Var;
    }

    public z47 c() {
        z47 z47Var;
        synchronized (this.d) {
            z47Var = this.l;
        }
        return z47Var;
    }

    public final void d(k37 k37Var, Handler handler) {
        j37 j37Var;
        synchronized (this.d) {
            this.k = k37Var;
            MediaSession mediaSession = this.a;
            if (k37Var == null) {
                j37Var = null;
            } else {
                j37Var = (j37) k37Var.e;
            }
            mediaSession.setCallback(j37Var, handler);
            if (k37Var != null) {
                k37Var.c0(this, handler);
            }
        }
    }

    public void e(z47 z47Var) {
        synchronized (this.d) {
            this.l = z47Var;
        }
    }
}
