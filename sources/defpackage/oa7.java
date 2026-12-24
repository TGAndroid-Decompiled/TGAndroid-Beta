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
public class oa7 {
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
    public na7 k;
    public cc7 l;

    public oa7(Context context, String str) {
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

    public final na7 b() {
        na7 na7Var;
        synchronized (this.d) {
            na7Var = this.k;
        }
        return na7Var;
    }

    public cc7 c() {
        cc7 cc7Var;
        synchronized (this.d) {
            cc7Var = this.l;
        }
        return cc7Var;
    }

    public final void d(na7 na7Var, Handler handler) {
        ma7 ma7Var;
        synchronized (this.d) {
            this.k = na7Var;
            MediaSession mediaSession = this.a;
            if (na7Var == null) {
                ma7Var = null;
            } else {
                ma7Var = (ma7) na7Var.e;
            }
            mediaSession.setCallback(ma7Var, handler);
            if (na7Var != null) {
                na7Var.c0(this, handler);
            }
        }
    }

    public void e(cc7 cc7Var) {
        synchronized (this.d) {
            this.l = cc7Var;
        }
    }
}
