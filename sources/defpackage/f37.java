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
public class f37 {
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
    public e37 k;
    public t47 l;

    public f37(Context context, String str) {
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

    public final e37 b() {
        e37 e37Var;
        synchronized (this.d) {
            e37Var = this.k;
        }
        return e37Var;
    }

    public t47 c() {
        t47 t47Var;
        synchronized (this.d) {
            t47Var = this.l;
        }
        return t47Var;
    }

    public final void d(e37 e37Var, Handler handler) {
        d37 d37Var;
        synchronized (this.d) {
            this.k = e37Var;
            MediaSession mediaSession = this.a;
            if (e37Var == null) {
                d37Var = null;
            } else {
                d37Var = (d37) e37Var.e;
            }
            mediaSession.setCallback(d37Var, handler);
            if (e37Var != null) {
                e37Var.c0(this, handler);
            }
        }
    }

    public void e(t47 t47Var) {
        synchronized (this.d) {
            this.l = t47Var;
        }
    }
}
