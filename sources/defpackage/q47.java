package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class q47 {
    public final MediaSession a;
    public final p47 b;
    public final z47 c;
    public final Bundle e;
    public fq8 g;
    public ArrayList h;
    public z07 i;
    public byte j;
    public int k;
    public n47 l;
    public a67 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public q47(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        p47 p47Var = new p47(this);
        this.b = p47Var;
        this.c = new z47(a.getSessionToken(), p47Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final n47 b() {
        n47 n47Var;
        synchronized (this.d) {
            n47Var = this.l;
        }
        return n47Var;
    }

    public a67 c() {
        a67 a67Var;
        synchronized (this.d) {
            a67Var = this.m;
        }
        return a67Var;
    }

    public void d(a67 a67Var) {
        synchronized (this.d) {
            this.m = a67Var;
        }
    }
}
