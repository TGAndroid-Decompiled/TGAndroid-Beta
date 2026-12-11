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
public class k27 {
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
    public j27 k;
    public y37 l;

    public k27(Context context, String str) {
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

    public final j27 b() {
        j27 j27Var;
        synchronized (this.d) {
            j27Var = this.k;
        }
        return j27Var;
    }

    public y37 c() {
        y37 y37Var;
        synchronized (this.d) {
            y37Var = this.l;
        }
        return y37Var;
    }

    public final void d(j27 j27Var, Handler handler) {
        i27 i27Var;
        synchronized (this.d) {
            this.k = j27Var;
            MediaSession mediaSession = this.a;
            if (j27Var == null) {
                i27Var = null;
            } else {
                i27Var = (i27) j27Var.e;
            }
            mediaSession.setCallback(i27Var, handler);
            if (j27Var != null) {
                j27Var.c0(this, handler);
            }
        }
    }

    public void e(y37 y37Var) {
        synchronized (this.d) {
            this.l = y37Var;
        }
    }
}
