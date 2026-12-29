package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class s47 {
    public final MediaSession a;
    public final r47 b;
    public final b57 c;
    public final Bundle e;
    public vp8 g;
    public ArrayList h;
    public e17 i;
    public byte j;
    public int k;
    public p47 l;
    public e67 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public s47(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        r47 r47Var = new r47(this);
        this.b = r47Var;
        this.c = new b57(a.getSessionToken(), r47Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final p47 b() {
        p47 p47Var;
        synchronized (this.d) {
            p47Var = this.l;
        }
        return p47Var;
    }

    public e67 c() {
        e67 e67Var;
        synchronized (this.d) {
            e67Var = this.m;
        }
        return e67Var;
    }

    public void d(e67 e67Var) {
        synchronized (this.d) {
            this.m = e67Var;
        }
    }
}
