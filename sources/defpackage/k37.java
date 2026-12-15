package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class k37 {
    public final MediaSession a;
    public final j37 b;
    public final t37 c;
    public final Bundle e;
    public mo8 g;
    public ArrayList h;
    public uz6 i;
    public byte j;
    public int k;
    public h37 l;
    public v47 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public k37(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        j37 j37Var = new j37(this);
        this.b = j37Var;
        this.c = new t37(a.getSessionToken(), j37Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final h37 b() {
        h37 h37Var;
        synchronized (this.d) {
            h37Var = this.l;
        }
        return h37Var;
    }

    public v47 c() {
        v47 v47Var;
        synchronized (this.d) {
            v47Var = this.m;
        }
        return v47Var;
    }

    public void d(v47 v47Var) {
        synchronized (this.d) {
            this.m = v47Var;
        }
    }
}
