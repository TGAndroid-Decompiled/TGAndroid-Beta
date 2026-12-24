package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class qa7 {
    public final MediaSession a;
    public final pa7 b;
    public final za7 c;
    public final Bundle e;
    public sw8 g;
    public ArrayList h;
    public b77 i;
    public byte j;
    public int k;
    public na7 l;
    public bc7 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public qa7(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        pa7 pa7Var = new pa7(this);
        this.b = pa7Var;
        this.c = new za7(a.getSessionToken(), pa7Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final na7 b() {
        na7 na7Var;
        synchronized (this.d) {
            na7Var = this.l;
        }
        return na7Var;
    }

    public bc7 c() {
        bc7 bc7Var;
        synchronized (this.d) {
            bc7Var = this.m;
        }
        return bc7Var;
    }

    public void d(bc7 bc7Var) {
        synchronized (this.d) {
            this.m = bc7Var;
        }
    }
}
