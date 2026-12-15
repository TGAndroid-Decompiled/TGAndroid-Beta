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
public class j37 {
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
    public i37 k;
    public x47 l;

    public j37(Context context, String str) {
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

    public final i37 b() {
        i37 i37Var;
        synchronized (this.d) {
            i37Var = this.k;
        }
        return i37Var;
    }

    public x47 c() {
        x47 x47Var;
        synchronized (this.d) {
            x47Var = this.l;
        }
        return x47Var;
    }

    public final void d(i37 i37Var, Handler handler) {
        h37 h37Var;
        synchronized (this.d) {
            this.k = i37Var;
            MediaSession mediaSession = this.a;
            if (i37Var == null) {
                h37Var = null;
            } else {
                h37Var = (h37) i37Var.e;
            }
            mediaSession.setCallback(h37Var, handler);
            if (i37Var != null) {
                i37Var.c0(this, handler);
            }
        }
    }

    public void e(x47 x47Var) {
        synchronized (this.d) {
            this.l = x47Var;
        }
    }
}
