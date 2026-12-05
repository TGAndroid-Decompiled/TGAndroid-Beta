package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class o17 {
    public final MediaSession a;
    public final n17 b;
    public final x17 c;
    public final Bundle e;
    public fm8 g;
    public ArrayList h;
    public yx6 i;
    public byte j;
    public int k;
    public l17 l;
    public z27 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public o17(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        n17 n17Var = new n17(this);
        this.b = n17Var;
        this.c = new x17(a.getSessionToken(), n17Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final l17 b() {
        l17 l17Var;
        synchronized (this.d) {
            l17Var = this.l;
        }
        return l17Var;
    }

    public z27 c() {
        z27 z27Var;
        synchronized (this.d) {
            z27Var = this.m;
        }
        return z27Var;
    }

    public void d(z27 z27Var) {
        synchronized (this.d) {
            this.m = z27Var;
        }
    }
}
