package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class h37 {
    public final MediaSession a;
    public final g37 b;
    public final q37 c;
    public final Bundle e;
    public jo8 g;
    public ArrayList h;
    public rz6 i;
    public byte j;
    public int k;
    public e37 l;
    public s47 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public h37(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        g37 g37Var = new g37(this);
        this.b = g37Var;
        this.c = new q37(a.getSessionToken(), g37Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final e37 b() {
        e37 e37Var;
        synchronized (this.d) {
            e37Var = this.l;
        }
        return e37Var;
    }

    public s47 c() {
        s47 s47Var;
        synchronized (this.d) {
            s47Var = this.m;
        }
        return s47Var;
    }

    public void d(s47 s47Var) {
        synchronized (this.d) {
            this.m = s47Var;
        }
    }
}
