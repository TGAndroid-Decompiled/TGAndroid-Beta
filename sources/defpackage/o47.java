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
public class o47 {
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
    public n47 k;
    public b67 l;

    public o47(Context context, String str) {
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

    public final n47 b() {
        n47 n47Var;
        synchronized (this.d) {
            n47Var = this.k;
        }
        return n47Var;
    }

    public b67 c() {
        b67 b67Var;
        synchronized (this.d) {
            b67Var = this.l;
        }
        return b67Var;
    }

    public final void d(n47 n47Var, Handler handler) {
        m47 m47Var;
        synchronized (this.d) {
            this.k = n47Var;
            MediaSession mediaSession = this.a;
            if (n47Var == null) {
                m47Var = null;
            } else {
                m47Var = (m47) n47Var.e;
            }
            mediaSession.setCallback(m47Var, handler);
            if (n47Var != null) {
                n47Var.c0(this, handler);
            }
        }
    }

    public void e(b67 b67Var) {
        synchronized (this.d) {
            this.l = b67Var;
        }
    }
}
