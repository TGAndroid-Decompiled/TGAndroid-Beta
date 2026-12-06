package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class u17 {
    public final MediaSession a;
    public final t17 b;
    public final d27 c;
    public final Bundle e;
    public mm8 g;
    public ArrayList h;
    public dy6 i;
    public byte j;
    public int k;
    public r17 l;
    public f37 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public u17(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        t17 t17Var = new t17(this);
        this.b = t17Var;
        this.c = new d27(a.getSessionToken(), t17Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final r17 b() {
        r17 r17Var;
        synchronized (this.d) {
            r17Var = this.l;
        }
        return r17Var;
    }

    public f37 c() {
        f37 f37Var;
        synchronized (this.d) {
            f37Var = this.m;
        }
        return f37Var;
    }

    public void d(f37 f37Var) {
        synchronized (this.d) {
            this.m = f37Var;
        }
    }
}
