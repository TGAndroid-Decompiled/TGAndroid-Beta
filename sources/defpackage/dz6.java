package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class dz6 {
    public final MediaSession a;
    public final cz6 b;
    public final mz6 c;
    public final Bundle e;
    public di8 g;
    public ArrayList h;
    public nv6 i;
    public byte j;
    public int k;
    public az6 l;
    public o07 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public dz6(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        cz6 cz6Var = new cz6(this);
        this.b = cz6Var;
        this.c = new mz6(a.getSessionToken(), cz6Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final az6 b() {
        az6 az6Var;
        synchronized (this.d) {
            az6Var = this.l;
        }
        return az6Var;
    }

    public o07 c() {
        o07 o07Var;
        synchronized (this.d) {
            o07Var = this.m;
        }
        return o07Var;
    }

    public void d(o07 o07Var) {
        synchronized (this.d) {
            this.m = o07Var;
        }
    }
}
