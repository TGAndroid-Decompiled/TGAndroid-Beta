package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class c17 {
    public final MediaSession a;
    public final b17 b;
    public final l17 c;
    public final Bundle e;
    public xk8 g;
    public ArrayList h;
    public lx6 i;
    public byte j;
    public int k;
    public z07 l;
    public n27 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public c17(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        b17 b17Var = new b17(this);
        this.b = b17Var;
        this.c = new l17(a.getSessionToken(), b17Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final z07 b() {
        z07 z07Var;
        synchronized (this.d) {
            z07Var = this.l;
        }
        return z07Var;
    }

    public n27 c() {
        n27 n27Var;
        synchronized (this.d) {
            n27Var = this.m;
        }
        return n27Var;
    }

    public void d(n27 n27Var) {
        synchronized (this.d) {
            this.m = n27Var;
        }
    }
}
