package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class lz6 {
    public final MediaSession a;
    public final kz6 b;
    public final uz6 c;
    public final Bundle e;
    public cj8 g;
    public ArrayList h;
    public wv6 i;
    public byte j;
    public int k;
    public iz6 l;
    public w07 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public lz6(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        kz6 kz6Var = new kz6(this);
        this.b = kz6Var;
        this.c = new uz6(a.getSessionToken(), kz6Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final iz6 b() {
        iz6 iz6Var;
        synchronized (this.d) {
            iz6Var = this.l;
        }
        return iz6Var;
    }

    public w07 c() {
        w07 w07Var;
        synchronized (this.d) {
            w07Var = this.m;
        }
        return w07Var;
    }

    public void d(w07 w07Var) {
        synchronized (this.d) {
            this.m = w07Var;
        }
    }
}
