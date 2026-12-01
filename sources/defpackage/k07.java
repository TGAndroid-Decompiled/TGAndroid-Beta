package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class k07 {
    public final MediaSession a;
    public final j07 b;
    public final t07 c;
    public final Bundle e;
    public gk8 g;
    public ArrayList h;
    public uw6 i;
    public byte j;
    public int k;
    public h07 l;
    public v17 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public k07(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        j07 j07Var = new j07(this);
        this.b = j07Var;
        this.c = new t07(a.getSessionToken(), j07Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final h07 b() {
        h07 h07Var;
        synchronized (this.d) {
            h07Var = this.l;
        }
        return h07Var;
    }

    public v17 c() {
        v17 v17Var;
        synchronized (this.d) {
            v17Var = this.m;
        }
        return v17Var;
    }

    public void d(v17 v17Var) {
        synchronized (this.d) {
            this.m = v17Var;
        }
    }
}
