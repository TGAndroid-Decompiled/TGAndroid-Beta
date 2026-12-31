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
public class s07 {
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
    public r07 k;
    public i27 l;

    public s07(Context context, String str) {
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

    public final r07 b() {
        r07 r07Var;
        synchronized (this.d) {
            r07Var = this.k;
        }
        return r07Var;
    }

    public i27 c() {
        i27 i27Var;
        synchronized (this.d) {
            i27Var = this.l;
        }
        return i27Var;
    }

    public final void d(r07 r07Var, Handler handler) {
        q07 q07Var;
        synchronized (this.d) {
            this.k = r07Var;
            MediaSession mediaSession = this.a;
            if (r07Var == null) {
                q07Var = null;
            } else {
                q07Var = (q07) r07Var.e;
            }
            mediaSession.setCallback(q07Var, handler);
            if (r07Var != null) {
                r07Var.c0(this, handler);
            }
        }
    }

    public void e(i27 i27Var) {
        synchronized (this.d) {
            this.l = i27Var;
        }
    }
}
