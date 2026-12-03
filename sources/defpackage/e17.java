package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class e17 {
    public final MediaSession a;
    public final d17 b;
    public final n17 c;
    public final Bundle e;
    public yk8 g;
    public ArrayList h;
    public nx6 i;
    public byte j;
    public int k;
    public b17 l;
    public p27 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public e17(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        d17 d17Var = new d17(this);
        this.b = d17Var;
        this.c = new n17(a.getSessionToken(), d17Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final b17 b() {
        b17 b17Var;
        synchronized (this.d) {
            b17Var = this.l;
        }
        return b17Var;
    }

    public p27 c() {
        p27 p27Var;
        synchronized (this.d) {
            p27Var = this.m;
        }
        return p27Var;
    }

    public void d(p27 p27Var) {
        synchronized (this.d) {
            this.m = p27Var;
        }
    }
}
