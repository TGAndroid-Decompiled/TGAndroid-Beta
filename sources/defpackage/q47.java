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
public class q47 {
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
    public p47 k;
    public f67 l;

    public q47(Context context, String str) {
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

    public final p47 b() {
        p47 p47Var;
        synchronized (this.d) {
            p47Var = this.k;
        }
        return p47Var;
    }

    public f67 c() {
        f67 f67Var;
        synchronized (this.d) {
            f67Var = this.l;
        }
        return f67Var;
    }

    public final void d(p47 p47Var, Handler handler) {
        o47 o47Var;
        synchronized (this.d) {
            this.k = p47Var;
            MediaSession mediaSession = this.a;
            if (p47Var == null) {
                o47Var = null;
            } else {
                o47Var = (o47) p47Var.e;
            }
            mediaSession.setCallback(o47Var, handler);
            if (p47Var != null) {
                p47Var.c0(this, handler);
            }
        }
    }

    public void e(f67 f67Var) {
        synchronized (this.d) {
            this.l = f67Var;
        }
    }
}
