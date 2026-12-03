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
public class c17 {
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
    public b17 k;
    public q27 l;

    public c17(Context context, String str) {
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

    public final b17 b() {
        b17 b17Var;
        synchronized (this.d) {
            b17Var = this.k;
        }
        return b17Var;
    }

    public q27 c() {
        q27 q27Var;
        synchronized (this.d) {
            q27Var = this.l;
        }
        return q27Var;
    }

    public final void d(b17 b17Var, Handler handler) {
        a17 a17Var;
        synchronized (this.d) {
            this.k = b17Var;
            MediaSession mediaSession = this.a;
            if (b17Var == null) {
                a17Var = null;
            } else {
                a17Var = (a17) b17Var.e;
            }
            mediaSession.setCallback(a17Var, handler);
            if (b17Var != null) {
                b17Var.c0(this, handler);
            }
        }
    }

    public void e(q27 q27Var) {
        synchronized (this.d) {
            this.l = q27Var;
        }
    }
}
