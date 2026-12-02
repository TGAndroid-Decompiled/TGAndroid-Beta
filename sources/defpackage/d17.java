package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class d17 {
    public final MediaSession a;
    public final c17 b;
    public final m17 c;
    public final Bundle e;
    public yk8 g;
    public ArrayList h;
    public mx6 i;
    public byte j;
    public int k;
    public a17 l;
    public o27 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public d17(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        c17 c17Var = new c17(this);
        this.b = c17Var;
        this.c = new m17(a.getSessionToken(), c17Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final a17 b() {
        a17 a17Var;
        synchronized (this.d) {
            a17Var = this.l;
        }
        return a17Var;
    }

    public o27 c() {
        o27 o27Var;
        synchronized (this.d) {
            o27Var = this.m;
        }
        return o27Var;
    }

    public void d(o27 o27Var) {
        synchronized (this.d) {
            this.m = o27Var;
        }
    }
}
